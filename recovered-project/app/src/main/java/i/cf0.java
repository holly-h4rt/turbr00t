package i;

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cf0 extends qe3 {

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ qe3 f3697;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ ThreadPoolExecutor f3698;

    public cf0(qe3 qe3Var, ThreadPoolExecutor threadPoolExecutor) {
        this.f3697 = qe3Var;
        this.f3698 = threadPoolExecutor;
    }

    @Override // i.qe3
    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final void mo3959(p7 p7Var) {
        ThreadPoolExecutor threadPoolExecutor = this.f3698;
        try {
            this.f3697.mo3959(p7Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // i.qe3
    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final void mo3960(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f3698;
        try {
            this.f3697.mo3960(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
