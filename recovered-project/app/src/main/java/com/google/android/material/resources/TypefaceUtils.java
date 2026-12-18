package com.google.android.material.resources;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import i.c5;
import i.qk0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class TypefaceUtils {
    private TypefaceUtils() {
    }

    public static Typeface maybeCopyWithFontWeightAdjustment(Context context, Typeface typeface) {
        return maybeCopyWithFontWeightAdjustment(context.getResources().getConfiguration(), typeface);
    }

    public static Typeface maybeCopyWithFontWeightAdjustment(Configuration configuration, Typeface typeface) {
        int m3917;
        if (Build.VERSION.SDK_INT < 31 || (m3917 = c5.m3917(configuration)) == Integer.MAX_VALUE || m3917 == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, qk0.m8563(c5.m3917(configuration) + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }
}
