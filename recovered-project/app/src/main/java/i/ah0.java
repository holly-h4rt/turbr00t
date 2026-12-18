package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ah0 extends nx {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ int f2720 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public t9 f2721;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f2722;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public long f2723;

    public abstract void shutdown();

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final void m3476(boolean z) {
        this.f2723 = (z ? 4294967296L : 1L) + this.f2723;
        if (z) {
            return;
        }
        this.f2722 = true;
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public abstract long mo3477();

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public final boolean m3478() {
        t9 t9Var = this.f2721;
        if (t9Var == null) {
            return false;
        }
        r70 r70Var = (r70) (t9Var.isEmpty() ? null : t9Var.removeFirst());
        if (r70Var == null) {
            return false;
        }
        r70Var.run();
        return true;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final void m3479(boolean z) {
        long j = this.f2723 - (z ? 4294967296L : 1L);
        this.f2723 = j;
        if (j > 0 || !this.f2722) {
            return;
        }
        shutdown();
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public final void m3480(r70 r70Var) {
        t9 t9Var = this.f2721;
        if (t9Var == null) {
            t9Var = new t9();
            this.f2721 = t9Var;
        }
        t9Var.addLast(r70Var);
    }
}
