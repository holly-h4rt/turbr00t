package com.rengwuxian.materialedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import i.g02;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MarginRelativeLayout extends RelativeLayout {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f2311;

    public MarginRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5861, 0, 0);
        try {
            this.f2311 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public MarginRelativeLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5861, i2, 0);
        try {
            this.f2311 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public int getMarginTop() {
        return this.f2311;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        if (this.f2311 > 0 && mode != 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.max(0, View.MeasureSpec.getSize(i3) - this.f2311), mode);
        }
        super.onMeasure(i2, i3);
    }

    public void setMarginTop(int i2) {
        if (i2 != this.f2311) {
            this.f2311 = i2;
            postInvalidate();
        }
    }
}
