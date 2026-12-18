package i;

import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nh implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10248;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final WeakReference f10249;

    public nh(oh ohVar) {
        this.f10248 = 0;
        this.f10249 = new WeakReference(ohVar);
    }

    public nh(wh whVar, int i2) {
        this.f10248 = i2;
        this.f10249 = i2 != 2 ? new WeakReference(whVar) : new WeakReference(whVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f10248;
        WeakReference weakReference = this.f10249;
        if (i2 == 0) {
            if (weakReference.get() != null) {
                ((oh) weakReference.get()).m7661();
            }
        } else if (i2 != 1) {
            if (weakReference.get() != null) {
                ((wh) weakReference.get()).f15761 = false;
            }
        } else if (weakReference.get() != null) {
            ((wh) weakReference.get()).f15762 = false;
        }
    }
}
