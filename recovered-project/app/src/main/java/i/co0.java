package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class co0 implements nf2 {
    private final nf2 delegate;

    public co0(nf2 nf2Var) {
        nf2Var.getClass();
        this.delegate = nf2Var;
    }

    /* renamed from: -deprecated_delegate, reason: not valid java name */
    public final nf2 m4018deprecated_delegate() {
        return this.delegate;
    }

    @Override // i.nf2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        this.delegate.close();
    }

    public final nf2 delegate() {
        return this.delegate;
    }

    @Override // i.nf2, java.io.Flushable
    public void flush() {
        this.delegate.flush();
    }

    @Override // i.nf2
    public dn2 timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // i.nf2
    public void write(zk zkVar, long j) {
        zkVar.getClass();
        this.delegate.write(zkVar, j);
    }
}
