package i;

import acr.browser.lightning.view.FileNameView;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.Credential;
import com.rengwuxian.materialedittext.EButton;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.Downloader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ya0 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f16665;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ String f16666;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f16667;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Downloader f16668;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f16669;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16670;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ List f16671;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ boolean f16672;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f16673;

    public /* synthetic */ ya0(Downloader downloader, DownloadInfo downloadInfo, List list, boolean z, AtomicBoolean atomicBoolean, String str, AtomicBoolean atomicBoolean2, boolean z2, AtomicBoolean atomicBoolean3) {
        this.f16668 = downloader;
        this.f16669 = downloadInfo;
        this.f16671 = list;
        this.f16670 = z;
        this.f16665 = atomicBoolean;
        this.f16666 = str;
        this.f16667 = atomicBoolean2;
        this.f16672 = z2;
        this.f16673 = atomicBoolean3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(69:1|(1:217)(1:5)|6|(1:8)|9|(1:11)|12|(1:14)(1:216)|15|(1:17)(1:215)|18|(1:20)|21|(1:23)(1:214)|24|(1:26)|27|(1:29)(3:209|(1:211)|(1:213))|30|(1:32)|33|(1:35)(1:208)|36|(47:38|(1:40)(1:206)|205|43|(1:45)|46|(2:48|(1:50)(37:203|52|(1:54)(1:202)|55|(1:57)(1:201)|58|59|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|(2:181|(1:186)(1:185))(2:89|(1:91)(10:180|93|(1:95)(1:179)|178|97|(1:99)(1:177)|100|(2:173|(1:175)(1:176))(1:104)|105|(2:107|(4:109|(3:129|(1:131)(2:154|(1:156)(2:157|(1:159)(2:160|(1:162)(1:163))))|(8:137|(1:139)|140|(1:142)(1:153)|143|144|145|147)(2:135|136))(6:113|(1:115)|116|117|118|119)|126|127)(5:164|(1:166)|(1:168)|169|170))(2:171|172)))|92|93|(0)(0)|178|97|(0)(0)|100|(1:102)|173|(0)(0)|105|(0)(0)))(1:204)|51|52|(0)(0)|55|(0)(0)|58|59|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|(1:87)|181|(1:183)|186|92|93|(0)(0)|178|97|(0)(0)|100|(0)|173|(0)(0)|105|(0)(0))(1:207)|42|43|(0)|46|(0)(0)|51|52|(0)(0)|55|(0)(0)|58|59|69|70|71|72|73|74|75|76|77|78|79|80|81|82|83|84|85|(0)|181|(0)|186|92|93|(0)(0)|178|97|(0)(0)|100|(0)|173|(0)(0)|105|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x07c2, code lost:
    
        r12 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x07b2, code lost:
    
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x07a2, code lost:
    
        r8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x04ca, code lost:
    
        if (i.d43.m4567(r22.getApplicationContext()).m7951(r23.getDir()) != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x087a, code lost:
    
        if (r27.getThreadnum() < 1) goto L128;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0be5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0d97  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x097f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x08ee  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x073b A[PHI: r10
      0x073b: PHI (r10v21 int) = (r10v13 int), (r10v14 int), (r10v22 int), (r10v23 int), (r10v24 int), (r10v25 int), (r10v26 int), (r10v27 int) binds: [B:59:0x0716, B:200:0x0728, B:67:0x0738, B:66:0x0734, B:65:0x0730, B:64:0x072c, B:63:0x0724, B:60:0x071a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x08e2  */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v50 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        CheckBox checkBox;
        View view;
        Downloader downloader;
        DownloadInfo downloadInfo;
        AtomicReference atomicReference;
        int i2;
        CheckBox checkBox2;
        DownloadInfo downloadInfo2;
        MaterialBetterSpinner materialBetterSpinner;
        ImageView imageView;
        ImageView imageView2;
        StringBuilder sb;
        MaterialEditText materialEditText;
        boolean z;
        CheckBox checkBox3;
        View view2;
        CheckBox checkBox4;
        TextView textView;
        MaterialBetterSpinner materialBetterSpinner2;
        final MaterialEditText materialEditText2;
        final Downloader downloader2;
        DownloadInfo downloadInfo3;
        AtomicReference atomicReference2;
        char c2;
        AtomicBoolean atomicBoolean;
        Integer[] numArr;
        boolean z2;
        String[] strArr;
        DownloadInfo downloadInfo4;
        String string;
        SeekBar seekBar;
        CharSequence charSequence;
        CheckBox checkBox5;
        MaterialEditText materialEditText3;
        Credential m4478;
        CheckBox checkBox6;
        boolean z3;
        View findViewById;
        View findViewById2;
        List<ThreadInfo> list;
        ThreadInfo threadInfo;
        View view3;
        View view4;
        List<ThreadInfo> list2;
        DownloadInfo downloadInfo5;
        LinearLayout linearLayout;
        TextView textView2;
        CheckBox checkBox7;
        LinearLayout linearLayout2;
        int i3;
        DownloadInfo downloadInfo6;
        Context applicationContext;
        int i4 = Downloader.f17708;
        AtomicReference atomicReference3 = new AtomicReference();
        DownloadInfo downloadInfo7 = this.f16669;
        if (downloadInfo7.isTorrent() && d43.f4106.get()) {
            c = 6;
        } else {
            c = 6;
            downloadInfo7.setUri(d43.m4466(downloadInfo7.getUri()));
        }
        Downloader downloader3 = this.f16668;
        StringBuilder sb2 = new StringBuilder(d43.m4567(downloader3.getApplicationContext()).m7897());
        List<ThreadInfo> list3 = this.f16671;
        if (list3 == null) {
            list3 = new ArrayList<>();
        }
        List<ThreadInfo> list4 = list3;
        String m4454 = d43.m4454(downloader3.getApplicationContext(), downloadInfo7.getDir());
        if (m4454 == null) {
            m4454 = "";
        }
        StringBuilder sb3 = new StringBuilder(m4454);
        Handler handler = new Handler(Looper.getMainLooper());
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        downloadInfo7.setConnectOk(false);
        downloadInfo7.setConnecting(false);
        View inflate = downloader3.getLayoutInflater().inflate(R.layout.new_download, (ViewGroup) null, false);
        rz0.m9074(downloader3, inflate);
        rz0.m9070(inflate);
        TextView textView3 = (TextView) inflate.findViewById(R.id.download_location);
        final MaterialEditText materialEditText4 = (MaterialEditText) inflate.findViewById(R.id.link);
        View findViewById3 = inflate.findViewById(R.id.decryption_key_layout);
        MaterialEditText materialEditText5 = (MaterialEditText) inflate.findViewById(R.id.decryption_key);
        MaterialEditText materialEditText6 = (MaterialEditText) inflate.findViewById(R.id.decryption_iv);
        MaterialEditText materialEditText7 = (MaterialEditText) inflate.findViewById(R.id.referrer);
        FileNameView fileNameView = (FileNameView) inflate.findViewById(R.id.file_name_layout);
        MaterialEditText materialEditText8 = (MaterialEditText) inflate.findViewById(R.id.location);
        SeekBar seekBar2 = (SeekBar) inflate.findViewById(R.id.sliderThreadNum);
        SeekBar seekBar3 = (SeekBar) inflate.findViewById(R.id.sliderSpeed);
        TextView textView4 = (TextView) inflate.findViewById(R.id.speedText);
        SeekBar seekBar4 = (SeekBar) inflate.findViewById(R.id.sliderUpSpeed);
        TextView textView5 = (TextView) inflate.findViewById(R.id.upSpeedText);
        TextView textView6 = (TextView) inflate.findViewById(R.id.linkText);
        ImageView imageView3 = (ImageView) inflate.findViewById(R.id.fmDestBrowse);
        ImageView imageView4 = (ImageView) inflate.findViewById(R.id.fmDestRecent);
        downloader3.f17712 = materialEditText8;
        MaterialBetterSpinner materialBetterSpinner3 = (MaterialBetterSpinner) inflate.findViewById(R.id.category);
        MaterialBetterSpinner materialBetterSpinner4 = (MaterialBetterSpinner) inflate.findViewById(R.id.userAgent);
        TextView textView7 = (TextView) inflate.findViewById(R.id.threadText);
        TextView textView8 = (TextView) inflate.findViewById(R.id.size);
        AppCompatButton appCompatButton = (AppCompatButton) inflate.findViewById(R.id.select_torrent_files);
        AppCompatButton appCompatButton2 = (AppCompatButton) inflate.findViewById(R.id.edit_trackers);
        View findViewById4 = inflate.findViewById(R.id.open_browser);
        MaterialEditText materialEditText9 = (MaterialEditText) inflate.findViewById(R.id.user);
        MaterialEditText materialEditText10 = (MaterialEditText) inflate.findViewById(R.id.pass);
        CheckBox checkBox8 = (CheckBox) inflate.findViewById(R.id.savepassword);
        CheckBox checkBox9 = (CheckBox) inflate.findViewById(R.id.use4Subdomain);
        LinearLayout linearLayout3 = (LinearLayout) inflate.findViewById(R.id.upLimitLL);
        LinearLayout linearLayout4 = (LinearLayout) inflate.findViewById(R.id.threadLL);
        TextView textView9 = (TextView) inflate.findViewById(R.id.categoryHead);
        LinearLayout linearLayout5 = (LinearLayout) inflate.findViewById(R.id.auth_body_user_agent);
        CheckBox checkBox10 = (CheckBox) inflate.findViewById(R.id.cbSequential);
        LinearLayout linearLayout6 = (LinearLayout) inflate.findViewById(R.id.advanceSection);
        TextView textView10 = (TextView) inflate.findViewById(R.id.errorMessage);
        textView10.setPaintFlags(textView10.getPaintFlags() | 8);
        textView10.setTextColor(d43.m4483(downloader3.getApplicationContext()));
        MaterialProgressBar materialProgressBar = (MaterialProgressBar) inflate.findViewById(downloadInfo7.isSecureUri() ? R.id.progressWheel2 : R.id.progressWheel);
        CheckBox checkBox11 = (CheckBox) inflate.findViewById(R.id.cbUseWebpageTitle);
        CheckBox checkBox12 = (CheckBox) inflate.findViewById(R.id.cbAdvanceOption);
        CheckBox checkBox13 = (CheckBox) inflate.findViewById(R.id.cbWifi);
        CheckBox checkBox14 = (CheckBox) inflate.findViewById(R.id.cbRetry);
        CheckBox checkBox15 = (CheckBox) inflate.findViewById(R.id.cbAdvanceDownload);
        CheckBox checkBox16 = (CheckBox) inflate.findViewById(R.id.cbProxy);
        CheckBox checkBox17 = (CheckBox) inflate.findViewById(R.id.cbHidden);
        CheckBox checkBox18 = (CheckBox) inflate.findViewById(R.id.cbSdcard);
        CheckBox checkBox19 = (CheckBox) inflate.findViewById(R.id.cbDisableFileMove);
        if (TextUtils.isEmpty(d43.m4567(downloader3.getApplicationContext()).f11188)) {
            checkBox = checkBox17;
        } else {
            checkBox19.setVisibility(0);
            checkBox = checkBox17;
            checkBox19.setChecked(!d43.m4567(downloader3.getApplicationContext()).m7948(downloadInfo7.isTorrent()));
        }
        ((TextView) inflate.findViewById(R.id.userAgentHead)).setText(downloader3.getString(R.string.title_user_agent) + ":");
        textView10.setTag("");
        if (downloadInfo7.isM3u8DecryptionKeyRequired()) {
            findViewById3.setVisibility(0);
        }
        if (downloadInfo7.isHasNoAudio()) {
            view = findViewById3;
            ((TextView) inflate.findViewById(R.id.save_as_label)).setText(d43.m4328(downloader3.getString(R.string.save_as), " " + downloader3.getString(R.string.video_with_no_audio), d43.m4482(downloader3.getApplicationContext())));
        } else {
            view = findViewById3;
        }
        boolean z4 = this.f16670;
        if (z4) {
            downloadInfo7.setConnectOk(true);
            downloadInfo7.setConnecting(false);
            materialEditText4.setEnabled(false);
        }
        if (downloadInfo7.isSecureUri()) {
            inflate.findViewById(R.id.linkLL).setVisibility(8);
            inflate.findViewById(R.id.linkCopy).setVisibility(8);
            inflate.findViewById(R.id.linkShare).setVisibility(8);
            inflate.findViewById(R.id.linkToggle).setVisibility(8);
            ((TextView) inflate.findViewById(R.id.secureUri)).setText(Html.fromHtml("<u>" + downloader3.getString(R.string.this_is_secure_url) + "</u>"));
            inflate.findViewById(R.id.secureUriLL).setVisibility(0);
            EButton eButton = (EButton) inflate.findViewById(R.id.secureUriRefresh);
            eButton.setVisibility(0);
            nk nkVar = new nk(downloader3, downloadInfo7, atomicReference3, list4, 3);
            downloader = downloader3;
            downloadInfo = downloadInfo7;
            atomicReference = atomicReference3;
            eButton.setOnClickListener(nkVar);
            i2 = 0;
        } else {
            downloader = downloader3;
            downloadInfo = downloadInfo7;
            atomicReference = atomicReference3;
            i2 = 0;
            if (!downloader.f17730) {
                findViewById4.setVisibility(0);
            }
            if (!z4) {
                materialEditText7.setVisibility(0);
                inflate.findViewById(R.id.referrer_label_ll).setVisibility(0);
            }
        }
        if (downloader.f17724) {
            checkBox11.setText(R.string.use_link_text_title);
            checkBox11.setChecked(true);
            checkBox11.setOnClickListener(new dc0(checkBox11, fileNameView, downloadInfo, i2));
            checkBox11.setVisibility(i2);
        }
        Downloader downloader4 = downloader;
        materialEditText8.addTextChangedListener(new gc0(downloader4, textView3, materialEditText8, downloadInfo, 0));
        int m4483 = d43.m4483(downloader4.getApplicationContext());
        checkBox13.m2624(m4483);
        checkBox13.setTextColor(m4483);
        materialEditText8.setTextProgrammatically(downloadInfo.getDir());
        if (d43.m4567(downloader4.getApplicationContext()).f11004) {
            downloadInfo.setHidden(false);
            checkBox2 = checkBox;
            checkBox2.setChecked(false);
            checkBox2.setVisibility(8);
            downloadInfo2 = downloadInfo;
            materialEditText = materialEditText8;
            sb = sb3;
            imageView = imageView3;
            imageView2 = imageView4;
            materialBetterSpinner = materialBetterSpinner3;
        } else {
            checkBox2 = checkBox;
            checkBox2.setChecked(downloadInfo.isHidden());
            downloadInfo2 = downloadInfo;
            materialBetterSpinner = materialBetterSpinner3;
            hc0 hc0Var = new hc0(downloader4, downloadInfo2, sb3, sb2, materialBetterSpinner, materialEditText8, imageView3, imageView4, 0);
            imageView = imageView3;
            imageView2 = imageView4;
            sb = sb3;
            materialEditText = materialEditText8;
            checkBox2.setOnCheckedChangeListener(hc0Var);
        }
        if (d43.m4567(downloader4.getApplicationContext()).m7925()) {
            if (d43.m4567(downloader4.getApplicationContext()).f11084) {
                z = z4;
            } else {
                z = z4;
            }
            checkBox18.setVisibility(0);
            checkBox3 = checkBox2;
            checkBox18.setChecked(d43.m4567(downloader4.getApplicationContext()).m7951(downloadInfo2.getDir()));
            MaterialEditText materialEditText11 = materialEditText;
            DownloadInfo downloadInfo8 = downloadInfo2;
            MaterialBetterSpinner materialBetterSpinner5 = materialBetterSpinner;
            StringBuilder sb4 = sb;
            textView = textView10;
            checkBox4 = checkBox11;
            view2 = findViewById4;
            downloader2 = downloader4;
            materialBetterSpinner2 = materialBetterSpinner5;
            downloadInfo3 = downloadInfo8;
            sb = sb4;
            materialEditText2 = materialEditText11;
            checkBox18.setOnCheckedChangeListener(new ic0(downloader4, materialBetterSpinner5, downloadInfo8, sb2, sb4, materialEditText11, 0));
            fileNameView.setFileName(downloadInfo3.getName());
            final int i5 = 2;
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: i.ua0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    int i6 = i5;
                    Downloader downloader5 = downloader2;
                    MaterialEditText materialEditText12 = materialEditText2;
                    if (i6 == 0) {
                        int i7 = Downloader.f17708;
                        String m4649 = d43.m4649(materialEditText12);
                        if (TextUtils.isEmpty(m4649)) {
                            return;
                        }
                        if (d43.m4371(downloader5.getApplicationContext(), m4649, false)) {
                            d43.m4244(downloader5.getApplicationContext(), downloader5.getString(R.string.download_link_copied), 1);
                            return;
                        } else {
                            d43.m4315(downloader5.getApplicationContext(), downloader5.getString(R.string.download_link_not_copied), 1);
                            return;
                        }
                    }
                    if (i6 == 1) {
                        int i8 = Downloader.f17708;
                        String m46492 = d43.m4649(materialEditText12);
                        if (TextUtils.isEmpty(m46492)) {
                            return;
                        }
                        d43.m4235(downloader5, m46492, null, false);
                        return;
                    }
                    int i9 = Downloader.f17708;
                    try {
                        ArrayList m7400 = t80.m9252().m9257().m7400();
                        if (m7400.size() > 0) {
                            new ce0(downloader5, view5, m7400, ContextCompat.getDrawable(downloader5, downloader5.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new yy(downloader5, materialEditText12)).m3956();
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            imageView.setOnClickListener(new k4(downloader2, materialEditText2, downloadInfo3, 8));
            Integer m7854 = d43.m4567(downloader2.getApplicationContext()).m7854(null);
            rh1 rh1Var = new rh1(downloader2, m7854, new ArrayList(), 1);
            rh1Var.add(downloader2.getString(R.string.agent_default));
            rh1Var.add(downloader2.getString(R.string.agent_desktop));
            rh1Var.add(downloader2.getString(R.string.agent_mobile));
            if (!d43.m4749(d43.m4567(downloader2.getApplicationContext()).f11091)) {
                rh1Var.add(downloader2.getString(R.string.agent_custom));
            }
            materialBetterSpinner4.setAdapter(rh1Var);
            MaterialEditText materialEditText12 = materialEditText2;
            materialBetterSpinner4.setOnItemClickListener(new ui(downloader2, downloadInfo3, 2));
            if (d43.m4749(downloadInfo3.getUserAgent())) {
                atomicReference2 = atomicReference;
            } else {
                atomicReference2 = atomicReference;
                int m7935 = d43.m4567(downloader2.getApplicationContext()).m7935(true, !downloader2.f17728);
                if (m7935 < rh1Var.getCount()) {
                    materialBetterSpinner4.setText((CharSequence) rh1Var.getItem(m7935));
                    downloadInfo3.setUserAgent(d43.m4567(downloader2.getApplicationContext()).m7905(downloader2.getApplicationContext(), m7935));
                } else {
                    c2 = 0;
                    materialBetterSpinner4.setText((CharSequence) rh1Var.getItem(0));
                    downloadInfo3.setUserAgent("");
                    atomicBoolean = d43.f4106;
                    if (atomicBoolean.get()) {
                        numArr = new Integer[9];
                        numArr[c2] = 1;
                        numArr[1] = 2;
                        numArr[2] = 3;
                        numArr[3] = 4;
                        numArr[4] = 9;
                        numArr[5] = 5;
                        numArr[c] = 6;
                        numArr[7] = 8;
                        numArr[8] = 7;
                    } else {
                        numArr = new Integer[8];
                        numArr[0] = 1;
                        numArr[1] = 2;
                        numArr[2] = 3;
                        numArr[3] = 4;
                        numArr[4] = 9;
                        numArr[5] = 5;
                        numArr[c] = 6;
                        numArr[7] = 7;
                    }
                    Integer[] numArr2 = numArr;
                    z2 = atomicBoolean.get();
                    int i6 = R.string.document;
                    if (z2) {
                        strArr = new String[9];
                        strArr[0] = downloader2.getString(R.string.compressed);
                        strArr[1] = downloader2.getString(R.string.document);
                        strArr[2] = downloader2.getString(R.string.music);
                        strArr[3] = downloader2.getString(R.string.video);
                        strArr[4] = downloader2.getString(R.string.subtitle);
                        strArr[5] = downloader2.getString(R.string.photo);
                        strArr[c] = downloader2.getString(R.string.program);
                        strArr[7] = downloader2.getString(R.string.torrent);
                        strArr[8] = downloader2.getString(R.string.other);
                    } else {
                        strArr = new String[8];
                        strArr[0] = downloader2.getString(R.string.compressed);
                        strArr[1] = downloader2.getString(R.string.document);
                        strArr[2] = downloader2.getString(R.string.music);
                        strArr[3] = downloader2.getString(R.string.video);
                        strArr[4] = downloader2.getString(R.string.subtitle);
                        strArr[5] = downloader2.getString(R.string.photo);
                        strArr[c] = downloader2.getString(R.string.program);
                        strArr[7] = downloader2.getString(R.string.other);
                    }
                    materialBetterSpinner2.setAdapter(new rh1(downloader2, m7854, strArr));
                    downloadInfo4 = downloadInfo3;
                    materialBetterSpinner2.setOnItemClickListener(new ab0(downloader2, numArr2, materialBetterSpinner2, sb, sb2, downloadInfo4, materialEditText12, 0));
                    materialBetterSpinner2.setTag(Integer.valueOf(downloadInfo4.getType()));
                    switch (downloadInfo4.getType()) {
                        case 1:
                            string = downloader2.getString(R.string.compressed);
                            break;
                        case 2:
                            string = downloader2.getString(i6);
                            break;
                        case 3:
                            i6 = R.string.music;
                            string = downloader2.getString(i6);
                            break;
                        case 4:
                            i6 = R.string.video;
                            string = downloader2.getString(i6);
                            break;
                        case 5:
                            i6 = R.string.photo;
                            string = downloader2.getString(i6);
                            break;
                        case 6:
                            i6 = R.string.program;
                            string = downloader2.getString(i6);
                            break;
                        case 7:
                        default:
                            i6 = R.string.other;
                            string = downloader2.getString(i6);
                            break;
                        case 8:
                            if (atomicBoolean.get()) {
                                i6 = R.string.torrent;
                                string = downloader2.getString(i6);
                                break;
                            }
                            i6 = R.string.other;
                            string = downloader2.getString(i6);
                        case 9:
                            i6 = R.string.subtitle;
                            string = downloader2.getString(i6);
                            break;
                    }
                    materialBetterSpinner2.setText(string);
                    fileNameView.setListener(new ti(downloader2, downloadInfo4, materialBetterSpinner2, sb, sb2, materialEditText12, 6));
                    checkBox12.setOnCheckedChangeListener(new jc0(linearLayout6));
                    textView7.setText(Html.fromHtml(downloader2.getString(R.string.no_of_parts, "<b>" + downloadInfo4.getThreadnum() + "</b>")));
                    seekBar = seekBar2;
                    seekBar.setOnSeekBarChangeListener(new kc0(downloader2, textView7, 0));
                    SeekBar seekBar5 = seekBar3;
                    seekBar5.setOnSeekBarChangeListener(new kc0(downloader2, textView4, 1));
                    SeekBar seekBar6 = seekBar4;
                    seekBar6.setOnSeekBarChangeListener(new kc0(downloader2, textView5, 2));
                    checkBox13.setChecked(downloadInfo4.isWifiOnly());
                    checkBox14.setChecked(downloadInfo4.isRetry());
                    checkBox15.setChecked(downloadInfo4.isAdvanceDownloadMethod());
                    checkBox16.setChecked(downloadInfo4.isProxy());
                    if (TextUtils.isEmpty(downloadInfo4.getUser()) || !TextUtils.isEmpty(downloadInfo4.getPass())) {
                        charSequence = "";
                        checkBox5 = checkBox16;
                        materialEditText3 = materialEditText9;
                        materialEditText3.setTextProgrammatically(downloadInfo4.getUser());
                        materialEditText10.setTextProgrammatically(downloadInfo4.getPass());
                        m4478 = d43.m4478(downloadInfo4.getUri());
                        if (m4478 == null && m4478.isUse4SubDomain()) {
                            materialEditText10 = materialEditText10;
                            checkBox6 = checkBox9;
                            z3 = true;
                        } else {
                            materialEditText10 = materialEditText10;
                            checkBox6 = checkBox9;
                            z3 = false;
                        }
                    } else {
                        Credential m44782 = d43.m4478(downloadInfo4.getUri());
                        if (m44782 == null) {
                            charSequence = "";
                            checkBox5 = checkBox16;
                            materialEditText3 = materialEditText9;
                            checkBox6 = checkBox9;
                            CheckBox checkBox20 = checkBox6;
                            ?? r3 = downloadInfo4.getThreadnum() > seekBar.getMax() + 1 ? 1 : 1;
                            downloadInfo4.setThreadnum(seekBar.getProgress() + r3, r3);
                            seekBar5.setProgress(d43.m4602(downloadInfo4.getDownLimit(), false));
                            seekBar.setProgress(downloadInfo4.getThreadnum() - 1);
                            materialEditText4.setText(downloadInfo4.getUri());
                            materialEditText7.setText(downloadInfo4.getRefererAny());
                            final int i7 = 0;
                            inflate.findViewById(R.id.linkCopy).setOnClickListener(new View.OnClickListener() { // from class: i.ua0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view5) {
                                    int i62 = i7;
                                    Downloader downloader5 = downloader2;
                                    MaterialEditText materialEditText122 = materialEditText4;
                                    if (i62 == 0) {
                                        int i72 = Downloader.f17708;
                                        String m4649 = d43.m4649(materialEditText122);
                                        if (TextUtils.isEmpty(m4649)) {
                                            return;
                                        }
                                        if (d43.m4371(downloader5.getApplicationContext(), m4649, false)) {
                                            d43.m4244(downloader5.getApplicationContext(), downloader5.getString(R.string.download_link_copied), 1);
                                            return;
                                        } else {
                                            d43.m4315(downloader5.getApplicationContext(), downloader5.getString(R.string.download_link_not_copied), 1);
                                            return;
                                        }
                                    }
                                    if (i62 == 1) {
                                        int i8 = Downloader.f17708;
                                        String m46492 = d43.m4649(materialEditText122);
                                        if (TextUtils.isEmpty(m46492)) {
                                            return;
                                        }
                                        d43.m4235(downloader5, m46492, null, false);
                                        return;
                                    }
                                    int i9 = Downloader.f17708;
                                    try {
                                        ArrayList m7400 = t80.m9252().m9257().m7400();
                                        if (m7400.size() > 0) {
                                            new ce0(downloader5, view5, m7400, ContextCompat.getDrawable(downloader5, downloader5.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new yy(downloader5, materialEditText122)).m3956();
                                        }
                                    } catch (Throwable unused) {
                                    }
                                }
                            });
                            final int i8 = 1;
                            inflate.findViewById(R.id.linkShare).setOnClickListener(new View.OnClickListener() { // from class: i.ua0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view5) {
                                    int i62 = i8;
                                    Downloader downloader5 = downloader2;
                                    MaterialEditText materialEditText122 = materialEditText4;
                                    if (i62 == 0) {
                                        int i72 = Downloader.f17708;
                                        String m4649 = d43.m4649(materialEditText122);
                                        if (TextUtils.isEmpty(m4649)) {
                                            return;
                                        }
                                        if (d43.m4371(downloader5.getApplicationContext(), m4649, false)) {
                                            d43.m4244(downloader5.getApplicationContext(), downloader5.getString(R.string.download_link_copied), 1);
                                            return;
                                        } else {
                                            d43.m4315(downloader5.getApplicationContext(), downloader5.getString(R.string.download_link_not_copied), 1);
                                            return;
                                        }
                                    }
                                    if (i62 == 1) {
                                        int i82 = Downloader.f17708;
                                        String m46492 = d43.m4649(materialEditText122);
                                        if (TextUtils.isEmpty(m46492)) {
                                            return;
                                        }
                                        d43.m4235(downloader5, m46492, null, false);
                                        return;
                                    }
                                    int i9 = Downloader.f17708;
                                    try {
                                        ArrayList m7400 = t80.m9252().m9257().m7400();
                                        if (m7400.size() > 0) {
                                            new ce0(downloader5, view5, m7400, ContextCompat.getDrawable(downloader5, downloader5.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new yy(downloader5, materialEditText122)).m3956();
                                        }
                                    } catch (Throwable unused) {
                                    }
                                }
                            });
                            findViewById = inflate.findViewById(R.id.linkStream);
                            findViewById2 = inflate.findViewById(R.id.preview_audio_video);
                            SeekBar seekBar7 = seekBar;
                            if (list4.size() <= 0) {
                                list = list4;
                                threadInfo = list.get(0);
                            } else {
                                list = list4;
                                threadInfo = null;
                            }
                            downloader2.m10704(findViewById, findViewById2, downloadInfo4, threadInfo);
                            if (downloadInfo4.isTorrent() || !d43.f4106.get()) {
                                view3 = findViewById;
                                view4 = findViewById2;
                                list2 = list;
                                downloadInfo5 = downloadInfo4;
                                linearLayout = linearLayout4;
                                textView2 = textView9;
                                checkBox7 = checkBox10;
                                linearLayout3.setVisibility(8);
                                checkBox7.setVisibility(8);
                                fileNameView.setEnabled(true);
                                checkBox14.setVisibility(0);
                                checkBox15.setVisibility(0);
                                textView2.setVisibility(0);
                                materialBetterSpinner2.setVisibility(0);
                                linearLayout.setVisibility(0);
                                linearLayout3 = linearLayout3;
                                linearLayout2 = linearLayout5;
                                i3 = !d43.m4749(downloader2.f17725) ? 0 : 8;
                            } else {
                                view3 = findViewById;
                                seekBar6.setProgress(d43.m4602(downloadInfo4.getUpLimit(), true));
                                linearLayout3.setVisibility(0);
                                view4 = findViewById2;
                                checkBox7 = checkBox10;
                                checkBox7.setVisibility(0);
                                list2 = list;
                                checkBox7.setChecked(downloadInfo4.getTorrent().isSequential());
                                fileNameView.setEnabled(false);
                                i3 = 8;
                                checkBox14.setVisibility(8);
                                checkBox15.setVisibility(8);
                                textView2 = textView9;
                                textView2.setVisibility(8);
                                materialBetterSpinner2.setVisibility(8);
                                downloadInfo5 = downloadInfo4;
                                linearLayout = linearLayout4;
                                linearLayout.setVisibility(8);
                                linearLayout2 = linearLayout5;
                            }
                            linearLayout2.setVisibility(i3);
                            AtomicReference atomicReference4 = new AtomicReference();
                            AtomicReference atomicReference5 = new AtomicReference();
                            AtomicReference atomicReference6 = new AtomicReference();
                            LinearLayout linearLayout7 = linearLayout2;
                            ei1 customView = new ei1(downloader2).cancelable(false).disableAnimation(true).neutralText(R.string.add).positiveText(downloader2.getString(R.string.connect)).negativeText(downloader2.getString(R.string.action_cancel)).autoDismiss(false).customView(inflate, false);
                            AtomicBoolean atomicBoolean2 = this.f16665;
                            Downloader downloader5 = downloader2;
                            ei1 dismissListener = customView.dismissListener(new bb0(downloader5, atomicReference4, atomicReference5, atomicReference6, newCachedThreadPool, atomicBoolean2, 0));
                            mi1 build = dismissListener.build();
                            CheckBox checkBox21 = checkBox7;
                            atomicReference2.set(build);
                            downloadInfo6 = downloadInfo5;
                            build.f9646 = new va0(downloader5, appCompatButton, downloadInfo6, textView8, appCompatButton2, view2, materialEditText4, inflate, build, 0);
                            build.show();
                            MaterialEditText materialEditText13 = materialEditText10;
                            TextView textView11 = textView;
                            textView11.setOnClickListener(new wa0(downloader5, textView11, downloadInfo6, materialEditText12, materialBetterSpinner2, materialEditText4, fileNameView, checkBox13, checkBox14, checkBox15, checkBox19, checkBox5, seekBar7, seekBar5, materialEditText3, materialEditText13, build, 0));
                            View view5 = view3;
                            View view6 = view4;
                            eb0 eb0Var = new eb0(downloader5, downloadInfo6, handler, build, materialEditText4, materialEditText7, list2, appCompatButton, appCompatButton2, textView8, materialProgressBar, textView11, fileNameView, view5, view6);
                            build.f9647.onNegative(new ck((p80) downloader5, (Object) downloadInfo6, (Object) atomicReference4, (Serializable) atomicReference5, (Object) atomicReference6, 4));
                            String str = this.f16666;
                            LinearLayout linearLayout8 = linearLayout;
                            TextView textView12 = textView2;
                            SeekBar seekBar8 = seekBar6;
                            LinearLayout linearLayout9 = linearLayout3;
                            View view7 = view;
                            ib0 ib0Var = new ib0(downloader5, downloadInfo6, build, atomicBoolean2, handler, str, checkBox5, checkBox13, checkBox14, checkBox3, checkBox15, seekBar7, materialEditText7, materialEditText4, view7, sb2, materialEditText12, seekBar8, linearLayout9, checkBox21, fileNameView, textView12, materialBetterSpinner2, linearLayout8, linearLayout7, atomicReference5, eb0Var, newCachedThreadPool, list2, textView8, textView6, materialProgressBar, textView11, checkBox4, view5, view6, appCompatButton, appCompatButton2);
                            AtomicBoolean atomicBoolean3 = this.f16667;
                            materialEditText4.addTextChangedListener(new jb0(downloader5, materialEditText4, downloadInfo6, atomicBoolean3, list2, view7, textView6, appCompatButton, appCompatButton2, build, textView8, fileNameView, materialEditText3, materialEditText13, checkBox20));
                            materialEditText7.addTextChangedListener(new kb0(materialEditText7, downloadInfo6, 0));
                            materialEditText3.addTextChangedListener(new lb0(materialEditText3, checkBox8, 0));
                            materialEditText13.addTextChangedListener(new lb0(materialEditText13, checkBox8, 1));
                            dismissListener.onNeutral(new ub0(downloader5, materialEditText4, materialEditText12, downloadInfo6, fileNameView, textView11, materialBetterSpinner2, checkBox13, checkBox14, checkBox15, checkBox19, checkBox5, seekBar7, seekBar5, materialEditText3, materialEditText13, seekBar8, checkBox21, materialEditText5, materialEditText6, list2, build, checkBox8, checkBox12, checkBox20, sb2));
                            boolean z5 = this.f16672;
                            List<ThreadInfo> list5 = list2;
                            dismissListener.onPositive(new bc0(downloader5, materialEditText4, materialEditText12, downloadInfo6, fileNameView, textView11, atomicBoolean3, materialEditText7, materialProgressBar, materialEditText3, materialEditText13, build, atomicReference5, eb0Var, newCachedThreadPool, sb2, seekBar8, linearLayout9, checkBox21, checkBox14, checkBox15, textView12, materialBetterSpinner2, linearLayout8, linearLayout7, z5, atomicReference4, str, atomicReference6, ib0Var, checkBox5, checkBox13, checkBox19, seekBar7, seekBar5, materialEditText5, materialEditText6, list5, checkBox8, checkBox12, checkBox20));
                            if (!TextUtils.isEmpty(downloadInfo6.getUri())) {
                                build.m7277(null);
                                return;
                            }
                            if (!this.f16673.get()) {
                                if (list5.size() > 0) {
                                    rz0.m9047(textView8, downloadInfo6.getLength(), downloadInfo6.getApproxLengthForM3u8(list5), list5.size(), downloadInfo6.getRuntime());
                                }
                                if (z) {
                                    build.m7278(downloader5.getString(R.string.start));
                                }
                                build.m7277(downloader5.getString(R.string.add));
                                return;
                            }
                            materialEditText4.setEnabled(false);
                            materialEditText7.setEnabled(false);
                            materialProgressBar.setVisibility(0);
                            CharSequence charSequence2 = charSequence;
                            textView11.setText(charSequence2);
                            textView11.setTag(charSequence2);
                            textView11.setVisibility(8);
                            build.m7277(downloader5.getString(R.string.add));
                            build.m7278(downloader5.getString(R.string.start));
                            if (d43.f4106.get() && downloadInfo6.isTorrent()) {
                                build.m7277(downloader5.getString(R.string.add));
                                build.m7278(downloader5.getString(R.string.start));
                                if (atomicReference5.get() != null) {
                                    ((zi0) atomicReference5.get()).m10368();
                                }
                                zi0 zi0Var = new zi0(downloader5, downloadInfo6.getUri(), downloadInfo6.getRefererAny(), downloadInfo6.getTorrent().getTorrentFile(), eb0Var, downloadInfo6.isProxy());
                                atomicReference5.set(zi0Var);
                                try {
                                    newCachedThreadPool.execute(zi0Var);
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    if (build.m7289()) {
                                        return;
                                    } else {
                                        applicationContext = downloader5.getApplicationContext();
                                    }
                                }
                            } else {
                                va3 va3Var = d43.m4675(downloadInfo6.getUri()) ? va3.REDDIT : d43.m4684(downloadInfo6.getUri()) ? va3.PINTEREST : d43.m4753(downloadInfo6.getUri()) ? va3.GOOGLE_APP_IMAGE : d43.m4279(downloadInfo6.getUri()) ? va3.TIKTOK : va3.NONE;
                                if (!z5 && va3Var != va3.NONE) {
                                    new cc0(downloader5, va3Var, downloadInfo6, atomicReference4, str, atomicReference6, materialEditText7, ib0Var, newCachedThreadPool, build, checkBox5).execute();
                                    return;
                                }
                                if (atomicReference6.get() != null) {
                                    ((pu) atomicReference6.get()).m8258();
                                }
                                pu puVar = new pu(downloader5, null, downloadInfo6.getUri(), downloadInfo6.getDir(), downloadInfo6.getFinished(), downloadInfo6.getUser(), downloadInfo6.getPass(), ib0Var, downloadInfo6.getUserAgent(), downloadInfo6.getCookies(), true, downloadInfo6.isProxy(), downloadInfo6.getReferer(), downloadInfo6.getRefererOriginal(), downloadInfo6.isWifiOnly(), d43.m4429(downloadInfo6.getNameTitle(), downloader5.f17724 ? null : str), downloadInfo6.getUseReferer(), downloadInfo6.getAdditionalHeadersMap());
                                atomicReference6.set(puVar);
                                try {
                                    newCachedThreadPool.execute(puVar);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (build.m7289()) {
                                        return;
                                    } else {
                                        applicationContext = downloader5.getApplicationContext();
                                    }
                                }
                            }
                            d43.m4315(applicationContext, th.getMessage(), 1);
                            return;
                        }
                        checkBox5 = checkBox16;
                        materialEditText3 = materialEditText9;
                        materialEditText3.setTextProgrammatically(m44782.getUsername());
                        charSequence = "";
                        materialEditText10.setTextProgrammatically(m44782.getPassword());
                        z3 = m44782.isUse4SubDomain();
                        checkBox6 = checkBox9;
                    }
                    checkBox6.setChecked(z3);
                    CheckBox checkBox202 = checkBox6;
                    if (downloadInfo4.getThreadnum() > seekBar.getMax() + 1) {
                    }
                    downloadInfo4.setThreadnum(seekBar.getProgress() + r3, r3);
                    seekBar5.setProgress(d43.m4602(downloadInfo4.getDownLimit(), false));
                    seekBar.setProgress(downloadInfo4.getThreadnum() - 1);
                    materialEditText4.setText(downloadInfo4.getUri());
                    materialEditText7.setText(downloadInfo4.getRefererAny());
                    final int i72 = 0;
                    inflate.findViewById(R.id.linkCopy).setOnClickListener(new View.OnClickListener() { // from class: i.ua0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view52) {
                            int i62 = i72;
                            Downloader downloader52 = downloader2;
                            MaterialEditText materialEditText122 = materialEditText4;
                            if (i62 == 0) {
                                int i722 = Downloader.f17708;
                                String m4649 = d43.m4649(materialEditText122);
                                if (TextUtils.isEmpty(m4649)) {
                                    return;
                                }
                                if (d43.m4371(downloader52.getApplicationContext(), m4649, false)) {
                                    d43.m4244(downloader52.getApplicationContext(), downloader52.getString(R.string.download_link_copied), 1);
                                    return;
                                } else {
                                    d43.m4315(downloader52.getApplicationContext(), downloader52.getString(R.string.download_link_not_copied), 1);
                                    return;
                                }
                            }
                            if (i62 == 1) {
                                int i82 = Downloader.f17708;
                                String m46492 = d43.m4649(materialEditText122);
                                if (TextUtils.isEmpty(m46492)) {
                                    return;
                                }
                                d43.m4235(downloader52, m46492, null, false);
                                return;
                            }
                            int i9 = Downloader.f17708;
                            try {
                                ArrayList m7400 = t80.m9252().m9257().m7400();
                                if (m7400.size() > 0) {
                                    new ce0(downloader52, view52, m7400, ContextCompat.getDrawable(downloader52, downloader52.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new yy(downloader52, materialEditText122)).m3956();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    final int i82 = 1;
                    inflate.findViewById(R.id.linkShare).setOnClickListener(new View.OnClickListener() { // from class: i.ua0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view52) {
                            int i62 = i82;
                            Downloader downloader52 = downloader2;
                            MaterialEditText materialEditText122 = materialEditText4;
                            if (i62 == 0) {
                                int i722 = Downloader.f17708;
                                String m4649 = d43.m4649(materialEditText122);
                                if (TextUtils.isEmpty(m4649)) {
                                    return;
                                }
                                if (d43.m4371(downloader52.getApplicationContext(), m4649, false)) {
                                    d43.m4244(downloader52.getApplicationContext(), downloader52.getString(R.string.download_link_copied), 1);
                                    return;
                                } else {
                                    d43.m4315(downloader52.getApplicationContext(), downloader52.getString(R.string.download_link_not_copied), 1);
                                    return;
                                }
                            }
                            if (i62 == 1) {
                                int i822 = Downloader.f17708;
                                String m46492 = d43.m4649(materialEditText122);
                                if (TextUtils.isEmpty(m46492)) {
                                    return;
                                }
                                d43.m4235(downloader52, m46492, null, false);
                                return;
                            }
                            int i9 = Downloader.f17708;
                            try {
                                ArrayList m7400 = t80.m9252().m9257().m7400();
                                if (m7400.size() > 0) {
                                    new ce0(downloader52, view52, m7400, ContextCompat.getDrawable(downloader52, downloader52.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new yy(downloader52, materialEditText122)).m3956();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    findViewById = inflate.findViewById(R.id.linkStream);
                    findViewById2 = inflate.findViewById(R.id.preview_audio_video);
                    SeekBar seekBar72 = seekBar;
                    if (list4.size() <= 0) {
                    }
                    downloader2.m10704(findViewById, findViewById2, downloadInfo4, threadInfo);
                    if (downloadInfo4.isTorrent()) {
                    }
                    view3 = findViewById;
                    view4 = findViewById2;
                    list2 = list;
                    downloadInfo5 = downloadInfo4;
                    linearLayout = linearLayout4;
                    textView2 = textView9;
                    checkBox7 = checkBox10;
                    linearLayout3.setVisibility(8);
                    checkBox7.setVisibility(8);
                    fileNameView.setEnabled(true);
                    checkBox14.setVisibility(0);
                    checkBox15.setVisibility(0);
                    textView2.setVisibility(0);
                    materialBetterSpinner2.setVisibility(0);
                    linearLayout.setVisibility(0);
                    linearLayout3 = linearLayout3;
                    linearLayout2 = linearLayout5;
                    if (!d43.m4749(downloader2.f17725)) {
                    }
                    linearLayout2.setVisibility(i3);
                    AtomicReference atomicReference42 = new AtomicReference();
                    AtomicReference atomicReference52 = new AtomicReference();
                    AtomicReference atomicReference62 = new AtomicReference();
                    LinearLayout linearLayout72 = linearLayout2;
                    ei1 customView2 = new ei1(downloader2).cancelable(false).disableAnimation(true).neutralText(R.string.add).positiveText(downloader2.getString(R.string.connect)).negativeText(downloader2.getString(R.string.action_cancel)).autoDismiss(false).customView(inflate, false);
                    AtomicBoolean atomicBoolean22 = this.f16665;
                    Downloader downloader52 = downloader2;
                    ei1 dismissListener2 = customView2.dismissListener(new bb0(downloader52, atomicReference42, atomicReference52, atomicReference62, newCachedThreadPool, atomicBoolean22, 0));
                    mi1 build2 = dismissListener2.build();
                    CheckBox checkBox212 = checkBox7;
                    atomicReference2.set(build2);
                    downloadInfo6 = downloadInfo5;
                    build2.f9646 = new va0(downloader52, appCompatButton, downloadInfo6, textView8, appCompatButton2, view2, materialEditText4, inflate, build2, 0);
                    build2.show();
                    MaterialEditText materialEditText132 = materialEditText10;
                    TextView textView112 = textView;
                    textView112.setOnClickListener(new wa0(downloader52, textView112, downloadInfo6, materialEditText12, materialBetterSpinner2, materialEditText4, fileNameView, checkBox13, checkBox14, checkBox15, checkBox19, checkBox5, seekBar72, seekBar5, materialEditText3, materialEditText132, build2, 0));
                    View view52 = view3;
                    View view62 = view4;
                    eb0 eb0Var2 = new eb0(downloader52, downloadInfo6, handler, build2, materialEditText4, materialEditText7, list2, appCompatButton, appCompatButton2, textView8, materialProgressBar, textView112, fileNameView, view52, view62);
                    build2.f9647.onNegative(new ck((p80) downloader52, (Object) downloadInfo6, (Object) atomicReference42, (Serializable) atomicReference52, (Object) atomicReference62, 4));
                    String str2 = this.f16666;
                    LinearLayout linearLayout82 = linearLayout;
                    TextView textView122 = textView2;
                    SeekBar seekBar82 = seekBar6;
                    LinearLayout linearLayout92 = linearLayout3;
                    View view72 = view;
                    ib0 ib0Var2 = new ib0(downloader52, downloadInfo6, build2, atomicBoolean22, handler, str2, checkBox5, checkBox13, checkBox14, checkBox3, checkBox15, seekBar72, materialEditText7, materialEditText4, view72, sb2, materialEditText12, seekBar82, linearLayout92, checkBox212, fileNameView, textView122, materialBetterSpinner2, linearLayout82, linearLayout72, atomicReference52, eb0Var2, newCachedThreadPool, list2, textView8, textView6, materialProgressBar, textView112, checkBox4, view52, view62, appCompatButton, appCompatButton2);
                    AtomicBoolean atomicBoolean32 = this.f16667;
                    materialEditText4.addTextChangedListener(new jb0(downloader52, materialEditText4, downloadInfo6, atomicBoolean32, list2, view72, textView6, appCompatButton, appCompatButton2, build2, textView8, fileNameView, materialEditText3, materialEditText132, checkBox202));
                    materialEditText7.addTextChangedListener(new kb0(materialEditText7, downloadInfo6, 0));
                    materialEditText3.addTextChangedListener(new lb0(materialEditText3, checkBox8, 0));
                    materialEditText132.addTextChangedListener(new lb0(materialEditText132, checkBox8, 1));
                    dismissListener2.onNeutral(new ub0(downloader52, materialEditText4, materialEditText12, downloadInfo6, fileNameView, textView112, materialBetterSpinner2, checkBox13, checkBox14, checkBox15, checkBox19, checkBox5, seekBar72, seekBar5, materialEditText3, materialEditText132, seekBar82, checkBox212, materialEditText5, materialEditText6, list2, build2, checkBox8, checkBox12, checkBox202, sb2));
                    boolean z52 = this.f16672;
                    List<ThreadInfo> list52 = list2;
                    dismissListener2.onPositive(new bc0(downloader52, materialEditText4, materialEditText12, downloadInfo6, fileNameView, textView112, atomicBoolean32, materialEditText7, materialProgressBar, materialEditText3, materialEditText132, build2, atomicReference52, eb0Var2, newCachedThreadPool, sb2, seekBar82, linearLayout92, checkBox212, checkBox14, checkBox15, textView122, materialBetterSpinner2, linearLayout82, linearLayout72, z52, atomicReference42, str2, atomicReference62, ib0Var2, checkBox5, checkBox13, checkBox19, seekBar72, seekBar5, materialEditText5, materialEditText6, list52, checkBox8, checkBox12, checkBox202));
                    if (!TextUtils.isEmpty(downloadInfo6.getUri())) {
                    }
                }
            }
            c2 = 0;
            atomicBoolean = d43.f4106;
            if (atomicBoolean.get()) {
            }
            Integer[] numArr22 = numArr;
            z2 = atomicBoolean.get();
            int i62 = R.string.document;
            if (z2) {
            }
            materialBetterSpinner2.setAdapter(new rh1(downloader2, m7854, strArr));
            downloadInfo4 = downloadInfo3;
            materialBetterSpinner2.setOnItemClickListener(new ab0(downloader2, numArr22, materialBetterSpinner2, sb, sb2, downloadInfo4, materialEditText12, 0));
            materialBetterSpinner2.setTag(Integer.valueOf(downloadInfo4.getType()));
            switch (downloadInfo4.getType()) {
            }
            materialBetterSpinner2.setText(string);
            fileNameView.setListener(new ti(downloader2, downloadInfo4, materialBetterSpinner2, sb, sb2, materialEditText12, 6));
            checkBox12.setOnCheckedChangeListener(new jc0(linearLayout6));
            textView7.setText(Html.fromHtml(downloader2.getString(R.string.no_of_parts, "<b>" + downloadInfo4.getThreadnum() + "</b>")));
            seekBar = seekBar2;
            seekBar.setOnSeekBarChangeListener(new kc0(downloader2, textView7, 0));
            SeekBar seekBar52 = seekBar3;
            seekBar52.setOnSeekBarChangeListener(new kc0(downloader2, textView4, 1));
            SeekBar seekBar62 = seekBar4;
            seekBar62.setOnSeekBarChangeListener(new kc0(downloader2, textView5, 2));
            checkBox13.setChecked(downloadInfo4.isWifiOnly());
            checkBox14.setChecked(downloadInfo4.isRetry());
            checkBox15.setChecked(downloadInfo4.isAdvanceDownloadMethod());
            checkBox16.setChecked(downloadInfo4.isProxy());
            if (TextUtils.isEmpty(downloadInfo4.getUser())) {
            }
            charSequence = "";
            checkBox5 = checkBox16;
            materialEditText3 = materialEditText9;
            materialEditText3.setTextProgrammatically(downloadInfo4.getUser());
            materialEditText10.setTextProgrammatically(downloadInfo4.getPass());
            m4478 = d43.m4478(downloadInfo4.getUri());
            if (m4478 == null) {
            }
            materialEditText10 = materialEditText10;
            checkBox6 = checkBox9;
            z3 = false;
            checkBox6.setChecked(z3);
            CheckBox checkBox2022 = checkBox6;
            if (downloadInfo4.getThreadnum() > seekBar.getMax() + 1) {
            }
            downloadInfo4.setThreadnum(seekBar.getProgress() + r3, r3);
            seekBar52.setProgress(d43.m4602(downloadInfo4.getDownLimit(), false));
            seekBar.setProgress(downloadInfo4.getThreadnum() - 1);
            materialEditText4.setText(downloadInfo4.getUri());
            materialEditText7.setText(downloadInfo4.getRefererAny());
            final int i722 = 0;
            inflate.findViewById(R.id.linkCopy).setOnClickListener(new View.OnClickListener() { // from class: i.ua0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view522) {
                    int i622 = i722;
                    Downloader downloader522 = downloader2;
                    MaterialEditText materialEditText122 = materialEditText4;
                    if (i622 == 0) {
                        int i7222 = Downloader.f17708;
                        String m4649 = d43.m4649(materialEditText122);
                        if (TextUtils.isEmpty(m4649)) {
                            return;
                        }
                        if (d43.m4371(downloader522.getApplicationContext(), m4649, false)) {
                            d43.m4244(downloader522.getApplicationContext(), downloader522.getString(R.string.download_link_copied), 1);
                            return;
                        } else {
                            d43.m4315(downloader522.getApplicationContext(), downloader522.getString(R.string.download_link_not_copied), 1);
                            return;
                        }
                    }
                    if (i622 == 1) {
                        int i822 = Downloader.f17708;
                        String m46492 = d43.m4649(materialEditText122);
                        if (TextUtils.isEmpty(m46492)) {
                            return;
                        }
                        d43.m4235(downloader522, m46492, null, false);
                        return;
                    }
                    int i9 = Downloader.f17708;
                    try {
                        ArrayList m7400 = t80.m9252().m9257().m7400();
                        if (m7400.size() > 0) {
                            new ce0(downloader522, view522, m7400, ContextCompat.getDrawable(downloader522, downloader522.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new yy(downloader522, materialEditText122)).m3956();
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            final int i822 = 1;
            inflate.findViewById(R.id.linkShare).setOnClickListener(new View.OnClickListener() { // from class: i.ua0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view522) {
                    int i622 = i822;
                    Downloader downloader522 = downloader2;
                    MaterialEditText materialEditText122 = materialEditText4;
                    if (i622 == 0) {
                        int i7222 = Downloader.f17708;
                        String m4649 = d43.m4649(materialEditText122);
                        if (TextUtils.isEmpty(m4649)) {
                            return;
                        }
                        if (d43.m4371(downloader522.getApplicationContext(), m4649, false)) {
                            d43.m4244(downloader522.getApplicationContext(), downloader522.getString(R.string.download_link_copied), 1);
                            return;
                        } else {
                            d43.m4315(downloader522.getApplicationContext(), downloader522.getString(R.string.download_link_not_copied), 1);
                            return;
                        }
                    }
                    if (i622 == 1) {
                        int i8222 = Downloader.f17708;
                        String m46492 = d43.m4649(materialEditText122);
                        if (TextUtils.isEmpty(m46492)) {
                            return;
                        }
                        d43.m4235(downloader522, m46492, null, false);
                        return;
                    }
                    int i9 = Downloader.f17708;
                    try {
                        ArrayList m7400 = t80.m9252().m9257().m7400();
                        if (m7400.size() > 0) {
                            new ce0(downloader522, view522, m7400, ContextCompat.getDrawable(downloader522, downloader522.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new yy(downloader522, materialEditText122)).m3956();
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            findViewById = inflate.findViewById(R.id.linkStream);
            findViewById2 = inflate.findViewById(R.id.preview_audio_video);
            SeekBar seekBar722 = seekBar;
            if (list4.size() <= 0) {
            }
            downloader2.m10704(findViewById, findViewById2, downloadInfo4, threadInfo);
            if (downloadInfo4.isTorrent()) {
            }
            view3 = findViewById;
            view4 = findViewById2;
            list2 = list;
            downloadInfo5 = downloadInfo4;
            linearLayout = linearLayout4;
            textView2 = textView9;
            checkBox7 = checkBox10;
            linearLayout3.setVisibility(8);
            checkBox7.setVisibility(8);
            fileNameView.setEnabled(true);
            checkBox14.setVisibility(0);
            checkBox15.setVisibility(0);
            textView2.setVisibility(0);
            materialBetterSpinner2.setVisibility(0);
            linearLayout.setVisibility(0);
            linearLayout3 = linearLayout3;
            linearLayout2 = linearLayout5;
            if (!d43.m4749(downloader2.f17725)) {
            }
            linearLayout2.setVisibility(i3);
            AtomicReference atomicReference422 = new AtomicReference();
            AtomicReference atomicReference522 = new AtomicReference();
            AtomicReference atomicReference622 = new AtomicReference();
            LinearLayout linearLayout722 = linearLayout2;
            ei1 customView22 = new ei1(downloader2).cancelable(false).disableAnimation(true).neutralText(R.string.add).positiveText(downloader2.getString(R.string.connect)).negativeText(downloader2.getString(R.string.action_cancel)).autoDismiss(false).customView(inflate, false);
            AtomicBoolean atomicBoolean222 = this.f16665;
            Downloader downloader522 = downloader2;
            ei1 dismissListener22 = customView22.dismissListener(new bb0(downloader522, atomicReference422, atomicReference522, atomicReference622, newCachedThreadPool, atomicBoolean222, 0));
            mi1 build22 = dismissListener22.build();
            CheckBox checkBox2122 = checkBox7;
            atomicReference2.set(build22);
            downloadInfo6 = downloadInfo5;
            build22.f9646 = new va0(downloader522, appCompatButton, downloadInfo6, textView8, appCompatButton2, view2, materialEditText4, inflate, build22, 0);
            build22.show();
            MaterialEditText materialEditText1322 = materialEditText10;
            TextView textView1122 = textView;
            textView1122.setOnClickListener(new wa0(downloader522, textView1122, downloadInfo6, materialEditText12, materialBetterSpinner2, materialEditText4, fileNameView, checkBox13, checkBox14, checkBox15, checkBox19, checkBox5, seekBar722, seekBar52, materialEditText3, materialEditText1322, build22, 0));
            View view522 = view3;
            View view622 = view4;
            eb0 eb0Var22 = new eb0(downloader522, downloadInfo6, handler, build22, materialEditText4, materialEditText7, list2, appCompatButton, appCompatButton2, textView8, materialProgressBar, textView1122, fileNameView, view522, view622);
            build22.f9647.onNegative(new ck((p80) downloader522, (Object) downloadInfo6, (Object) atomicReference422, (Serializable) atomicReference522, (Object) atomicReference622, 4));
            String str22 = this.f16666;
            LinearLayout linearLayout822 = linearLayout;
            TextView textView1222 = textView2;
            SeekBar seekBar822 = seekBar62;
            LinearLayout linearLayout922 = linearLayout3;
            View view722 = view;
            ib0 ib0Var22 = new ib0(downloader522, downloadInfo6, build22, atomicBoolean222, handler, str22, checkBox5, checkBox13, checkBox14, checkBox3, checkBox15, seekBar722, materialEditText7, materialEditText4, view722, sb2, materialEditText12, seekBar822, linearLayout922, checkBox2122, fileNameView, textView1222, materialBetterSpinner2, linearLayout822, linearLayout722, atomicReference522, eb0Var22, newCachedThreadPool, list2, textView8, textView6, materialProgressBar, textView1122, checkBox4, view522, view622, appCompatButton, appCompatButton2);
            AtomicBoolean atomicBoolean322 = this.f16667;
            materialEditText4.addTextChangedListener(new jb0(downloader522, materialEditText4, downloadInfo6, atomicBoolean322, list2, view722, textView6, appCompatButton, appCompatButton2, build22, textView8, fileNameView, materialEditText3, materialEditText1322, checkBox2022));
            materialEditText7.addTextChangedListener(new kb0(materialEditText7, downloadInfo6, 0));
            materialEditText3.addTextChangedListener(new lb0(materialEditText3, checkBox8, 0));
            materialEditText1322.addTextChangedListener(new lb0(materialEditText1322, checkBox8, 1));
            dismissListener22.onNeutral(new ub0(downloader522, materialEditText4, materialEditText12, downloadInfo6, fileNameView, textView1122, materialBetterSpinner2, checkBox13, checkBox14, checkBox15, checkBox19, checkBox5, seekBar722, seekBar52, materialEditText3, materialEditText1322, seekBar822, checkBox2122, materialEditText5, materialEditText6, list2, build22, checkBox8, checkBox12, checkBox2022, sb2));
            boolean z522 = this.f16672;
            List<ThreadInfo> list522 = list2;
            dismissListener22.onPositive(new bc0(downloader522, materialEditText4, materialEditText12, downloadInfo6, fileNameView, textView1122, atomicBoolean322, materialEditText7, materialProgressBar, materialEditText3, materialEditText1322, build22, atomicReference522, eb0Var22, newCachedThreadPool, sb2, seekBar822, linearLayout922, checkBox2122, checkBox14, checkBox15, textView1222, materialBetterSpinner2, linearLayout822, linearLayout722, z522, atomicReference422, str22, atomicReference622, ib0Var22, checkBox5, checkBox13, checkBox19, seekBar722, seekBar52, materialEditText5, materialEditText6, list522, checkBox8, checkBox12, checkBox2022));
            if (!TextUtils.isEmpty(downloadInfo6.getUri())) {
            }
        } else {
            z = z4;
        }
        checkBox3 = checkBox2;
        textView = textView10;
        checkBox4 = checkBox11;
        view2 = findViewById4;
        downloader2 = downloader4;
        downloadInfo3 = downloadInfo2;
        materialEditText2 = materialEditText;
        materialBetterSpinner2 = materialBetterSpinner;
        fileNameView.setFileName(downloadInfo3.getName());
        final int i52 = 2;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: i.ua0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5222) {
                int i622 = i52;
                Downloader downloader5222 = downloader2;
                MaterialEditText materialEditText122 = materialEditText2;
                if (i622 == 0) {
                    int i7222 = Downloader.f17708;
                    String m4649 = d43.m4649(materialEditText122);
                    if (TextUtils.isEmpty(m4649)) {
                        return;
                    }
                    if (d43.m4371(downloader5222.getApplicationContext(), m4649, false)) {
                        d43.m4244(downloader5222.getApplicationContext(), downloader5222.getString(R.string.download_link_copied), 1);
                        return;
                    } else {
                        d43.m4315(downloader5222.getApplicationContext(), downloader5222.getString(R.string.download_link_not_copied), 1);
                        return;
                    }
                }
                if (i622 == 1) {
                    int i8222 = Downloader.f17708;
                    String m46492 = d43.m4649(materialEditText122);
                    if (TextUtils.isEmpty(m46492)) {
                        return;
                    }
                    d43.m4235(downloader5222, m46492, null, false);
                    return;
                }
                int i9 = Downloader.f17708;
                try {
                    ArrayList m7400 = t80.m9252().m9257().m7400();
                    if (m7400.size() > 0) {
                        new ce0(downloader5222, view5222, m7400, ContextCompat.getDrawable(downloader5222, downloader5222.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new yy(downloader5222, materialEditText122)).m3956();
                    }
                } catch (Throwable unused) {
                }
            }
        });
        imageView.setOnClickListener(new k4(downloader2, materialEditText2, downloadInfo3, 8));
        Integer m78542 = d43.m4567(downloader2.getApplicationContext()).m7854(null);
        rh1 rh1Var2 = new rh1(downloader2, m78542, new ArrayList(), 1);
        rh1Var2.add(downloader2.getString(R.string.agent_default));
        rh1Var2.add(downloader2.getString(R.string.agent_desktop));
        rh1Var2.add(downloader2.getString(R.string.agent_mobile));
        if (!d43.m4749(d43.m4567(downloader2.getApplicationContext()).f11091)) {
        }
        materialBetterSpinner4.setAdapter(rh1Var2);
        MaterialEditText materialEditText122 = materialEditText2;
        materialBetterSpinner4.setOnItemClickListener(new ui(downloader2, downloadInfo3, 2));
        if (d43.m4749(downloadInfo3.getUserAgent())) {
        }
        c2 = 0;
        atomicBoolean = d43.f4106;
        if (atomicBoolean.get()) {
        }
        Integer[] numArr222 = numArr;
        z2 = atomicBoolean.get();
        int i622 = R.string.document;
        if (z2) {
        }
        materialBetterSpinner2.setAdapter(new rh1(downloader2, m78542, strArr));
        downloadInfo4 = downloadInfo3;
        materialBetterSpinner2.setOnItemClickListener(new ab0(downloader2, numArr222, materialBetterSpinner2, sb, sb2, downloadInfo4, materialEditText122, 0));
        materialBetterSpinner2.setTag(Integer.valueOf(downloadInfo4.getType()));
        switch (downloadInfo4.getType()) {
        }
        materialBetterSpinner2.setText(string);
        fileNameView.setListener(new ti(downloader2, downloadInfo4, materialBetterSpinner2, sb, sb2, materialEditText122, 6));
        checkBox12.setOnCheckedChangeListener(new jc0(linearLayout6));
        textView7.setText(Html.fromHtml(downloader2.getString(R.string.no_of_parts, "<b>" + downloadInfo4.getThreadnum() + "</b>")));
        seekBar = seekBar2;
        seekBar.setOnSeekBarChangeListener(new kc0(downloader2, textView7, 0));
        SeekBar seekBar522 = seekBar3;
        seekBar522.setOnSeekBarChangeListener(new kc0(downloader2, textView4, 1));
        SeekBar seekBar622 = seekBar4;
        seekBar622.setOnSeekBarChangeListener(new kc0(downloader2, textView5, 2));
        checkBox13.setChecked(downloadInfo4.isWifiOnly());
        checkBox14.setChecked(downloadInfo4.isRetry());
        checkBox15.setChecked(downloadInfo4.isAdvanceDownloadMethod());
        checkBox16.setChecked(downloadInfo4.isProxy());
        if (TextUtils.isEmpty(downloadInfo4.getUser())) {
        }
        charSequence = "";
        checkBox5 = checkBox16;
        materialEditText3 = materialEditText9;
        materialEditText3.setTextProgrammatically(downloadInfo4.getUser());
        materialEditText10.setTextProgrammatically(downloadInfo4.getPass());
        m4478 = d43.m4478(downloadInfo4.getUri());
        if (m4478 == null) {
        }
        materialEditText10 = materialEditText10;
        checkBox6 = checkBox9;
        z3 = false;
        checkBox6.setChecked(z3);
        CheckBox checkBox20222 = checkBox6;
        if (downloadInfo4.getThreadnum() > seekBar.getMax() + 1) {
        }
        downloadInfo4.setThreadnum(seekBar.getProgress() + r3, r3);
        seekBar522.setProgress(d43.m4602(downloadInfo4.getDownLimit(), false));
        seekBar.setProgress(downloadInfo4.getThreadnum() - 1);
        materialEditText4.setText(downloadInfo4.getUri());
        materialEditText7.setText(downloadInfo4.getRefererAny());
        final int i7222 = 0;
        inflate.findViewById(R.id.linkCopy).setOnClickListener(new View.OnClickListener() { // from class: i.ua0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5222) {
                int i6222 = i7222;
                Downloader downloader5222 = downloader2;
                MaterialEditText materialEditText1222 = materialEditText4;
                if (i6222 == 0) {
                    int i72222 = Downloader.f17708;
                    String m4649 = d43.m4649(materialEditText1222);
                    if (TextUtils.isEmpty(m4649)) {
                        return;
                    }
                    if (d43.m4371(downloader5222.getApplicationContext(), m4649, false)) {
                        d43.m4244(downloader5222.getApplicationContext(), downloader5222.getString(R.string.download_link_copied), 1);
                        return;
                    } else {
                        d43.m4315(downloader5222.getApplicationContext(), downloader5222.getString(R.string.download_link_not_copied), 1);
                        return;
                    }
                }
                if (i6222 == 1) {
                    int i8222 = Downloader.f17708;
                    String m46492 = d43.m4649(materialEditText1222);
                    if (TextUtils.isEmpty(m46492)) {
                        return;
                    }
                    d43.m4235(downloader5222, m46492, null, false);
                    return;
                }
                int i9 = Downloader.f17708;
                try {
                    ArrayList m7400 = t80.m9252().m9257().m7400();
                    if (m7400.size() > 0) {
                        new ce0(downloader5222, view5222, m7400, ContextCompat.getDrawable(downloader5222, downloader5222.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new yy(downloader5222, materialEditText1222)).m3956();
                    }
                } catch (Throwable unused) {
                }
            }
        });
        final int i8222 = 1;
        inflate.findViewById(R.id.linkShare).setOnClickListener(new View.OnClickListener() { // from class: i.ua0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5222) {
                int i6222 = i8222;
                Downloader downloader5222 = downloader2;
                MaterialEditText materialEditText1222 = materialEditText4;
                if (i6222 == 0) {
                    int i72222 = Downloader.f17708;
                    String m4649 = d43.m4649(materialEditText1222);
                    if (TextUtils.isEmpty(m4649)) {
                        return;
                    }
                    if (d43.m4371(downloader5222.getApplicationContext(), m4649, false)) {
                        d43.m4244(downloader5222.getApplicationContext(), downloader5222.getString(R.string.download_link_copied), 1);
                        return;
                    } else {
                        d43.m4315(downloader5222.getApplicationContext(), downloader5222.getString(R.string.download_link_not_copied), 1);
                        return;
                    }
                }
                if (i6222 == 1) {
                    int i82222 = Downloader.f17708;
                    String m46492 = d43.m4649(materialEditText1222);
                    if (TextUtils.isEmpty(m46492)) {
                        return;
                    }
                    d43.m4235(downloader5222, m46492, null, false);
                    return;
                }
                int i9 = Downloader.f17708;
                try {
                    ArrayList m7400 = t80.m9252().m9257().m7400();
                    if (m7400.size() > 0) {
                        new ce0(downloader5222, view5222, m7400, ContextCompat.getDrawable(downloader5222, downloader5222.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new yy(downloader5222, materialEditText1222)).m3956();
                    }
                } catch (Throwable unused) {
                }
            }
        });
        findViewById = inflate.findViewById(R.id.linkStream);
        findViewById2 = inflate.findViewById(R.id.preview_audio_video);
        SeekBar seekBar7222 = seekBar;
        if (list4.size() <= 0) {
        }
        downloader2.m10704(findViewById, findViewById2, downloadInfo4, threadInfo);
        if (downloadInfo4.isTorrent()) {
        }
        view3 = findViewById;
        view4 = findViewById2;
        list2 = list;
        downloadInfo5 = downloadInfo4;
        linearLayout = linearLayout4;
        textView2 = textView9;
        checkBox7 = checkBox10;
        linearLayout3.setVisibility(8);
        checkBox7.setVisibility(8);
        fileNameView.setEnabled(true);
        checkBox14.setVisibility(0);
        checkBox15.setVisibility(0);
        textView2.setVisibility(0);
        materialBetterSpinner2.setVisibility(0);
        linearLayout.setVisibility(0);
        linearLayout3 = linearLayout3;
        linearLayout2 = linearLayout5;
        if (!d43.m4749(downloader2.f17725)) {
        }
        linearLayout2.setVisibility(i3);
        AtomicReference atomicReference4222 = new AtomicReference();
        AtomicReference atomicReference5222 = new AtomicReference();
        AtomicReference atomicReference6222 = new AtomicReference();
        LinearLayout linearLayout7222 = linearLayout2;
        ei1 customView222 = new ei1(downloader2).cancelable(false).disableAnimation(true).neutralText(R.string.add).positiveText(downloader2.getString(R.string.connect)).negativeText(downloader2.getString(R.string.action_cancel)).autoDismiss(false).customView(inflate, false);
        AtomicBoolean atomicBoolean2222 = this.f16665;
        Downloader downloader5222 = downloader2;
        ei1 dismissListener222 = customView222.dismissListener(new bb0(downloader5222, atomicReference4222, atomicReference5222, atomicReference6222, newCachedThreadPool, atomicBoolean2222, 0));
        mi1 build222 = dismissListener222.build();
        CheckBox checkBox21222 = checkBox7;
        atomicReference2.set(build222);
        downloadInfo6 = downloadInfo5;
        build222.f9646 = new va0(downloader5222, appCompatButton, downloadInfo6, textView8, appCompatButton2, view2, materialEditText4, inflate, build222, 0);
        build222.show();
        MaterialEditText materialEditText13222 = materialEditText10;
        TextView textView11222 = textView;
        textView11222.setOnClickListener(new wa0(downloader5222, textView11222, downloadInfo6, materialEditText122, materialBetterSpinner2, materialEditText4, fileNameView, checkBox13, checkBox14, checkBox15, checkBox19, checkBox5, seekBar7222, seekBar522, materialEditText3, materialEditText13222, build222, 0));
        View view5222 = view3;
        View view6222 = view4;
        eb0 eb0Var222 = new eb0(downloader5222, downloadInfo6, handler, build222, materialEditText4, materialEditText7, list2, appCompatButton, appCompatButton2, textView8, materialProgressBar, textView11222, fileNameView, view5222, view6222);
        build222.f9647.onNegative(new ck((p80) downloader5222, (Object) downloadInfo6, (Object) atomicReference4222, (Serializable) atomicReference5222, (Object) atomicReference6222, 4));
        String str222 = this.f16666;
        LinearLayout linearLayout8222 = linearLayout;
        TextView textView12222 = textView2;
        SeekBar seekBar8222 = seekBar622;
        LinearLayout linearLayout9222 = linearLayout3;
        View view7222 = view;
        ib0 ib0Var222 = new ib0(downloader5222, downloadInfo6, build222, atomicBoolean2222, handler, str222, checkBox5, checkBox13, checkBox14, checkBox3, checkBox15, seekBar7222, materialEditText7, materialEditText4, view7222, sb2, materialEditText122, seekBar8222, linearLayout9222, checkBox21222, fileNameView, textView12222, materialBetterSpinner2, linearLayout8222, linearLayout7222, atomicReference5222, eb0Var222, newCachedThreadPool, list2, textView8, textView6, materialProgressBar, textView11222, checkBox4, view5222, view6222, appCompatButton, appCompatButton2);
        AtomicBoolean atomicBoolean3222 = this.f16667;
        materialEditText4.addTextChangedListener(new jb0(downloader5222, materialEditText4, downloadInfo6, atomicBoolean3222, list2, view7222, textView6, appCompatButton, appCompatButton2, build222, textView8, fileNameView, materialEditText3, materialEditText13222, checkBox20222));
        materialEditText7.addTextChangedListener(new kb0(materialEditText7, downloadInfo6, 0));
        materialEditText3.addTextChangedListener(new lb0(materialEditText3, checkBox8, 0));
        materialEditText13222.addTextChangedListener(new lb0(materialEditText13222, checkBox8, 1));
        dismissListener222.onNeutral(new ub0(downloader5222, materialEditText4, materialEditText122, downloadInfo6, fileNameView, textView11222, materialBetterSpinner2, checkBox13, checkBox14, checkBox15, checkBox19, checkBox5, seekBar7222, seekBar522, materialEditText3, materialEditText13222, seekBar8222, checkBox21222, materialEditText5, materialEditText6, list2, build222, checkBox8, checkBox12, checkBox20222, sb2));
        boolean z5222 = this.f16672;
        List<ThreadInfo> list5222 = list2;
        dismissListener222.onPositive(new bc0(downloader5222, materialEditText4, materialEditText122, downloadInfo6, fileNameView, textView11222, atomicBoolean3222, materialEditText7, materialProgressBar, materialEditText3, materialEditText13222, build222, atomicReference5222, eb0Var222, newCachedThreadPool, sb2, seekBar8222, linearLayout9222, checkBox21222, checkBox14, checkBox15, textView12222, materialBetterSpinner2, linearLayout8222, linearLayout7222, z5222, atomicReference4222, str222, atomicReference6222, ib0Var222, checkBox5, checkBox13, checkBox19, seekBar7222, seekBar522, materialEditText5, materialEditText6, list5222, checkBox8, checkBox12, checkBox20222));
        if (!TextUtils.isEmpty(downloadInfo6.getUri())) {
        }
    }
}
