package i;

import android.preference.Preference;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class tx0 implements Preference.OnPreferenceChangeListener {
    @Override // android.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        int i2 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
        d43.m4567(preference.getContext()).f11181 = Boolean.TRUE.equals(obj);
        return true;
    }
}
