package idm.internet.download.manager;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;
import android.preference.Preference;
import com.turbr00t.idm.R;
import i.mi1;
import i.nx0;
import idm.internet.download.manager.IDMSettingsActivity;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ AtomicInteger f18162;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Preference f18163;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f18164;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ nx0 f18165;

    public e(IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment, AtomicInteger atomicInteger, Preference preference, nx0 nx0Var) {
        this.f18164 = advancePreferenceFragment;
        this.f18162 = atomicInteger;
        this.f18163 = preference;
        this.f18165 = nx0Var;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        int i2;
        int m7286 = ((mi1) dialogInterface).m7286();
        nx0 nx0Var = this.f18165;
        IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment = this.f18164;
        Preference preference = this.f18163;
        AtomicInteger atomicInteger = this.f18162;
        if (m7286 == 0) {
            atomicInteger.set(0);
            preference.setSummary(advancePreferenceFragment.getString(R.string.agent_default));
            nx0Var.m7594(0, "idm_pref_user_agent_index");
            return;
        }
        int i3 = 1;
        if (m7286 == 1) {
            atomicInteger.set(1);
            i2 = R.string.agent_desktop;
        } else {
            i3 = 2;
            if (m7286 == 2) {
                atomicInteger.set(2);
                i2 = R.string.agent_mobile;
            } else {
                i3 = 3;
                if (m7286 != 3 || atomicInteger.get() != 3) {
                    return;
                }
                atomicInteger.set(3);
                i2 = R.string.agent_custom;
            }
        }
        preference.setSummary(advancePreferenceFragment.getString(i2));
        nx0Var.m7594(i3, "idm_pref_user_agent_index");
    }
}
