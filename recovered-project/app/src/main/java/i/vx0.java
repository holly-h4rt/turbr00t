package i;

import idm.internet.download.manager.ESwitchPreference;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vx0 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15466;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ESwitchPreference f15467;

    public /* synthetic */ vx0(ESwitchPreference eSwitchPreference, int i2) {
        this.f15466 = i2;
        this.f15467 = eSwitchPreference;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        boolean z;
        int i2 = this.f15466;
        ESwitchPreference eSwitchPreference = this.f15467;
        switch (i2) {
            case 0:
                int i3 = IDMSettingsActivity.AutomationPreferenceFragment.f17857;
                z = false;
                break;
            case 1:
                int i4 = IDMSettingsActivity.AutomationPreferenceFragment.f17857;
                z = true;
                break;
            case 2:
                int i5 = IDMSettingsActivity.NotificationPreferenceFragment.f17859;
                z = false;
                break;
            case 3:
                int i6 = IDMSettingsActivity.NotificationPreferenceFragment.f17859;
                z = true;
                break;
            case 4:
            case 5:
                int i7 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
                z = false;
                break;
            case 6:
                int i8 = IDMSettingsActivity.RetryPreferenceFragment.f17863;
                z = true;
                break;
            default:
                int i9 = IDMSettingsActivity.RetryPreferenceFragment.f17863;
                z = false;
                break;
        }
        eSwitchPreference.m10718(z);
    }
}
