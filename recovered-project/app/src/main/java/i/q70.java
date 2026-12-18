package i;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q70 extends ac2 {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f12065 = AtomicIntegerFieldUpdater.newUpdater(q70.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // i.ac2, i.i51
    /* renamed from: ۦۖۚ */
    public final void mo3437(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f12065;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 != 0) {
                if (i2 == 1) {
                    ji.m6285(y21.m9996(this.f2668), e10.m5036(obj));
                    return;
                } else {
                    jk.m6318("Already resumed");
                    return;
                }
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }

    @Override // i.ac2, i.i51
    /* renamed from: ۦۖۥ */
    public final void mo3438(Object obj) {
        mo3437(obj);
    }
}
