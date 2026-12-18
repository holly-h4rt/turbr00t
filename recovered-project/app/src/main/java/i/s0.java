package i;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class s0 implements la1 {
    static final j0 ATOMIC_HELPER;
    private static final Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    volatile n0 listeners;
    volatile Object value;
    volatile r0 waiters;
    static final boolean GENERATE_CANCELLATION_CAUSES = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    private static final Logger log = Logger.getLogger(s0.class.getName());

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [i.j0] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    static {
        ?? r2;
        try {
            th = false;
            r2 = new o0(AtomicReferenceFieldUpdater.newUpdater(r0.class, Thread.class, "ۦۖ۫"), AtomicReferenceFieldUpdater.newUpdater(r0.class, r0.class, "ۦۖۨ"), AtomicReferenceFieldUpdater.newUpdater(s0.class, r0.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(s0.class, n0.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(s0.class, Object.class, "value"));
        } catch (Throwable th) {
            th = th;
            r2 = new Object();
        }
        ATOMIC_HELPER = r2;
        if (th) {
            Logger logger = log;
            Level level = Level.SEVERE;
            logger.getClass();
        }
        NULL = new Object();
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static void complete(s0 s0Var) {
        n0 n0Var;
        n0 n0Var2 = null;
        while (true) {
            r0 r0Var = s0Var.waiters;
            if (ATOMIC_HELPER.mo6180(s0Var, r0Var, r0.f12632)) {
                while (r0Var != null) {
                    Thread thread = r0Var.f12634;
                    if (thread != null) {
                        r0Var.f12634 = null;
                        LockSupport.unpark(thread);
                    }
                    r0Var = r0Var.f12633;
                }
                s0Var.afterDone();
                do {
                    n0Var = s0Var.listeners;
                } while (!ATOMIC_HELPER.mo6179(s0Var, n0Var, n0.f9946));
                n0 n0Var3 = n0Var2;
                n0 n0Var4 = n0Var;
                while (n0Var4 != null) {
                    n0 n0Var5 = n0Var4.f9949;
                    n0Var4.f9949 = n0Var3;
                    n0Var3 = n0Var4;
                    n0Var4 = n0Var5;
                }
                while (n0Var3 != null) {
                    n0Var2 = n0Var3.f9949;
                    Runnable runnable = n0Var3.f9948;
                    if (runnable instanceof p0) {
                        p0 p0Var = (p0) runnable;
                        s0Var = p0Var.f11429;
                        if (s0Var.value == p0Var) {
                            if (ATOMIC_HELPER.mo6178(s0Var, p0Var, getFutureValue(p0Var.f11430))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        m9087(runnable, n0Var3.f9947);
                    }
                    n0Var3 = n0Var2;
                }
                return;
            }
        }
    }

    public static Object getFutureValue(la1 la1Var) {
        m0 m0Var;
        if (la1Var instanceof s0) {
            Object obj = ((s0) la1Var).value;
            if (!(obj instanceof k0)) {
                return obj;
            }
            k0 k0Var = (k0) obj;
            if (!k0Var.f8079) {
                return obj;
            }
            if (k0Var.f8078 != null) {
                return new k0(false, k0Var.f8078);
            }
        } else {
            boolean isCancelled = la1Var.isCancelled();
            if (!((!GENERATE_CANCELLATION_CAUSES) & isCancelled)) {
                try {
                    Object uninterruptibly = getUninterruptibly(la1Var);
                    return uninterruptibly == null ? NULL : uninterruptibly;
                } catch (CancellationException e) {
                    if (isCancelled) {
                        return new k0(false, e);
                    }
                    m0Var = new m0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + la1Var, e));
                    return m0Var;
                } catch (ExecutionException e2) {
                    m0Var = new m0(e2.getCause());
                    return m0Var;
                } catch (Throwable th) {
                    m0Var = new m0(th);
                    return m0Var;
                }
            }
        }
        return k0.f8076;
    }

    public static <V> V getUninterruptibly(Future<V> future) {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m9087(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException unused) {
            Logger logger = log;
            Level level = Level.SEVERE;
            Objects.toString(runnable);
            Objects.toString(executor);
            logger.getClass();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static Object m9088(Object obj) {
        if (obj instanceof k0) {
            Throwable th = ((k0) obj).f8078;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof m0) {
            throw new ExecutionException(((m0) obj).f9281);
        }
        if (obj == NULL) {
            return null;
        }
        return obj;
    }

    @Override // i.la1
    public final void addListener(Runnable runnable, Executor executor) {
        checkNotNull(runnable);
        checkNotNull(executor);
        n0 n0Var = this.listeners;
        n0 n0Var2 = n0.f9946;
        if (n0Var != n0Var2) {
            n0 n0Var3 = new n0(runnable, executor);
            do {
                n0Var3.f9949 = n0Var;
                if (ATOMIC_HELPER.mo6179(this, n0Var, n0Var3)) {
                    return;
                } else {
                    n0Var = this.listeners;
                }
            } while (n0Var != n0Var2);
        }
        m9087(runnable, executor);
    }

    public void afterDone() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.value;
        if (!(obj == null) && !(obj instanceof p0)) {
            return false;
        }
        k0 k0Var = GENERATE_CANCELLATION_CAUSES ? new k0(z, new CancellationException("Future.cancel() was called.")) : z ? k0.f8077 : k0.f8076;
        boolean z2 = false;
        while (true) {
            if (ATOMIC_HELPER.mo6178(this, obj, k0Var)) {
                if (z) {
                    this.interruptTask();
                }
                complete(this);
                if (!(obj instanceof p0)) {
                    return true;
                }
                la1 la1Var = ((p0) obj).f11430;
                if (!(la1Var instanceof s0)) {
                    la1Var.cancel(z);
                    return true;
                }
                this = (s0) la1Var;
                obj = this.value;
                if (!(obj == null) && !(obj instanceof p0)) {
                    return true;
                }
                z2 = true;
            } else {
                obj = this.value;
                if (!(obj instanceof p0)) {
                    return z2;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        r0 r0Var = r0.f12632;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.value;
        if ((obj2 != null) && (!(obj2 instanceof p0))) {
            return m9088(obj2);
        }
        r0 r0Var2 = this.waiters;
        if (r0Var2 != r0Var) {
            r0 r0Var3 = new r0();
            do {
                j0 j0Var = ATOMIC_HELPER;
                j0Var.mo6177(r0Var3, r0Var2);
                if (j0Var.mo6180(this, r0Var2, r0Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m9089(r0Var3);
                            throw new InterruptedException();
                        }
                        obj = this.value;
                    } while (!((obj != null) & (!(obj instanceof p0))));
                    return m9088(obj);
                }
                r0Var2 = this.waiters;
            } while (r0Var2 != r0Var);
        }
        return m9088(this.value);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        boolean z;
        Object obj;
        r0 r0Var = r0.f12632;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.value;
        if ((obj2 != null) && (!(obj2 instanceof p0))) {
            return m9088(obj2);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= SPIN_THRESHOLD_NANOS) {
            r0 r0Var2 = this.waiters;
            if (r0Var2 != r0Var) {
                z = true;
                r0 r0Var3 = new r0();
                do {
                    j0 j0Var = ATOMIC_HELPER;
                    j0Var.mo6177(r0Var3, r0Var2);
                    if (j0Var.mo6180(this, r0Var2, r0Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                                if ((obj != null) && (!(obj instanceof p0))) {
                                    break;
                                }
                                nanos = nanoTime - System.nanoTime();
                            } else {
                                m9089(r0Var3);
                                throw new InterruptedException();
                            }
                        } while (nanos >= SPIN_THRESHOLD_NANOS);
                        m9089(r0Var3);
                    } else {
                        r0Var2 = this.waiters;
                    }
                } while (r0Var2 != r0Var);
            }
            return m9088(this.value);
        }
        z = true;
        while (nanos > 0) {
            obj = this.value;
            if ((obj != null ? z : false) && (!(obj instanceof p0))) {
                return m9088(obj);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String s0Var = toString();
        String obj3 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj3.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + SPIN_THRESHOLD_NANOS < 0) {
            String concat = str.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            if (convert != 0 && nanos2 <= SPIN_THRESHOLD_NANOS) {
                z = false;
            }
            if (convert > 0) {
                String str2 = concat + convert + " " + lowerCase;
                if (z) {
                    str2 = str2.concat(",");
                }
                concat = str2.concat(" ");
            }
            if (z) {
                concat = concat + nanos2 + " nanoseconds ";
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(f30.m5296(str, " for ", s0Var));
    }

    public void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.value instanceof k0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r2 instanceof p0)) & (this.value != null);
    }

    public final void maybePropagateCancellationTo(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        Object obj = this.value;
        if (obj instanceof p0) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            la1 la1Var = ((p0) obj).f11430;
            return vs1.m9757(sb, la1Var == this ? "this future" : String.valueOf(la1Var), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean set(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!ATOMIC_HELPER.mo6178(this, null, obj)) {
            return false;
        }
        complete(this);
        return true;
    }

    public boolean setException(Throwable th) {
        if (!ATOMIC_HELPER.mo6178(this, null, new m0((Throwable) checkNotNull(th)))) {
            return false;
        }
        complete(this);
        return true;
    }

    public boolean setFuture(la1 la1Var) {
        m0 m0Var;
        checkNotNull(la1Var);
        Object obj = this.value;
        if (obj == null) {
            if (la1Var.isDone()) {
                if (!ATOMIC_HELPER.mo6178(this, null, getFutureValue(la1Var))) {
                    return false;
                }
                complete(this);
            } else {
                p0 p0Var = new p0(this, la1Var);
                if (ATOMIC_HELPER.mo6178(this, null, p0Var)) {
                    try {
                        la1Var.addListener(p0Var, g70.f5975);
                    } catch (Throwable th) {
                        try {
                            m0Var = new m0(th);
                        } catch (Throwable unused) {
                            m0Var = m0.f9280;
                        }
                        ATOMIC_HELPER.mo6178(this, p0Var, m0Var);
                    }
                } else {
                    obj = this.value;
                }
            }
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        la1Var.cancel(((k0) obj).f8079);
        return false;
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (!isCancelled()) {
            if (!isDone()) {
                try {
                    str = pendingToString();
                } catch (RuntimeException e) {
                    str = "Exception thrown from implementation: " + e.getClass();
                }
                if (str != null && !str.isEmpty()) {
                    vs1.m9756(sb, "PENDING, info=[", str, "]");
                    sb.append("]");
                    return sb.toString();
                }
                str2 = isDone() ? "CANCELLED" : "PENDING";
            }
            m9090(sb);
            sb.append("]");
            return sb.toString();
        }
        sb.append(str2);
        sb.append("]");
        return sb.toString();
    }

    public final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof k0) && ((k0) obj).f8079;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9089(r0 r0Var) {
        r0Var.f12634 = null;
        while (true) {
            r0 r0Var2 = this.waiters;
            if (r0Var2 != r0.f12632) {
                r0 r0Var3 = null;
                while (r0Var2 != null) {
                    r0 r0Var4 = r0Var2.f12633;
                    if (r0Var2.f12634 != null) {
                        r0Var3 = r0Var2;
                    } else if (r0Var3 != null) {
                        r0Var3.f12633 = r0Var4;
                        if (r0Var3.f12634 == null) {
                            break;
                        }
                    } else if (!ATOMIC_HELPER.mo6180(this, r0Var2, r0Var4)) {
                        break;
                    }
                    r0Var2 = r0Var4;
                }
                return;
            }
            return;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9090(StringBuilder sb) {
        String str;
        try {
            Object uninterruptibly = getUninterruptibly(this);
            sb.append("SUCCESS, result=[");
            sb.append(uninterruptibly == this ? "this future" : String.valueOf(uninterruptibly));
            sb.append("]");
        } catch (CancellationException unused) {
            str = "CANCELLED";
            sb.append(str);
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            str = " thrown from get()]";
            sb.append(str);
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }
}
