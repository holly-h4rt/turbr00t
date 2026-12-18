package i;

import android.content.DialogInterface;
import android.webkit.WebView;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class h40 implements DialogInterface.OnShowListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6452;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ WebView f6453;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f6454;

    public /* synthetic */ h40(WebView webView, String str, int i2) {
        this.f6452 = i2;
        this.f6453 = webView;
        this.f6454 = str;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i2 = this.f6452;
        String str = this.f6454;
        WebView webView = this.f6453;
        if (i2 != 0) {
            int i3 = MainActivity.f17890;
            ((mi1) dialogInterface).m7293(m30.f9337).setEnabled(false);
        }
        webView.loadUrl(str);
    }
}
