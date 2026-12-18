package i;

import acr.browser.lightning.fragment.PrivacySettingsFragment;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class hy1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6921;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PrivacySettingsFragment f6922;

    public /* synthetic */ hy1(PrivacySettingsFragment privacySettingsFragment, int i2) {
        this.f6921 = i2;
        this.f6922 = privacySettingsFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6921;
        PrivacySettingsFragment privacySettingsFragment = this.f6922;
        if (i2 != 0) {
            PrivacySettingsFragment.m1624(privacySettingsFragment);
        } else {
            PrivacySettingsFragment.m1623(privacySettingsFragment);
        }
    }
}
