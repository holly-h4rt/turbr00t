package i;

import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pf1 implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f11673;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f11674;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f11675;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11676;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f11677;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f11678;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f11679;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f11680;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ List f11681;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f11682;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f11683;

    public /* synthetic */ pf1(MainActivity mainActivity, MaterialEditText materialEditText, MaterialEditText materialEditText2, DownloadInfo downloadInfo, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, List list, int i2) {
        this.f11676 = i2;
        this.f11680 = mainActivity;
        this.f11677 = materialEditText;
        this.f11679 = materialEditText2;
        this.f11678 = downloadInfo;
        this.f11673 = checkBox;
        this.f11674 = checkBox2;
        this.f11675 = checkBox3;
        this.f11682 = checkBox4;
        this.f11683 = checkBox5;
        this.f11681 = list;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        ei1 ei1Var;
        StringBuilder sb;
        vt0 vt0Var;
        ei1 negativeText;
        fd1 fd1Var;
        ei1 positiveText;
        int i2 = this.f11676;
        CheckBox checkBox = this.f11683;
        CheckBox checkBox2 = this.f11682;
        CheckBox checkBox3 = this.f11675;
        CheckBox checkBox4 = this.f11674;
        CheckBox checkBox5 = this.f11673;
        MaterialEditText materialEditText = this.f11677;
        MainActivity mainActivity = this.f11680;
        DownloadInfo downloadInfo = this.f11678;
        MaterialEditText materialEditText2 = this.f11679;
        if (i2 != 0) {
            if (materialEditText.getText().toString().trim().length() == 0 || materialEditText2.getText().toString().trim().length() == 0) {
                ei1Var = new ei1(mainActivity);
                sb = new StringBuilder();
                sb.append(mainActivity.getString(R.string.title_error));
                sb.append("!");
                positiveText = ei1Var.title(sb.toString()).content(mainActivity.getString(R.string.err_select_download_location)).positiveText(mainActivity.getString(R.string.action_ok));
            } else {
                if (d43.m4749(downloadInfo.getName()) || downloadInfo.getName().equals(materialEditText.getText().toString().trim())) {
                    mi1Var.dismiss();
                    downloadInfo.setWifiOnly(checkBox5.isChecked()).setRetry(checkBox4.isChecked()).setProxy(checkBox3.isChecked()).setAdvanceDownloadMethod(checkBox2.isChecked());
                    downloadInfo.setMoveFile(checkBox.m2625());
                    downloadInfo.setName(d43.m4354(materialEditText.getText().toString().trim()));
                    downloadInfo.setDir(materialEditText2.getText().toString().trim());
                    vt0Var = new vt0(this, mainActivity, 5);
                    vt0Var.execute();
                    return;
                }
                negativeText = new ei1(mainActivity).title(mainActivity.getString(R.string.title_warning) + "!").content(mainActivity.getString(R.string.q_correct_file)).positiveText(mainActivity.getString(R.string.action_yes)).negativeText(mainActivity.getString(R.string.action_no));
                fd1Var = new fd1(3, this, mi1Var);
                positiveText = negativeText.onPositive(fd1Var);
            }
        } else if (materialEditText.getText().toString().trim().length() == 0 || materialEditText2.getText().toString().trim().length() == 0) {
            ei1Var = new ei1(mainActivity);
            sb = new StringBuilder();
            sb.append(mainActivity.getString(R.string.title_error));
            sb.append("!");
            positiveText = ei1Var.title(sb.toString()).content(mainActivity.getString(R.string.err_select_download_location)).positiveText(mainActivity.getString(R.string.action_ok));
        } else {
            if (d43.m4749(downloadInfo.getName()) || downloadInfo.getName().equals(materialEditText.getText().toString().trim())) {
                mi1Var.dismiss();
                downloadInfo.setWifiOnly(checkBox5.isChecked()).setRetry(checkBox4.isChecked()).setProxy(checkBox3.isChecked()).setAdvanceDownloadMethod(checkBox2.isChecked());
                downloadInfo.setMoveFile(checkBox.m2625());
                downloadInfo.setName(d43.m4354(materialEditText.getText().toString().trim()));
                downloadInfo.setDir(materialEditText2.getText().toString().trim());
                vt0Var = new vt0(this, mainActivity, 3);
                vt0Var.execute();
                return;
            }
            negativeText = new ei1(mainActivity).title(mainActivity.getString(R.string.title_warning) + "!").content(mainActivity.getString(R.string.q_correct_file)).positiveText(mainActivity.getString(R.string.action_yes)).negativeText(mainActivity.getString(R.string.action_no));
            fd1Var = new fd1(2, this, mi1Var);
            positiveText = negativeText.onPositive(fd1Var);
        }
        positiveText.show();
    }
}
