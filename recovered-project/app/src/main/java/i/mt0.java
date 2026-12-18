package i;

import acr.browser.lightning.activity.HideElementFilterSourceActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class mt0 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9832;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ HideElementFilterSourceActivity f9833;

    public /* synthetic */ mt0(HideElementFilterSourceActivity hideElementFilterSourceActivity, int i2) {
        this.f9832 = i2;
        this.f9833 = hideElementFilterSourceActivity;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f9832;
        HideElementFilterSourceActivity hideElementFilterSourceActivity = this.f9833;
        if (i2 != 0) {
            hideElementFilterSourceActivity.lambda$deleteAllRecords$15(mi1Var, m30Var);
        } else {
            hideElementFilterSourceActivity.lambda$showHideElementFilterSourceAddCombinedInfo$9(mi1Var, m30Var);
        }
    }
}
