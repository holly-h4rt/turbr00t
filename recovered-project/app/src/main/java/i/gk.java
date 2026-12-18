package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.dialog.BrowserDialog;
import acr.browser.lightning.dialog.DataUsageDialog;
import android.content.DialogInterface;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class gk implements DialogInterface.OnShowListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6208;

    public /* synthetic */ gk(int i2) {
        this.f6208 = i2;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i2 = this.f6208;
        if (i2 == 0) {
            BrowserActivity.lambda$initialize$24(dialogInterface);
        } else if (i2 != 1) {
            DataUsageDialog.m1464(dialogInterface);
        } else {
            BrowserDialog.m1442(dialogInterface);
        }
    }
}
