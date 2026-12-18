package i;

import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k50 extends WebChromeClient {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f8213;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f8214;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ ViewGroup f8215;

    public /* synthetic */ k50(MaterialProgressBar materialProgressBar, ViewGroup viewGroup, int i2) {
        this.f8214 = i2;
        this.f8213 = materialProgressBar;
        this.f8215 = viewGroup;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i2) {
        int i3 = this.f8214;
        ViewGroup viewGroup = this.f8215;
        MaterialProgressBar materialProgressBar = this.f8213;
        super.onProgressChanged(webView, i2);
        if (i3 != 0) {
            if (i2 >= 100) {
                try {
                    materialProgressBar.setVisibility(8);
                    ((WebView) viewGroup).setVisibility(0);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            return;
        }
        try {
            rz0.m8942(webView, d43.m4508(webView.getUrl()), null, null);
        } catch (Throwable unused2) {
        }
        if (i2 >= 100) {
            try {
                materialProgressBar.setVisibility(8);
            } catch (Exception unused3) {
            }
            ((SwipeRefreshLayout) viewGroup).setRefreshing(false);
        }
    }
}
