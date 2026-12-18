package i;

import acr.browser.lightning.fragment.AccessibilitySettingsFragment;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import com.turbr00t.idm.R;
import idm.internet.download.manager.EPreference;
import idm.internet.download.manager.IDMSettingsActivity;
import java.io.Serializable;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class p1 implements Preference.OnPreferenceClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11438;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Preference f11439;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Serializable f11440;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ PreferenceFragment f11441;

    public /* synthetic */ p1(PreferenceFragment preferenceFragment, Preference preference, Serializable serializable, int i2) {
        this.f11438 = i2;
        this.f11441 = preferenceFragment;
        this.f11439 = preference;
        this.f11440 = serializable;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        boolean lambda$initPrefs$5;
        ei1 onPositive;
        int i2 = this.f11438;
        Object obj = this.f11440;
        Preference preference2 = this.f11439;
        PreferenceFragment preferenceFragment = this.f11441;
        if (i2 == 0) {
            lambda$initPrefs$5 = ((AccessibilitySettingsFragment) preferenceFragment).lambda$initPrefs$5(preference2, (AtomicInteger) obj, preference);
            return lambda$initPrefs$5;
        }
        if (i2 != 1) {
            IDMSettingsActivity.OverlayPreferenceFragment overlayPreferenceFragment = (IDMSettingsActivity.OverlayPreferenceFragment) preferenceFragment;
            EPreference ePreference = (EPreference) preference2;
            String[] strArr = (String[]) obj;
            int i3 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
            onPositive = new ei1(overlayPreferenceFragment.getActivity()).title(overlayPreferenceFragment.getString(R.string.information_shown_window_overlay) + "!").cancelable(false).items(strArr).itemsCallbackMultiChoice(d43.m4558(ePreference.getPersistedString("0,1,2,3")), new jw0(6)).positiveText(overlayPreferenceFragment.getString(R.string.action_save)).negativeText(overlayPreferenceFragment.getString(R.string.action_cancel)).onPositive(new idm.internet.download.manager.i(ePreference, strArr));
        } else {
            IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = (IDMSettingsActivity.GeneralPreferenceFragment) preferenceFragment;
            CharSequence[] charSequenceArr = (CharSequence[]) obj;
            int i4 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
            HashSet hashSet = d43.m4567(generalPreferenceFragment.getActivity()).f11298;
            onPositive = new ei1(generalPreferenceFragment.getActivity()).title(preference2.getTitle()).items(charSequenceArr).itemsCallbackMultiChoice(hashSet == null ? new Integer[]{0, 1, 2} : (Integer[]) hashSet.toArray(new Integer[0]), new jw0(5)).positiveText(generalPreferenceFragment.getString(R.string.action_save)).negativeText(generalPreferenceFragment.getString(R.string.action_cancel)).onPositive(new m1(generalPreferenceFragment, preference2, charSequenceArr, 25));
        }
        onPositive.show();
        return true;
    }
}
