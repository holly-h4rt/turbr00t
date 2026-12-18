package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o70 extends Exception {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Throwable f10596;

    public o70(Throwable th, nx nxVar, kx kxVar) {
        super("Coroutine dispatcher " + nxVar + " threw an exception, context = " + kxVar, th);
        this.f10596 = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f10596;
    }
}
