package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dq0 extends RuntimeException {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final eq0 f4562;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Throwable f4563;

    public dq0(eq0 eq0Var, Throwable th) {
        super(th);
        this.f4562 = eq0Var;
        this.f4563 = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f4563;
    }
}
