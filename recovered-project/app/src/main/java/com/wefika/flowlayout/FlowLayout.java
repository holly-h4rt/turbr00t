package com.wefika.flowlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import i.h02;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ArrayList f2445;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f2446;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f2447;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ArrayList f2448;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ArrayList f2449;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public int f2450;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2450 = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h02.f6408);
            try {
                this.f2450 = obtainStyledAttributes.getInt(0, -1);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2446 = 0;
        this.f2447 = 8388659;
        this.f2449 = new ArrayList();
        this.f2448 = new ArrayList();
        this.f2445 = new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h02.f6409, i2, 0);
        try {
            int i3 = obtainStyledAttributes.getInt(0, -1);
            if (i3 > 0) {
                setGravity(i3);
            }
            this.f2446 = (int) obtainStyledAttributes.getDimension(3, 0.0f);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, com.wefika.flowlayout.FlowLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.f2450 = -1;
        return marginLayoutParams;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, com.wefika.flowlayout.FlowLayout$LayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.f2450 = -1;
        return marginLayoutParams;
    }

    public int getGravity() {
        return this.f2447;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i8;
        int i9;
        int i10;
        ArrayList arrayList4 = this.f2449;
        arrayList4.clear();
        ArrayList arrayList5 = this.f2448;
        arrayList5.clear();
        ArrayList arrayList6 = this.f2445;
        arrayList6.clear();
        int width = getWidth();
        int height = getHeight();
        int paddingTop = getPaddingTop();
        ArrayList arrayList7 = new ArrayList();
        int i11 = this.f2447 & 7;
        float f = i11 != 1 ? i11 != 5 ? 0.0f : 1.0f : 0.5f;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i6 = 8;
            if (i12 >= getChildCount()) {
                break;
            }
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() == 8) {
                i10 = height;
            } else {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                i10 = height;
                int measuredHeight = childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                if (i14 + measuredWidth > width) {
                    arrayList5.add(Integer.valueOf(i13));
                    arrayList4.add(arrayList7);
                    arrayList6.add(Integer.valueOf(getPaddingLeft() + ((int) ((width - i14) * f))));
                    paddingTop += i13;
                    arrayList7 = new ArrayList();
                    i13 = 0;
                    i14 = 0;
                }
                i14 += measuredWidth;
                i13 = Math.max(i13, measuredHeight + this.f2446);
                arrayList7.add(childAt);
            }
            i12++;
            height = i10;
        }
        int i15 = height;
        arrayList5.add(Integer.valueOf(i13));
        arrayList4.add(arrayList7);
        arrayList6.add(Integer.valueOf(getPaddingLeft() + ((int) ((width - i14) * f))));
        int i16 = paddingTop + i13;
        int i17 = this.f2447 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int i18 = i17 != 16 ? i17 != 80 ? 0 : i15 - i16 : (i15 - i16) / 2;
        int size = arrayList4.size();
        int paddingTop2 = getPaddingTop();
        int i19 = 0;
        while (i19 < size) {
            int intValue = ((Integer) arrayList5.get(i19)).intValue();
            List list = (List) arrayList4.get(i19);
            int intValue2 = ((Integer) arrayList6.get(i19)).intValue();
            int size2 = list.size();
            int i20 = 0;
            while (i20 < size2) {
                View view = (View) list.get(i20);
                if (view.getVisibility() == i6) {
                    i7 = paddingTop2;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    arrayList3 = arrayList6;
                } else {
                    LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                    int i21 = ((ViewGroup.MarginLayoutParams) layoutParams2).height;
                    i7 = paddingTop2;
                    int i22 = layoutParams2.f2450;
                    arrayList = arrayList4;
                    if (i21 == -1) {
                        int i23 = ((ViewGroup.MarginLayoutParams) layoutParams2).width;
                        arrayList2 = arrayList5;
                        if (i23 == -1) {
                            i9 = 1073741824;
                        } else if (i23 >= 0) {
                            i9 = 1073741824;
                            arrayList3 = arrayList6;
                            view.measure(View.MeasureSpec.makeMeasureSpec(i23, i9), View.MeasureSpec.makeMeasureSpec((intValue - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin, 1073741824));
                        } else {
                            i9 = Integer.MIN_VALUE;
                        }
                        i23 = i14;
                        arrayList3 = arrayList6;
                        view.measure(View.MeasureSpec.makeMeasureSpec(i23, i9), View.MeasureSpec.makeMeasureSpec((intValue - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin, 1073741824));
                    } else {
                        arrayList2 = arrayList5;
                        arrayList3 = arrayList6;
                    }
                    int measuredWidth2 = view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight();
                    if (Gravity.isVertical(i22)) {
                        if (i22 == 16 || i22 == 17) {
                            i8 = (((intValue - measuredHeight2) - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) / 2;
                        } else if (i22 == 80) {
                            i8 = ((intValue - measuredHeight2) - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        int i24 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                        int i25 = i8;
                        int i26 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        view.layout(intValue2 + i24, i7 + i26 + i25 + i18, intValue2 + measuredWidth2 + i24, i7 + measuredHeight2 + i26 + i25 + i18);
                        intValue2 = measuredWidth2 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + intValue2;
                    }
                    i8 = 0;
                    int i242 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                    int i252 = i8;
                    int i262 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                    view.layout(intValue2 + i242, i7 + i262 + i252 + i18, intValue2 + measuredWidth2 + i242, i7 + measuredHeight2 + i262 + i252 + i18);
                    intValue2 = measuredWidth2 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + intValue2;
                }
                i20++;
                paddingTop2 = i7;
                arrayList5 = arrayList2;
                arrayList4 = arrayList;
                arrayList6 = arrayList3;
                i6 = 8;
            }
            paddingTop2 += intValue;
            i19++;
            i6 = 8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int max;
        super.onMeasure(i2, i3);
        int size = (View.MeasureSpec.getSize(i2) - getPaddingLeft()) - getPaddingRight();
        int size2 = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childCount = getChildCount();
        int i10 = paddingBottom;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            boolean z = i4 == childCount + (-1);
            if (childAt.getVisibility() == 8) {
                i4 = z ? 0 : i4 + 1;
                i12 = Math.max(i12, i11);
                i10 += i13;
            } else {
                measureChildWithMargins(childAt, i2, i11, i3, i10);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int i14 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                if (i14 == -1) {
                    i14 = size - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                } else if (i14 < 0) {
                    i14 = size;
                    i5 = Integer.MIN_VALUE;
                    i6 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                    if (i6 < 0) {
                        i7 = i10;
                        i8 = 1073741824;
                    } else if (mode2 == 0) {
                        i7 = i10;
                        i8 = 0;
                        i6 = 0;
                    } else {
                        i7 = i10;
                        i8 = Integer.MIN_VALUE;
                        i6 = size2;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i14, i5), View.MeasureSpec.makeMeasureSpec(i6, i8));
                    int measuredWidth = childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    i9 = i11 + measuredWidth;
                    if (i9 <= size) {
                        i12 = Math.max(i12, i11);
                        i10 = i7 + i13;
                        max = childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + this.f2446;
                        i11 = measuredWidth;
                    } else {
                        max = Math.max(i13, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                        i11 = i9;
                        i10 = i7;
                    }
                    i13 = max;
                    if (!z) {
                    }
                    i12 = Math.max(i12, i11);
                    i10 += i13;
                }
                i5 = 1073741824;
                i6 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                if (i6 < 0) {
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i14, i5), View.MeasureSpec.makeMeasureSpec(i6, i8));
                int measuredWidth2 = childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                i9 = i11 + measuredWidth2;
                if (i9 <= size) {
                }
                i13 = max;
                if (!z) {
                }
                i12 = Math.max(i12, i11);
                i10 += i13;
            }
        }
        int i15 = i10;
        int paddingRight = getPaddingRight() + getPaddingLeft() + i12;
        if (mode != 1073741824) {
            size = paddingRight;
        }
        if (mode2 != 1073741824) {
            size2 = i15;
        }
        setMeasuredDimension(size, size2);
    }

    public void setGravity(int i2) {
        if (this.f2447 != i2) {
            if ((8388615 & i2) == 0) {
                i2 |= 8388611;
            }
            if ((i2 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
                i2 |= 48;
            }
            this.f2447 = i2;
            requestLayout();
        }
    }
}
