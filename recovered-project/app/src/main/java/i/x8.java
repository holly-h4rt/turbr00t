package i;

import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class x8 implements Executor {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16124;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (this.f16124 != 0) {
            runnable.run();
        } else {
            y8.m10053().f16627.f9331.execute(runnable);
        }
    }
}
