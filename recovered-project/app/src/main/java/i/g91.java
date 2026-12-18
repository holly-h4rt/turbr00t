package i;

import acr.browser.lightning.view.LightningWebClient;
import android.webkit.WebView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class g91 implements n9 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ int f6010;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ ez2 f6011;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ String f6012;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ WebView f6013;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ LightningWebClient f6014;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ lz2 f6015;

    public /* synthetic */ g91(int i2, LightningWebClient lightningWebClient, WebView webView, ez2 ez2Var, lz2 lz2Var, String str) {
        this.f6014 = lightningWebClient;
        this.f6013 = webView;
        this.f6015 = lz2Var;
        this.f6012 = str;
        this.f6010 = i2;
        this.f6011 = ez2Var;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        this.f6014.lambda$applyCosmeticFiltersFromSnapshot$37(this.f6013, this.f6015, this.f6012, this.f6010, this.f6011, (String) obj);
    }
}
