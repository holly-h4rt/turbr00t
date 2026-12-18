package i;

import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class jg1 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ kg1 f7802;

    public /* synthetic */ jg1(kg1 kg1Var) {
        this.f7802 = kg1Var;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        kg1 kg1Var = this.f7802;
        if (kg1Var.f8418) {
            mi1Var.dismiss();
            return;
        }
        kg1Var.f8425.set(true);
        mi1Var.m7278(null);
        mi1Var.m7285(kg1Var.f8423.getString(R.string.canceling) + "...");
    }
}
