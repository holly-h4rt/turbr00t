package com.rengwuxian.materialedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import i.g02;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MarginLinearLayout extends LinearLayout {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f2310;

    public MarginLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5864, 0, 0);
        try {
            this.f2310 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public MarginLinearLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5864, i2, 0);
        try {
            this.f2310 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public int getMarginTop() {
        return this.f2310;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        super.onMeasure(i2, i3);
        if (this.f2310 > 0) {
            getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (measuredHeight <= 0 || (i4 = measuredHeight - this.f2310) <= 0) {
                return;
            }
            super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(i4, View.MeasureSpec.getMode(i3)));
        }
    }

    public void setMarginTop(int i2) {
        if (i2 != this.f2310) {
            this.f2310 = i2;
            postInvalidate();
        }
    }
}
