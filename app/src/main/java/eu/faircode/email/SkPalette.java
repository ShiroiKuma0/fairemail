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
import android.content.res.Resources;
import android.content.res.loader.ResourcesLoader;
import android.os.Build;

import androidx.annotation.RequiresApi;

import com.google.android.material.color.SkColorLoaderBridge;

import java.util.WeakHashMap;

// shiroikuma fork: lays the colour roles of the Custom theme over the role
// colour resources, so that everything upstream XML resolves through a theme
// attribute - layouts, drawables, styles - shows the colours set on the UI
// page. Needs Android 11; below that each role resource shows its default and
// ColorOverrideResources serves the roles to code.
//
// Apply it to a context before anything is inflated from it, and before a
// ColorOverrideResources is made of its resources: that wrapper takes over the
// asset manager as it is at that moment.
final class SkPalette {
    private SkPalette() {
    }

    private static class Applied {
        final Object loader;
        final int generation;

        Applied(Object loader, int generation) {
            this.loader = loader;
            this.generation = generation;
        }
    }

    private static final WeakHashMap<Resources, Applied> applied = new WeakHashMap<>();

    // Gives a theme the colour attributes of the groups of screens (see
    // tools/shiroikuma/gen_roles.py): the item roles under the Custom theme,
    // aliases of the attributes of upstream under every other one. Every
    // context a rewritten layout is inflated from needs it, or the layout
    // names an attribute its theme does not know.
    static void overlay(Context themed) {
        if (themed == null)
            return;
        try {
            themed.getTheme().applyStyle(CustomThemeColors.isCustomTheme(themed)
                    ? R.style.SkItemRoles : R.style.SkItemAliases, true);
        } catch (Throwable ex) {
            Log.e(ex);
        }
    }

    static synchronized void apply(Context context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R || context == null)
            return;
        try {
            applyTo(context);
        } catch (Throwable ex) {
            Log.e(ex);
        }
    }

    @RequiresApi(Build.VERSION_CODES.R)
    private static void applyTo(Context context) {
        Resources resources = context.getResources();
        Applied current = applied.get(resources);

        // Under the other themes nothing is laid over the resources
        if (!CustomThemeColors.isCustomTheme(context)) {
            if (current != null) {
                resources.removeLoaders((ResourcesLoader) current.loader);
                applied.remove(resources);
            }
            return;
        }

        int generation = CustomThemeColors.generation();
        if (current != null && current.generation == generation)
            return;

        ResourcesLoader loader = SkColorLoaderBridge.create(
                context, CustomThemeColors.resourceColors(context));
        if (loader == null)
            return;
        if (current != null)
            resources.removeLoaders((ResourcesLoader) current.loader);
        resources.addLoaders(loader);
        applied.put(resources, new Applied(loader, generation));
    }
}
