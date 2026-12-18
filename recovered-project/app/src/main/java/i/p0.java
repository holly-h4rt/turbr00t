package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final s0 f11429;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final la1 f11430;

    public p0(s0 s0Var, la1 la1Var) {
        this.f11429 = s0Var;
        this.f11430 = la1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f11429.value == this) {
            if (s0.ATOMIC_HELPER.mo6178(this.f11429, this, s0.getFutureValue(this.f11430))) {
                s0.complete(this.f11429);
            }
        }
    }
}
