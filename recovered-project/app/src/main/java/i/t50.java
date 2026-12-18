package i;

import android.webkit.WebView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class t50 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13812;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ WebView f13813;

    public /* synthetic */ t50(WebView webView, int i2) {
        this.f13812 = i2;
        this.f13813 = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f13812;
        WebView webView = this.f13813;
        if (i2 == 0 || i2 == 1) {
            webView.setVisibility(0);
        } else if (i2 != 2) {
            webView.reload();
        } else {
            webView.reload();
        }
    }
}
