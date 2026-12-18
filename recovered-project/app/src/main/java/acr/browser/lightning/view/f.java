package acr.browser.lightning.view;

import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.ServiceWorkerDownloadBridge;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f504;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f505;

    public /* synthetic */ f(Object obj, int i2) {
        this.f504 = i2;
        this.f505 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f504;
        Object obj = this.f505;
        if (i2 == 0) {
            IDMDownloadListener.AnonymousClass10.AnonymousClass1.m1829((IDMDownloadListener.AnonymousClass10.AnonymousClass1) obj);
            return;
        }
        if (i2 == 1) {
            IDMDownloadListener.AnonymousClass11.AnonymousClass2.m1848((IDMDownloadListener.AnonymousClass11.AnonymousClass2) obj);
            return;
        }
        if (i2 == 2) {
            IDMDownloadListener.AnonymousClass4.m1852((CharSequence) obj);
            return;
        }
        if (i2 == 3) {
            IDMDownloadListener.Connect.m1856((IDMDownloadListener.Connect) obj);
        } else if (i2 != 4) {
            ((ServiceWorkerDownloadBridge.DirectContext) obj).close();
        } else {
            IDMDownloadListener.SaveBlobTask.m1861((IDMDownloadListener.SaveBlobTask) obj);
        }
    }
}
