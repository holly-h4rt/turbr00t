package i;

import acr.browser.lightning.fragment.MediaSettingsFragment;
import android.widget.EditText;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.afollestad.materialdialogs.internal.MDRootLayout;
import com.rengwuxian.materialedittext.ESwitch;
import com.turbr00t.idm.R;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class a50 implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f2515;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f2516;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ TextView f2517;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2518 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ EditText f2519;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f2520;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f2521;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ TextView f2522;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f2523;

    public /* synthetic */ a50(MediaSettingsFragment mediaSettingsFragment, ox0 ox0Var, int[] iArr, int[] iArr2, EditText editText, EditText editText2, EditText editText3, EditText editText4) {
        this.f2521 = mediaSettingsFragment;
        this.f2520 = ox0Var;
        this.f2515 = iArr;
        this.f2516 = iArr2;
        this.f2519 = editText;
        this.f2517 = editText2;
        this.f2522 = editText3;
        this.f2523 = editText4;
    }

    public /* synthetic */ a50(ESwitch eSwitch, IDMSettingsActivity iDMSettingsActivity, EditText editText, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, ja0 ja0Var) {
        this.f2521 = eSwitch;
        this.f2520 = iDMSettingsActivity;
        this.f2519 = editText;
        this.f2515 = checkBox;
        this.f2516 = checkBox2;
        this.f2517 = checkBox3;
        this.f2522 = checkBox4;
        this.f2523 = ja0Var;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        MDRootLayout mDRootLayout;
        int i2;
        int i3 = this.f2518;
        Object obj = this.f2523;
        TextView textView = this.f2522;
        TextView textView2 = this.f2517;
        Object obj2 = this.f2516;
        Object obj3 = this.f2515;
        Object obj4 = this.f2520;
        Object obj5 = this.f2521;
        if (i3 != 0) {
            ((MediaSettingsFragment) obj5).lambda$showSubtitleDisplaySettingsDialog$9((ox0) obj4, (int[]) obj3, (int[]) obj2, this.f2519, (EditText) textView2, (EditText) textView, (EditText) obj, mi1Var, m30Var);
            return;
        }
        IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) obj4;
        CheckBox checkBox = (CheckBox) obj3;
        CheckBox checkBox2 = (CheckBox) obj2;
        CheckBox checkBox3 = (CheckBox) textView2;
        CheckBox checkBox4 = (CheckBox) textView;
        ja0 ja0Var = (ja0) obj;
        if (!((ESwitch) obj5).isChecked()) {
            String trim = this.f2519.getText().toString().trim();
            if (trim.length() == 0) {
                mDRootLayout = mi1Var.f9645;
                i2 = R.string.select_target_location;
            } else {
                lx0 lx0Var = new lx0(trim);
                if (!lx0Var.m7014()) {
                    mDRootLayout = mi1Var.f9645;
                    i2 = R.string.dir_not_found;
                } else if (lx0Var.m7005()) {
                    d43.m4566(iDMSettingsActivity).m7591("idm_pref_move_files_download_finish", true);
                    d43.m4566(iDMSettingsActivity).m7591("idm_pref_move_files_download_finish_non_torrent", checkBox.isChecked());
                    d43.m4566(iDMSettingsActivity).m7591("idm_pref_move_files_download_finish_torrent", checkBox2.isChecked());
                    d43.m4566(iDMSettingsActivity).m7591("idm_pref_move_files_different_storage", checkBox3.isChecked());
                    d43.m4566(iDMSettingsActivity).m7591("idm_pref_move_file_disable_cataloguing", checkBox4.isChecked());
                    d43.m4566(iDMSettingsActivity).m7590("idm_pref_move_files_download_finish_path", lx0Var.f9191.getAbsolutePath());
                } else {
                    mDRootLayout = mi1Var.f9645;
                    i2 = R.string.permission_denied;
                }
            }
            he0.m5796(mDRootLayout, iDMSettingsActivity.getString(i2), -1).show();
            return;
        }
        d43.m4566(iDMSettingsActivity).m7591("idm_pref_move_files_download_finish", false);
        ja0Var.run();
        mi1Var.dismiss();
    }
}
