package i;

import acr.browser.lightning.fragment.GeneralSettingsFragment;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ar0 implements ki1, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2816;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ GeneralSettingsFragment f2817;

    public /* synthetic */ ar0(GeneralSettingsFragment generalSettingsFragment, int i2) {
        this.f2816 = i2;
        this.f2817 = generalSettingsFragment;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f2816;
        GeneralSettingsFragment generalSettingsFragment = this.f2817;
        if (i2 == 2) {
            generalSettingsFragment.lambda$agentPicker$12(mi1Var, m30Var);
            return;
        }
        if (i2 == 3) {
            generalSettingsFragment.lambda$homePicker$9(mi1Var, m30Var);
        } else if (i2 != 4) {
            generalSettingsFragment.lambda$getFlashChoice$3(mi1Var, m30Var);
        } else {
            generalSettingsFragment.lambda$getFlashChoice$2(mi1Var, m30Var);
        }
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$agentDialog$10;
        boolean lambda$homepageDialog$6;
        int i3 = this.f2816;
        GeneralSettingsFragment generalSettingsFragment = this.f2817;
        if (i3 != 0) {
            lambda$homepageDialog$6 = generalSettingsFragment.lambda$homepageDialog$6(mi1Var, view, i2, charSequence);
            return lambda$homepageDialog$6;
        }
        lambda$agentDialog$10 = generalSettingsFragment.lambda$agentDialog$10(mi1Var, view, i2, charSequence);
        return lambda$agentDialog$10;
    }
}
