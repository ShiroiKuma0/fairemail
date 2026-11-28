package com.google.android.material.color;

import android.content.Context;
import android.content.res.loader.ResourcesLoader;
import android.os.Build;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import java.util.Map;

// shiroikuma fork: the creator of a colour resources table is not public in
// Material, so this one class lives in its package and hands it out. Used by
// eu.faircode.email.SkPalette to lay the colour roles of the Custom theme over
// the role colour resources.
@Keep
public final class SkColorLoaderBridge {
    private SkColorLoaderBridge() {
    }

    @Nullable
    @RequiresApi(Build.VERSION_CODES.R)
    public static ResourcesLoader create(Context context, Map<Integer, Integer> colors) {
        return ColorResourcesLoaderCreator.create(context, colors);
    }
}
