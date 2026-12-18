package i;

import acr.browser.lightning.view.ServiceWorkerDownloadBridge;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class rd2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12891;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ServiceWorkerDownloadBridge.Prepared f12892;

    public /* synthetic */ rd2(ServiceWorkerDownloadBridge.Prepared prepared, int i2) {
        this.f12891 = i2;
        this.f12892 = prepared;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f12891;
        ServiceWorkerDownloadBridge.Prepared prepared = this.f12892;
        if (i2 == 0) {
            ServiceWorkerDownloadBridge.Prepared.m2084(prepared);
        } else if (i2 != 1) {
            prepared.close();
        } else {
            ServiceWorkerDownloadBridge.Prepared.m2081(prepared);
        }
    }
}
