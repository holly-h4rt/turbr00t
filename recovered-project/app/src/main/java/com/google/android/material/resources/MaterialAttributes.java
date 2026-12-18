package com.google.android.material.resources;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import com.google.android.material.R;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MaterialAttributes {
    public static TypedValue resolve(Context context, int i2) {
        return resolve(context.getTheme(), i2);
    }

    public static TypedValue resolve(Resources.Theme theme, int i2) {
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(i2, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean resolveBoolean(Context context, int i2, boolean z) {
        return resolveBoolean(context.getTheme(), i2, z);
    }

    public static boolean resolveBoolean(Resources.Theme theme, int i2, boolean z) {
        TypedValue resolve = resolve(theme, i2);
        return (resolve == null || resolve.type != 18) ? z : resolve.data != 0;
    }

    public static boolean resolveBooleanOrThrow(Context context, int i2, String str) {
        return resolveOrThrow(context, i2, str) != 0;
    }

    public static float resolveDimension(Resources.Theme theme, int i2, float f) {
        TypedValue resolve = resolve(theme, i2);
        return (resolve == null || resolve.type != 5) ? f : resolve.getDimension(theme.getResources().getDisplayMetrics());
    }

    public static int resolveDimension(Context context, int i2, int i3) {
        float resolveDimension = resolveDimension(context.getTheme(), i2, Float.NaN);
        return Float.isNaN(resolveDimension) ? (int) context.getResources().getDimension(i3) : (int) resolveDimension;
    }

    public static int resolveInteger(Context context, int i2, int i3) {
        return resolveInteger(context.getTheme(), i2, i3);
    }

    public static int resolveInteger(Resources.Theme theme, int i2, int i3) {
        TypedValue resolve = resolve(theme, i2);
        return (resolve == null || resolve.type != 16) ? i3 : resolve.data;
    }

    public static int resolveMinimumAccessibleTouchTarget(Context context) {
        return resolveDimension(context, R.attr.minTouchTargetSize, R.dimen.mtrl_min_touch_target_size);
    }

    public static int resolveOrThrow(Context context, int i2, String str) {
        return resolveTypedValueOrThrow(context, i2, str).data;
    }

    public static int resolveOrThrow(View view, int i2) {
        return resolveTypedValueOrThrow(view, i2).data;
    }

    public static TypedValue resolveTypedValueOrThrow(Context context, int i2, String str) {
        TypedValue resolve = resolve(context, i2);
        if (resolve != null) {
            return resolve;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i2)));
    }

    public static TypedValue resolveTypedValueOrThrow(View view, int i2) {
        return resolveTypedValueOrThrow(view.getContext(), i2, view.getClass().getCanonicalName());
    }
}
