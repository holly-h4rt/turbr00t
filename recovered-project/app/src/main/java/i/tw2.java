package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tw2 extends ac2 {
    private volatile boolean threadLocalIsSet;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final ThreadLocal f14287;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tw2(kx kxVar, cx cxVar) {
        super(cxVar, kxVar.mo5993(r0) == null ? kxVar.mo5989(r0) : kxVar);
        uw2 uw2Var = uw2.f14911;
        this.f14287 = new ThreadLocal();
        if (cxVar.getContext().mo5993(p12.f11452) instanceof nx) {
            return;
        }
        Object m8543 = qe3.m8543(kxVar, null);
        qe3.m8522(kxVar, m8543);
        m9405(kxVar, m8543);
    }

    @Override // i.ac2, i.i51
    /* renamed from: ۦۖۚ */
    public final void mo3437(Object obj) {
        m9403();
        Object m5036 = e10.m5036(obj);
        bx bxVar = this.f2668;
        kx context = bxVar.getContext();
        Object m8543 = qe3.m8543(context, null);
        tw2 m6897 = m8543 != qe3.f12270 ? lt2.m6897(bxVar, context, m8543) : null;
        try {
            bxVar.resumeWith(m5036);
        } finally {
            if (m6897 == null || m6897.m9404()) {
                qe3.m8522(context, m8543);
            }
        }
    }

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final void m9403() {
        if (this.threadLocalIsSet) {
            ut1 ut1Var = (ut1) this.f14287.get();
            if (ut1Var != null) {
                qe3.m8522((kx) ut1Var.f14851, ut1Var.f14852);
            }
            this.f14287.remove();
        }
    }

    @Override // i.ac2
    /* renamed from: ۦۙۥ */
    public final void mo3440() {
        m9403();
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final boolean m9404() {
        boolean z = this.threadLocalIsSet && this.f14287.get() == null;
        this.f14287.remove();
        return !z;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final void m9405(kx kxVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f14287.set(new ut1(kxVar, obj));
    }
}
