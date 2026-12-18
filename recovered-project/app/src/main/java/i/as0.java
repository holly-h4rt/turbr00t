package i;

import acr.browser.lightning.activity.GrabberActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class as0 implements li1, ci1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2832;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ GrabberActivity f2833;

    public /* synthetic */ as0(GrabberActivity grabberActivity, int i2) {
        this.f2832 = i2;
        this.f2833 = grabberActivity;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f2832;
        GrabberActivity grabberActivity = this.f2833;
        if (i2 == 0) {
            grabberActivity.lambda$setupHeaderView$20(mi1Var, m30Var);
            return;
        }
        if (i2 == 1) {
            grabberActivity.lambda$onOptionsItemSelected$35(mi1Var, m30Var);
            return;
        }
        if (i2 == 2) {
            grabberActivity.lambda$onOptionsItemSelected$38(mi1Var, m30Var);
            return;
        }
        if (i2 == 3) {
            grabberActivity.lambda$onOptionsItemSelected$39(mi1Var, m30Var);
            return;
        }
        if (i2 == 4) {
            grabberActivity.lambda$onBackPressed$40(mi1Var, m30Var);
        } else if (i2 != 6) {
            grabberActivity.lambda$onCreate$7(mi1Var, m30Var);
        } else {
            grabberActivity.lambda$onCreate$5(mi1Var, m30Var);
        }
    }

    @Override // i.ci1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean mo3547(mi1 mi1Var) {
        boolean lambda$onBackPressed$41;
        lambda$onBackPressed$41 = this.f2833.lambda$onBackPressed$41(mi1Var);
        return lambda$onBackPressed$41;
    }
}
