package i;

import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a8 implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        new Thread(runnable).start();
    }
}
