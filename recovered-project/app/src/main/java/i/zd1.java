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
import idm.internet.download.manager.MainActivity;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class zd1 implements Runnable {
    public final /* synthetic */ SeekBar O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ String f17259;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f17260;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f17261;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17262 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f17263;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f17264;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f17265;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f17266;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f17267;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f17268;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f17269;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ List f17270;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f17271;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f17272;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ TextView f17273;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ boolean f17274;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f17275;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f17276;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f17277;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f17278;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f17279;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f17280;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f17281;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f17282;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f17283;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final /* synthetic */ boolean f17284;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f17285;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f17286;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final /* synthetic */ li1 f17287;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f17288;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f17289;

    public /* synthetic */ zd1(ge1 ge1Var, DownloadInfo downloadInfo, FileNameView fileNameView, String str, TextView textView, String str2, MaterialBetterSpinner materialBetterSpinner, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText, MaterialEditText materialEditText2, SeekBar seekBar3, CheckBox checkBox6, MaterialEditText materialEditText3, MaterialEditText materialEditText4, boolean z, List list, boolean z2, CheckBox checkBox7, mi1 mi1Var, mi1 mi1Var2, CheckBox checkBox8, AtomicBoolean atomicBoolean, CheckBox checkBox9, CheckBox checkBox10, boolean z3) {
        this.f17287 = ge1Var;
        this.f17263 = downloadInfo;
        this.f17260 = fileNameView;
        this.f17265 = str;
        this.f17273 = textView;
        this.f17259 = str2;
        this.f17264 = materialBetterSpinner;
        this.f17261 = checkBox;
        this.f17282 = checkBox2;
        this.f17283 = checkBox3;
        this.f17277 = checkBox4;
        this.f17275 = checkBox5;
        this.f17276 = seekBar;
        this.f17280 = seekBar2;
        this.f17281 = materialEditText;
        this.f17278 = materialEditText2;
        this.O = seekBar3;
        this.f17279 = checkBox6;
        this.f17271 = materialEditText3;
        this.f17272 = materialEditText4;
        this.f17269 = z;
        this.f17270 = list;
        this.f17274 = z2;
        this.f17267 = checkBox7;
        this.f17268 = mi1Var;
        this.f17266 = mi1Var2;
        this.f17289 = checkBox8;
        this.f17288 = atomicBoolean;
        this.f17285 = checkBox9;
        this.f17286 = checkBox10;
        this.f17284 = z3;
    }

    public /* synthetic */ zd1(je1 je1Var, DownloadInfo downloadInfo, String str, MaterialBetterSpinner materialBetterSpinner, String str2, FileNameView fileNameView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText, MaterialEditText materialEditText2, SeekBar seekBar3, CheckBox checkBox6, MaterialEditText materialEditText3, MaterialEditText materialEditText4, boolean z, List list, TextView textView, boolean z2, CheckBox checkBox7, mi1 mi1Var, mi1 mi1Var2, CheckBox checkBox8, AtomicBoolean atomicBoolean, CheckBox checkBox9, CheckBox checkBox10, boolean z3) {
        this.f17287 = je1Var;
        this.f17263 = downloadInfo;
        this.f17265 = str;
        this.f17264 = materialBetterSpinner;
        this.f17259 = str2;
        this.f17260 = fileNameView;
        this.f17261 = checkBox;
        this.f17282 = checkBox2;
        this.f17283 = checkBox3;
        this.f17277 = checkBox4;
        this.f17275 = checkBox5;
        this.f17276 = seekBar;
        this.f17280 = seekBar2;
        this.f17281 = materialEditText;
        this.f17278 = materialEditText2;
        this.O = seekBar3;
        this.f17279 = checkBox6;
        this.f17271 = materialEditText3;
        this.f17272 = materialEditText4;
        this.f17269 = z;
        this.f17270 = list;
        this.f17273 = textView;
        this.f17274 = z2;
        this.f17267 = checkBox7;
        this.f17268 = mi1Var;
        this.f17266 = mi1Var2;
        this.f17289 = checkBox8;
        this.f17288 = atomicBoolean;
        this.f17285 = checkBox9;
        this.f17286 = checkBox10;
        this.f17284 = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kr0 enableErrorToast;
        StringBuilder sb;
        int i2;
        int i3 = this.f17262;
        li1 li1Var = this.f17287;
        if (i3 == 0) {
            ge1 ge1Var = (ge1) li1Var;
            MainActivity mainActivity = ge1Var.f6144;
            DownloadInfo downloadInfo = this.f17263;
            boolean isTorrent = downloadInfo.isTorrent();
            FileNameView fileNameView = this.f17260;
            if (!isTorrent || !d43.f4106.get()) {
                fileNameView.setEnabled(true);
            }
            String str = this.f17265;
            int length = str.length();
            TextView textView = this.f17273;
            if (length == 0) {
                sb = new StringBuilder();
                sb.append(mainActivity.getString(R.string.title_error));
                sb.append(": ");
                i2 = R.string.err_no_download_link;
            } else {
                String str2 = this.f17259;
                if (str2.length() == 0) {
                    sb = new StringBuilder();
                    sb.append(mainActivity.getString(R.string.title_error));
                    sb.append(": ");
                    i2 = R.string.err_no_download_location;
                } else {
                    enableErrorToast = new fe1(ge1Var, mainActivity, downloadInfo, str2, this.f17264, str, fileNameView, this.f17261, this.f17282, this.f17283, this.f17277, this.f17275, this.f17276, this.f17280, this.f17281, this.f17278, this.O, this.f17279, this.f17271, this.f17272, this.f17269, this.f17270, textView, this.f17274, this.f17267, this.f17268, this.f17266, this.f17289, this.f17288, this.f17285, this.f17286, this.f17284).setEnableErrorToast(false);
                }
            }
            sb.append(mainActivity.getString(i2));
            ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
            return;
        }
        je1 je1Var = (je1) li1Var;
        enableErrorToast = new fe1(je1Var, je1Var.f7775, this.f17263, this.f17265, this.f17264, this.f17259, this.f17260, this.f17261, this.f17282, this.f17283, this.f17277, this.f17275, this.f17276, this.f17280, this.f17281, this.f17278, this.O, this.f17279, this.f17271, this.f17272, this.f17269, this.f17270, this.f17273, this.f17274, this.f17267, this.f17268, this.f17266, this.f17289, this.f17288, this.f17285, this.f17286, this.f17284).setEnableErrorToast(false);
        enableErrorToast.execute();
    }
}
