package androidx.slidingpanelayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.flexbox.FlexItem;
import i.i63;
import i.jk;
import i.l63;
import i.rf2;
import i.sf2;
import i.tf2;
import i.u53;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final /* synthetic */ int f1535 = 0;
    public boolean O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f1536;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f1537;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public View f1538;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f1539;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f1540;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Drawable f1541;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Drawable f1542;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final Rect f1543;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final ArrayList f1544;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f1545;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f1546;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f1547;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final l63 f1548;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f1549;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public float f1550;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float f1551;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public float f1552;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public float f1553;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: ۦۖ۠, reason: contains not printable characters */
        public static final int[] f1554 = {R.attr.layout_weight};

        /* renamed from: ۦۖۢ, reason: contains not printable characters */
        public Paint f1555;

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public boolean f1556;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public float f1557;

        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        public boolean f1558;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1557 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1554);
            this.f1557 = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public boolean f1559;

        public SavedState(Parcel parcel) {
            super(parcel, null);
            this.f1559 = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f1559 ? 1 : 0);
        }
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f1539 = -858993460;
        this.f1549 = true;
        this.f1543 = new Rect();
        this.f1544 = new ArrayList();
        float f = context.getResources().getDisplayMetrics().density;
        this.f1536 = (int) ((32.0f * f) + 0.5f);
        setWillNotDraw(false);
        i63.m6030(this, new rf2(this));
        setImportantForAccessibility(1);
        l63 m6686 = l63.m6686(this, 0.5f, new a(this));
        this.f1548 = m6686;
        m6686.f8827 = f * 400.0f;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        l63 l63Var = this.f1548;
        if (l63Var.m6700()) {
            if (!this.f1537) {
                l63Var.m6702();
            } else {
                u53 u53Var = i63.f7043;
                postInvalidateOnAnimation();
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i2;
        int i3;
        super.draw(canvas);
        Drawable drawable = m2555() ? this.f1541 : this.f1542;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (m2555()) {
            i3 = childAt.getRight();
            i2 = intrinsicWidth + i3;
        } else {
            int left = childAt.getLeft();
            int i4 = left - intrinsicWidth;
            i2 = left;
            i3 = i4;
        }
        drawable.setBounds(i3, top, i2, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int save = canvas.save();
        if (this.f1537 && !layoutParams.f1556 && this.f1538 != null) {
            Rect rect = this.f1543;
            canvas.getClipBounds(rect);
            if (m2555()) {
                rect.left = Math.max(rect.left, this.f1538.getRight());
            } else {
                rect.right = Math.min(rect.right, this.f1538.getLeft());
            }
            canvas.clipRect(rect);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.f1557 = 0.0f;
        return marginLayoutParams;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.f1557 = 0.0f;
        return marginLayoutParams;
    }

    public int getCoveredFadeColor() {
        return this.f1540;
    }

    public int getParallaxDistance() {
        return this.f1546;
    }

    public int getSliderFadeColor() {
        return this.f1539;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1549 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1549 = true;
        ArrayList arrayList = this.f1544;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((sf2) arrayList.get(i2)).run();
        }
        arrayList.clear();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = this.f1537;
        l63 l63Var = this.f1548;
        if (!z2 && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            l63Var.getClass();
            this.O = !l63.m6685(childAt, x, y);
        }
        if (!this.f1537 || (this.f1545 && actionMasked != 0)) {
            l63Var.m6701();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked != 3 && actionMasked != 1) {
            if (actionMasked == 0) {
                this.f1545 = false;
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                this.f1550 = x2;
                this.f1551 = y2;
                l63Var.getClass();
                if (l63.m6685(this.f1538, (int) x2, (int) y2) && m2553(this.f1538)) {
                    z = true;
                    if (!l63Var.m6705(motionEvent) || z) {
                    }
                }
            } else if (actionMasked == 2) {
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                float abs = Math.abs(x3 - this.f1550);
                float abs2 = Math.abs(y3 - this.f1551);
                if (abs > l63Var.f8839 && abs2 > abs) {
                    l63Var.m6701();
                    this.f1545 = true;
                }
            }
            z = false;
            return !l63Var.m6705(motionEvent) ? true : true;
        }
        l63Var.m6701();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int paddingLeft;
        int paddingRight;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean m2555 = m2555();
        l63 l63Var = this.f1548;
        if (m2555) {
            l63Var.f8823 = 2;
        } else {
            l63Var.f8823 = 1;
        }
        int i11 = i4 - i2;
        if (m2555) {
            paddingLeft = getPaddingRight();
            paddingRight = getPaddingLeft();
        } else {
            paddingLeft = getPaddingLeft();
            paddingRight = getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f1549) {
            this.f1552 = (this.f1537 && this.O) ? 1.0f : 0.0f;
        }
        int i12 = paddingLeft;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.f1556) {
                    int i14 = i11 - paddingRight;
                    int min = (Math.min(paddingLeft, i14 - this.f1536) - i12) - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    this.f1547 = min;
                    int i15 = m2555 ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    layoutParams.f1558 = (measuredWidth / 2) + ((i12 + i15) + min) > i14;
                    float f = min;
                    int i16 = (int) (this.f1552 * f);
                    i6 = i15 + i16 + i12;
                    this.f1552 = i16 / f;
                } else if (!this.f1537 || (i7 = this.f1546) == 0) {
                    i6 = paddingLeft;
                } else {
                    i8 = (int) ((1.0f - this.f1552) * i7);
                    i6 = paddingLeft;
                    if (m2555) {
                        i9 = i6 - i8;
                        i10 = i9 + measuredWidth;
                    } else {
                        i10 = (i11 - i6) + i8;
                        i9 = i10 - measuredWidth;
                    }
                    childAt.layout(i9, paddingTop, i10, childAt.getMeasuredHeight() + paddingTop);
                    i12 = i6;
                    paddingLeft = childAt.getWidth() + paddingLeft;
                }
                i8 = 0;
                if (m2555) {
                }
                childAt.layout(i9, paddingTop, i10, childAt.getMeasuredHeight() + paddingTop);
                i12 = i6;
                paddingLeft = childAt.getWidth() + paddingLeft;
            }
        }
        if (this.f1549) {
            if (this.f1537) {
                if (this.f1546 != 0) {
                    m2552(this.f1552);
                }
                if (((LayoutParams) this.f1538.getLayoutParams()).f1558) {
                    m2554(this.f1539, this.f1552, this.f1538);
                }
            } else {
                for (int i17 = 0; i17 < childCount; i17++) {
                    m2554(this.f1539, 0.0f, getChildAt(i17));
                }
            }
            m2551(this.f1538);
        }
        this.f1549 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0095, code lost:
    
        if (((android.view.ViewGroup.MarginLayoutParams) r6).width == 0) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0101 A[EDGE_INSN: B:49:0x0101->B:50:0x0101 BREAK  A[LOOP:0: B:14:0x0071->B:21:0x00fa], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0110  */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r1v20, types: [int, boolean] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i2, int i3) {
        String str;
        boolean z;
        int paddingTop;
        int i4;
        int paddingLeft;
        int childCount;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int i9;
        int measuredHeight;
        int makeMeasureSpec;
        int makeMeasureSpec2;
        int i10;
        int measuredHeight2;
        int makeMeasureSpec3;
        l63 l63Var;
        int i11;
        int makeMeasureSpec4;
        int i12;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode == 1073741824) {
            if (mode2 == 0) {
                if (!isInEditMode()) {
                    str = "Height must not be UNSPECIFIED";
                    jk.m6318(str);
                    return;
                } else if (mode2 == 0) {
                    size2 = 300;
                    mode2 = Integer.MIN_VALUE;
                }
            }
            z = false;
            if (mode2 == Integer.MIN_VALUE) {
            }
            paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            childCount = getChildCount();
            this.f1538 = null;
            i5 = 0;
            z2 = 0;
            int i13 = paddingLeft;
            float f = 0.0f;
            while (true) {
                i6 = 8;
                if (i5 < childCount) {
                }
                i5++;
                paddingLeft = i12;
                z = false;
                z2 = z2;
            }
            i7 = paddingLeft;
            if (z2 == 0) {
            }
            int i14 = i7 - this.f1536;
            i8 = 0;
            while (i8 < childCount) {
            }
            setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + i4);
            this.f1537 = z2;
            l63Var = this.f1548;
            if (l63Var.f8840 == 0) {
            } else {
                return;
            }
        }
        if (!isInEditMode()) {
            str = "Width must have an exact value or MATCH_PARENT";
            jk.m6318(str);
            return;
        }
        if (mode != Integer.MIN_VALUE && mode == 0) {
            size = 300;
        }
        z = false;
        if (mode2 == Integer.MIN_VALUE) {
            i4 = mode2 != 1073741824 ? 0 : (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = i4;
        } else {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            i4 = 0;
        }
        paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        childCount = getChildCount();
        this.f1538 = null;
        i5 = 0;
        z2 = 0;
        int i132 = paddingLeft;
        float f2 = 0.0f;
        while (true) {
            i6 = 8;
            if (i5 < childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                layoutParams.f1558 = z;
            } else {
                float f3 = layoutParams.f1557;
                if (f3 > 0.0f) {
                    f2 += f3;
                }
                int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                if (i16 == -2) {
                    makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i15, Integer.MIN_VALUE);
                    i11 = Integer.MIN_VALUE;
                } else {
                    i11 = Integer.MIN_VALUE;
                    if (i16 == -1) {
                        i16 = paddingLeft - i15;
                    }
                    makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                }
                int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                i12 = paddingLeft;
                childAt.measure(makeMeasureSpec4, i17 == -2 ? View.MeasureSpec.makeMeasureSpec(paddingTop, i11) : i17 == -1 ? View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824) : View.MeasureSpec.makeMeasureSpec(i17, 1073741824));
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                if (mode2 == i11 && measuredHeight3 > i4) {
                    i4 = Math.min(measuredHeight3, paddingTop);
                }
                i132 -= measuredWidth;
                ?? r1 = i132 >>> 31;
                layoutParams.f1556 = r1;
                z2 = (z2 ? 1 : 0) | r1;
                if (i132 < 0) {
                    this.f1538 = childAt;
                }
                i5++;
                paddingLeft = i12;
                z = false;
                z2 = z2;
            }
            i12 = paddingLeft;
            i5++;
            paddingLeft = i12;
            z = false;
            z2 = z2;
        }
        i7 = paddingLeft;
        if (z2 == 0 || f2 > 0.0f) {
            int i142 = i7 - this.f1536;
            i8 = 0;
            while (i8 < childCount) {
                View childAt2 = getChildAt(i8);
                if (childAt2.getVisibility() != i6) {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    if (childAt2.getVisibility() != i6) {
                        int i18 = ((ViewGroup.MarginLayoutParams) layoutParams2).width;
                        float f4 = layoutParams2.f1557;
                        boolean z3 = i18 == 0 && f4 > 0.0f;
                        int measuredWidth2 = z3 ? 0 : childAt2.getMeasuredWidth();
                        if (z2 == 0 || childAt2 == this.f1538) {
                            if (f4 > 0.0f) {
                                if (((ViewGroup.MarginLayoutParams) layoutParams2).width == 0) {
                                    measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams2).height;
                                    if (measuredHeight == -2) {
                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                        i9 = 1073741824;
                                    } else if (measuredHeight == -1) {
                                        i9 = 1073741824;
                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                    } else {
                                        i9 = 1073741824;
                                    }
                                    if (z2 == 0) {
                                        int i19 = i7 - (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i19, i9);
                                        if (measuredWidth2 == i19) {
                                        }
                                    } else {
                                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth2 + ((int) ((f4 * Math.max(0, i132)) / f2)), 1073741824);
                                    }
                                    childAt2.measure(makeMeasureSpec2, makeMeasureSpec);
                                } else {
                                    i9 = 1073741824;
                                    measuredHeight = childAt2.getMeasuredHeight();
                                }
                                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, i9);
                                if (z2 == 0) {
                                }
                                childAt2.measure(makeMeasureSpec2, makeMeasureSpec);
                            }
                        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).width < 0 && (measuredWidth2 > i142 || f4 > 0.0f)) {
                            if (z3) {
                                measuredHeight2 = ((ViewGroup.MarginLayoutParams) layoutParams2).height;
                                if (measuredHeight2 == -2) {
                                    makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                    i10 = 1073741824;
                                } else if (measuredHeight2 == -1) {
                                    i10 = 1073741824;
                                    makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                } else {
                                    i10 = 1073741824;
                                }
                                childAt2.measure(View.MeasureSpec.makeMeasureSpec(i142, i10), makeMeasureSpec3);
                            } else {
                                i10 = 1073741824;
                                measuredHeight2 = childAt2.getMeasuredHeight();
                            }
                            makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, i10);
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i142, i10), makeMeasureSpec3);
                        }
                    }
                }
                i8++;
                i6 = 8;
            }
        }
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + i4);
        this.f1537 = z2;
        l63Var = this.f1548;
        if (l63Var.f8840 == 0 && z2 == 0) {
            l63Var.m6702();
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        boolean z;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        boolean z2 = savedState.f1559;
        boolean z3 = this.f1549;
        if (z2) {
            if (z3 || m2550(1.0f)) {
                z = true;
                this.O = z;
            }
        } else if (z3 || m2550(0.0f)) {
            z = false;
            this.O = z;
        }
        this.O = savedState.f1559;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Parcelable, androidx.customview.view.AbsSavedState, androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        boolean z = this.f1537;
        absSavedState.f1559 = z ? !z || this.f1552 == 1.0f : this.O;
        return absSavedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            this.f1549 = true;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f1537) {
            return super.onTouchEvent(motionEvent);
        }
        l63 l63Var = this.f1548;
        l63Var.m6690(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f1550 = x;
            this.f1551 = y;
        } else if (actionMasked == 1 && m2553(this.f1538)) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float f = x2 - this.f1550;
            float f2 = y2 - this.f1551;
            int i2 = l63Var.f8839;
            if ((f2 * f2) + (f * f) < i2 * i2 && l63.m6685(this.f1538, (int) x2, (int) y2) && (this.f1549 || m2550(0.0f))) {
                this.O = false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f1537) {
            return;
        }
        this.O = view == this.f1538;
    }

    public void setCoveredFadeColor(int i2) {
        this.f1540 = i2;
    }

    public void setPanelSlideListener(tf2 tf2Var) {
    }

    public void setParallaxDistance(int i2) {
        this.f1546 = i2;
        requestLayout();
    }

    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.f1542 = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.f1541 = drawable;
    }

    public void setShadowResource(int i2) {
        setShadowDrawable(getResources().getDrawable(i2));
    }

    public void setShadowResourceLeft(int i2) {
        setShadowDrawableLeft(ContextCompat.getDrawable(getContext(), i2));
    }

    public void setShadowResourceRight(int i2) {
        setShadowDrawableRight(ContextCompat.getDrawable(getContext(), i2));
    }

    public void setSliderFadeColor(int i2) {
        this.f1539 = i2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m2550(float f) {
        int paddingLeft;
        if (!this.f1537) {
            return false;
        }
        boolean m2555 = m2555();
        LayoutParams layoutParams = (LayoutParams) this.f1538.getLayoutParams();
        if (m2555) {
            int paddingRight = getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            paddingLeft = (int) (getWidth() - (((f * this.f1547) + paddingRight) + this.f1538.getWidth()));
        } else {
            paddingLeft = (int) ((f * this.f1547) + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
        }
        View view = this.f1538;
        if (!this.f1548.m6706(view, paddingLeft, view.getTop())) {
            return false;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
        u53 u53Var = i63.f7043;
        postInvalidateOnAnimation();
        return true;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2551(View view) {
        int paddingLeft;
        int width;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        View view2 = view;
        boolean m2555 = m2555();
        if (m2555) {
            paddingLeft = getWidth() - getPaddingRight();
            width = getPaddingLeft();
        } else {
            paddingLeft = getPaddingLeft();
            width = getWidth() - getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !view2.isOpaque()) {
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        } else {
            i2 = view2.getLeft();
            i3 = view2.getRight();
            i4 = view2.getTop();
            i5 = view2.getBottom();
        }
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = getChildAt(i6);
            if (childAt == view2) {
                return;
            }
            if (childAt.getVisibility() == 8) {
                z = m2555;
            } else {
                z = m2555;
                childAt.setVisibility((Math.max(m2555 ? width : paddingLeft, childAt.getLeft()) < i2 || Math.max(paddingTop, childAt.getTop()) < i4 || Math.min(m2555 ? paddingLeft : width, childAt.getRight()) > i3 || Math.min(height, childAt.getBottom()) > i5) ? 0 : 4);
            }
            i6++;
            view2 = view;
            m2555 = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2552(float f) {
        boolean z;
        int childCount;
        boolean m2555 = m2555();
        LayoutParams layoutParams = (LayoutParams) this.f1538.getLayoutParams();
        if (layoutParams.f1558) {
            if ((m2555 ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) <= 0) {
                z = true;
                childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if (childAt != this.f1538) {
                        float f2 = 1.0f - this.f1553;
                        float f3 = this.f1546;
                        this.f1553 = f;
                        int i3 = ((int) (f2 * f3)) - ((int) ((1.0f - f) * f3));
                        if (m2555) {
                            i3 = -i3;
                        }
                        childAt.offsetLeftAndRight(i3);
                        if (z) {
                            float f4 = this.f1553;
                            m2554(this.f1540, m2555 ? f4 - 1.0f : 1.0f - f4, childAt);
                        }
                    }
                }
            }
        }
        z = false;
        childCount = getChildCount();
        while (i2 < childCount) {
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m2553(View view) {
        if (view != null) {
            return this.f1537 && ((LayoutParams) view.getLayoutParams()).f1558 && this.f1552 > 0.0f;
        }
        return false;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2554(int i2, float f, View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f <= 0.0f || i2 == 0) {
            if (view.getLayerType() != 0) {
                Paint paint = layoutParams.f1555;
                if (paint != null) {
                    paint.setColorFilter(null);
                }
                sf2 sf2Var = new sf2(this, view);
                this.f1544.add(sf2Var);
                u53 u53Var = i63.f7043;
                postOnAnimation(sf2Var);
                return;
            }
            return;
        }
        int i3 = (((int) ((((-16777216) & i2) >>> 24) * f)) << 24) | (i2 & FlexItem.MAX_SIZE);
        Paint paint2 = layoutParams.f1555;
        if (paint2 == null) {
            paint2 = new Paint();
            layoutParams.f1555 = paint2;
        }
        paint2.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_OVER));
        if (view.getLayerType() != 2) {
            view.setLayerType(2, layoutParams.f1555);
        }
        Paint paint3 = ((LayoutParams) view.getLayoutParams()).f1555;
        u53 u53Var2 = i63.f7043;
        view.setLayerPaint(paint3);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m2555() {
        u53 u53Var = i63.f7043;
        return getLayoutDirection() == 1;
    }
}
