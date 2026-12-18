package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import com.google.android.material.color.MaterialColors;
import i.bc3;
import i.dc3;
import i.ed1;
import i.gi;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class EdgeToEdgeUtils {
    private static final int EDGE_TO_EDGE_BAR_ALPHA = 128;

    private EdgeToEdgeUtils() {
    }

    public static void applyEdgeToEdge(Window window, boolean z) {
        applyEdgeToEdge(window, z, null, null);
    }

    public static void applyEdgeToEdge(Window window, boolean z, Integer num, Integer num2) {
        boolean z2 = num == null || num.intValue() == 0;
        boolean z3 = num2 == null || num2.intValue() == 0;
        if (z2 || z3) {
            int color = MaterialColors.getColor(window.getContext(), R.attr.colorBackground, -16777216);
            if (z2) {
                num = Integer.valueOf(color);
            }
            if (z3) {
                num2 = Integer.valueOf(color);
            }
        }
        gi.m5617(window, !z);
        int statusBarColor = getStatusBarColor(window.getContext(), z);
        int navigationBarColor = getNavigationBarColor(window.getContext(), z);
        setStatusBarColor(window, statusBarColor);
        setNavigationBarColor(window, navigationBarColor);
        setLightStatusBar(window, isUsingLightSystemBar(statusBarColor, MaterialColors.isColorLight(num.intValue())));
        setLightNavigationBar(window, isUsingLightSystemBar(navigationBarColor, MaterialColors.isColorLight(num2.intValue())));
    }

    private static int getNavigationBarColor(Context context, boolean z) {
        if (z) {
            return 0;
        }
        return MaterialColors.getColor(context, R.attr.navigationBarColor, -16777216);
    }

    public static int getNavigationBarColor(Window window) {
        if (Build.VERSION.SDK_INT < 35) {
            return window.getNavigationBarColor();
        }
        return 0;
    }

    private static int getStatusBarColor(Context context, boolean z) {
        if (z) {
            return 0;
        }
        return MaterialColors.getColor(context, R.attr.statusBarColor, -16777216);
    }

    private static boolean isUsingLightSystemBar(int i2, boolean z) {
        return MaterialColors.isColorLight(i2) || (i2 == 0 && z);
    }

    public static void setLightNavigationBar(Window window, boolean z) {
        ed1 ed1Var = new ed1(window.getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        (i2 >= 35 ? new dc3(window, ed1Var) : i2 >= 30 ? new dc3(window, ed1Var) : new bc3(window, ed1Var)).mo3953(z);
    }

    public static void setLightStatusBar(Window window, boolean z) {
        ed1 ed1Var = new ed1(window.getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        (i2 >= 35 ? new dc3(window, ed1Var) : i2 >= 30 ? new dc3(window, ed1Var) : new bc3(window, ed1Var)).mo3737(z);
    }

    public static void setNavigationBarColor(Window window, int i2) {
        if (Build.VERSION.SDK_INT < 35) {
            window.setNavigationBarColor(i2);
        }
    }

    public static void setStatusBarColor(Window window, int i2) {
        if (Build.VERSION.SDK_INT < 35) {
            window.setStatusBarColor(i2);
        }
    }
}
