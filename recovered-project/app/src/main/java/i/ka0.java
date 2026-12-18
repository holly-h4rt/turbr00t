package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ka0 extends ThreadPoolExecutor implements AutoCloseable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ ma0 f8298;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka0(ma0 ma0Var, LinkedBlockingQueue linkedBlockingQueue, ia0 ia0Var) {
        super(0, 1, 15L, TimeUnit.SECONDS, linkedBlockingQueue, ia0Var);
        this.f8298 = ma0Var;
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean isTerminated;
        if (this == ForkJoinPool.commonPool() || (isTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z = false;
        while (!isTerminated) {
            try {
                isTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void terminated() {
        ArrayList arrayList;
        ma0 ma0Var = this.f8298;
        synchronized (ma0Var) {
            ma0Var.f9504 = true;
            arrayList = new ArrayList(ma0Var.f9505);
            ma0Var.f9505.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
