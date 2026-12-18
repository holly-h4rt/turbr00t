package androidx.recyclerview.widget;

import i.i63;
import i.u53;
import i.z22;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class t extends z22 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ RecyclerView f1516;

    public t(RecyclerView recyclerView) {
        this.f1516 = recyclerView;
    }

    @Override // i.z22
    public final void onChanged() {
        RecyclerView recyclerView = this.f1516;
        recyclerView.assertNotInLayoutOrScroll(null);
        recyclerView.mState.f12697 = true;
        recyclerView.processDataSetCompletelyChanged(true);
        if (recyclerView.mAdapterHelper.m2464()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // i.z22
    public final void onItemRangeChanged(int i2, int i3, Object obj) {
        RecyclerView recyclerView = this.f1516;
        recyclerView.assertNotInLayoutOrScroll(null);
        a aVar = recyclerView.mAdapterHelper;
        ArrayList arrayList = aVar.f1460;
        if (i3 >= 1) {
            arrayList.add(aVar.m2465(obj, 4, i2, i3));
            aVar.f1458 |= 4;
            if (arrayList.size() == 1) {
                m2544();
            }
        }
    }

    @Override // i.z22
    public final void onItemRangeInserted(int i2, int i3) {
        RecyclerView recyclerView = this.f1516;
        recyclerView.assertNotInLayoutOrScroll(null);
        a aVar = recyclerView.mAdapterHelper;
        ArrayList arrayList = aVar.f1460;
        if (i3 >= 1) {
            arrayList.add(aVar.m2465(null, 1, i2, i3));
            aVar.f1458 |= 1;
            if (arrayList.size() == 1) {
                m2544();
            }
        }
    }

    @Override // i.z22
    public final void onItemRangeMoved(int i2, int i3, int i4) {
        RecyclerView recyclerView = this.f1516;
        recyclerView.assertNotInLayoutOrScroll(null);
        a aVar = recyclerView.mAdapterHelper;
        ArrayList arrayList = aVar.f1460;
        if (i2 != i3) {
            arrayList.add(aVar.m2465(null, 8, i2, i3));
            aVar.f1458 |= 8;
            if (arrayList.size() == 1) {
                m2544();
            }
        }
    }

    @Override // i.z22
    public final void onItemRangeRemoved(int i2, int i3) {
        RecyclerView recyclerView = this.f1516;
        recyclerView.assertNotInLayoutOrScroll(null);
        a aVar = recyclerView.mAdapterHelper;
        ArrayList arrayList = aVar.f1460;
        if (i3 >= 1) {
            arrayList.add(aVar.m2465(null, 2, i2, i3));
            aVar.f1458 |= 2;
            if (arrayList.size() == 1) {
                m2544();
            }
        }
    }

    @Override // i.z22
    public final void onStateRestorationPolicyChanged() {
        m mVar;
        RecyclerView recyclerView = this.f1516;
        if (recyclerView.mPendingSavedState == null || (mVar = recyclerView.mAdapter) == null || !mVar.canRestoreState()) {
            return;
        }
        recyclerView.requestLayout();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2544() {
        RecyclerView recyclerView = this.f1516;
        if (!recyclerView.mHasFixedSize || !recyclerView.mIsAttached) {
            recyclerView.mAdapterUpdateDuringMeasure = true;
            recyclerView.requestLayout();
        } else {
            Runnable runnable = recyclerView.mUpdateChildViewsRunnable;
            u53 u53Var = i63.f7043;
            recyclerView.postOnAnimation(runnable);
        }
    }
}
