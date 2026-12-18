package com.rengwuxian.materialedittext;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class EProgressBar extends ProgressBar {
    public EProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3240(context);
    }

    public EProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m3240(context);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3240(Context context) {
        Drawable progressDrawable;
        try {
            Integer m7844 = d43.m4567(context).m7844(null);
            if (m7844 == null || getProgressDrawable() == null) {
                return;
            }
            if (getProgressDrawable() instanceof LayerDrawable) {
                int m4723 = d43.m4712(m7844.intValue(), true) ? d43.m4723(0.8f, 0.2f, m7844.intValue()) : d43.m4418(1.2f, 0.2f, m7844.intValue());
                LayerDrawable layerDrawable = (LayerDrawable) getProgressDrawable();
                try {
                    layerDrawable.getDrawable(0).setColorFilter(m4723, PorterDuff.Mode.SRC_IN);
                } catch (Throwable unused) {
                }
                try {
                    layerDrawable.getDrawable(1).setColorFilter(m4723, PorterDuff.Mode.SRC_IN);
                } catch (Throwable unused2) {
                }
                progressDrawable = layerDrawable.getDrawable(2);
            } else {
                progressDrawable = getProgressDrawable();
            }
            progressDrawable.setColorFilter(m7844.intValue(), PorterDuff.Mode.SRC_IN);
        } catch (Throwable unused3) {
        }
    }
}
