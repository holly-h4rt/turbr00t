package i;

import acr.browser.lightning.view.FileNameView;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.Downloader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ib0 implements lu {
    public final /* synthetic */ MaterialEditText O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ String f7162;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7163;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7164;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f7165;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f7166;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Handler f7167;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f7168;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ eb0 f7169;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f7170;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f7171;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f7172;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ TextView f7173;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f7174;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7175;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f7176;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f7177;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f7178;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7179;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7180;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f7181;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f7182;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7183;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ View f7184;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7185;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7186;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f7187;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f7188;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final /* synthetic */ View f7189;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final /* synthetic */ Downloader f7190;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f7191;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final /* synthetic */ TextView f7192;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final /* synthetic */ TextView f7193;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7194;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final /* synthetic */ View f7195;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final /* synthetic */ TextView f7196;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final /* synthetic */ List f7197;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ ExecutorService f7198;

    public ib0(Downloader downloader, DownloadInfo downloadInfo, mi1 mi1Var, AtomicBoolean atomicBoolean, Handler handler, String str, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, MaterialEditText materialEditText, MaterialEditText materialEditText2, View view, StringBuilder sb, MaterialEditText materialEditText3, SeekBar seekBar2, LinearLayout linearLayout, CheckBox checkBox6, FileNameView fileNameView, TextView textView, MaterialBetterSpinner materialBetterSpinner, LinearLayout linearLayout2, LinearLayout linearLayout3, AtomicReference atomicReference, eb0 eb0Var, ExecutorService executorService, List list, TextView textView2, TextView textView3, MaterialProgressBar materialProgressBar, TextView textView4, CheckBox checkBox7, View view2, View view3, AppCompatButton appCompatButton, AppCompatButton appCompatButton2) {
        this.f7190 = downloader;
        this.f7165 = downloadInfo;
        this.f7166 = mi1Var;
        this.f7168 = atomicBoolean;
        this.f7167 = handler;
        this.f7162 = str;
        this.f7163 = checkBox;
        this.f7164 = checkBox2;
        this.f7185 = checkBox3;
        this.f7186 = checkBox4;
        this.f7180 = checkBox5;
        this.f7178 = seekBar;
        this.f7179 = materialEditText;
        this.f7183 = materialEditText2;
        this.f7184 = view;
        this.f7181 = sb;
        this.O = materialEditText3;
        this.f7182 = seekBar2;
        this.f7174 = linearLayout;
        this.f7175 = checkBox6;
        this.f7172 = fileNameView;
        this.f7173 = textView;
        this.f7176 = materialBetterSpinner;
        this.f7177 = linearLayout2;
        this.f7170 = linearLayout3;
        this.f7171 = atomicReference;
        this.f7169 = eb0Var;
        this.f7198 = executorService;
        this.f7197 = list;
        this.f7192 = textView2;
        this.f7193 = textView3;
        this.f7191 = materialProgressBar;
        this.f7196 = textView4;
        this.f7194 = checkBox7;
        this.f7195 = view2;
        this.f7189 = view3;
        this.f7187 = appCompatButton;
        this.f7188 = appCompatButton2;
    }

    @Override // i.lu
    public final boolean isDataUsageExceededLimitInCurrentSession() {
        return false;
    }

    @Override // i.lu
    public final boolean isLowBattery(Context context) {
        return false;
    }

    @Override // i.lu
    public final void onConnectCanceled() {
        this.f7165.setConnecting(false);
    }

    @Override // i.lu
    public final void onConnectFailed(q80 q80Var, int i2, long j) {
        this.f7165.setConnecting(false);
        this.f7167.post(new hb0(this, i2, q80Var, j));
    }

    @Override // i.lu
    public final void onConnectPaused() {
        this.f7165.setConnecting(false);
        this.f7167.post(new zh1(this, 5));
    }

    @Override // i.lu
    public final void onConnectTorrent(String str) {
    }

    @Override // i.lu
    public final void onConnected(String str, String str2, String str3, long j, long j2, boolean z, String str4, int i2, String str5, String str6, ArrayList arrayList, boolean z2, String str7, int i3, String str8, int i4, int i5, String str9, boolean z3, double d, boolean z4, boolean z5, boolean z6, int i6, String str10, String str11, boolean z7, String str12, String str13) {
        this.f7165.setConnecting(false);
        this.f7167.post(new gb0(this, str, str8, str2, str6, str3, str7, i3, i4, i5, z3, d, z2, str10, str11, z7, str12, str13, z5, z6, i6, str4, str5, z, j2, i2, arrayList));
    }

    @Override // i.lu
    public final void onConnecting() {
        this.f7165.setConnecting(true);
        Downloader downloader = this.f7190;
        String string = downloader.getString(R.string.start);
        mi1 mi1Var = this.f7166;
        mi1Var.m7278(string);
        mi1Var.m7277(downloader.getString(R.string.add));
    }

    @Override // i.lu
    public final void onCreateFile(long j, long j2) {
    }

    @Override // i.lu
    public final void onM3u8Connected(List list, long j, final int i2, final String str, final int i3, final int i4) {
        final DownloadInfo downloadInfo = this.f7165;
        try {
            if (downloadInfo.isSecureUri()) {
                ArrayList arrayList = (ArrayList) list;
                if (arrayList.size() > 0) {
                    ArrayList m7394 = mz.m7342(this.f7190.getApplicationContext()).m7394();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        vb1 vb1Var = (vb1) it.next();
                        Iterator it2 = m7394.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                DownloadInfo downloadInfo2 = (DownloadInfo) it2.next();
                                if (!TextUtils.isEmpty(downloadInfo2.getIdentifier()) && d43.m4321(downloadInfo2.getIdentifier(), vb1Var.f15142)) {
                                    vb1Var.f15146 = true;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        downloadInfo.setConnecting(false);
        final AtomicBoolean atomicBoolean = this.f7168;
        atomicBoolean.set(false);
        final ArrayList arrayList2 = (ArrayList) list;
        final String str2 = this.f7162;
        final CheckBox checkBox = this.f7163;
        final CheckBox checkBox2 = this.f7164;
        final CheckBox checkBox3 = this.f7185;
        final CheckBox checkBox4 = this.f7186;
        final CheckBox checkBox5 = this.f7180;
        final SeekBar seekBar = this.f7178;
        final mi1 mi1Var = this.f7166;
        this.f7167.post(new Runnable() { // from class: i.fb0
            @Override // java.lang.Runnable
            public final void run() {
                mi1 mi1Var2 = mi1Var;
                ib0 ib0Var = ib0.this;
                Downloader downloader = ib0Var.f7190;
                DownloadInfo downloadInfo3 = downloadInfo;
                new fc1(downloader, arrayList2, d43.m4429(downloadInfo3.getNameTitle(), str2), downloadInfo3.getUserAgent(), downloadInfo3.getReferer(), checkBox.isChecked(), checkBox2.isChecked(), checkBox3.isChecked(), checkBox4.isChecked(), checkBox5.isChecked(), seekBar.getProgress() + 1, i2, str, i3, i4, downloadInfo3.isSecureUri(), new yy(ib0Var, atomicBoolean)).m5346();
                try {
                    mi1Var2.dismiss();
                } catch (Throwable unused2) {
                }
            }
        });
    }

    @Override // i.lu
    public final void onPotentialM3u8AesKey(int i2, String str, String str2, String str3, String str4) {
    }

    @Override // i.lu
    public final void onResourcesNotFetched(int i2, Set set, boolean z) {
    }

    @Override // i.lu
    public final void onResponse(String str, int i2, int i3, int i4, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, String str8, String str9, List list, String str10, boolean z2, String str11, int i5, int i6, int i7, String str12, boolean z3, String str13, String str14) {
    }
}
