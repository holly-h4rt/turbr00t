package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import i.f30;
import i.jk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FlexboxHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int INITIAL_CAPACITY = 10;
    private static final long MEASURE_SPEC_WIDTH_MASK = 4294967295L;
    private boolean[] mChildrenFrozen;
    private final FlexContainer mFlexContainer;
    int[] mIndexToFlexLine;
    long[] mMeasureSpecCache;
    private long[] mMeasuredSizeCache;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class FlexLinesResult {
        int mChildState;
        List<FlexLine> mFlexLines;

        public void reset() {
            this.mFlexLines = null;
            this.mChildState = 0;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Order implements Comparable<Order> {
        int index;
        int order;

        private Order() {
        }

        @Override // java.lang.Comparable
        public int compareTo(Order order) {
            int i2 = this.order;
            int i3 = order.order;
            return i2 != i3 ? i2 - i3 : this.index - order.index;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Order{order=");
            sb.append(this.order);
            sb.append(", index=");
            return f30.m5297(sb, this.index, '}');
        }
    }

    public FlexboxHelper(FlexContainer flexContainer) {
        this.mFlexContainer = flexContainer;
    }

    private void addFlexLine(List<FlexLine> list, FlexLine flexLine, int i2, int i3) {
        flexLine.mSumCrossSizeBefore = i3;
        this.mFlexContainer.onNewFlexLineAdded(flexLine);
        flexLine.mLastIndex = i2;
        list.add(flexLine);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void checkSizeConstraints(View view, int i2) {
        boolean z;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth < flexItem.getMinWidth()) {
            measuredWidth = flexItem.getMinWidth();
        } else {
            if (measuredWidth <= flexItem.getMaxWidth()) {
                z = false;
                if (measuredHeight >= flexItem.getMinHeight()) {
                    measuredHeight = flexItem.getMinHeight();
                } else if (measuredHeight > flexItem.getMaxHeight()) {
                    measuredHeight = flexItem.getMaxHeight();
                } else {
                    z2 = z;
                }
                if (z2) {
                    return;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(makeMeasureSpec, makeMeasureSpec2);
                updateMeasureCache(i2, makeMeasureSpec, makeMeasureSpec2, view);
                this.mFlexContainer.updateViewCache(i2, view);
                return;
            }
            measuredWidth = flexItem.getMaxWidth();
        }
        z = true;
        if (measuredHeight >= flexItem.getMinHeight()) {
        }
        if (z2) {
        }
    }

    private List<FlexLine> constructFlexLinesForAlignContentCenter(List<FlexLine> list, int i2, int i3) {
        int i4 = (i2 - i3) / 2;
        ArrayList arrayList = new ArrayList();
        FlexLine flexLine = new FlexLine();
        flexLine.mCrossSize = i4;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (i5 == 0) {
                arrayList.add(flexLine);
            }
            arrayList.add(list.get(i5));
            if (i5 == list.size() - 1) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    private List<Order> createOrders(int i2) {
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            FlexItem flexItem = (FlexItem) this.mFlexContainer.getFlexItemAt(i3).getLayoutParams();
            Order order = new Order();
            order.order = flexItem.getOrder();
            order.index = i3;
            arrayList.add(order);
        }
        return arrayList;
    }

    private void ensureChildrenFrozen(int i2) {
        boolean[] zArr = this.mChildrenFrozen;
        if (zArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.mChildrenFrozen = new boolean[i2];
            return;
        }
        int length = zArr.length;
        if (length >= i2) {
            Arrays.fill(zArr, false);
            return;
        }
        int i3 = length << 1;
        if (i3 >= i2) {
            i2 = i3;
        }
        this.mChildrenFrozen = new boolean[i2];
    }

    private void evaluateMinimumSizeForCompoundButton(CompoundButton compoundButton) {
        int minimumHeight;
        int i2;
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int minWidth = flexItem.getMinWidth();
        int minHeight = flexItem.getMinHeight();
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable == null) {
            i2 = 0;
            minimumHeight = 0;
        } else {
            int minimumWidth = buttonDrawable.getMinimumWidth();
            minimumHeight = buttonDrawable.getMinimumHeight();
            i2 = minimumWidth;
        }
        if (minWidth == -1) {
            minWidth = i2;
        }
        flexItem.setMinWidth(minWidth);
        if (minHeight == -1) {
            minHeight = minimumHeight;
        }
        flexItem.setMinHeight(minHeight);
    }

    private void expandFlexItems(int i2, int i3, FlexLine flexLine, int i4, int i5, boolean z) {
        int i6;
        float f;
        float f2;
        boolean z2;
        int i7;
        int i8;
        int i9;
        int i10;
        double d;
        double d2;
        float f3 = flexLine.mTotalFlexGrow;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i4 < (i6 = flexLine.mMainSize)) {
            return;
        }
        float f5 = (i4 - i6) / f3;
        flexLine.mMainSize = i5 + flexLine.mDividerLengthInMainSize;
        if (!z) {
            flexLine.mCrossSize = Integer.MIN_VALUE;
        }
        int i11 = 0;
        boolean z3 = false;
        int i12 = 0;
        float f6 = 0.0f;
        while (i11 < flexLine.mItemCount) {
            int i13 = flexLine.mFirstIndex + i11;
            View reorderedFlexItemAt = this.mFlexContainer.getReorderedFlexItemAt(i13);
            if (reorderedFlexItemAt == null || reorderedFlexItemAt.getVisibility() == 8) {
                f = f4;
                f2 = f5;
                z2 = z3;
                i7 = i11;
            } else {
                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                int flexDirection = this.mFlexContainer.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr = this.mMeasuredSizeCache;
                    f2 = f5;
                    z2 = z3;
                    if (jArr != null) {
                        measuredWidth = extractLowerInt(jArr[i13]);
                    }
                    int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr2 = this.mMeasuredSizeCache;
                    if (jArr2 != null) {
                        measuredHeight = extractHigherInt(jArr2[i13]);
                    }
                    if (this.mChildrenFrozen[i13] || flexItem.getFlexGrow() <= f) {
                        i7 = i11;
                    } else {
                        float flexGrow = (flexItem.getFlexGrow() * f2) + measuredWidth;
                        if (i11 == flexLine.mItemCount - 1) {
                            flexGrow += f6;
                            f6 = f;
                        }
                        int round = Math.round(flexGrow);
                        if (round > flexItem.getMaxWidth()) {
                            i9 = flexItem.getMaxWidth();
                            this.mChildrenFrozen[i13] = true;
                            flexLine.mTotalFlexGrow -= flexItem.getFlexGrow();
                            z2 = true;
                            i7 = i11;
                        } else {
                            float f7 = (flexGrow - round) + f6;
                            i7 = i11;
                            double d3 = f7;
                            if (d3 > 1.0d) {
                                i10 = round + 1;
                                d = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                i10 = round - 1;
                                d = d3 + 1.0d;
                            } else {
                                i9 = round;
                                f6 = f7;
                            }
                            i9 = i10;
                            f7 = (float) d;
                            f6 = f7;
                        }
                        int childHeightMeasureSpecInternal = getChildHeightMeasureSpecInternal(i3, flexItem, flexLine.mSumCrossSizeBefore);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
                        reorderedFlexItemAt.measure(makeMeasureSpec, childHeightMeasureSpecInternal);
                        int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                        updateMeasureCache(i13, makeMeasureSpec, childHeightMeasureSpecInternal, reorderedFlexItemAt);
                        this.mFlexContainer.updateViewCache(i13, reorderedFlexItemAt);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int max = Math.max(i12, measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom() + this.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                    flexLine.mMainSize = measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + flexLine.mMainSize;
                    i8 = max;
                } else {
                    int measuredHeight3 = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr3 = this.mMeasuredSizeCache;
                    if (jArr3 != null) {
                        measuredHeight3 = extractHigherInt(jArr3[i13]);
                    }
                    int measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr4 = this.mMeasuredSizeCache;
                    if (jArr4 != null) {
                        measuredWidth3 = extractLowerInt(jArr4[i13]);
                    }
                    if (!this.mChildrenFrozen[i13] && flexItem.getFlexGrow() > f) {
                        float flexGrow2 = (flexItem.getFlexGrow() * f5) + measuredHeight3;
                        if (i11 == flexLine.mItemCount - 1) {
                            flexGrow2 += f6;
                            f6 = f;
                        }
                        int round2 = Math.round(flexGrow2);
                        if (round2 > flexItem.getMaxHeight()) {
                            round2 = flexItem.getMaxHeight();
                            this.mChildrenFrozen[i13] = true;
                            flexLine.mTotalFlexGrow -= flexItem.getFlexGrow();
                            z3 = true;
                        } else {
                            float f8 = (flexGrow2 - round2) + f6;
                            double d4 = f8;
                            if (d4 > 1.0d) {
                                round2++;
                                d2 = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    round2--;
                                    d2 = d4 + 1.0d;
                                }
                                f6 = f8;
                            }
                            f8 = (float) d2;
                            f6 = f8;
                        }
                        int childWidthMeasureSpecInternal = getChildWidthMeasureSpecInternal(i2, flexItem, flexLine.mSumCrossSizeBefore);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        reorderedFlexItemAt.measure(childWidthMeasureSpecInternal, makeMeasureSpec2);
                        int measuredWidth4 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight4 = reorderedFlexItemAt.getMeasuredHeight();
                        updateMeasureCache(i13, childWidthMeasureSpecInternal, makeMeasureSpec2, reorderedFlexItemAt);
                        this.mFlexContainer.updateViewCache(i13, reorderedFlexItemAt);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    i8 = Math.max(i12, measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight() + this.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                    flexLine.mMainSize = measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom() + flexLine.mMainSize;
                    f2 = f5;
                    z2 = z3;
                    i7 = i11;
                }
                flexLine.mCrossSize = Math.max(flexLine.mCrossSize, i8);
                i12 = i8;
            }
            i11 = i7 + 1;
            f5 = f2;
            z3 = z2;
            f4 = f;
        }
        if (!z3 || i6 == flexLine.mMainSize) {
            return;
        }
        expandFlexItems(i2, i3, flexLine, i4, i5, true);
    }

    private int getChildHeightMeasureSpecInternal(int i2, FlexItem flexItem, int i3) {
        int minHeight;
        FlexContainer flexContainer = this.mFlexContainer;
        int childHeightMeasureSpec = flexContainer.getChildHeightMeasureSpec(i2, flexContainer.getPaddingTop() + this.mFlexContainer.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i3, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(childHeightMeasureSpec);
        if (size > flexItem.getMaxHeight()) {
            minHeight = flexItem.getMaxHeight();
        } else {
            if (size >= flexItem.getMinHeight()) {
                return childHeightMeasureSpec;
            }
            minHeight = flexItem.getMinHeight();
        }
        return View.MeasureSpec.makeMeasureSpec(minHeight, View.MeasureSpec.getMode(childHeightMeasureSpec));
    }

    private int getChildWidthMeasureSpecInternal(int i2, FlexItem flexItem, int i3) {
        int minWidth;
        FlexContainer flexContainer = this.mFlexContainer;
        int childWidthMeasureSpec = flexContainer.getChildWidthMeasureSpec(i2, flexContainer.getPaddingLeft() + this.mFlexContainer.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i3, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(childWidthMeasureSpec);
        if (size > flexItem.getMaxWidth()) {
            minWidth = flexItem.getMaxWidth();
        } else {
            if (size >= flexItem.getMinWidth()) {
                return childWidthMeasureSpec;
            }
            minWidth = flexItem.getMinWidth();
        }
        return View.MeasureSpec.makeMeasureSpec(minWidth, View.MeasureSpec.getMode(childWidthMeasureSpec));
    }

    private int getFlexItemMarginEndCross(FlexItem flexItem, boolean z) {
        return z ? flexItem.getMarginBottom() : flexItem.getMarginRight();
    }

    private int getFlexItemMarginEndMain(FlexItem flexItem, boolean z) {
        return z ? flexItem.getMarginRight() : flexItem.getMarginBottom();
    }

    private int getFlexItemMarginStartCross(FlexItem flexItem, boolean z) {
        return z ? flexItem.getMarginTop() : flexItem.getMarginLeft();
    }

    private int getFlexItemMarginStartMain(FlexItem flexItem, boolean z) {
        return z ? flexItem.getMarginLeft() : flexItem.getMarginTop();
    }

    private int getFlexItemSizeCross(FlexItem flexItem, boolean z) {
        return z ? flexItem.getHeight() : flexItem.getWidth();
    }

    private int getFlexItemSizeMain(FlexItem flexItem, boolean z) {
        return z ? flexItem.getWidth() : flexItem.getHeight();
    }

    private int getPaddingEndCross(boolean z) {
        FlexContainer flexContainer = this.mFlexContainer;
        return z ? flexContainer.getPaddingBottom() : flexContainer.getPaddingEnd();
    }

    private int getPaddingEndMain(boolean z) {
        FlexContainer flexContainer = this.mFlexContainer;
        return z ? flexContainer.getPaddingEnd() : flexContainer.getPaddingBottom();
    }

    private int getPaddingStartCross(boolean z) {
        FlexContainer flexContainer = this.mFlexContainer;
        return z ? flexContainer.getPaddingTop() : flexContainer.getPaddingStart();
    }

    private int getPaddingStartMain(boolean z) {
        FlexContainer flexContainer = this.mFlexContainer;
        return z ? flexContainer.getPaddingStart() : flexContainer.getPaddingTop();
    }

    private int getViewMeasuredSizeCross(View view, boolean z) {
        return z ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    private int getViewMeasuredSizeMain(View view, boolean z) {
        return z ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    private boolean isLastFlexItem(int i2, int i3, FlexLine flexLine) {
        return i2 == i3 - 1 && flexLine.getItemCountNotGone() != 0;
    }

    private boolean isWrapRequired(View view, int i2, int i3, int i4, int i5, FlexItem flexItem, int i6, int i7, int i8) {
        if (this.mFlexContainer.getFlexWrap() == 0) {
            return false;
        }
        if (!flexItem.isWrapBefore()) {
            if (i2 == 0) {
                return false;
            }
            int maxLine = this.mFlexContainer.getMaxLine();
            if (maxLine != -1 && maxLine <= i8 + 1) {
                return false;
            }
            int decorationLengthMainAxis = this.mFlexContainer.getDecorationLengthMainAxis(view, i6, i7);
            if (decorationLengthMainAxis > 0) {
                i5 += decorationLengthMainAxis;
            }
            if (i3 >= i4 + i5) {
                return false;
            }
        }
        return true;
    }

    private void shrinkFlexItems(int i2, int i3, FlexLine flexLine, int i4, int i5, boolean z) {
        float f;
        float f2;
        int i6;
        int i7;
        int i8;
        int i9 = flexLine.mMainSize;
        float f3 = flexLine.mTotalFlexShrink;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i4 > i9) {
            return;
        }
        float f5 = (i9 - i4) / f3;
        flexLine.mMainSize = i5 + flexLine.mDividerLengthInMainSize;
        if (!z) {
            flexLine.mCrossSize = Integer.MIN_VALUE;
        }
        int i10 = 0;
        boolean z2 = false;
        int i11 = 0;
        float f6 = 0.0f;
        while (i10 < flexLine.mItemCount) {
            int i12 = flexLine.mFirstIndex + i10;
            View reorderedFlexItemAt = this.mFlexContainer.getReorderedFlexItemAt(i12);
            if (reorderedFlexItemAt == null || reorderedFlexItemAt.getVisibility() == 8) {
                f = f4;
                f2 = f5;
                z2 = z2;
            } else {
                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                int flexDirection = this.mFlexContainer.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr = this.mMeasuredSizeCache;
                    if (jArr != null) {
                        measuredWidth = extractLowerInt(jArr[i12]);
                    }
                    int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr2 = this.mMeasuredSizeCache;
                    f2 = f5;
                    boolean z3 = z2;
                    if (jArr2 != null) {
                        measuredHeight = extractHigherInt(jArr2[i12]);
                    }
                    if (this.mChildrenFrozen[i12] || flexItem.getFlexShrink() <= f) {
                        z2 = z3;
                    } else {
                        float flexShrink = measuredWidth - (f2 * flexItem.getFlexShrink());
                        if (i10 == flexLine.mItemCount - 1) {
                            flexShrink += f6;
                            f6 = f;
                        }
                        int round = Math.round(flexShrink);
                        if (round < flexItem.getMinWidth()) {
                            i7 = flexItem.getMinWidth();
                            this.mChildrenFrozen[i12] = true;
                            flexLine.mTotalFlexShrink -= flexItem.getFlexShrink();
                            z2 = true;
                        } else {
                            float f7 = (flexShrink - round) + f6;
                            double d = f7;
                            if (d > 1.0d) {
                                round++;
                                f7 -= 1.0f;
                            } else if (d < -1.0d) {
                                round--;
                                f7 += 1.0f;
                            }
                            f6 = f7;
                            i7 = round;
                            z2 = z3;
                        }
                        int childHeightMeasureSpecInternal = getChildHeightMeasureSpecInternal(i3, flexItem, flexLine.mSumCrossSizeBefore);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                        reorderedFlexItemAt.measure(makeMeasureSpec, childHeightMeasureSpecInternal);
                        int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                        updateMeasureCache(i12, makeMeasureSpec, childHeightMeasureSpecInternal, reorderedFlexItemAt);
                        this.mFlexContainer.updateViewCache(i12, reorderedFlexItemAt);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int max = Math.max(i11, measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom() + this.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                    flexLine.mMainSize = measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + flexLine.mMainSize;
                    i6 = max;
                } else {
                    int measuredHeight3 = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr3 = this.mMeasuredSizeCache;
                    if (jArr3 != null) {
                        measuredHeight3 = extractHigherInt(jArr3[i12]);
                    }
                    int measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr4 = this.mMeasuredSizeCache;
                    if (jArr4 != null) {
                        measuredWidth3 = extractLowerInt(jArr4[i12]);
                    }
                    if (!this.mChildrenFrozen[i12] && flexItem.getFlexShrink() > f) {
                        float flexShrink2 = measuredHeight3 - (flexItem.getFlexShrink() * f5);
                        if (i10 == flexLine.mItemCount - 1) {
                            flexShrink2 += f6;
                            f6 = f;
                        }
                        int round2 = Math.round(flexShrink2);
                        if (round2 < flexItem.getMinHeight()) {
                            i8 = flexItem.getMinHeight();
                            this.mChildrenFrozen[i12] = true;
                            flexLine.mTotalFlexShrink -= flexItem.getFlexShrink();
                            z2 = true;
                        } else {
                            float f8 = (flexShrink2 - round2) + f6;
                            double d2 = f8;
                            if (d2 > 1.0d) {
                                round2++;
                                f8 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                round2--;
                                f8 += 1.0f;
                            }
                            f6 = f8;
                            i8 = round2;
                        }
                        int childWidthMeasureSpecInternal = getChildWidthMeasureSpecInternal(i2, flexItem, flexLine.mSumCrossSizeBefore);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                        reorderedFlexItemAt.measure(childWidthMeasureSpecInternal, makeMeasureSpec2);
                        int measuredWidth4 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight4 = reorderedFlexItemAt.getMeasuredHeight();
                        updateMeasureCache(i12, childWidthMeasureSpecInternal, makeMeasureSpec2, reorderedFlexItemAt);
                        this.mFlexContainer.updateViewCache(i12, reorderedFlexItemAt);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    i6 = Math.max(i11, measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight() + this.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                    flexLine.mMainSize = measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom() + flexLine.mMainSize;
                    f2 = f5;
                }
                flexLine.mCrossSize = Math.max(flexLine.mCrossSize, i6);
                i11 = i6;
            }
            i10++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i9 == flexLine.mMainSize) {
            return;
        }
        shrinkFlexItems(i2, i3, flexLine, i4, i5, true);
    }

    private int[] sortOrdersIntoReorderedIndices(int i2, List<Order> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i2];
        int i3 = 0;
        for (Order order : list) {
            int i4 = order.index;
            iArr[i3] = i4;
            sparseIntArray.append(i4, order.order);
            i3++;
        }
        return iArr;
    }

    private void stretchViewHorizontally(View view, int i2, int i3) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i2 - flexItem.getMarginLeft()) - flexItem.getMarginRight()) - this.mFlexContainer.getDecorationLengthCrossAxis(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.mMeasuredSizeCache;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? extractHigherInt(jArr[i3]) : view.getMeasuredHeight(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        updateMeasureCache(i3, makeMeasureSpec2, makeMeasureSpec, view);
        this.mFlexContainer.updateViewCache(i3, view);
    }

    private void stretchViewVertically(View view, int i2, int i3) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i2 - flexItem.getMarginTop()) - flexItem.getMarginBottom()) - this.mFlexContainer.getDecorationLengthCrossAxis(view), flexItem.getMinHeight()), flexItem.getMaxHeight());
        long[] jArr = this.mMeasuredSizeCache;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? extractLowerInt(jArr[i3]) : view.getMeasuredWidth(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        updateMeasureCache(i3, makeMeasureSpec, makeMeasureSpec2, view);
        this.mFlexContainer.updateViewCache(i3, view);
    }

    private void updateMeasureCache(int i2, int i3, int i4, View view) {
        long[] jArr = this.mMeasureSpecCache;
        if (jArr != null) {
            jArr[i2] = makeCombinedLong(i3, i4);
        }
        long[] jArr2 = this.mMeasuredSizeCache;
        if (jArr2 != null) {
            jArr2[i2] = makeCombinedLong(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void calculateFlexLines(FlexLinesResult flexLinesResult, int i2, int i3, int i4, int i5, int i6, List<FlexLine> list) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int combineMeasuredStates;
        int i13;
        FlexLine flexLine;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21 = i2;
        boolean isMainAxisDirectionHorizontal = this.mFlexContainer.isMainAxisDirectionHorizontal();
        int mode = View.MeasureSpec.getMode(i21);
        int size = View.MeasureSpec.getSize(i21);
        List<FlexLine> arrayList = list == null ? new ArrayList() : list;
        flexLinesResult.mFlexLines = arrayList;
        boolean z = i6 == -1;
        int paddingStartMain = getPaddingStartMain(isMainAxisDirectionHorizontal);
        int paddingEndMain = getPaddingEndMain(isMainAxisDirectionHorizontal);
        int paddingStartCross = getPaddingStartCross(isMainAxisDirectionHorizontal);
        int paddingEndCross = getPaddingEndCross(isMainAxisDirectionHorizontal);
        FlexLine flexLine2 = new FlexLine();
        int i22 = i5;
        flexLine2.mFirstIndex = i22;
        int i23 = paddingStartMain + paddingEndMain;
        flexLine2.mMainSize = i23;
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        boolean z2 = z;
        FlexLine flexLine3 = flexLine2;
        int i24 = Integer.MIN_VALUE;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (true) {
            if (i22 >= flexItemCount) {
                break;
            }
            View reorderedFlexItemAt = this.mFlexContainer.getReorderedFlexItemAt(i22);
            if (reorderedFlexItemAt != null) {
                i7 = i23;
                if (reorderedFlexItemAt.getVisibility() != 8) {
                    if (reorderedFlexItemAt instanceof CompoundButton) {
                        evaluateMinimumSizeForCompoundButton((CompoundButton) reorderedFlexItemAt);
                    }
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    int i28 = i25;
                    if (flexItem.getAlignSelf() == 4) {
                        flexLine3.mIndicesAlignSelfStretch.add(Integer.valueOf(i22));
                    }
                    int flexItemSizeMain = getFlexItemSizeMain(flexItem, isMainAxisDirectionHorizontal);
                    if (flexItem.getFlexBasisPercent() != -1.0f && mode == 1073741824) {
                        flexItemSizeMain = Math.round(size * flexItem.getFlexBasisPercent());
                    }
                    FlexContainer flexContainer = this.mFlexContainer;
                    if (isMainAxisDirectionHorizontal) {
                        i9 = mode;
                        int childWidthMeasureSpec = flexContainer.getChildWidthMeasureSpec(i21, i7 + getFlexItemMarginStartMain(flexItem, true) + getFlexItemMarginEndMain(flexItem, true), flexItemSizeMain);
                        i8 = size;
                        i10 = flexItemCount;
                        int childHeightMeasureSpec = this.mFlexContainer.getChildHeightMeasureSpec(i3, paddingStartCross + paddingEndCross + getFlexItemMarginStartCross(flexItem, true) + getFlexItemMarginEndCross(flexItem, true) + i28, getFlexItemSizeCross(flexItem, true));
                        reorderedFlexItemAt.measure(childWidthMeasureSpec, childHeightMeasureSpec);
                        updateMeasureCache(i22, childWidthMeasureSpec, childHeightMeasureSpec, reorderedFlexItemAt);
                        i12 = childWidthMeasureSpec;
                        i11 = 0;
                    } else {
                        i8 = size;
                        i9 = mode;
                        i10 = flexItemCount;
                        i11 = 0;
                        int childWidthMeasureSpec2 = flexContainer.getChildWidthMeasureSpec(i3, paddingStartCross + paddingEndCross + getFlexItemMarginStartCross(flexItem, false) + getFlexItemMarginEndCross(flexItem, false) + i28, getFlexItemSizeCross(flexItem, false));
                        int childHeightMeasureSpec2 = this.mFlexContainer.getChildHeightMeasureSpec(i21, i7 + getFlexItemMarginStartMain(flexItem, false) + getFlexItemMarginEndMain(flexItem, false), flexItemSizeMain);
                        reorderedFlexItemAt.measure(childWidthMeasureSpec2, childHeightMeasureSpec2);
                        updateMeasureCache(i22, childWidthMeasureSpec2, childHeightMeasureSpec2, reorderedFlexItemAt);
                        i12 = childHeightMeasureSpec2;
                    }
                    this.mFlexContainer.updateViewCache(i22, reorderedFlexItemAt);
                    checkSizeConstraints(reorderedFlexItemAt, i22);
                    combineMeasuredStates = View.combineMeasuredStates(i26, reorderedFlexItemAt.getMeasuredState());
                    int i29 = i27;
                    int i30 = i11;
                    int i31 = i28;
                    FlexLine flexLine4 = flexLine3;
                    size = i8;
                    int i32 = i10;
                    i13 = i22;
                    if (isWrapRequired(reorderedFlexItemAt, i9, size, flexLine3.mMainSize, getViewMeasuredSizeMain(reorderedFlexItemAt, isMainAxisDirectionHorizontal) + getFlexItemMarginStartMain(flexItem, isMainAxisDirectionHorizontal) + getFlexItemMarginEndMain(flexItem, isMainAxisDirectionHorizontal), flexItem, i13, i29, arrayList.size())) {
                        if (flexLine4.getItemCountNotGone() > 0) {
                            addFlexLine(arrayList, flexLine4, i13 > 0 ? i13 - 1 : i30, i31);
                            i20 = i31 + flexLine4.mCrossSize;
                        } else {
                            i20 = i31;
                        }
                        if (isMainAxisDirectionHorizontal) {
                            if (flexItem.getHeight() == -1) {
                                FlexContainer flexContainer2 = this.mFlexContainer;
                                reorderedFlexItemAt.measure(i12, flexContainer2.getChildHeightMeasureSpec(i3, flexContainer2.getPaddingTop() + this.mFlexContainer.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i20, flexItem.getHeight()));
                                checkSizeConstraints(reorderedFlexItemAt, i13);
                            }
                            FlexLine flexLine5 = new FlexLine();
                            i15 = 1;
                            flexLine5.mItemCount = 1;
                            i14 = i7;
                            flexLine5.mMainSize = i14;
                            flexLine5.mFirstIndex = i13;
                            flexLine = flexLine5;
                            i31 = i20;
                            i17 = Integer.MIN_VALUE;
                            i16 = i30;
                        } else {
                            if (flexItem.getWidth() == -1) {
                                FlexContainer flexContainer3 = this.mFlexContainer;
                                reorderedFlexItemAt.measure(flexContainer3.getChildWidthMeasureSpec(i3, flexContainer3.getPaddingLeft() + this.mFlexContainer.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i20, flexItem.getWidth()), i12);
                                checkSizeConstraints(reorderedFlexItemAt, i13);
                            }
                            FlexLine flexLine52 = new FlexLine();
                            i15 = 1;
                            flexLine52.mItemCount = 1;
                            i14 = i7;
                            flexLine52.mMainSize = i14;
                            flexLine52.mFirstIndex = i13;
                            flexLine = flexLine52;
                            i31 = i20;
                            i17 = Integer.MIN_VALUE;
                            i16 = i30;
                        }
                    } else {
                        flexLine = flexLine4;
                        i14 = i7;
                        i15 = 1;
                        flexLine.mItemCount++;
                        i16 = i29 + 1;
                        i17 = i24;
                    }
                    flexLine.mAnyItemsHaveFlexGrow = (flexLine.mAnyItemsHaveFlexGrow ? 1 : 0) | (flexItem.getFlexGrow() != 0.0f ? i15 : i30);
                    flexLine.mAnyItemsHaveFlexShrink = (flexLine.mAnyItemsHaveFlexShrink ? 1 : 0) | (flexItem.getFlexShrink() != 0.0f ? i15 : i30);
                    int[] iArr = this.mIndexToFlexLine;
                    if (iArr != null) {
                        iArr[i13] = arrayList.size();
                    }
                    flexLine.mMainSize = getViewMeasuredSizeMain(reorderedFlexItemAt, isMainAxisDirectionHorizontal) + getFlexItemMarginStartMain(flexItem, isMainAxisDirectionHorizontal) + getFlexItemMarginEndMain(flexItem, isMainAxisDirectionHorizontal) + flexLine.mMainSize;
                    flexLine.mTotalFlexGrow += flexItem.getFlexGrow();
                    flexLine.mTotalFlexShrink += flexItem.getFlexShrink();
                    this.mFlexContainer.onNewFlexItemAdded(reorderedFlexItemAt, i13, i16, flexLine);
                    int max = Math.max(i17, getViewMeasuredSizeCross(reorderedFlexItemAt, isMainAxisDirectionHorizontal) + getFlexItemMarginStartCross(flexItem, isMainAxisDirectionHorizontal) + getFlexItemMarginEndCross(flexItem, isMainAxisDirectionHorizontal) + this.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                    flexLine.mCrossSize = Math.max(flexLine.mCrossSize, max);
                    if (isMainAxisDirectionHorizontal) {
                        int flexWrap = this.mFlexContainer.getFlexWrap();
                        int i33 = flexLine.mMaxBaseline;
                        flexLine.mMaxBaseline = flexWrap != 2 ? Math.max(i33, reorderedFlexItemAt.getBaseline() + flexItem.getMarginTop()) : Math.max(i33, (reorderedFlexItemAt.getMeasuredHeight() - reorderedFlexItemAt.getBaseline()) + flexItem.getMarginBottom());
                    }
                    i18 = i32;
                    if (isLastFlexItem(i13, i18, flexLine)) {
                        addFlexLine(arrayList, flexLine, i13, i31);
                        i31 += flexLine.mCrossSize;
                    }
                    if (i6 != -1 && arrayList.size() > 0 && arrayList.get(arrayList.size() - 1).mLastIndex >= i6 && i13 >= i6 && !z2) {
                        i31 = -flexLine.getCrossSize();
                        z2 = true;
                    }
                    if (i31 > i4 && z2) {
                        i26 = combineMeasuredStates;
                        break;
                    }
                    i24 = max;
                    i19 = i16;
                    i25 = i31;
                    i21 = i2;
                    flexItemCount = i18;
                    i27 = i19;
                    i22 = i13 + 1;
                    flexLine3 = flexLine;
                    i23 = i14;
                    i26 = combineMeasuredStates;
                    mode = i9;
                } else {
                    flexLine3.mGoneItemCount++;
                    flexLine3.mItemCount++;
                    if (isLastFlexItem(i22, flexItemCount, flexLine3)) {
                        addFlexLine(arrayList, flexLine3, i22, i25);
                    }
                }
            } else {
                if (isLastFlexItem(i22, flexItemCount, flexLine3)) {
                    addFlexLine(arrayList, flexLine3, i22, i25);
                }
                i7 = i23;
            }
            i13 = i22;
            i9 = mode;
            i18 = flexItemCount;
            combineMeasuredStates = i26;
            i19 = i27;
            i14 = i7;
            flexLine = flexLine3;
            i21 = i2;
            flexItemCount = i18;
            i27 = i19;
            i22 = i13 + 1;
            flexLine3 = flexLine;
            i23 = i14;
            i26 = combineMeasuredStates;
            mode = i9;
        }
        flexLinesResult.mChildState = i26;
    }

    public void calculateHorizontalFlexLines(FlexLinesResult flexLinesResult, int i2, int i3) {
        calculateFlexLines(flexLinesResult, i2, i3, Integer.MAX_VALUE, 0, -1, null);
    }

    public void calculateHorizontalFlexLines(FlexLinesResult flexLinesResult, int i2, int i3, int i4, int i5, List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i2, i3, i4, i5, -1, list);
    }

    public void calculateHorizontalFlexLinesToIndex(FlexLinesResult flexLinesResult, int i2, int i3, int i4, int i5, List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i2, i3, i4, 0, i5, list);
    }

    public void calculateVerticalFlexLines(FlexLinesResult flexLinesResult, int i2, int i3) {
        calculateFlexLines(flexLinesResult, i3, i2, Integer.MAX_VALUE, 0, -1, null);
    }

    public void calculateVerticalFlexLines(FlexLinesResult flexLinesResult, int i2, int i3, int i4, int i5, List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i3, i2, i4, i5, -1, list);
    }

    public void calculateVerticalFlexLinesToIndex(FlexLinesResult flexLinesResult, int i2, int i3, int i4, int i5, List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i3, i2, i4, 0, i5, list);
    }

    public void clearFlexLines(List<FlexLine> list, int i2) {
        int i3 = this.mIndexToFlexLine[i2];
        if (i3 == -1) {
            i3 = 0;
        }
        for (int size = list.size() - 1; size >= i3; size--) {
            list.remove(size);
        }
        int[] iArr = this.mIndexToFlexLine;
        int length = iArr.length - 1;
        if (i2 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i2, length, -1);
        }
        long[] jArr = this.mMeasureSpecCache;
        int length2 = jArr.length - 1;
        if (i2 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i2, length2, 0L);
        }
    }

    public int[] createReorderedIndices(SparseIntArray sparseIntArray) {
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        return sortOrdersIntoReorderedIndices(flexItemCount, createOrders(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] createReorderedIndices(View view, int i2, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        List<Order> createOrders = createOrders(flexItemCount);
        Order order = new Order();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            order.order = 1;
        } else {
            order.order = ((FlexItem) layoutParams).getOrder();
        }
        if (i2 == -1 || i2 == flexItemCount || i2 >= this.mFlexContainer.getFlexItemCount()) {
            order.index = flexItemCount;
        } else {
            order.index = i2;
            while (i2 < flexItemCount) {
                createOrders.get(i2).index++;
                i2++;
            }
        }
        createOrders.add(order);
        return sortOrdersIntoReorderedIndices(flexItemCount + 1, createOrders, sparseIntArray);
    }

    public void determineCrossSize(int i2, int i3, int i4) {
        int i5;
        int i6;
        ArrayList arrayList;
        float f;
        int i7;
        int flexDirection = this.mFlexContainer.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode = View.MeasureSpec.getMode(i3);
            int size = View.MeasureSpec.getSize(i3);
            i5 = mode;
            i6 = size;
        } else if (flexDirection != 2 && flexDirection != 3) {
            jk.m6316(f30.m5276(flexDirection, "Invalid flex direction: "));
            return;
        } else {
            i5 = View.MeasureSpec.getMode(i2);
            i6 = View.MeasureSpec.getSize(i2);
        }
        List<FlexLine> flexLinesInternal = this.mFlexContainer.getFlexLinesInternal();
        if (i5 == 1073741824) {
            int sumOfCrossSize = this.mFlexContainer.getSumOfCrossSize() + i4;
            int i8 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).mCrossSize = i6 - i4;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.mFlexContainer.getAlignContent();
                if (alignContent == 1) {
                    FlexLine flexLine = new FlexLine();
                    flexLine.mCrossSize = i6 - sumOfCrossSize;
                    flexLinesInternal.add(0, flexLine);
                    return;
                }
                if (alignContent != 2) {
                    if (alignContent != 3) {
                        if (alignContent != 4) {
                            if (alignContent != 5 || sumOfCrossSize >= i6) {
                                return;
                            }
                            float size2 = (i6 - sumOfCrossSize) / flexLinesInternal.size();
                            int size3 = flexLinesInternal.size();
                            float f2 = 0.0f;
                            while (i8 < size3) {
                                FlexLine flexLine2 = flexLinesInternal.get(i8);
                                float f3 = flexLine2.mCrossSize + size2;
                                if (i8 == flexLinesInternal.size() - 1) {
                                    f3 += f2;
                                    f2 = 0.0f;
                                }
                                int round = Math.round(f3);
                                float f4 = (f3 - round) + f2;
                                if (f4 > 1.0f) {
                                    round++;
                                    f4 -= 1.0f;
                                } else if (f4 < -1.0f) {
                                    round--;
                                    f4 += 1.0f;
                                }
                                f2 = f4;
                                flexLine2.mCrossSize = round;
                                i8++;
                            }
                            return;
                        }
                        if (sumOfCrossSize < i6) {
                            int size4 = (i6 - sumOfCrossSize) / (flexLinesInternal.size() << 1);
                            arrayList = new ArrayList();
                            FlexLine flexLine3 = new FlexLine();
                            flexLine3.mCrossSize = size4;
                            for (FlexLine flexLine4 : flexLinesInternal) {
                                arrayList.add(flexLine3);
                                arrayList.add(flexLine4);
                                arrayList.add(flexLine3);
                            }
                        }
                    } else {
                        if (sumOfCrossSize >= i6) {
                            return;
                        }
                        float size5 = (i6 - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        arrayList = new ArrayList();
                        int size6 = flexLinesInternal.size();
                        float f5 = 0.0f;
                        while (i8 < size6) {
                            arrayList.add(flexLinesInternal.get(i8));
                            if (i8 != flexLinesInternal.size() - 1) {
                                FlexLine flexLine5 = new FlexLine();
                                if (i8 == flexLinesInternal.size() - 2) {
                                    i7 = Math.round(f5 + size5);
                                    flexLine5.mCrossSize = i7;
                                    f = 0.0f;
                                } else {
                                    int round2 = Math.round(size5);
                                    flexLine5.mCrossSize = round2;
                                    f = f5;
                                    i7 = round2;
                                }
                                float f6 = (size5 - i7) + f;
                                if (f6 > 1.0f) {
                                    flexLine5.mCrossSize = i7 + 1;
                                    f6 -= 1.0f;
                                } else if (f6 < -1.0f) {
                                    flexLine5.mCrossSize = i7 - 1;
                                    f6 += 1.0f;
                                }
                                f5 = f6;
                                arrayList.add(flexLine5);
                            }
                            i8++;
                        }
                    }
                    this.mFlexContainer.setFlexLines(arrayList);
                    return;
                }
                this.mFlexContainer.setFlexLines(constructFlexLinesForAlignContentCenter(flexLinesInternal, i6, sumOfCrossSize));
            }
        }
    }

    public void determineMainSize(int i2, int i3) {
        determineMainSize(i2, i3, 0);
    }

    public void determineMainSize(int i2, int i3, int i4) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i5;
        int i6;
        FlexboxHelper flexboxHelper;
        ensureChildrenFrozen(this.mFlexContainer.getFlexItemCount());
        if (i4 < this.mFlexContainer.getFlexItemCount()) {
            int flexDirection = this.mFlexContainer.getFlexDirection();
            int flexDirection2 = this.mFlexContainer.getFlexDirection();
            if (flexDirection2 == 0 || flexDirection2 == 1) {
                int mode = View.MeasureSpec.getMode(i2);
                size = View.MeasureSpec.getSize(i2);
                int largestMainSize = this.mFlexContainer.getLargestMainSize();
                if (mode != 1073741824 && largestMainSize <= size) {
                    size = largestMainSize;
                }
                paddingLeft = this.mFlexContainer.getPaddingLeft();
                paddingRight = this.mFlexContainer.getPaddingRight();
            } else {
                if (flexDirection2 != 2 && flexDirection2 != 3) {
                    jk.m6316(f30.m5276(flexDirection, "Invalid flex direction: "));
                    return;
                }
                int mode2 = View.MeasureSpec.getMode(i3);
                size = View.MeasureSpec.getSize(i3);
                if (mode2 != 1073741824) {
                    size = this.mFlexContainer.getLargestMainSize();
                }
                paddingLeft = this.mFlexContainer.getPaddingTop();
                paddingRight = this.mFlexContainer.getPaddingBottom();
            }
            int i7 = size;
            int i8 = paddingLeft + paddingRight;
            int[] iArr = this.mIndexToFlexLine;
            int i9 = iArr != null ? iArr[i4] : 0;
            List<FlexLine> flexLinesInternal = this.mFlexContainer.getFlexLinesInternal();
            int size2 = flexLinesInternal.size();
            while (i9 < size2) {
                FlexLine flexLine = flexLinesInternal.get(i9);
                int i10 = flexLine.mMainSize;
                if (i10 >= i7 || !flexLine.mAnyItemsHaveFlexGrow) {
                    i5 = i2;
                    i6 = i3;
                    if (i10 <= i7 || !flexLine.mAnyItemsHaveFlexShrink) {
                        flexboxHelper = this;
                    } else {
                        flexboxHelper = this;
                        flexboxHelper.shrinkFlexItems(i5, i6, flexLine, i7, i8, false);
                    }
                } else {
                    flexboxHelper = this;
                    i5 = i2;
                    i6 = i3;
                    flexboxHelper.expandFlexItems(i5, i6, flexLine, i7, i8, false);
                }
                i9++;
                this = flexboxHelper;
                i2 = i5;
                i3 = i6;
            }
        }
    }

    public void ensureIndexToFlexLine(int i2) {
        int[] iArr = this.mIndexToFlexLine;
        if (iArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.mIndexToFlexLine = new int[i2];
            return;
        }
        int length = iArr.length;
        if (length < i2) {
            int i3 = length << 1;
            if (i3 >= i2) {
                i2 = i3;
            }
            this.mIndexToFlexLine = Arrays.copyOf(iArr, i2);
        }
    }

    public void ensureMeasureSpecCache(int i2) {
        long[] jArr = this.mMeasureSpecCache;
        if (jArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.mMeasureSpecCache = new long[i2];
            return;
        }
        int length = jArr.length;
        if (length < i2) {
            int i3 = length << 1;
            if (i3 >= i2) {
                i2 = i3;
            }
            this.mMeasureSpecCache = Arrays.copyOf(jArr, i2);
        }
    }

    public void ensureMeasuredSizeCache(int i2) {
        long[] jArr = this.mMeasuredSizeCache;
        if (jArr == null) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.mMeasuredSizeCache = new long[i2];
            return;
        }
        int length = jArr.length;
        if (length < i2) {
            int i3 = length << 1;
            if (i3 >= i2) {
                i2 = i3;
            }
            this.mMeasuredSizeCache = Arrays.copyOf(jArr, i2);
        }
    }

    public int extractHigherInt(long j) {
        return (int) (j >> 32);
    }

    public int extractLowerInt(long j) {
        return (int) j;
    }

    public boolean isOrderChangedFromLastMeasurement(SparseIntArray sparseIntArray) {
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i2 = 0; i2 < flexItemCount; i2++) {
            View flexItemAt = this.mFlexContainer.getFlexItemAt(i2);
            if (flexItemAt != null && ((FlexItem) flexItemAt.getLayoutParams()).getOrder() != sparseIntArray.get(i2)) {
                return true;
            }
        }
        return false;
    }

    public void layoutSingleChildHorizontal(View view, FlexLine flexLine, int i2, int i3, int i4, int i5) {
        int marginBottom;
        int marginBottom2;
        int marginTop;
        int i6;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.mFlexContainer.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i7 = flexLine.mCrossSize;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.mFlexContainer.getFlexWrap() == 2) {
                    view.layout(i2, view.getMeasuredHeight() + (i3 - i7) + flexItem.getMarginTop(), i4, view.getMeasuredHeight() + (i5 - i7) + flexItem.getMarginTop());
                    return;
                } else {
                    int i8 = i3 + i7;
                    view.layout(i2, (i8 - view.getMeasuredHeight()) - flexItem.getMarginBottom(), i4, i8 - flexItem.getMarginBottom());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i7 - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                int i9 = this.mFlexContainer.getFlexWrap() != 2 ? i3 + measuredHeight : i3 - measuredHeight;
                view.layout(i2, i9, i4, view.getMeasuredHeight() + i9);
                return;
            }
            if (alignItems == 3) {
                int flexWrap = this.mFlexContainer.getFlexWrap();
                int i10 = flexLine.mMaxBaseline;
                if (flexWrap != 2) {
                    marginTop = Math.max(i10 - view.getBaseline(), flexItem.getMarginTop());
                    marginBottom = i3 + marginTop;
                    i6 = i5 + marginTop;
                    view.layout(i2, marginBottom, i4, i6);
                }
                marginBottom2 = Math.max(view.getBaseline() + (i10 - view.getMeasuredHeight()), flexItem.getMarginBottom());
                marginBottom = i3 - marginBottom2;
                i6 = i5 - marginBottom2;
                view.layout(i2, marginBottom, i4, i6);
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.mFlexContainer.getFlexWrap() != 2) {
            marginBottom = i3 + flexItem.getMarginTop();
            marginTop = flexItem.getMarginTop();
            i6 = i5 + marginTop;
            view.layout(i2, marginBottom, i4, i6);
        }
        marginBottom = i3 - flexItem.getMarginBottom();
        marginBottom2 = flexItem.getMarginBottom();
        i6 = i5 - marginBottom2;
        view.layout(i2, marginBottom, i4, i6);
    }

    public void layoutSingleChildVertical(View view, FlexLine flexLine, boolean z, int i2, int i3, int i4, int i5) {
        int marginRight;
        int marginLeft;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.mFlexContainer.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i6 = flexLine.mCrossSize;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z) {
                    view.layout(view.getMeasuredWidth() + (i2 - i6) + flexItem.getMarginLeft(), i3, view.getMeasuredWidth() + (i4 - i6) + flexItem.getMarginLeft(), i5);
                    return;
                } else {
                    marginRight = ((i2 + i6) - view.getMeasuredWidth()) - flexItem.getMarginRight();
                    i4 = (i4 + i6) - view.getMeasuredWidth();
                    marginLeft = i4 - flexItem.getMarginRight();
                    view.layout(marginRight, i3, marginLeft, i5);
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int marginStart = ((marginLayoutParams.getMarginStart() + (i6 - view.getMeasuredWidth())) - marginLayoutParams.getMarginEnd()) / 2;
                if (z) {
                    marginRight = i2 - marginStart;
                    marginLeft = i4 - marginStart;
                } else {
                    marginRight = i2 + marginStart;
                    marginLeft = i4 + marginStart;
                }
                view.layout(marginRight, i3, marginLeft, i5);
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z) {
            marginRight = i2 - flexItem.getMarginRight();
            marginLeft = i4 - flexItem.getMarginRight();
            view.layout(marginRight, i3, marginLeft, i5);
        } else {
            marginRight = i2 + flexItem.getMarginLeft();
            marginLeft = i4 + flexItem.getMarginLeft();
            view.layout(marginRight, i3, marginLeft, i5);
        }
    }

    public long makeCombinedLong(int i2, int i3) {
        return (i2 & MEASURE_SPEC_WIDTH_MASK) | (i3 << 32);
    }

    public void stretchViews() {
        stretchViews(0);
    }

    public void stretchViews(int i2) {
        View reorderedFlexItemAt;
        if (i2 < this.mFlexContainer.getFlexItemCount()) {
            int flexDirection = this.mFlexContainer.getFlexDirection();
            if (this.mFlexContainer.getAlignItems() != 4) {
                for (FlexLine flexLine : this.mFlexContainer.getFlexLinesInternal()) {
                    for (Integer num : flexLine.mIndicesAlignSelfStretch) {
                        View reorderedFlexItemAt2 = this.mFlexContainer.getReorderedFlexItemAt(num.intValue());
                        if (flexDirection == 0 || flexDirection == 1) {
                            stretchViewVertically(reorderedFlexItemAt2, flexLine.mCrossSize, num.intValue());
                        } else if (flexDirection == 2 || flexDirection == 3) {
                            stretchViewHorizontally(reorderedFlexItemAt2, flexLine.mCrossSize, num.intValue());
                        }
                    }
                }
                return;
            }
            int[] iArr = this.mIndexToFlexLine;
            List<FlexLine> flexLinesInternal = this.mFlexContainer.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i3 = iArr != null ? iArr[i2] : 0; i3 < size; i3++) {
                FlexLine flexLine2 = flexLinesInternal.get(i3);
                int i4 = flexLine2.mItemCount;
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = flexLine2.mFirstIndex + i5;
                    if (i5 < this.mFlexContainer.getFlexItemCount() && (reorderedFlexItemAt = this.mFlexContainer.getReorderedFlexItemAt(i6)) != null && reorderedFlexItemAt.getVisibility() != 8) {
                        FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                        if (flexItem.getAlignSelf() == -1 || flexItem.getAlignSelf() == 4) {
                            if (flexDirection == 0 || flexDirection == 1) {
                                stretchViewVertically(reorderedFlexItemAt, flexLine2.mCrossSize, i6);
                            } else if (flexDirection == 2 || flexDirection == 3) {
                                stretchViewHorizontally(reorderedFlexItemAt, flexLine2.mCrossSize, i6);
                            }
                        }
                    }
                }
            }
            return;
            jk.m6316(f30.m5276(flexDirection, "Invalid flex direction: "));
        }
    }
}
