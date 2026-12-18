package i;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class u50 extends WebViewClient {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f14445;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f14446;

    public /* synthetic */ u50(Object obj, int i2) {
        this.f14446 = i2;
        this.f14445 = obj;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        WebView webView2;
        t50 t50Var;
        int i2 = this.f14446;
        Object obj = this.f14445;
        if (i2 == 0) {
            webView2 = (WebView) obj;
            t50Var = new t50(webView2, 0);
        } else {
            if (i2 != 1) {
                z13 z13Var = (z13) obj;
                WebView webView3 = z13Var.f17090;
                if (z13Var.f17093 || z13Var.f17091 || webView3 == null) {
                    return;
                }
                z13Var.f17091 = true;
                try {
                    webView3.evaluateJavascript(z13Var.f17095, new h91(z13Var, 2));
                    return;
                } catch (Throwable unused) {
                    z13Var.m10287(null);
                    return;
                }
            }
            webView2 = (WebView) obj;
            t50Var = new t50(webView2, 1);
        }
        webView2.postDelayed(t50Var, 50L);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (this.f14446 != 2) {
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        ((z13) this.f14445).m10287(null);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (this.f14446 != 2) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        return true;
    }
}
