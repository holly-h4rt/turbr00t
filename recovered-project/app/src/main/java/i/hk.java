package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.LightningWebClient;
import android.view.View;
import android.webkit.WebView;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class hk implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f6675;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ View f6676;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f6677;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6678 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f6679;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f6680;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f6681;

    public /* synthetic */ hk(int i2, LightningWebClient lightningWebClient, WebView webView, ez2 ez2Var, lz2 lz2Var, String str) {
        this.f6680 = lightningWebClient;
        this.f6675 = lz2Var;
        this.f6679 = str;
        this.f6681 = i2;
        this.f6676 = webView;
        this.f6677 = ez2Var;
    }

    public /* synthetic */ hk(BrowserActivity browserActivity, MaterialBetterSpinner materialBetterSpinner, MaterialBetterSpinner materialBetterSpinner2, MaterialBetterSpinner materialBetterSpinner3, int i2, String str) {
        this.f6680 = browserActivity;
        this.f6675 = materialBetterSpinner;
        this.f6676 = materialBetterSpinner2;
        this.f6677 = materialBetterSpinner3;
        this.f6681 = i2;
        this.f6679 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6678;
        Object obj = this.f6677;
        View view = this.f6676;
        Object obj2 = this.f6675;
        Object obj3 = this.f6680;
        if (i2 == 0) {
            ((BrowserActivity) obj3).lambda$openSearchEngineDialog$81((MaterialBetterSpinner) obj2, (MaterialBetterSpinner) view, (MaterialBetterSpinner) obj, this.f6681, this.f6679);
            return;
        }
        int i3 = this.f6681;
        ((LightningWebClient) obj3).lambda$applyCosmeticFiltersFromSnapshot$38((lz2) obj2, this.f6679, i3, (WebView) view, (ez2) obj);
    }
}
