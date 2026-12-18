package acr.browser.lightning.view;

import acr.browser.lightning.view.JSInterface;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f554;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f555;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f556;

    public /* synthetic */ t(int i2, Object obj, Object obj2) {
        this.f554 = i2;
        this.f555 = obj;
        this.f556 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f554;
        Object obj = this.f556;
        Object obj2 = this.f555;
        if (i2 == 0) {
            ((LightningChromeClient) obj2).lambda$handleDRMRequest$8((String) obj);
        } else if (i2 != 1) {
            ((JSInterface.BlobExecutor.BlobQueue) obj2).lambda$scheduleNext$1((JSInterface.BlobExecutor.BlobTask) obj);
        } else {
            ((LightningChromeClient) obj2).lambda$handleDRMRequest$11((String) obj);
        }
    }
}
