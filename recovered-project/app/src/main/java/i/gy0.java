package i;

import android.content.Intent;
import idm.internet.download.manager.ESwitchPreference;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class gy0 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6385;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ IDMSettingsActivity.OverlayPreferenceFragment f6386;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ESwitchPreference f6387;

    public /* synthetic */ gy0(IDMSettingsActivity.OverlayPreferenceFragment overlayPreferenceFragment, ESwitchPreference eSwitchPreference, int i2) {
        this.f6385 = i2;
        this.f6386 = overlayPreferenceFragment;
        this.f6387 = eSwitchPreference;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        Intent intent;
        int i2 = this.f6385;
        ESwitchPreference eSwitchPreference = this.f6387;
        IDMSettingsActivity.OverlayPreferenceFragment overlayPreferenceFragment = this.f6386;
        try {
            try {
                if (i2 != 0) {
                    int i3 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
                    eSwitchPreference.m10718(true);
                    intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                } else {
                    int i4 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
                    eSwitchPreference.m10718(true);
                    intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                }
                overlayPreferenceFragment.startActivityForResult(intent.addFlags(268435456), 1);
            } catch (Exception e) {
                d43.m4315(overlayPreferenceFragment.getActivity().getApplicationContext(), e.getMessage(), 1);
            }
        } catch (Throwable unused) {
            overlayPreferenceFragment.m10731();
        }
    }
}
