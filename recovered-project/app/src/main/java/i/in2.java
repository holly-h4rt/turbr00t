package i;

import java.util.concurrent.ExecutionException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class in2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7354;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final la1 f7355;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final qn f7356;

    public /* synthetic */ in2(la1 la1Var, qn qnVar, int i2) {
        this.f7354 = i2;
        this.f7355 = la1Var;
        this.f7356 = qnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a62 a62Var;
        Object obj;
        int i2 = this.f7354;
        qn qnVar = this.f7356;
        la1 la1Var = this.f7355;
        if (i2 != 0) {
            if (!la1Var.isCancelled()) {
                try {
                    qnVar.resumeWith(s0.getUninterruptibly(la1Var));
                    return;
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        a62Var = new a62(cause);
                        qnVar.resumeWith(a62Var);
                        return;
                    } else {
                        NullPointerException nullPointerException = new NullPointerException();
                        y21.m10011(nullPointerException, y21.class.getName());
                        throw nullPointerException;
                    }
                }
            }
        } else if (!la1Var.isCancelled()) {
            boolean z = false;
            while (true) {
                try {
                    try {
                        obj = la1Var.get();
                        break;
                    } catch (InterruptedException unused) {
                        z = true;
                    } catch (Throwable th) {
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (ExecutionException e2) {
                    Throwable cause2 = e2.getCause();
                    cause2.getClass();
                    a62Var = new a62(cause2);
                    qnVar.resumeWith(a62Var);
                    return;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            qnVar.resumeWith(obj);
            return;
        }
        qnVar.m8666(null);
    }
}
