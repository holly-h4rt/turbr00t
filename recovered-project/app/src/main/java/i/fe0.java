package i;

import acr.browser.lightning.utils.ProxyChangeEvent;
import acr.browser.lightning.utils.ProxyUtils;
import android.content.Context;
import android.preference.Preference;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.ESwitch;
import com.turbr00t.idm.R;
import idm.internet.download.manager.ERingtonePreference;
import idm.internet.download.manager.ESwitchPreference;
import idm.internet.download.manager.IDMSettingsActivity;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class fe0 implements Preference.OnPreferenceClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5536;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f5537;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f5538;

    public /* synthetic */ fe0(int i2, Object obj, Object obj2) {
        this.f5536 = i2;
        this.f5537 = obj;
        this.f5538 = obj2;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        ei1 showListener;
        ei1 onPositive;
        li1 vx0Var;
        int i2 = this.f5536;
        Object obj = this.f5538;
        Object obj2 = this.f5537;
        int i3 = 8;
        int i4 = 1;
        if (i2 != 0) {
            int i5 = 0;
            if (i2 == 1) {
                IDMSettingsActivity.AutomationPreferenceFragment automationPreferenceFragment = (IDMSettingsActivity.AutomationPreferenceFragment) obj2;
                int i6 = IDMSettingsActivity.AutomationPreferenceFragment.f17857;
                IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) automationPreferenceFragment.getActivity();
                ja0 ja0Var = new ja0(10, automationPreferenceFragment, (Preference) obj);
                Set set = idm.internet.download.manager.a.f18045;
                View inflate = iDMSettingsActivity.getLayoutInflater().inflate(R.layout.dialog_move_files_download_finish, (ViewGroup) null);
                ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.disable);
                EditText editText = (EditText) inflate.findViewById(R.id.location);
                View findViewById = inflate.findViewById(R.id.fmDestBrowse);
                CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.disable_cataloguing);
                CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.enable_move_non_torrent);
                CheckBox checkBox3 = (CheckBox) inflate.findViewById(R.id.enable_move_torrent);
                CheckBox checkBox4 = (CheckBox) inflate.findViewById(R.id.different_storage);
                eSwitch.setOnCheckedChangeListener(new z40(editText, findViewById, checkBox2, checkBox3, checkBox4, checkBox, 0));
                if (((p7) d43.m4566(iDMSettingsActivity).f10423).m8106("idm_pref_move_files_download_finish") != null) {
                    eSwitch.setChecked(!d43.m4566(iDMSettingsActivity).m7605("idm_pref_move_files_download_finish", false));
                }
                checkBox.setChecked(d43.m4566(iDMSettingsActivity).m7605("idm_pref_move_file_disable_cataloguing", d43.m4566(iDMSettingsActivity).m7605("idm_pref_disable_cataloguing", false)));
                checkBox4.setChecked(d43.m4566(iDMSettingsActivity).m7605("idm_pref_move_files_different_storage", !d43.m4729()));
                checkBox2.setChecked(d43.m4566(iDMSettingsActivity).m7605("idm_pref_move_files_download_finish_non_torrent", true));
                checkBox3.setChecked(d43.m4566(iDMSettingsActivity).m7605("idm_pref_move_files_download_finish_torrent", true));
                String m4429 = d43.m4429(d43.m4566(iDMSettingsActivity).m7603("idm_pref_move_files_download_finish_path", ""));
                editText.setText(m4429);
                editText.setSelection(editText.length());
                findViewById.setOnClickListener(new k4(editText, iDMSettingsActivity, m4429, 6));
                showListener = new ei1(iDMSettingsActivity).canceledOnTouchOutside(false).autoDismiss(false).title(R.string.move_files_download_completion).customView(inflate, false).negativeText(R.string.action_cancel).positiveText(R.string.action_save).onNegative(new mw(29)).onPositive(new a50(eSwitch, iDMSettingsActivity, editText, checkBox2, checkBox3, checkBox4, checkBox, ja0Var)).dismissListener(new k60(iDMSettingsActivity, i5)).showListener(new u4(2, iDMSettingsActivity, editText));
            } else {
                if (i2 == 2) {
                    IDMSettingsActivity.OverlayPreferenceFragment overlayPreferenceFragment = (IDMSettingsActivity.OverlayPreferenceFragment) obj2;
                    ESwitchPreference eSwitchPreference = (ESwitchPreference) obj;
                    int i7 = IDMSettingsActivity.OverlayPreferenceFragment.f17860;
                    if (eSwitchPreference.m10719() && !d43.m4357(overlayPreferenceFragment.getActivity().getApplicationContext())) {
                        onPositive = new ei1(overlayPreferenceFragment.getActivity()).title(overlayPreferenceFragment.getString(R.string.overlay_permission_required_title) + "!").cancelable(false).content(Html.fromHtml(overlayPreferenceFragment.getString(R.string.overlay_permission_required_desc, "<b>" + overlayPreferenceFragment.getString(R.string.my_app_name) + "</b>", "<b>" + overlayPreferenceFragment.getString(R.string.action_ok).toUpperCase(overlayPreferenceFragment.getResources().getConfiguration().locale) + "</b>"))).positiveText(overlayPreferenceFragment.getString(R.string.action_ok)).negativeText(overlayPreferenceFragment.getString(R.string.action_cancel)).onPositive(new gy0(overlayPreferenceFragment, eSwitchPreference, i4));
                        vx0Var = new vx0(eSwitchPreference, 5);
                        showListener = onPositive.onNegative(vx0Var);
                    }
                    return false;
                }
                int i8 = 3;
                if (i2 == 3) {
                    IDMSettingsActivity.ProxyPreferenceFragment proxyPreferenceFragment = (IDMSettingsActivity.ProxyPreferenceFragment) obj2;
                    int i9 = IDMSettingsActivity.ProxyPreferenceFragment.f17861;
                    d43.m4567(preference.getContext()).m7975(((ESwitchPreference) obj).m10719());
                    ProxyUtils proxyUtils = proxyPreferenceFragment.f17862;
                    if (proxyUtils != null) {
                        proxyUtils.resetInitialization();
                    }
                    rz0.m9086(proxyPreferenceFragment.getActivity(), new ProxyChangeEvent());
                    return false;
                }
                IDMSettingsActivity.TorrentPreferenceFragment torrentPreferenceFragment = (IDMSettingsActivity.TorrentPreferenceFragment) obj2;
                int i10 = IDMSettingsActivity.TorrentPreferenceFragment.f17864;
                onPositive = new ei1(torrentPreferenceFragment.getActivity()).cancelable(false).autoDismiss(false).title(R.string.fetch_tracker_list_from_url).input((CharSequence) torrentPreferenceFragment.getString(R.string.hint_url), (CharSequence) d43.m4567(torrentPreferenceFragment.getActivity()).f11348, true, (hi1) new jw0(7)).negativeText(torrentPreferenceFragment.getString(R.string.action_cancel)).positiveText(torrentPreferenceFragment.getString(R.string.action_ok)).onPositive(new hu0(i8, torrentPreferenceFragment, (Preference) obj));
                vx0Var = new jw0(8);
                showListener = onPositive.onNegative(vx0Var);
            }
            showListener.show();
        } else {
            ERingtonePreference eRingtonePreference = (ERingtonePreference) obj2;
            int i11 = ERingtonePreference.f17774;
            new b71(d43.m4457((Context) obj), eRingtonePreference.getTitle(), eRingtonePreference.getPersistedString(eRingtonePreference.f17775), new z80(eRingtonePreference, i3)).m3686();
        }
        return true;
    }
}
