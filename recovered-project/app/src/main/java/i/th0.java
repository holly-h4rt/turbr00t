package i;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class th0 extends sh0 implements r20 {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Executor f14080;

    public th0(Executor executor) {
        Method method;
        this.f14080 = executor;
        Method method2 = cu.f3851;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor == null || (method = cu.f3851) == null) {
                return;
            }
            method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f14080;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof th0) && ((th0) obj).f14080 == this.f14080;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f14080);
    }

    @Override // i.nx
    public final String toString() {
        return this.f14080.toString();
    }

    @Override // i.r20
    /* renamed from: ۦۗۖ */
    public final void mo5374(long j, qn qnVar) {
        Executor executor = this.f14080;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            xq0 xq0Var = new xq0(14, this, qnVar);
            kx kxVar = qnVar.f12411;
            try {
                scheduledFuture = scheduledExecutorService.schedule(xq0Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                bd3.m3748(kxVar, cancellationException);
            }
        }
        if (scheduledFuture != null) {
            qnVar.m8678(new ln(scheduledFuture, 0));
        } else {
            m10.f9322.mo5374(j, qnVar);
        }
    }

    @Override // i.r20
    /* renamed from: ۦۗۢ */
    public final x70 mo5375(long j, fn2 fn2Var, kx kxVar) {
        Executor executor = this.f14080;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(fn2Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                bd3.m3748(kxVar, cancellationException);
            }
        }
        return scheduledFuture != null ? new w70(scheduledFuture) : m10.f9322.mo5375(j, fn2Var, kxVar);
    }

    @Override // i.sh0
    /* renamed from: ۦۙۧ */
    public final Executor mo5059() {
        return this.f14080;
    }

    @Override // i.nx
    /* renamed from: ۦۙ۬ */
    public final void mo4124(kx kxVar, Runnable runnable) {
        try {
            this.f14080.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            bd3.m3748(kxVar, cancellationException);
            e20 e20Var = u70.f14475;
            s10.f13261.mo4124(kxVar, runnable);
        }
    }
}
