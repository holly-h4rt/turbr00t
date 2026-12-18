package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import i.e1;
import i.f1;
import i.g32;
import i.h32;
import i.hh2;
import i.jk;
import i.q32;
import i.q71;
import i.r32;
import i.vs1;
import i.ws1;
import i.y21;
import i.zh1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends r implements q32 {
    public boolean O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f1421;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f1422;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final q71 f1423;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f1424;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final c0[] f1425;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ws1 f1426;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ws1 f1427;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final boolean f1428;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int[] f1429;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final Rect f1430;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final hh2 f1431;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final zh1 f1432;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final BitSet f1435;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f1436;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public SavedState f1437;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final a0 f1438;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final int f1439;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f1440;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f1441 = false;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f1433 = -1;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f1434 = Integer.MIN_VALUE;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public c0 f1442;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();

        /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
        public int f1447;

        /* renamed from: ۦۖۖ, reason: contains not printable characters */
        public int[] f1448;

        /* renamed from: ۦۖۗ, reason: contains not printable characters */
        public ArrayList f1449;

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f1450;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int f1451;

        /* renamed from: ۦۖۜ, reason: contains not printable characters */
        public int[] f1452;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public int f1453;

        /* renamed from: ۦۗۤ, reason: contains not printable characters */
        public boolean f1454;

        /* renamed from: ۦۗ۫, reason: contains not printable characters */
        public boolean f1455;

        /* renamed from: ۦۗ۬, reason: contains not printable characters */
        public boolean f1456;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f1450);
            parcel.writeInt(this.f1451);
            parcel.writeInt(this.f1453);
            if (this.f1453 > 0) {
                parcel.writeIntArray(this.f1452);
            }
            parcel.writeInt(this.f1447);
            if (this.f1447 > 0) {
                parcel.writeIntArray(this.f1448);
            }
            parcel.writeInt(this.f1455 ? 1 : 0);
            parcel.writeInt(this.f1456 ? 1 : 0);
            parcel.writeInt(this.f1454 ? 1 : 0);
            parcel.writeList(this.f1449);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, androidx.recyclerview.widget.a0] */
    /* JADX WARN: Type inference failed for: r7v3, types: [i.q71, java.lang.Object] */
    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.f1424 = -1;
        this.f1440 = false;
        ?? obj = new Object();
        this.f1438 = obj;
        this.f1439 = 2;
        this.f1430 = new Rect();
        this.f1431 = new hh2(this);
        this.f1428 = true;
        this.f1432 = new zh1(this, 19);
        h32 properties = r.getProperties(context, attributeSet, i2, i3);
        int i4 = properties.f6448;
        if (i4 != 0 && i4 != 1) {
            jk.m6316("invalid orientation.");
            throw null;
        }
        assertNotInLayoutOrScroll(null);
        if (i4 != this.f1421) {
            this.f1421 = i4;
            ws1 ws1Var = this.f1427;
            this.f1427 = this.f1426;
            this.f1426 = ws1Var;
            requestLayout();
        }
        int i5 = properties.f6447;
        assertNotInLayoutOrScroll(null);
        if (i5 != -1) {
            obj.m2471();
            requestLayout();
            this.f1424 = i5;
            this.f1435 = new BitSet(i5);
            this.f1425 = new c0[i5];
            for (int i6 = 0; i6 < this.f1424; i6++) {
                this.f1425[i6] = new c0(this, i6);
            }
            requestLayout();
        }
        boolean z = properties.f6449;
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.f1437;
        if (savedState != null && savedState.f1455 != z) {
            savedState.f1455 = z;
        }
        this.f1440 = z;
        requestLayout();
        ?? obj2 = new Object();
        obj2.f12073 = true;
        obj2.f12067 = 0;
        obj2.f12070 = 0;
        this.f1423 = obj2;
        this.f1427 = ws1.m9837(this, this.f1421);
        this.f1426 = ws1.m9837(this, 1 - this.f1421);
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static int m2432(int i2, int i3, int i4) {
        if (i3 == 0 && i4 == 0) {
            return i2;
        }
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - i3) - i4), mode) : i2;
    }

    @Override // androidx.recyclerview.widget.r
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.f1437 == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean canScrollHorizontally() {
        return this.f1421 == 0;
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean canScrollVertically() {
        return this.f1421 == 1;
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.r
    public final void collectAdjacentPrefetchPositions(int i2, int i3, r32 r32Var, g32 g32Var) {
        q71 q71Var;
        int m2488;
        if (this.f1421 != 0) {
            i2 = i3;
        }
        if (getChildCount() == 0 || i2 == 0) {
            return;
        }
        m2435(i2, r32Var);
        int[] iArr = this.f1429;
        int i4 = this.f1424;
        if (iArr == null || iArr.length < i4) {
            this.f1429 = new int[i4];
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            q71Var = this.f1423;
            if (i5 >= i4) {
                break;
            }
            int i7 = q71Var.f12068;
            c0[] c0VarArr = this.f1425;
            if (i7 == -1) {
                int i8 = q71Var.f12067;
                m2488 = i8 - c0VarArr[i5].m2491(i8);
            } else {
                m2488 = c0VarArr[i5].m2488(q71Var.f12070) - q71Var.f12070;
            }
            if (m2488 >= 0) {
                this.f1429[i6] = m2488;
                i6++;
            }
            i5++;
        }
        Arrays.sort(this.f1429, 0, i6);
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = q71Var.f12074;
            if (i10 < 0 || i10 >= r32Var.m8759()) {
                return;
            }
            ((c) g32Var).m2486(q71Var.f12074, this.f1429[i9]);
            q71Var.f12074 += q71Var.f12068;
        }
    }

    @Override // androidx.recyclerview.widget.r
    public final int computeHorizontalScrollExtent(r32 r32Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.f1428;
        return y21.m9999(r32Var, this.f1427, m2447(z), m2443(z), this, this.f1428);
    }

    @Override // androidx.recyclerview.widget.r
    public final int computeHorizontalScrollOffset(r32 r32Var) {
        return m2444(r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public final int computeHorizontalScrollRange(r32 r32Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.f1428;
        return y21.m9998(r32Var, this.f1427, m2447(z), m2443(z), this, this.f1428);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0017, code lost:
    
        if ((r3 < m2446()) != r2.f1441) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0009, code lost:
    
        if (r2.f1441 != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        r1 = -1;
     */
    @Override // i.q32
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PointF computeScrollVectorForPosition(int i2) {
        int i3 = 1;
        if (getChildCount() == 0) {
        }
        PointF pointF = new PointF();
        if (i3 == 0) {
            return null;
        }
        if (this.f1421 == 0) {
            pointF.x = i3;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i3;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.r
    public final int computeVerticalScrollExtent(r32 r32Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.f1428;
        return y21.m9999(r32Var, this.f1427, m2447(z), m2443(z), this, this.f1428);
    }

    @Override // androidx.recyclerview.widget.r
    public final int computeVerticalScrollOffset(r32 r32Var) {
        return m2444(r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public final int computeVerticalScrollRange(r32 r32Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.f1428;
        return y21.m9998(r32Var, this.f1427, m2447(z), m2443(z), this, this.f1428);
    }

    @Override // androidx.recyclerview.widget.r
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.f1421 == 0 ? new RecyclerView.LayoutParams(-2, -1) : new RecyclerView.LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.r
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.r
    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new RecyclerView.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new RecyclerView.LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.r
    public final int getColumnCountForAccessibility(s sVar, r32 r32Var) {
        if (this.f1421 == 1) {
            return Math.min(this.f1424, r32Var.m8759());
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.r
    public final int getRowCountForAccessibility(s sVar, r32 r32Var) {
        if (this.f1421 == 0) {
            return Math.min(this.f1424, r32Var.m8759());
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean isAutoMeasureEnabled() {
        return this.f1439 != 0;
    }

    public final boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean isLayoutReversed() {
        return this.f1440;
    }

    @Override // androidx.recyclerview.widget.r
    public final void offsetChildrenHorizontal(int i2) {
        super.offsetChildrenHorizontal(i2);
        for (int i3 = 0; i3 < this.f1424; i3++) {
            c0 c0Var = this.f1425[i3];
            int i4 = c0Var.f1477;
            if (i4 != Integer.MIN_VALUE) {
                c0Var.f1477 = i4 + i2;
            }
            int i5 = c0Var.f1479;
            if (i5 != Integer.MIN_VALUE) {
                c0Var.f1479 = i5 + i2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.r
    public final void offsetChildrenVertical(int i2) {
        super.offsetChildrenVertical(i2);
        for (int i3 = 0; i3 < this.f1424; i3++) {
            c0 c0Var = this.f1425[i3];
            int i4 = c0Var.f1477;
            if (i4 != Integer.MIN_VALUE) {
                c0Var.f1477 = i4 + i2;
            }
            int i5 = c0Var.f1479;
            if (i5 != Integer.MIN_VALUE) {
                c0Var.f1479 = i5 + i2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.r
    public final void onAdapterChanged(m mVar, m mVar2) {
        this.f1438.m2471();
        for (int i2 = 0; i2 < this.f1424; i2++) {
            this.f1425[i2].m2492();
        }
    }

    @Override // androidx.recyclerview.widget.r
    public final void onDetachedFromWindow(RecyclerView recyclerView, s sVar) {
        onDetachedFromWindow(recyclerView);
        removeCallbacks(this.f1432);
        for (int i2 = 0; i2 < this.f1424; i2++) {
            this.f1425[i2].m2492();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0031, code lost:
    
        if (r0 == 1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0034, code lost:
    
        if (r0 != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x003e, code lost:
    
        if (isLayoutRTL() != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0047, code lost:
    
        if (isLayoutRTL() != false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010b A[ADDED_TO_REGION, LOOP:2: B:76:0x010b->B:84:0x0126, LOOP_START, PHI: r6
      0x010b: PHI (r6v8 int) = (r6v7 int), (r6v9 int) binds: [B:56:0x00e8, B:84:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c9  */
    @Override // androidx.recyclerview.widget.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onFocusSearchFailed(View view, int i2, s sVar, r32 r32Var) {
        View findContainingItemView;
        int i3;
        View m2490;
        View findViewByPosition;
        View findViewByPosition2;
        if (getChildCount() == 0 || (findContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        m2450();
        int i4 = this.f1421;
        if (i2 == 1) {
            if (i4 != 1) {
            }
            i3 = -1;
        } else if (i2 == 2) {
            if (i4 != 1) {
            }
            i3 = 1;
        } else if (i2 != 17) {
            if (i2 != 33) {
                if (i2 == 66) {
                }
            }
            i3 = Integer.MIN_VALUE;
        }
        if (i3 == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) findContainingItemView.getLayoutParams();
        layoutParams.getClass();
        c0 c0Var = layoutParams.f1442;
        int m2438 = i3 == 1 ? m2438() : m2446();
        m2453(m2438, r32Var);
        m2451(i3);
        q71 q71Var = this.f1423;
        q71Var.f12074 = q71Var.f12068 + m2438;
        q71Var.f12072 = (int) (this.f1427.mo2505() * 0.33333334f);
        q71Var.f12071 = true;
        q71Var.f12073 = false;
        m2442(sVar, q71Var, r32Var);
        this.f1436 = this.f1441;
        View m24902 = c0Var.m2490(m2438, i3);
        if (m24902 != null && m24902 != findContainingItemView) {
            return m24902;
        }
        boolean m2434 = m2434(i3);
        c0[] c0VarArr = this.f1425;
        int i5 = this.f1424;
        if (!m2434) {
            for (int i6 = 0; i6 < i5; i6++) {
                m2490 = c0VarArr[i6].m2490(m2438, i3);
                if (m2490 != null && m2490 != findContainingItemView) {
                    return m2490;
                }
            }
            if ((this.f1440 ^ true) != (i3 != -1)) {
            }
            findViewByPosition = findViewByPosition(!r11 ? c0Var.m2494() : c0Var.m2489());
            if (findViewByPosition == null) {
            }
            if (m2434(i3)) {
            }
            return findViewByPosition2;
        }
        for (int i7 = i5 - 1; i7 >= 0; i7--) {
            m2490 = c0VarArr[i7].m2490(m2438, i3);
            if (m2490 != null && m2490 != findContainingItemView) {
                return m2490;
            }
        }
        boolean z = (this.f1440 ^ true) != (i3 != -1);
        findViewByPosition = findViewByPosition(!z ? c0Var.m2494() : c0Var.m2489());
        if (findViewByPosition == null && findViewByPosition != findContainingItemView) {
            return findViewByPosition;
        }
        if (m2434(i3)) {
            for (int i8 = 0; i8 < i5; i8++) {
                findViewByPosition2 = findViewByPosition(z ? c0VarArr[i8].m2494() : c0VarArr[i8].m2489());
                if (findViewByPosition2 == null || findViewByPosition2 == findContainingItemView) {
                }
            }
            return null;
        }
        for (int i9 = i5 - 1; i9 >= 0; i9--) {
            if (i9 != c0Var.f1474) {
                findViewByPosition2 = findViewByPosition(z ? c0VarArr[i9].m2494() : c0VarArr[i9].m2489());
                if (findViewByPosition2 != null && findViewByPosition2 != findContainingItemView) {
                }
            }
        }
        return null;
        return findViewByPosition2;
    }

    @Override // androidx.recyclerview.widget.r
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View m2447 = m2447(false);
            View m2443 = m2443(false);
            if (m2447 == null || m2443 == null) {
                return;
            }
            int position = getPosition(m2447);
            int position2 = getPosition(m2443);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.r
    public final void onInitializeAccessibilityNodeInfo(s sVar, r32 r32Var, f1 f1Var) {
        super.onInitializeAccessibilityNodeInfo(sVar, r32Var, f1Var);
        f1Var.m5232("androidx.recyclerview.widget.StaggeredGridLayoutManager");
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
        c0 c0Var = ((LayoutParams) layoutParams).f1442;
        if (this.f1421 == 0) {
            i4 = c0Var != null ? c0Var.f1474 : -1;
            i5 = 1;
            i2 = -1;
            i3 = -1;
        } else {
            i2 = c0Var != null ? c0Var.f1474 : -1;
            i3 = 1;
            i4 = -1;
            i5 = -1;
        }
        f1Var.m5233(e1.m5016(i4, i5, i2, i3, false, false));
    }

    @Override // androidx.recyclerview.widget.r
    public final void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        m2437(i2, i3, 1);
    }

    @Override // androidx.recyclerview.widget.r
    public final void onItemsChanged(RecyclerView recyclerView) {
        this.f1438.m2471();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.r
    public final void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        m2437(i2, i3, 8);
    }

    @Override // androidx.recyclerview.widget.r
    public final void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        m2437(i2, i3, 2);
    }

    @Override // androidx.recyclerview.widget.r
    public final void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        m2437(i2, i3, 4);
    }

    @Override // androidx.recyclerview.widget.r
    public final void onLayoutChildren(s sVar, r32 r32Var) {
        m2433(sVar, r32Var, true);
    }

    @Override // androidx.recyclerview.widget.r
    public final void onLayoutCompleted(r32 r32Var) {
        this.f1433 = -1;
        this.f1434 = Integer.MIN_VALUE;
        this.f1437 = null;
        this.f1431.m5835();
    }

    @Override // androidx.recyclerview.widget.r
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f1437 = savedState;
            if (this.f1433 != -1) {
                savedState.f1450 = -1;
                savedState.f1451 = -1;
                savedState.f1452 = null;
                savedState.f1453 = 0;
                savedState.f1447 = 0;
                savedState.f1448 = null;
                savedState.f1449 = null;
            }
            requestLayout();
        }
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState, android.os.Parcelable, java.lang.Object] */
    @Override // androidx.recyclerview.widget.r
    public final Parcelable onSaveInstanceState() {
        int m2491;
        int mo2504;
        int[] iArr;
        SavedState savedState = this.f1437;
        if (savedState != null) {
            ?? obj = new Object();
            obj.f1453 = savedState.f1453;
            obj.f1450 = savedState.f1450;
            obj.f1451 = savedState.f1451;
            obj.f1452 = savedState.f1452;
            obj.f1447 = savedState.f1447;
            obj.f1448 = savedState.f1448;
            obj.f1455 = savedState.f1455;
            obj.f1456 = savedState.f1456;
            obj.f1454 = savedState.f1454;
            obj.f1449 = savedState.f1449;
            return obj;
        }
        SavedState savedState2 = new SavedState();
        savedState2.f1455 = this.f1440;
        savedState2.f1456 = this.f1436;
        savedState2.f1454 = this.O;
        a0 a0Var = this.f1438;
        if (a0Var == null || (iArr = a0Var.f1464) == null) {
            savedState2.f1447 = 0;
        } else {
            savedState2.f1448 = iArr;
            savedState2.f1447 = iArr.length;
            savedState2.f1449 = a0Var.f1463;
        }
        if (getChildCount() > 0) {
            savedState2.f1450 = this.f1436 ? m2438() : m2446();
            View m2443 = this.f1441 ? m2443(true) : m2447(true);
            savedState2.f1451 = m2443 != null ? getPosition(m2443) : -1;
            int i2 = this.f1424;
            savedState2.f1453 = i2;
            savedState2.f1452 = new int[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                boolean z = this.f1436;
                ws1 ws1Var = this.f1427;
                c0[] c0VarArr = this.f1425;
                if (z) {
                    m2491 = c0VarArr[i3].m2488(Integer.MIN_VALUE);
                    if (m2491 != Integer.MIN_VALUE) {
                        mo2504 = ws1Var.mo2513();
                        m2491 -= mo2504;
                        savedState2.f1452[i3] = m2491;
                    } else {
                        savedState2.f1452[i3] = m2491;
                    }
                } else {
                    m2491 = c0VarArr[i3].m2491(Integer.MIN_VALUE);
                    if (m2491 != Integer.MIN_VALUE) {
                        mo2504 = ws1Var.mo2504();
                        m2491 -= mo2504;
                        savedState2.f1452[i3] = m2491;
                    } else {
                        savedState2.f1452[i3] = m2491;
                    }
                }
            }
        } else {
            savedState2.f1450 = -1;
            savedState2.f1451 = -1;
            savedState2.f1453 = 0;
        }
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.r
    public final void onScrollStateChanged(int i2) {
        if (i2 == 0) {
            m2449();
        }
    }

    public final int scrollBy(int i2, s sVar, r32 r32Var) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        m2435(i2, r32Var);
        q71 q71Var = this.f1423;
        int m2442 = m2442(sVar, q71Var, r32Var);
        if (q71Var.f12072 >= m2442) {
            i2 = i2 < 0 ? -m2442 : m2442;
        }
        this.f1427.mo2506(-i2);
        this.f1436 = this.f1441;
        q71Var.f12072 = 0;
        m2455(sVar, q71Var);
        return i2;
    }

    @Override // androidx.recyclerview.widget.r
    public final int scrollHorizontallyBy(int i2, s sVar, r32 r32Var) {
        return scrollBy(i2, sVar, r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public final void scrollToPosition(int i2) {
        SavedState savedState = this.f1437;
        if (savedState != null && savedState.f1450 != i2) {
            savedState.f1452 = null;
            savedState.f1453 = 0;
            savedState.f1450 = -1;
            savedState.f1451 = -1;
        }
        this.f1433 = i2;
        this.f1434 = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.r
    public final int scrollVerticallyBy(int i2, s sVar, r32 r32Var) {
        return scrollBy(i2, sVar, r32Var);
    }

    @Override // androidx.recyclerview.widget.r
    public final void setMeasuredDimension(Rect rect, int i2, int i3) {
        int chooseSize;
        int chooseSize2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f1421 == 1) {
            chooseSize2 = r.chooseSize(i3, rect.height() + paddingBottom, getMinimumHeight());
            chooseSize = r.chooseSize(i2, (this.f1422 * this.f1424) + paddingRight, getMinimumWidth());
        } else {
            chooseSize = r.chooseSize(i2, rect.width() + paddingRight, getMinimumWidth());
            chooseSize2 = r.chooseSize(i3, (this.f1422 * this.f1424) + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(chooseSize, chooseSize2);
    }

    @Override // androidx.recyclerview.widget.r
    public final void smoothScrollToPosition(RecyclerView recyclerView, r32 r32Var, int i2) {
        h hVar = new h(recyclerView.getContext());
        hVar.setTargetPosition(i2);
        startSmoothScroll(hVar);
    }

    @Override // androidx.recyclerview.widget.r
    public final boolean supportsPredictiveItemAnimations() {
        return this.f1437 == null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0174, code lost:
    
        if ((r5 < m2446()) != r17.f1441) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0150, code lost:
    
        if (r7 < 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0166, code lost:
    
        if (r17.f1441 != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0176, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0178, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:262:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2433(s sVar, r32 r32Var, boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        SavedState savedState;
        int i4;
        int i5;
        boolean z4;
        int mo2513;
        boolean z5;
        int mo25132;
        int i6;
        int mo2504;
        int mo2508;
        boolean z6;
        SavedState savedState2 = this.f1437;
        hh2 hh2Var = this.f1431;
        if (!(savedState2 == null && this.f1433 == -1) && r32Var.m8759() == 0) {
            removeAndRecycleAllViews(sVar);
            hh2Var.m5835();
            return;
        }
        boolean z7 = hh2Var.f6651;
        StaggeredGridLayoutManager staggeredGridLayoutManager = hh2Var.f6654;
        boolean z8 = (z7 && this.f1433 == -1 && this.f1437 == null) ? false : true;
        c0[] c0VarArr = this.f1425;
        int i7 = this.f1424;
        a0 a0Var = this.f1438;
        if (z8) {
            hh2Var.m5835();
            SavedState savedState3 = this.f1437;
            ws1 ws1Var = this.f1427;
            if (savedState3 != null) {
                int i8 = savedState3.f1453;
                if (i8 > 0) {
                    if (i8 == i7) {
                        for (int i9 = 0; i9 < i7; i9++) {
                            c0VarArr[i9].m2492();
                            SavedState savedState4 = this.f1437;
                            int i10 = savedState4.f1452[i9];
                            if (i10 != Integer.MIN_VALUE) {
                                i10 += savedState4.f1456 ? ws1Var.mo2513() : ws1Var.mo2504();
                            }
                            c0 c0Var = c0VarArr[i9];
                            c0Var.f1477 = i10;
                            c0Var.f1479 = i10;
                        }
                    } else {
                        savedState3.f1452 = null;
                        savedState3.f1453 = 0;
                        savedState3.f1447 = 0;
                        savedState3.f1448 = null;
                        savedState3.f1449 = null;
                        savedState3.f1450 = savedState3.f1451;
                    }
                }
                SavedState savedState5 = this.f1437;
                this.O = savedState5.f1454;
                boolean z9 = savedState5.f1455;
                assertNotInLayoutOrScroll(null);
                SavedState savedState6 = this.f1437;
                if (savedState6 != null && savedState6.f1455 != z9) {
                    savedState6.f1455 = z9;
                }
                this.f1440 = z9;
                requestLayout();
                m2450();
                SavedState savedState7 = this.f1437;
                int i11 = savedState7.f1450;
                if (i11 != -1) {
                    this.f1433 = i11;
                    z6 = savedState7.f1456;
                } else {
                    z6 = this.f1441;
                }
                hh2Var.f6657 = z6;
                if (savedState7.f1447 > 1) {
                    a0Var.f1464 = savedState7.f1448;
                    a0Var.f1463 = savedState7.f1449;
                }
            } else {
                m2450();
                hh2Var.f6657 = this.f1441;
            }
            if (r32Var.f12701) {
                i4 = -1;
            } else {
                int i12 = this.f1433;
                i4 = -1;
                if (i12 != -1) {
                    if (i12 < 0 || i12 >= r32Var.m8759()) {
                        this.f1433 = -1;
                        this.f1434 = Integer.MIN_VALUE;
                    } else {
                        SavedState savedState8 = this.f1437;
                        if (savedState8 == null || savedState8.f1450 == -1 || savedState8.f1453 < 1) {
                            View findViewByPosition = findViewByPosition(this.f1433);
                            if (findViewByPosition != null) {
                                hh2Var.f6656 = this.f1441 ? m2438() : m2446();
                                if (this.f1434 != Integer.MIN_VALUE) {
                                    if (hh2Var.f6657) {
                                        mo2504 = ws1Var.mo2513() - this.f1434;
                                        mo2508 = ws1Var.mo2515(findViewByPosition);
                                    } else {
                                        mo2504 = ws1Var.mo2504() + this.f1434;
                                        mo2508 = ws1Var.mo2508(findViewByPosition);
                                    }
                                    mo25132 = mo2504 - mo2508;
                                } else {
                                    if (ws1Var.mo2516(findViewByPosition) > ws1Var.mo2505()) {
                                        i6 = hh2Var.f6657 ? ws1Var.mo2513() : ws1Var.mo2504();
                                    } else {
                                        int mo25082 = ws1Var.mo2508(findViewByPosition) - ws1Var.mo2504();
                                        if (mo25082 < 0) {
                                            i6 = -mo25082;
                                        } else {
                                            mo25132 = ws1Var.mo2513() - ws1Var.mo2515(findViewByPosition);
                                        }
                                    }
                                    hh2Var.f6655 = i6;
                                }
                                hh2Var.f6655 = mo25132;
                            } else {
                                int i13 = this.f1433;
                                hh2Var.f6656 = i13;
                                int i14 = this.f1434;
                                if (i14 == Integer.MIN_VALUE) {
                                    if (getChildCount() == 0) {
                                    }
                                    hh2Var.f6657 = z5;
                                    ws1 ws1Var2 = staggeredGridLayoutManager.f1427;
                                    mo2513 = z5 ? ws1Var2.mo2513() : ws1Var2.mo2504();
                                } else {
                                    boolean z10 = hh2Var.f6657;
                                    ws1 ws1Var3 = staggeredGridLayoutManager.f1427;
                                    mo2513 = z10 ? ws1Var3.mo2513() - i14 : ws1Var3.mo2504() + i14;
                                }
                                hh2Var.f6655 = mo2513;
                                z4 = true;
                                hh2Var.f6653 = true;
                                hh2Var.f6651 = z4;
                            }
                        } else {
                            hh2Var.f6655 = Integer.MIN_VALUE;
                            hh2Var.f6656 = this.f1433;
                        }
                        z4 = true;
                        hh2Var.f6651 = z4;
                    }
                }
            }
            if (this.f1436) {
                int m8759 = r32Var.m8759();
                for (int childCount = getChildCount() + i4; childCount >= 0; childCount--) {
                    i5 = getPosition(getChildAt(childCount));
                    if (i5 >= 0 && i5 < m8759) {
                        break;
                    }
                }
                i5 = 0;
                hh2Var.f6656 = i5;
                hh2Var.f6655 = Integer.MIN_VALUE;
                z4 = true;
                hh2Var.f6651 = z4;
            } else {
                int m87592 = r32Var.m8759();
                int childCount2 = getChildCount();
                for (int i15 = 0; i15 < childCount2; i15++) {
                    int position = getPosition(getChildAt(i15));
                    if (position >= 0 && position < m87592) {
                        i5 = position;
                        break;
                    }
                }
                i5 = 0;
                hh2Var.f6656 = i5;
                hh2Var.f6655 = Integer.MIN_VALUE;
                z4 = true;
                hh2Var.f6651 = z4;
            }
        }
        if (this.f1437 == null && this.f1433 == -1 && !(hh2Var.f6657 == this.f1436 && isLayoutRTL() == this.O)) {
            a0Var.m2471();
            i2 = 1;
            hh2Var.f6653 = true;
        } else {
            i2 = 1;
        }
        if (getChildCount() > 0 && ((savedState = this.f1437) == null || savedState.f1453 < i2)) {
            if (hh2Var.f6653) {
                for (int i16 = 0; i16 < i7; i16++) {
                    c0VarArr[i16].m2492();
                    int i17 = hh2Var.f6655;
                    if (i17 != Integer.MIN_VALUE) {
                        c0 c0Var2 = c0VarArr[i16];
                        c0Var2.f1477 = i17;
                        c0Var2.f1479 = i17;
                    }
                }
            } else if (z8 || hh2Var.f6652 == null) {
                for (int i18 = 0; i18 < i7; i18++) {
                    c0 c0Var3 = c0VarArr[i18];
                    boolean z11 = this.f1441;
                    int i19 = hh2Var.f6655;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = c0Var3.f1475;
                    int m2488 = z11 ? c0Var3.m2488(Integer.MIN_VALUE) : c0Var3.m2491(Integer.MIN_VALUE);
                    c0Var3.m2492();
                    if (m2488 != Integer.MIN_VALUE) {
                        if (z11) {
                            if (m2488 < staggeredGridLayoutManager2.f1427.mo2513()) {
                            }
                            if (i19 != Integer.MIN_VALUE) {
                                m2488 += i19;
                            }
                            c0Var3.f1479 = m2488;
                            c0Var3.f1477 = m2488;
                        } else {
                            if (m2488 > staggeredGridLayoutManager2.f1427.mo2504()) {
                            }
                            if (i19 != Integer.MIN_VALUE) {
                            }
                            c0Var3.f1479 = m2488;
                            c0Var3.f1477 = m2488;
                        }
                    }
                }
                int length = c0VarArr.length;
                int[] iArr = hh2Var.f6652;
                if (iArr == null || iArr.length < length) {
                    hh2Var.f6652 = new int[staggeredGridLayoutManager.f1425.length];
                }
                for (int i20 = 0; i20 < length; i20++) {
                    hh2Var.f6652[i20] = c0VarArr[i20].m2491(Integer.MIN_VALUE);
                }
            } else {
                for (int i21 = 0; i21 < i7; i21++) {
                    c0 c0Var4 = c0VarArr[i21];
                    c0Var4.m2492();
                    int i22 = hh2Var.f6652[i21];
                    c0Var4.f1477 = i22;
                    c0Var4.f1479 = i22;
                }
            }
        }
        detachAndScrapAttachedViews(sVar);
        q71 q71Var = this.f1423;
        q71Var.f12073 = false;
        ws1 ws1Var4 = this.f1426;
        this.f1422 = ws1Var4.mo2505() / i7;
        ws1Var4.mo2511();
        m2453(hh2Var.f6656, r32Var);
        if (hh2Var.f6657) {
            m2451(-1);
            m2442(sVar, q71Var, r32Var);
            m2451(1);
            q71Var.f12074 = hh2Var.f6656 + q71Var.f12068;
        } else {
            m2451(1);
            m2442(sVar, q71Var, r32Var);
            m2451(-1);
            q71Var.f12074 = hh2Var.f6656 + q71Var.f12068;
        }
        m2442(sVar, q71Var, r32Var);
        if (ws1Var4.mo2511() != 1073741824) {
            int childCount3 = getChildCount();
            float f = 0.0f;
            for (int i23 = 0; i23 < childCount3; i23++) {
                View childAt = getChildAt(i23);
                float mo2516 = ws1Var4.mo2516(childAt);
                if (mo2516 >= f) {
                    ((LayoutParams) childAt.getLayoutParams()).getClass();
                    f = Math.max(f, mo2516);
                }
            }
            int i24 = this.f1422;
            int round = Math.round(f * i7);
            if (ws1Var4.mo2511() == Integer.MIN_VALUE) {
                round = Math.min(round, ws1Var4.mo2505());
            }
            this.f1422 = round / i7;
            ws1Var4.mo2511();
            if (this.f1422 != i24) {
                for (int i25 = 0; i25 < childCount3; i25++) {
                    View childAt2 = getChildAt(i25);
                    LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
                    layoutParams.getClass();
                    boolean isLayoutRTL = isLayoutRTL();
                    int i26 = this.f1421;
                    if (isLayoutRTL && i26 == 1) {
                        int i27 = -((i7 - 1) - layoutParams.f1442.f1474);
                        i3 = (this.f1422 * i27) - (i27 * i24);
                    } else {
                        int i28 = layoutParams.f1442.f1474;
                        i3 = (this.f1422 * i28) - (i28 * i24);
                        if (i26 != 1) {
                            childAt2.offsetTopAndBottom(i3);
                        }
                    }
                    childAt2.offsetLeftAndRight(i3);
                }
            }
        }
        if (getChildCount() > 0) {
            z2 = true;
            if (this.f1441) {
                m2448(sVar, r32Var, true);
                m2445(sVar, r32Var, false);
            } else {
                m2445(sVar, r32Var, true);
                m2448(sVar, r32Var, false);
            }
        } else {
            z2 = true;
        }
        if (z && !r32Var.f12701 && this.f1439 != 0 && getChildCount() > 0 && m2441() != null) {
            removeCallbacks(this.f1432);
            if (m2449()) {
                z3 = z2;
                if (r32Var.f12701) {
                    hh2Var.m5835();
                }
                this.f1436 = hh2Var.f6657;
                this.O = isLayoutRTL();
                if (z3) {
                    return;
                }
                hh2Var.m5835();
                m2433(sVar, r32Var, false);
                return;
            }
        }
        z3 = false;
        if (r32Var.f12701) {
        }
        this.f1436 = hh2Var.f6657;
        this.O = isLayoutRTL();
        if (z3) {
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean m2434(int i2) {
        if (this.f1421 == 0) {
            if ((i2 == -1) == this.f1441) {
                return false;
            }
        } else {
            if (((i2 == -1) == this.f1441) != isLayoutRTL()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m2435(int i2, r32 r32Var) {
        int m2446;
        int i3;
        if (i2 > 0) {
            m2446 = m2438();
            i3 = 1;
        } else {
            m2446 = m2446();
            i3 = -1;
        }
        q71 q71Var = this.f1423;
        q71Var.f12073 = true;
        m2453(m2446, r32Var);
        m2451(i3);
        q71Var.f12074 = m2446 + q71Var.f12068;
        q71Var.f12072 = Math.abs(i2);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int m2436(int i2) {
        int m2491 = this.f1425[0].m2491(i2);
        for (int i3 = 1; i3 < this.f1424; i3++) {
            int m24912 = this.f1425[i3].m2491(i2);
            if (m24912 < m2491) {
                m2491 = m24912;
            }
        }
        return m2491;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2437(int i2, int i3, int i4) {
        int i5;
        int i6;
        a0 a0Var;
        int[] iArr;
        ArrayList arrayList;
        int i7;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
        int m2438 = this.f1441 ? m2438() : m2446();
        if (i4 != 8) {
            i5 = i2 + i3;
        } else {
            if (i2 >= i3) {
                i5 = i2 + 1;
                i6 = i3;
                a0Var = this.f1438;
                iArr = a0Var.f1464;
                if (iArr != null && i6 < iArr.length) {
                    arrayList = a0Var.f1463;
                    if (arrayList != null) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size < 0) {
                                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                                break;
                            }
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) a0Var.f1463.get(size);
                            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1443 == i6) {
                                break;
                            } else {
                                size--;
                            }
                        }
                        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                            a0Var.f1463.remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                        }
                        int size2 = a0Var.f1463.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size2) {
                                i8 = -1;
                                break;
                            } else if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) a0Var.f1463.get(i8)).f1443 >= i6) {
                                break;
                            } else {
                                i8++;
                            }
                        }
                        if (i8 != -1) {
                            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) a0Var.f1463.get(i8);
                            a0Var.f1463.remove(i8);
                            i7 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.f1443;
                            int[] iArr2 = a0Var.f1464;
                            if (i7 == -1) {
                                Arrays.fill(iArr2, i6, iArr2.length, -1);
                                int length = a0Var.f1464.length;
                            } else {
                                Arrays.fill(a0Var.f1464, i6, Math.min(i7 + 1, iArr2.length), -1);
                            }
                        }
                    }
                    i7 = -1;
                    int[] iArr22 = a0Var.f1464;
                    if (i7 == -1) {
                    }
                }
                if (i4 != 1) {
                    a0Var.m2472(i2, i3);
                } else if (i4 == 2) {
                    a0Var.m2469(i2, i3);
                } else if (i4 == 8) {
                    a0Var.m2469(i2, 1);
                    a0Var.m2472(i3, 1);
                }
                if (i5 <= m2438) {
                    if (i6 <= (this.f1441 ? m2446() : m2438())) {
                        requestLayout();
                        return;
                    }
                    return;
                }
                return;
            }
            i5 = i3 + 1;
        }
        i6 = i2;
        a0Var = this.f1438;
        iArr = a0Var.f1464;
        if (iArr != null) {
            arrayList = a0Var.f1463;
            if (arrayList != null) {
            }
            i7 = -1;
            int[] iArr222 = a0Var.f1464;
            if (i7 == -1) {
            }
        }
        if (i4 != 1) {
        }
        if (i5 <= m2438) {
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int m2438() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int m2439(int i2) {
        int m2488 = this.f1425[0].m2488(i2);
        for (int i3 = 1; i3 < this.f1424; i3++) {
            int m24882 = this.f1425[i3].m2488(i2);
            if (m24882 > m2488) {
                m2488 = m24882;
            }
        }
        return m2488;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m2440(View view, int i2, int i3) {
        Rect rect = this.f1430;
        calculateItemDecorationsForChild(view, rect);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int m2432 = m2432(i2, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int m24322 = m2432(i3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect.bottom);
        if (shouldMeasureChild(view, m2432, m24322, layoutParams)) {
            view.measure(m2432, m24322);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x002a A[SYNTHETIC] */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View m2441() {
        Object obj;
        int childCount = getChildCount();
        int i2 = childCount - 1;
        int i3 = this.f1424;
        BitSet bitSet = new BitSet(i3);
        bitSet.set(0, i3, true);
        int i4 = (this.f1421 == 1 && isLayoutRTL()) ? 1 : -1;
        if (this.f1441) {
            childCount = -1;
        } else {
            i2 = 0;
        }
        int i5 = i2 < childCount ? 1 : -1;
        while (i2 != childCount) {
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            boolean z = bitSet.get(layoutParams.f1442.f1474);
            ws1 ws1Var = this.f1427;
            if (z) {
                c0 c0Var = layoutParams.f1442;
                if (this.f1441) {
                    int i6 = c0Var.f1479;
                    if (i6 == Integer.MIN_VALUE) {
                        c0Var.m2493();
                        i6 = c0Var.f1479;
                    }
                    if (i6 < ws1Var.mo2513()) {
                        obj = vs1.m9742(1, c0Var.f1478);
                        ((LayoutParams) ((View) obj).getLayoutParams()).getClass();
                        return childAt;
                    }
                    bitSet.clear(layoutParams.f1442.f1474);
                } else {
                    int i7 = c0Var.f1477;
                    ArrayList arrayList = c0Var.f1478;
                    if (i7 == Integer.MIN_VALUE) {
                        View view = (View) arrayList.get(0);
                        LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                        c0Var.f1477 = c0Var.f1475.f1427.mo2508(view);
                        layoutParams2.getClass();
                        i7 = c0Var.f1477;
                    }
                    if (i7 > ws1Var.mo2504()) {
                        obj = arrayList.get(0);
                        ((LayoutParams) ((View) obj).getLayoutParams()).getClass();
                        return childAt;
                    }
                    bitSet.clear(layoutParams.f1442.f1474);
                }
            }
            i2 += i5;
            if (i2 != childCount) {
                View childAt2 = getChildAt(i2);
                if (this.f1441) {
                    int mo2515 = ws1Var.mo2515(childAt);
                    int mo25152 = ws1Var.mo2515(childAt2);
                    if (mo2515 < mo25152) {
                        return childAt;
                    }
                    if (mo2515 == mo25152) {
                        if (((layoutParams.f1442.f1474 - ((LayoutParams) childAt2.getLayoutParams()).f1442.f1474) >>> 31) == (i4 >>> 31)) {
                            return childAt;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int mo2508 = ws1Var.mo2508(childAt);
                    int mo25082 = ws1Var.mo2508(childAt2);
                    if (mo2508 > mo25082) {
                        return childAt;
                    }
                    if (mo2508 == mo25082) {
                        if (((layoutParams.f1442.f1474 - ((LayoutParams) childAt2.getLayoutParams()).f1442.f1474) >>> 31) == (i4 >>> 31)) {
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01ce, code lost:
    
        if (r9.isItemChanged() == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a6, code lost:
    
        if (r9.isItemChanged() == false) goto L92;
     */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int, boolean] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m2442(s sVar, q71 q71Var, r32 r32Var) {
        int i2;
        int i3;
        c0[] c0VarArr;
        c0[] c0VarArr2;
        BitSet bitSet;
        int i4;
        c0 c0Var;
        ?? r3;
        int m2491;
        int mo2516;
        int i5;
        int i6;
        ws1 ws1Var;
        BitSet bitSet2;
        int i7;
        int i8;
        int i9;
        int i10;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        s sVar2 = sVar;
        BitSet bitSet3 = staggeredGridLayoutManager.f1435;
        int i11 = staggeredGridLayoutManager.f1424;
        int i12 = 0;
        bitSet3.set(0, i11, true);
        q71 q71Var2 = staggeredGridLayoutManager.f1423;
        if (q71Var2.f12069) {
            i2 = q71Var.f12066;
            i3 = i2 == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i2 = q71Var.f12066;
            i3 = i2 == 1 ? q71Var.f12070 + q71Var.f12072 : q71Var.f12067 - q71Var.f12072;
        }
        int i13 = 0;
        while (true) {
            c0VarArr = staggeredGridLayoutManager.f1425;
            if (i13 >= i11) {
                break;
            }
            if (!c0VarArr[i13].f1478.isEmpty()) {
                staggeredGridLayoutManager.m2454(c0VarArr[i13], i2, i3);
            }
            i13++;
        }
        boolean z = staggeredGridLayoutManager.f1441;
        ws1 ws1Var2 = staggeredGridLayoutManager.f1427;
        int mo2513 = z ? ws1Var2.mo2513() : ws1Var2.mo2504();
        boolean z2 = false;
        while (true) {
            int i14 = q71Var.f12074;
            if (i14 < 0 || i14 >= r32Var.m8759() || (!q71Var2.f12069 && bitSet3.isEmpty())) {
                break;
            }
            View m2535 = sVar2.m2535(q71Var.f12074);
            q71Var.f12074 += q71Var.f12068;
            LayoutParams layoutParams = (LayoutParams) m2535.getLayoutParams();
            int viewLayoutPosition = layoutParams.getViewLayoutPosition();
            a0 a0Var = staggeredGridLayoutManager.f1438;
            int[] iArr = a0Var.f1464;
            int i15 = (iArr == null || viewLayoutPosition >= iArr.length) ? -1 : iArr[viewLayoutPosition];
            if (i15 == -1) {
                if (staggeredGridLayoutManager.m2434(q71Var.f12066)) {
                    i9 = i11 - 1;
                    i8 = -1;
                    i10 = -1;
                } else {
                    i8 = i11;
                    i9 = 0;
                    i10 = 1;
                }
                c0VarArr2 = c0VarArr;
                c0 c0Var2 = null;
                i4 = i11;
                if (q71Var.f12066 == 1) {
                    int mo2504 = ws1Var2.mo2504();
                    int i16 = Integer.MAX_VALUE;
                    while (i9 != i8) {
                        int i17 = i9;
                        c0 c0Var3 = c0VarArr2[i17];
                        BitSet bitSet4 = bitSet3;
                        int m2488 = c0Var3.m2488(mo2504);
                        if (m2488 < i16) {
                            i16 = m2488;
                            c0Var2 = c0Var3;
                        }
                        i9 = i17 + i10;
                        bitSet3 = bitSet4;
                    }
                    bitSet = bitSet3;
                } else {
                    bitSet = bitSet3;
                    int mo25132 = ws1Var2.mo2513();
                    int i18 = Integer.MIN_VALUE;
                    while (i9 != i8) {
                        c0 c0Var4 = c0VarArr2[i9];
                        int i19 = i9;
                        int m24912 = c0Var4.m2491(mo25132);
                        if (m24912 > i18) {
                            c0Var2 = c0Var4;
                            i18 = m24912;
                        }
                        i9 = i19 + i10;
                    }
                }
                c0Var = c0Var2;
                a0Var.m2470(viewLayoutPosition);
                a0Var.f1464[viewLayoutPosition] = c0Var.f1474;
            } else {
                c0VarArr2 = c0VarArr;
                bitSet = bitSet3;
                i4 = i11;
                c0Var = c0VarArr2[i15];
            }
            c0 c0Var5 = c0Var;
            layoutParams.f1442 = c0Var5;
            if (q71Var.f12066 == 1) {
                staggeredGridLayoutManager.addView(m2535);
                r3 = 0;
            } else {
                r3 = 0;
                staggeredGridLayoutManager.addView(m2535, 0);
            }
            int i20 = staggeredGridLayoutManager.f1421;
            if (i20 == 1) {
                staggeredGridLayoutManager.m2440(m2535, r.getChildMeasureSpec(staggeredGridLayoutManager.f1422, staggeredGridLayoutManager.getWidthMode(), r3, ((ViewGroup.MarginLayoutParams) layoutParams).width, r3), r.getChildMeasureSpec(staggeredGridLayoutManager.getHeight(), staggeredGridLayoutManager.getHeightMode(), staggeredGridLayoutManager.getPaddingBottom() + staggeredGridLayoutManager.getPaddingTop(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true));
            } else {
                staggeredGridLayoutManager.m2440(m2535, r.getChildMeasureSpec(staggeredGridLayoutManager.getWidth(), staggeredGridLayoutManager.getWidthMode(), staggeredGridLayoutManager.getPaddingRight() + staggeredGridLayoutManager.getPaddingLeft(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), r.getChildMeasureSpec(staggeredGridLayoutManager.f1422, staggeredGridLayoutManager.getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false));
            }
            if (q71Var.f12066 == 1) {
                mo2516 = c0Var5.m2488(mo2513);
                m2491 = ws1Var2.mo2516(m2535) + mo2516;
            } else {
                m2491 = c0Var5.m2491(mo2513);
                mo2516 = m2491 - ws1Var2.mo2516(m2535);
            }
            int i21 = q71Var.f12066;
            c0 c0Var6 = layoutParams.f1442;
            c0Var6.getClass();
            if (i21 == 1) {
                LayoutParams layoutParams2 = (LayoutParams) m2535.getLayoutParams();
                layoutParams2.f1442 = c0Var6;
                ArrayList arrayList = c0Var6.f1478;
                arrayList.add(m2535);
                c0Var6.f1479 = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    c0Var6.f1477 = Integer.MIN_VALUE;
                }
                if (!layoutParams2.isItemRemoved()) {
                }
                c0Var6.f1476 = c0Var6.f1475.f1427.mo2516(m2535) + c0Var6.f1476;
            } else {
                LayoutParams layoutParams3 = (LayoutParams) m2535.getLayoutParams();
                layoutParams3.f1442 = c0Var6;
                ArrayList arrayList2 = c0Var6.f1478;
                arrayList2.add(0, m2535);
                c0Var6.f1477 = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    c0Var6.f1479 = Integer.MIN_VALUE;
                }
                if (!layoutParams3.isItemRemoved()) {
                }
                c0Var6.f1476 = c0Var6.f1475.f1427.mo2516(m2535) + c0Var6.f1476;
            }
            boolean isLayoutRTL = staggeredGridLayoutManager.isLayoutRTL();
            ws1 ws1Var3 = staggeredGridLayoutManager.f1426;
            if (isLayoutRTL && i20 == 1) {
                i6 = ws1Var3.mo2513() - (((i4 - 1) - c0Var5.f1474) * staggeredGridLayoutManager.f1422);
                i5 = i6 - ws1Var3.mo2516(m2535);
            } else {
                int mo25042 = (c0Var5.f1474 * staggeredGridLayoutManager.f1422) + ws1Var3.mo2504();
                int mo25162 = ws1Var3.mo2516(m2535) + mo25042;
                i5 = mo25042;
                i6 = mo25162;
            }
            int i22 = i5;
            int i23 = mo2513;
            if (i20 == 1) {
                int i24 = i6;
                int i25 = m2491;
                ws1Var = ws1Var2;
                staggeredGridLayoutManager.layoutDecoratedWithMargins(m2535, i22, mo2516, i24, i25);
                staggeredGridLayoutManager = this;
            } else {
                int i26 = m2491;
                ws1Var = ws1Var2;
                staggeredGridLayoutManager.layoutDecoratedWithMargins(m2535, mo2516, i22, i26, i6);
            }
            staggeredGridLayoutManager.m2454(c0Var5, q71Var2.f12066, i3);
            staggeredGridLayoutManager.m2455(sVar, q71Var2);
            if (q71Var2.f12071 && m2535.hasFocusable()) {
                bitSet2 = bitSet;
                i7 = 0;
                bitSet2.set(c0Var5.f1474, false);
            } else {
                bitSet2 = bitSet;
                i7 = 0;
            }
            ws1 ws1Var4 = ws1Var;
            sVar2 = sVar;
            ws1Var2 = ws1Var4;
            bitSet3 = bitSet2;
            i12 = i7;
            mo2513 = i23;
            z2 = true;
            c0VarArr = c0VarArr2;
            i11 = i4;
        }
        s sVar3 = sVar2;
        ws1 ws1Var5 = ws1Var2;
        int i27 = i12;
        if (!z2) {
            staggeredGridLayoutManager.m2455(sVar3, q71Var2);
        }
        int mo25043 = q71Var2.f12066 == -1 ? ws1Var5.mo2504() - staggeredGridLayoutManager.m2436(ws1Var5.mo2504()) : staggeredGridLayoutManager.m2439(ws1Var5.mo2513()) - ws1Var5.mo2513();
        return mo25043 > 0 ? Math.min(q71Var.f12072, mo25043) : i27;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final View m2443(boolean z) {
        ws1 ws1Var = this.f1427;
        int mo2504 = ws1Var.mo2504();
        int mo2513 = ws1Var.mo2513();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int mo2508 = ws1Var.mo2508(childAt);
            int mo2515 = ws1Var.mo2515(childAt);
            if (mo2515 > mo2504 && mo2508 < mo2513) {
                if (mo2515 <= mo2513 || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m2444(r32 r32Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.f1428;
        return y21.m9997(r32Var, this.f1427, m2447(z), m2443(z), this, this.f1428, this.f1441);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m2445(s sVar, r32 r32Var, boolean z) {
        int mo2504;
        int m2436 = m2436(Integer.MAX_VALUE);
        if (m2436 == Integer.MAX_VALUE || (mo2504 = m2436 - this.f1427.mo2504()) <= 0) {
            return;
        }
        int scrollBy = mo2504 - scrollBy(mo2504, sVar, r32Var);
        if (!z || scrollBy <= 0) {
            return;
        }
        this.f1427.mo2506(-scrollBy);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int m2446() {
        if (getChildCount() != 0) {
            return getPosition(getChildAt(0));
        }
        return 0;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final View m2447(boolean z) {
        ws1 ws1Var = this.f1427;
        int mo2504 = ws1Var.mo2504();
        int mo2513 = ws1Var.mo2513();
        int childCount = getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int mo2508 = ws1Var.mo2508(childAt);
            if (ws1Var.mo2515(childAt) > mo2504 && mo2508 < mo2513) {
                if (mo2508 >= mo2504 || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m2448(s sVar, r32 r32Var, boolean z) {
        int mo2513;
        int m2439 = m2439(Integer.MIN_VALUE);
        if (m2439 == Integer.MIN_VALUE || (mo2513 = this.f1427.mo2513() - m2439) <= 0) {
            return;
        }
        int i2 = mo2513 - (-scrollBy(-mo2513, sVar, r32Var));
        if (!z || i2 <= 0) {
            return;
        }
        this.f1427.mo2506(i2);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m2449() {
        int m2446;
        if (getChildCount() == 0 || this.f1439 == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f1441) {
            m2446 = m2438();
            m2446();
        } else {
            m2446 = m2446();
            m2438();
        }
        if (m2446 != 0 || m2441() == null) {
            return false;
        }
        this.f1438.m2471();
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final void m2450() {
        this.f1441 = (this.f1421 == 1 || !isLayoutRTL()) ? this.f1440 : !this.f1440;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m2451(int i2) {
        q71 q71Var = this.f1423;
        q71Var.f12066 = i2;
        q71Var.f12068 = this.f1441 != (i2 == -1) ? -1 : 1;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final void m2452(s sVar, int i2) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            ws1 ws1Var = this.f1427;
            if (ws1Var.mo2515(childAt) > i2 || ws1Var.mo2503(childAt) > i2) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.getClass();
            if (layoutParams.f1442.f1478.size() == 1) {
                return;
            }
            c0 c0Var = layoutParams.f1442;
            ArrayList arrayList = c0Var.f1478;
            View view = (View) arrayList.remove(0);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.f1442 = null;
            if (arrayList.size() == 0) {
                c0Var.f1479 = Integer.MIN_VALUE;
            }
            if (layoutParams2.isItemRemoved() || layoutParams2.isItemChanged()) {
                c0Var.f1476 -= c0Var.f1475.f1427.mo2516(view);
            }
            c0Var.f1477 = Integer.MIN_VALUE;
            removeAndRecycleView(childAt, sVar);
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void m2453(int i2, r32 r32Var) {
        int i3;
        int i4;
        int i5;
        q71 q71Var = this.f1423;
        boolean z = false;
        q71Var.f12072 = 0;
        q71Var.f12074 = i2;
        if (!isSmoothScrolling() || (i5 = r32Var.f12704) == -1) {
            i3 = 0;
            i4 = 0;
        } else {
            boolean z2 = this.f1441;
            boolean z3 = i5 < i2;
            ws1 ws1Var = this.f1427;
            if (z2 == z3) {
                i3 = ws1Var.mo2505();
                i4 = 0;
            } else {
                i4 = ws1Var.mo2505();
                i3 = 0;
            }
        }
        boolean clipToPadding = getClipToPadding();
        ws1 ws1Var2 = this.f1427;
        if (clipToPadding) {
            q71Var.f12067 = ws1Var2.mo2504() - i4;
            q71Var.f12070 = this.f1427.mo2513() + i3;
        } else {
            q71Var.f12070 = ws1Var2.mo2509() + i3;
            q71Var.f12067 = -i4;
        }
        q71Var.f12071 = false;
        q71Var.f12073 = true;
        if (this.f1427.mo2511() == 0 && this.f1427.mo2509() == 0) {
            z = true;
        }
        q71Var.f12069 = z;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final void m2454(c0 c0Var, int i2, int i3) {
        int i4 = c0Var.f1476;
        int i5 = c0Var.f1474;
        BitSet bitSet = this.f1435;
        if (i2 == -1) {
            int i6 = c0Var.f1477;
            if (i6 == Integer.MIN_VALUE) {
                View view = (View) c0Var.f1478.get(0);
                LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                c0Var.f1477 = c0Var.f1475.f1427.mo2508(view);
                layoutParams.getClass();
                i6 = c0Var.f1477;
            }
            if (i6 + i4 > i3) {
                return;
            }
        } else {
            int i7 = c0Var.f1479;
            if (i7 == Integer.MIN_VALUE) {
                c0Var.m2493();
                i7 = c0Var.f1479;
            }
            if (i7 - i4 < i3) {
                return;
            }
        }
        bitSet.set(i5, false);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m2455(s sVar, q71 q71Var) {
        if (!q71Var.f12073 || q71Var.f12069) {
            return;
        }
        int i2 = q71Var.f12072;
        int i3 = q71Var.f12066;
        if (i2 == 0) {
            if (i3 == -1) {
                m2456(sVar, q71Var.f12070);
                return;
            } else {
                m2452(sVar, q71Var.f12067);
                return;
            }
        }
        int i4 = this.f1424;
        c0[] c0VarArr = this.f1425;
        int i5 = 1;
        if (i3 == -1) {
            int i6 = q71Var.f12067;
            int m2491 = c0VarArr[0].m2491(i6);
            while (i5 < i4) {
                int m24912 = c0VarArr[i5].m2491(i6);
                if (m24912 > m2491) {
                    m2491 = m24912;
                }
                i5++;
            }
            int i7 = i6 - m2491;
            int i8 = q71Var.f12070;
            if (i7 >= 0) {
                i8 -= Math.min(i7, q71Var.f12072);
            }
            m2456(sVar, i8);
            return;
        }
        int i9 = q71Var.f12070;
        int m2488 = c0VarArr[0].m2488(i9);
        while (i5 < i4) {
            int m24882 = c0VarArr[i5].m2488(i9);
            if (m24882 < m2488) {
                m2488 = m24882;
            }
            i5++;
        }
        int i10 = m2488 - q71Var.f12070;
        int i11 = q71Var.f12067;
        if (i10 >= 0) {
            i11 += Math.min(i10, q71Var.f12072);
        }
        m2452(sVar, i11);
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m2456(s sVar, int i2) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            ws1 ws1Var = this.f1427;
            if (ws1Var.mo2508(childAt) < i2 || ws1Var.mo2507(childAt) < i2) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.getClass();
            if (layoutParams.f1442.f1478.size() == 1) {
                return;
            }
            c0 c0Var = layoutParams.f1442;
            ArrayList arrayList = c0Var.f1478;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.f1442 = null;
            if (layoutParams2.isItemRemoved() || layoutParams2.isItemChanged()) {
                c0Var.f1476 -= c0Var.f1475.f1427.mo2516(view);
            }
            if (size == 1) {
                c0Var.f1477 = Integer.MIN_VALUE;
            }
            c0Var.f1479 = Integer.MIN_VALUE;
            removeAndRecycleView(childAt, sVar);
        }
    }
}
