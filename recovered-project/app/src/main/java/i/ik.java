package i;

import acr.browser.lightning.activity.BrowserActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ik implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7293;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f7294;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f7295;

    public /* synthetic */ ik(BrowserActivity browserActivity, String str, int i2) {
        this.f7293 = i2;
        this.f7294 = browserActivity;
        this.f7295 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f7293;
        String str = this.f7295;
        BrowserActivity browserActivity = this.f7294;
        if (i2 != 0) {
            browserActivity.lambda$saveHideElementFilter$100(str);
        } else {
            browserActivity.lambda$deleteHideElementFilters$111(str);
        }
    }
}
