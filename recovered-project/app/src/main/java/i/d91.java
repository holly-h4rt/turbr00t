package i;

import acr.browser.lightning.view.LightningWebClient;
import android.webkit.WebView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class d91 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4297 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningWebClient f4298;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ WebView f4299;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f4300;

    public /* synthetic */ d91(LightningWebClient lightningWebClient, WebView webView, String str) {
        this.f4298 = lightningWebClient;
        this.f4299 = webView;
        this.f4300 = str;
    }

    public /* synthetic */ d91(LightningWebClient lightningWebClient, String str, WebView webView) {
        this.f4298 = lightningWebClient;
        this.f4300 = str;
        this.f4299 = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f4297;
        WebView webView = this.f4299;
        String str = this.f4300;
        LightningWebClient lightningWebClient = this.f4298;
        if (i2 != 0) {
            LightningWebClient.m2032(lightningWebClient, webView, str);
        } else {
            LightningWebClient.m2044(lightningWebClient, webView, str);
        }
    }
}
