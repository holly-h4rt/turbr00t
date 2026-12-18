package i;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c22 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final cn f3532;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public volatile AtomicInteger f3533;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ f22 f3534;

    public c22(f22 f22Var, cn cnVar) {
        cnVar.getClass();
        this.f3534 = f22Var;
        this.f3532 = cnVar;
        this.f3533 = new AtomicInteger(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String concat = "OkHttp ".concat(((tw0) this.f3534.f5335.f9495).m9398());
        f22 f22Var = this.f3534;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(concat);
        try {
            f22Var.f5336.m7646();
            boolean z = false;
            try {
                try {
                } finally {
                    p7 p7Var = f22Var.f5334.f13028;
                    p7Var.getClass();
                    p7.m8077(p7Var, null, null, this, 3);
                }
            } catch (IOException e) {
                e = e;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.f3532.onResponse(f22Var, f22Var.m5261());
            } catch (IOException e2) {
                e = e2;
                z = true;
                if (z) {
                    Logger logger = lv1.f9168;
                    lv1 lv1Var = lv1.f9169;
                    StringBuilder sb = new StringBuilder();
                    vs1.m9756(sb, f22Var.O ? "canceled " : "", "call", " to ");
                    sb.append(((tw0) f22Var.f5335.f9495).m9398());
                    lv1Var.mo3671(4, "Callback failure for ".concat(sb.toString()));
                } else {
                    this.f3532.onFailure(f22Var, e);
                }
            } catch (Throwable th2) {
                th = th2;
                z = true;
                f22Var.m5268();
                if (!z) {
                    IOException iOException = new IOException("canceled due to " + th);
                    iOException.initCause(th);
                    this.f3532.onFailure(f22Var, iOException);
                }
                if (!(th instanceof InterruptedException)) {
                    throw th;
                }
                Thread.currentThread().interrupt();
            }
        } finally {
            currentThread.setName(name);
        }
    }
}
