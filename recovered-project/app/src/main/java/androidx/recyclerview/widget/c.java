package androidx.recyclerview.widget;

import i.g32;
import i.jk;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class c implements g32 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f1470;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f1471;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f1472;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int[] f1473;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2485(RecyclerView recyclerView, boolean z) {
        this.f1470 = 0;
        int[] iArr = this.f1473;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        r rVar = recyclerView.mLayout;
        if (recyclerView.mAdapter == null || rVar == null || !rVar.isItemPrefetchEnabled()) {
            return;
        }
        if (z) {
            if (!recyclerView.mAdapterHelper.m2464()) {
                rVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
            }
        } else if (!recyclerView.hasPendingAdapterUpdates()) {
            rVar.collectAdjacentPrefetchPositions(this.f1472, this.f1471, recyclerView.mState, this);
        }
        int i2 = this.f1470;
        if (i2 > rVar.mPrefetchMaxCountObserved) {
            rVar.mPrefetchMaxCountObserved = i2;
            rVar.mPrefetchMaxObservedInInitialPrefetch = z;
            recyclerView.mRecycler.m2533();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2486(int i2, int i3) {
        String str;
        if (i2 < 0) {
            str = "Layout positions must be non-negative";
        } else {
            if (i3 >= 0) {
                int i4 = this.f1470;
                int i5 = i4 << 1;
                int[] iArr = this.f1473;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.f1473 = iArr2;
                    Arrays.fill(iArr2, -1);
                } else {
                    int length = iArr.length;
                    if (i5 >= length) {
                        int[] iArr3 = new int[i4 << 2];
                        this.f1473 = iArr3;
                        System.arraycopy(iArr, 0, iArr3, 0, length);
                    }
                }
                int[] iArr4 = this.f1473;
                iArr4[i5] = i2;
                iArr4[i5 + 1] = i3;
                this.f1470++;
                return;
            }
            str = "Pixel distance must be non-negative";
        }
        jk.m6316(str);
    }
}
