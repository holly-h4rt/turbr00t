package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.utils.BrowserTabGrabberInfo;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class yj implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16774;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserTabGrabberInfo f16775;

    public /* synthetic */ yj(BrowserTabGrabberInfo browserTabGrabberInfo, int i2) {
        this.f16774 = i2;
        this.f16775 = browserTabGrabberInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f16774;
        BrowserTabGrabberInfo browserTabGrabberInfo = this.f16775;
        if (i2 == 0) {
            BrowserActivity.lambda$openAllPageSources$75(browserTabGrabberInfo);
        } else if (i2 != 1) {
            BrowserActivity.lambda$processGrabber$63(browserTabGrabberInfo);
        } else {
            BrowserActivity.lambda$processGrabber$62(browserTabGrabberInfo);
        }
    }
}
