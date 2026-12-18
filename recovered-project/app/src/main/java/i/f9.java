package i;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;
import android.webkit.WebView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f9 extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5438;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ WebView f5439;

    public /* synthetic */ f9(WebView webView, int i2) {
        this.f5438 = i2;
        this.f5439 = webView;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        WebView webView = this.f5439;
        try {
            webView.stopLoading();
            webView.onPause();
            webView.clearHistory();
            webView.setVisibility(8);
            webView.removeAllViews();
            webView.destroyDrawingCache();
            webView.destroy();
        } catch (Throwable unused) {
        }
    }
}
