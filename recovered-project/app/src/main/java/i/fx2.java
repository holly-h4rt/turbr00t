package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fx2 extends y52 implements fg2 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ak1 f5800;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final long f5801;

    public fx2(ak1 ak1Var, long j) {
        this.f5800 = ak1Var;
        this.f5801 = j;
    }

    @Override // i.y52, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // i.fg2
    public final dn2 timeout() {
        return dn2.f4547;
    }

    @Override // i.fg2
    /* renamed from: ۦۖۙ */
    public final long mo3602(zk zkVar, long j) {
        zkVar.getClass();
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // i.y52
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final kl mo5454() {
        return new b22(this);
    }

    @Override // i.y52
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ak1 mo5455() {
        return this.f5800;
    }

    @Override // i.y52
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final long mo5456() {
        return this.f5801;
    }
}
