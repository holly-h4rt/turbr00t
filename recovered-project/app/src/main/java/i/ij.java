package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.LightningView;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ij implements n9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f7286;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7287;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ LightningView f7288;

    public /* synthetic */ ij(BrowserActivity browserActivity, LightningView lightningView, int i2) {
        this.f7287 = i2;
        this.f7286 = browserActivity;
        this.f7288 = lightningView;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f7287;
        LightningView lightningView = this.f7288;
        BrowserActivity browserActivity = this.f7286;
        if (i2 != 0) {
            browserActivity.lambda$previewHideElementSelectedFilter$97(lightningView, (JSONObject) obj);
        } else {
            browserActivity.lambda$showDownloadDialogList$42(lightningView, (ck1) obj);
        }
    }
}
