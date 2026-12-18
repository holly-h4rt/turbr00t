package com.rengwuxian.materialedittext;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class LTextView extends AppCompatTextView {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Integer f2309;

    public LTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3251(context);
    }

    public LTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m3251(context);
    }

    public final void setEnabled(boolean z, int i2) {
        super.setEnabled(z);
        try {
            if (z) {
                Integer num = this.f2309;
                if (num != null) {
                    setTextColor(num.intValue());
                }
            } else {
                setTextColor(i2);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3251(Context context) {
        try {
            Integer m7879 = d43.m4567(context).m7879(null);
            if (m7879 != null) {
                int m4723 = d43.m4723(0.7f, 0.2f, m7879.intValue());
                this.f2309 = Integer.valueOf(m4723);
                setTextColor(m4723);
            } else {
                this.f2309 = Integer.valueOf(getTextColors().getDefaultColor());
            }
        } catch (Throwable unused) {
        }
    }
}
