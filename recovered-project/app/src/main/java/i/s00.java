package i;

import acr.browser.lightning.dialog.DataUsageDialog;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class s00 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13256;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DataUsageDialog f13257;

    public /* synthetic */ s00(DataUsageDialog dataUsageDialog, int i2) {
        this.f13256 = i2;
        this.f13257 = dataUsageDialog;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f13256;
        DataUsageDialog dataUsageDialog = this.f13257;
        if (i2 != 0) {
            dataUsageDialog.lambda$show$17(mi1Var, m30Var);
        } else {
            dataUsageDialog.lambda$show$1("idm.app.mobiledatausageplugin", mi1Var, m30Var);
        }
    }
}
