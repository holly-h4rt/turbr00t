package i;

import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f extends CancellationException {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final transient Object f5289;

    public f(wl0 wl0Var) {
        super("Flow was aborted, no more elements needed");
        this.f5289 = wl0Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
