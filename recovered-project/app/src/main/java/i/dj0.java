package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dj0 implements AutoCloseable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public bj0 f4494;

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (ej0.class) {
            bj0 bj0Var = this.f4494;
            if (bj0Var == null) {
                return;
            }
            this.f4494 = null;
            int i2 = bj0Var.f3295 - 1;
            bj0Var.f3295 = i2;
            xj2 xj2Var = i2 == 0 ? bj0Var.f3298 : null;
            if (xj2Var != null) {
                xj2Var.close();
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m4847() {
        synchronized (ej0.class) {
            bj0 bj0Var = this.f4494;
            if (bj0Var == null) {
                throw new IllegalStateException("Subtitle track is closed");
            }
            bj0Var.f3294 = null;
        }
    }
}
