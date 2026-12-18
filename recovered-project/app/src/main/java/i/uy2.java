package i;

import acr.browser.lightning.view.WebKitFlavorCompat;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uy2 implements WebKitFlavorCompat.JavaScriptCallback {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ r41 f14923;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ az2 f14924;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ lz2 f14925;

    public uy2(lz2 lz2Var, az2 az2Var, r41 r41Var) {
        this.f14925 = lz2Var;
        this.f14924 = az2Var;
        this.f14923 = r41Var;
    }

    @Override // acr.browser.lightning.view.WebKitFlavorCompat.JavaScriptCallback
    public final void onError(boolean z, Throwable th) {
        az2 az2Var = this.f14924;
        String str = az2Var.f2930;
        if (!z) {
            "Combined document-start source failed for ".concat(az2Var.f2931 ? "main frame" : "child frame");
            return;
        }
        lz2 lz2Var = this.f14925;
        if (lz2Var.f9237.remove(str, az2Var)) {
            lz2Var.f9254.unregisterUserscriptMenuItemsForFrame(str);
        }
    }

    @Override // acr.browser.lightning.view.WebKitFlavorCompat.JavaScriptCallback
    public final void onResult(String str) {
        this.f14925.m7115(this.f14924, this.f14923, str);
    }
}
