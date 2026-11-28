package eu.faircode.email;

/*
    This file is part of FairEmail.

    FairEmail is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    FairEmail is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with FairEmail.  If not, see <http://www.gnu.org/licenses/>.

    Copyright 2018-2026 by Marcel Bokhorst (M66B)
*/

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.DragEvent;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.preference.PreferenceManager;

import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.builder.ColorPickerClickListener;
import com.flask.colorpicker.builder.ColorPickerDialogBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// shiroikuma fork: the machinery of the UI page. The page is a folding
// accordion with a chip index on top: every section has a chip, a tap on a
// chip opens its section and scrolls to it, a long-press drags the chip, the
// chips reorder under the finger and the sections follow on drop. Every
// section starts folded. Order and fold state are kept in the default
// preferences, so they travel in the UI export.
final class SkPage {
    static final String PREF_ORDER = "sk_ui_section_order";
    static final String PREF_OPEN = "sk_ui_sections_open";

    interface Builder {
        void build(LinearLayout body);
    }

    private static final class Sec {
        String key;
        CharSequence title;
        int iconRes;
        int colorRes;
        Builder builder;
        LinearLayout block;
        LinearLayout body;
        TextView chevron;
        boolean built;
    }

    private final Context context;
    private final LinearLayout container;
    private final ScrollView scroll;
    private final SharedPreferences prefs;
    private final List<Sec> all = new ArrayList<>();
    private final boolean custom;
    private Flow index;
    private View dragged;
    private View lastTarget;

    SkPage(Context context, LinearLayout container, ScrollView scroll) {
        this.context = context;
        this.container = container;
        this.scroll = scroll;
        this.prefs = PreferenceManager.getDefaultSharedPreferences(context);
        this.custom = CustomThemeColors.isCustomTheme(context);
    }

    static boolean isPageKey(String key) {
        return PREF_ORDER.equals(key) || PREF_OPEN.equals(key);
    }

    // --- colours: the roles under the Custom theme, the theme's own otherwise ---

    int c(int res) {
        return color(context, res);
    }

    static int color(Context context, int res) {
        if (CustomThemeColors.isCustomTheme(context))
            return CustomThemeColors.color(context, res);
        CustomThemeColors.Entry entry = CustomThemeColors.entry(res);
        // A colour that carries a meaning of its own is kept
        if (entry != null && entry.parentRes == 0 &&
                res != R.color.customColorBackground &&
                res != R.color.customColorAccent &&
                res != R.color.customColorTextPrimary &&
                res != R.color.customColorNote)
            return entry.defaultColor;
        return Helper.resolveColor(context, android.R.attr.textColorPrimary);
    }

    static int dp(Context context, float value) {
        return SkWidgets.dp(context, value);
    }

    private int dp(float value) {
        return dp(context, value);
    }

    // --- sections ---

    void add(String key, CharSequence title, int iconRes, int colorRes, Builder builder) {
        Sec sec = new Sec();
        sec.key = key;
        sec.title = title;
        sec.iconRes = iconRes;
        sec.colorRes = colorRes;
        sec.builder = builder;
        all.add(sec);
    }

    private Sec find(String key) {
        for (Sec sec : all)
            if (sec.key.equals(key))
                return sec;
        return null;
    }

    // The stored order, with every section it does not know put where the
    // default order has it; the app language goes first
    private List<Sec> ordered() {
        List<Sec> result = new ArrayList<>();
        String stored = prefs.getString(PREF_ORDER, null);
        if (!TextUtils.isEmpty(stored))
            for (String key : stored.split(",")) {
                Sec sec = find(key);
                if (sec != null && !result.contains(sec))
                    result.add(sec);
            }
        for (int i = 0; i < all.size(); i++) {
            Sec sec = all.get(i);
            if (result.contains(sec))
                continue;
            if ("language".equals(sec.key) || i == 0)
                result.add(0, sec);
            else {
                int at = result.indexOf(all.get(i - 1));
                result.add(at < 0 ? result.size() : at + 1, sec);
            }
        }
        return result;
    }

    private Set<String> open() {
        String stored = prefs.getString(PREF_OPEN, "");
        return new HashSet<>(TextUtils.isEmpty(stored)
                ? new ArrayList<String>() : Arrays.asList(stored.split(",")));
    }

    private void setOpen(Sec sec, boolean open) {
        Set<String> set = open();
        if (open)
            set.add(sec.key);
        else
            set.remove(sec.key);
        prefs.edit().putString(PREF_OPEN, TextUtils.join(",", set)).apply();

        if (open && !sec.built) {
            sec.built = true;
            try {
                sec.builder.build(sec.body);
            } catch (Throwable ex) {
                Log.e(ex);
            }
        }
        sec.body.setVisibility(open ? View.VISIBLE : View.GONE);
        sec.chevron.setText(open ? "⌄" : "›");
    }

    void resetOrder() {
        prefs.edit().remove(PREF_ORDER).apply();
        placeSections();
        fillIndex();
    }

    // Builds the chip index and every section below what the container holds
    void build() {
        index = new Flow(context, dp(6), dp(6));
        LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        ilp.setMargins(dp(16), dp(8), dp(16), dp(10));
        container.addView(index, ilp);
        index.setOnDragListener(new View.OnDragListener() {
            @Override
            public boolean onDrag(View v, DragEvent event) {
                return SkPage.this.onDrag(event);
            }
        });

        Set<String> open = open();
        for (final Sec sec : all) {
            sec.block = new LinearLayout(context);
            sec.block.setOrientation(LinearLayout.VERTICAL);

            View divider = new View(context);
            divider.setBackgroundColor(c(R.color.customColorMenuDivider));
            sec.block.addView(divider, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, 1));

            LinearLayout header = new LinearLayout(context);
            header.setOrientation(LinearLayout.HORIZONTAL);
            header.setGravity(Gravity.CENTER_VERTICAL);
            header.setPadding(dp(16), dp(9), dp(16), dp(7));

            TextView title = new TextView(context);
            title.setText(sec.title);
            title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
            title.setTypeface(Typeface.DEFAULT_BOLD);
            title.setTextColor(c(R.color.customColorPageHeading));
            title.setPaintFlags(title.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
            SkWidgets.labelIcon(title, sec.iconRes, c(sec.colorRes), 18);
            header.addView(title, new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

            sec.chevron = new TextView(context);
            sec.chevron.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            sec.chevron.setTypeface(Typeface.DEFAULT_BOLD);
            sec.chevron.setTextColor(c(R.color.customColorPageHeading));
            header.addView(sec.chevron);
            sec.block.addView(header);

            sec.body = new LinearLayout(context);
            sec.body.setOrientation(LinearLayout.VERTICAL);
            sec.body.setPadding(dp(28), 0, dp(16), dp(10));
            sec.block.addView(sec.body);

            header.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    setOpen(sec, sec.body.getVisibility() != View.VISIBLE);
                }
            });

            setOpen(sec, open.contains(sec.key));
        }

        placeSections();
        fillIndex();
    }

    private void placeSections() {
        for (Sec sec : all)
            container.removeView(sec.block);
        for (Sec sec : ordered())
            container.addView(sec.block, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
    }

    // --- the chip index ---

    private void fillIndex() {
        index.removeAllViews();
        for (final Sec sec : ordered()) {
            final TextView chip = new TextView(context);
            chip.setText(sec.title);
            chip.setTag(sec.key);
            chip.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
            chip.setTextColor(c(R.color.customColorChipText));
            chip.setSingleLine(true);
            chip.setPadding(dp(10), dp(5), dp(11), dp(5));
            chip.setBackground(Pills.drawable(context, c(R.color.customColorChipFrame), false));
            SkWidgets.labelIcon(chip, sec.iconRes, c(sec.colorRes), 0);
            chip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    setOpen(sec, true);
                    scroll.post(new Runnable() {
                        @Override
                        public void run() {
                            scroll.smoothScrollTo(0, container.getTop() + sec.block.getTop());
                        }
                    });
                }
            });
            chip.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    dragged = v;
                    lastTarget = null;
                    View.DragShadowBuilder shadow = new View.DragShadowBuilder(v);
                    boolean started;
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N)
                        started = v.startDragAndDrop(null, shadow, v, 0);
                    else
                        started = v.startDrag(null, shadow, v, 0);
                    if (started)
                        v.setAlpha(0.3f);
                    else
                        dragged = null;
                    return true;
                }
            });
            index.addView(chip);
        }
    }

    private boolean onDrag(DragEvent event) {
        if (dragged == null)
            return false;
        switch (event.getAction()) {
            case DragEvent.ACTION_DRAG_STARTED:
                return true;

            case DragEvent.ACTION_DRAG_LOCATION:
                View target = null;
                Rect r = new Rect();
                for (int i = 0; i < index.getChildCount(); i++) {
                    View child = index.getChildAt(i);
                    child.getHitRect(r);
                    if (r.contains((int) event.getX(), (int) event.getY())) {
                        target = child;
                        break;
                    }
                }
                // The chips move under the finger. A chip that just gave way
                // is not swapped back while the finger is still over it.
                if (target == null || target == dragged)
                    lastTarget = null;
                else if (target != lastTarget) {
                    int at = index.indexOfChild(target);
                    index.removeView(dragged);
                    index.addView(dragged, at);
                    lastTarget = target;
                }
                return true;

            case DragEvent.ACTION_DROP:
                return true;

            case DragEvent.ACTION_DRAG_ENDED:
                final View done = dragged;
                dragged = null;
                lastTarget = null;
                done.setAlpha(1f);
                List<String> keys = new ArrayList<>();
                for (int i = 0; i < index.getChildCount(); i++)
                    keys.add((String) index.getChildAt(i).getTag());
                prefs.edit().putString(PREF_ORDER, TextUtils.join(",", keys)).apply();
                container.post(new Runnable() {
                    @Override
                    public void run() {
                        placeSections();
                    }
                });
                return true;

            default:
                return true;
        }
    }

    // A wrapping row of children, each as wide as its content
    private static class Flow extends ViewGroup {
        private final int hGap;
        private final int vGap;

        Flow(Context context, int hGap, int vGap) {
            super(context);
            this.hGap = hGap;
            this.vGap = vGap;
        }

        @Override
        protected void onMeasure(int widthSpec, int heightSpec) {
            int width = MeasureSpec.getSize(widthSpec);
            int x = 0, y = 0, line = 0;
            for (int i = 0; i < getChildCount(); i++) {
                View child = getChildAt(i);
                child.measure(MeasureSpec.makeMeasureSpec(width, MeasureSpec.AT_MOST),
                        MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED));
                if (x > 0 && x + child.getMeasuredWidth() > width) {
                    x = 0;
                    y += line + vGap;
                    line = 0;
                }
                x += child.getMeasuredWidth() + hGap;
                line = Math.max(line, child.getMeasuredHeight());
            }
            setMeasuredDimension(width, y + line);
        }

        @Override
        protected void onLayout(boolean changed, int l, int t, int r, int b) {
            int width = r - l;
            int x = 0, y = 0, line = 0;
            for (int i = 0; i < getChildCount(); i++) {
                View child = getChildAt(i);
                int w = child.getMeasuredWidth();
                int h = child.getMeasuredHeight();
                if (x > 0 && x + w > width) {
                    x = 0;
                    y += line + vGap;
                    line = 0;
                }
                child.layout(x, y, x + w, y + h);
                x += w + hGap;
                line = Math.max(line, h);
            }
        }
    }

    // --- rows ---

    // A row that does something when tapped: an outlined pill as wide as its
    // label, its icon inside, a chevron when it opens something, and its
    // explanation beneath, with the dim gold rule down the left of both
    static TextView pill(LinearLayout parent, CharSequence title, CharSequence desc,
                         boolean main, boolean opens, boolean destructive,
                         int iconRes, int roleRes, View.OnClickListener onClick) {
        Context context = parent.getContext();

        LinearLayout row = new LinearLayout(context);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(0, dp(context, 3), 0, dp(context, 3));
        if (desc != null)
            ruled(row);

        int frame = color(context, destructive ? R.color.customColorButtonDelete
                : main ? R.color.customColorButtonMainFrame : R.color.customColorButtonFrame);
        int text = color(context, destructive ? R.color.customColorButtonDelete
                : main ? R.color.customColorButtonMainText : R.color.customColorButtonText);

        TextView pill = new TextView(context);
        pill.setText(opens ? title + "  ›" : title);
        pill.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        pill.setTypeface(main ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        pill.setTextColor(text);
        pill.setGravity(Gravity.CENTER_VERTICAL);
        pill.setPadding(dp(context, 14), dp(context, 9), dp(context, 16), dp(context, 9));
        pill.setBackground(Pills.drawable(context, frame, main));
        pill.setClickable(true);
        pill.setOnClickListener(onClick);
        if (iconRes != 0)
            SkWidgets.labelIcon(pill, iconRes, destructive ? frame : color(context, roleRes), 18);
        row.addView(pill, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        if (desc != null) {
            TextView tv = note(context, desc);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.topMargin = dp(context, 3);
            lp.leftMargin = dp(context, 14);
            row.addView(tv, lp);
        }

        parent.addView(row, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return pill;
    }

    // An explanation: dim gold, smaller, never grey
    static TextView note(Context context, CharSequence text) {
        TextView tv = new TextView(context);
        tv.setText(text);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        tv.setTextColor(color(context, R.color.customColorNote));
        return tv;
    }

    // Gives a block the thin dim gold rule down its left edge
    static void ruled(View block) {
        Context context = block.getContext();
        block.setBackground(new LeftRule(dp(context, 2), color(context, R.color.customColorNote)));
        block.setPadding(dp(context, 12), block.getPaddingTop(),
                block.getPaddingRight(), block.getPaddingBottom());
    }

    private static class LeftRule extends Drawable {
        private final Paint paint = new Paint();
        private final int width;

        LeftRule(int width, int color) {
            this.width = width;
            paint.setColor(color);
        }

        @Override
        public void draw(@NonNull Canvas canvas) {
            Rect b = getBounds();
            canvas.drawRect(b.left, b.top, b.left + width, b.bottom, paint);
        }

        @Override
        public void setAlpha(int alpha) {
        }

        @Override
        public void setColorFilter(ColorFilter filter) {
        }

        @Override
        public int getOpacity() {
            return PixelFormat.TRANSLUCENT;
        }
    }

    // A colour role: its label, a reset mark while it is set, and its swatch.
    // A tap opens the colour picker, a long-press puts the role back to its default.
    static void swatch(LinearLayout parent, final CustomThemeColors.Entry entry) {
        final Context context = parent.getContext();
        final SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);

        LinearLayout row = new LinearLayout(context);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(context, 2), 0, dp(context, 2));

        TextView label = new TextView(context);
        label.setText(entry.labelRes);
        label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        label.setTextColor(color(context, R.color.customColorTextPrimary));
        SkWidgets.labelIcon(label, R.drawable.twotone_palette_24,
                color(context, R.color.customColorMenuView), 18);
        row.addView(label, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        final TextView reset = new TextView(context);
        reset.setText("↺");
        reset.setContentDescription(context.getString(R.string.sk_page_reset_role));
        reset.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
        reset.setTextColor(color(context, R.color.customColorNote));
        reset.setPadding(dp(context, 12), 0, dp(context, 12), 0);
        reset.setVisibility(CustomThemeColors.isSet(context, entry) ? View.VISIBLE : View.INVISIBLE);
        row.addView(reset);

        final GradientDrawable fill = new GradientDrawable();
        fill.setShape(GradientDrawable.RECTANGLE);
        fill.setCornerRadius(dp(context, 6));
        fill.setColor(CustomThemeColors.getEffectiveColor(context, entry));
        fill.setStroke(dp(context, 1), color(context, R.color.customColorNote));
        View swatch = new View(context);
        swatch.setBackground(fill);
        row.addView(swatch, new LinearLayout.LayoutParams(dp(context, 44), dp(context, 28)));

        final Runnable clear = new Runnable() {
            @Override
            public void run() {
                CustomThemeColors.reset(context, entry);
                reset.setVisibility(View.INVISIBLE);
                fill.setColor(CustomThemeColors.getEffectiveColor(context, entry));
            }
        };
        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear.run();
            }
        });
        row.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                clear.run();
                return true;
            }
        });
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ColorPickerDialogBuilder
                        .with(context)
                        .setTitle(entry.labelRes)
                        .initialColor(CustomThemeColors.getEffectiveColor(context, entry))
                        .showColorEdit(true)
                        .setColorEditTextColor(Helper.resolveColor(context, android.R.attr.editTextColor))
                        .wheelType(ColorPickerView.WHEEL_TYPE.FLOWER)
                        .density(6)
                        .lightnessSliderOnly()
                        .setPositiveButton(android.R.string.ok, new ColorPickerClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int selectedColor, Integer[] allColors) {
                                prefs.edit().putInt(entry.prefKey, selectedColor).apply();
                                fill.setColor(selectedColor);
                                reset.setVisibility(View.VISIBLE);
                            }
                        })
                        .setNegativeButton(R.string.title_reset, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                clear.run();
                            }
                        })
                        .build()
                        .show();
            }
        });

        parent.addView(row, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
    }

    // A small heading inside a section
    static void subHeading(LinearLayout parent, CharSequence text) {
        Context context = parent.getContext();
        TextView tv = new TextView(context);
        tv.setText(text);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setTextColor(color(context, R.color.customColorPageHeading));
        tv.setPaintFlags(tv.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(context, 10);
        lp.bottomMargin = dp(context, 2);
        parent.addView(tv, lp);
    }
}
