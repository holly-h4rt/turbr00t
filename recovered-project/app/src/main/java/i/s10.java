package i;

import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s10 extends sh0 implements Executor {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final nx f13260;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final s10 f13261 = new nx();

    /* JADX WARN: Type inference failed for: r0v0, types: [i.s10, i.nx] */
    static {
        cx2 cx2Var = cx2.f3915;
        int i2 = kl2.f8456;
        if (64 >= i2) {
            i2 = 64;
        }
        f13260 = cx2Var.mo4122(ji.m6281(i2, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo4124(vf0.f15229, runnable);
    }

    @Override // i.nx
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // i.nx
    /* renamed from: ۦۙۥ */
    public final void mo4123(kx kxVar, Runnable runnable) {
        f13260.mo4123(kxVar, runnable);
    }

    @Override // i.sh0
    /* renamed from: ۦۙۧ */
    public final Executor mo5059() {
        return this;
    }

    @Override // i.nx
    /* renamed from: ۦۙ۬ */
    public final void mo4124(kx kxVar, Runnable runnable) {
        f13260.mo4124(kxVar, runnable);
    }
}
