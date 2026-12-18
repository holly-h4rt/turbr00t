package i;

import acr.browser.lightning.view.FileNameView;
import android.content.Context;
import android.net.Uri;
import android.text.Html;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.ab2;
import idm.internet.download.manager.Downloader;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bc0 implements li1 {
    public final /* synthetic */ SeekBar O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ TextView f3122;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f3123;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f3124;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f3125;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f3126;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f3127;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f3128;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f3129;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f3130;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ boolean f3131;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f3132;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ TextView f3133;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f3134;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f3135;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f3136;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f3137;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f3138;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f3139;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f3140;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f3141;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f3142;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ eb0 f3143;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ ExecutorService f3144;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f3145;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f3146;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public final /* synthetic */ Downloader f3147;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f3148;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final /* synthetic */ List f3149;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f3150;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f3151;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f3152;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f3153;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f3154;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final /* synthetic */ ib0 f3155;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f3156;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f3157;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f3158;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f3159;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f3160;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ String f3161;

    public bc0(Downloader downloader, MaterialEditText materialEditText, MaterialEditText materialEditText2, DownloadInfo downloadInfo, FileNameView fileNameView, TextView textView, AtomicBoolean atomicBoolean, MaterialEditText materialEditText3, MaterialProgressBar materialProgressBar, MaterialEditText materialEditText4, MaterialEditText materialEditText5, mi1 mi1Var, AtomicReference atomicReference, eb0 eb0Var, ExecutorService executorService, StringBuilder sb, SeekBar seekBar, LinearLayout linearLayout, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, TextView textView2, MaterialBetterSpinner materialBetterSpinner, LinearLayout linearLayout2, LinearLayout linearLayout3, boolean z, AtomicReference atomicReference2, String str, AtomicReference atomicReference3, ib0 ib0Var, CheckBox checkBox4, CheckBox checkBox5, CheckBox checkBox6, SeekBar seekBar2, SeekBar seekBar3, MaterialEditText materialEditText6, MaterialEditText materialEditText7, List list, CheckBox checkBox7, CheckBox checkBox8, CheckBox checkBox9) {
        this.f3147 = downloader;
        this.f3125 = materialEditText;
        this.f3126 = materialEditText2;
        this.f3128 = downloadInfo;
        this.f3127 = fileNameView;
        this.f3122 = textView;
        this.f3123 = atomicBoolean;
        this.f3124 = materialEditText3;
        this.f3145 = materialProgressBar;
        this.f3146 = materialEditText4;
        this.f3140 = materialEditText5;
        this.f3138 = mi1Var;
        this.f3139 = atomicReference;
        this.f3143 = eb0Var;
        this.f3144 = executorService;
        this.f3141 = sb;
        this.O = seekBar;
        this.f3142 = linearLayout;
        this.f3134 = checkBox;
        this.f3135 = checkBox2;
        this.f3132 = checkBox3;
        this.f3133 = textView2;
        this.f3136 = materialBetterSpinner;
        this.f3137 = linearLayout2;
        this.f3130 = linearLayout3;
        this.f3131 = z;
        this.f3129 = atomicReference2;
        this.f3161 = str;
        this.f3160 = atomicReference3;
        this.f3155 = ib0Var;
        this.f3156 = checkBox4;
        this.f3154 = checkBox5;
        this.f3159 = checkBox6;
        this.f3157 = seekBar2;
        this.f3158 = seekBar3;
        this.f3150 = materialEditText6;
        this.f3148 = materialEditText7;
        this.f3149 = list;
        this.f3152 = checkBox7;
        this.f3153 = checkBox8;
        this.f3151 = checkBox9;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:38|39|40|(3:125|126|(21:128|130|131|(21:133|134|135|136|(1:138)|140|141|142|143|144|145|146|147|148|149|150|151|152|65|66|(6:72|(1:74)(1:111)|75|(1:77)(2:101|(1:103)(2:104|(1:106)(2:107|(1:109)(1:110))))|78|(8:84|(1:86)|87|(1:89)(1:100)|90|91|92|93)(2:82|83))(2:70|71))|167|66|(1:68)|72|(0)(0)|75|(0)(0)|78|(1:80)|84|(0)|87|(0)(0)|90|91|92|93))|42|43|44|(29:50|(1:52)|54|55|56|57|58|59|60|61|62|63|65|66|(0)|72|(0)(0)|75|(0)(0)|78|(0)|84|(0)|87|(0)(0)|90|91|92|93)|123|122|66|(0)|72|(0)(0)|75|(0)(0)|78|(0)|84|(0)|87|(0)(0)|90|91|92|93) */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x028c, code lost:
    
        if (r7.m7289() != false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x028e, code lost:
    
        i.d43.m4315(r11.getApplicationContext(), r0.getMessage(), 1);
        r2 = r2;
        r3 = r3;
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x01be, code lost:
    
        if (r7.m7289() != false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03ad  */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.widget.LinearLayout, android.view.View] */
    /* JADX WARN: Type inference failed for: r12v4, types: [android.widget.TextView, android.view.View] */
    /* JADX WARN: Type inference failed for: r13v2, types: [carbon.widget.CheckBox, android.view.View] */
    /* JADX WARN: Type inference failed for: r14v4, types: [android.widget.LinearLayout, android.view.View] */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r15v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.rengwuxian.materialedittext.MaterialEditText, android.widget.EditText] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r3v1, types: [carbon.widget.CheckBox] */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r6v1, types: [acr.browser.lightning.view.FileNameView] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner, android.view.View] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.widget.LinearLayout, android.view.View] */
    @Override // i.li1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        Object obj;
        CheckBox checkBox;
        boolean isTorrent;
        ?? r10;
        ?? r12;
        ?? r13;
        ?? r14;
        AtomicReference atomicReference;
        Context applicationContext;
        CheckBox checkBox2;
        boolean z;
        boolean z2;
        CheckBox checkBox3;
        boolean z3;
        boolean z4;
        boolean z5;
        MaterialEditText materialEditText = this.f3125;
        String m4649 = d43.m4649(materialEditText);
        ?? r2 = this.f3126;
        String m46492 = d43.m4649(r2);
        DownloadInfo downloadInfo = this.f3128;
        boolean isTorrent2 = downloadInfo.isTorrent();
        ?? r6 = this.f3127;
        if (!isTorrent2 || !d43.f4106.get()) {
            r6.setEnabled(true);
        }
        int length = m4649.length();
        TextView textView = this.f3122;
        Downloader downloader = this.f3147;
        if (length == 0) {
            ab2.AnonymousClass0.m(textView, downloader.getString(R.string.title_error) + ": " + downloader.getString(R.string.err_no_download_link), "", 0);
            return;
        }
        boolean isConnectOk = downloadInfo.isConnectOk();
        CheckBox checkBox4 = this.f3156;
        MaterialEditText materialEditText2 = this.f3140;
        MaterialEditText materialEditText3 = this.f3146;
        ?? r8 = this.f3136;
        CheckBox checkBox5 = this.f3132;
        ?? r3 = this.f3135;
        mi1 mi1Var2 = this.f3138;
        if (!isConnectOk && !downloadInfo.isConnecting()) {
            ?? r82 = this.f3123;
            if (!r82.get()) {
                materialEditText.setEnabled(false);
                this.f3124.setEnabled(false);
                this.f3145.setVisibility(0);
                textView.setText("");
                textView.setTag("");
                textView.setVisibility(8);
                downloadInfo.setUri(m4649);
                downloadInfo.setCredentials(materialEditText3.getText().toString().trim(), materialEditText2.getText().toString().trim());
                boolean z6 = d43.f4106.get();
                ExecutorService executorService = this.f3144;
                try {
                    if (z6) {
                        boolean isTorrent3 = downloadInfo.isTorrent();
                        eb0 eb0Var = this.f3143;
                        AtomicReference atomicReference2 = this.f3139;
                        if (isTorrent3) {
                            mi1Var2.m7277(downloader.getString(R.string.add));
                            mi1Var2.m7278(downloader.getString(R.string.start));
                            if (atomicReference2.get() != null) {
                                ((zi0) atomicReference2.get()).m10368();
                            }
                            zi0 zi0Var = new zi0(downloader, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getTorrent().getTorrentFile(), eb0Var, downloadInfo.isProxy());
                            atomicReference2.set(zi0Var);
                            try {
                                executorService.execute(zi0Var);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (mi1Var2.m7289()) {
                                    return;
                                }
                                applicationContext = downloader.getApplicationContext();
                                d43.m4315(applicationContext, th.getMessage(), 1);
                                return;
                            }
                        }
                        if (!d43.m4749(downloadInfo.getUri())) {
                            lx0 lx0Var = new lx0(downloadInfo.getUri());
                            boolean m7014 = lx0Var.m7014();
                            StringBuilder sb = this.f3141;
                            if (m7014) {
                                try {
                                } catch (Throwable unused) {
                                    obj = r3;
                                    r3 = 8;
                                    checkBox2 = checkBox5;
                                    checkBox = checkBox4;
                                    z = false;
                                }
                                if (lx0Var.m7024()) {
                                    if (lx0Var.f9191.getName().toLowerCase(Locale.ROOT).endsWith(".torrent")) {
                                        Torrent torrent = new Torrent();
                                        torrent.setSequential(d43.m4567(downloader.getApplicationContext()).f11080);
                                        z2 = false;
                                        try {
                                            downloadInfo.setDir(d43.m4505(downloader.getApplicationContext(), sb.toString(), 8, false));
                                            r2.setTextProgrammatically(downloadInfo.getDir());
                                            downloadInfo.setTorrent(torrent);
                                            if (atomicReference2.get() != null) {
                                                ((zi0) atomicReference2.get()).m10368();
                                            }
                                            try {
                                                r82 = checkBox5;
                                                try {
                                                    checkBox = checkBox4;
                                                    try {
                                                        obj = r3;
                                                        r3 = 8;
                                                        r2 = 0;
                                                        zi0 zi0Var2 = new zi0(downloader, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getTorrent().getTorrentFile(), eb0Var, downloadInfo.isProxy());
                                                        atomicReference2.set(zi0Var2);
                                                        try {
                                                            executorService.execute(zi0Var2);
                                                            r2 = r2;
                                                            r3 = r3;
                                                            r82 = r82;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            r2 = r2;
                                                            r3 = r3;
                                                            r82 = r82;
                                                            z5 = r2;
                                                            z4 = r3;
                                                            z3 = r82;
                                                        }
                                                    } catch (Throwable unused2) {
                                                        obj = r3;
                                                        r82 = r82;
                                                        r3 = 8;
                                                        r2 = z2;
                                                        isTorrent = downloadInfo.isTorrent();
                                                        ?? r9 = this.f3130;
                                                        r10 = this.f3137;
                                                        r12 = this.f3133;
                                                        r13 = this.f3134;
                                                        r14 = this.f3142;
                                                        if (!isTorrent) {
                                                        }
                                                        r14.setVisibility(r3);
                                                        r13.setVisibility(r3);
                                                        r6.setEnabled(true);
                                                        obj.setVisibility(r2);
                                                        r82.setVisibility(r2);
                                                        r12.setVisibility(r2);
                                                        r8.setVisibility(r2);
                                                        r10.setVisibility(r2);
                                                        if (d43.m4749(downloader.f17725)) {
                                                        }
                                                        if (!d43.m4675(downloadInfo.getUri())) {
                                                        }
                                                        if (this.f3131) {
                                                        }
                                                        atomicReference = this.f3160;
                                                        if (atomicReference.get() != null) {
                                                        }
                                                        String uri = downloadInfo.getUri();
                                                        String dir = downloadInfo.getDir();
                                                        long finished = downloadInfo.getFinished();
                                                        CheckBox checkBox6 = checkBox;
                                                        String user = downloadInfo.getUser();
                                                        String pass = downloadInfo.getPass();
                                                        String userAgent = downloadInfo.getUserAgent();
                                                        String cookies = downloadInfo.getCookies();
                                                        boolean isChecked = checkBox6.isChecked();
                                                        String referer = downloadInfo.getReferer();
                                                        String refererOriginal = downloadInfo.getRefererOriginal();
                                                        boolean isWifiOnly = downloadInfo.isWifiOnly();
                                                        String nameTitle = downloadInfo.getNameTitle();
                                                        if (!downloader.f17724) {
                                                        }
                                                        CharSequence[] charSequenceArr = new CharSequence[2];
                                                        charSequenceArr[r2] = nameTitle;
                                                        charSequenceArr[1] = r6;
                                                        pu puVar = new pu(downloader, null, uri, dir, finished, user, pass, this.f3155, userAgent, cookies, true, isChecked, referer, refererOriginal, isWifiOnly, d43.m4429(charSequenceArr), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                                        atomicReference.set(puVar);
                                                        executorService.execute(puVar);
                                                        return;
                                                    }
                                                } catch (Throwable unused3) {
                                                    obj = r3;
                                                    checkBox3 = r82;
                                                    checkBox = checkBox4;
                                                    r82 = checkBox3;
                                                    r3 = 8;
                                                    r2 = z2;
                                                    isTorrent = downloadInfo.isTorrent();
                                                    ?? r92 = this.f3130;
                                                    r10 = this.f3137;
                                                    r12 = this.f3133;
                                                    r13 = this.f3134;
                                                    r14 = this.f3142;
                                                    if (!isTorrent) {
                                                    }
                                                    r14.setVisibility(r3);
                                                    r13.setVisibility(r3);
                                                    r6.setEnabled(true);
                                                    obj.setVisibility(r2);
                                                    r82.setVisibility(r2);
                                                    r12.setVisibility(r2);
                                                    r8.setVisibility(r2);
                                                    r10.setVisibility(r2);
                                                    if (d43.m4749(downloader.f17725)) {
                                                    }
                                                    if (!d43.m4675(downloadInfo.getUri())) {
                                                    }
                                                    if (this.f3131) {
                                                    }
                                                    atomicReference = this.f3160;
                                                    if (atomicReference.get() != null) {
                                                    }
                                                    String uri2 = downloadInfo.getUri();
                                                    String dir2 = downloadInfo.getDir();
                                                    long finished2 = downloadInfo.getFinished();
                                                    CheckBox checkBox62 = checkBox;
                                                    String user2 = downloadInfo.getUser();
                                                    String pass2 = downloadInfo.getPass();
                                                    String userAgent2 = downloadInfo.getUserAgent();
                                                    String cookies2 = downloadInfo.getCookies();
                                                    boolean isChecked2 = checkBox62.isChecked();
                                                    String referer2 = downloadInfo.getReferer();
                                                    String refererOriginal2 = downloadInfo.getRefererOriginal();
                                                    boolean isWifiOnly2 = downloadInfo.isWifiOnly();
                                                    String nameTitle2 = downloadInfo.getNameTitle();
                                                    if (!downloader.f17724) {
                                                    }
                                                    CharSequence[] charSequenceArr2 = new CharSequence[2];
                                                    charSequenceArr2[r2] = nameTitle2;
                                                    charSequenceArr2[1] = r6;
                                                    pu puVar2 = new pu(downloader, null, uri2, dir2, finished2, user2, pass2, this.f3155, userAgent2, cookies2, true, isChecked2, referer2, refererOriginal2, isWifiOnly2, d43.m4429(charSequenceArr2), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                                    atomicReference.set(puVar2);
                                                    executorService.execute(puVar2);
                                                    return;
                                                }
                                            } catch (Throwable unused4) {
                                                obj = r3;
                                                checkBox3 = checkBox5;
                                            }
                                        } catch (Throwable unused5) {
                                            obj = r3;
                                            r3 = 8;
                                            r82 = checkBox5;
                                            r2 = 0;
                                            checkBox = checkBox4;
                                        }
                                        isTorrent = downloadInfo.isTorrent();
                                        ?? r922 = this.f3130;
                                        r10 = this.f3137;
                                        r12 = this.f3133;
                                        r13 = this.f3134;
                                        r14 = this.f3142;
                                        if (!isTorrent && d43.f4106.get()) {
                                            this.O.setProgress(d43.m4602(downloadInfo.getUpLimit(), true));
                                            r14.setVisibility(r2);
                                            r13.setVisibility(r2);
                                            r6.setEnabled(r2);
                                            obj.setVisibility(r3);
                                            r82.setVisibility(r3);
                                            r12.setVisibility(r3);
                                            r8.setVisibility(r3);
                                            r10.setVisibility(r3);
                                            r922.setVisibility(r3);
                                            return;
                                        }
                                        r14.setVisibility(r3);
                                        r13.setVisibility(r3);
                                        r6.setEnabled(true);
                                        obj.setVisibility(r2);
                                        r82.setVisibility(r2);
                                        r12.setVisibility(r2);
                                        r8.setVisibility(r2);
                                        r10.setVisibility(r2);
                                        if (d43.m4749(downloader.f17725)) {
                                            r922.setVisibility(r3);
                                        } else {
                                            r922.setVisibility(r2);
                                        }
                                        va3 va3Var = !d43.m4675(downloadInfo.getUri()) ? va3.REDDIT : d43.m4684(downloadInfo.getUri()) ? va3.PINTEREST : d43.m4753(downloadInfo.getUri()) ? va3.GOOGLE_APP_IMAGE : d43.m4279(downloadInfo.getUri()) ? va3.TIKTOK : va3.NONE;
                                        if (this.f3131 && va3Var != va3.NONE) {
                                            new wb0(this, va3Var).execute();
                                            return;
                                        }
                                        atomicReference = this.f3160;
                                        if (atomicReference.get() != null) {
                                            ((pu) atomicReference.get()).m8258();
                                        }
                                        String uri22 = downloadInfo.getUri();
                                        String dir22 = downloadInfo.getDir();
                                        long finished22 = downloadInfo.getFinished();
                                        CheckBox checkBox622 = checkBox;
                                        String user22 = downloadInfo.getUser();
                                        String pass22 = downloadInfo.getPass();
                                        String userAgent22 = downloadInfo.getUserAgent();
                                        String cookies22 = downloadInfo.getCookies();
                                        boolean isChecked22 = checkBox622.isChecked();
                                        String referer22 = downloadInfo.getReferer();
                                        String refererOriginal22 = downloadInfo.getRefererOriginal();
                                        boolean isWifiOnly22 = downloadInfo.isWifiOnly();
                                        String nameTitle22 = downloadInfo.getNameTitle();
                                        String str = !downloader.f17724 ? null : this.f3161;
                                        CharSequence[] charSequenceArr22 = new CharSequence[2];
                                        charSequenceArr22[r2] = nameTitle22;
                                        charSequenceArr22[1] = str;
                                        pu puVar22 = new pu(downloader, null, uri22, dir22, finished22, user22, pass22, this.f3155, userAgent22, cookies22, true, isChecked22, referer22, refererOriginal22, isWifiOnly22, d43.m4429(charSequenceArr22), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                        atomicReference.set(puVar22);
                                        executorService.execute(puVar22);
                                        return;
                                    }
                                    obj = r3;
                                    r3 = 8;
                                    checkBox = checkBox4;
                                    r2 = 0;
                                    r82 = checkBox5;
                                    isTorrent = downloadInfo.isTorrent();
                                    ?? r9222 = this.f3130;
                                    r10 = this.f3137;
                                    r12 = this.f3133;
                                    r13 = this.f3134;
                                    r14 = this.f3142;
                                    if (!isTorrent) {
                                    }
                                    r14.setVisibility(r3);
                                    r13.setVisibility(r3);
                                    r6.setEnabled(true);
                                    obj.setVisibility(r2);
                                    r82.setVisibility(r2);
                                    r12.setVisibility(r2);
                                    r8.setVisibility(r2);
                                    r10.setVisibility(r2);
                                    if (d43.m4749(downloader.f17725)) {
                                    }
                                    if (!d43.m4675(downloadInfo.getUri())) {
                                    }
                                    if (this.f3131) {
                                    }
                                    atomicReference = this.f3160;
                                    if (atomicReference.get() != null) {
                                    }
                                    String uri222 = downloadInfo.getUri();
                                    String dir222 = downloadInfo.getDir();
                                    long finished222 = downloadInfo.getFinished();
                                    CheckBox checkBox6222 = checkBox;
                                    String user222 = downloadInfo.getUser();
                                    String pass222 = downloadInfo.getPass();
                                    String userAgent222 = downloadInfo.getUserAgent();
                                    String cookies222 = downloadInfo.getCookies();
                                    boolean isChecked222 = checkBox6222.isChecked();
                                    String referer222 = downloadInfo.getReferer();
                                    String refererOriginal222 = downloadInfo.getRefererOriginal();
                                    boolean isWifiOnly222 = downloadInfo.isWifiOnly();
                                    String nameTitle222 = downloadInfo.getNameTitle();
                                    if (!downloader.f17724) {
                                    }
                                    CharSequence[] charSequenceArr222 = new CharSequence[2];
                                    charSequenceArr222[r2] = nameTitle222;
                                    charSequenceArr222[1] = str;
                                    pu puVar222 = new pu(downloader, null, uri222, dir222, finished222, user222, pass222, this.f3155, userAgent222, cookies222, true, isChecked222, referer222, refererOriginal222, isWifiOnly222, d43.m4429(charSequenceArr222), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                    atomicReference.set(puVar222);
                                    executorService.execute(puVar222);
                                    return;
                                }
                            }
                            obj = r3;
                            r3 = 8;
                            checkBox2 = checkBox5;
                            checkBox = checkBox4;
                            z = false;
                            Uri parse = Uri.parse(downloadInfo.getUri());
                            if (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("magnet")) {
                                Torrent torrent2 = new Torrent();
                                torrent2.setSequential(d43.m4567(downloader.getApplicationContext()).f11080);
                                downloadInfo.setDir(d43.m4505(downloader.getApplicationContext(), sb.toString(), 8, false));
                                r2.setTextProgrammatically(downloadInfo.getDir());
                                downloadInfo.setTorrent(torrent2);
                                r82.set(true);
                                d43.m4224(downloadInfo);
                                mi1Var2.m7277(downloader.getString(R.string.add));
                                mi1Var2.m7278(downloader.getString(R.string.start));
                                if (atomicReference2.get() != null) {
                                    ((zi0) atomicReference2.get()).m10368();
                                }
                                r82 = checkBox2;
                                try {
                                    z2 = false;
                                    try {
                                        r2 = 0;
                                        zi0 zi0Var3 = new zi0(downloader, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getTorrent().getTorrentFile(), eb0Var, downloadInfo.isProxy());
                                        atomicReference2.set(zi0Var3);
                                        try {
                                            executorService.execute(zi0Var3);
                                            r2 = r2;
                                            r3 = r3;
                                            r82 = r82;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r2 = r2;
                                            r3 = r3;
                                            r82 = r82;
                                            z5 = r2;
                                            z4 = r3;
                                            z3 = r82;
                                        }
                                    } catch (Throwable unused6) {
                                        r2 = z2;
                                        isTorrent = downloadInfo.isTorrent();
                                        ?? r92222 = this.f3130;
                                        r10 = this.f3137;
                                        r12 = this.f3133;
                                        r13 = this.f3134;
                                        r14 = this.f3142;
                                        if (!isTorrent) {
                                        }
                                        r14.setVisibility(r3);
                                        r13.setVisibility(r3);
                                        r6.setEnabled(true);
                                        obj.setVisibility(r2);
                                        r82.setVisibility(r2);
                                        r12.setVisibility(r2);
                                        r8.setVisibility(r2);
                                        r10.setVisibility(r2);
                                        if (d43.m4749(downloader.f17725)) {
                                        }
                                        if (!d43.m4675(downloadInfo.getUri())) {
                                        }
                                        if (this.f3131) {
                                        }
                                        atomicReference = this.f3160;
                                        if (atomicReference.get() != null) {
                                        }
                                        String uri2222 = downloadInfo.getUri();
                                        String dir2222 = downloadInfo.getDir();
                                        long finished2222 = downloadInfo.getFinished();
                                        CheckBox checkBox62222 = checkBox;
                                        String user2222 = downloadInfo.getUser();
                                        String pass2222 = downloadInfo.getPass();
                                        String userAgent2222 = downloadInfo.getUserAgent();
                                        String cookies2222 = downloadInfo.getCookies();
                                        boolean isChecked2222 = checkBox62222.isChecked();
                                        String referer2222 = downloadInfo.getReferer();
                                        String refererOriginal2222 = downloadInfo.getRefererOriginal();
                                        boolean isWifiOnly2222 = downloadInfo.isWifiOnly();
                                        String nameTitle2222 = downloadInfo.getNameTitle();
                                        if (!downloader.f17724) {
                                        }
                                        CharSequence[] charSequenceArr2222 = new CharSequence[2];
                                        charSequenceArr2222[r2] = nameTitle2222;
                                        charSequenceArr2222[1] = str;
                                        pu puVar2222 = new pu(downloader, null, uri2222, dir2222, finished2222, user2222, pass2222, this.f3155, userAgent2222, cookies2222, true, isChecked2222, referer2222, refererOriginal2222, isWifiOnly2222, d43.m4429(charSequenceArr2222), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                        atomicReference.set(puVar2222);
                                        executorService.execute(puVar2222);
                                        return;
                                    }
                                } catch (Throwable unused7) {
                                }
                                isTorrent = downloadInfo.isTorrent();
                                ?? r922222 = this.f3130;
                                r10 = this.f3137;
                                r12 = this.f3133;
                                r13 = this.f3134;
                                r14 = this.f3142;
                                if (!isTorrent) {
                                }
                                r14.setVisibility(r3);
                                r13.setVisibility(r3);
                                r6.setEnabled(true);
                                obj.setVisibility(r2);
                                r82.setVisibility(r2);
                                r12.setVisibility(r2);
                                r8.setVisibility(r2);
                                r10.setVisibility(r2);
                                if (d43.m4749(downloader.f17725)) {
                                }
                                if (!d43.m4675(downloadInfo.getUri())) {
                                }
                                if (this.f3131) {
                                }
                                atomicReference = this.f3160;
                                if (atomicReference.get() != null) {
                                }
                                String uri22222 = downloadInfo.getUri();
                                String dir22222 = downloadInfo.getDir();
                                long finished22222 = downloadInfo.getFinished();
                                CheckBox checkBox622222 = checkBox;
                                String user22222 = downloadInfo.getUser();
                                String pass22222 = downloadInfo.getPass();
                                String userAgent22222 = downloadInfo.getUserAgent();
                                String cookies22222 = downloadInfo.getCookies();
                                boolean isChecked22222 = checkBox622222.isChecked();
                                String referer22222 = downloadInfo.getReferer();
                                String refererOriginal22222 = downloadInfo.getRefererOriginal();
                                boolean isWifiOnly22222 = downloadInfo.isWifiOnly();
                                String nameTitle22222 = downloadInfo.getNameTitle();
                                if (!downloader.f17724) {
                                }
                                CharSequence[] charSequenceArr22222 = new CharSequence[2];
                                charSequenceArr22222[r2] = nameTitle22222;
                                charSequenceArr22222[1] = str;
                                pu puVar22222 = new pu(downloader, null, uri22222, dir22222, finished22222, user22222, pass22222, this.f3155, userAgent22222, cookies22222, true, isChecked22222, referer22222, refererOriginal22222, isWifiOnly22222, d43.m4429(charSequenceArr22222), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                atomicReference.set(puVar22222);
                                executorService.execute(puVar22222);
                                return;
                            }
                            r82 = checkBox2;
                            r2 = z;
                            isTorrent = downloadInfo.isTorrent();
                            ?? r9222222 = this.f3130;
                            r10 = this.f3137;
                            r12 = this.f3133;
                            r13 = this.f3134;
                            r14 = this.f3142;
                            if (!isTorrent) {
                            }
                            r14.setVisibility(r3);
                            r13.setVisibility(r3);
                            r6.setEnabled(true);
                            obj.setVisibility(r2);
                            r82.setVisibility(r2);
                            r12.setVisibility(r2);
                            r8.setVisibility(r2);
                            r10.setVisibility(r2);
                            if (d43.m4749(downloader.f17725)) {
                            }
                            if (!d43.m4675(downloadInfo.getUri())) {
                            }
                            if (this.f3131) {
                            }
                            atomicReference = this.f3160;
                            if (atomicReference.get() != null) {
                            }
                            String uri222222 = downloadInfo.getUri();
                            String dir222222 = downloadInfo.getDir();
                            long finished222222 = downloadInfo.getFinished();
                            CheckBox checkBox6222222 = checkBox;
                            String user222222 = downloadInfo.getUser();
                            String pass222222 = downloadInfo.getPass();
                            String userAgent222222 = downloadInfo.getUserAgent();
                            String cookies222222 = downloadInfo.getCookies();
                            boolean isChecked222222 = checkBox6222222.isChecked();
                            String referer222222 = downloadInfo.getReferer();
                            String refererOriginal222222 = downloadInfo.getRefererOriginal();
                            boolean isWifiOnly222222 = downloadInfo.isWifiOnly();
                            String nameTitle222222 = downloadInfo.getNameTitle();
                            if (!downloader.f17724) {
                            }
                            CharSequence[] charSequenceArr222222 = new CharSequence[2];
                            charSequenceArr222222[r2] = nameTitle222222;
                            charSequenceArr222222[1] = str;
                            pu puVar222222 = new pu(downloader, null, uri222222, dir222222, finished222222, user222222, pass222222, this.f3155, userAgent222222, cookies222222, true, isChecked222222, referer222222, refererOriginal222222, isWifiOnly222222, d43.m4429(charSequenceArr222222), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                            atomicReference.set(puVar222222);
                            executorService.execute(puVar222222);
                            return;
                        }
                    }
                    executorService.execute(puVar222222);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    if (mi1Var2.m7289()) {
                        return;
                    }
                    applicationContext = downloader.getApplicationContext();
                    d43.m4315(applicationContext, th.getMessage(), 1);
                    return;
                }
                obj = r3;
                r3 = 8;
                r82 = checkBox5;
                checkBox = checkBox4;
                r2 = 0;
                isTorrent = downloadInfo.isTorrent();
                ?? r92222222 = this.f3130;
                r10 = this.f3137;
                r12 = this.f3133;
                r13 = this.f3134;
                r14 = this.f3142;
                if (!isTorrent) {
                }
                r14.setVisibility(r3);
                r13.setVisibility(r3);
                r6.setEnabled(true);
                obj.setVisibility(r2);
                r82.setVisibility(r2);
                r12.setVisibility(r2);
                r8.setVisibility(r2);
                r10.setVisibility(r2);
                if (d43.m4749(downloader.f17725)) {
                }
                if (!d43.m4675(downloadInfo.getUri())) {
                }
                if (this.f3131) {
                }
                atomicReference = this.f3160;
                if (atomicReference.get() != null) {
                }
                String uri2222222 = downloadInfo.getUri();
                String dir2222222 = downloadInfo.getDir();
                long finished2222222 = downloadInfo.getFinished();
                CheckBox checkBox62222222 = checkBox;
                String user2222222 = downloadInfo.getUser();
                String pass2222222 = downloadInfo.getPass();
                String userAgent2222222 = downloadInfo.getUserAgent();
                String cookies2222222 = downloadInfo.getCookies();
                boolean isChecked2222222 = checkBox62222222.isChecked();
                String referer2222222 = downloadInfo.getReferer();
                String refererOriginal2222222 = downloadInfo.getRefererOriginal();
                boolean isWifiOnly2222222 = downloadInfo.isWifiOnly();
                String nameTitle2222222 = downloadInfo.getNameTitle();
                if (!downloader.f17724) {
                }
                CharSequence[] charSequenceArr2222222 = new CharSequence[2];
                charSequenceArr2222222[r2] = nameTitle2222222;
                charSequenceArr2222222[1] = str;
                pu puVar2222222 = new pu(downloader, null, uri2222222, dir2222222, finished2222222, user2222222, pass2222222, this.f3155, userAgent2222222, cookies2222222, true, isChecked2222222, referer2222222, refererOriginal2222222, isWifiOnly2222222, d43.m4429(charSequenceArr2222222), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                atomicReference.set(puVar2222222);
            }
        }
        if (m46492.length() == 0) {
            ab2.AnonymousClass0.m(textView, downloader.getString(R.string.title_error) + ": " + downloader.getString(R.string.err_no_download_location), "", 0);
            return;
        }
        CheckBox checkBox7 = this.f3154;
        mb0 mb0Var = new mb0(this, downloadInfo, m46492, (MaterialBetterSpinner) r8, m4649, (FileNameView) r6, checkBox7, (CheckBox) r3, checkBox5, this.f3159, checkBox4, this.f3157, this.f3158, materialEditText3, materialEditText2, this.O, this.f3134, this.f3150, this.f3148, this.f3149, textView, mi1Var, mi1Var2, this.f3152, this.f3153, this.f3151);
        if (!checkBox7.isChecked() || d43.m4288(downloader.getApplicationContext())) {
            mb0Var.run();
            return;
        }
        new ei1(downloader).canceledOnTouchOutside(false).content(Html.fromHtml(downloader.getString(R.string.war_wifi_only_but_not_connected, "<b>" + downloader.getString(R.string.wifi_only) + "</b>"))).positiveText(downloader.getString(R.string.action_yes)).negativeText(downloader.getString(R.string.action_no)).onPositive(new vb0(checkBox7, 0)).dismissListener(new k60(mb0Var, 2)).show();
    }
}
