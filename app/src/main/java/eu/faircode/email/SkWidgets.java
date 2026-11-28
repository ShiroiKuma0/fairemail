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
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.widget.CompoundButtonCompat;

import java.util.Locale;

// shiroikuma fork: the widgets of the Custom theme other than buttons (Pills)
// and menu rows (PillMenuItemView). Everything is drawn in code from the
// colour roles, so it follows the UI page. Called from the view inflater,
// which every inflated widget of the app passes through.
final class SkWidgets {
    private SkWidgets() {
    }

    static int color(Context context, int res) {
        return CustomThemeColors.color(context, res);
    }

    static int dp(Context context, float value) {
        return Math.max(1, Math.round(value * context.getResources().getDisplayMetrics().density));
    }

    // A rounded panel: a ground with a frame round it
    static GradientDrawable panel(Context context, int ground, int frame, float frameDp, float radiusDp) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.RECTANGLE);
        d.setColor(ground);
        d.setCornerRadius(radiusDp * context.getResources().getDisplayMetrics().density);
        d.setStroke(dp(context, frameDp), frame);
        return d;
    }

    // --- Switches: an outlined pill with a solid dot, never filled ---

    private static final int TRACK_W = 52;
    private static final int TRACK_H = 28;

    static void styleSwitch(SwitchCompat sw) {
        Context context = sw.getContext();
        int onTrack = color(context, R.color.customColorSwitchOnTrack);
        int onDot = color(context, R.color.customColorSwitchOnDot);
        int offTrack = color(context, R.color.customColorSwitchOffTrack);
        int offDot = color(context, R.color.customColorSwitchOffDot);

        StateListDrawable track = new StateListDrawable();
        track.addState(new int[]{-android.R.attr.state_enabled, android.R.attr.state_checked}, track(context, dim(onTrack)));
        track.addState(new int[]{-android.R.attr.state_enabled}, track(context, dim(offTrack)));
        track.addState(new int[]{android.R.attr.state_checked}, track(context, onTrack));
        track.addState(new int[]{}, track(context, offTrack));

        StateListDrawable thumb = new StateListDrawable();
        thumb.addState(new int[]{-android.R.attr.state_enabled, android.R.attr.state_checked}, dot(context, dim(onDot)));
        thumb.addState(new int[]{-android.R.attr.state_enabled}, dot(context, dim(offDot)));
        thumb.addState(new int[]{android.R.attr.state_checked}, dot(context, onDot));
        thumb.addState(new int[]{}, dot(context, offDot));

        sw.setThumbTintList(null);
        sw.setTrackTintList(null);
        sw.setTrackDrawable(track);
        sw.setThumbDrawable(thumb);
        sw.setSwitchMinWidth(dp(context, TRACK_W));
        sw.setThumbTextPadding(0);
        sw.setSplitTrack(false);
    }

    private static int dim(int color) {
        return ColorUtils.setAlphaComponent(color, Math.round(Color.alpha(color) * 0.38f));
    }

    private static Drawable track(Context context, int color) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.RECTANGLE);
        d.setColor(Color.TRANSPARENT);
        d.setCornerRadius(dp(context, TRACK_H));
        d.setStroke(dp(context, 2), color);
        d.setSize(dp(context, TRACK_W), dp(context, TRACK_H));
        return d;
    }

    // The dot sits in a box half the track wide and as tall as the track,
    // centred by layer insets. An InsetDrawable would not do: a SwitchCompat
    // takes its insets for optical insets and shrinks the track by them.
    private static Drawable dot(Context context, int color) {
        int w = dp(context, TRACK_W / 2f);
        int h = dp(context, TRACK_H);
        int size = Math.round(h * 0.46f);
        GradientDrawable oval = new GradientDrawable();
        oval.setShape(GradientDrawable.OVAL);
        oval.setColor(color);
        oval.setSize(size, size);
        LayerDrawable layer = new LayerDrawable(new Drawable[]{oval});
        int ih = (w - size) / 2;
        int iv = (h - size) / 2;
        layer.setLayerInset(0, ih, iv, w - size - ih, h - size - iv);
        return layer;
    }

    // --- Selection marks: check boxes and radio buttons keep their shape ---

    static void styleMark(CompoundButton button, boolean radio) {
        Context context = button.getContext();
        int on = color(context, radio ? R.color.customColorRadioOn : R.color.customColorCheckOn);
        int off = color(context, radio ? R.color.customColorRadioOff : R.color.customColorCheckOff);
        CompoundButtonCompat.setButtonTintList(button, new ColorStateList(
                new int[][]{
                        new int[]{-android.R.attr.state_enabled, android.R.attr.state_checked},
                        new int[]{-android.R.attr.state_enabled},
                        new int[]{android.R.attr.state_checked},
                        new int[]{}
                },
                new int[]{dim(on), dim(off), on, off}));
    }

    // --- Floating buttons: an outlined ring, never a filled disc ---

    static void styleFab(View fab) {
        Context context = fab.getContext();
        GradientDrawable ring = new GradientDrawable();
        ring.setShape(GradientDrawable.OVAL);
        ring.setColor(Color.TRANSPARENT);
        ring.setStroke(dp(context, 2), color(context, R.color.customColorFabFrame));
        fab.setForeground(ring);
        fab.setBackgroundTintList(ColorStateList.valueOf(color(context, R.color.customColorFabBackground)));
        if (fab instanceof ImageView)
            ((ImageView) fab).setImageTintList(ColorStateList.valueOf(color(context, R.color.customColorFabForeground)));
    }

    // --- Row icons: every switch row gets an icon coloured by what it does ---

    // First match wins: a part of the id name, the icon, the colour role
    private static final Object[][] ROW_ICONS = new Object[][]{
            {"delete", R.drawable.twotone_delete_24, R.color.customColorMenuDelete},
            {"trash", R.drawable.twotone_delete_24, R.color.customColorMenuDelete},
            {"expunge", R.drawable.twotone_delete_forever_24, R.color.customColorMenuDelete},
            {"purge", R.drawable.twotone_delete_forever_24, R.color.customColorMenuDelete},
            {"discard", R.drawable.twotone_delete_24, R.color.customColorMenuDelete},
            {"encrypt", R.drawable.twotone_lock_24, R.color.customColorMenuBlock},
            {"sign", R.drawable.twotone_security_24, R.color.customColorMenuBlock},
            {"pgp", R.drawable.twotone_vpn_key_24, R.color.customColorMenuBlock},
            {"smime", R.drawable.twotone_vpn_key_24, R.color.customColorMenuBlock},
            {"secure", R.drawable.twotone_security_24, R.color.customColorMenuBlock},
            {"biometric", R.drawable.twotone_fingerprint_24, R.color.customColorMenuBlock},
            {"password", R.drawable.twotone_password_24, R.color.customColorMenuBlock},
            {"auth", R.drawable.twotone_lock_24, R.color.customColorMenuBlock},
            {"incognito", R.drawable.twotone_visibility_off_24, R.color.customColorMenuBlock},
            {"block", R.drawable.twotone_report_24, R.color.customColorMenuBlock},
            {"track", R.drawable.twotone_report_24, R.color.customColorMenuBlock},
            {"junk", R.drawable.twotone_report_24, R.color.customColorMenuBlock},
            {"spam", R.drawable.twotone_report_24, R.color.customColorMenuBlock},
            {"safe", R.drawable.twotone_security_24, R.color.customColorMenuBlock},
            {"confirm", R.drawable.twotone_help_24, R.color.customColorMenuBlock},
            {"disconnect", R.drawable.twotone_report_24, R.color.customColorMenuBlock},
            {"notif", R.drawable.twotone_notifications_24, R.color.customColorMenuView},
            {"badge", R.drawable.twotone_notifications_24, R.color.customColorMenuView},
            {"sound", R.drawable.twotone_audiotrack_24, R.color.customColorMenuView},
            {"wear", R.drawable.twotone_watch_24, R.color.customColorMenuView},
            {"sync", R.drawable.twotone_sync_24, R.color.customColorMenuConnect},
            {"poll", R.drawable.twotone_sync_24, R.color.customColorMenuConnect},
            {"connect", R.drawable.twotone_cloud_24, R.color.customColorMenuConnect},
            {"metered", R.drawable.twotone_cloud_24, R.color.customColorMenuConnect},
            {"roaming", R.drawable.twotone_flight_24, R.color.customColorMenuConnect},
            {"download", R.drawable.twotone_cloud_download_24, R.color.customColorMenuConnect},
            {"vpn", R.drawable.twotone_cloud_24, R.color.customColorMenuConnect},
            {"ssl", R.drawable.twotone_cloud_24, R.color.customColorMenuConnect},
            {"tcp", R.drawable.twotone_cloud_24, R.color.customColorMenuConnect},
            {"dns", R.drawable.twotone_dns_24, R.color.customColorMenuConnect},
            {"update", R.drawable.twotone_update_24, R.color.customColorMenuConnect},
            {"reply", R.drawable.twotone_reply_24, R.color.customColorMenuMessage},
            {"quote", R.drawable.twotone_format_quote_24, R.color.customColorMenuMessage},
            {"compose", R.drawable.twotone_edit_24, R.color.customColorMenuMessage},
            {"draft", R.drawable.twotone_drafts_24, R.color.customColorMenuMessage},
            {"send", R.drawable.twotone_send_24, R.color.customColorMenuMessage},
            {"signature", R.drawable.twotone_gesture_24, R.color.customColorMenuMessage},
            {"forward", R.drawable.twotone_forward_24, R.color.customColorMenuMessage},
            {"contact", R.drawable.twotone_person_24, R.color.customColorMenuContact},
            {"sender", R.drawable.twotone_person_24, R.color.customColorMenuContact},
            {"identit", R.drawable.twotone_person_24, R.color.customColorMenuContact},
            {"avatar", R.drawable.twotone_account_circle_24, R.color.customColorMenuContact},
            {"gravatar", R.drawable.twotone_account_circle_24, R.color.customColorMenuContact},
            {"favicon", R.drawable.twotone_account_circle_24, R.color.customColorMenuContact},
            {"bimi", R.drawable.twotone_account_circle_24, R.color.customColorMenuContact},
            {"share", R.drawable.twotone_share_24, R.color.customColorMenuShare},
            {"export", R.drawable.twotone_save_alt_24, R.color.customColorMenuShare},
            {"backup", R.drawable.twotone_save_alt_24, R.color.customColorMenuShare},
            {"copy", R.drawable.twotone_file_copy_24, R.color.customColorMenuShare},
            {"print", R.drawable.twotone_print_24, R.color.customColorMenuShare},
            {"automation", R.drawable.twotone_smart_toy_24, R.color.customColorMenuShare},
            {"debug", R.drawable.twotone_bug_report_24, R.color.customColorMenuView},
            {"log", R.drawable.twotone_bug_report_24, R.color.customColorMenuView},
            {"crash", R.drawable.twotone_bug_report_24, R.color.customColorMenuView},
            {"experiment", R.drawable.twotone_science_24, R.color.customColorMenuView},
            {"color", R.drawable.twotone_palette_24, R.color.customColorMenuView},
            {"theme", R.drawable.twotone_palette_24, R.color.customColorMenuView},
            {"font", R.drawable.twotone_format_size_24, R.color.customColorMenuView},
            {"image", R.drawable.twotone_image_24, R.color.customColorMenuView},
            {"attach", R.drawable.twotone_attachment_24, R.color.customColorMenuView},
            {"folder", R.drawable.twotone_folder_24, R.color.customColorMenuView},
            {"swipe", R.drawable.twotone_swipe_24, R.color.customColorMenuView},
            {"search", R.drawable.twotone_search_24, R.color.customColorMenuView},
            {"star", R.drawable.twotone_star_24, R.color.customColorMenuView},
            {"translate", R.drawable.twotone_translate_24, R.color.customColorMenuView},
            {"language", R.drawable.twotone_language_24, R.color.customColorMenuView},
            {"show", R.drawable.twotone_visibility_24, R.color.customColorMenuView},
            {"hide", R.drawable.twotone_visibility_off_24, R.color.customColorMenuView},
            {"help", R.drawable.twotone_help_24, R.color.customColorMenuView},
            {"info", R.drawable.twotone_info_24, R.color.customColorMenuView},
            {"faq", R.drawable.twotone_help_24, R.color.customColorMenuView},
            {"reset", R.drawable.twotone_restart_alt_24, R.color.customColorMenuConnect},
            {"clear", R.drawable.twotone_clear_all_24, R.color.customColorMenuDelete},
            {"import", R.drawable.twotone_file_upload_24, R.color.customColorMenuShare},
            {"manage", R.drawable.twotone_settings_24, R.color.customColorMenuView},
            {"setting", R.drawable.twotone_settings_24, R.color.customColorMenuView},
            {"account", R.drawable.twotone_account_circle_24, R.color.customColorMenuContact},
            {"check", R.drawable.twotone_check_24, R.color.customColorMenuConnect},
            {"test", R.drawable.twotone_science_24, R.color.customColorMenuView},
            {"save", R.drawable.twotone_save_alt_24, R.color.customColorMenuShare},
            {"select", R.drawable.twotone_list_24, R.color.customColorMenuView},
            {"permission", R.drawable.twotone_security_24, R.color.customColorMenuBlock},
            {"battery", R.drawable.twotone_bolt_24, R.color.customColorMenuView},
            {"data", R.drawable.twotone_data_saver_off_24, R.color.customColorMenuConnect},
            {"time", R.drawable.twotone_timelapse_24, R.color.customColorMenuView},
            {"day", R.drawable.twotone_event_24, R.color.customColorMenuView},
            {"size", R.drawable.twotone_format_size_24, R.color.customColorMenuView},
            {"sort", R.drawable.twotone_sort_24, R.color.customColorMenuView},
            {"browser", R.drawable.twotone_open_in_new_24, R.color.customColorMenuView},
            {"start", R.drawable.twotone_home_24, R.color.customColorMenuView},
    };

    // --- What an activity gets as a whole: themed long-press hints, and icons
    // on the dropdown rows of the settings tabs ---

    static void watch(final android.app.Activity activity) {
        try {
            if (!CustomThemeColors.isCustomTheme(activity))
                return;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                final View decor = activity.getWindow().getDecorView();
                decor.getViewTreeObserver().addOnGlobalLayoutListener(
                        new android.view.ViewTreeObserver.OnGlobalLayoutListener() {
                            @Override
                            public void onGlobalLayout() {
                                try {
                                    adoptTooltips(decor);
                                } catch (Throwable ex) {
                                    Log.w(ex);
                                }
                            }
                        });
            }
            if (activity instanceof androidx.fragment.app.FragmentActivity)
                ((androidx.fragment.app.FragmentActivity) activity).getSupportFragmentManager()
                        .registerFragmentLifecycleCallbacks(
                                new androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks() {
                                    @Override
                                    public void onFragmentViewCreated(
                                            @NonNull androidx.fragment.app.FragmentManager fm,
                                            @NonNull androidx.fragment.app.Fragment f,
                                            @NonNull View v, android.os.Bundle state) {
                                        try {
                                            if (f.getClass().getSimpleName().startsWith("FragmentOptions"))
                                                dropdownLabels(v);
                                        } catch (Throwable ex) {
                                            Log.w(ex);
                                        }
                                    }
                                }, true);
        } catch (Throwable ex) {
            Log.e(ex);
        }
    }

    // The platform's long-press hint takes its frame from theme attributes
    // that are not public, so it cannot be themed: every view that carries a
    // hint hands it to a small popup in the toast roles instead. As on the
    // platform, a long-press action of the view itself comes first, and the
    // hint shows when that action does not take the long-press. The listener
    // a view has can only be read by reflection; where that is refused, a
    // view with a listener of its own keeps it and shows no hint.
    private static java.lang.reflect.Field fieldInfo;
    private static java.lang.reflect.Field fieldLong;
    private static boolean noReflection = false;

    private static View.OnLongClickListener listenerOf(View view) throws Throwable {
        if (fieldInfo == null) {
            fieldInfo = View.class.getDeclaredField("mListenerInfo");
            fieldInfo.setAccessible(true);
        }
        Object info = fieldInfo.get(view);
        if (info == null)
            return null;
        if (fieldLong == null) {
            fieldLong = info.getClass().getDeclaredField("mOnLongClickListener");
            fieldLong.setAccessible(true);
        }
        return (View.OnLongClickListener) fieldLong.get(info);
    }

    private static class Hint implements View.OnLongClickListener {
        private final View.OnLongClickListener inner;

        Hint(View.OnLongClickListener inner) {
            this.inner = inner;
        }

        @Override
        public boolean onLongClick(View v) {
            if (inner != null && inner.onLongClick(v))
                return true;
            Object hint = v.getTag(R.id.sk_tooltip_text);
            if (hint instanceof CharSequence)
                showTooltip(v, (CharSequence) hint);
            return true;
        }
    }

    @androidx.annotation.RequiresApi(android.os.Build.VERSION_CODES.O)
    private static void adoptTooltips(View view) {
        CharSequence text = view.getTooltipText();
        if (text != null) {
            view.setTooltipText(null);
            view.setTag(R.id.sk_tooltip_text, text);
        }
        if (view.getTag(R.id.sk_tooltip_text) != null) {
            boolean done = false;
            if (!noReflection)
                try {
                    // Also catches a listener the app set after the hint was adopted
                    View.OnLongClickListener now = listenerOf(view);
                    if (!(now instanceof Hint))
                        view.setOnLongClickListener(new Hint(now));
                    done = true;
                } catch (Throwable ex) {
                    noReflection = true;
                    Log.w(ex);
                }
            if (!done && view.getTag(R.id.sk_tooltip_set) == null) {
                view.setTag(R.id.sk_tooltip_set, Boolean.TRUE);
                boolean own = (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R &&
                        view.hasOnLongClickListeners());
                if (!own)
                    view.setOnLongClickListener(new Hint(null));
            }
        }
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup group = (android.view.ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++)
                adoptTooltips(group.getChildAt(i));
        }
    }

    private static void showTooltip(View anchor, CharSequence text) {
        Context context = anchor.getContext();
        TextView hint = new TextView(context);
        hint.setText(text);
        hint.setMaxLines(1);
        hint.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 14);
        hint.setTextColor(color(context, R.color.customColorToastText));
        hint.setPadding(dp(context, 12), dp(context, 6), dp(context, 12), dp(context, 6));
        hint.setBackground(panel(context,
                color(context, R.color.customColorToastGround),
                color(context, R.color.customColorToastFrame), 1.25f, 8));
        hint.measure(View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
        final android.widget.PopupWindow popup = new android.widget.PopupWindow(hint,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
                android.view.ViewGroup.LayoutParams.WRAP_CONTENT);
        popup.setTouchable(false);
        try {
            popup.showAsDropDown(anchor,
                    (anchor.getWidth() - hint.getMeasuredWidth()) / 2, dp(context, 4));
        } catch (Throwable ex) {
            return;
        }
        anchor.postDelayed(new Runnable() {
            @Override
            public void run() {
                try {
                    if (popup.isShowing())
                        popup.dismiss();
                } catch (Throwable ignored) {
                }
            }
        }, 2500L);
    }

    // A dropdown is a control, so its row stays plain; the label before it
    // gets the icon of the row
    private static void dropdownLabels(View view) {
        if (!(view instanceof android.view.ViewGroup))
            return;
        android.view.ViewGroup group = (android.view.ViewGroup) view;
        for (int i = 0; i < group.getChildCount(); i++) {
            View child = group.getChildAt(i);
            if (child instanceof android.widget.Spinner) {
                for (int j = i - 1; j >= 0 && j >= i - 2; j--) {
                    View before = group.getChildAt(j);
                    if (before instanceof TextView &&
                            !(before instanceof android.widget.Button) &&
                            !(before instanceof android.widget.EditText) &&
                            ((TextView) before).length() > 0) {
                        rowIcon((TextView) before, R.drawable.twotone_list_24);
                        break;
                    }
                }
            } else
                dropdownLabels(child);
        }
    }

    static void rowIcon(TextView row) {
        rowIcon(row, R.drawable.twotone_settings_24);
    }

    static void rowIcon(TextView row, int fallback) {
        if (row.getId() == View.NO_ID)
            return;
        Drawable[] existing = row.getCompoundDrawablesRelative();
        if (existing[0] != null || existing[2] != null)
            return;
        Context context = row.getContext();
        String name;
        try {
            name = context.getResources().getResourceEntryName(row.getId()).toLowerCase(Locale.ROOT);
        } catch (Throwable ex) {
            return;
        }
        int icon = fallback;
        int role = R.color.customColorMenuView;
        for (Object[] entry : ROW_ICONS)
            if (name.contains((String) entry[0])) {
                icon = (Integer) entry[1];
                role = (Integer) entry[2];
                break;
            }
        labelIcon(row, icon, color(context, role), 18);
    }

    // The icon of a label: as tall as the label's text line (1.25 times the
    // text size, never under the floor), at the start of the label, centred
    // on its first line. Read again at every layout, so that a font or size
    // set later is followed.
    static void labelIcon(final TextView label, int iconRes, int tint, final float floorDp) {
        Drawable drawable = ContextCompat.getDrawable(label.getContext(), iconRes);
        if (drawable == null)
            return;
        drawable = drawable.mutate();
        drawable.setTint(tint);
        final FirstLine icon = new FirstLine(drawable, label);
        final Runnable size = new Runnable() {
            private int last = -1;

            @Override
            public void run() {
                int px = Math.max(Math.round(label.getTextSize() * 1.25f), dp(label.getContext(), floorDp));
                if (px == last)
                    return;
                last = px;
                icon.setBounds(0, 0, px, px);
                Drawable[] d = label.getCompoundDrawablesRelative();
                label.setCompoundDrawablePadding(px / 2);
                label.setCompoundDrawablesRelative(icon, d[1], d[2], d[3]);
            }
        };
        size.run();
        label.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int l, int t, int r, int b, int ol, int ot, int or, int ob) {
                size.run();
            }
        });
    }

    // Moves an icon from the middle of its label up to the first line
    private static class FirstLine extends DrawableWrapper {
        private final TextView label;

        FirstLine(@NonNull Drawable drawable, TextView label) {
            super(drawable);
            this.label = label;
        }

        @Override
        public void draw(@NonNull Canvas canvas) {
            int content = label.getHeight() - label.getCompoundPaddingTop() - label.getCompoundPaddingBottom();
            int line = label.getLineHeight();
            float shift = (label.getLineCount() > 1 && content > line ? (content - line) / 2f : 0);
            canvas.save();
            canvas.translate(0, -shift);
            super.draw(canvas);
            canvas.restore();
        }
    }

    // A 2 dp line down the right edge, for the border of the navigation menu
    static Drawable rightEdge(final Context context, final int color) {
        return new Drawable() {
            private final Paint paint = new Paint();

            @Override
            public void draw(@NonNull Canvas canvas) {
                paint.setColor(color);
                android.graphics.Rect b = getBounds();
                canvas.drawRect(b.right - dp(context, 2), b.top, b.right, b.bottom, paint);
            }

            @Override
            public void setAlpha(int alpha) {
            }

            @Override
            public void setColorFilter(android.graphics.ColorFilter filter) {
            }

            @Override
            public int getOpacity() {
                return android.graphics.PixelFormat.TRANSLUCENT;
            }
        };
    }
}
