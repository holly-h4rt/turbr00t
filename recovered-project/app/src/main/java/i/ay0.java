package i;

import android.preference.Preference;
import android.preference.PreferenceScreen;
import com.turbr00t.idm.R;
import idm.internet.download.manager.ESwitchPreference;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ay0 implements Preference.OnPreferenceChangeListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2899 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ESwitchPreference f2900;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Preference f2901;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f2902;

    public /* synthetic */ ay0(Preference preference, ESwitchPreference eSwitchPreference, ESwitchPreference eSwitchPreference2) {
        this.f2902 = preference;
        this.f2900 = eSwitchPreference;
        this.f2901 = eSwitchPreference2;
    }

    public /* synthetic */ ay0(IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment, PreferenceScreen preferenceScreen, ESwitchPreference eSwitchPreference) {
        this.f2902 = torrentPreferenceFragment;
        this.f2901 = preferenceScreen;
        this.f2900 = eSwitchPreference;
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        int i2 = this.f2899;
        ESwitchPreference eSwitchPreference = this.f2900;
        Preference preference2 = this.f2901;
        Object obj2 = this.f2902;
        if (i2 == 0) {
            Preference preference3 = (Preference) obj2;
            ESwitchPreference eSwitchPreference2 = (ESwitchPreference) preference2;
            int i3 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
            preference3.setEnabled(eSwitchPreference.m10719() && !eSwitchPreference2.m10719());
            return false;
        }
        IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = (IDMSettingsActivity.TorrentPreferenceFragment) obj2;
        PreferenceScreen preferenceScreen = (PreferenceScreen) preference2;
        int i4 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
        try {
            int preferenceCount = preferenceScreen.getPreferenceCount();
            for (int i5 = 0; i5 < preferenceCount; i5++) {
                Preference preference4 = preferenceScreen.getPreference(i5);
                if (!preference4.getKey().equals(eSwitchPreference.getKey())) {
                    preference4.setEnabled(!eSwitchPreference.m10719());
                }
            }
        } catch (Throwable th) {
            d43.m4315(torrentPreferenceFragment.getActivity().getApplicationContext(), th.getMessage(), 1);
        }
        eSwitchPreference.setSummary(torrentPreferenceFragment.getActivity().getString(eSwitchPreference.m10719() ? R.string.action_yes : R.string.action_no));
        return true;
    }
}
