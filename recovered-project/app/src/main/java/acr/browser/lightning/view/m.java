package acr.browser.lightning.view;

import acr.browser.lightning.view.IDMDownloadListener;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f542;

    public /* synthetic */ m(int i2) {
        this.f542 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f542 != 0) {
            LightningChromeClient.m1924();
        } else {
            IDMDownloadListener.AnonymousClass3.lambda$onSuccess2$0();
        }
    }
}
