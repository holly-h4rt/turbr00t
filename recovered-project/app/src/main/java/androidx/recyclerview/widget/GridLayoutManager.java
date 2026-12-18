package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.recyclerview.widget.RecyclerView;
import i.a1;
import i.e1;
import i.f1;
import i.f30;
import i.g32;
import i.jk;
import i.jw0;
import i.q91;
import i.r32;
import i.vs1;
import i.yy;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final Set f1403 = Collections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, 130)));

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final SparseIntArray f1404;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final SparseIntArray f1405;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final yy f1406;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f1407;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f1408;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public View[] f1409;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int[] f1410;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f1411;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f1412;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Rect f1413;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f1414;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1415;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int f1416;

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
            this.f1415 = -1;
            this.f1416 = 0;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1415 = -1;
            this.f1416 = 0;
        }
    }

    public GridLayoutManager(int i2) {
        super(1, false);
        this.f1407 = false;
        this.f1408 = -1;
        this.f1404 = new SparseIntArray();
        this.f1405 = new SparseIntArray();
        this.f1406 = new yy(23);
        this.f1413 = new Rect();
        this.f1414 = -1;
        this.f1412 = -1;
        this.f1411 = -1;
        m2407(i2);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f1407 = false;
        this.f1408 = -1;
        this.f1404 = new SparseIntArray();
        this.f1405 = new SparseIntArray();
        this.f1406 = new yy(23);
        this.f1413 = new Rect();
        this.f1414 = -1;
        this.f1412 = -1;
        this.f1411 = -1;
        m2407(r.getProperties(context, attributeSet, i2, i3).f6447);
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void collectPrefetchPositionsForLayoutState(r32 r32Var, f fVar, g32 g32Var) {
        int i2;
        int i3 = this.f1408;
        for (int i4 = 0; i4 < this.f1408 && (i2 = fVar.f1495) >= 0 && i2 < r32Var.m8759() && i3 > 0; i4++) {
            ((c) g32Var).m2486(fVar.f1495, Math.max(0, fVar.f1498));
            this.f1406.getClass();
            i3--;
            fVar.f1495 += fVar.f1493;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View findReferenceChild(s sVar, r32 r32Var, boolean z, boolean z2) {
        int i2;
        int i3;
        int childCount = getChildCount();
        int i4 = 1;
        if (z2) {
            i3 = getChildCount() - 1;
            i2 = -1;
            i4 = -1;
        } else {
            i2 = childCount;
            i3 = 0;
        }
        int m8759 = r32Var.m8759();
        ensureLayoutState();
        int mo2504 = this.mOrientationHelper.mo2504();
        int mo2513 = this.mOrientationHelper.mo2513();
        View view = null;
        View view2 = null;
        while (i3 != i2) {
            View childAt = getChildAt(i3);
            int position = getPosition(childAt);
            if (position >= 0 && position < m8759 && m2396(position, sVar, r32Var) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.mo2508(childAt) < mo2513 && this.mOrientationHelper.mo2515(childAt) >= mo2504) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i3 += i4;
        }
        return view == null ? view2 : view;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.r
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.r
    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutParams layoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? new RecyclerView.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new RecyclerView.LayoutParams(layoutParams);
        layoutParams2.f1415 = -1;
        layoutParams2.f1416 = 0;
        return layoutParams2;
    }

    @Override // androidx.recyclerview.widget.r
    public final int getColumnCountForAccessibility(s sVar, r32 r32Var) {
        if (this.mOrientation == 1) {
            return Math.min(this.f1408, getItemCount());
        }
        if (r32Var.m8759() < 1) {
            return 0;
        }
        return m2403(r32Var.m8759() - 1, sVar, r32Var) + 1;
    }

    @Override // androidx.recyclerview.widget.r
    public final int getRowCountForAccessibility(s sVar, r32 r32Var) {
        if (this.mOrientation == 0) {
            return Math.min(this.f1408, getItemCount());
        }
        if (r32Var.m8759() < 1) {
            return 0;
        }
        return m2403(r32Var.m8759() - 1, sVar, r32Var) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0093, code lost:
    
        r22.f12131 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
    
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void layoutChunk(s sVar, r32 r32Var, f fVar, q91 q91Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int childMeasureSpec;
        int i15;
        boolean z;
        int i16;
        View m2501;
        GridLayoutManager gridLayoutManager = this;
        int mo2512 = gridLayoutManager.mOrientationHelper.mo2512();
        boolean z2 = mo2512 != 1073741824;
        int i17 = gridLayoutManager.getChildCount() > 0 ? gridLayoutManager.f1410[gridLayoutManager.f1408] : 0;
        if (z2) {
            gridLayoutManager.m2408();
        }
        boolean z3 = fVar.f1493 == 1;
        int i18 = gridLayoutManager.f1408;
        if (!z3) {
            i18 = gridLayoutManager.m2396(fVar.f1495, sVar, r32Var) + gridLayoutManager.m2397(fVar.f1495, sVar, r32Var);
        }
        int i19 = 0;
        while (i19 < gridLayoutManager.f1408 && (i16 = fVar.f1495) >= 0 && i16 < r32Var.m8759() && i18 > 0) {
            int i20 = fVar.f1495;
            int m2397 = gridLayoutManager.m2397(i20, sVar, r32Var);
            if (m2397 > gridLayoutManager.f1408) {
                StringBuilder sb = new StringBuilder("Item at position ");
                sb.append(i20);
                sb.append(" requires ");
                sb.append(m2397);
                sb.append(" spans but GridLayoutManager has only ");
                jk.m6316(vs1.m9731(sb, gridLayoutManager.f1408, " spans."));
                return;
            }
            i18 -= m2397;
            if (i18 < 0 || (m2501 = fVar.m2501(sVar)) == null) {
                break;
            }
            gridLayoutManager.f1409[i19] = m2501;
            i19++;
        }
        if (z3) {
            i4 = 1;
            i3 = i19;
            i2 = 0;
        } else {
            i2 = i19 - 1;
            i3 = -1;
            i4 = -1;
        }
        int i21 = 0;
        while (i2 != i3) {
            View view = gridLayoutManager.f1409[i2];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int m23972 = gridLayoutManager.m2397(gridLayoutManager.getPosition(view), sVar, r32Var);
            layoutParams.f1416 = m23972;
            layoutParams.f1415 = i21;
            i21 += m23972;
            i2 += i4;
        }
        float f = 0.0f;
        int i22 = 0;
        for (int i23 = 0; i23 < i19; i23++) {
            View view2 = gridLayoutManager.f1409[i23];
            if (fVar.f1491 != null) {
                z = false;
                if (z3) {
                    gridLayoutManager.addDisappearingView(view2);
                } else {
                    gridLayoutManager.addDisappearingView(view2, 0);
                }
            } else if (z3) {
                gridLayoutManager.addView(view2);
                z = false;
            } else {
                z = false;
                gridLayoutManager.addView(view2, 0);
            }
            gridLayoutManager.calculateItemDecorationsForChild(view2, gridLayoutManager.f1413);
            gridLayoutManager.m2398(view2, mo2512, z);
            int mo2516 = gridLayoutManager.mOrientationHelper.mo2516(view2);
            if (mo2516 > i22) {
                i22 = mo2516;
            }
            float mo2510 = (gridLayoutManager.mOrientationHelper.mo2510(view2) * 1.0f) / ((LayoutParams) view2.getLayoutParams()).f1416;
            if (mo2510 > f) {
                f = mo2510;
            }
        }
        if (z2) {
            gridLayoutManager.m2405(Math.max(Math.round(f * gridLayoutManager.f1408), i17));
            i22 = 0;
            for (int i24 = 0; i24 < i19; i24++) {
                View view3 = gridLayoutManager.f1409[i24];
                gridLayoutManager.m2398(view3, 1073741824, true);
                int mo25162 = gridLayoutManager.mOrientationHelper.mo2516(view3);
                if (mo25162 > i22) {
                    i22 = mo25162;
                }
            }
        }
        for (int i25 = 0; i25 < i19; i25++) {
            View view4 = gridLayoutManager.f1409[i25];
            if (gridLayoutManager.mOrientationHelper.mo2516(view4) != i22) {
                LayoutParams layoutParams2 = (LayoutParams) view4.getLayoutParams();
                Rect rect = layoutParams2.mDecorInsets;
                int i26 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                int i27 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                int m2404 = gridLayoutManager.m2404(layoutParams2.f1415, layoutParams2.f1416);
                if (gridLayoutManager.mOrientation == 1) {
                    i15 = r.getChildMeasureSpec(m2404, 1073741824, i27, ((ViewGroup.MarginLayoutParams) layoutParams2).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i22 - i26, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i22 - i27, 1073741824);
                    childMeasureSpec = r.getChildMeasureSpec(m2404, 1073741824, i26, ((ViewGroup.MarginLayoutParams) layoutParams2).height, false);
                    i15 = makeMeasureSpec;
                }
                if (gridLayoutManager.shouldReMeasureChild(view4, i15, childMeasureSpec, (RecyclerView.LayoutParams) view4.getLayoutParams())) {
                    view4.measure(i15, childMeasureSpec);
                }
            }
        }
        int i28 = 0;
        q91Var.f12132 = i22;
        int i29 = gridLayoutManager.mOrientation;
        int i30 = fVar.f1494;
        int i31 = fVar.f1500;
        if (i29 == 1) {
            if (i30 == -1) {
                i14 = i31 - i22;
            } else {
                i14 = i31;
                i31 = i22 + i31;
            }
            i7 = i14;
            i8 = i31;
            i6 = 0;
            i31 = 0;
        } else {
            if (i30 == -1) {
                int i32 = i31 - i22;
                i5 = i31;
                i31 = i32;
            } else {
                i5 = i22 + i31;
            }
            i6 = i5;
            i7 = 0;
            i8 = 0;
        }
        while (true) {
            View[] viewArr = gridLayoutManager.f1409;
            if (i28 >= i19) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            int i33 = i6;
            View view5 = viewArr[i28];
            LayoutParams layoutParams3 = (LayoutParams) view5.getLayoutParams();
            if (gridLayoutManager.mOrientation != 1) {
                i7 = gridLayoutManager.getPaddingTop() + gridLayoutManager.f1410[layoutParams3.f1415];
                i8 = gridLayoutManager.mOrientationHelper.mo2510(view5) + i7;
                i9 = i31;
                i10 = i33;
            } else if (gridLayoutManager.isLayoutRTL()) {
                i10 = gridLayoutManager.getPaddingLeft() + gridLayoutManager.f1410[gridLayoutManager.f1408 - layoutParams3.f1415];
                i9 = i10 - gridLayoutManager.mOrientationHelper.mo2510(view5);
            } else {
                int paddingLeft = gridLayoutManager.getPaddingLeft() + gridLayoutManager.f1410[layoutParams3.f1415];
                i11 = gridLayoutManager.mOrientationHelper.mo2510(view5) + paddingLeft;
                i12 = i7;
                i13 = paddingLeft;
                gridLayoutManager.layoutDecoratedWithMargins(view5, i13, i12, i11, i8);
                int i34 = i12;
                i31 = i13;
                i7 = i34;
                i6 = i11;
                if (!layoutParams3.isItemRemoved() || layoutParams3.isItemChanged()) {
                    q91Var.f12133 = true;
                }
                q91Var.f12130 = view5.hasFocusable() | q91Var.f12130;
                i28++;
                gridLayoutManager = this;
            }
            int i35 = i10;
            i12 = i7;
            i13 = i9;
            i11 = i35;
            gridLayoutManager.layoutDecoratedWithMargins(view5, i13, i12, i11, i8);
            int i342 = i12;
            i31 = i13;
            i7 = i342;
            i6 = i11;
            if (!layoutParams3.isItemRemoved()) {
            }
            q91Var.f12133 = true;
            q91Var.f12130 = view5.hasFocusable() | q91Var.f12130;
            i28++;
            gridLayoutManager = this;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void onAnchorReady(s sVar, r32 r32Var, e eVar, int i2) {
        super.onAnchorReady(sVar, r32Var, eVar, i2);
        m2408();
        if (r32Var.m8759() > 0 && !r32Var.f12701) {
            boolean z = i2 == 1;
            int m2396 = m2396(eVar.f1488, sVar, r32Var);
            if (z) {
                while (m2396 > 0) {
                    int i3 = eVar.f1488;
                    if (i3 <= 0) {
                        break;
                    }
                    int i4 = i3 - 1;
                    eVar.f1488 = i4;
                    m2396 = m2396(i4, sVar, r32Var);
                }
            } else {
                int m8759 = r32Var.m8759() - 1;
                int i5 = eVar.f1488;
                while (i5 < m8759) {
                    int i6 = i5 + 1;
                    int m23962 = m2396(i6, sVar, r32Var);
                    if (m23962 <= m2396) {
                        break;
                    }
                    i5 = i6;
                    m2396 = m23962;
                }
                eVar.f1488 = i5;
            }
        }
        m2406();
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c1, code lost:
    
        if (r13 == (r2 > r8)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00df, code lost:
    
        if (r13 == (r2 > r15)) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fa  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onFocusSearchFailed(View view, int i2, s sVar, r32 r32Var) {
        int childCount;
        int i3;
        int i4;
        View view2;
        View view3;
        int i5;
        int i6;
        int i7;
        boolean hasFocusable;
        int i8;
        s sVar2 = sVar;
        r32 r32Var2 = r32Var;
        View findContainingItemView = findContainingItemView(view);
        if (findContainingItemView == null) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) findContainingItemView.getLayoutParams();
        int i9 = layoutParams.f1415;
        int i10 = layoutParams.f1416 + i9;
        if (super.onFocusSearchFailed(view, i2, sVar, r32Var) == null) {
            return null;
        }
        if ((convertFocusDirectionToLayoutDirection(i2) == 1) != this.mShouldReverseLayout) {
            i4 = getChildCount() - 1;
            childCount = -1;
            i3 = -1;
        } else {
            childCount = getChildCount();
            i3 = 1;
            i4 = 0;
        }
        boolean z = this.mOrientation == 1 && isLayoutRTL();
        int m2403 = m2403(i4, sVar2, r32Var2);
        View view4 = null;
        int i11 = -1;
        int i12 = -1;
        int i13 = 0;
        int i14 = i4;
        int i15 = 0;
        View view5 = null;
        while (true) {
            view2 = view5;
            if (i14 == childCount) {
                break;
            }
            int m24032 = m2403(i14, sVar2, r32Var2);
            View childAt = getChildAt(i14);
            if (childAt == findContainingItemView) {
                break;
            }
            if (childAt.hasFocusable() && m24032 != m2403) {
                if (view4 != null) {
                    break;
                }
                view3 = findContainingItemView;
                i6 = i11;
                i7 = i13;
                i5 = childCount;
            } else {
                LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                int i16 = layoutParams2.f1415;
                view3 = findContainingItemView;
                int i17 = layoutParams2.f1416 + i16;
                if (childAt.hasFocusable() && i16 == i9 && i17 == i10) {
                    return childAt;
                }
                if (!(childAt.hasFocusable() && view4 == null) && (childAt.hasFocusable() || view2 != null)) {
                    i5 = childCount;
                    int min = Math.min(i17, i10) - Math.max(i16, i9);
                    if (childAt.hasFocusable()) {
                        if (min <= i13) {
                            if (min == i13) {
                            }
                        }
                    } else if (view4 == null) {
                        i6 = i11;
                        i7 = i13;
                        if (isViewPartiallyVisible(childAt, false, true)) {
                            if (min <= i15) {
                                if (min == i15) {
                                }
                            }
                            hasFocusable = childAt.hasFocusable();
                            int i18 = layoutParams2.f1415;
                            int min2 = Math.min(i17, i10);
                            int max = Math.max(i16, i9);
                            if (hasFocusable) {
                                i15 = min2 - max;
                                i12 = i18;
                                view5 = childAt;
                                i8 = i7;
                                i14 += i3;
                                sVar2 = sVar;
                                i13 = i8;
                                findContainingItemView = view3;
                                i11 = i6;
                                childCount = i5;
                                r32Var2 = r32Var;
                            } else {
                                i8 = min2 - max;
                                view4 = childAt;
                                i6 = i18;
                                view5 = view2;
                                i14 += i3;
                                sVar2 = sVar;
                                i13 = i8;
                                findContainingItemView = view3;
                                i11 = i6;
                                childCount = i5;
                                r32Var2 = r32Var;
                            }
                        }
                    }
                    i6 = i11;
                    i7 = i13;
                } else {
                    i5 = childCount;
                }
                i6 = i11;
                i7 = i13;
                hasFocusable = childAt.hasFocusable();
                int i182 = layoutParams2.f1415;
                int min22 = Math.min(i17, i10);
                int max2 = Math.max(i16, i9);
                if (hasFocusable) {
                }
            }
            view5 = view2;
            i8 = i7;
            i14 += i3;
            sVar2 = sVar;
            i13 = i8;
            findContainingItemView = view3;
            i11 = i6;
            childCount = i5;
            r32Var2 = r32Var;
        }
        return view4 != null ? view4 : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r
    public final void onInitializeAccessibilityNodeInfo(s sVar, r32 r32Var, f1 f1Var) {
        super.onInitializeAccessibilityNodeInfo(sVar, r32Var, f1Var);
        f1Var.m5232(GridView.class.getName());
        m mVar = this.mRecyclerView.mAdapter;
        if (mVar == null || mVar.getItemCount() <= 1) {
            return;
        }
        f1Var.m5242(a1.f2469);
    }

    @Override // androidx.recyclerview.widget.r
    public final void onInitializeAccessibilityNodeInfoForItem(s sVar, r32 r32Var, View view, f1 f1Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, f1Var);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int m2403 = m2403(layoutParams2.getViewLayoutPosition(), sVar, r32Var);
        int i6 = this.mOrientation;
        int i7 = layoutParams2.f1415;
        int i8 = layoutParams2.f1416;
        if (i6 == 0) {
            i2 = m2403;
            i4 = i8;
            i3 = 1;
            i5 = i7;
        } else {
            i2 = i7;
            i3 = i8;
            i4 = 1;
            i5 = m2403;
        }
        f1Var.m5233(e1.m5016(i5, i4, i2, i3, false, false));
    }

    @Override // androidx.recyclerview.widget.r
    public final void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        yy yyVar = this.f1406;
        yyVar.m10264();
        ((SparseIntArray) yyVar.f17018).clear();
    }

    @Override // androidx.recyclerview.widget.r
    public final void onItemsChanged(RecyclerView recyclerView) {
        yy yyVar = this.f1406;
        yyVar.m10264();
        ((SparseIntArray) yyVar.f17018).clear();
    }

    @Override // androidx.recyclerview.widget.r
    public final void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        yy yyVar = this.f1406;
        yyVar.m10264();
        ((SparseIntArray) yyVar.f17018).clear();
    }

    @Override // androidx.recyclerview.widget.r
    public final void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        yy yyVar = this.f1406;
        yyVar.m10264();
        ((SparseIntArray) yyVar.f17018).clear();
    }

    @Override // androidx.recyclerview.widget.r
    public final void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        yy yyVar = this.f1406;
        yyVar.m10264();
        ((SparseIntArray) yyVar.f17018).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r
    public final void onLayoutChildren(s sVar, r32 r32Var) {
        boolean z = r32Var.f12701;
        SparseIntArray sparseIntArray = this.f1405;
        SparseIntArray sparseIntArray2 = this.f1404;
        if (z) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i2).getLayoutParams();
                int viewLayoutPosition = layoutParams.getViewLayoutPosition();
                sparseIntArray2.put(viewLayoutPosition, layoutParams.f1416);
                sparseIntArray.put(viewLayoutPosition, layoutParams.f1415);
            }
        }
        super.onLayoutChildren(sVar, r32Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r
    public final void onLayoutCompleted(r32 r32Var) {
        View findViewByPosition;
        super.onLayoutCompleted(r32Var);
        this.f1407 = false;
        int i2 = this.f1414;
        if (i2 == -1 || (findViewByPosition = findViewByPosition(i2)) == null) {
            return;
        }
        findViewByPosition.sendAccessibilityEvent(67108864);
        this.f1414 = -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r
    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        View view;
        y childViewHolder;
        int i3;
        int m2402;
        int m2401;
        int i4;
        int m24022;
        int intValue;
        if (i2 == a1.f2469.m3315() && i2 != -1) {
            int i5 = 0;
            while (true) {
                if (i5 >= getChildCount()) {
                    view = null;
                    break;
                }
                View childAt = getChildAt(i5);
                Objects.requireNonNull(childAt);
                if (childAt.isAccessibilityFocused()) {
                    view = getChildAt(i5);
                    break;
                }
                i5++;
            }
            if (view != null && bundle != null) {
                int i6 = bundle.getInt("android.view.accessibility.action.ARGUMENT_DIRECTION_INT", -1);
                if (f1403.contains(Integer.valueOf(i6)) && (childViewHolder = this.mRecyclerView.getChildViewHolder(view)) != null) {
                    int absoluteAdapterPosition = childViewHolder.getAbsoluteAdapterPosition();
                    int m24023 = m2402(absoluteAdapterPosition);
                    int m24012 = m2401(absoluteAdapterPosition);
                    if (m24023 >= 0 && m24012 >= 0) {
                        if (!m2399(absoluteAdapterPosition).contains(Integer.valueOf(this.f1412)) || !m2400(m2401(absoluteAdapterPosition), absoluteAdapterPosition).contains(Integer.valueOf(this.f1411))) {
                            this.f1412 = m24023;
                            this.f1411 = m24012;
                        }
                        int i7 = this.f1412;
                        if (i7 == -1) {
                            i7 = m24023;
                        }
                        int i8 = this.f1411;
                        if (i8 != -1) {
                            m24012 = i8;
                        }
                        if (i6 == 17) {
                            i3 = absoluteAdapterPosition - 1;
                            while (i3 >= 0) {
                                m2402 = m2402(i3);
                                m2401 = m2401(i3);
                                if (m2402 < 0 || m2401 < 0) {
                                    break;
                                }
                                if (this.mOrientation == 1) {
                                    if ((m2402 != i7 || m2401 >= m24012) && m2402 >= i7) {
                                    }
                                    this.f1412 = m2402;
                                    this.f1411 = m2401;
                                    break;
                                }
                                if (m2399(i3).contains(Integer.valueOf(i7)) && m2401 < m24012) {
                                    this.f1411 = m2401;
                                    break;
                                }
                                i3--;
                            }
                            i3 = -1;
                        } else if (i6 != 33) {
                            if (i6 == 66) {
                                i3 = absoluteAdapterPosition + 1;
                                while (i3 < getItemCount()) {
                                    m2402 = m2402(i3);
                                    m2401 = m2401(i3);
                                    if (m2402 < 0 || m2401 < 0) {
                                        break;
                                    }
                                    if (this.mOrientation == 1) {
                                        if ((m2402 != i7 || m2401 <= m24012) && m2402 <= i7) {
                                        }
                                        this.f1412 = m2402;
                                        this.f1411 = m2401;
                                        break;
                                    }
                                    if (m2401 > m24012 && m2399(i3).contains(Integer.valueOf(i7))) {
                                        this.f1411 = m2401;
                                        break;
                                    }
                                    i3++;
                                }
                            } else if (i6 == 130) {
                                i3 = absoluteAdapterPosition + 1;
                                while (i3 < getItemCount()) {
                                    m24022 = m2402(i3);
                                    int m24013 = m2401(i3);
                                    if (m24022 < 0 || m24013 < 0) {
                                        break;
                                    }
                                    if (this.mOrientation == 1) {
                                        if (m24022 > i7) {
                                            if (m24013 != m24012 && !m2400(m2401(i3), i3).contains(Integer.valueOf(m24012))) {
                                            }
                                            this.f1412 = m24022;
                                            break;
                                        }
                                        continue;
                                    } else if (m24022 > i7 && m24013 == m24012) {
                                        intValue = m2402(i3);
                                        this.f1412 = intValue;
                                        break;
                                    }
                                    i3++;
                                }
                            }
                            i3 = -1;
                        } else {
                            i3 = absoluteAdapterPosition - 1;
                            while (i3 >= 0) {
                                m24022 = m2402(i3);
                                int m24014 = m2401(i3);
                                if (m24022 < 0 || m24014 < 0) {
                                    break;
                                }
                                if (this.mOrientation == 1) {
                                    if (m24022 < i7 && m2400(m2401(i3), i3).contains(Integer.valueOf(m24012))) {
                                        this.f1412 = m24022;
                                        break;
                                    }
                                } else if (m24022 < i7 && m24014 == m24012) {
                                    intValue = ((Integer) Collections.max(m2399(i3))).intValue();
                                    this.f1412 = intValue;
                                    break;
                                }
                                i3--;
                            }
                            i3 = -1;
                        }
                        if (i3 == -1 && (i4 = this.mOrientation) == 0) {
                            if (i6 == 17) {
                                if (m24023 >= 0 && i4 != 1) {
                                    TreeMap treeMap = new TreeMap(Collections.reverseOrder());
                                    int i9 = 0;
                                    loop2: while (true) {
                                        if (i9 >= getItemCount()) {
                                            for (Integer num : treeMap.keySet()) {
                                                int intValue2 = num.intValue();
                                                if (intValue2 < m24023) {
                                                    i3 = ((Integer) treeMap.get(num)).intValue();
                                                    this.f1412 = intValue2;
                                                    this.f1411 = m2401(i3);
                                                    break;
                                                }
                                            }
                                        } else {
                                            Iterator it = m2399(i9).iterator();
                                            while (it.hasNext()) {
                                                Integer num2 = (Integer) it.next();
                                                if (num2.intValue() < 0) {
                                                    break loop2;
                                                }
                                                treeMap.put(num2, Integer.valueOf(i9));
                                            }
                                            i9++;
                                        }
                                    }
                                }
                                i3 = -1;
                            } else if (i6 == 66) {
                                if (m24023 >= 0 && i4 != 1) {
                                    TreeMap treeMap2 = new TreeMap();
                                    int i10 = 0;
                                    loop5: while (true) {
                                        if (i10 >= getItemCount()) {
                                            for (Integer num3 : treeMap2.keySet()) {
                                                int intValue3 = num3.intValue();
                                                if (intValue3 > m24023) {
                                                    i3 = ((Integer) treeMap2.get(num3)).intValue();
                                                    this.f1412 = intValue3;
                                                    this.f1411 = 0;
                                                    break;
                                                }
                                            }
                                        } else {
                                            Iterator it2 = m2399(i10).iterator();
                                            while (it2.hasNext()) {
                                                Integer num4 = (Integer) it2.next();
                                                if (num4.intValue() < 0) {
                                                    break loop5;
                                                }
                                                if (!treeMap2.containsKey(num4)) {
                                                    treeMap2.put(num4, Integer.valueOf(i10));
                                                }
                                            }
                                            i10++;
                                        }
                                    }
                                }
                                i3 = -1;
                            }
                        }
                        if (i3 != -1) {
                            scrollToPosition(i3);
                            this.f1414 = i3;
                            return true;
                        }
                    }
                }
            }
        } else {
            if (i2 != 16908343 || bundle == null) {
                return super.performAccessibilityAction(i2, bundle);
            }
            int i11 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
            int i12 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
            if (i11 != -1 && i12 != -1) {
                int itemCount = this.mRecyclerView.mAdapter.getItemCount();
                int i13 = 0;
                while (true) {
                    if (i13 >= itemCount) {
                        i13 = -1;
                        break;
                    }
                    RecyclerView recyclerView = this.mRecyclerView;
                    int m2396 = m2396(i13, recyclerView.mRecycler, recyclerView.mState);
                    RecyclerView recyclerView2 = this.mRecyclerView;
                    int m2403 = m2403(i13, recyclerView2.mRecycler, recyclerView2.mState);
                    if (this.mOrientation == 1) {
                        if (m2396 == i12 && m2403 == i11) {
                            break;
                        }
                        i13++;
                    } else {
                        if (m2396 == i11 && m2403 == i12) {
                            break;
                        }
                        i13++;
                    }
                }
                if (i13 > -1) {
                    scrollToPositionWithOffset(i13, 0);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r
    public final int scrollHorizontallyBy(int i2, s sVar, r32 r32Var) {
        m2408();
        m2406();
        return super.scrollHorizontallyBy(i2, sVar, r32Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r
    public final int scrollVerticallyBy(int i2, s sVar, r32 r32Var) {
        m2408();
        m2406();
        return super.scrollVerticallyBy(i2, sVar, r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public final void setMeasuredDimension(Rect rect, int i2, int i3) {
        int chooseSize;
        int chooseSize2;
        if (this.f1410 == null) {
            super.setMeasuredDimension(rect, i2, i3);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.mOrientation == 1) {
            chooseSize2 = r.chooseSize(i3, rect.height() + paddingBottom, getMinimumHeight());
            int[] iArr = this.f1410;
            chooseSize = r.chooseSize(i2, iArr[iArr.length - 1] + paddingRight, getMinimumWidth());
        } else {
            chooseSize = r.chooseSize(i2, rect.width() + paddingRight, getMinimumWidth());
            int[] iArr2 = this.f1410;
            chooseSize2 = r.chooseSize(i3, iArr2[iArr2.length - 1] + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(chooseSize, chooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void setStackFromEnd(boolean z) {
        if (z) {
            jw0.m6358("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.setStackFromEnd(false);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.r
    public final boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f1407;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int m2396(int i2, s sVar, r32 r32Var) {
        boolean z = r32Var.f12701;
        yy yyVar = this.f1406;
        if (z) {
            int i3 = this.f1405.get(i2, -1);
            if (i3 != -1) {
                return i3;
            }
            i2 = sVar.m2543(i2);
            if (i2 == -1) {
                return 0;
            }
        }
        int i4 = this.f1408;
        yyVar.getClass();
        return i2 % i4;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final int m2397(int i2, s sVar, r32 r32Var) {
        boolean z = r32Var.f12701;
        yy yyVar = this.f1406;
        if (z) {
            int i3 = this.f1404.get(i2, -1);
            if (i3 != -1) {
                return i3;
            }
            if (sVar.m2543(i2) == -1) {
                return 1;
            }
        }
        yyVar.getClass();
        return 1;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m2398(View view, int i2, boolean z) {
        int i3;
        int i4;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.mDecorInsets;
        int i5 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i6 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int m2404 = m2404(layoutParams.f1415, layoutParams.f1416);
        if (this.mOrientation == 1) {
            i4 = r.getChildMeasureSpec(m2404, i2, i6, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            i3 = r.getChildMeasureSpec(this.mOrientationHelper.mo2505(), getHeightMode(), i5, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            int childMeasureSpec = r.getChildMeasureSpec(m2404, i2, i5, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            int childMeasureSpec2 = r.getChildMeasureSpec(this.mOrientationHelper.mo2505(), getWidthMode(), i6, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
            i3 = childMeasureSpec;
            i4 = childMeasureSpec2;
        }
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z ? shouldReMeasureChild(view, i4, i3, layoutParams2) : shouldMeasureChild(view, i4, i3, layoutParams2)) {
            view.measure(i4, i3);
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final HashSet m2399(int i2) {
        return m2400(m2402(i2), i2);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final HashSet m2400(int i2, int i3) {
        HashSet hashSet = new HashSet();
        RecyclerView recyclerView = this.mRecyclerView;
        int m2397 = m2397(i3, recyclerView.mRecycler, recyclerView.mState);
        for (int i4 = i2; i4 < i2 + m2397; i4++) {
            hashSet.add(Integer.valueOf(i4));
        }
        return hashSet;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int m2401(int i2) {
        int i3 = this.mOrientation;
        RecyclerView recyclerView = this.mRecyclerView;
        return i3 == 0 ? m2403(i2, recyclerView.mRecycler, recyclerView.mState) : m2396(i2, recyclerView.mRecycler, recyclerView.mState);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int m2402(int i2) {
        int i3 = this.mOrientation;
        RecyclerView recyclerView = this.mRecyclerView;
        return i3 == 1 ? m2403(i2, recyclerView.mRecycler, recyclerView.mState) : m2396(i2, recyclerView.mRecycler, recyclerView.mState);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int m2403(int i2, s sVar, r32 r32Var) {
        boolean z = r32Var.f12701;
        yy yyVar = this.f1406;
        if (z && (i2 = sVar.m2543(i2)) == -1) {
            return 0;
        }
        int i3 = this.f1408;
        yyVar.getClass();
        return yy.m10235(i2, i3);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int m2404(int i2, int i3) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f1410;
            return iArr[i3 + i2] - iArr[i2];
        }
        int[] iArr2 = this.f1410;
        int i4 = this.f1408 - i2;
        return iArr2[i4] - iArr2[i4 - i3];
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2405(int i2) {
        int i3;
        int length;
        int[] iArr = this.f1410;
        int i4 = this.f1408;
        if (iArr == null || (length = iArr.length) != i4 + 1 || iArr[length - 1] != i2) {
            iArr = new int[i4 + 1];
        }
        int i5 = 0;
        iArr[0] = 0;
        int i6 = i2 / i4;
        int i7 = i2 % i4;
        int i8 = 0;
        for (int i9 = 1; i9 <= i4; i9++) {
            i5 += i7;
            if (i5 <= 0 || i4 - i5 >= i7) {
                i3 = i6;
            } else {
                i3 = i6 + 1;
                i5 -= i4;
            }
            i8 += i3;
            iArr[i9] = i8;
        }
        this.f1410 = iArr;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m2406() {
        View[] viewArr = this.f1409;
        if (viewArr == null || viewArr.length != this.f1408) {
            this.f1409 = new View[this.f1408];
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m2407(int i2) {
        if (i2 != this.f1408) {
            this.f1407 = true;
            if (i2 < 1) {
                jk.m6316(f30.m5276(i2, "Span count should be at least 1. Provided "));
                return;
            }
            this.f1408 = i2;
            this.f1406.m10264();
            requestLayout();
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m2408() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        m2405(height - paddingTop);
    }
}
