package i;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class xg0 implements xw0 {
    private final AtomicBoolean mCancelled = new AtomicBoolean();
    private final AtomicBoolean mFinished = new AtomicBoolean();
    private final Runnable mRunnable = new n1(this, 25);
    private Future<?> task;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static /* synthetic */ void m9919(xg0 xg0Var, Object obj, Throwable th) {
        try {
            if (xg0Var.isCancelled()) {
                xg0Var.onCancelled(obj, th);
            } else if (th != null) {
                xg0Var.onError(th);
            } else {
                xg0Var.onPostExecute(obj);
            }
            xg0Var.onCleanup();
        } finally {
            xg0Var.mFinished.set(true);
        }
    }

    public final xg0 cancel() {
        this.mCancelled.set(true);
        try {
            Future<?> future = this.task;
            if (future != null) {
                future.cancel(true);
            }
        } catch (Throwable unused) {
        }
        return this;
    }

    public abstract Object doInBackground();

    public xg0 execute() {
        return execute(p7.m8078().m8100());
    }

    public xg0 execute(ExecutorService executorService) {
        try {
            Future<?> future = this.task;
            if (future != null) {
                future.cancel(true);
            }
        } catch (Throwable unused) {
        }
        this.mFinished.set(false);
        if (preExecuteOnMain()) {
            p7.m8078().m8120(new z80(this, 14));
        } else {
            onPreExecute();
        }
        this.task = executorService.submit(this.mRunnable);
        return this;
    }

    public AtomicBoolean getCancelledFlag() {
        return this.mCancelled;
    }

    @Override // i.xw0
    public final boolean isCancelled() {
        return this.mCancelled.get();
    }

    public final boolean isFinished() {
        return this.mFinished.get();
    }

    public void onCancelled(Object obj, Throwable th) {
    }

    public void onCleanup() {
    }

    public void onError(Throwable th) {
    }

    public void onPostExecute(Object obj) {
    }

    public void onPreExecute() {
    }

    public boolean preExecuteOnMain() {
        return true;
    }
}
