package com.rengwuxian.materialedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import i.d43;
import i.g02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class EImageView extends AppCompatImageView {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Integer f2286;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Drawable f2287;

    public EImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3234(context, attributeSet, 0);
    }

    public EImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m3234(context, attributeSet, i2);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f2287;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2287;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f2287.setState(getDrawableState());
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2287;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        Drawable drawable = this.f2287;
        if (drawable != null) {
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        Drawable drawable = this.f2287;
        if (drawable != null) {
            drawable.setBounds(0, 0, i2, i3);
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f2287;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f2287);
            }
            this.f2287 = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2287;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m3233(boolean z, int i2, Integer num) {
        int intValue;
        try {
            super.setEnabled(z);
            if (!z) {
                clearColorFilter();
                setColorFilter(i2);
                return;
            }
            if (this.f2286 != null) {
                clearColorFilter();
                intValue = this.f2286.intValue();
            } else {
                if (num == null) {
                    if (i2 != 0) {
                        clearColorFilter();
                        return;
                    }
                    return;
                }
                clearColorFilter();
                intValue = num.intValue();
            }
            setColorFilter(intValue);
        } catch (Exception unused) {
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3234(Context context, AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5866, i2, 0);
        try {
            Integer mo3235 = mo3235(context);
            this.f2286 = mo3235;
            if (mo3235 != null) {
                setColorFilter(mo3235.intValue());
            }
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            if (drawable != null) {
                setForeground(drawable);
            }
        } catch (Throwable unused) {
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Integer mo3235(Context context) {
        return d43.m4567(context).m7856(null);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m3236(boolean z, int i2) {
        try {
            super.setEnabled(z);
            if (!z) {
                clearColorFilter();
                setColorFilter(i2);
            } else if (this.f2286 != null) {
                clearColorFilter();
                setColorFilter(this.f2286.intValue());
            } else if (i2 != 0) {
                clearColorFilter();
            }
        } catch (Exception unused) {
        }
    }
}
