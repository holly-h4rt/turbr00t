package com.google.android.material.theme.overlay;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import i.ax;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MaterialThemeOverlay {
    private static final int[] ANDROID_THEME_OVERLAY_ATTRS = {R.attr.theme, com.turbr00t.idm.R.attr.theme};
    private static final int[] MATERIAL_THEME_OVERLAY_ATTR = {com.google.android.material.R.attr.materialThemeOverlay};

    private MaterialThemeOverlay() {
    }

    private static int obtainAndroidThemeOverlayId(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ANDROID_THEME_OVERLAY_ATTRS);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return resourceId == 0 ? resourceId2 : resourceId;
    }

    private static int[] obtainMaterialOverlayIds(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        if (length > 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            for (int i4 = 0; i4 < length; i4++) {
                iArr2[i4] = obtainStyledAttributes.getResourceId(i4, 0);
            }
            obtainStyledAttributes.recycle();
        }
        return iArr2;
    }

    private static int obtainMaterialThemeOverlayId(Context context, AttributeSet attributeSet, int i2, int i3) {
        return obtainMaterialOverlayIds(context, attributeSet, MATERIAL_THEME_OVERLAY_ATTR, i2, i3)[0];
    }

    public static Context wrap(Context context, AttributeSet attributeSet, int i2, int i3) {
        return wrap(context, attributeSet, i2, i3, new int[0]);
    }

    public static Context wrap(Context context, AttributeSet attributeSet, int i2, int i3, int[] iArr) {
        int obtainMaterialThemeOverlayId = obtainMaterialThemeOverlayId(context, attributeSet, i2, i3);
        boolean z = (context instanceof ax) && ((ax) context).f2887 == obtainMaterialThemeOverlayId;
        if (obtainMaterialThemeOverlayId == 0 || z) {
            return context;
        }
        ax axVar = new ax(context, obtainMaterialThemeOverlayId);
        for (int i4 : obtainMaterialOverlayIds(context, attributeSet, iArr, i2, i3)) {
            if (i4 != 0) {
                axVar.getTheme().applyStyle(i4, true);
            }
        }
        int obtainAndroidThemeOverlayId = obtainAndroidThemeOverlayId(context, attributeSet);
        if (obtainAndroidThemeOverlayId != 0) {
            axVar.getTheme().applyStyle(obtainAndroidThemeOverlayId, true);
        }
        return axVar;
    }
}
