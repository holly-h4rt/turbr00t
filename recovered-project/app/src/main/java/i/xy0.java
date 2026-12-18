package i;

import acr.browser.lightning.view.LightningView;
import android.content.DialogInterface;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class xy0 extends WebViewClient {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ DialogInterface f16452;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f16453;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f16454;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f16455;

    public /* synthetic */ xy0(Object obj, Object obj2, DialogInterface dialogInterface, int i2) {
        this.f16454 = i2;
        this.f16453 = obj;
        this.f16455 = obj2;
        this.f16452 = dialogInterface;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        int i2 = this.f16454;
        m30 m30Var = m30.f9337;
        DialogInterface dialogInterface = this.f16452;
        Object obj = this.f16455;
        Object obj2 = this.f16453;
        try {
            if (i2 == 0) {
                try {
                    ((MaterialProgressBar) obj2).setVisibility(8);
                    ((WebView) obj).setVisibility(0);
                } catch (Exception unused) {
                }
                ((mi1) dialogInterface).m7293(m30Var).setEnabled(true);
            } else if (i2 != 1) {
                super.onPageFinished(webView, str);
                ((LightningView) obj2).loadUrl((String) obj);
                dialogInterface.dismiss();
            } else {
                WebView webView2 = (WebView) obj;
                try {
                    ((MaterialProgressBar) obj2).setVisibility(8);
                    webView2.setVisibility(0);
                    ((mi1) dialogInterface).m7293(m30Var).setEnabled(webView2.canGoBack());
                } catch (Exception unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        if (this.f16454 == 2) {
            String str3 = (String) this.f16455;
            try {
                if (str2.equals(webView.getUrl()) || str2.equals(str3)) {
                    ((LightningView) this.f16453).loadUrl(str3);
                    this.f16452.dismiss();
                }
            } catch (Throwable unused) {
            }
        }
        super.onReceivedError(webView, i2, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (this.f16454 == 2) {
            String str = (String) this.f16455;
            try {
                String uri = webResourceRequest.getUrl().toString();
                if (uri.equals(webView.getUrl()) || uri.equals(str)) {
                    ((LightningView) this.f16453).loadUrl(str);
                    this.f16452.dismiss();
                }
            } catch (Throwable unused) {
            }
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }
}
