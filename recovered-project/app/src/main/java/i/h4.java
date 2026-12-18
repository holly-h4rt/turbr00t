package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class h4 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6450;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdblockerSourceManagementActivity f6451;

    public /* synthetic */ h4(AdblockerSourceManagementActivity adblockerSourceManagementActivity, int i2) {
        this.f6450 = i2;
        this.f6451 = adblockerSourceManagementActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f6450;
        AdblockerSourceManagementActivity adblockerSourceManagementActivity = this.f6451;
        if (i2 == 0) {
            adblockerSourceManagementActivity.lambda$onCreate$1(view);
        } else if (i2 != 1) {
            adblockerSourceManagementActivity.lambda$onCreate$0(view);
        } else {
            adblockerSourceManagementActivity.lambda$showAddOrEditFiltersDialog$7(view);
        }
    }
}
