package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.LightningWebClient;
import com.aspsine.multithreaddownload.StringPair;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class wj implements n9 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15795;

    public /* synthetic */ wj(int i2) {
        this.f15795 = i2;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f15795;
        if (i2 == 0) {
            BrowserActivity.lambda$onDestroy$167((String) obj);
            return;
        }
        StringPair stringPair = (StringPair) obj;
        if (i2 != 1) {
            LightningWebClient.lambda$cacheCosmeticFiltersInfo$0(stringPair);
        } else {
            BrowserActivity.lambda$openLoginExternalBrowser$143(stringPair);
        }
    }
}
