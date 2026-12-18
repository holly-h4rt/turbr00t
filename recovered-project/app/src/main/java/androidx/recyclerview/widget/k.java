package androidx.recyclerview.widget;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f1503;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ RecyclerView f1504;

    public /* synthetic */ k(RecyclerView recyclerView, int i2) {
        this.f1503 = i2;
        this.f1504 = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f1503;
        RecyclerView recyclerView = this.f1504;
        if (i2 != 0) {
            n nVar = recyclerView.mItemAnimator;
            if (nVar != null) {
                nVar.runPendingAnimations();
            }
            recyclerView.mPostedAnimatorRunner = false;
            return;
        }
        if (!recyclerView.mFirstLayoutComplete || recyclerView.isLayoutRequested()) {
            return;
        }
        if (!recyclerView.mIsAttached) {
            recyclerView.requestLayout();
        } else if (recyclerView.mLayoutSuppressed) {
            recyclerView.mLayoutWasDefered = true;
        } else {
            recyclerView.consumePendingUpdateOperations();
        }
    }
}
