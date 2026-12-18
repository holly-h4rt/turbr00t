package i;

import acr.browser.lightning.activity.BrowserActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class uj implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14718;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f14719;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f14720;

    public /* synthetic */ uj(BrowserActivity browserActivity, int i2, int i3) {
        this.f14718 = i3;
        this.f14719 = browserActivity;
        this.f14720 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14718;
        int i3 = this.f14720;
        BrowserActivity browserActivity = this.f14719;
        if (i2 == 0) {
            browserActivity.lambda$showCloseDialog$151(i3);
            return;
        }
        if (i2 == 1) {
            browserActivity.lambda$showCloseDialog$152(i3);
        } else if (i2 != 2) {
            browserActivity.lambda$showCapturedDownloadList$188(i3);
        } else {
            browserActivity.lambda$showCloseDialog$156(i3);
        }
    }
}
