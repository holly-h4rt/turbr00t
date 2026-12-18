package i;

import android.preference.Preference;
import com.turbr00t.idm.R;
import idm.internet.download.manager.ESwitchPreference;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class iy0 implements Preference.OnPreferenceChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7457;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f7458;

    public /* synthetic */ iy0(Object obj, int i2) {
        this.f7457 = i2;
        this.f7458 = obj;
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        int i2 = this.f7457;
        Object obj2 = this.f7458;
        if (i2 == 0) {
            int i3 = IDMSettingsActivity.ProxyPreferenceFragment.f17861;
            d43.m4567(preference.getContext()).f11141 = ((ESwitchPreference) obj2).m10719();
            return true;
        }
        IDMSettingsActivity.RetryPreferenceFragment retryPreferenceFragment = (IDMSettingsActivity.RetryPreferenceFragment) obj2;
        int i4 = IDMSettingsActivity.RetryPreferenceFragment.f17863;
        if (preference instanceof ESwitchPreference) {
            ESwitchPreference eSwitchPreference = (ESwitchPreference) preference;
            if (eSwitchPreference.m10719()) {
                new ei1(retryPreferenceFragment.getActivity()).title(R.string.confirm).cancelable(false).content(R.string.q_confirm_enable_option).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new vx0(eSwitchPreference, 6)).onNegative(new vx0(eSwitchPreference, 7)).show();
                return true;
            }
        }
        return false;
    }
}
