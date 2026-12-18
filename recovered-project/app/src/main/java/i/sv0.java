package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sv0 implements nf2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final eo0 f13629;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f13630;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ xv0 f13631;

    public sv0(xv0 xv0Var) {
        this.f13631 = xv0Var;
        this.f13629 = new eo0(((a22) xv0Var.f16416.f13864).f2492.timeout());
    }

    @Override // i.nf2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final synchronized void close() {
        if (!this.f13630) {
            this.f13630 = true;
            ((a22) this.f13631.f16416.f13864).mo3319("0\r\n\r\n");
            eo0 eo0Var = this.f13629;
            dn2 dn2Var = eo0Var.f5162;
            eo0Var.f5162 = dn2.f4547;
            dn2Var.mo4870();
            dn2Var.mo4869();
            this.f13631.f16413 = 3;
        }
    }

    @Override // i.nf2, java.io.Flushable
    public final synchronized void flush() {
        if (!this.f13630) {
            ((a22) this.f13631.f16416.f13864).flush();
        }
    }

    @Override // i.nf2
    public final dn2 timeout() {
        return this.f13629;
    }

    @Override // i.nf2
    public final void write(zk zkVar, long j) {
        zkVar.getClass();
        if (!this.f13630) {
            if (j == 0) {
                return;
            }
            a22 a22Var = (a22) this.f13631.f16416.f13864;
            if (!a22Var.f2494) {
                a22Var.f2493.m10404(j);
                a22Var.m3318();
                a22Var.mo3319("\r\n");
                a22Var.write(zkVar, j);
                a22Var.mo3319("\r\n");
                return;
            }
        }
        jk.m6318("closed");
    }
}
