package i;

import acr.browser.lightning.fragment.PrivacySettingsFragment;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class gy1 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6388;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PrivacySettingsFragment f6389;

    public /* synthetic */ gy1(PrivacySettingsFragment privacySettingsFragment, int i2) {
        this.f6388 = i2;
        this.f6389 = privacySettingsFragment;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f6388;
        PrivacySettingsFragment privacySettingsFragment = this.f6389;
        if (i2 != 0) {
            privacySettingsFragment.lambda$clearHistoryDialog$2(mi1Var, m30Var);
        } else {
            privacySettingsFragment.lambda$clearCookiesDialog$3(mi1Var, m30Var);
        }
    }
}
