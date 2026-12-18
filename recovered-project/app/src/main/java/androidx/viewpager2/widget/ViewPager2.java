package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.n;
import i.cc2;
import i.dc2;
import i.e1;
import i.i63;
import i.jk;
import i.jn;
import i.l73;
import i.m73;
import i.mt1;
import i.mz;
import i.o73;
import i.p7;
import i.r73;
import i.s73;
import i.t73;
import i.u53;
import i.zz1;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ViewPager2 extends ViewGroup {
    public n O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f1688;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final l73 f1689;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public o73 f1690;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Rect f1691;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Rect f1692;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f1693;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final m73 f1694;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public p7 f1695;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean f1696;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f1697;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public s73 f1698;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public dc2 f1699;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public t73 f1700;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public mt1 f1701;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f1702;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public m73 f1703;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public mz f1704;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f1705;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public Parcelable f1706;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1707;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int f1708;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public Parcelable f1709;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f1707);
            parcel.writeInt(this.f1708);
            parcel.writeParcelable(this.f1709, i2);
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1691 = new Rect();
        this.f1692 = new Rect();
        this.f1694 = new m73();
        this.f1688 = false;
        this.f1689 = new l73(this, 0);
        this.f1705 = -1;
        this.O = null;
        this.f1702 = false;
        this.f1696 = true;
        this.f1697 = -1;
        m2595(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f1691 = new Rect();
        this.f1692 = new Rect();
        this.f1694 = new m73();
        this.f1688 = false;
        this.f1689 = new l73(this, 0);
        this.f1705 = -1;
        this.O = null;
        this.f1702 = false;
        this.f1696 = true;
        this.f1697 = -1;
        m2595(context, attributeSet);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        return this.f1700.canScrollHorizontally(i2);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i2) {
        return this.f1700.canScrollVertically(i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i2 = ((SavedState) parcelable).f1707;
            sparseArray.put(this.f1700.getId(), (Parcelable) sparseArray.get(i2));
            sparseArray.remove(i2);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m2594();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f1695.getClass();
        this.f1695.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public m getAdapter() {
        return this.f1700.getAdapter();
    }

    public int getCurrentItem() {
        return this.f1693;
    }

    public int getItemDecorationCount() {
        return this.f1700.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f1697;
    }

    public int getOrientation() {
        return this.f1690.getOrientation() != 1 ? 0 : 1;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        t73 t73Var = this.f1700;
        if (getOrientation() == 0) {
            height = t73Var.getWidth() - t73Var.getPaddingLeft();
            paddingBottom = t73Var.getPaddingRight();
        } else {
            height = t73Var.getHeight() - t73Var.getPaddingTop();
            paddingBottom = t73Var.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f1699.f4351;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i2;
        int i3;
        int itemCount;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.f1695.f11545;
        if (viewPager2.getAdapter() == null) {
            i2 = 0;
            i3 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            i2 = viewPager2.getAdapter().getItemCount();
            i3 = 1;
        } else {
            i3 = viewPager2.getAdapter().getItemCount();
            i2 = 1;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) e1.m5015(i2, i3, 0, false).f4775);
        m adapter = viewPager2.getAdapter();
        if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !viewPager2.f1696) {
            return;
        }
        if (viewPager2.f1693 > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.f1693 < itemCount - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = this.f1700.getMeasuredWidth();
        int measuredHeight = this.f1700.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f1691;
        rect.left = paddingLeft;
        rect.right = (i4 - i2) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i5 - i3) - getPaddingBottom();
        Rect rect2 = this.f1692;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f1700.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f1688) {
            m2593();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        measureChild(this.f1700, i2, i3);
        int measuredWidth = this.f1700.getMeasuredWidth();
        int measuredHeight = this.f1700.getMeasuredHeight();
        int measuredState = this.f1700.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i2, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f1705 = savedState.f1708;
        this.f1706 = savedState.f1709;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, androidx.viewpager2.widget.ViewPager2$SavedState] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f1707 = this.f1700.getId();
        int i2 = this.f1705;
        if (i2 == -1) {
            i2 = this.f1693;
        }
        baseSavedState.f1708 = i2;
        Parcelable parcelable = this.f1706;
        if (parcelable != null) {
            baseSavedState.f1709 = parcelable;
        } else {
            this.f1700.getAdapter();
        }
        return baseSavedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        this.f1695.getClass();
        if (i2 != 8192 && i2 != 4096) {
            return super.performAccessibilityAction(i2, bundle);
        }
        p7 p7Var = this.f1695;
        p7Var.getClass();
        ViewPager2 viewPager2 = (ViewPager2) p7Var.f11545;
        if (i2 != 8192 && i2 != 4096) {
            throw new IllegalStateException();
        }
        int currentItem = i2 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.f1696) {
            viewPager2.m2596(currentItem, true);
        }
        return true;
    }

    public void setAdapter(m mVar) {
        m adapter = this.f1700.getAdapter();
        p7 p7Var = this.f1695;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((l73) p7Var.f11548);
        } else {
            p7Var.getClass();
        }
        l73 l73Var = this.f1689;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(l73Var);
        }
        this.f1700.setAdapter(mVar);
        this.f1693 = 0;
        m2594();
        p7 p7Var2 = this.f1695;
        p7Var2.m8108();
        if (mVar != null) {
            mVar.registerAdapterDataObserver((l73) p7Var2.f11548);
            mVar.registerAdapterDataObserver(l73Var);
        }
    }

    public void setCurrentItem(int i2) {
        Object obj = this.f1704.f9939;
        m2596(i2, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
        super.setLayoutDirection(i2);
        this.f1695.m8108();
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1 && i2 != -1) {
            jk.m6316("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        } else {
            this.f1697 = i2;
            this.f1700.requestLayout();
        }
    }

    public void setOrientation(int i2) {
        this.f1690.setOrientation(i2);
        this.f1695.m8108();
    }

    public void setPageTransformer(r73 r73Var) {
        boolean z = this.f1702;
        if (r73Var != null) {
            if (!z) {
                this.O = this.f1700.getItemAnimator();
                this.f1702 = true;
            }
            this.f1700.setItemAnimator(null);
        } else if (z) {
            this.f1700.setItemAnimator(this.O);
            this.O = null;
            this.f1702 = false;
        }
        this.f1701.getClass();
        if (r73Var != null) {
            this.f1701.getClass();
            this.f1701.getClass();
        }
    }

    public void setUserInputEnabled(boolean z) {
        this.f1696 = z;
        this.f1695.m8108();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m2593() {
        s73 s73Var = this.f1698;
        if (s73Var == null) {
            jk.m6318("Design assumption violated.");
            return;
        }
        View findSnapView = s73Var.findSnapView(this.f1690);
        if (findSnapView != null) {
            int position = this.f1690.getPosition(findSnapView);
            if (position != this.f1693 && getScrollState() == 0) {
                this.f1703.onPageSelected(position);
            }
            this.f1688 = false;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2594() {
        m adapter;
        if (this.f1705 == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f1706 != null) {
            this.f1706 = null;
        }
        int max = Math.max(0, Math.min(this.f1705, adapter.getItemCount() - 1));
        this.f1693 = max;
        this.f1705 = -1;
        this.f1700.scrollToPosition(max);
        this.f1695.m8108();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, i.i32] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object, i.mt1] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2595(Context context, AttributeSet attributeSet) {
        this.f1695 = new p7(this);
        t73 t73Var = new t73(this, context);
        this.f1700 = t73Var;
        u53 u53Var = i63.f7043;
        t73Var.setId(View.generateViewId());
        this.f1700.setDescendantFocusability(131072);
        o73 o73Var = new o73(this);
        this.f1690 = o73Var;
        this.f1700.setLayoutManager(o73Var);
        int i2 = 1;
        this.f1700.setScrollingTouchSlop(1);
        int[] iArr = zz1.f17529;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        i63.m6026(this, context, iArr, attributeSet, obtainStyledAttributes, 0);
        int i3 = 0;
        try {
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
            this.f1700.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f1700.addOnChildAttachStateChangeListener(new Object());
            dc2 dc2Var = new dc2(this);
            this.f1699 = dc2Var;
            this.f1704 = new mz(dc2Var, 19);
            s73 s73Var = new s73(this);
            this.f1698 = s73Var;
            s73Var.attachToRecyclerView(this.f1700);
            this.f1700.addOnScrollListener(this.f1699);
            m73 m73Var = new m73();
            this.f1703 = m73Var;
            this.f1699.f4358 = m73Var;
            m73 m73Var2 = new m73(this, i3);
            m73 m73Var3 = new m73(this, i2);
            ((ArrayList) m73Var.f9462).add(m73Var2);
            ((ArrayList) this.f1703.f9462).add(m73Var3);
            p7 p7Var = this.f1695;
            t73 t73Var2 = this.f1700;
            p7Var.getClass();
            t73Var2.setImportantForAccessibility(2);
            p7Var.f11548 = new l73(p7Var, i2);
            ViewPager2 viewPager2 = (ViewPager2) p7Var.f11545;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            ((ArrayList) this.f1703.f9462).add(this.f1694);
            ?? obj = new Object();
            this.f1701 = obj;
            ((ArrayList) this.f1703.f9462).add(obj);
            t73 t73Var3 = this.f1700;
            attachViewToParent(t73Var3, 0, t73Var3.getLayoutParams());
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m2596(int i2, boolean z) {
        m73 m73Var;
        m adapter = getAdapter();
        if (adapter == null) {
            if (this.f1705 != -1) {
                this.f1705 = Math.max(i2, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() > 0) {
            int min = Math.min(Math.max(i2, 0), adapter.getItemCount() - 1);
            int i3 = this.f1693;
            if (min == i3 && (this.f1699.f4351 == 0 || z)) {
                return;
            }
            double d = i3;
            this.f1693 = min;
            this.f1695.m8108();
            dc2 dc2Var = this.f1699;
            if (dc2Var.f4351 != 0) {
                dc2Var.m4810();
                cc2 cc2Var = dc2Var.f4355;
                d = cc2Var.f3662 + cc2Var.f3661;
            }
            dc2 dc2Var2 = this.f1699;
            dc2Var2.getClass();
            dc2Var2.f4350 = z ? 2 : 3;
            boolean z2 = dc2Var2.f4353 != min;
            dc2Var2.f4353 = min;
            dc2Var2.m4809(2);
            if (z2 && (m73Var = dc2Var2.f4358) != null) {
                m73Var.onPageSelected(min);
            }
            t73 t73Var = this.f1700;
            if (!z) {
                t73Var.scrollToPosition(min);
                return;
            }
            double d2 = min;
            if (Math.abs(d2 - d) <= 3.0d) {
                t73Var.smoothScrollToPosition(min);
                return;
            }
            t73Var.scrollToPosition(d2 > d ? min - 3 : min + 3);
            t73 t73Var2 = this.f1700;
            t73Var2.post(new jn(min, t73Var2));
        }
    }
}
