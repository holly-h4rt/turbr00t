package idm.internet.download.manager;

import android.preference.Preference;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.core.Pair;
import com.turbr00t.idm.R;
import i.a40;
import i.bb1;
import i.ck;
import i.d43;
import i.ei1;
import i.mi1;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ String f18195;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f18196;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ IDMSettingsActivity.TorrentPreferenceFragment f18197;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Preference f18198;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment, mi1 mi1Var, String str, mi1 mi1Var2, Preference preference) {
        super(mi1Var);
        this.f18197 = torrentPreferenceFragment;
        this.f18195 = str;
        this.f18196 = mi1Var2;
        this.f18198 = preference;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = this.f18197;
        try {
            return new Pair(d43.m4439(torrentPreferenceFragment.getActivity(), this.f18195), null);
        } catch (Throwable th) {
            return new Pair(null, d43.m4429(th.getMessage(), torrentPreferenceFragment.getString(R.string.some_error_occurred)));
        }
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        ei1 onPositive;
        Pair pair = (Pair) obj;
        Object value = pair.getValue();
        IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = this.f18197;
        if (value != null) {
            onPositive = new ei1(torrentPreferenceFragment.getActivity()).title(R.string.title_error).cancelable(false).content((CharSequence) pair.getValue()).positiveText(R.string.action_ok);
        } else {
            ei1 negativeText = new ei1(torrentPreferenceFragment.getActivity()).title(torrentPreferenceFragment.getString(R.string.x_trackers, String.valueOf(((String[]) pair.getKey()).length))).cancelable(false).autoDismiss(false).content(TextUtils.join("\n", (Object[]) pair.getKey())).positiveText(R.string.action_save).negativeText(R.string.action_cancel);
            mi1 mi1Var = this.f18196;
            onPositive = negativeText.onNegative(new a40(mi1Var, 1)).onPositive(new ck(this, pair, this.f18195, mi1Var, this.f18198, 5));
        }
        onPositive.show();
    }
}
