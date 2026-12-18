package androidx.recyclerview.widget;

import i.p3;
import i.y60;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class l implements y60 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ RecyclerView f1505;

    public /* synthetic */ l(RecyclerView recyclerView) {
        this.f1505 = recyclerView;
    }

    @Override // i.y60
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void mo2517() {
        this.f1505.stopScroll();
    }

    @Override // i.y60
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float mo2518() {
        float f;
        RecyclerView recyclerView = this.f1505;
        if (recyclerView.mLayout.canScrollVertically()) {
            f = recyclerView.mScaledVerticalScrollFactor;
        } else {
            if (!recyclerView.mLayout.canScrollHorizontally()) {
                return 0.0f;
            }
            f = recyclerView.mScaledHorizontalScrollFactor;
        }
        return -f;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m2519(p3 p3Var) {
        int i2 = p3Var.f11486;
        RecyclerView recyclerView = this.f1505;
        if (i2 == 1) {
            recyclerView.mLayout.onItemsAdded(recyclerView, p3Var.f11485, p3Var.f11484);
            return;
        }
        if (i2 == 2) {
            recyclerView.mLayout.onItemsRemoved(recyclerView, p3Var.f11485, p3Var.f11484);
        } else if (i2 == 4) {
            recyclerView.mLayout.onItemsUpdated(recyclerView, p3Var.f11485, p3Var.f11484, p3Var.f11487);
        } else if (i2 == 8) {
            recyclerView.mLayout.onItemsMoved(recyclerView, p3Var.f11485, p3Var.f11484, 1);
        }
    }

    @Override // i.y60
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean mo2520(float f) {
        int i2;
        int i3;
        RecyclerView recyclerView = this.f1505;
        if (recyclerView.mLayout.canScrollVertically()) {
            i3 = (int) f;
            i2 = 0;
        } else if (recyclerView.mLayout.canScrollHorizontally()) {
            i2 = (int) f;
            i3 = 0;
        } else {
            i2 = 0;
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        recyclerView.stopScroll();
        return recyclerView.flingNoThresholdCheck(i2, i3);
    }
}
