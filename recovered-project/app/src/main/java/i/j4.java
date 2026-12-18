package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class j4 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7552;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdblockerSourceManagementActivity f7553;

    public /* synthetic */ j4(AdblockerSourceManagementActivity adblockerSourceManagementActivity, int i2) {
        this.f7552 = i2;
        this.f7553 = adblockerSourceManagementActivity;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f7552;
        AdblockerSourceManagementActivity adblockerSourceManagementActivity = this.f7553;
        if (i2 != 0) {
            adblockerSourceManagementActivity.lambda$rebuildOrConfirmIfUnchanged$14(mi1Var, m30Var);
        } else {
            adblockerSourceManagementActivity.lambda$showResetDialog$3(mi1Var, m30Var);
        }
    }
}
