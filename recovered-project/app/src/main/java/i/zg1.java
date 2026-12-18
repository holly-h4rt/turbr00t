package i;

import acr.browser.lightning.activity.ManualFilterSourceActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class zg1 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17311;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ManualFilterSourceActivity f17312;

    public /* synthetic */ zg1(ManualFilterSourceActivity manualFilterSourceActivity, int i2) {
        this.f17311 = i2;
        this.f17312 = manualFilterSourceActivity;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f17311;
        ManualFilterSourceActivity manualFilterSourceActivity = this.f17312;
        if (i2 == 0) {
            manualFilterSourceActivity.lambda$showManualFilterSourceAddCombinedInfo$4(mi1Var, m30Var);
        } else if (i2 != 1) {
            manualFilterSourceActivity.lambda$deleteAllRecords$8(mi1Var, m30Var);
        } else {
            manualFilterSourceActivity.lambda$editRecords$7(mi1Var, m30Var);
        }
    }
}
