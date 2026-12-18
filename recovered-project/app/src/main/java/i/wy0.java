package i;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wy0 extends WebChromeClient {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ WebView f15941;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f15942;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ mi1 f15943;

    public wy0(MaterialProgressBar materialProgressBar, WebView webView, mi1 mi1Var) {
        this.f15942 = materialProgressBar;
        this.f15941 = webView;
        this.f15943 = mi1Var;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i2) {
        super.onProgressChanged(webView, i2);
        if (i2 >= 100) {
            try {
                this.f15942.setVisibility(8);
                this.f15941.setVisibility(0);
            } catch (Exception unused) {
            }
            try {
                this.f15943.m7293(m30.f9337).setEnabled(true);
            } catch (Throwable unused2) {
            }
        }
    }
}
