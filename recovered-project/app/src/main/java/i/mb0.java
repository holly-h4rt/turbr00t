package i;

import acr.browser.lightning.view.FileNameView;
import android.widget.SeekBar;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.ab2;
import idm.internet.download.manager.Downloader;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class mb0 implements Runnable {
    public final /* synthetic */ SeekBar O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ String f9516;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f9517;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f9518;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9519 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f9520;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f9521;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f9522;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f9523;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f9524;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f9525;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ List f9526;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ TextView f9527;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f9528;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f9529;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ mi1 f9530;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ mi1 f9531;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f9532;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f9533;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f9534;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f9535;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f9536;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f9537;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f9538;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f9539;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f9540;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ li1 f9541;

    public /* synthetic */ mb0(bc0 bc0Var, DownloadInfo downloadInfo, String str, MaterialBetterSpinner materialBetterSpinner, String str2, FileNameView fileNameView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText, MaterialEditText materialEditText2, SeekBar seekBar3, CheckBox checkBox6, MaterialEditText materialEditText3, MaterialEditText materialEditText4, List list, TextView textView, mi1 mi1Var, mi1 mi1Var2, CheckBox checkBox7, CheckBox checkBox8, CheckBox checkBox9) {
        this.f9541 = bc0Var;
        this.f9520 = downloadInfo;
        this.f9522 = str;
        this.f9521 = materialBetterSpinner;
        this.f9516 = str2;
        this.f9517 = fileNameView;
        this.f9518 = checkBox;
        this.f9539 = checkBox2;
        this.f9540 = checkBox3;
        this.f9534 = checkBox4;
        this.f9532 = checkBox5;
        this.f9533 = seekBar;
        this.f9537 = seekBar2;
        this.f9538 = materialEditText;
        this.f9535 = materialEditText2;
        this.O = seekBar3;
        this.f9536 = checkBox6;
        this.f9528 = materialEditText3;
        this.f9529 = materialEditText4;
        this.f9526 = list;
        this.f9527 = textView;
        this.f9530 = mi1Var;
        this.f9531 = mi1Var2;
        this.f9524 = checkBox7;
        this.f9525 = checkBox8;
        this.f9523 = checkBox9;
    }

    public /* synthetic */ mb0(ub0 ub0Var, DownloadInfo downloadInfo, FileNameView fileNameView, String str, TextView textView, String str2, MaterialBetterSpinner materialBetterSpinner, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText, MaterialEditText materialEditText2, SeekBar seekBar3, CheckBox checkBox6, MaterialEditText materialEditText3, MaterialEditText materialEditText4, List list, mi1 mi1Var, mi1 mi1Var2, CheckBox checkBox7, CheckBox checkBox8, CheckBox checkBox9) {
        this.f9541 = ub0Var;
        this.f9520 = downloadInfo;
        this.f9517 = fileNameView;
        this.f9522 = str;
        this.f9527 = textView;
        this.f9516 = str2;
        this.f9521 = materialBetterSpinner;
        this.f9518 = checkBox;
        this.f9539 = checkBox2;
        this.f9540 = checkBox3;
        this.f9534 = checkBox4;
        this.f9532 = checkBox5;
        this.f9533 = seekBar;
        this.f9537 = seekBar2;
        this.f9538 = materialEditText;
        this.f9535 = materialEditText2;
        this.O = seekBar3;
        this.f9536 = checkBox6;
        this.f9528 = materialEditText3;
        this.f9529 = materialEditText4;
        this.f9526 = list;
        this.f9530 = mi1Var;
        this.f9531 = mi1Var2;
        this.f9524 = checkBox7;
        this.f9525 = checkBox8;
        this.f9523 = checkBox9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kr0 enableErrorToast;
        StringBuilder sb;
        int i2;
        int i3 = this.f9519;
        li1 li1Var = this.f9541;
        if (i3 == 0) {
            ub0 ub0Var = (ub0) li1Var;
            Downloader downloader = ub0Var.f14548;
            DownloadInfo downloadInfo = this.f9520;
            boolean isTorrent = downloadInfo.isTorrent();
            FileNameView fileNameView = this.f9517;
            if (!isTorrent || !d43.f4106.get()) {
                fileNameView.setEnabled(true);
            }
            String str = this.f9522;
            int length = str.length();
            TextView textView = this.f9527;
            if (length == 0) {
                sb = new StringBuilder();
                sb.append(downloader.getString(R.string.title_error));
                sb.append(": ");
                i2 = R.string.err_no_download_link;
            } else {
                String str2 = this.f9516;
                if (str2.length() == 0) {
                    sb = new StringBuilder();
                    sb.append(downloader.getString(R.string.title_error));
                    sb.append(": ");
                    i2 = R.string.err_no_download_location;
                } else {
                    enableErrorToast = new tb0(ub0Var, downloader, downloadInfo, str2, this.f9521, str, fileNameView, this.f9518, this.f9539, this.f9540, this.f9534, this.f9532, this.f9533, this.f9537, this.f9538, this.f9535, this.O, this.f9536, this.f9528, this.f9529, this.f9526, textView, this.f9530, this.f9531, this.f9524, this.f9525, this.f9523).setEnableErrorToast(false);
                }
            }
            sb.append(downloader.getString(i2));
            ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
            return;
        }
        bc0 bc0Var = (bc0) li1Var;
        enableErrorToast = new tb0(bc0Var, bc0Var.f3147, this.f9520, this.f9522, this.f9521, this.f9516, this.f9517, this.f9518, this.f9539, this.f9540, this.f9534, this.f9532, this.f9533, this.f9537, this.f9538, this.f9535, this.O, this.f9536, this.f9528, this.f9529, this.f9526, this.f9527, this.f9530, this.f9531, this.f9524, this.f9525, this.f9523).setEnableErrorToast(false);
        enableErrorToast.execute();
    }
}
