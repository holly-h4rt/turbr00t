package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class q0 extends j0 {
    @Override // i.j0
    /* renamed from: ۦۖ۠ */
    public final void mo6176(r0 r0Var, Thread thread) {
        r0Var.f12634 = thread;
    }

    @Override // i.j0
    /* renamed from: ۦۖۢ */
    public final void mo6177(r0 r0Var, r0 r0Var2) {
        r0Var.f12633 = r0Var2;
    }

    @Override // i.j0
    /* renamed from: ۦۖۨ */
    public final boolean mo6178(s0 s0Var, Object obj, Object obj2) {
        boolean z;
        synchronized (s0Var) {
            if (s0Var.value == obj) {
                s0Var.value = obj2;
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // i.j0
    /* renamed from: ۦۖ۫ */
    public final boolean mo6179(s0 s0Var, n0 n0Var, n0 n0Var2) {
        boolean z;
        synchronized (s0Var) {
            if (s0Var.listeners == n0Var) {
                s0Var.listeners = n0Var2;
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // i.j0
    /* renamed from: ۦۖ۬ */
    public final boolean mo6180(s0 s0Var, r0 r0Var, r0 r0Var2) {
        boolean z;
        synchronized (s0Var) {
            if (s0Var.waiters == r0Var) {
                s0Var.waiters = r0Var2;
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }
}
