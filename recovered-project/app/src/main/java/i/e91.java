package i;

import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.view.LightningWebClient;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class e91 implements AdBlock.ResourceTypeHintWaiter {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ String f4934;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ int f4935;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ LightningWebClient f4936;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f4937;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ lz2 f4938;

    public /* synthetic */ e91(LightningWebClient lightningWebClient, lz2 lz2Var, int i2, String str, int i3) {
        this.f4937 = i3;
        this.f4936 = lightningWebClient;
        this.f4938 = lz2Var;
        this.f4935 = i2;
        this.f4934 = str;
    }

    @Override // acr.browser.lightning.utils.AdBlock.ResourceTypeHintWaiter
    public final u02 awaitHint() {
        u02 lambda$shouldInterceptRequest$3;
        u02 lambda$shouldInterceptRequest$2;
        int i2 = this.f4937;
        String str = this.f4934;
        int i3 = this.f4935;
        lz2 lz2Var = this.f4938;
        LightningWebClient lightningWebClient = this.f4936;
        if (i2 != 0) {
            lambda$shouldInterceptRequest$2 = lightningWebClient.lambda$shouldInterceptRequest$2(lz2Var, i3, str);
            return lambda$shouldInterceptRequest$2;
        }
        lambda$shouldInterceptRequest$3 = lightningWebClient.lambda$shouldInterceptRequest$3(lz2Var, i3, str);
        return lambda$shouldInterceptRequest$3;
    }
}
