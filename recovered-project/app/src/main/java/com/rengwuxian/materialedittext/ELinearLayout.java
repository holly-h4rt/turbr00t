package com.rengwuxian.materialedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import i.g02;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ELinearLayout extends LinearLayout {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f2288;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f2289;

    public ELinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2288 = 0.0f;
        this.f2289 = 0.0f;
        m3237(context, attributeSet, 0);
    }

    public ELinearLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2288 = 0.0f;
        this.f2289 = 0.0f;
        m3237(context, attributeSet, i2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        boolean z;
        int size;
        int size2;
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        boolean z2 = true;
        if (measuredHeight <= 0 || this.f2288 <= 0.0f || measuredHeight <= (size2 = (int) (View.MeasureSpec.getSize(i3) * this.f2288))) {
            z = false;
        } else {
            i3 = View.MeasureSpec.makeMeasureSpec(size2, View.MeasureSpec.getMode(i3));
            z = true;
        }
        if (measuredWidth <= 0 || this.f2289 <= 0.0f || measuredWidth <= (size = (int) (View.MeasureSpec.getSize(i2) * this.f2289))) {
            z2 = z;
        } else {
            i2 = View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2));
        }
        if (z2) {
            super.onMeasure(i2, i3);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3237(Context context, AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5865, i2, 0);
        try {
            this.f2288 = obtainStyledAttributes.getFloat(0, this.f2288);
            this.f2289 = obtainStyledAttributes.getFloat(1, this.f2289);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
