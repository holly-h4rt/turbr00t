package com.rengwuxian.materialedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import i.c80;
import i.g02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class HeaderFooterRecyclerView extends RecyclerView {
    public HeaderFooterRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3250(context, attributeSet, 0);
    }

    public HeaderFooterRecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m3250(context, attributeSet, i2);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m3250(Context context, AttributeSet attributeSet, int i2) {
        int color;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5858, i2, 0);
        try {
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            if (drawable != null) {
                c80 c80Var = new c80(context);
                c80Var.f3601 = drawable;
                addItemDecoration(c80Var);
            } else {
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(2, 0);
                if (dimensionPixelSize > 0 && (color = obtainStyledAttributes.getColor(1, -1)) != -1) {
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{color, color});
                    gradientDrawable.setSize(0, dimensionPixelSize);
                    c80 c80Var2 = new c80(context);
                    c80Var2.f3601 = gradientDrawable;
                    addItemDecoration(c80Var2);
                }
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
