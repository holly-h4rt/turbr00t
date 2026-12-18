package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class do0 implements fg2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final fg2 f4551;

    public do0(fg2 fg2Var) {
        fg2Var.getClass();
        this.f4551 = fg2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4551.close();
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return this.f4551.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f4551 + ')';
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public long mo3602(zk zkVar, long j) {
        zkVar.getClass();
        return this.f4551.mo3602(zkVar, j);
    }
}
