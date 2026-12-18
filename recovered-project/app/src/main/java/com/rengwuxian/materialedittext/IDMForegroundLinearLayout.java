package com.rengwuxian.materialedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.widget.LinearLayout;
import i.g02;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class IDMForegroundLinearLayout extends LinearLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Drawable f2297;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f2298;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Rect f2299;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Rect f2300;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f2301;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f2302;

    public IDMForegroundLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2299 = new Rect();
        this.f2300 = new Rect();
        this.f2302 = true;
        this.f2301 = false;
        this.f2298 = R.styleable.AppCompatTheme_windowActionModeOverlay;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5859, 0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        obtainStyledAttributes.recycle();
    }

    public IDMForegroundLinearLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2299 = new Rect();
        this.f2300 = new Rect();
        this.f2302 = true;
        this.f2301 = false;
        this.f2298 = R.styleable.AppCompatTheme_windowActionModeOverlay;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5859, i2, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f2297;
        if (drawable != null) {
            if (this.f2301) {
                this.f2301 = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                boolean z = this.f2302;
                Rect rect = this.f2299;
                if (z) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                int i2 = this.f2298;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Rect rect2 = this.f2300;
                Gravity.apply(i2, intrinsicWidth, intrinsicHeight, rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2297;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f2297.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f2297;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f2298;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2297;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.f2301 = z;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f2301 = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f2297;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f2297);
            }
            this.f2297 = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f2298 == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i2) {
        if (this.f2298 != i2) {
            if ((8388615 & i2) == 0) {
                i2 |= 8388611;
            }
            if ((i2 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                i2 |= 48;
            }
            this.f2298 = i2;
            if (i2 == 119 && this.f2297 != null) {
                this.f2297.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2297;
    }
}
