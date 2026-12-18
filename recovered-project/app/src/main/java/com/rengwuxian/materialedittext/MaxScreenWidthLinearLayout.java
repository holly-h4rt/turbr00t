package com.rengwuxian.materialedittext;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import i.g02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MaxScreenWidthLinearLayout extends LinearLayout {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f2441;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f2442;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f2443;

    public MaxScreenWidthLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2441 = 0.0f;
        this.f2442 = 0.0f;
        this.f2443 = 0;
        m3305(context, attributeSet, 0);
    }

    public MaxScreenWidthLinearLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2441 = 0.0f;
        this.f2442 = 0.0f;
        this.f2443 = 0;
        m3305(context, attributeSet, i2);
    }

    public int getMaxHeight() {
        return this.f2443;
    }

    public float getMinWidth() {
        return this.f2442;
    }

    public float getWidthPercent() {
        return this.f2441;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060 A[ADDED_TO_REGION] */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i2, int i3) {
        int i4;
        float f;
        int i5;
        super.onMeasure(i2, i3);
        if (this.f2441 > 0.0f || this.f2442 > 0.0f || this.f2443 > 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (measuredWidth > 0) {
                float f2 = this.f2442;
                float f3 = this.f2441;
                boolean z = false;
                if (f2 <= 0.0f) {
                    if (f3 <= 0.0f) {
                        i4 = 0;
                        i5 = this.f2443;
                        if (i5 > 0) {
                        }
                        if (i4 > 0) {
                        }
                        return;
                    }
                    f = Resources.getSystem().getDisplayMetrics().widthPixels * this.f2441;
                    i4 = (int) f;
                    i5 = this.f2443;
                    if (i5 > 0) {
                    }
                    if (i4 > 0) {
                    }
                    return;
                }
                if (f3 <= 0.0f) {
                    i4 = (int) f2;
                    i5 = this.f2443;
                    if (i5 > 0) {
                        z = true;
                    }
                    if (i4 > 0) {
                    }
                    return;
                }
                f = Math.max((int) (Resources.getSystem().getDisplayMetrics().widthPixels * this.f2441), this.f2442);
                i4 = (int) f;
                i5 = this.f2443;
                if (i5 > 0 && measuredHeight > i5) {
                    z = true;
                }
                if ((i4 > 0 || measuredWidth <= i4) && !z) {
                    return;
                }
                if (i4 > 0) {
                    i2 = View.MeasureSpec.makeMeasureSpec(i4, View.MeasureSpec.getMode(i2));
                }
                if (z) {
                    i3 = View.MeasureSpec.makeMeasureSpec(this.f2443, View.MeasureSpec.getMode(i3));
                }
                super.onMeasure(i2, i3);
            }
        }
    }

    public void setMaxHeight(int i2) {
        this.f2443 = i2;
    }

    public void setMinWidth(float f) {
        this.f2442 = f;
    }

    public void setWidthPercent(float f) {
        this.f2441 = f;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3305(Context context, AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5857, i2, 0);
        try {
            this.f2441 = obtainStyledAttributes.getFloat(0, this.f2441);
            this.f2442 = obtainStyledAttributes.getDimension(1, this.f2442);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
