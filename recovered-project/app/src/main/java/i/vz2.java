package i;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vz2 extends WebChromeClient {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f15496;

    public vz2(MaterialProgressBar materialProgressBar) {
        this.f15496 = materialProgressBar;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i2) {
        super.onProgressChanged(webView, i2);
        if (i2 >= 100) {
            this.f15496.setVisibility(8);
        }
    }
}
