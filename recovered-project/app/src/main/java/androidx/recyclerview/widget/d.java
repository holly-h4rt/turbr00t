package androidx.recyclerview.widget;

import android.os.Trace;
import i.hs2;
import i.i6;
import i.jk;
import i.r32;
import i.yq0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final ThreadLocal f1480 = new ThreadLocal();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final i6 f1481 = new i6(7);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f1483;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public long f1485;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f1482 = new ArrayList();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ArrayList f1484 = new ArrayList();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static y m2495(RecyclerView recyclerView, int i2, long j) {
        int m2481 = recyclerView.mChildHelper.m2481();
        for (int i3 = 0; i3 < m2481; i3++) {
            y childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.m2480(i3));
            if (childViewHolderInt.mPosition == i2 && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        s sVar = recyclerView.mRecycler;
        if (j == Long.MAX_VALUE) {
            try {
                if (hs2.m5928()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } finally {
                recyclerView.onExitLayoutOrScroll(false);
                Trace.endSection();
            }
        }
        recyclerView.onEnterLayoutOrScroll();
        y m2530 = sVar.m2530(i2, j);
        if (m2530 != null) {
            if (!m2530.isBound() || m2530.isInvalid()) {
                sVar.m2542(m2530, false);
            } else {
                sVar.m2531(m2530.itemView);
            }
        }
        return m2530;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f1482;
        try {
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    m2496(TimeUnit.MILLISECONDS.toNanos(j) + this.f1485);
                }
            }
        } finally {
            this.f1483 = 0L;
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2496(long j) {
        yq0 yq0Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        yq0 yq0Var2;
        ArrayList arrayList = this.f1482;
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i3);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.mPrefetchRegistry.m2485(recyclerView3, false);
                i2 += recyclerView3.mPrefetchRegistry.f1470;
            }
        }
        ArrayList arrayList2 = this.f1484;
        arrayList2.ensureCapacity(i2);
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                c cVar = recyclerView4.mPrefetchRegistry;
                int abs = Math.abs(cVar.f1471) + Math.abs(cVar.f1472);
                int i6 = z ? 1 : 0;
                while (i6 < (cVar.f1470 << 1)) {
                    if (i5 >= arrayList2.size()) {
                        Object obj = new Object();
                        arrayList2.add(obj);
                        yq0Var2 = obj;
                    } else {
                        yq0Var2 = (yq0) arrayList2.get(i5);
                    }
                    int[] iArr = cVar.f1473;
                    int i7 = iArr[i6 + 1];
                    if (i7 <= abs) {
                        z = true;
                    }
                    yq0Var2.f16921 = z;
                    yq0Var2.f16920 = abs;
                    yq0Var2.f16922 = i7;
                    yq0Var2.f16919 = recyclerView4;
                    yq0Var2.f16918 = iArr[i6];
                    i5++;
                    i6 += 2;
                    z = false;
                }
            }
            i4++;
            z = false;
        }
        Collections.sort(arrayList2, f1481);
        for (int i8 = 0; i8 < arrayList2.size() && (recyclerView = (yq0Var = (yq0) arrayList2.get(i8)).f16919) != null; i8++) {
            y m2495 = m2495(recyclerView, yq0Var.f16918, yq0Var.f16921 ? Long.MAX_VALUE : j);
            if (m2495 != null && m2495.mNestedRecyclerView != null && m2495.isBound() && !m2495.isInvalid() && (recyclerView2 = m2495.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.mDataSetHasChangedAfterLayout && recyclerView2.mChildHelper.m2481() != 0) {
                    recyclerView2.removeAndRecycleViews();
                }
                c cVar2 = recyclerView2.mPrefetchRegistry;
                cVar2.m2485(recyclerView2, true);
                if (cVar2.f1470 == 0) {
                    continue;
                } else {
                    try {
                        Trace.beginSection(j == Long.MAX_VALUE ? "RV Nested Prefetch" : "RV Nested Prefetch forced - needed next frame");
                        r32 r32Var = recyclerView2.mState;
                        m mVar = recyclerView2.mAdapter;
                        r32Var.f12698 = 1;
                        r32Var.f12696 = mVar.getItemCount();
                        r32Var.f12701 = false;
                        r32Var.f12702 = false;
                        r32Var.f12699 = false;
                        for (int i9 = 0; i9 < (cVar2.f1470 << 1); i9 += 2) {
                            m2495(recyclerView2, cVar2.f1473[i9], j);
                        }
                    } finally {
                        Trace.endSection();
                    }
                }
            }
            yq0Var.f16921 = false;
            yq0Var.f16920 = 0;
            yq0Var.f16922 = 0;
            yq0Var.f16919 = null;
            yq0Var.f16918 = 0;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2497(RecyclerView recyclerView, int i2, int i3) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.f1482.contains(recyclerView)) {
                jk.m6318("attempting to post unregistered view!");
                return;
            } else if (this.f1483 == 0) {
                this.f1483 = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        c cVar = recyclerView.mPrefetchRegistry;
        cVar.f1472 = i2;
        cVar.f1471 = i3;
    }
}
