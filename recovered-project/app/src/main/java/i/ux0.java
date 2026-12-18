package i;

import android.preference.Preference;
import com.turbr00t.idm.R;
import idm.internet.download.manager.ESwitchPreference;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ux0 implements Preference.OnPreferenceClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14914;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ee0 f14915;

    public /* synthetic */ ux0(ee0 ee0Var, int i2) {
        this.f14914 = i2;
        this.f14915 = ee0Var;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        ei1 onPositive;
        vx0 vx0Var;
        int i2 = this.f14914;
        ee0 ee0Var = this.f14915;
        if (i2 == 0) {
            IDMSettingsActivity.AutomationPreferenceFragment automationPreferenceFragment = (IDMSettingsActivity.AutomationPreferenceFragment) ee0Var;
            int i3 = IDMSettingsActivity.AutomationPreferenceFragment.f17857;
            if (preference instanceof ESwitchPreference) {
                ESwitchPreference eSwitchPreference = (ESwitchPreference) preference;
                if (!eSwitchPreference.m10719()) {
                    onPositive = new ei1(automationPreferenceFragment.getActivity()).title(R.string.confirm).cancelable(false).content(R.string.q_confirm).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new vx0(eSwitchPreference, 0));
                    vx0Var = new vx0(eSwitchPreference, 1);
                    onPositive.onNegative(vx0Var).show();
                    return true;
                }
            }
            return false;
        }
        if (i2 != 1) {
            IDMSettingsActivity.OverlayPreferenceFragment overlayPreferenceFragment = (IDMSettingsActivity.OverlayPreferenceFragment) ee0Var;
            int i4 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
            if (rz0.m9012(overlayPreferenceFragment.getActivity())) {
                new idm.internet.download.manager.j(overlayPreferenceFragment, (c01) overlayPreferenceFragment.getActivity()).execute();
            }
        } else {
            IDMSettingsActivity.NotificationPreferenceFragment notificationPreferenceFragment = (IDMSettingsActivity.NotificationPreferenceFragment) ee0Var;
            int i5 = IDMSettingsActivity.NotificationPreferenceFragment.f17859;
            if (preference instanceof ESwitchPreference) {
                ESwitchPreference eSwitchPreference2 = (ESwitchPreference) preference;
                if (!eSwitchPreference2.m10719()) {
                    onPositive = new ei1(notificationPreferenceFragment.getActivity()).title(notificationPreferenceFragment.getString(R.string.title_warning) + "!").cancelable(false).content(notificationPreferenceFragment.getString(R.string.warn_disable_notification)).positiveText(notificationPreferenceFragment.getString(R.string.disable)).negativeText(notificationPreferenceFragment.getString(R.string.action_cancel)).onPositive(new vx0(eSwitchPreference2, 2));
                    vx0Var = new vx0(eSwitchPreference2, 3);
                    onPositive.onNegative(vx0Var).show();
                    return true;
                }
            }
        }
        return false;
    }
}
