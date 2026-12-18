package i;

import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.browser.BrowserPresenter;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.LightningWebClient;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class i91 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f7101;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7102 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f7103;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f7104;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f7105;

    public /* synthetic */ i91(MediaController mediaController, LightningView lightningView, EWebView eWebView, boolean z) {
        this.f7105 = mediaController;
        this.f7104 = lightningView;
        this.f7101 = eWebView;
        this.f7103 = z;
    }

    public /* synthetic */ i91(LightningWebClient lightningWebClient, mi1 mi1Var, boolean z, BrowserPresenter browserPresenter) {
        this.f7105 = lightningWebClient;
        this.f7104 = mi1Var;
        this.f7103 = z;
        this.f7101 = browserPresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f7102;
        boolean z = this.f7103;
        Object obj = this.f7101;
        Object obj2 = this.f7104;
        Object obj3 = this.f7105;
        if (i2 != 0) {
            ((MediaController) obj3).lambda$onCurrentTabChanged$20((LightningView) obj2, (EWebView) obj, z);
        } else {
            ((LightningWebClient) obj3).lambda$onRenderProcessGone$30((mi1) obj2, z, (BrowserPresenter) obj);
        }
    }
}
