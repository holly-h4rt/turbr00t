package com.codetroopers.betterpickers.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.viewpager.widget.ViewPager;
import com.turbr00t.idm.R;
import i.e02;
import i.i73;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UnderlinePageIndicatorPicker extends View implements i73 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f2043;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f2044;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final int f2045;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Paint f2046;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ViewPager f2047;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f2048;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public i73 f2049;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public PickerLinearLayout f2050;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f2051;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public float f2052;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f2053;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f2054;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f2054);
        }
    }

    public UnderlinePageIndicatorPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2046 = new Paint(1);
        this.f2052 = -1.0f;
        this.f2053 = -1;
        this.f2050 = null;
    }

    public UnderlinePageIndicatorPicker(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2046 = new Paint(1);
        this.f2052 = -1.0f;
        this.f2053 = -1;
        this.f2050 = null;
        int color = context.getResources().getColor(R.color.dialog_text_color_holo_dark);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e02.f4769, i2, 0);
        obtainStyledAttributes.getColor(6, color);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        obtainStyledAttributes.recycle();
        this.f2045 = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }

    public int getSelectedColor() {
        return this.f2046.getColor();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        PickerLinearLayout pickerLinearLayout;
        int i2;
        super.onDraw(canvas);
        int count = this.f2047.getAdapter().getCount();
        if (isInEditMode() || count == 0 || (pickerLinearLayout = this.f2050) == null) {
            return;
        }
        View mo2681 = pickerLinearLayout.mo2681(this.f2043);
        float left = mo2681.getLeft();
        float right = mo2681.getRight();
        if (this.f2044 > 0.0f && (i2 = this.f2043) < count - 1) {
            View mo26812 = this.f2050.mo2681(i2 + 1);
            float left2 = mo26812.getLeft();
            float right2 = mo26812.getRight();
            float f = this.f2044;
            float f2 = 1.0f - f;
            left = (left * f2) + (left2 * f);
            right = (f2 * right) + (f * right2);
        }
        canvas.drawRect(left, getPaddingBottom(), right, getHeight() - getPaddingBottom(), this.f2046);
    }

    @Override // i.i73
    public final void onPageScrollStateChanged(int i2) {
        this.f2048 = i2;
        i73 i73Var = this.f2049;
        if (i73Var != null) {
            i73Var.onPageScrollStateChanged(i2);
        }
    }

    @Override // i.i73
    public final void onPageScrolled(int i2, float f, int i3) {
        this.f2043 = i2;
        this.f2044 = f;
        invalidate();
        i73 i73Var = this.f2049;
        if (i73Var != null) {
            i73Var.onPageScrolled(i2, f, i3);
        }
    }

    @Override // i.i73
    public final void onPageSelected(int i2) {
        if (this.f2048 == 0) {
            this.f2043 = i2;
            this.f2044 = 0.0f;
            invalidate();
        }
        i73 i73Var = this.f2049;
        if (i73Var != null) {
            i73Var.onPageSelected(i2);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f2043 = savedState.f2054;
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, com.codetroopers.betterpickers.widget.UnderlinePageIndicatorPicker$SavedState] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f2054 = this.f2043;
        return baseSavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x;
        int i2;
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        ViewPager viewPager = this.f2047;
        if (viewPager == null || viewPager.getAdapter().getCount() == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x2 = motionEvent.getX(motionEvent.findPointerIndex(this.f2053));
                    float f = x2 - this.f2052;
                    if (!this.f2051 && Math.abs(f) > this.f2045) {
                        this.f2051 = true;
                    }
                    if (!this.f2051) {
                        return true;
                    }
                    this.f2052 = x2;
                    if (!this.f2047.isFakeDragging() && !this.f2047.beginFakeDrag()) {
                        return true;
                    }
                    this.f2047.fakeDragBy(f);
                    return true;
                }
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f2052 = motionEvent.getX(actionIndex);
                        this.f2053 = motionEvent.getPointerId(actionIndex);
                        return true;
                    }
                    if (action != 6) {
                        return true;
                    }
                    int actionIndex2 = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex2);
                    int i3 = this.f2053;
                    if (pointerId == i3) {
                        i3 = motionEvent.getPointerId(actionIndex2 == 0 ? 1 : 0);
                        this.f2053 = i3;
                    }
                    x = motionEvent.getX(motionEvent.findPointerIndex(i3));
                }
            }
            if (!this.f2051) {
                int count = this.f2047.getAdapter().getCount();
                float width = getWidth();
                float f2 = width / 2.0f;
                float f3 = width / 6.0f;
                if (this.f2043 <= 0 || motionEvent.getX() >= f2 - f3) {
                    if (this.f2043 < count - 1 && motionEvent.getX() > f2 + f3) {
                        if (action == 3) {
                            return true;
                        }
                        i2 = this.f2043 + 1;
                    }
                } else {
                    if (action == 3) {
                        return true;
                    }
                    i2 = this.f2043 - 1;
                }
                this.f2047.setCurrentItem(i2);
                return true;
            }
            this.f2051 = false;
            this.f2053 = -1;
            if (!this.f2047.isFakeDragging()) {
                return true;
            }
            this.f2047.endFakeDrag();
            return true;
        }
        this.f2053 = motionEvent.getPointerId(0);
        x = motionEvent.getX();
        this.f2052 = x;
        return true;
    }

    public void setCurrentItem(int i2) {
        ViewPager viewPager = this.f2047;
        if (viewPager == null) {
            jk.m6318("ViewPager has not been bound.");
            return;
        }
        viewPager.setCurrentItem(i2);
        this.f2043 = i2;
        invalidate();
    }

    public void setOnPageChangeListener(i73 i73Var) {
        this.f2049 = i73Var;
    }

    public void setSelectedColor(int i2) {
        this.f2046.setColor(i2);
        invalidate();
    }

    public void setTitleView(PickerLinearLayout pickerLinearLayout) {
        this.f2050 = pickerLinearLayout;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f2047;
        if (viewPager2 != viewPager) {
            if (viewPager2 != null) {
                viewPager2.setOnPageChangeListener(null);
            }
            if (viewPager.getAdapter() == null) {
                jk.m6318("ViewPager does not have adapter instance.");
                return;
            }
            this.f2047 = viewPager;
            viewPager.setOnPageChangeListener(this);
            invalidate();
        }
    }
}
