package com.rengwuxian.materialedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import i.c80;
import i.d43;
import i.g02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ERecyclerView extends RecyclerView {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f2290;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public GradientDrawable f2291;

    public ERecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2290 = 0;
        m3241(context, attributeSet, 0);
    }

    public ERecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2290 = 0;
        m3241(context, attributeSet, i2);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m3241(Context context, AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5867, i2, 0);
        try {
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, this.f2290);
            this.f2290 = dimensionPixelSize;
            if (dimensionPixelSize > 0) {
                Integer m7862 = d43.m4567(context).m7862(null);
                if (m7862 != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{m7862.intValue(), m7862.intValue()});
                    this.f2291 = gradientDrawable;
                    gradientDrawable.setSize(0, this.f2290);
                } else {
                    int color = obtainStyledAttributes.getColor(0, -1);
                    if (color != -1) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{color, color});
                        this.f2291 = gradientDrawable2;
                        gradientDrawable2.setSize(0, this.f2290);
                    }
                }
                if (this.f2291 != null) {
                    c80 c80Var = new c80(context);
                    GradientDrawable gradientDrawable3 = this.f2291;
                    if (gradientDrawable3 == null) {
                        throw new IllegalArgumentException("Drawable cannot be null.");
                    }
                    c80Var.f3601 = gradientDrawable3;
                    addItemDecoration(c80Var);
                }
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
