package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vv0 implements nf2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final eo0 f15448;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f15449;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ xv0 f15450;

    public vv0(xv0 xv0Var) {
        this.f15450 = xv0Var;
        this.f15448 = new eo0(((a22) xv0Var.f16416.f13864).f2492.timeout());
    }

    @Override // i.nf2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f15449) {
            return;
        }
        this.f15449 = true;
        eo0 eo0Var = this.f15448;
        dn2 dn2Var = eo0Var.f5162;
        eo0Var.f5162 = dn2.f4547;
        dn2Var.mo4870();
        dn2Var.mo4869();
        this.f15450.f16413 = 3;
    }

    @Override // i.nf2, java.io.Flushable
    public final void flush() {
        if (this.f15449) {
            return;
        }
        ((a22) this.f15450.f16416.f13864).flush();
    }

    @Override // i.nf2
    public final dn2 timeout() {
        return this.f15448;
    }

    @Override // i.nf2
    public final void write(zk zkVar, long j) {
        zkVar.getClass();
        if (this.f15449) {
            jk.m6318("closed");
        } else {
            te3.m9322(zkVar.f17356, 0L, j);
            ((a22) this.f15450.f16416.f13864).write(zkVar, j);
        }
    }
}
