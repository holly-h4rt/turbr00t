package i;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z7 implements Executor {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Executor f17166;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17167;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayDeque f17168;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Object f17169;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Runnable f17170;

    public z7(a8 a8Var) {
        this.f17167 = 0;
        this.f17169 = new Object();
        this.f17168 = new ArrayDeque();
        this.f17166 = a8Var;
    }

    public z7(Executor executor) {
        this.f17167 = 1;
        executor.getClass();
        this.f17166 = executor;
        this.f17168 = new ArrayDeque();
        this.f17169 = new Object();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (this.f17167 == 0) {
            synchronized (this.f17169) {
                this.f17168.add(new z4(1, this, runnable));
                if (this.f17170 == null) {
                    m10332();
                }
            }
            return;
        }
        runnable.getClass();
        synchronized (this.f17169) {
            this.f17168.offer(new bt1(18, runnable, this));
            if (this.f17170 == null) {
                m10332();
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10332() {
        int i2 = this.f17167;
        synchronized (this.f17169) {
            if (i2 == 0) {
                Runnable runnable = (Runnable) this.f17168.poll();
                this.f17170 = runnable;
                if (runnable != null) {
                    ((a8) this.f17166).execute(runnable);
                }
                return;
            }
            Object poll = this.f17168.poll();
            Runnable runnable2 = (Runnable) poll;
            this.f17170 = runnable2;
            if (poll != null) {
                this.f17166.execute(runnable2);
            }
        }
    }
}
