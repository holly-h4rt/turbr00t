package i;

import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t70 implements Executor {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final nx f13843;

    public t70(nx nxVar) {
        this.f13843 = nxVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        nx nxVar = this.f13843;
        vf0 vf0Var = vf0.f15229;
        if (ji.m6283(nxVar, vf0Var)) {
            ji.m6286(nxVar, vf0Var, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f13843.toString();
    }
}
