package i;

import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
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
import idm.internet.download.manager.MainActivity;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class je1 implements li1 {
    public final /* synthetic */ sd1 O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ TextView f7731;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ boolean f7732;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7733;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f7734;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f7735;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7736;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7737;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f7738;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ TextView f7739;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f7740;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f7741;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7742;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f7743;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f7744;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7745;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7746;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f7747;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7748;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7749;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f7750;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ ExecutorService f7751;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7752;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f7753;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7754;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f7755;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7756;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7757;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7758;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f7759;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7760;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f7761;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f7762;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f7763;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final /* synthetic */ boolean f7764;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final /* synthetic */ List f7765;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final /* synthetic */ String f7766;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f7767;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final /* synthetic */ xd1 f7768;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7769;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f7770;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f7771;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f7772;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f7773;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public final /* synthetic */ boolean f7774;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f7775;

    public je1(MainActivity mainActivity, DownloadInfo downloadInfo, FileNameView fileNameView, MaterialEditText materialEditText, MaterialEditText materialEditText2, TextView textView, boolean z, CheckBox checkBox, CheckBox checkBox2, AtomicBoolean atomicBoolean, MaterialEditText materialEditText3, MaterialProgressBar materialProgressBar, MaterialEditText materialEditText4, MaterialEditText materialEditText5, mi1 mi1Var, AtomicReference atomicReference, sd1 sd1Var, ExecutorService executorService, StringBuilder sb, SeekBar seekBar, LinearLayout linearLayout, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, TextView textView2, MaterialBetterSpinner materialBetterSpinner, LinearLayout linearLayout2, LinearLayout linearLayout3, AtomicReference atomicReference2, AtomicReference atomicReference3, xd1 xd1Var, String str, CheckBox checkBox6, CheckBox checkBox7, SeekBar seekBar2, SeekBar seekBar3, MaterialEditText materialEditText6, MaterialEditText materialEditText7, boolean z2, List list, boolean z3, CheckBox checkBox8, AtomicBoolean atomicBoolean2, CheckBox checkBox9, CheckBox checkBox10, boolean z4) {
        this.f7775 = mainActivity;
        this.f7734 = downloadInfo;
        this.f7735 = fileNameView;
        this.f7737 = materialEditText;
        this.f7736 = materialEditText2;
        this.f7731 = textView;
        this.f7732 = z;
        this.f7733 = checkBox;
        this.f7754 = checkBox2;
        this.f7755 = atomicBoolean;
        this.f7749 = materialEditText3;
        this.f7747 = materialProgressBar;
        this.f7748 = materialEditText4;
        this.f7752 = materialEditText5;
        this.f7753 = mi1Var;
        this.f7750 = atomicReference;
        this.O = sd1Var;
        this.f7751 = executorService;
        this.f7743 = sb;
        this.f7744 = seekBar;
        this.f7741 = linearLayout;
        this.f7742 = checkBox3;
        this.f7745 = checkBox4;
        this.f7746 = checkBox5;
        this.f7739 = textView2;
        this.f7740 = materialBetterSpinner;
        this.f7738 = linearLayout2;
        this.f7773 = linearLayout3;
        this.f7772 = atomicReference2;
        this.f7767 = atomicReference3;
        this.f7768 = xd1Var;
        this.f7766 = str;
        this.f7771 = checkBox6;
        this.f7769 = checkBox7;
        this.f7770 = seekBar2;
        this.f7762 = seekBar3;
        this.f7760 = materialEditText6;
        this.f7761 = materialEditText7;
        this.f7764 = z2;
        this.f7765 = list;
        this.f7763 = z3;
        this.f7758 = checkBox8;
        this.f7759 = atomicBoolean2;
        this.f7756 = checkBox9;
        this.f7757 = checkBox10;
        this.f7774 = z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:177:0x02ef, code lost:
    
        if (r3.m7289() != false) goto L128;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x031f  */
    /* JADX WARN: Type inference failed for: r10v7, types: [android.widget.LinearLayout, android.view.View] */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.widget.TextView, android.view.View] */
    /* JADX WARN: Type inference failed for: r13v3, types: [carbon.widget.CheckBox, android.view.View] */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.widget.LinearLayout, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner, android.view.View] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [acr.browser.lightning.view.FileNameView] */
    /* JADX WARN: Type inference failed for: r7v1, types: [carbon.widget.CheckBox, android.view.View] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v2, types: [carbon.widget.CheckBox, android.view.View] */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.widget.LinearLayout, android.view.View] */
    @Override // i.li1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        CheckBox checkBox;
        ?? r7;
        ?? r4;
        boolean isTorrent;
        ?? r9;
        ?? r10;
        ?? r12;
        ?? r13;
        ?? r14;
        AtomicReference atomicReference;
        Context applicationContext;
        Uri parse;
        MultiPostSocialMediaDownloadDialog multiPostSocialMediaDownloadDialog;
        DownloadInfo downloadInfo = this.f7734;
        boolean isTorrent2 = downloadInfo.isTorrent();
        ?? r6 = this.f7735;
        if (!isTorrent2 || !d43.f4106.get()) {
            r6.setEnabled(true);
        }
        MaterialEditText materialEditText = this.f7737;
        String m4649 = d43.m4649(materialEditText);
        MaterialEditText materialEditText2 = this.f7736;
        String m46492 = d43.m4649(materialEditText2);
        int length = m4649.length();
        TextView textView = this.f7731;
        MainActivity mainActivity = this.f7775;
        if (length == 0) {
            ab2.AnonymousClass0.m(textView, mainActivity.getString(R.string.title_error) + ": " + mainActivity.getString(R.string.err_no_download_link), "", 0);
            return;
        }
        boolean z = this.f7732;
        boolean m4754 = z ? false : d43.m4754(m4649);
        CheckBox checkBox2 = this.f7733;
        boolean isChecked = checkBox2.isChecked();
        CheckBox checkBox3 = this.f7754;
        if (isChecked || z) {
            checkBox = checkBox3;
        } else {
            checkBox = checkBox3;
            if (d43.m4574(m4649) == va3.MEGA_FOLDER || m4754) {
                fc0 fc0Var = new fc0(mainActivity, m4649, checkBox.isChecked(), mainActivity);
                fc0Var.f5500 = m4754;
                fc0Var.m5342();
                mi1Var.dismiss();
            }
        }
        if (!checkBox2.isChecked() && !z && d43.m4698(m4649)) {
            multiPostSocialMediaDownloadDialog = new MultiPostSocialMediaDownloadDialog(m4649, va3.TUMBLR, checkBox.isChecked(), mainActivity);
        } else {
            if (checkBox2.isChecked() || z || !d43.m4205(m4649)) {
                boolean isChecked2 = checkBox2.isChecked();
                MaterialEditText materialEditText3 = this.f7752;
                MaterialEditText materialEditText4 = this.f7748;
                ?? r3 = this.f7740;
                ?? r72 = this.f7746;
                ?? r8 = this.f7745;
                mi1 mi1Var2 = this.f7753;
                if (!isChecked2 && !downloadInfo.isConnectOk() && !downloadInfo.isConnecting()) {
                    AtomicBoolean atomicBoolean = this.f7755;
                    if (!atomicBoolean.get()) {
                        materialEditText.setEnabled(false);
                        this.f7749.setEnabled(false);
                        this.f7747.setVisibility(0);
                        textView.setText("");
                        textView.setTag("");
                        textView.setVisibility(8);
                        downloadInfo.setUri(m4649);
                        downloadInfo.setCredentials(materialEditText4.getText().toString().trim(), materialEditText3.getText().toString().trim());
                        boolean z2 = d43.f4106.get();
                        ExecutorService executorService = this.f7751;
                        try {
                            if (z2) {
                                boolean isTorrent3 = downloadInfo.isTorrent();
                                sd1 sd1Var = this.O;
                                AtomicReference atomicReference2 = this.f7750;
                                if (isTorrent3) {
                                    mi1Var2.m7277(checkBox2.isChecked() ? null : mainActivity.getString(R.string.add));
                                    mi1Var2.m7278(mainActivity.getString(R.string.start));
                                    if (atomicReference2.get() != null) {
                                        ((zi0) atomicReference2.get()).m10368();
                                    }
                                    zi0 zi0Var = new zi0(mainActivity, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getTorrent().getTorrentFile(), sd1Var, downloadInfo.isProxy());
                                    atomicReference2.set(zi0Var);
                                    try {
                                        executorService.execute(zi0Var);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (mi1Var2.m7289()) {
                                            return;
                                        }
                                        applicationContext = mainActivity.getApplicationContext();
                                        d43.m4315(applicationContext, th.getMessage(), 1);
                                        return;
                                    }
                                }
                                if (!d43.m4749(downloadInfo.getUri())) {
                                    lx0 lx0Var = new lx0(downloadInfo.getUri());
                                    boolean m7014 = lx0Var.m7014();
                                    StringBuilder sb = this.f7743;
                                    if (!m7014 || !lx0Var.m7024()) {
                                        try {
                                            parse = Uri.parse(downloadInfo.getUri());
                                        } catch (Throwable unused) {
                                        }
                                        if (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("magnet")) {
                                            Torrent torrent = new Torrent();
                                            torrent.setSequential(d43.m4567(mainActivity.getApplicationContext()).f11080);
                                            downloadInfo.setDir(d43.m4505(mainActivity.getApplicationContext(), sb.toString(), 8, false));
                                            materialEditText2.setTextProgrammatically(downloadInfo.getDir());
                                            downloadInfo.setTorrent(torrent);
                                            atomicBoolean.set(true);
                                            d43.m4224(downloadInfo);
                                            mi1Var2.m7277(checkBox2.isChecked() ? null : mainActivity.getString(R.string.add));
                                            mi1Var2.m7278(mainActivity.getString(R.string.start));
                                            if (atomicReference2.get() != null) {
                                                ((zi0) atomicReference2.get()).m10368();
                                            }
                                            try {
                                                try {
                                                    r7 = 8;
                                                    r4 = 0;
                                                    try {
                                                        zi0 zi0Var2 = new zi0(mainActivity, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getTorrent().getTorrentFile(), sd1Var, downloadInfo.isProxy());
                                                        atomicReference2.set(zi0Var2);
                                                        try {
                                                            executorService.execute(zi0Var2);
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            r4 = r4;
                                                            r7 = r7;
                                                        }
                                                    } catch (Throwable unused2) {
                                                    }
                                                } catch (Throwable unused3) {
                                                    r7 = 8;
                                                    r4 = 0;
                                                    isTorrent = downloadInfo.isTorrent();
                                                    r9 = this.f7773;
                                                    r10 = this.f7738;
                                                    r12 = this.f7739;
                                                    r13 = this.f7742;
                                                    r14 = this.f7741;
                                                    if (!isTorrent) {
                                                    }
                                                    r14.setVisibility(r7);
                                                    r13.setVisibility(r7);
                                                    r6.setEnabled(true);
                                                    r8.setVisibility(r4);
                                                    r72.setVisibility(r4);
                                                    r12.setVisibility(r4);
                                                    r3.setVisibility(r4);
                                                    r10.setVisibility(r4);
                                                    r9.setVisibility(r4);
                                                    if (d43.m4675(downloadInfo.getUri())) {
                                                    }
                                                    if (z) {
                                                    }
                                                    atomicReference = this.f7767;
                                                    if (atomicReference.get() != null) {
                                                    }
                                                    String uri = downloadInfo.getUri();
                                                    String dir = downloadInfo.getDir();
                                                    long finished = downloadInfo.getFinished();
                                                    CheckBox checkBox4 = checkBox;
                                                    String user = downloadInfo.getUser();
                                                    String pass = downloadInfo.getPass();
                                                    String userAgent = downloadInfo.getUserAgent();
                                                    boolean isChecked3 = checkBox4.isChecked();
                                                    String referer = downloadInfo.getReferer();
                                                    String refererOriginal = downloadInfo.getRefererOriginal();
                                                    boolean isWifiOnly = downloadInfo.isWifiOnly();
                                                    CharSequence[] charSequenceArr = new CharSequence[2];
                                                    charSequenceArr[r4] = downloadInfo.getNameTitle();
                                                    charSequenceArr[1] = this.f7766;
                                                    pu puVar = new pu(mainActivity, null, uri, dir, finished, user, pass, this.f7768, userAgent, null, true, isChecked3, referer, refererOriginal, isWifiOnly, d43.m4429(charSequenceArr), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                                    atomicReference.set(puVar);
                                                    executorService.execute(puVar);
                                                    return;
                                                }
                                            } catch (Throwable unused4) {
                                                r7 = 8;
                                            }
                                            isTorrent = downloadInfo.isTorrent();
                                            r9 = this.f7773;
                                            r10 = this.f7738;
                                            r12 = this.f7739;
                                            r13 = this.f7742;
                                            r14 = this.f7741;
                                            if (!isTorrent && d43.f4106.get()) {
                                                this.f7744.setProgress(d43.m4602(downloadInfo.getUpLimit(), true));
                                                r14.setVisibility(r4);
                                                r13.setVisibility(r4);
                                                r6.setEnabled(r4);
                                                r8.setVisibility(r7);
                                                r72.setVisibility(r7);
                                                r12.setVisibility(r7);
                                                r3.setVisibility(r7);
                                                r10.setVisibility(r7);
                                                r9.setVisibility(r7);
                                                return;
                                            }
                                            r14.setVisibility(r7);
                                            r13.setVisibility(r7);
                                            r6.setEnabled(true);
                                            r8.setVisibility(r4);
                                            r72.setVisibility(r4);
                                            r12.setVisibility(r4);
                                            r3.setVisibility(r4);
                                            r10.setVisibility(r4);
                                            r9.setVisibility(r4);
                                            va3 va3Var = d43.m4675(downloadInfo.getUri()) ? va3.REDDIT : d43.m4684(downloadInfo.getUri()) ? va3.PINTEREST : d43.m4753(downloadInfo.getUri()) ? va3.GOOGLE_APP_IMAGE : d43.m4279(downloadInfo.getUri()) ? va3.TIKTOK : va3.NONE;
                                            if (z && va3Var != va3.NONE) {
                                                new wb0(this, va3Var).execute();
                                                return;
                                            }
                                            atomicReference = this.f7767;
                                            if (atomicReference.get() != null) {
                                                ((pu) atomicReference.get()).m8258();
                                            }
                                            String uri2 = downloadInfo.getUri();
                                            String dir2 = downloadInfo.getDir();
                                            long finished2 = downloadInfo.getFinished();
                                            CheckBox checkBox42 = checkBox;
                                            String user2 = downloadInfo.getUser();
                                            String pass2 = downloadInfo.getPass();
                                            String userAgent2 = downloadInfo.getUserAgent();
                                            boolean isChecked32 = checkBox42.isChecked();
                                            String referer2 = downloadInfo.getReferer();
                                            String refererOriginal2 = downloadInfo.getRefererOriginal();
                                            boolean isWifiOnly2 = downloadInfo.isWifiOnly();
                                            CharSequence[] charSequenceArr2 = new CharSequence[2];
                                            charSequenceArr2[r4] = downloadInfo.getNameTitle();
                                            charSequenceArr2[1] = this.f7766;
                                            pu puVar2 = new pu(mainActivity, null, uri2, dir2, finished2, user2, pass2, this.f7768, userAgent2, null, true, isChecked32, referer2, refererOriginal2, isWifiOnly2, d43.m4429(charSequenceArr2), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                            atomicReference.set(puVar2);
                                            executorService.execute(puVar2);
                                            return;
                                        }
                                        r4 = 0;
                                        r7 = 8;
                                        isTorrent = downloadInfo.isTorrent();
                                        r9 = this.f7773;
                                        r10 = this.f7738;
                                        r12 = this.f7739;
                                        r13 = this.f7742;
                                        r14 = this.f7741;
                                        if (!isTorrent) {
                                        }
                                        r14.setVisibility(r7);
                                        r13.setVisibility(r7);
                                        r6.setEnabled(true);
                                        r8.setVisibility(r4);
                                        r72.setVisibility(r4);
                                        r12.setVisibility(r4);
                                        r3.setVisibility(r4);
                                        r10.setVisibility(r4);
                                        r9.setVisibility(r4);
                                        if (d43.m4675(downloadInfo.getUri())) {
                                        }
                                        if (z) {
                                        }
                                        atomicReference = this.f7767;
                                        if (atomicReference.get() != null) {
                                        }
                                        String uri22 = downloadInfo.getUri();
                                        String dir22 = downloadInfo.getDir();
                                        long finished22 = downloadInfo.getFinished();
                                        CheckBox checkBox422 = checkBox;
                                        String user22 = downloadInfo.getUser();
                                        String pass22 = downloadInfo.getPass();
                                        String userAgent22 = downloadInfo.getUserAgent();
                                        boolean isChecked322 = checkBox422.isChecked();
                                        String referer22 = downloadInfo.getReferer();
                                        String refererOriginal22 = downloadInfo.getRefererOriginal();
                                        boolean isWifiOnly22 = downloadInfo.isWifiOnly();
                                        CharSequence[] charSequenceArr22 = new CharSequence[2];
                                        charSequenceArr22[r4] = downloadInfo.getNameTitle();
                                        charSequenceArr22[1] = this.f7766;
                                        pu puVar22 = new pu(mainActivity, null, uri22, dir22, finished22, user22, pass22, this.f7768, userAgent22, null, true, isChecked322, referer22, refererOriginal22, isWifiOnly22, d43.m4429(charSequenceArr22), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                        atomicReference.set(puVar22);
                                        executorService.execute(puVar22);
                                        return;
                                    }
                                    if (lx0Var.f9191.getName().toLowerCase(Locale.ROOT).endsWith(".torrent")) {
                                        Torrent torrent2 = new Torrent();
                                        torrent2.setSequential(d43.m4567(mainActivity.getApplicationContext()).f11080);
                                        try {
                                            downloadInfo.setDir(d43.m4505(mainActivity.getApplicationContext(), sb.toString(), 8, false));
                                            materialEditText2.setTextProgrammatically(downloadInfo.getDir());
                                            downloadInfo.setTorrent(torrent2);
                                            if (atomicReference2.get() != null) {
                                                ((zi0) atomicReference2.get()).m10368();
                                            }
                                            materialEditText2 = 8;
                                        } catch (Throwable unused5) {
                                            materialEditText2 = 8;
                                        }
                                        try {
                                            try {
                                                atomicBoolean = null;
                                                zi0 zi0Var3 = new zi0(mainActivity, downloadInfo.getUri(), downloadInfo.getRefererAny(), downloadInfo.getTorrent().getTorrentFile(), sd1Var, downloadInfo.isProxy());
                                                atomicReference2.set(zi0Var3);
                                                try {
                                                    executorService.execute(zi0Var3);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    if (!mi1Var2.m7289()) {
                                                        r7 = 8;
                                                        r4 = 0;
                                                    }
                                                }
                                            } catch (Throwable unused6) {
                                                atomicBoolean = null;
                                            }
                                        } catch (Throwable unused7) {
                                            atomicBoolean = null;
                                            AtomicBoolean atomicBoolean2 = atomicBoolean;
                                            r7 = materialEditText2;
                                            r4 = atomicBoolean2;
                                            isTorrent = downloadInfo.isTorrent();
                                            r9 = this.f7773;
                                            r10 = this.f7738;
                                            r12 = this.f7739;
                                            r13 = this.f7742;
                                            r14 = this.f7741;
                                            if (!isTorrent) {
                                            }
                                            r14.setVisibility(r7);
                                            r13.setVisibility(r7);
                                            r6.setEnabled(true);
                                            r8.setVisibility(r4);
                                            r72.setVisibility(r4);
                                            r12.setVisibility(r4);
                                            r3.setVisibility(r4);
                                            r10.setVisibility(r4);
                                            r9.setVisibility(r4);
                                            if (d43.m4675(downloadInfo.getUri())) {
                                            }
                                            if (z) {
                                            }
                                            atomicReference = this.f7767;
                                            if (atomicReference.get() != null) {
                                            }
                                            String uri222 = downloadInfo.getUri();
                                            String dir222 = downloadInfo.getDir();
                                            long finished222 = downloadInfo.getFinished();
                                            CheckBox checkBox4222 = checkBox;
                                            String user222 = downloadInfo.getUser();
                                            String pass222 = downloadInfo.getPass();
                                            String userAgent222 = downloadInfo.getUserAgent();
                                            boolean isChecked3222 = checkBox4222.isChecked();
                                            String referer222 = downloadInfo.getReferer();
                                            String refererOriginal222 = downloadInfo.getRefererOriginal();
                                            boolean isWifiOnly222 = downloadInfo.isWifiOnly();
                                            CharSequence[] charSequenceArr222 = new CharSequence[2];
                                            charSequenceArr222[r4] = downloadInfo.getNameTitle();
                                            charSequenceArr222[1] = this.f7766;
                                            pu puVar222 = new pu(mainActivity, null, uri222, dir222, finished222, user222, pass222, this.f7768, userAgent222, null, true, isChecked3222, referer222, refererOriginal222, isWifiOnly222, d43.m4429(charSequenceArr222), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                            atomicReference.set(puVar222);
                                            executorService.execute(puVar222);
                                            return;
                                        }
                                        AtomicBoolean atomicBoolean22 = atomicBoolean;
                                        r7 = materialEditText2;
                                        r4 = atomicBoolean22;
                                        isTorrent = downloadInfo.isTorrent();
                                        r9 = this.f7773;
                                        r10 = this.f7738;
                                        r12 = this.f7739;
                                        r13 = this.f7742;
                                        r14 = this.f7741;
                                        if (!isTorrent) {
                                        }
                                        r14.setVisibility(r7);
                                        r13.setVisibility(r7);
                                        r6.setEnabled(true);
                                        r8.setVisibility(r4);
                                        r72.setVisibility(r4);
                                        r12.setVisibility(r4);
                                        r3.setVisibility(r4);
                                        r10.setVisibility(r4);
                                        r9.setVisibility(r4);
                                        if (d43.m4675(downloadInfo.getUri())) {
                                        }
                                        if (z) {
                                        }
                                        atomicReference = this.f7767;
                                        if (atomicReference.get() != null) {
                                        }
                                        String uri2222 = downloadInfo.getUri();
                                        String dir2222 = downloadInfo.getDir();
                                        long finished2222 = downloadInfo.getFinished();
                                        CheckBox checkBox42222 = checkBox;
                                        String user2222 = downloadInfo.getUser();
                                        String pass2222 = downloadInfo.getPass();
                                        String userAgent2222 = downloadInfo.getUserAgent();
                                        boolean isChecked32222 = checkBox42222.isChecked();
                                        String referer2222 = downloadInfo.getReferer();
                                        String refererOriginal2222 = downloadInfo.getRefererOriginal();
                                        boolean isWifiOnly2222 = downloadInfo.isWifiOnly();
                                        CharSequence[] charSequenceArr2222 = new CharSequence[2];
                                        charSequenceArr2222[r4] = downloadInfo.getNameTitle();
                                        charSequenceArr2222[1] = this.f7766;
                                        pu puVar2222 = new pu(mainActivity, null, uri2222, dir2222, finished2222, user2222, pass2222, this.f7768, userAgent2222, null, true, isChecked32222, referer2222, refererOriginal2222, isWifiOnly2222, d43.m4429(charSequenceArr2222), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                        atomicReference.set(puVar2222);
                                        executorService.execute(puVar2222);
                                        return;
                                    }
                                    d43.m4315(mainActivity.getApplicationContext(), th.getMessage(), 1);
                                    isTorrent = downloadInfo.isTorrent();
                                    r9 = this.f7773;
                                    r10 = this.f7738;
                                    r12 = this.f7739;
                                    r13 = this.f7742;
                                    r14 = this.f7741;
                                    if (!isTorrent) {
                                    }
                                    r14.setVisibility(r7);
                                    r13.setVisibility(r7);
                                    r6.setEnabled(true);
                                    r8.setVisibility(r4);
                                    r72.setVisibility(r4);
                                    r12.setVisibility(r4);
                                    r3.setVisibility(r4);
                                    r10.setVisibility(r4);
                                    r9.setVisibility(r4);
                                    if (d43.m4675(downloadInfo.getUri())) {
                                    }
                                    if (z) {
                                    }
                                    atomicReference = this.f7767;
                                    if (atomicReference.get() != null) {
                                    }
                                    String uri22222 = downloadInfo.getUri();
                                    String dir22222 = downloadInfo.getDir();
                                    long finished22222 = downloadInfo.getFinished();
                                    CheckBox checkBox422222 = checkBox;
                                    String user22222 = downloadInfo.getUser();
                                    String pass22222 = downloadInfo.getPass();
                                    String userAgent22222 = downloadInfo.getUserAgent();
                                    boolean isChecked322222 = checkBox422222.isChecked();
                                    String referer22222 = downloadInfo.getReferer();
                                    String refererOriginal22222 = downloadInfo.getRefererOriginal();
                                    boolean isWifiOnly22222 = downloadInfo.isWifiOnly();
                                    CharSequence[] charSequenceArr22222 = new CharSequence[2];
                                    charSequenceArr22222[r4] = downloadInfo.getNameTitle();
                                    charSequenceArr22222[1] = this.f7766;
                                    pu puVar22222 = new pu(mainActivity, null, uri22222, dir22222, finished22222, user22222, pass22222, this.f7768, userAgent22222, null, true, isChecked322222, referer22222, refererOriginal22222, isWifiOnly22222, d43.m4429(charSequenceArr22222), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                                    atomicReference.set(puVar22222);
                                    executorService.execute(puVar22222);
                                    return;
                                }
                            }
                            executorService.execute(puVar22222);
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            if (mi1Var2.m7289()) {
                                return;
                            }
                            applicationContext = mainActivity.getApplicationContext();
                            d43.m4315(applicationContext, th.getMessage(), 1);
                            return;
                        }
                        r7 = 8;
                        r4 = 0;
                        isTorrent = downloadInfo.isTorrent();
                        r9 = this.f7773;
                        r10 = this.f7738;
                        r12 = this.f7739;
                        r13 = this.f7742;
                        r14 = this.f7741;
                        if (!isTorrent) {
                        }
                        r14.setVisibility(r7);
                        r13.setVisibility(r7);
                        r6.setEnabled(true);
                        r8.setVisibility(r4);
                        r72.setVisibility(r4);
                        r12.setVisibility(r4);
                        r3.setVisibility(r4);
                        r10.setVisibility(r4);
                        r9.setVisibility(r4);
                        if (d43.m4675(downloadInfo.getUri())) {
                        }
                        if (z) {
                        }
                        atomicReference = this.f7767;
                        if (atomicReference.get() != null) {
                        }
                        String uri222222 = downloadInfo.getUri();
                        String dir222222 = downloadInfo.getDir();
                        long finished222222 = downloadInfo.getFinished();
                        CheckBox checkBox4222222 = checkBox;
                        String user222222 = downloadInfo.getUser();
                        String pass222222 = downloadInfo.getPass();
                        String userAgent222222 = downloadInfo.getUserAgent();
                        boolean isChecked3222222 = checkBox4222222.isChecked();
                        String referer222222 = downloadInfo.getReferer();
                        String refererOriginal222222 = downloadInfo.getRefererOriginal();
                        boolean isWifiOnly222222 = downloadInfo.isWifiOnly();
                        CharSequence[] charSequenceArr222222 = new CharSequence[2];
                        charSequenceArr222222[r4] = downloadInfo.getNameTitle();
                        charSequenceArr222222[1] = this.f7766;
                        pu puVar222222 = new pu(mainActivity, null, uri222222, dir222222, finished222222, user222222, pass222222, this.f7768, userAgent222222, null, true, isChecked3222222, referer222222, refererOriginal222222, isWifiOnly222222, d43.m4429(charSequenceArr222222), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
                        atomicReference.set(puVar222222);
                    }
                }
                CheckBox checkBox5 = checkBox;
                if (d43.m4749(m46492)) {
                    ab2.AnonymousClass0.m(textView, mainActivity.getString(R.string.title_error) + ": " + mainActivity.getString(R.string.err_no_download_location), "", 0);
                    return;
                }
                DownloadInfo downloadInfo2 = this.f7734;
                CheckBox checkBox6 = this.f7771;
                zd1 zd1Var = new zd1(this, downloadInfo2, m46492, (MaterialBetterSpinner) r3, m4649, (FileNameView) r6, checkBox6, (CheckBox) r8, (CheckBox) r72, this.f7769, checkBox5, this.f7770, this.f7762, materialEditText4, materialEditText3, this.f7744, this.f7742, this.f7760, this.f7761, this.f7764, this.f7765, textView, this.f7763, this.f7733, mi1Var, mi1Var2, this.f7758, this.f7759, this.f7756, this.f7757, this.f7774);
                if (!checkBox6.isChecked() || d43.m4288(mainActivity.getApplicationContext())) {
                    zd1Var.run();
                    return;
                }
                new ei1(mainActivity).canceledOnTouchOutside(false).content(Html.fromHtml(mainActivity.getString(R.string.war_wifi_only_but_not_connected, "<b>" + mainActivity.getString(R.string.wifi_only) + "</b>"))).positiveText(mainActivity.getString(R.string.action_yes)).negativeText(mainActivity.getString(R.string.action_no)).onPositive(new vb0(checkBox6, 2)).dismissListener(new k60(zd1Var, 6)).show();
                return;
            }
            multiPostSocialMediaDownloadDialog = new MultiPostSocialMediaDownloadDialog(m4649, va3.TWITTER, checkBox.isChecked(), mainActivity);
        }
        multiPostSocialMediaDownloadDialog.load(mainActivity);
        mi1Var.dismiss();
    }
}
