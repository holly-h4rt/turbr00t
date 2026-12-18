package com.rengwuxian.materialedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.widget.RelativeLayout;
import i.g02;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class IDMForegroundRelativeLayout extends RelativeLayout {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Drawable f2303;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f2304;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Rect f2305;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Rect f2306;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f2307;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f2308;

    public IDMForegroundRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2305 = new Rect();
        this.f2306 = new Rect();
        this.f2308 = true;
        this.f2307 = false;
        this.f2304 = R.styleable.AppCompatTheme_windowActionModeOverlay;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5863, 0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        obtainStyledAttributes.recycle();
    }

    public IDMForegroundRelativeLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2305 = new Rect();
        this.f2306 = new Rect();
        this.f2308 = true;
        this.f2307 = false;
        this.f2304 = R.styleable.AppCompatTheme_windowActionModeOverlay;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g02.f5863, i2, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f2303;
        if (drawable != null) {
            if (this.f2307) {
                this.f2307 = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                boolean z = this.f2308;
                Rect rect = this.f2305;
                if (z) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                int i2 = this.f2304;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Rect rect2 = this.f2306;
                Gravity.apply(i2, intrinsicWidth, intrinsicHeight, rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2303;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f2303.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f2303;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f2304;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2303;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.f2307 = z;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f2307 = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f2303;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f2303);
            }
            this.f2303 = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f2304 == 119) {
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
        if (this.f2304 != i2) {
            if ((8388615 & i2) == 0) {
                i2 |= 8388611;
            }
            if ((i2 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                i2 |= 48;
            }
            this.f2304 = i2;
            if (i2 == 119 && this.f2303 != null) {
                this.f2303.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2303;
    }
}
