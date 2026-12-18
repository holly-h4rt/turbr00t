package com.rengwuxian.materialedittext;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaddingDisabledFrameLayout extends FrameLayout {
    public PaddingDisabledFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PaddingDisabledFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i2, int i3, int i4, int i5) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3306() {
        super.setPaddingRelative(0, 0, 0, 0);
    }
}
