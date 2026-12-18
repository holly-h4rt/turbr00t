package i;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class in implements la1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final WeakReference f7342;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final hn f7343 = new hn(this);

    public in(fn fnVar) {
        this.f7342 = new WeakReference(fnVar);
    }

    @Override // i.la1
    public final void addListener(Runnable runnable, Executor executor) {
        this.f7343.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        fn fnVar = (fn) this.f7342.get();
        boolean cancel = this.f7343.cancel(z);
        if (cancel && fnVar != null) {
            fnVar.f5677 = null;
            fnVar.f5676 = null;
            fnVar.f5678.set(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f7343.get();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f7343.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7343.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f7343.isDone();
    }

    public final String toString() {
        return this.f7343.toString();
    }
}
