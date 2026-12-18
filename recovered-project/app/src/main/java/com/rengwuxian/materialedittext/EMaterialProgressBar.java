package com.rengwuxian.materialedittext;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import i.d43;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class EMaterialProgressBar extends MaterialProgressBar {
    public EMaterialProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3239(context);
    }

    public EMaterialProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m3239(context);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3239(Context context) {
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
