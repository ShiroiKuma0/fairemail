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
import android.content.SharedPreferences;
import android.util.TypedValue;

import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.preference.PreferenceManager;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The colour roles of the Custom theme.
 *
 * <p>The table itself is generated: {@link SkRoleTable}, written by
 * tools/shiroikuma/gen_roles.py together with one colour resource per role and
 * the labels in English and Japanese. A role is a preference
 * {@code custom_color_<key>}; while it is not set it follows its parent role,
 * or shows its own default.</p>
 *
 * <p>Upstream layouts and themes keep naming colour attributes. The Custom
 * theme points each of those at a role colour resource, and {@link SkPalette}
 * lays the effective colours over the resources at run time (Android 11 and
 * later). Below that, {@link ColorOverrideResources} serves the same values to
 * everything that asks {@code Resources.getColor}.</p>
 */
final class CustomThemeColors {
    private CustomThemeColors() {
    }

    /** A section of roles, shown as one section of the UI page. */
    static final class Section {
        final String key;
        @StringRes final int labelRes;
        @DrawableRes final int iconRes;
        @ColorRes final int colorRes;

        Section(String key, @StringRes int labelRes, @DrawableRes int iconRes, @ColorRes int colorRes) {
            this.key = key;
            this.labelRes = labelRes;
            this.iconRes = iconRes;
            this.colorRes = colorRes;
        }
    }

    /** A single colour role. */
    static final class Entry {
        final String section;
        final String prefKey;
        @StringRes final int labelRes;
        @ColorRes final int colorRes;
        @ColorRes final int parentRes;
        final int defaultColor;

        Entry(String section, String prefKey, @StringRes int labelRes,
              @ColorRes int colorRes, @ColorRes int parentRes, int defaultColor) {
            this.section = section;
            this.prefKey = prefKey;
            this.labelRes = labelRes;
            this.colorRes = colorRes;
            this.parentRes = parentRes;
            this.defaultColor = defaultColor;
        }
    }

    static final Section[] SECTIONS = SkRoleTable.SECTIONS;
    static final Entry[] ENTRIES = SkRoleTable.ROLES;

    private static final Map<Integer, Entry> BY_RES;

    // Counts the changes of any role, so that a palette built from older
    // colours can be told apart
    private static volatile int generation = 0;

    static {
        Map<Integer, Entry> m = new HashMap<>();
        for (Entry e : ENTRIES)
            m.put(e.colorRes, e);
        BY_RES = m;
    }

    static int generation() {
        return generation;
    }

    static void changed() {
        generation++;
    }

    @Nullable
    static Entry entry(@ColorRes int colorRes) {
        return BY_RES.get(colorRes);
    }

    /** The colour a role shows: its own value, else its parent, else its default. */
    static int getEffectiveColor(@NonNull Context context, @NonNull Entry entry) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        return effective(prefs, entry, 0);
    }

    private static int effective(SharedPreferences prefs, Entry entry, int depth) {
        if (prefs.contains(entry.prefKey))
            return prefs.getInt(entry.prefKey, entry.defaultColor);
        if (entry.parentRes != 0 && depth < 16) {
            Entry parent = BY_RES.get(entry.parentRes);
            if (parent != null)
                return effective(prefs, parent, depth + 1);
        }
        return entry.defaultColor;
    }

    /** The colour of a role, by its colour resource. */
    static int color(@NonNull Context context, @ColorRes int colorRes) {
        Entry entry = BY_RES.get(colorRes);
        if (entry == null)
            return context.getResources().getColor(colorRes);
        return getEffectiveColor(context, entry);
    }

    static boolean isSet(@NonNull Context context, @NonNull Entry entry) {
        return PreferenceManager.getDefaultSharedPreferences(context).contains(entry.prefKey);
    }

    static void reset(@NonNull Context context, @NonNull Entry entry) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().remove(entry.prefKey).apply();
    }

    static void resetAll(@NonNull Context context) {
        SharedPreferences.Editor editor = PreferenceManager.getDefaultSharedPreferences(context).edit();
        for (Entry e : ENTRIES)
            editor.remove(e.prefKey);
        editor.commit();
    }

    /** Every role resource with the colour it shows now, for {@link SkPalette}. */
    static Map<Integer, Integer> resourceColors(@NonNull Context context) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        Map<Integer, Integer> map = new LinkedHashMap<>();
        for (Entry e : ENTRIES)
            map.put(e.colorRes, effective(prefs, e, 0));
        return map;
    }

    /** True if the user is currently on the Custom theme. */
    static boolean isCustomTheme(@NonNull Context context) {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
        return "custom".equals(prefs.getString("theme", null));
    }

    /** True if the given pref key belongs to one of the colour roles. */
    static boolean isCustomColorPref(@Nullable String key) {
        return key != null && key.startsWith("custom_color_");
    }

    /**
     * If {@code colorRes} is a role AND the active theme is Custom, returns the
     * colour the role shows. Otherwise returns null so the caller can fall back
     * to the XML default.
     */
    @Nullable
    static Integer getOverrideForColorRes(@NonNull Context context, @ColorRes int colorRes) {
        Entry entry = BY_RES.get(colorRes);
        if (entry == null) return null;
        if (!isCustomTheme(context)) return null;
        return getEffectiveColor(context, entry);
    }

    /**
     * If a theme attribute resolves (in the active theme) to a role colour
     * resource AND the active theme is Custom, returns the colour the role
     * shows. Otherwise returns null. Used by
     * {@link Helper#resolveColor(Context, int, int)} to short-circuit the
     * obtainStyledAttributes path.
     */
    @Nullable
    static Integer getOverrideForAttr(@NonNull Context context, @AttrRes int attr) {
        if (!isCustomTheme(context))
            return null;
        TypedValue tv = new TypedValue();
        if (!context.getTheme().resolveAttribute(attr, tv, true))
            return null;
        if (tv.resourceId == 0)
            return null;
        return getOverrideForColorRes(context, tv.resourceId);
    }
}
