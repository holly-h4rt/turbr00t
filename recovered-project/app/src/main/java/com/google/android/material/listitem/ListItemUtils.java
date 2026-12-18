package com.google.android.material.listitem;

import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
class ListItemUtils {
    private ListItemUtils() {
    }

    public static boolean isRightAligned(View view) {
        int i2;
        if (!(view.getLayoutParams() instanceof FrameLayout.LayoutParams) || (i2 = ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity) == -1) {
            i2 = 8388613;
        }
        return (Gravity.getAbsoluteGravity(i2, view.getLayoutDirection()) & 7) == 5;
    }
}
