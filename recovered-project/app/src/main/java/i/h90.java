package i;

import idm.internet.download.manager.DownloadService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class h90 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6520;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ i90 f6521;

    public /* synthetic */ h90(i90 i90Var, int i2) {
        this.f6520 = i2;
        this.f6521 = i90Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6520;
        DownloadService downloadService = this.f6521.f7097;
        try {
            if (i2 == 0) {
                downloadService.O.decrementAndGet();
                if (downloadService.f17641.size() != 0 || downloadService.f17643.m10272() != 0) {
                    return;
                }
            } else if (i2 != 1) {
                downloadService.O.decrementAndGet();
                if (downloadService.f17641.size() != 0 || downloadService.f17643.m10272() != 0) {
                    return;
                }
            } else {
                downloadService.O.decrementAndGet();
                if (downloadService.f17641.size() != 0 || downloadService.f17643.m10272() != 0) {
                    return;
                }
            }
            downloadService.m10693();
        } catch (Throwable unused) {
        }
    }
}
