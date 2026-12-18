package com.rengwuxian.materialedittext;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatSeekBar;
import i.d43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ESeekBar extends AppCompatSeekBar {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Integer f2292;

    public ESeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3242(context);
    }

    public ESeekBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m3242(context);
    }

    @Override // android.widget.AbsSeekBar
    public Drawable getThumb() {
        return super.getThumb();
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            if (isEnabled() && motionEvent.getAction() == 0 && !isFocused()) {
                requestFocus();
            }
        } catch (Throwable unused) {
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        super.setThumb(drawable);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3242(Context context) {
        Drawable progressDrawable;
        try {
            Integer m7844 = d43.m4567(context).m7844(null);
            this.f2292 = m7844;
            if (m7844 != null) {
                if (getThumb() != null) {
                    getThumb().setColorFilter(this.f2292.intValue(), PorterDuff.Mode.SRC_IN);
                }
                if (getProgressDrawable() != null) {
                    if (getProgressDrawable() instanceof LayerDrawable) {
                        boolean m4712 = d43.m4712(this.f2292.intValue(), true);
                        Integer num = this.f2292;
                        int m4723 = m4712 ? d43.m4723(0.8f, 0.2f, num.intValue()) : d43.m4418(1.2f, 0.2f, num.intValue());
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
                    progressDrawable.setColorFilter(this.f2292.intValue(), PorterDuff.Mode.SRC_IN);
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
