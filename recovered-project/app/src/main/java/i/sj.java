package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class sj implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13496;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f13497;

    public /* synthetic */ sj(BrowserActivity browserActivity, int i2) {
        this.f13496 = i2;
        this.f13497 = browserActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f13496;
        BrowserActivity browserActivity = this.f13497;
        switch (i2) {
            case 0:
                browserActivity.lambda$buildHideElementPickerControls$94(view);
                return;
            case 1:
                browserActivity.lambda$initialize$19(view);
                return;
            case 2:
                browserActivity.lambda$initialize$20(view);
                return;
            case 3:
                browserActivity.lambda$initialize$21(view);
                return;
            case 4:
                browserActivity.showMenuItem(view);
                return;
            case 5:
                browserActivity.lambda$initialize$25(view);
                return;
            case 6:
                browserActivity.lambda$initialize$26(view);
                return;
            case 7:
                browserActivity.lambda$initialize$27(view);
                return;
            case 8:
                browserActivity.lambda$showHideElementFiltersOverlay$107(view);
                return;
            default:
                browserActivity.lambda$showHideElementFiltersOverlay$108(view);
                return;
        }
    }
}
