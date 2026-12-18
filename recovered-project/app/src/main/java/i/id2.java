package i;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class id2 implements Executor {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final String f7220 = qb1.m8389("SerialExecutorImpl");

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Executor f7222;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Runnable f7224;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayDeque f7221 = new ArrayDeque();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Object f7223 = new Object();

    public id2(Executor executor) {
        this.f7222 = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f7223) {
            this.f7221.add(new xq0(15, this, runnable));
            if (this.f7224 == null) {
                m6106();
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6106() {
        Runnable runnable = (Runnable) this.f7221.poll();
        this.f7224 = runnable;
        if (runnable != null) {
            try {
                this.f7222.execute(runnable);
            } catch (Throwable th) {
                qb1.m8390().m8393(f7220, "Delegate executor failed to execute", th);
                this.f7224 = null;
                throw th;
            }
        }
    }
}
