package i;

import acr.browser.lightning.view.PinchWebview;
import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j50 extends WebViewClient {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ SwipeRefreshLayout f7599;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ PinchWebview f7600;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ boolean f7601;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f7602;

    public j50(boolean z, PinchWebview pinchWebview, MaterialProgressBar materialProgressBar, SwipeRefreshLayout swipeRefreshLayout) {
        this.f7601 = z;
        this.f7600 = pinchWebview;
        this.f7602 = materialProgressBar;
        this.f7599 = swipeRefreshLayout;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        try {
            this.f7602.setVisibility(8);
        } catch (Exception unused) {
        }
        try {
            this.f7599.setRefreshing(false);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        rz0.m8947(webView);
        super.onPageStarted(webView, str, bitmap);
        if (!this.f7601) {
            rz0.m8940(webView, "(function(){try {if(document) {if(document.querySelector('img, audio, video') !== null && document.querySelector('div') === null) {var body = document.querySelector('body');body.style.backgroundColor = '#00000000';}}} catch(err13){} })();", null);
        }
        PinchWebview pinchWebview = this.f7600;
        pinchWebview.postDelayed(new g50(pinchWebview, 1), 50L);
    }
}
