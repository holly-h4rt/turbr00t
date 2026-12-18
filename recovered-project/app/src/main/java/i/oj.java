package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class oj implements DialogInterface.OnShowListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f10744;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10745;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f10746;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ View f10747;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f10748;

    public /* synthetic */ oj(KeyEvent.Callback callback, Object obj, View view, Object obj2, int i2) {
        this.f10745 = i2;
        this.f10746 = callback;
        this.f10748 = obj;
        this.f10747 = view;
        this.f10744 = obj2;
    }

    public /* synthetic */ oj(View view, Activity activity, WebView webView, vy0 vy0Var, String str) {
        this.f10745 = 2;
        this.f10747 = view;
        this.f10746 = activity;
        this.f10748 = webView;
        this.f10744 = str;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i2 = this.f10745;
        Object obj = this.f10744;
        Object obj2 = this.f10748;
        KeyEvent.Callback callback = this.f10746;
        View view = this.f10747;
        if (i2 == 0) {
            ((BrowserActivity) callback).lambda$showAddDialog$199((MaterialEditText) obj2, view, (mi1) obj, dialogInterface);
            return;
        }
        int i3 = 1;
        if (i2 != 1) {
            view.findViewById(R.id.set_token_manually).setOnClickListener(new r60(11, (Activity) callback, dialogInterface));
            ((mi1) dialogInterface).m7293(m30.f9337).setEnabled(false);
            ((WebView) obj2).loadUrl((String) obj);
            return;
        }
        LightningView lightningView = (LightningView) obj2;
        WebView webView = (WebView) view;
        String str = (String) obj;
        ((MaterialProgressBar) callback).setVisibility(0);
        lightningView.stopLoading();
        webView.setWebViewClient(new xy0(lightningView, str, dialogInterface, 2));
        webView.setWebChromeClient(new WebChromeClient());
        webView.setDownloadListener(new z8(i3));
        webView.loadUrl(str);
    }
}
