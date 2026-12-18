package i;

import idm.internet.download.manager.DownloadService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class j90 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7641;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ l90 f7642;

    public /* synthetic */ j90(l90 l90Var, int i2) {
        this.f7641 = i2;
        this.f7642 = l90Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadService downloadService;
        int i2 = this.f7641;
        l90 l90Var = this.f7642;
        try {
            if (i2 != 0) {
                downloadService = l90Var.f8881;
                if (i2 == 1) {
                    downloadService.O.decrementAndGet();
                    if (downloadService.f17641.size() != 0 || downloadService.f17643.m10272() != 0) {
                        return;
                    }
                } else if (i2 == 2) {
                    downloadService.O.decrementAndGet();
                    if (downloadService.f17641.size() != 0 || downloadService.f17643.m10272() != 0) {
                        return;
                    }
                } else if (i2 != 3) {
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
            } else {
                downloadService = l90Var.f8881;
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
