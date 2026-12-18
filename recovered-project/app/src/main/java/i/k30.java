package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k30 extends RuntimeException {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final transient kx f8148;

    public k30(kx kxVar) {
        this.f8148 = kxVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return String.valueOf(this.f8148);
    }
}
