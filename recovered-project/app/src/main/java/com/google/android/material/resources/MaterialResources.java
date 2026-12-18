package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import com.google.android.material.R;
import i.qe3;
import i.t02;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MaterialResources {
    private static final float FONT_SCALE_1_3 = 1.3f;
    private static final float FONT_SCALE_2_0 = 2.0f;

    private MaterialResources() {
    }

    public static ColorStateList getColorStateList(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList colorStateList;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateList = ContextCompat.getColorStateList(context, resourceId)) == null) ? typedArray.getColorStateList(i2) : colorStateList;
    }

    public static ColorStateList getColorStateList(Context context, TintTypedArray tintTypedArray, int i2) {
        int resourceId;
        ColorStateList colorStateList;
        return (!tintTypedArray.hasValue(i2) || (resourceId = tintTypedArray.getResourceId(i2, 0)) == 0 || (colorStateList = ContextCompat.getColorStateList(context, resourceId)) == null) ? tintTypedArray.getColorStateList(i2) : colorStateList;
    }

    private static int getComplexUnit(TypedValue typedValue) {
        return typedValue.getComplexUnit();
    }

    public static int getDimensionPixelSize(Context context, TypedArray typedArray, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i2, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i2, i3);
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, i3);
        obtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable getDrawable(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable m8512;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (m8512 = qe3.m8512(context, resourceId)) == null) ? typedArray.getDrawable(i2) : m8512;
    }

    public static float getFontScale(Context context) {
        return context.getResources().getConfiguration().fontScale;
    }

    public static int getIndexWithValue(TypedArray typedArray, int i2, int i3) {
        return !typedArray.hasValue(i2) ? i3 : i2;
    }

    public static TextAppearance getTextAppearance(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        if (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0) {
            return null;
        }
        return new TextAppearance(context, resourceId);
    }

    public static int getUnscaledLineHeight(Context context, int i2, int i3) {
        if (i2 == 0) {
            return i3;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, R.styleable.MaterialTextAppearance);
        TypedValue typedValue = new TypedValue();
        boolean value = obtainStyledAttributes.getValue(R.styleable.MaterialTextAppearance_lineHeight, typedValue);
        if (!value) {
            value = obtainStyledAttributes.getValue(R.styleable.MaterialTextAppearance_android_lineHeight, typedValue);
        }
        obtainStyledAttributes.recycle();
        if (!value) {
            return i3;
        }
        int complexUnit = getComplexUnit(typedValue);
        int i4 = typedValue.data;
        return complexUnit == 2 ? Math.round(TypedValue.complexToFloat(i4) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i4, context.getResources().getDisplayMetrics());
    }

    public static int getUnscaledTextSize(Context context, int i2, int i3) {
        if (i2 == 0) {
            return i3;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, t02.f13762);
        TypedValue typedValue = new TypedValue();
        boolean value = obtainStyledAttributes.getValue(0, typedValue);
        obtainStyledAttributes.recycle();
        if (!value) {
            return i3;
        }
        int complexUnit = getComplexUnit(typedValue);
        int i4 = typedValue.data;
        return complexUnit == 2 ? Math.round(TypedValue.complexToFloat(i4) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i4, context.getResources().getDisplayMetrics());
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [int, boolean] */
    public static boolean isFontScaleAtLeast1_3(Context context) {
        return (~(context.getResources().getConfiguration().fontScale > FONT_SCALE_1_3 ? 1 : (context.getResources().getConfiguration().fontScale == FONT_SCALE_1_3 ? 0 : -1))) >>> 31;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [int, boolean] */
    public static boolean isFontScaleAtLeast2_0(Context context) {
        return (~(context.getResources().getConfiguration().fontScale > FONT_SCALE_2_0 ? 1 : (context.getResources().getConfiguration().fontScale == FONT_SCALE_2_0 ? 0 : -1))) >>> 31;
    }
}
