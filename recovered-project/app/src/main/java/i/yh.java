package i;

import java.util.concurrent.locks.LockSupport;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yh extends u {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Thread f16754;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ah0 f16755;

    public yh(kx kxVar, Thread thread, ah0 ah0Var) {
        super(kxVar, true);
        this.f16754 = thread;
        this.f16755 = ah0Var;
    }

    @Override // i.i51
    /* renamed from: ۦۖۥ */
    public final void mo3438(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f16754;
        if (y21.m9980(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
