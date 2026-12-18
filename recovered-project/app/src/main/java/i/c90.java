package i;

import idm.internet.download.manager.DownloadService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class c90 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3610 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Runnable f3611;

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f3610;
        Runnable runnable = this.f3611;
        if (i2 == 0) {
            kr2 kr2Var = DownloadService.f17625;
        }
        try {
            runnable.run();
        } catch (Throwable unused) {
        }
    }
}
