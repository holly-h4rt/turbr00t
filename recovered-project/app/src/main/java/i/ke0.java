package i;

import acr.browser.lightning.view.WebViewTextFindListener;
import android.webkit.WebView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ke0 implements WebView.FindListener {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ WebViewTextFindListener f8363;

    public /* synthetic */ ke0(WebViewTextFindListener webViewTextFindListener) {
        this.f8363 = webViewTextFindListener;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i2, int i3, boolean z) {
        this.f8363.onFindResultReceived(i2, i3, z);
    }
}
