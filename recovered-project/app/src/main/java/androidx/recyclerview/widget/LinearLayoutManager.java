package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import i.a1;
import i.f1;
import i.f30;
import i.g32;
import i.h32;
import i.jk;
import i.jw0;
import i.p31;
import i.q32;
import i.q91;
import i.r32;
import i.ws1;
import i.y21;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LinearLayoutManager extends r implements p31, q32 {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final e mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final q91 mLayoutChunkResult;
    private f mLayoutState;
    int mOrientation;
    ws1 mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1417;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int f1418;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public boolean f1419;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f1417);
            parcel.writeInt(this.f1418);
            parcel.writeInt(this.f1419 ? 1 : 0);
        }
    }

    public LinearLayoutManager() {
        this(1, false);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, i.q91] */
    public LinearLayoutManager(int i2, boolean z) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new e();
        this.mLayoutChunkResult = new Object();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i2);
        setReverseLayout(z);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, i.q91] */
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new e();
        this.mLayoutChunkResult = new Object();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        h32 properties = r.getProperties(context, attributeSet, i2, i3);
        setOrientation(properties.f6448);
        setReverseLayout(properties.f6449);
        setStackFromEnd(properties.f6446);
    }

    @Override // androidx.recyclerview.widget.r
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void calculateExtraLayoutSpace(r32 r32Var, int[] iArr) {
        int i2;
        int extraLayoutSpace = getExtraLayoutSpace(r32Var);
        if (this.mLayoutState.f1494 == -1) {
            i2 = 0;
        } else {
            i2 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i2;
    }

    @Override // androidx.recyclerview.widget.r
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.r
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override // androidx.recyclerview.widget.r
    public void collectAdjacentPrefetchPositions(int i2, int i3, r32 r32Var, g32 g32Var) {
        if (this.mOrientation != 0) {
            i2 = i3;
        }
        if (getChildCount() == 0 || i2 == 0) {
            return;
        }
        ensureLayoutState();
        m2410(i2 > 0 ? 1 : -1, Math.abs(i2), true, r32Var);
        collectPrefetchPositionsForLayoutState(r32Var, this.mLayoutState, g32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public void collectInitialPrefetchPositions(int i2, g32 g32Var) {
        boolean z;
        int i3;
        SavedState savedState = this.mPendingSavedState;
        if (savedState == null || (i3 = savedState.f1417) < 0) {
            m2409();
            z = this.mShouldReverseLayout;
            i3 = this.mPendingScrollPosition;
            if (i3 == -1) {
                i3 = z ? i2 - 1 : 0;
            }
        } else {
            z = savedState.f1419;
        }
        int i4 = z ? -1 : 1;
        for (int i5 = 0; i5 < this.mInitialPrefetchItemCount && i3 >= 0 && i3 < i2; i5++) {
            ((c) g32Var).m2486(i3, 0);
            i3 += i4;
        }
    }

    public void collectPrefetchPositionsForLayoutState(r32 r32Var, f fVar, g32 g32Var) {
        int i2 = fVar.f1495;
        if (i2 < 0 || i2 >= r32Var.m8759()) {
            return;
        }
        ((c) g32Var).m2486(i2, Math.max(0, fVar.f1498));
    }

    @Override // androidx.recyclerview.widget.r
    public int computeHorizontalScrollExtent(r32 r32Var) {
        return computeScrollExtent(r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public int computeHorizontalScrollOffset(r32 r32Var) {
        return computeScrollOffset(r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public int computeHorizontalScrollRange(r32 r32Var) {
        return computeScrollRange(r32Var);
    }

    public final int computeScrollExtent(r32 r32Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return y21.m9999(r32Var, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public final int computeScrollOffset(r32 r32Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return y21.m9997(r32Var, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    public final int computeScrollRange(r32 r32Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return y21.m9998(r32Var, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    @Override // i.q32
    public PointF computeScrollVectorForPosition(int i2) {
        if (getChildCount() == 0) {
            return null;
        }
        int i3 = (i2 < getPosition(getChildAt(0))) != this.mShouldReverseLayout ? -1 : 1;
        return this.mOrientation == 0 ? new PointF(i3, 0.0f) : new PointF(0.0f, i3);
    }

    @Override // androidx.recyclerview.widget.r
    public int computeVerticalScrollExtent(r32 r32Var) {
        return computeScrollExtent(r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public int computeVerticalScrollOffset(r32 r32Var) {
        return computeScrollOffset(r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public int computeVerticalScrollRange(r32 r32Var) {
        return computeScrollRange(r32Var);
    }

    public int convertFocusDirectionToLayoutDirection(int i2) {
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 17) {
                    if (i2 != 33) {
                        if (i2 == 66) {
                        }
                    } else if (this.mOrientation == 1) {
                        return -1;
                    }
                } else if (this.mOrientation == 0) {
                    return -1;
                }
                return Integer.MIN_VALUE;
            }
            if (this.mOrientation != 1 && isLayoutRTL()) {
                return -1;
            }
        } else if (this.mOrientation == 1 || !isLayoutRTL()) {
            return -1;
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.recyclerview.widget.f, java.lang.Object] */
    public f createLayoutState() {
        ?? obj = new Object();
        obj.f1501 = true;
        obj.f1499 = 0;
        obj.f1496 = 0;
        obj.f1491 = null;
        return obj;
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public int fill(s sVar, f fVar, r32 r32Var, boolean z) {
        int i2;
        int i3 = fVar.f1502;
        int i4 = fVar.f1498;
        if (i4 != Integer.MIN_VALUE) {
            if (i3 < 0) {
                fVar.f1498 = i4 + i3;
            }
            m2411(sVar, fVar);
        }
        int i5 = fVar.f1502 + fVar.f1499;
        q91 q91Var = this.mLayoutChunkResult;
        while (true) {
            if ((!fVar.f1492 && i5 <= 0) || (i2 = fVar.f1495) < 0 || i2 >= r32Var.m8759()) {
                break;
            }
            q91Var.f12132 = 0;
            q91Var.f12131 = false;
            q91Var.f12133 = false;
            q91Var.f12130 = false;
            layoutChunk(sVar, r32Var, fVar, q91Var);
            if (!q91Var.f12131) {
                int i6 = fVar.f1500;
                int i7 = q91Var.f12132;
                fVar.f1500 = (fVar.f1494 * i7) + i6;
                if (!q91Var.f12133 || fVar.f1491 != null || !r32Var.f12701) {
                    fVar.f1502 -= i7;
                    i5 -= i7;
                }
                int i8 = fVar.f1498;
                if (i8 != Integer.MIN_VALUE) {
                    int i9 = i8 + i7;
                    fVar.f1498 = i9;
                    int i10 = fVar.f1502;
                    if (i10 < 0) {
                        fVar.f1498 = i9 + i10;
                    }
                    m2411(sVar, fVar);
                }
                if (z && q91Var.f12130) {
                    break;
                }
            } else {
                break;
            }
        }
        return i3 - fVar.f1502;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z, boolean z2) {
        int childCount;
        int i2;
        if (this.mShouldReverseLayout) {
            i2 = getChildCount();
            childCount = 0;
        } else {
            childCount = getChildCount() - 1;
            i2 = -1;
        }
        return findOneVisibleChild(childCount, i2, z, z2);
    }

    public View findFirstVisibleChildClosestToStart(boolean z, boolean z2) {
        int childCount;
        int i2;
        if (this.mShouldReverseLayout) {
            childCount = -1;
            i2 = getChildCount() - 1;
        } else {
            childCount = getChildCount();
            i2 = 0;
        }
        return findOneVisibleChild(i2, childCount, z, z2);
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (findOneVisibleChild != null) {
            return getPosition(findOneVisibleChild);
        }
        return -1;
    }

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (findOneVisibleChild != null) {
            return getPosition(findOneVisibleChild);
        }
        return -1;
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i2, int i3) {
        int i4;
        int i5;
        ensureLayoutState();
        if (i3 <= i2 && i3 >= i2) {
            return getChildAt(i2);
        }
        if (this.mOrientationHelper.mo2508(getChildAt(i2)) < this.mOrientationHelper.mo2504()) {
            i4 = 16644;
            i5 = 16388;
        } else {
            i4 = 4161;
            i5 = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
        }
        return (this.mOrientation == 0 ? this.mHorizontalBoundCheck : this.mVerticalBoundCheck).m9233(i2, i3, i4, i5);
    }

    public View findOneVisibleChild(int i2, int i3, boolean z, boolean z2) {
        ensureLayoutState();
        return (this.mOrientation == 0 ? this.mHorizontalBoundCheck : this.mVerticalBoundCheck).m9233(i2, i3, z ? 24579 : 320, z2 ? 320 : 0);
    }

    public View findReferenceChild(s sVar, r32 r32Var, boolean z, boolean z2) {
        int i2;
        int i3;
        int i4;
        ensureLayoutState();
        int childCount = getChildCount();
        if (z2) {
            i3 = getChildCount() - 1;
            i2 = -1;
            i4 = -1;
        } else {
            i2 = childCount;
            i3 = 0;
            i4 = 1;
        }
        int m8759 = r32Var.m8759();
        int mo2504 = this.mOrientationHelper.mo2504();
        int mo2513 = this.mOrientationHelper.mo2513();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i3 != i2) {
            View childAt = getChildAt(i3);
            int position = getPosition(childAt);
            int mo2508 = this.mOrientationHelper.mo2508(childAt);
            int mo2515 = this.mOrientationHelper.mo2515(childAt);
            if (position >= 0 && position < m8759) {
                if (!((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    boolean z3 = mo2515 <= mo2504 && mo2508 < mo2504;
                    boolean z4 = mo2508 >= mo2513 && mo2515 > mo2513;
                    if (!z3 && !z4) {
                        return childAt;
                    }
                    if (z) {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = childAt;
                        }
                        view2 = childAt;
                    } else {
                        if (!z3) {
                            if (view != null) {
                            }
                            view = childAt;
                        }
                        view2 = childAt;
                    }
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            i3 += i4;
        }
        return view == null ? view2 != null ? view2 : view3 : view;
    }

    @Override // androidx.recyclerview.widget.r
    public View findViewByPosition(int i2) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i2 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i2) {
                return childAt;
            }
        }
        return super.findViewByPosition(i2);
    }

    public final int fixLayoutEndGap(int i2, s sVar, r32 r32Var, boolean z) {
        int mo2513;
        int mo25132 = this.mOrientationHelper.mo2513() - i2;
        if (mo25132 <= 0) {
            return 0;
        }
        int i3 = -scrollBy(-mo25132, sVar, r32Var);
        int i4 = i2 + i3;
        if (!z || (mo2513 = this.mOrientationHelper.mo2513() - i4) <= 0) {
            return i3;
        }
        this.mOrientationHelper.mo2506(mo2513);
        return i3 + mo2513;
    }

    public final int fixLayoutStartGap(int i2, s sVar, r32 r32Var, boolean z) {
        int mo2504;
        int mo25042 = i2 - this.mOrientationHelper.mo2504();
        if (mo25042 <= 0) {
            return 0;
        }
        int i3 = -scrollBy(mo25042, sVar, r32Var);
        int i4 = i2 + i3;
        if (!z || (mo2504 = i4 - this.mOrientationHelper.mo2504()) <= 0) {
            return i3;
        }
        this.mOrientationHelper.mo2506(-mo2504);
        return i3 - mo2504;
    }

    @Override // androidx.recyclerview.widget.r
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public final View getChildClosestToEnd() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    public final View getChildClosestToStart() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    public int getExtraLayoutSpace(r32 r32Var) {
        if (r32Var.f12704 != -1) {
            return this.mOrientationHelper.mo2505();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.r
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.r
    public boolean isLayoutReversed() {
        return this.mReverseLayout;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public void layoutChunk(s sVar, r32 r32Var, f fVar, q91 q91Var) {
        int mo2510;
        int i2;
        int i3;
        int i4;
        int mo25102;
        View m2501 = fVar.m2501(sVar);
        if (m2501 == null) {
            q91Var.f12131 = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) m2501.getLayoutParams();
        List list = fVar.f1491;
        boolean z = this.mShouldReverseLayout;
        int i5 = fVar.f1494;
        if (list == null) {
            if (z == (i5 == -1)) {
                addView(m2501);
            } else {
                addView(m2501, 0);
            }
        } else {
            if (z == (i5 == -1)) {
                addDisappearingView(m2501);
            } else {
                addDisappearingView(m2501, 0);
            }
        }
        measureChildWithMargins(m2501, 0, 0);
        q91Var.f12132 = this.mOrientationHelper.mo2516(m2501);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                mo25102 = getWidth() - getPaddingRight();
                i2 = mo25102 - this.mOrientationHelper.mo2510(m2501);
            } else {
                i2 = getPaddingLeft();
                mo25102 = this.mOrientationHelper.mo2510(m2501) + i2;
            }
            int i6 = fVar.f1494;
            int i7 = fVar.f1500;
            int i8 = q91Var.f12132;
            if (i6 == -1) {
                int i9 = i7 - i8;
                mo2510 = i7;
                i7 = i9;
            } else {
                mo2510 = i8 + i7;
            }
            i4 = i7;
            i3 = mo25102;
        } else {
            int paddingTop = getPaddingTop();
            mo2510 = this.mOrientationHelper.mo2510(m2501) + paddingTop;
            int i10 = fVar.f1494;
            int i11 = fVar.f1500;
            int i12 = q91Var.f12132;
            if (i10 == -1) {
                i2 = i11 - i12;
            } else {
                i2 = i11;
                i11 = i12 + i11;
            }
            i3 = i11;
            i4 = paddingTop;
        }
        layoutDecoratedWithMargins(m2501, i2, i4, i3, mo2510);
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            q91Var.f12133 = true;
        }
        q91Var.f12130 = m2501.hasFocusable();
    }

    public void onAnchorReady(s sVar, r32 r32Var, e eVar, int i2) {
    }

    @Override // androidx.recyclerview.widget.r
    public void onDetachedFromWindow(RecyclerView recyclerView, s sVar) {
        onDetachedFromWindow(recyclerView);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(sVar);
            sVar.m2541();
        }
    }

    @Override // androidx.recyclerview.widget.r
    public View onFocusSearchFailed(View view, int i2, s sVar, r32 r32Var) {
        int convertFocusDirectionToLayoutDirection;
        m2409();
        if (getChildCount() != 0 && (convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i2)) != Integer.MIN_VALUE) {
            ensureLayoutState();
            m2410(convertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.mo2505() * MAX_SCROLL_FACTOR), false, r32Var);
            f fVar = this.mLayoutState;
            fVar.f1498 = Integer.MIN_VALUE;
            fVar.f1501 = false;
            fill(sVar, fVar, r32Var, true);
            boolean z = this.mShouldReverseLayout;
            View findOnePartiallyOrCompletelyInvisibleChild = (convertFocusDirectionToLayoutDirection != -1 ? !z : z) ? findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1) : findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
            View childClosestToStart = convertFocusDirectionToLayoutDirection == -1 ? getChildClosestToStart() : getChildClosestToEnd();
            if (!childClosestToStart.hasFocusable()) {
                return findOnePartiallyOrCompletelyInvisibleChild;
            }
            if (findOnePartiallyOrCompletelyInvisibleChild != null) {
                return childClosestToStart;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.r
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.r
    public void onInitializeAccessibilityNodeInfo(s sVar, r32 r32Var, f1 f1Var) {
        super.onInitializeAccessibilityNodeInfo(sVar, r32Var, f1Var);
        m mVar = this.mRecyclerView.mAdapter;
        if (mVar == null || mVar.getItemCount() <= 0) {
            return;
        }
        f1Var.m5242(a1.f2470);
    }

    @Override // androidx.recyclerview.widget.r
    public void onLayoutChildren(s sVar, r32 r32Var) {
        View findReferenceChild;
        int i2;
        int mo2504;
        int i3;
        int mo2513;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int fixLayoutEndGap;
        int i10;
        View findViewByPosition;
        int mo2508;
        int i11;
        int i12;
        int i13 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && r32Var.m8759() == 0) {
            removeAndRecycleAllViews(sVar);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && (i12 = savedState.f1417) >= 0) {
            this.mPendingScrollPosition = i12;
        }
        ensureLayoutState();
        this.mLayoutState.f1501 = false;
        m2409();
        View focusedChild = getFocusedChild();
        e eVar = this.mAnchorInfo;
        boolean z = true;
        if (!eVar.f1486 || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            eVar.m2500();
            e eVar2 = this.mAnchorInfo;
            eVar2.f1487 = this.mShouldReverseLayout ^ this.mStackFromEnd;
            if (!r32Var.f12701 && (i2 = this.mPendingScrollPosition) != -1) {
                if (i2 < 0 || i2 >= r32Var.m8759()) {
                    this.mPendingScrollPosition = -1;
                    this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
                } else {
                    int i14 = this.mPendingScrollPosition;
                    eVar2.f1488 = i14;
                    SavedState savedState2 = this.mPendingSavedState;
                    if (savedState2 != null && savedState2.f1417 >= 0) {
                        boolean z2 = savedState2.f1419;
                        eVar2.f1487 = z2;
                        ws1 ws1Var = this.mOrientationHelper;
                        if (z2) {
                            mo2513 = ws1Var.mo2513();
                            i4 = this.mPendingSavedState.f1418;
                            i5 = mo2513 - i4;
                        } else {
                            mo2504 = ws1Var.mo2504();
                            i3 = this.mPendingSavedState.f1418;
                            i5 = mo2504 + i3;
                        }
                    } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                        View findViewByPosition2 = findViewByPosition(i14);
                        if (findViewByPosition2 != null) {
                            if (this.mOrientationHelper.mo2516(findViewByPosition2) <= this.mOrientationHelper.mo2505()) {
                                int mo25082 = this.mOrientationHelper.mo2508(findViewByPosition2) - this.mOrientationHelper.mo2504();
                                ws1 ws1Var2 = this.mOrientationHelper;
                                if (mo25082 < 0) {
                                    eVar2.f1490 = ws1Var2.mo2504();
                                    eVar2.f1487 = false;
                                } else if (ws1Var2.mo2513() - this.mOrientationHelper.mo2515(findViewByPosition2) < 0) {
                                    eVar2.f1490 = this.mOrientationHelper.mo2513();
                                    eVar2.f1487 = true;
                                } else {
                                    boolean z3 = eVar2.f1487;
                                    ws1 ws1Var3 = this.mOrientationHelper;
                                    eVar2.f1490 = z3 ? this.mOrientationHelper.m9838() + ws1Var3.mo2515(findViewByPosition2) : ws1Var3.mo2508(findViewByPosition2);
                                }
                                this.mAnchorInfo.f1486 = true;
                            }
                        } else if (getChildCount() > 0) {
                            eVar2.f1487 = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                        }
                        eVar2.m2499();
                        this.mAnchorInfo.f1486 = true;
                    } else {
                        boolean z4 = this.mShouldReverseLayout;
                        eVar2.f1487 = z4;
                        ws1 ws1Var4 = this.mOrientationHelper;
                        if (z4) {
                            mo2513 = ws1Var4.mo2513();
                            i4 = this.mPendingScrollPositionOffset;
                            i5 = mo2513 - i4;
                        } else {
                            mo2504 = ws1Var4.mo2504();
                            i3 = this.mPendingScrollPositionOffset;
                            i5 = mo2504 + i3;
                        }
                    }
                    eVar2.f1490 = i5;
                    this.mAnchorInfo.f1486 = true;
                }
            }
            if (getChildCount() != 0) {
                View focusedChild2 = getFocusedChild();
                if (focusedChild2 != null) {
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) focusedChild2.getLayoutParams();
                    if (!layoutParams.isItemRemoved() && layoutParams.getViewLayoutPosition() >= 0 && layoutParams.getViewLayoutPosition() < r32Var.m8759()) {
                        eVar2.m2498(getPosition(focusedChild2), focusedChild2);
                        this.mAnchorInfo.f1486 = true;
                    }
                }
                boolean z5 = this.mLastStackFromEnd;
                boolean z6 = this.mStackFromEnd;
                if (z5 == z6 && (findReferenceChild = findReferenceChild(sVar, r32Var, eVar2.f1487, z6)) != null) {
                    int position = getPosition(findReferenceChild);
                    boolean z7 = eVar2.f1487;
                    ws1 ws1Var5 = eVar2.f1489;
                    if (z7) {
                        eVar2.f1490 = eVar2.f1489.m9838() + ws1Var5.mo2515(findReferenceChild);
                    } else {
                        eVar2.f1490 = ws1Var5.mo2508(findReferenceChild);
                    }
                    eVar2.f1488 = position;
                    if (!r32Var.f12701 && supportsPredictiveItemAnimations()) {
                        int mo25083 = this.mOrientationHelper.mo2508(findReferenceChild);
                        int mo2515 = this.mOrientationHelper.mo2515(findReferenceChild);
                        int mo25042 = this.mOrientationHelper.mo2504();
                        int mo25132 = this.mOrientationHelper.mo2513();
                        boolean z8 = mo2515 <= mo25042 && mo25083 < mo25042;
                        boolean z9 = mo25083 >= mo25132 && mo2515 > mo25132;
                        if (z8 || z9) {
                            if (eVar2.f1487) {
                                mo25042 = mo25132;
                            }
                            eVar2.f1490 = mo25042;
                        }
                    }
                    this.mAnchorInfo.f1486 = true;
                }
            }
            eVar2.m2499();
            eVar2.f1488 = this.mStackFromEnd ? r32Var.m8759() - 1 : 0;
            this.mAnchorInfo.f1486 = true;
        } else if (focusedChild != null && (this.mOrientationHelper.mo2508(focusedChild) >= this.mOrientationHelper.mo2513() || this.mOrientationHelper.mo2515(focusedChild) <= this.mOrientationHelper.mo2504())) {
            this.mAnchorInfo.m2498(getPosition(focusedChild), focusedChild);
        }
        f fVar = this.mLayoutState;
        fVar.f1494 = fVar.f1497 >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(r32Var, iArr);
        int mo25043 = this.mOrientationHelper.mo2504() + Math.max(0, this.mReusableIntPair[0]);
        int mo2514 = this.mOrientationHelper.mo2514() + Math.max(0, this.mReusableIntPair[1]);
        if (r32Var.f12701 && (i10 = this.mPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (findViewByPosition = findViewByPosition(i10)) != null) {
            boolean z10 = this.mShouldReverseLayout;
            ws1 ws1Var6 = this.mOrientationHelper;
            if (z10) {
                i11 = ws1Var6.mo2513() - this.mOrientationHelper.mo2515(findViewByPosition);
                mo2508 = this.mPendingScrollPositionOffset;
            } else {
                mo2508 = ws1Var6.mo2508(findViewByPosition) - this.mOrientationHelper.mo2504();
                i11 = this.mPendingScrollPositionOffset;
            }
            int i15 = i11 - mo2508;
            if (i15 > 0) {
                mo25043 += i15;
            } else {
                mo2514 -= i15;
            }
        }
        e eVar3 = this.mAnchorInfo;
        boolean z11 = eVar3.f1487;
        boolean z12 = this.mShouldReverseLayout;
        if (!z11 ? !z12 : z12) {
            i13 = 1;
        }
        onAnchorReady(sVar, r32Var, eVar3, i13);
        detachAndScrapAttachedViews(sVar);
        this.mLayoutState.f1492 = resolveIsInfinite();
        this.mLayoutState.getClass();
        this.mLayoutState.f1496 = 0;
        e eVar4 = this.mAnchorInfo;
        boolean z13 = eVar4.f1487;
        int i16 = eVar4.f1488;
        int i17 = eVar4.f1490;
        if (z13) {
            m2413(i16, i17);
            f fVar2 = this.mLayoutState;
            fVar2.f1499 = mo25043;
            fill(sVar, fVar2, r32Var, false);
            f fVar3 = this.mLayoutState;
            i7 = fVar3.f1500;
            int i18 = fVar3.f1495;
            int i19 = fVar3.f1502;
            if (i19 > 0) {
                mo2514 += i19;
            }
            e eVar5 = this.mAnchorInfo;
            m2412(eVar5.f1488, eVar5.f1490);
            f fVar4 = this.mLayoutState;
            fVar4.f1499 = mo2514;
            fVar4.f1495 += fVar4.f1493;
            fill(sVar, fVar4, r32Var, false);
            f fVar5 = this.mLayoutState;
            i6 = fVar5.f1500;
            int i20 = fVar5.f1502;
            if (i20 > 0) {
                m2413(i18, i7);
                f fVar6 = this.mLayoutState;
                fVar6.f1499 = i20;
                fill(sVar, fVar6, r32Var, false);
                i7 = this.mLayoutState.f1500;
            }
        } else {
            m2412(i16, i17);
            f fVar7 = this.mLayoutState;
            fVar7.f1499 = mo2514;
            fill(sVar, fVar7, r32Var, false);
            f fVar8 = this.mLayoutState;
            int i21 = fVar8.f1500;
            int i22 = fVar8.f1495;
            int i23 = fVar8.f1502;
            if (i23 > 0) {
                mo25043 += i23;
            }
            e eVar6 = this.mAnchorInfo;
            m2413(eVar6.f1488, eVar6.f1490);
            f fVar9 = this.mLayoutState;
            fVar9.f1499 = mo25043;
            fVar9.f1495 += fVar9.f1493;
            fill(sVar, fVar9, r32Var, false);
            f fVar10 = this.mLayoutState;
            int i24 = fVar10.f1500;
            int i25 = fVar10.f1502;
            if (i25 > 0) {
                m2412(i22, i21);
                f fVar11 = this.mLayoutState;
                fVar11.f1499 = i25;
                fill(sVar, fVar11, r32Var, false);
                i6 = this.mLayoutState.f1500;
            } else {
                i6 = i21;
            }
            i7 = i24;
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int fixLayoutEndGap2 = fixLayoutEndGap(i6, sVar, r32Var, true);
                i8 = i7 + fixLayoutEndGap2;
                i9 = i6 + fixLayoutEndGap2;
                fixLayoutEndGap = fixLayoutStartGap(i8, sVar, r32Var, false);
            } else {
                int fixLayoutStartGap = fixLayoutStartGap(i7, sVar, r32Var, true);
                i8 = i7 + fixLayoutStartGap;
                i9 = i6 + fixLayoutStartGap;
                fixLayoutEndGap = fixLayoutEndGap(i9, sVar, r32Var, false);
            }
            i7 = i8 + fixLayoutEndGap;
            i6 = i9 + fixLayoutEndGap;
        }
        if (r32Var.f12694 && getChildCount() != 0 && !r32Var.f12701 && supportsPredictiveItemAnimations()) {
            List list = sVar.f1510;
            int size = list.size();
            int position2 = getPosition(getChildAt(0));
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            while (i26 < size) {
                y yVar = (y) list.get(i26);
                if (!yVar.isRemoved()) {
                    boolean z14 = yVar.getLayoutPosition() < position2 ? z : false;
                    boolean z15 = this.mShouldReverseLayout;
                    int mo2516 = this.mOrientationHelper.mo2516(yVar.itemView);
                    if (z14 != z15) {
                        i27 += mo2516;
                    } else {
                        i28 += mo2516;
                    }
                }
                i26++;
                z = true;
            }
            this.mLayoutState.f1491 = list;
            if (i27 > 0) {
                m2413(getPosition(getChildClosestToStart()), i7);
                f fVar12 = this.mLayoutState;
                fVar12.f1499 = i27;
                fVar12.f1502 = 0;
                fVar12.m2502(null);
                fill(sVar, this.mLayoutState, r32Var, false);
            }
            if (i28 > 0) {
                m2412(getPosition(getChildClosestToEnd()), i6);
                f fVar13 = this.mLayoutState;
                fVar13.f1499 = i28;
                fVar13.f1502 = 0;
                fVar13.m2502(null);
                fill(sVar, this.mLayoutState, r32Var, false);
            }
            this.mLayoutState.f1491 = null;
        }
        if (r32Var.f12701) {
            this.mAnchorInfo.m2500();
        } else {
            ws1 ws1Var7 = this.mOrientationHelper;
            ws1Var7.f15896 = ws1Var7.mo2505();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.r
    public void onLayoutCompleted(r32 r32Var) {
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.m2500();
    }

    @Override // androidx.recyclerview.widget.r
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.f1417 = -1;
            }
            requestLayout();
        }
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [android.os.Parcelable, androidx.recyclerview.widget.LinearLayoutManager$SavedState, java.lang.Object] */
    @Override // androidx.recyclerview.widget.r
    public Parcelable onSaveInstanceState() {
        int i2;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            ?? obj = new Object();
            obj.f1417 = savedState.f1417;
            obj.f1418 = savedState.f1418;
            obj.f1419 = savedState.f1419;
            return obj;
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            savedState2.f1419 = z;
            if (!z) {
                View childClosestToStart = getChildClosestToStart();
                savedState2.f1417 = getPosition(childClosestToStart);
                savedState2.f1418 = this.mOrientationHelper.mo2508(childClosestToStart) - this.mOrientationHelper.mo2504();
                return savedState2;
            }
            View childClosestToEnd = getChildClosestToEnd();
            savedState2.f1418 = this.mOrientationHelper.mo2513() - this.mOrientationHelper.mo2515(childClosestToEnd);
            i2 = getPosition(childClosestToEnd);
        } else {
            i2 = -1;
        }
        savedState2.f1417 = i2;
        return savedState2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    @Override // androidx.recyclerview.widget.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean performAccessibilityAction(int i2, Bundle bundle) {
        int i3;
        int columnCountForAccessibility;
        int min;
        if (super.performAccessibilityAction(i2, bundle)) {
            return true;
        }
        if (i2 == 16908343 && bundle != null) {
            if (this.mOrientation == 1) {
                i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i3 >= 0) {
                    RecyclerView recyclerView = this.mRecyclerView;
                    columnCountForAccessibility = getRowCountForAccessibility(recyclerView.mRecycler, recyclerView.mState);
                    min = Math.min(i3, columnCountForAccessibility - 1);
                    if (min >= 0) {
                        scrollToPositionWithOffset(min, 0);
                        return true;
                    }
                }
            } else {
                i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i3 >= 0) {
                    RecyclerView recyclerView2 = this.mRecyclerView;
                    columnCountForAccessibility = getColumnCountForAccessibility(recyclerView2.mRecycler, recyclerView2.mState);
                    min = Math.min(i3, columnCountForAccessibility - 1);
                    if (min >= 0) {
                    }
                }
            }
        }
        return false;
    }

    @Override // i.p31
    public void prepareForDrop(View view, View view2, int i2, int i3) {
        int mo2508;
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        m2409();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        char c = position < position2 ? (char) 1 : (char) 65535;
        boolean z = this.mShouldReverseLayout;
        ws1 ws1Var = this.mOrientationHelper;
        if (z) {
            if (c == 1) {
                scrollToPositionWithOffset(position2, ws1Var.mo2513() - (this.mOrientationHelper.mo2516(view) + this.mOrientationHelper.mo2508(view2)));
                return;
            }
            mo2508 = ws1Var.mo2513() - this.mOrientationHelper.mo2515(view2);
        } else {
            if (c != 65535) {
                scrollToPositionWithOffset(position2, ws1Var.mo2515(view2) - this.mOrientationHelper.mo2516(view));
                return;
            }
            mo2508 = ws1Var.mo2508(view2);
        }
        scrollToPositionWithOffset(position2, mo2508);
    }

    public final void recycleChildren(s sVar, int i2, int i3) {
        if (i2 != i3) {
            if (i3 <= i2) {
                while (i2 > i3) {
                    removeAndRecycleViewAt(i2, sVar);
                    i2--;
                }
            } else {
                for (int i4 = i3 - 1; i4 >= i2; i4--) {
                    removeAndRecycleViewAt(i4, sVar);
                }
            }
        }
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.mo2511() == 0 && this.mOrientationHelper.mo2509() == 0;
    }

    public int scrollBy(int i2, s sVar, r32 r32Var) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f1501 = true;
        int i3 = i2 > 0 ? 1 : -1;
        int abs = Math.abs(i2);
        m2410(i3, abs, true, r32Var);
        f fVar = this.mLayoutState;
        int fill = fill(sVar, fVar, r32Var, false) + fVar.f1498;
        if (fill < 0) {
            return 0;
        }
        if (abs > fill) {
            i2 = i3 * fill;
        }
        this.mOrientationHelper.mo2506(-i2);
        this.mLayoutState.f1497 = i2;
        return i2;
    }

    @Override // androidx.recyclerview.widget.r
    public int scrollHorizontallyBy(int i2, s sVar, r32 r32Var) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i2, sVar, r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public void scrollToPosition(int i2) {
        this.mPendingScrollPosition = i2;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.f1417 = -1;
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i2, int i3) {
        this.mPendingScrollPosition = i2;
        this.mPendingScrollPositionOffset = i3;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.f1417 = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.r
    public int scrollVerticallyBy(int i2, s sVar, r32 r32Var) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i2, sVar, r32Var);
    }

    public void setInitialPrefetchItemCount(int i2) {
        this.mInitialPrefetchItemCount = i2;
    }

    public void setOrientation(int i2) {
        if (i2 != 0 && i2 != 1) {
            jk.m6316(f30.m5276(i2, "invalid orientation:"));
            return;
        }
        assertNotInLayoutOrScroll(null);
        if (i2 != this.mOrientation || this.mOrientationHelper == null) {
            ws1 m9837 = ws1.m9837(this, i2);
            this.mOrientationHelper = m9837;
            this.mAnchorInfo.f1489 = m9837;
            this.mOrientation = i2;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z) {
        this.mRecycleChildrenOnDetach = z;
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z != this.mReverseLayout) {
            this.mReverseLayout = z;
            requestLayout();
        }
    }

    public void setSmoothScrollbarEnabled(boolean z) {
        this.mSmoothScrollbarEnabled = z;
    }

    public void setStackFromEnd(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd != z) {
            this.mStackFromEnd = z;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.r
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.r
    public void smoothScrollToPosition(RecyclerView recyclerView, r32 r32Var, int i2) {
        h hVar = new h(recyclerView.getContext());
        hVar.setTargetPosition(i2);
        startSmoothScroll(hVar);
    }

    @Override // androidx.recyclerview.widget.r
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        getChildCount();
        if (getChildCount() >= 1) {
            int position = getPosition(getChildAt(0));
            int mo2508 = this.mOrientationHelper.mo2508(getChildAt(0));
            if (this.mShouldReverseLayout) {
                for (int i2 = 1; i2 < getChildCount(); i2++) {
                    View childAt = getChildAt(i2);
                    int position2 = getPosition(childAt);
                    int mo25082 = this.mOrientationHelper.mo2508(childAt);
                    if (position2 < position) {
                        m2414();
                        StringBuilder sb = new StringBuilder("detected invalid position. loc invalid? ");
                        sb.append(mo25082 < mo2508);
                        throw new RuntimeException(sb.toString());
                    }
                    if (mo25082 <= mo2508) {
                    }
                }
                return;
            }
            for (int i3 = 1; i3 < getChildCount(); i3++) {
                View childAt2 = getChildAt(i3);
                int position3 = getPosition(childAt2);
                int mo25083 = this.mOrientationHelper.mo2508(childAt2);
                if (position3 < position) {
                    m2414();
                    StringBuilder sb2 = new StringBuilder("detected invalid position. loc invalid? ");
                    sb2.append(mo25083 < mo2508);
                    throw new RuntimeException(sb2.toString());
                }
                if (mo25083 >= mo2508) {
                }
            }
            return;
            m2414();
            jw0.m6363("detected invalid location");
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2409() {
        this.mShouldReverseLayout = (this.mOrientation == 1 || !isLayoutRTL()) ? this.mReverseLayout : !this.mReverseLayout;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m2410(int i2, int i3, boolean z, r32 r32Var) {
        int mo2504;
        this.mLayoutState.f1492 = resolveIsInfinite();
        this.mLayoutState.f1494 = i2;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(r32Var, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]);
        int max2 = Math.max(0, this.mReusableIntPair[1]);
        boolean z2 = i2 == 1;
        f fVar = this.mLayoutState;
        int i4 = z2 ? max2 : max;
        fVar.f1499 = i4;
        if (!z2) {
            max = max2;
        }
        fVar.f1496 = max;
        if (z2) {
            fVar.f1499 = this.mOrientationHelper.mo2514() + i4;
            View childClosestToEnd = getChildClosestToEnd();
            f fVar2 = this.mLayoutState;
            fVar2.f1493 = this.mShouldReverseLayout ? -1 : 1;
            int position = getPosition(childClosestToEnd);
            f fVar3 = this.mLayoutState;
            fVar2.f1495 = position + fVar3.f1493;
            fVar3.f1500 = this.mOrientationHelper.mo2515(childClosestToEnd);
            mo2504 = this.mOrientationHelper.mo2515(childClosestToEnd) - this.mOrientationHelper.mo2513();
        } else {
            View childClosestToStart = getChildClosestToStart();
            f fVar4 = this.mLayoutState;
            fVar4.f1499 = this.mOrientationHelper.mo2504() + fVar4.f1499;
            f fVar5 = this.mLayoutState;
            fVar5.f1493 = this.mShouldReverseLayout ? 1 : -1;
            int position2 = getPosition(childClosestToStart);
            f fVar6 = this.mLayoutState;
            fVar5.f1495 = position2 + fVar6.f1493;
            fVar6.f1500 = this.mOrientationHelper.mo2508(childClosestToStart);
            mo2504 = (-this.mOrientationHelper.mo2508(childClosestToStart)) + this.mOrientationHelper.mo2504();
        }
        f fVar7 = this.mLayoutState;
        fVar7.f1502 = i3;
        if (z) {
            fVar7.f1502 = i3 - mo2504;
        }
        fVar7.f1498 = mo2504;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2411(s sVar, f fVar) {
        if (!fVar.f1501 || fVar.f1492) {
            return;
        }
        int i2 = fVar.f1498;
        int i3 = fVar.f1496;
        if (fVar.f1494 == -1) {
            int childCount = getChildCount();
            if (i2 >= 0) {
                int mo2509 = (this.mOrientationHelper.mo2509() - i2) + i3;
                if (this.mShouldReverseLayout) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (this.mOrientationHelper.mo2508(childAt) < mo2509 || this.mOrientationHelper.mo2507(childAt) < mo2509) {
                            recycleChildren(sVar, 0, i4);
                            return;
                        }
                    }
                    return;
                }
                int i5 = childCount - 1;
                for (int i6 = i5; i6 >= 0; i6--) {
                    View childAt2 = getChildAt(i6);
                    if (this.mOrientationHelper.mo2508(childAt2) < mo2509 || this.mOrientationHelper.mo2507(childAt2) < mo2509) {
                        recycleChildren(sVar, i5, i6);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 >= 0) {
            int i7 = i2 - i3;
            int childCount2 = getChildCount();
            if (!this.mShouldReverseLayout) {
                for (int i8 = 0; i8 < childCount2; i8++) {
                    View childAt3 = getChildAt(i8);
                    if (this.mOrientationHelper.mo2515(childAt3) > i7 || this.mOrientationHelper.mo2503(childAt3) > i7) {
                        recycleChildren(sVar, 0, i8);
                        return;
                    }
                }
                return;
            }
            int i9 = childCount2 - 1;
            for (int i10 = i9; i10 >= 0; i10--) {
                View childAt4 = getChildAt(i10);
                if (this.mOrientationHelper.mo2515(childAt4) > i7 || this.mOrientationHelper.mo2503(childAt4) > i7) {
                    recycleChildren(sVar, i9, i10);
                    return;
                }
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m2412(int i2, int i3) {
        this.mLayoutState.f1502 = this.mOrientationHelper.mo2513() - i3;
        f fVar = this.mLayoutState;
        fVar.f1493 = this.mShouldReverseLayout ? -1 : 1;
        fVar.f1495 = i2;
        fVar.f1494 = 1;
        fVar.f1500 = i3;
        fVar.f1498 = Integer.MIN_VALUE;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2413(int i2, int i3) {
        this.mLayoutState.f1502 = i3 - this.mOrientationHelper.mo2504();
        f fVar = this.mLayoutState;
        fVar.f1495 = i2;
        fVar.f1493 = this.mShouldReverseLayout ? 1 : -1;
        fVar.f1494 = -1;
        fVar.f1500 = i3;
        fVar.f1498 = Integer.MIN_VALUE;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2414() {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            getPosition(childAt);
            this.mOrientationHelper.mo2508(childAt);
        }
    }
}
