package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wv0 extends rv0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f15917;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f13090) {
            return;
        }
        if (!this.f15917) {
            m8921(xv0.f16411);
        }
        this.f13090 = true;
    }

    @Override // i.rv0, i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        zkVar.getClass();
        if (j < 0) {
            jk.m6317(f30.m5270(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.f13090) {
            jk.m6318("closed");
            return 0L;
        }
        if (!this.f15917) {
            long mo3602 = super.mo3602(zkVar, j);
            if (mo3602 != -1) {
                return mo3602;
            }
            this.f15917 = true;
            m8921(it0.f7416);
        }
        return -1L;
    }
}
