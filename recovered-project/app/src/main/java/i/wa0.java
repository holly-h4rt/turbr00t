package i;

import acr.browser.lightning.view.FileNameView;
import android.content.Intent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Collections;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class wa0 implements View.OnClickListener {
    public final /* synthetic */ MaterialEditText O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f15653;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f15654;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f15655;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15656;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TextView f15657;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f15658;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f15659;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ v7 f15660;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f15661;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f15662;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f15663;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f15664;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f15665;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f15666;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f15667;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f15668;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f15669;

    public /* synthetic */ wa0(v7 v7Var, TextView textView, DownloadInfo downloadInfo, MaterialEditText materialEditText, MaterialBetterSpinner materialBetterSpinner, MaterialEditText materialEditText2, FileNameView fileNameView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText3, MaterialEditText materialEditText4, mi1 mi1Var, int i2) {
        this.f15656 = i2;
        this.f15660 = v7Var;
        this.f15657 = textView;
        this.f15659 = downloadInfo;
        this.f15658 = materialEditText;
        this.f15653 = materialBetterSpinner;
        this.f15654 = materialEditText2;
        this.f15655 = fileNameView;
        this.f15668 = checkBox;
        this.f15669 = checkBox2;
        this.f15663 = checkBox3;
        this.f15661 = checkBox4;
        this.f15662 = checkBox5;
        this.f15666 = seekBar;
        this.f15667 = seekBar2;
        this.f15664 = materialEditText3;
        this.O = materialEditText4;
        this.f15665 = mi1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String charSequence;
        int i2;
        ei1 title;
        StringBuilder sb;
        String valueOf;
        Intent addFlags;
        Downloader downloader;
        Downloader downloader2;
        String valueOf2;
        int i3 = this.f15656;
        mi1 mi1Var = this.f15665;
        MaterialEditText materialEditText = this.O;
        MaterialEditText materialEditText2 = this.f15664;
        SeekBar seekBar = this.f15667;
        SeekBar seekBar2 = this.f15666;
        CheckBox checkBox = this.f15662;
        CheckBox checkBox2 = this.f15661;
        CheckBox checkBox3 = this.f15663;
        CheckBox checkBox4 = this.f15669;
        CheckBox checkBox5 = this.f15668;
        FileNameView fileNameView = this.f15655;
        MaterialEditText materialEditText3 = this.f15654;
        MaterialBetterSpinner materialBetterSpinner = this.f15653;
        MaterialEditText materialEditText4 = this.f15658;
        DownloadInfo downloadInfo = this.f15659;
        TextView textView = this.f15657;
        v7 v7Var = this.f15660;
        if (i3 != 0) {
            MainActivity mainActivity = (MainActivity) v7Var;
            int i4 = MainActivity.f17890;
            try {
                valueOf2 = textView.getTag() != null ? String.valueOf(textView.getTag()) : "";
            } catch (Exception unused) {
            }
            if (valueOf2.equals("-9999")) {
                downloadInfo.setDir(d43.m4649(materialEditText4));
                downloadInfo.setType(d43.m4499(7, materialBetterSpinner.getTag()));
                downloadInfo.setUri(materialEditText3.getText().toString().trim());
                downloadInfo.setName(d43.m4354(fileNameView.getFileNameWithExtension()));
                downloadInfo.setWifiOnly(checkBox5.isChecked());
                downloadInfo.setRetry(checkBox4.isChecked());
                downloadInfo.setAdvanceDownloadMethod(checkBox3.isChecked());
                downloadInfo.setMoveFile(checkBox2.m2625());
                downloadInfo.setProxy(checkBox.isChecked());
                downloadInfo.setThreadnum(seekBar2.getProgress() + 1, true);
                downloadInfo.setDownLimit(d43.m4617(seekBar.getProgress(), false));
                downloadInfo.setCredentials(materialEditText2.getText().toString().trim(), materialEditText.getText().toString().trim());
                mainActivity.startActivityForResult(new Intent(mainActivity.getApplicationContext(), (Class<?>) rz0.m8960(mainActivity.getApplicationContext(), false)).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(131072).putExtra("extra_download_info_list", new ArrayList(Collections.singletonList(downloadInfo.clone(true)))), R.styleable.AppCompatTheme_windowFixedHeightMajor);
                mi1Var.dismiss();
                return;
            }
            if (valueOf2.equals(String.valueOf(R.styleable.AppCompatTheme_windowActionModeOverlay))) {
                mainActivity.m10782(true, false);
                return;
            }
            charSequence = textView.getText() != null ? textView.getText().toString() : null;
            if (d43.m4749(charSequence)) {
                return;
            }
            title = new ei1(mainActivity).title(mainActivity.getString(com.turbr00t.idm.R.string.title_error) + "!");
            downloader = mainActivity;
            if (charSequence.startsWith(mainActivity.getString(com.turbr00t.idm.R.string.title_error) + ": ")) {
                sb = new StringBuilder();
                i2 = com.turbr00t.idm.R.string.title_error;
                downloader2 = mainActivity;
                sb.append(downloader2.getString(i2));
                sb.append(": ");
                charSequence = charSequence.substring(sb.toString().length());
                downloader = downloader2;
            }
            title.content(charSequence).positiveText(downloader.getString(com.turbr00t.idm.R.string.action_ok)).show();
            return;
        }
        Downloader downloader3 = (Downloader) v7Var;
        int i5 = Downloader.f17708;
        try {
            valueOf = textView.getTag() != null ? String.valueOf(textView.getTag()) : "";
        } catch (Exception unused2) {
        }
        if (!valueOf.equals("-9999")) {
            if (valueOf.equals(String.valueOf(R.styleable.AppCompatTheme_windowActionModeOverlay))) {
                addFlags = new Intent(downloader3.getApplicationContext(), (Class<?>) MainActivity.class).addFlags(268566528);
            }
            charSequence = textView.getText() != null ? textView.getText().toString() : null;
            if (d43.m4749(charSequence)) {
                return;
            }
            ei1 ei1Var = new ei1(downloader3);
            StringBuilder sb2 = new StringBuilder();
            i2 = com.turbr00t.idm.R.string.title_error;
            sb2.append(downloader3.getString(com.turbr00t.idm.R.string.title_error));
            sb2.append("!");
            title = ei1Var.title(sb2.toString());
            downloader = downloader3;
            if (charSequence.startsWith(downloader3.getString(com.turbr00t.idm.R.string.title_error) + ": ")) {
                sb = new StringBuilder();
                downloader2 = downloader3;
                sb.append(downloader2.getString(i2));
                sb.append(": ");
                charSequence = charSequence.substring(sb.toString().length());
                downloader = downloader2;
            }
            title.content(charSequence).positiveText(downloader.getString(com.turbr00t.idm.R.string.action_ok)).show();
            return;
        }
        downloadInfo.setDir(d43.m4649(materialEditText4));
        downloadInfo.setType(d43.m4499(7, materialBetterSpinner.getTag()));
        downloadInfo.setUri(materialEditText3.getText().toString());
        downloadInfo.setName(d43.m4354(fileNameView.getFileNameWithExtension()));
        downloadInfo.setWifiOnly(checkBox5.isChecked());
        downloadInfo.setRetry(checkBox4.isChecked());
        downloadInfo.setAdvanceDownloadMethod(checkBox3.isChecked());
        downloadInfo.setMoveFile(checkBox2.m2625());
        downloadInfo.setProxy(checkBox.isChecked());
        downloadInfo.setThreadnum(seekBar2.getProgress() + 1, true);
        downloadInfo.setDownLimit(d43.m4617(seekBar.getProgress(), false));
        downloadInfo.setCredentials(materialEditText2.getText().toString().trim(), materialEditText.getText().toString().trim());
        addFlags = new Intent(downloader3.getApplicationContext(), (Class<?>) rz0.m8960(downloader3.getApplicationContext(), false)).putExtra("reordered", true).addFlags(268566528).putExtra("extra_called_from_within_app", true).putExtra("extra_download_info_list", new ArrayList(Collections.singletonList(downloadInfo.clone(true))));
        downloader3.startActivity(addFlags);
        mi1Var.dismiss();
    }
}
