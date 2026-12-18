package idm.internet.download.manager;

import android.content.Intent;
import android.preference.Preference;
import android.preference.PreferenceScreen;
import com.turbr00t.idm.R;
import i.bb1;
import i.c01;
import i.d43;
import i.rz0;
import idm.internet.download.manager.IDMSettingsActivity;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ IDMSettingsActivity.OverlayPreferenceFragment f18186;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(IDMSettingsActivity.OverlayPreferenceFragment overlayPreferenceFragment, c01 c01Var) {
        super(c01Var);
        this.f18186 = overlayPreferenceFragment;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        IDMSettingsActivity.OverlayPreferenceFragment overlayPreferenceFragment = this.f18186;
        PreferenceScreen preferenceScreen = overlayPreferenceFragment.getPreferenceScreen();
        int preferenceCount = preferenceScreen.getPreferenceCount();
        if (preferenceCount <= 0) {
            return null;
        }
        HashMap hashMap = new HashMap(preferenceCount);
        for (int i2 = 0; i2 < preferenceCount; i2++) {
            Preference preference = preferenceScreen.getPreference(i2);
            String m7603 = d43.m4566(overlayPreferenceFragment.getActivity()).m7603(preference.getKey(), null);
            if (m7603 != null) {
                hashMap.put(preference.getKey(), m7603);
            }
        }
        return hashMap;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        HashMap hashMap = (HashMap) obj;
        IDMSettingsActivity.OverlayPreferenceFragment overlayPreferenceFragment = this.f18186;
        if (hashMap != null && hashMap.size() > 0) {
            if (rz0.m9012(overlayPreferenceFragment.getActivity())) {
                rz0.m9082(overlayPreferenceFragment.getActivity(), new Intent(overlayPreferenceFragment.getActivity(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_overlay_refresh_settings").putExtra("items", hashMap));
            }
            hashMap.clear();
        }
        d43.m4244(overlayPreferenceFragment.getActivity(), overlayPreferenceFragment.getString(R.string.success_action), 1);
    }
}
