package i;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wz2 extends WebViewClient {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ xz2 f15959;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f15960;

    public wz2(xz2 xz2Var, MaterialProgressBar materialProgressBar) {
        this.f15959 = xz2Var;
        this.f15960 = materialProgressBar;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.f15960.setVisibility(8);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.f15960.setVisibility(0);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String uri = webResourceRequest.getUrl().toString();
        boolean startsWith = uri.startsWith("permissions://");
        xz2 xz2Var = this.f15959;
        if (startsWith) {
            mm mmVar = xz2Var.f16465;
            if (mmVar != null) {
                mmVar.m7298(xz2Var.f16464);
            }
        } else {
            xz2.m9960(xz2Var, uri);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        xz2 xz2Var = this.f15959;
        if (str == null || !str.startsWith("permissions://")) {
            xz2.m9960(xz2Var, str);
        } else {
            mm mmVar = xz2Var.f16465;
            if (mmVar != null) {
                mmVar.m7298(xz2Var.f16464);
            }
        }
        return true;
    }
}
