package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class cj implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3740;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f3741;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f3742;

    public /* synthetic */ cj(BrowserActivity browserActivity, String str, int i2) {
        this.f3740 = i2;
        this.f3741 = browserActivity;
        this.f3742 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f3740;
        String str = this.f3742;
        BrowserActivity browserActivity = this.f3741;
        if (i2 != 0) {
            browserActivity.lambda$showHideElementFiltersOverlay$102(str, view);
        } else {
            browserActivity.lambda$configureHideElementButton$92(str, view);
        }
    }
}
