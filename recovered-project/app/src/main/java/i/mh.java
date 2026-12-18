package i;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mh implements Executor {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9629;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f9630;

    public mh(int i2) {
        this.f9629 = i2;
        this.f9630 = i2 != 1 ? new Handler(Looper.getMainLooper()) : new Handler(Looper.getMainLooper());
    }

    public mh(Handler handler) {
        this.f9629 = 3;
        handler.getClass();
        this.f9630 = handler;
    }

    public /* synthetic */ mh(Object obj, int i2) {
        this.f9629 = i2;
        this.f9630 = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i2 = this.f9629;
        Object obj = this.f9630;
        if (i2 != 0 && i2 != 1) {
            if (i2 == 2) {
                Handler handler = (Handler) obj;
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            }
            if (i2 == 3) {
                Handler handler2 = (Handler) obj;
                runnable.getClass();
                if (handler2.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler2 + " is shutting down");
            }
            obj = ((rr) obj).f13006;
        }
        ((Handler) obj).post(runnable);
    }
}
