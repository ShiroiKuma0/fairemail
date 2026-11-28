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

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceManager;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

// shiroikuma fork: "App language", the first section of the UI page, and its
// picker in the look of the black-yellow theme (settled 2026-11-27): 日本語 and
// English as two pinned pills that never scroll, then one framed box that
// scrolls by itself with "System default" first and the other listed
// languages by their own name, plain rows with hairlines, the current row in
// a thick pill, a bundled flag on every line (drawable-nodpi/sk_flag_*, Noto
// Color Emoji).
//
// There is no second stored value: this reads and writes the "language"
// preference of upstream (a BCP-47 tag, absent for the system default), which
// ApplicationEx.getLocalizedContext applies to every context and which the
// language spinner of the miscellaneous settings sets too.
class SkLanguage {
    private static final String PREF = "language";

    // The short list, written once: Japanese and English always, then every
    // language of which four fifths or more of the strings of upstream are
    // translated (measured against 1.2342). One row per language, not per
    // regional variant; two for Chinese, where the script differs. The tags
    // are those of the resource directories, which is what upstream stores.
    private static final String[] LISTED = new String[]{
            "ja-JP", "en-US",
            "az-AZ", "be-BY", "bg-BG", "bs-BA", "cs-CZ", "da-DK", "de-DE",
            "el-GR", "es-ES", "et-EE", "fi-FI", "fr-FR", "fy-NL", "hu-HU",
            "in-ID", "it-IT", "iw-IL", "ko-KR", "nl-NL", "pl-PL", "pt-PT",
            "ro-RO", "ru-RU", "sk-SK", "sl-SI", "sv-SE", "szl-PL", "tr-TR",
            "uk-UA", "zh-CN", "zh-TW"
    };

    private static final int PINNED = 2; // ja-JP and en-US

    private SkLanguage() {
    }

    /** The stored tag, or null for the system default. */
    @Nullable
    static String tag(Context context) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        String tag = prefs.getString(PREF, null);
        return (TextUtils.isEmpty(tag) ? null : tag);
    }

    /** The name of the language in force in its own language, or "System default". */
    @NonNull
    static String currentLabel(Context context) {
        String tag = tag(context);
        if (tag == null)
            return context.getString(R.string.sk_lang_system);
        Locale locale = shown(tag);
        String name = nameOf(locale);
        if ("zh".equals(locale.getLanguage())) {
            String country = locale.getDisplayCountry(locale);
            if (!country.isEmpty())
                return name + " (" + country + ")";
        }
        return name;
    }

    /** The short list of languages, Japanese first and English second. */
    @NonNull
    static List<String> listed() {
        return Collections.unmodifiableList(Arrays.asList(LISTED));
    }

    /** Whether a tag is one of the listed languages, however it is spelled (he/iw, id/in). */
    static boolean isListed(@Nullable String tag) {
        return (find(tag) != null);
    }

    /** Whether upstream's own language list keeps a tag: listed, or the one stored now. */
    static boolean keep(Context context, @Nullable String tag) {
        if (tag == null)
            return false;
        if (isListed(tag))
            return true;
        if (context == null)
            return false;
        String stored = tag(context);
        return (stored != null && key(stored).equals(key(tag)));
    }

    // The listed tag a tag stands for, or null
    @Nullable
    private static String find(@Nullable String tag) {
        if (TextUtils.isEmpty(tag))
            return null;
        String key = key(tag);
        for (String listed : LISTED)
            if (key(listed).equals(key))
                return listed;
        return null;
    }

    // Language and country of a tag in one spelling, for comparing only
    @NonNull
    private static String key(@NonNull String tag) {
        Locale locale = Locale.forLanguageTag(tag.replace('_', '-'));
        String language = locale.getLanguage();
        if ("he".equals(language))
            language = "iw";
        else if ("id".equals(language))
            language = "in";
        else if ("yi".equals(language))
            language = "ji";
        if (language.isEmpty())
            return tag.toLowerCase(Locale.ROOT);
        return language + "-" + locale.getCountry();
    }

    @NonNull
    private static String nameOf(@NonNull Locale locale) {
        String language = locale.getLanguage();
        // Not every system knows Silesian by name
        String name = locale.getDisplayLanguage(locale);
        if ("szl".equals(language) && (name.isEmpty() || name.equals(language)))
            name = "ślōnskŏ gŏdka";
        if (name.isEmpty())
            return locale.toLanguageTag();
        return name.substring(0, 1).toUpperCase(locale) + name.substring(1);
    }

    // The country a tag stands for, for showing only: its own, or the likely
    // country of a language stored without one (de -> DE, ja -> JP). What is
    // stored and applied stays the tag itself.
    @NonNull
    private static String countryOf(@NonNull String tag) {
        Locale locale = Locale.forLanguageTag(tag);
        if (!locale.getCountry().isEmpty())
            return locale.getCountry();
        String language = locale.getLanguage();
        // The likely country of Portuguese is Brazil; the one Portuguese row is of Portugal
        if ("pt".equals(language))
            return "PT";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N)
            try {
                String country = android.icu.util.ULocale.addLikelySubtags(
                        android.icu.util.ULocale.forLanguageTag(tag)).getCountry();
                if (country != null && !country.isEmpty())
                    return country;
            } catch (Throwable ex) {
                Log.w(ex);
            }
        // Below Android 7: the country of the first listed row of that language
        for (String listed : LISTED) {
            Locale l = Locale.forLanguageTag(listed);
            if (sameLanguage(l.getLanguage(), language))
                return l.getCountry();
        }
        return "";
    }

    private static boolean sameLanguage(@NonNull String a, @NonNull String b) {
        return key(a + "-XX").equals(key(b + "-XX"));
    }

    // The locale a row shows: that of the tag with its likely country filled in
    @NonNull
    private static Locale shown(@NonNull String tag) {
        Locale locale = Locale.forLanguageTag(tag);
        if (!locale.getCountry().isEmpty())
            return locale;
        String country = countryOf(tag);
        return (country.isEmpty() ? locale : new Locale(locale.getLanguage(), country));
    }

    // The bundled flag of the country of a tag; a globe where there is none.
    // By resource id on purpose: a lookup by name would not survive a
    // resource shrinker.
    private static int flagOf(@Nullable String tag) {
        if (tag == null)
            return R.drawable.sk_flag_globe;
        switch (countryOf(tag)) {
            case "JP":
                return R.drawable.sk_flag_jp;
            case "US":
                return R.drawable.sk_flag_us;
            case "AZ":
                return R.drawable.sk_flag_az;
            case "BY":
                return R.drawable.sk_flag_by;
            case "BG":
                return R.drawable.sk_flag_bg;
            case "BA":
                return R.drawable.sk_flag_ba;
            case "CZ":
                return R.drawable.sk_flag_cz;
            case "DK":
                return R.drawable.sk_flag_dk;
            case "DE":
                return R.drawable.sk_flag_de;
            case "GR":
                return R.drawable.sk_flag_gr;
            case "ES":
                return R.drawable.sk_flag_es;
            case "EE":
                return R.drawable.sk_flag_ee;
            case "FI":
                return R.drawable.sk_flag_fi;
            case "FR":
                return R.drawable.sk_flag_fr;
            case "NL":
                return R.drawable.sk_flag_nl;
            case "HU":
                return R.drawable.sk_flag_hu;
            case "ID":
                return R.drawable.sk_flag_id;
            case "IT":
                return R.drawable.sk_flag_it;
            case "IL":
                return R.drawable.sk_flag_il;
            case "KR":
                return R.drawable.sk_flag_kr;
            case "PL":
                return R.drawable.sk_flag_pl;
            case "PT":
                return R.drawable.sk_flag_pt;
            case "RO":
                return R.drawable.sk_flag_ro;
            case "RU":
                return R.drawable.sk_flag_ru;
            case "SK":
                return R.drawable.sk_flag_sk;
            case "SI":
                return R.drawable.sk_flag_si;
            case "SE":
                return R.drawable.sk_flag_se;
            case "TR":
                return R.drawable.sk_flag_tr;
            case "UA":
                return R.drawable.sk_flag_ua;
            case "CN":
                return R.drawable.sk_flag_cn;
            case "TW":
                return R.drawable.sk_flag_tw;
            default:
                return R.drawable.sk_flag_globe;
        }
    }

    /**
     * The picker: 日本語 and English as two full-width pills on top, outside
     * the scrolling part; under them one framed box that scrolls by itself,
     * "System default" first, then every other listed language by its own
     * name; one Cancel pill below. Choosing applies at once and closes.
     */
    static void showPicker(final Context context) {
        final String stored = tag(context);
        final String listedCurrent = find(stored);
        // null stands for "System default"; a language stored earlier that is
        // no longer listed stays in force and is shown as the current row
        final String current = (stored == null ? null : (listedCurrent == null ? stored : listedCurrent));

        List<String> rest = new ArrayList<>();
        for (int i = PINNED; i < LISTED.length; i++)
            rest.add(LISTED[i]);
        final Collator collator = Collator.getInstance(Locale.ROOT);
        Collections.sort(rest, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                int c = collator.compare(nameOf(shown(a)), nameOf(shown(b)));
                return (c != 0 ? c : a.compareTo(b));
            }
        });
        List<String> boxed = new ArrayList<>();
        boxed.add(null);
        boxed.addAll(rest);
        if (stored != null && listedCurrent == null)
            boxed.add(stored);

        final DisplayMetrics metrics = context.getResources().getDisplayMetrics();
        final float d = metrics.density;
        final int line = CustomThemeColors.color(context, R.color.customColorMenuDivider);
        final int frame = CustomThemeColors.color(context, R.color.customColorDialogFrame);

        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        LinearLayout content = new LinearLayout(context);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(d, 14), dp(d, 14), dp(d, 14), dp(d, 12));

        // The title, with the globe
        LinearLayout title = new LinearLayout(context);
        title.setOrientation(LinearLayout.HORIZONTAL);
        title.setGravity(Gravity.CENTER_VERTICAL);
        title.setPadding(dp(d, 6), 0, dp(d, 6), 0);
        ImageView globe = new ImageView(context);
        globe.setImageResource(R.drawable.sk_flag_globe);
        globe.setScaleType(ImageView.ScaleType.FIT_CENTER);
        title.addView(globe, new LinearLayout.LayoutParams(dp(d, 26), dp(d, 24)));
        TextView tvTitle = new TextView(context);
        tvTitle.setText(R.string.sk_lang_title);
        tvTitle.setTextColor(CustomThemeColors.color(context, R.color.customColorDialogTitle));
        tvTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
        tvTitle.setTypeface(tvTitle.getTypeface(), Typeface.BOLD);
        LinearLayout.LayoutParams ttp = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        ttp.setMarginStart(dp(d, 10));
        title.addView(tvTitle, ttp);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tlp.bottomMargin = dp(d, 12);
        content.addView(title, tlp);

        // The pinned pair: always visible, never scrolled away
        for (int i = 0; i < PINNED; i++) {
            LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            pp.bottomMargin = dp(d, 6);
            content.addView(row(context, LISTED[i], current, true, dialog), pp);
        }

        // The box with everything else
        LinearLayout list = new LinearLayout(context);
        list.setOrientation(LinearLayout.VERTICAL);
        View currentRow = null;
        for (int i = 0; i < boxed.size(); i++) {
            String tag = boxed.get(i);
            boolean isCurrent = TextUtils.equals(tag, current);
            // A hairline between rows, but none right above or below the pill of the current row
            if (i > 0 && !isCurrent && !TextUtils.equals(boxed.get(i - 1), current)) {
                View hair = new View(context);
                hair.setBackgroundColor(line);
                LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, 1);
                hp.setMarginStart(dp(d, 12));
                hp.setMarginEnd(dp(d, 12));
                list.addView(hair, hp);
            }
            View row = row(context, tag, current, false, dialog);
            if (isCurrent)
                currentRow = row;
            list.addView(row, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }

        final ScrollView scroll = new ScrollView(context);
        scroll.setScrollbarFadingEnabled(false);
        scroll.addView(list, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        FrameLayout box = new FrameLayout(context);
        GradientDrawable panel = new GradientDrawable();
        panel.setShape(GradientDrawable.RECTANGLE);
        panel.setColor(Color.TRANSPARENT);
        panel.setCornerRadius(12 * d);
        panel.setStroke(Math.max(1, Math.round(1.25f * d)), frame);
        box.setBackground(panel);
        int inset = dp(d, 5);
        box.setPadding(inset, inset, inset, inset);
        box.addView(scroll, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f); // the box takes what the pair leaves
        bp.topMargin = dp(d, 4);
        content.addView(box, bp);

        // One regular Cancel pill
        TextView cancel = new TextView(context);
        cancel.setText(android.R.string.cancel);
        cancel.setTextColor(CustomThemeColors.color(context, R.color.customColorButtonText));
        cancel.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        cancel.setGravity(Gravity.CENTER);
        cancel.setMinWidth(dp(d, 96));
        cancel.setPadding(dp(d, 20), dp(d, 9), dp(d, 20), dp(d, 9));
        cancel.setBackground(Pills.drawable(context,
                CustomThemeColors.color(context, R.color.customColorButtonFrame), false));
        cancel.setClickable(true);
        cancel.setFocusable(true);
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cp.gravity = Gravity.END;
        cp.topMargin = dp(d, 12);
        content.addView(cancel, cp);

        dialog.setContentView(content, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        dialog.setCanceledOnTouchOutside(true);

        Window window = dialog.getWindow();
        if (window != null) {
            GradientDrawable ground = new GradientDrawable();
            ground.setShape(GradientDrawable.RECTANGLE);
            ground.setColor(CustomThemeColors.color(context, R.color.customColorDialogGround));
            ground.setCornerRadius(18 * d);
            ground.setStroke(Math.max(1, Math.round(1.25f * d)), frame);
            window.setBackgroundDrawable(ground);
        }

        dialog.show();

        if (window != null) {
            int width = Math.min(metrics.widthPixels - dp(d, 32), dp(d, 440));
            window.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);
        }

        // Open with the current language in view
        if (currentRow != null) {
            final View r = currentRow;
            scroll.post(new Runnable() {
                @Override
                public void run() {
                    scroll.scrollTo(0, Math.max(0, r.getTop() - dp(d, 60)));
                }
            });
        }
    }

    // One line; tag null = "System default"; pill = one of the pinned pair,
    // which is a pill whether chosen or not
    @NonNull
    private static View row(final Context context, @Nullable final String tag,
                            @Nullable String current, boolean pill, final Dialog dialog) {
        final float d = context.getResources().getDisplayMetrics().density;
        final int text = CustomThemeColors.color(context, R.color.customColorDialogText);
        final int dim = CustomThemeColors.color(context, R.color.customColorNote);
        final int frame = CustomThemeColors.color(context, R.color.customColorButtonFrame);
        final boolean isCurrent = TextUtils.equals(tag, current);
        final Locale shown = (tag == null ? null : shown(tag));

        LinearLayout row = new LinearLayout(context);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        // The tag column stays at the right for right-to-left languages too
        row.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        row.setPadding(dp(d, 12), dp(d, 7), dp(d, 14), dp(d, 7));
        row.setMinimumHeight(dp(d, 48));
        row.setClickable(true);
        row.setFocusable(true);
        if (isCurrent)
            row.setBackground(Pills.drawable(context, frame, true));
        else if (pill)
            row.setBackground(Pills.drawable(context, frame, false));

        View ring = new View(context);
        ring.setBackground(ring(d, CustomThemeColors.color(context,
                isCurrent ? R.color.customColorRadioOn : R.color.customColorRadioOff), isCurrent));
        row.addView(ring, new LinearLayout.LayoutParams(dp(d, 18), dp(d, 18)));

        ImageView flag = new ImageView(context);
        flag.setImageResource(flagOf(tag));
        flag.setScaleType(ImageView.ScaleType.FIT_CENTER);
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(dp(d, 28), dp(d, 26));
        fp.setMarginStart(dp(d, 12));
        row.addView(flag, fp);

        LinearLayout texts = new LinearLayout(context);
        texts.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        tp.setMarginStart(dp(d, 12));

        TextView name = new TextView(context);
        name.setText(shown == null ? context.getString(R.string.sk_lang_system) : nameOf(shown));
        name.setTextColor(text);
        name.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        name.setTypeface(name.getTypeface(), isCurrent ? Typeface.BOLD : Typeface.NORMAL);
        // A right-to-left name stays at the start side of the row like every other
        name.setTextDirection(View.TEXT_DIRECTION_LTR);
        texts.addView(name);

        // Country line and tag follow the same likely country as the flag
        String country = (shown == null ? "" : shown.getDisplayCountry(shown));
        if (!country.isEmpty()) {
            TextView region = new TextView(context);
            region.setText(country);
            region.setTextColor(dim);
            region.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
            region.setTextDirection(View.TEXT_DIRECTION_LTR);
            texts.addView(region);
        }
        row.addView(texts, tp);

        if (shown != null) {
            TextView code = new TextView(context);
            code.setText(shown.getCountry().isEmpty()
                    ? shown.getLanguage()
                    : shown.getLanguage() + "-" + shown.getCountry());
            code.setTextColor(dim);
            code.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
            code.setTypeface(Typeface.MONOSPACE);
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            cp.setMarginStart(dp(d, 10));
            row.addView(code, cp);
        }

        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                if (isCurrent)
                    return;
                apply(context, tag);
            }
        });
        return row;
    }

    // Store the choice the way upstream does and show it at once
    private static void apply(Context context, @Nullable String tag) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        // apply won't work here: the activity is recreated right after
        if (tag == null) {
            prefs.edit().remove(PREF).commit();
            // getLocalizedContext set the default locale and will not set it back
            try {
                Locale system;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N)
                    system = Resources.getSystem().getConfiguration().getLocales().get(0);
                else
                    system = Resources.getSystem().getConfiguration().locale;
                if (system != null)
                    Locale.setDefault(system);
            } catch (Throwable ex) {
                Log.w(ex);
            }
        } else
            prefs.edit().putString(PREF, assetTag(context, tag)).commit();

        // Nothing restarts an activity on a change of this preference
        Activity activity = activityOf(context);
        if (activity != null && !activity.isFinishing())
            activity.recreate();
    }

    // The tag as the resources of the app spell it, which is what the
    // language spinner of upstream stores and compares
    @NonNull
    private static String assetTag(Context context, @NonNull String tag) {
        try {
            String key = key(tag);
            String[] locales = context.getResources().getAssets().getLocales();
            if (locales != null)
                for (String locale : locales)
                    if (!TextUtils.isEmpty(locale) && key(locale).equals(key))
                        return locale;
        } catch (Throwable ex) {
            Log.w(ex);
        }
        return tag;
    }

    @Nullable
    private static Activity activityOf(Context context) {
        Context c = context;
        while (c instanceof ContextWrapper) {
            if (c instanceof Activity)
                return (Activity) c;
            c = ((ContextWrapper) c).getBaseContext();
        }
        return null;
    }

    // The selection mark: a ring, with a dot on the current row
    @NonNull
    private static Drawable ring(float d, int color, boolean dot) {
        GradientDrawable ring = new GradientDrawable();
        ring.setShape(GradientDrawable.OVAL);
        ring.setColor(Color.TRANSPARENT);
        ring.setStroke(Math.max(1, Math.round(2 * d)), color);
        if (!dot)
            return ring;
        GradientDrawable fill = new GradientDrawable();
        fill.setShape(GradientDrawable.OVAL);
        fill.setColor(color);
        LayerDrawable both = new LayerDrawable(new Drawable[]{ring, fill});
        int inset = Math.round(5 * d);
        both.setLayerInset(1, inset, inset, inset, inset);
        return both;
    }

    private static int dp(float density, int dp) {
        return Math.round(dp * density);
    }
}
