package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.LightningView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class qj implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12330;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f12331;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ LightningView f12332;

    public /* synthetic */ qj(BrowserActivity browserActivity, LightningView lightningView, int i2) {
        this.f12330 = i2;
        this.f12331 = browserActivity;
        this.f12332 = lightningView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f12330;
        LightningView lightningView = this.f12332;
        BrowserActivity browserActivity = this.f12331;
        if (i2 == 0) {
            browserActivity.lambda$openGrabber$135(lightningView);
        } else if (i2 != 1) {
            browserActivity.lambda$onBackPressed$164(lightningView);
        } else {
            browserActivity.lambda$updateSSlState$168(lightningView);
        }
    }
}
