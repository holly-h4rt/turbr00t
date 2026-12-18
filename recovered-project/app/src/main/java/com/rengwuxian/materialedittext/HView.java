package com.rengwuxian.materialedittext;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class HView extends View {
    public HView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3249(context);
    }

    public HView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m3249(context);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3249(Context context) {
        try {
            Integer m7862 = d43.m4567(context).m7862(null);
            if (m7862 != null) {
                Drawable background = getBackground();
                background.setColorFilter(m7862.intValue(), PorterDuff.Mode.SRC_IN);
                setBackgroundDrawable(background);
            }
        } catch (Throwable unused) {
        }
    }
}
