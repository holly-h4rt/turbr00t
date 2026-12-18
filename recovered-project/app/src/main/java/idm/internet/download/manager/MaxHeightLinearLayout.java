package idm.internet.download.manager;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import i.d43;
import i.j02;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MaxHeightLinearLayout extends LinearLayout {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f17960;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f17961;

    public MaxHeightLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17960 = Integer.MAX_VALUE;
        this.f17961 = -1;
        m10821(context, attributeSet, 0);
    }

    public MaxHeightLinearLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17960 = Integer.MAX_VALUE;
        this.f17961 = -1;
        m10821(context, attributeSet, i2);
    }

    public int getMaxHeight() {
        return this.f17960;
    }

    public int getMaxHeightTablet() {
        int i2 = this.f17961;
        return i2 < 0 ? this.f17960 : i2;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4 = (this.f17961 < 0 || !d43.m4372(getContext())) ? this.f17960 : this.f17961;
        if (i4 != Integer.MAX_VALUE) {
            int mode = View.MeasureSpec.getMode(i3);
            int size = View.MeasureSpec.getSize(i3);
            if (mode == 0 || size > i4) {
                i3 = View.MeasureSpec.makeMeasureSpec(i4, mode != 1073741824 ? Integer.MIN_VALUE : 1073741824);
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setMaxHeight(int i2) {
        int max = Math.max(0, i2);
        if (this.f17960 != max) {
            this.f17960 = max;
            requestLayout();
        }
    }

    public void setMaxHeightTablet(int i2) {
        int max = Math.max(0, i2);
        if (this.f17961 != max) {
            this.f17961 = max;
            requestLayout();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10821(Context context, AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j02.f7488, i2, 0);
        try {
            this.f17960 = obtainStyledAttributes.getDimensionPixelSize(0, Integer.MAX_VALUE);
            this.f17961 = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
