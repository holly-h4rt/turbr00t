package i;

import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e20 extends sh0 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final e20 f4806;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public sx f4807;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.e20, i.nx] */
    static {
        int i2 = gm2.f6253;
        int i3 = gm2.f6250;
        long j = gm2.f6248;
        String str = gm2.f6252;
        ?? nxVar = new nx();
        nxVar.f4807 = new sx(i2, i3, j, str);
        f4806 = nxVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // i.nx
    public final String toString() {
        return "Dispatchers.Default";
    }

    @Override // i.nx
    /* renamed from: ۦۙۤ */
    public final nx mo4122(int i2) {
        bd3.m3738(i2);
        return i2 < gm2.f6253 ? super.mo4122(i2) : this;
    }

    @Override // i.nx
    /* renamed from: ۦۙۥ */
    public final void mo4123(kx kxVar, Runnable runnable) {
        sx.m9198(this.f4807, runnable, 2);
    }

    @Override // i.sh0
    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final Executor mo5059() {
        return this.f4807;
    }

    @Override // i.nx
    /* renamed from: ۦۙ۬ */
    public final void mo4124(kx kxVar, Runnable runnable) {
        sx.m9198(this.f4807, runnable, 6);
    }
}
