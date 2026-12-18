package i;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class fo0 extends x2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f5693;

    public fo0(AtomicReference atomicReference) {
        this.f5693 = atomicReference;
    }

    @Override // i.x2
    /* renamed from: ۦۖۨ */
    public final void mo4194() {
        x2 x2Var = (x2) this.f5693.getAndSet(null);
        if (x2Var != null) {
            x2Var.mo4194();
        }
    }

    @Override // i.x2
    /* renamed from: ۦۖ۫ */
    public final void mo4195(Object obj) {
        x2 x2Var = (x2) this.f5693.get();
        if (x2Var != null) {
            x2Var.mo4195(obj);
        } else {
            jk.m6318("Operation cannot be started before fragment is in created state");
        }
    }
}
