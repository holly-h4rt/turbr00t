package i;

import acr.browser.lightning.view.FileNameView;
import acr.browser.lightning.view.IDMDownloadListener;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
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
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.MainActivity;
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
public final /* synthetic */ class xc1 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16186;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16187;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16188;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f16189;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f16190;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f16191;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ List f16192;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16193;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f16194;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16195;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ String f16196;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f16197;

    public /* synthetic */ xc1(MainActivity mainActivity, DownloadInfo downloadInfo, List list, String str, boolean z, boolean z2, boolean z3, String str2, AtomicBoolean atomicBoolean, boolean z4, boolean z5, AtomicBoolean atomicBoolean2) {
        this.f16189 = mainActivity;
        this.f16190 = downloadInfo;
        this.f16192 = list;
        this.f16191 = str;
        this.f16186 = z;
        this.f16187 = z2;
        this.f16188 = z3;
        this.f16196 = str2;
        this.f16197 = atomicBoolean;
        this.f16195 = z4;
        this.f16193 = z5;
        this.f16194 = atomicBoolean2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(94:1|(1:253)(1:5)|6|(1:8)|9|(1:11)|12|(1:14)(1:252)|15|(1:17)(1:251)|18|(1:20)(1:250)|21|(1:23)|24|(1:26)(1:249)|27|(1:29)|30|(1:32)(73:246|(1:248)|34|(1:36)|37|(1:39)(1:245)|40|(1:244)(1:46)|47|(1:49)|50|(2:52|(1:54)(58:242|56|(1:58)(1:241)|59|(1:61)(1:240)|62|63|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|(2:207|(1:212)(1:211))(2:93|(1:95)(27:206|97|(1:99)(1:205)|204|101|102|103|(23:105|106|107|108|(12:110|111|112|113|114|(1:116)(1:195)|117|(1:194)(1:121)|122|(1:124)(1:193)|125|(7:180|(1:182)|(1:192)|186|(1:188)(1:191)|189|190)(4:129|(3:149|(1:151)(2:170|(1:172)(2:173|(1:175)(2:176|(1:178)(1:179))))|(6:157|(1:159)|160|161|162|164)(2:155|156))(6:133|(1:135)|136|137|138|139)|146|147))|199|114|(0)(0)|117|(1:119)|194|122|(0)(0)|125|(1:127)|180|(0)|(1:184)|192|186|(0)(0)|189|190)|202|199|114|(0)(0)|117|(0)|194|122|(0)(0)|125|(0)|180|(0)|(0)|192|186|(0)(0)|189|190))|96|97|(0)(0)|204|101|102|103|(0)|202|199|114|(0)(0)|117|(0)|194|122|(0)(0)|125|(0)|180|(0)|(0)|192|186|(0)(0)|189|190))(1:243)|55|56|(0)(0)|59|(0)(0)|62|63|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|(1:91)|207|(1:209)|212|96|97|(0)(0)|204|101|102|103|(0)|202|199|114|(0)(0)|117|(0)|194|122|(0)(0)|125|(0)|180|(0)|(0)|192|186|(0)(0)|189|190)|33|34|(0)|37|(0)(0)|40|(2:42|44)|244|47|(0)|50|(0)(0)|55|56|(0)(0)|59|(0)(0)|62|63|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|(0)|207|(0)|212|96|97|(0)(0)|204|101|102|103|(0)|202|199|114|(0)(0)|117|(0)|194|122|(0)(0)|125|(0)|180|(0)|(0)|192|186|(0)(0)|189|190|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x083e, code lost:
    
        if (r23.getThreadnum() < 1) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0786, code lost:
    
        r13 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0784, code lost:
    
        r28 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0771, code lost:
    
        r4 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x076f, code lost:
    
        r16 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x075d, code lost:
    
        r10 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x08a8 A[Catch: all -> 0x08cf, TRY_LEAVE, TryCatch #10 {all -> 0x08cf, blocks: (B:103:0x089e, B:105:0x08a8), top: B:102:0x089e }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x08d9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x08ef  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0c6d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0ddf  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0df4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0e0a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0e0c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06d8 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0838  */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [int, boolean] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        CheckBox checkBox;
        int i2;
        View view;
        int i3;
        View findViewById;
        boolean z;
        DownloadInfo downloadInfo;
        MaterialBetterSpinner materialBetterSpinner;
        ImageView imageView;
        ImageView imageView2;
        StringBuilder sb;
        MaterialEditText materialEditText;
        boolean z2;
        CheckBox checkBox2;
        boolean z3;
        TextView textView;
        final MainActivity mainActivity;
        DownloadInfo downloadInfo2;
        final MaterialEditText materialEditText2;
        MaterialBetterSpinner materialBetterSpinner2;
        View view2;
        char c2;
        AtomicBoolean atomicBoolean;
        Integer[] numArr;
        String[] strArr;
        DownloadInfo downloadInfo3;
        int i4;
        String string;
        SeekBar seekBar;
        CharSequence charSequence;
        CheckBox checkBox3;
        MaterialEditText materialEditText3;
        Credential m4478;
        CheckBox checkBox4;
        boolean z4;
        SeekBar seekBar2;
        SeekBar seekBar3;
        List<ThreadInfo> list;
        ThreadInfo threadInfo;
        View view3;
        DownloadInfo downloadInfo4;
        List<ThreadInfo> list2;
        View view4;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        TextView textView2;
        LinearLayout linearLayout3;
        CheckBox checkBox5;
        final MainActivity mainActivity2;
        LinearLayout linearLayout4;
        mi1 mi1Var;
        AtomicReference atomicReference;
        MaterialEditText materialEditText4;
        AtomicReference atomicReference2;
        CheckBox checkBox6;
        MaterialProgressBar materialProgressBar;
        mi1 mi1Var2;
        MainActivity mainActivity3;
        CheckBox checkBox7;
        List<ThreadInfo> list3;
        Context applicationContext;
        String m4667;
        int i5 = MainActivity.f17890;
        int i6 = 2;
        DownloadInfo downloadInfo5 = this.f16190;
        if (downloadInfo5.isTorrent() && d43.f4106.get()) {
            c = 6;
        } else {
            c = 6;
            downloadInfo5.setUri(d43.m4466(downloadInfo5.getUri()));
        }
        MainActivity mainActivity4 = this.f16189;
        StringBuilder sb2 = new StringBuilder(d43.m4567(mainActivity4.getApplicationContext()).m7897());
        List<ThreadInfo> list4 = this.f16192;
        if (list4 == null) {
            list4 = new ArrayList<>();
        }
        String m4454 = d43.m4454(mainActivity4.getApplicationContext(), downloadInfo5.getDir());
        if (m4454 == null) {
            m4454 = "";
        }
        StringBuilder sb3 = new StringBuilder(m4454);
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        downloadInfo5.setConnectOk(false);
        downloadInfo5.setConnecting(false);
        View inflate = mainActivity4.getLayoutInflater().inflate(R.layout.new_download, (ViewGroup) null, false);
        rz0.m9074(mainActivity4, inflate);
        rz0.m9070(inflate);
        TextView textView3 = (TextView) inflate.findViewById(R.id.download_location);
        final MaterialEditText materialEditText5 = (MaterialEditText) inflate.findViewById(R.id.link);
        View findViewById2 = inflate.findViewById(R.id.decryption_key_layout);
        MaterialEditText materialEditText6 = (MaterialEditText) inflate.findViewById(R.id.decryption_key);
        MaterialEditText materialEditText7 = (MaterialEditText) inflate.findViewById(R.id.decryption_iv);
        final MaterialEditText materialEditText8 = (MaterialEditText) inflate.findViewById(R.id.referrer);
        FileNameView fileNameView = (FileNameView) inflate.findViewById(R.id.file_name_layout);
        MaterialEditText materialEditText9 = (MaterialEditText) inflate.findViewById(R.id.location);
        SeekBar seekBar4 = (SeekBar) inflate.findViewById(R.id.sliderThreadNum);
        SeekBar seekBar5 = (SeekBar) inflate.findViewById(R.id.sliderSpeed);
        TextView textView4 = (TextView) inflate.findViewById(R.id.speedText);
        SeekBar seekBar6 = (SeekBar) inflate.findViewById(R.id.sliderUpSpeed);
        TextView textView5 = (TextView) inflate.findViewById(R.id.upSpeedText);
        List<ThreadInfo> list5 = list4;
        TextView textView6 = (TextView) inflate.findViewById(R.id.linkText);
        ImageView imageView3 = (ImageView) inflate.findViewById(R.id.fmDestBrowse);
        ImageView imageView4 = (ImageView) inflate.findViewById(R.id.fmDestRecent);
        mainActivity4.f17910 = materialEditText9;
        MaterialBetterSpinner materialBetterSpinner3 = (MaterialBetterSpinner) inflate.findViewById(R.id.category);
        MaterialBetterSpinner materialBetterSpinner4 = (MaterialBetterSpinner) inflate.findViewById(R.id.userAgent);
        TextView textView7 = (TextView) inflate.findViewById(R.id.threadText);
        TextView textView8 = (TextView) inflate.findViewById(R.id.size);
        AppCompatButton appCompatButton = (AppCompatButton) inflate.findViewById(R.id.select_torrent_files);
        AppCompatButton appCompatButton2 = (AppCompatButton) inflate.findViewById(R.id.edit_trackers);
        View findViewById3 = inflate.findViewById(R.id.open_browser);
        MaterialEditText materialEditText10 = (MaterialEditText) inflate.findViewById(R.id.user);
        MaterialEditText materialEditText11 = (MaterialEditText) inflate.findViewById(R.id.pass);
        CheckBox checkBox8 = (CheckBox) inflate.findViewById(R.id.savepassword);
        CheckBox checkBox9 = (CheckBox) inflate.findViewById(R.id.use4Subdomain);
        LinearLayout linearLayout5 = (LinearLayout) inflate.findViewById(R.id.upLimitLL);
        LinearLayout linearLayout6 = (LinearLayout) inflate.findViewById(R.id.threadLL);
        TextView textView9 = (TextView) inflate.findViewById(R.id.categoryHead);
        LinearLayout linearLayout7 = (LinearLayout) inflate.findViewById(R.id.auth_body_user_agent);
        CheckBox checkBox10 = (CheckBox) inflate.findViewById(R.id.cbSequential);
        LinearLayout linearLayout8 = (LinearLayout) inflate.findViewById(R.id.advanceSection);
        TextView textView10 = (TextView) inflate.findViewById(R.id.errorMessage);
        textView10.setPaintFlags(textView10.getPaintFlags() | 8);
        textView10.setTextColor(d43.m4483(mainActivity4.getApplicationContext()));
        final MaterialProgressBar materialProgressBar2 = (MaterialProgressBar) inflate.findViewById(downloadInfo5.isSecureUri() ? R.id.progressWheel2 : R.id.progressWheel);
        CheckBox checkBox11 = (CheckBox) inflate.findViewById(R.id.cbAdvanceOption);
        CheckBox checkBox12 = (CheckBox) inflate.findViewById(R.id.cbSystemDownloadManager);
        CheckBox checkBox13 = (CheckBox) inflate.findViewById(R.id.cbWifi);
        CheckBox checkBox14 = (CheckBox) inflate.findViewById(R.id.cbRetry);
        CheckBox checkBox15 = (CheckBox) inflate.findViewById(R.id.cbAdvanceDownload);
        CheckBox checkBox16 = (CheckBox) inflate.findViewById(R.id.cbProxy);
        CheckBox checkBox17 = (CheckBox) inflate.findViewById(R.id.cbHidden);
        CheckBox checkBox18 = (CheckBox) inflate.findViewById(R.id.cbSdcard);
        CheckBox checkBox19 = (CheckBox) inflate.findViewById(R.id.cbDisableFileMove);
        if (TextUtils.isEmpty(d43.m4567(mainActivity4.getApplicationContext()).f11188)) {
            checkBox = checkBox18;
        } else {
            checkBox19.setVisibility(0);
            checkBox = checkBox18;
            checkBox19.setChecked(!d43.m4567(mainActivity4.getApplicationContext()).m7948(downloadInfo5.isTorrent()));
        }
        ((TextView) inflate.findViewById(R.id.userAgentHead)).setText(mainActivity4.getString(R.string.title_user_agent) + ":");
        textView10.setTag("");
        String str = this.f16191;
        if (d43.m4749(str)) {
            i2 = 0;
        } else {
            textView10.setText(str);
            i2 = 0;
            textView10.setVisibility(0);
        }
        if (downloadInfo5.isM3u8DecryptionKeyRequired()) {
            findViewById2.setVisibility(i2);
        }
        if (downloadInfo5.isHasNoAudio()) {
            view = findViewById2;
            ((TextView) inflate.findViewById(R.id.save_as_label)).setText(d43.m4328(mainActivity4.getString(R.string.save_as), " " + mainActivity4.getString(R.string.video_with_no_audio), d43.m4482(mainActivity4.getApplicationContext())));
        } else {
            view = findViewById2;
        }
        boolean z5 = this.f16186;
        if (z5) {
            downloadInfo5.setConnectOk(true);
            downloadInfo5.setConnecting(false);
            materialEditText5.setEnabled(false);
        }
        if (!downloadInfo5.isSecureUri()) {
            i3 = 0;
            findViewById3.setVisibility(0);
            if (!z5) {
                materialEditText8.setVisibility(0);
                findViewById = inflate.findViewById(R.id.referrer_label_ll);
            }
            materialEditText9.addTextChangedListener(new gc0(mainActivity4, textView3, materialEditText9, downloadInfo5, 2));
            int m4483 = d43.m4483(mainActivity4.getApplicationContext());
            checkBox13.m2624(m4483);
            checkBox13.setTextColor(m4483);
            z = this.f16187;
            if (z) {
                IDMDownloadListener.configureSystemDownloadManagerCheckbox(checkBox12, downloadInfo5, m4483, true);
            }
            materialEditText9.setTextProgrammatically(downloadInfo5.getDir());
            if (d43.m4567(mainActivity4.getApplicationContext()).f11004) {
                checkBox17.setChecked(downloadInfo5.isHidden());
                downloadInfo = downloadInfo5;
                materialBetterSpinner = materialBetterSpinner3;
                hc0 hc0Var = new hc0(mainActivity4, downloadInfo, sb3, sb2, materialBetterSpinner, materialEditText9, imageView3, imageView4, 1);
                imageView = imageView3;
                imageView2 = imageView4;
                sb = sb3;
                materialEditText = materialEditText9;
                checkBox17.setOnCheckedChangeListener(hc0Var);
            } else {
                downloadInfo5.setHidden(false);
                checkBox17.setChecked(false);
                checkBox17.setVisibility(8);
                downloadInfo = downloadInfo5;
                materialEditText = materialEditText9;
                sb = sb3;
                imageView = imageView3;
                imageView2 = imageView4;
                materialBetterSpinner = materialBetterSpinner3;
            }
            if (d43.m4567(mainActivity4.getApplicationContext()).m7925() || !(d43.m4567(mainActivity4.getApplicationContext()).f11084 || d43.m4567(mainActivity4.getApplicationContext()).m7951(downloadInfo.getDir()))) {
                z2 = z5;
                checkBox2 = checkBox12;
                z3 = z;
                textView = textView10;
                mainActivity = mainActivity4;
                downloadInfo2 = downloadInfo;
                materialEditText2 = materialEditText;
                materialBetterSpinner2 = materialBetterSpinner;
            } else {
                CheckBox checkBox20 = checkBox;
                checkBox20.setVisibility(0);
                z2 = z5;
                checkBox20.setChecked(d43.m4567(mainActivity4.getApplicationContext()).m7951(downloadInfo.getDir()));
                MaterialEditText materialEditText12 = materialEditText;
                DownloadInfo downloadInfo6 = downloadInfo;
                MaterialBetterSpinner materialBetterSpinner5 = materialBetterSpinner;
                StringBuilder sb4 = sb;
                ic0 ic0Var = new ic0(mainActivity4, materialBetterSpinner5, downloadInfo6, sb2, sb4, materialEditText12, 2);
                checkBox2 = checkBox12;
                z3 = z;
                textView = textView10;
                mainActivity = mainActivity4;
                materialBetterSpinner2 = materialBetterSpinner5;
                downloadInfo2 = downloadInfo6;
                sb = sb4;
                materialEditText2 = materialEditText12;
                checkBox20.setOnCheckedChangeListener(ic0Var);
            }
            fileNameView.setFileName(downloadInfo2.getName());
            final int i7 = 0;
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: i.bd1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    int i8 = i7;
                    MainActivity mainActivity5 = mainActivity;
                    MaterialEditText materialEditText13 = materialEditText2;
                    if (i8 == 0) {
                        int i9 = MainActivity.f17890;
                        try {
                            ArrayList m7400 = t80.m9252().m9257().m7400();
                            if (m7400.size() > 0) {
                                new ce0(mainActivity5, view5, m7400, ContextCompat.getDrawable(mainActivity5, mainActivity5.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new fd1(1, mainActivity5, materialEditText13)).m3956();
                                return;
                            }
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    if (i8 != 1) {
                        int i10 = MainActivity.f17890;
                        String m4649 = d43.m4649(materialEditText13);
                        if (TextUtils.isEmpty(m4649)) {
                            return;
                        }
                        d43.m4235(mainActivity5, m4649, null, false);
                        return;
                    }
                    int i11 = MainActivity.f17890;
                    String m46492 = d43.m4649(materialEditText13);
                    if (TextUtils.isEmpty(m46492)) {
                        return;
                    }
                    if (d43.m4371(mainActivity5.getApplicationContext(), m46492, false)) {
                        d43.m4244(mainActivity5.getApplicationContext(), mainActivity5.getString(R.string.download_link_copied), 1);
                    } else {
                        d43.m4315(mainActivity5.getApplicationContext(), mainActivity5.getString(R.string.download_link_not_copied), 1);
                    }
                }
            });
            imageView.setOnClickListener(new ad1(mainActivity, materialEditText2, downloadInfo2));
            Integer m7854 = d43.m4567(mainActivity.getApplicationContext()).m7854(null);
            rh1 rh1Var = new rh1(mainActivity, m7854, new ArrayList(), 1);
            rh1Var.add(mainActivity.getString(R.string.agent_default));
            rh1Var.add(mainActivity.getString(R.string.agent_desktop));
            rh1Var.add(mainActivity.getString(R.string.agent_mobile));
            if (!d43.m4749(d43.m4567(mainActivity.getApplicationContext()).f11091)) {
                rh1Var.add(mainActivity.getString(R.string.agent_custom));
            }
            materialBetterSpinner4.setAdapter(rh1Var);
            MaterialEditText materialEditText13 = materialEditText2;
            materialBetterSpinner4.setOnItemClickListener(new ui(mainActivity, downloadInfo2, 3));
            if (d43.m4749(downloadInfo2.getUserAgent())) {
                view2 = findViewById3;
            } else {
                view2 = findViewById3;
                int m7935 = d43.m4567(mainActivity.getApplicationContext()).m7935(true, false);
                if (m7935 >= rh1Var.getCount()) {
                    c2 = 0;
                    materialBetterSpinner4.setText((CharSequence) rh1Var.getItem(0));
                    downloadInfo2.setUserAgent("");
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
                    if (atomicBoolean.get()) {
                        strArr = new String[9];
                        strArr[0] = mainActivity.getString(R.string.compressed);
                        strArr[1] = mainActivity.getString(R.string.document);
                        strArr[2] = mainActivity.getString(R.string.music);
                        strArr[3] = mainActivity.getString(R.string.video);
                        strArr[4] = mainActivity.getString(R.string.subtitle);
                        strArr[5] = mainActivity.getString(R.string.photo);
                        strArr[c] = mainActivity.getString(R.string.program);
                        strArr[7] = mainActivity.getString(R.string.torrent);
                        strArr[8] = mainActivity.getString(R.string.other);
                    } else {
                        strArr = new String[8];
                        strArr[0] = mainActivity.getString(R.string.compressed);
                        strArr[1] = mainActivity.getString(R.string.document);
                        strArr[2] = mainActivity.getString(R.string.music);
                        strArr[3] = mainActivity.getString(R.string.video);
                        strArr[4] = mainActivity.getString(R.string.subtitle);
                        strArr[5] = mainActivity.getString(R.string.photo);
                        strArr[c] = mainActivity.getString(R.string.program);
                        strArr[7] = mainActivity.getString(R.string.other);
                    }
                    materialBetterSpinner2.setAdapter(new rh1(mainActivity, m7854, strArr));
                    downloadInfo3 = downloadInfo2;
                    materialBetterSpinner2.setOnItemClickListener(new ab0(mainActivity, numArr2, materialBetterSpinner2, sb, sb2, downloadInfo3, materialEditText13, 1));
                    materialBetterSpinner2.setTag(Integer.valueOf(downloadInfo3.getType()));
                    switch (downloadInfo3.getType()) {
                        case 1:
                            i4 = R.string.compressed;
                            string = mainActivity.getString(i4);
                            break;
                        case 2:
                            string = mainActivity.getString(R.string.document);
                            break;
                        case 3:
                            i4 = R.string.music;
                            string = mainActivity.getString(i4);
                            break;
                        case 4:
                            i4 = R.string.video;
                            string = mainActivity.getString(i4);
                            break;
                        case 5:
                            i4 = R.string.photo;
                            string = mainActivity.getString(i4);
                            break;
                        case 6:
                            i4 = R.string.program;
                            string = mainActivity.getString(i4);
                            break;
                        case 8:
                            if (atomicBoolean.get()) {
                                i4 = R.string.torrent;
                                string = mainActivity.getString(i4);
                                break;
                            }
                        case 7:
                        default:
                            i4 = R.string.other;
                            string = mainActivity.getString(i4);
                            break;
                        case 9:
                            i4 = R.string.subtitle;
                            string = mainActivity.getString(i4);
                            break;
                    }
                    materialBetterSpinner2.setText(string);
                    fileNameView.setListener(new ti((Object) mainActivity, (Object) downloadInfo3, (KeyEvent.Callback) materialBetterSpinner2, (Object) sb, (Object) sb2, (Object) materialEditText13, 11));
                    AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                    checkBox11.setOnCheckedChangeListener(new zy0(linearLayout8, atomicBoolean2, 1));
                    textView7.setText(Html.fromHtml(mainActivity.getString(R.string.no_of_parts, "<b>" + downloadInfo3.getThreadnum() + "</b>")));
                    seekBar = seekBar4;
                    seekBar.setOnSeekBarChangeListener(new pd1(mainActivity, textView7, 0));
                    AtomicBoolean atomicBoolean3 = atomicBoolean2;
                    SeekBar seekBar7 = seekBar5;
                    seekBar7.setOnSeekBarChangeListener(new pd1(mainActivity, textView4, 1));
                    MaterialEditText materialEditText14 = materialEditText13;
                    pd1 pd1Var = new pd1(mainActivity, textView5, i6);
                    SeekBar seekBar8 = seekBar6;
                    seekBar8.setOnSeekBarChangeListener(pd1Var);
                    checkBox13.setChecked(downloadInfo3.isWifiOnly());
                    checkBox14.setChecked(downloadInfo3.isRetry());
                    checkBox15.setChecked(downloadInfo3.isAdvanceDownloadMethod());
                    checkBox16.setChecked(downloadInfo3.isProxy());
                    if (TextUtils.isEmpty(downloadInfo3.getUser()) || !TextUtils.isEmpty(downloadInfo3.getPass())) {
                        charSequence = "";
                        checkBox3 = checkBox16;
                        materialEditText3 = materialEditText10;
                        materialEditText3.setTextProgrammatically(downloadInfo3.getUser());
                        materialEditText11.setTextProgrammatically(downloadInfo3.getPass());
                        m4478 = d43.m4478(downloadInfo3.getUri());
                        if (m4478 == null && m4478.isUse4SubDomain()) {
                            materialEditText11 = materialEditText11;
                            checkBox4 = checkBox9;
                            z4 = true;
                        } else {
                            materialEditText11 = materialEditText11;
                            checkBox4 = checkBox9;
                            z4 = false;
                        }
                    } else {
                        Credential m44782 = d43.m4478(downloadInfo3.getUri());
                        if (m44782 == null) {
                            charSequence = "";
                            checkBox3 = checkBox16;
                            materialEditText3 = materialEditText10;
                            checkBox4 = checkBox9;
                            CheckBox checkBox21 = checkBox4;
                            ?? r11 = downloadInfo3.getThreadnum() > seekBar.getMax() + 1 ? 1 : 1;
                            downloadInfo3.setThreadnum(seekBar.getProgress() + r11, r11);
                            seekBar7.setProgress(d43.m4602(downloadInfo3.getDownLimit(), false));
                            seekBar.setProgress(downloadInfo3.getThreadnum() - 1);
                            materialEditText5.setText(downloadInfo3.getUri());
                            materialEditText8.setText(downloadInfo3.getRefererAny());
                            final int i8 = 1;
                            inflate.findViewById(R.id.linkCopy).setOnClickListener(new View.OnClickListener() { // from class: i.bd1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view5) {
                                    int i82 = i8;
                                    MainActivity mainActivity5 = mainActivity;
                                    MaterialEditText materialEditText132 = materialEditText5;
                                    if (i82 == 0) {
                                        int i9 = MainActivity.f17890;
                                        try {
                                            ArrayList m7400 = t80.m9252().m9257().m7400();
                                            if (m7400.size() > 0) {
                                                new ce0(mainActivity5, view5, m7400, ContextCompat.getDrawable(mainActivity5, mainActivity5.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new fd1(1, mainActivity5, materialEditText132)).m3956();
                                                return;
                                            }
                                            return;
                                        } catch (Throwable unused) {
                                            return;
                                        }
                                    }
                                    if (i82 != 1) {
                                        int i10 = MainActivity.f17890;
                                        String m4649 = d43.m4649(materialEditText132);
                                        if (TextUtils.isEmpty(m4649)) {
                                            return;
                                        }
                                        d43.m4235(mainActivity5, m4649, null, false);
                                        return;
                                    }
                                    int i11 = MainActivity.f17890;
                                    String m46492 = d43.m4649(materialEditText132);
                                    if (TextUtils.isEmpty(m46492)) {
                                        return;
                                    }
                                    if (d43.m4371(mainActivity5.getApplicationContext(), m46492, false)) {
                                        d43.m4244(mainActivity5.getApplicationContext(), mainActivity5.getString(R.string.download_link_copied), 1);
                                    } else {
                                        d43.m4315(mainActivity5.getApplicationContext(), mainActivity5.getString(R.string.download_link_not_copied), 1);
                                    }
                                }
                            });
                            final int i9 = 2;
                            inflate.findViewById(R.id.linkShare).setOnClickListener(new View.OnClickListener() { // from class: i.bd1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view5) {
                                    int i82 = i9;
                                    MainActivity mainActivity5 = mainActivity;
                                    MaterialEditText materialEditText132 = materialEditText5;
                                    if (i82 == 0) {
                                        int i92 = MainActivity.f17890;
                                        try {
                                            ArrayList m7400 = t80.m9252().m9257().m7400();
                                            if (m7400.size() > 0) {
                                                new ce0(mainActivity5, view5, m7400, ContextCompat.getDrawable(mainActivity5, mainActivity5.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new fd1(1, mainActivity5, materialEditText132)).m3956();
                                                return;
                                            }
                                            return;
                                        } catch (Throwable unused) {
                                            return;
                                        }
                                    }
                                    if (i82 != 1) {
                                        int i10 = MainActivity.f17890;
                                        String m4649 = d43.m4649(materialEditText132);
                                        if (TextUtils.isEmpty(m4649)) {
                                            return;
                                        }
                                        d43.m4235(mainActivity5, m4649, null, false);
                                        return;
                                    }
                                    int i11 = MainActivity.f17890;
                                    String m46492 = d43.m4649(materialEditText132);
                                    if (TextUtils.isEmpty(m46492)) {
                                        return;
                                    }
                                    if (d43.m4371(mainActivity5.getApplicationContext(), m46492, false)) {
                                        d43.m4244(mainActivity5.getApplicationContext(), mainActivity5.getString(R.string.download_link_copied), 1);
                                    } else {
                                        d43.m4315(mainActivity5.getApplicationContext(), mainActivity5.getString(R.string.download_link_not_copied), 1);
                                    }
                                }
                            });
                            View findViewById4 = inflate.findViewById(R.id.linkStream);
                            View findViewById5 = inflate.findViewById(R.id.preview_audio_video);
                            if (TextUtils.isEmpty(downloadInfo3.getUri())) {
                                seekBar2 = seekBar7;
                                try {
                                    m4667 = d43.m4667(mainActivity.getApplicationContext(), null);
                                } catch (Throwable unused) {
                                }
                                if (d43.m4277(m4667)) {
                                    View findViewById6 = inflate.findViewById(R.id.linkPaste);
                                    seekBar3 = seekBar;
                                    try {
                                        findViewById6.setOnClickListener(new k4(m4667, downloadInfo3, materialEditText5));
                                        findViewById6.setVisibility(0);
                                    } catch (Throwable unused2) {
                                    }
                                    if (list5.size() <= 0) {
                                        list = list5;
                                        threadInfo = list.get(0);
                                    } else {
                                        list = list5;
                                        threadInfo = null;
                                    }
                                    mainActivity.m10795(findViewById4, findViewById5, downloadInfo3, threadInfo);
                                    if (downloadInfo3.isTorrent() || !d43.f4106.get()) {
                                        view3 = findViewById4;
                                        downloadInfo4 = downloadInfo3;
                                        list2 = list;
                                        view4 = findViewById5;
                                        linearLayout = linearLayout5;
                                        linearLayout2 = linearLayout6;
                                        textView2 = textView9;
                                        linearLayout3 = linearLayout7;
                                        checkBox5 = checkBox10;
                                        linearLayout.setVisibility(8);
                                        checkBox5.setVisibility(8);
                                        fileNameView.setEnabled(true);
                                        checkBox14.setVisibility(0);
                                        checkBox15.setVisibility(0);
                                        textView2.setVisibility(0);
                                        materialBetterSpinner2.setVisibility(0);
                                        linearLayout2.setVisibility(0);
                                    } else {
                                        seekBar8.setProgress(d43.m4602(downloadInfo3.getUpLimit(), true));
                                        linearLayout = linearLayout5;
                                        linearLayout.setVisibility(0);
                                        view3 = findViewById4;
                                        checkBox5 = checkBox10;
                                        checkBox5.setVisibility(0);
                                        downloadInfo4 = downloadInfo3;
                                        checkBox5.setChecked(downloadInfo3.getTorrent().isSequential());
                                        fileNameView.setEnabled(false);
                                        checkBox14.setVisibility(8);
                                        checkBox15.setVisibility(8);
                                        textView2 = textView9;
                                        textView2.setVisibility(8);
                                        materialBetterSpinner2.setVisibility(8);
                                        list2 = list;
                                        linearLayout2 = linearLayout6;
                                        linearLayout2.setVisibility(8);
                                        view4 = findViewById5;
                                        linearLayout3 = linearLayout7;
                                        linearLayout3.setVisibility(8);
                                    }
                                    final AtomicReference atomicReference3 = new AtomicReference();
                                    final AtomicReference atomicReference4 = new AtomicReference();
                                    final AtomicReference atomicReference5 = new AtomicReference();
                                    CheckBox checkBox22 = checkBox5;
                                    AtomicBoolean atomicBoolean4 = new AtomicBoolean(true);
                                    MainActivity mainActivity5 = mainActivity;
                                    ei1 dismissListener = new ei1(mainActivity).cancelable(false).neutralText(R.string.add).positiveText(mainActivity.getString(R.string.connect)).negativeText(mainActivity.getString(R.string.action_cancel)).autoDismiss(false).customView(inflate, false).dismissListener(new bb0(mainActivity5, atomicReference3, atomicReference4, atomicReference5, newCachedThreadPool, atomicBoolean4, 1));
                                    final mi1 build = dismissListener.build();
                                    DownloadInfo downloadInfo7 = downloadInfo4;
                                    va0 va0Var = new va0(mainActivity5, appCompatButton, downloadInfo7, textView8, appCompatButton2, view2, materialEditText5, inflate, build, 1);
                                    final DownloadInfo downloadInfo8 = downloadInfo7;
                                    build.f9646 = va0Var;
                                    build.show();
                                    if (z3) {
                                        mainActivity2 = mainActivity5;
                                        linearLayout4 = linearLayout2;
                                        mi1Var = build;
                                        atomicReference = atomicReference5;
                                        materialEditText4 = materialEditText8;
                                        atomicReference2 = atomicReference4;
                                        checkBox6 = checkBox2;
                                        materialProgressBar = materialProgressBar2;
                                    } else {
                                        linearLayout4 = linearLayout2;
                                        build.m7278(mainActivity5.getString(R.string.start));
                                        build.m7277(null);
                                        mainActivity2 = mainActivity5;
                                        final CheckBox checkBox23 = checkBox2;
                                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: i.cd1
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view5) {
                                                int i10 = MainActivity.f17890;
                                                boolean isChecked = checkBox23.isChecked();
                                                DownloadInfo downloadInfo9 = downloadInfo8;
                                                if (isChecked) {
                                                    xm xmVar = (xm) atomicReference3.getAndSet(null);
                                                    if (xmVar != null) {
                                                        xmVar.cancel();
                                                    }
                                                    zi0 zi0Var = (zi0) atomicReference4.getAndSet(null);
                                                    if (zi0Var != null) {
                                                        zi0Var.m10368();
                                                    }
                                                    pu puVar = (pu) atomicReference5.getAndSet(null);
                                                    if (puVar != null) {
                                                        puVar.m8258();
                                                    }
                                                    downloadInfo9.setConnecting(false);
                                                    downloadInfo9.setConnectOk(false);
                                                    materialEditText5.setEnabled(true);
                                                    materialEditText8.setEnabled(true);
                                                    materialProgressBar2.setVisibility(8);
                                                }
                                                int i11 = (isChecked || downloadInfo9.isConnectOk()) ? R.string.start : R.string.connect;
                                                MainActivity mainActivity6 = MainActivity.this;
                                                String string2 = mainActivity6.getString(i11);
                                                mi1 mi1Var3 = build;
                                                mi1Var3.m7278(string2);
                                                mi1Var3.m7277(isChecked ? null : mainActivity6.getString(R.string.add));
                                            }
                                        };
                                        checkBox6 = checkBox23;
                                        atomicReference2 = atomicReference4;
                                        atomicReference = atomicReference5;
                                        downloadInfo8 = downloadInfo8;
                                        materialEditText4 = materialEditText8;
                                        materialProgressBar = materialProgressBar2;
                                        mi1Var = build;
                                        checkBox6.setOnClickListener(onClickListener);
                                    }
                                    mi1Var2 = mi1Var;
                                    MaterialEditText materialEditText15 = materialEditText14;
                                    MaterialEditText materialEditText16 = materialEditText11;
                                    SeekBar seekBar9 = seekBar2;
                                    DownloadInfo downloadInfo9 = downloadInfo8;
                                    TextView textView11 = textView;
                                    textView11.setOnClickListener(new wa0(mainActivity2, textView11, downloadInfo9, materialEditText15, materialBetterSpinner2, materialEditText5, fileNameView, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar9, materialEditText3, materialEditText16, mi1Var2, 1));
                                    boolean z6 = this.f16188;
                                    MaterialEditText materialEditText17 = materialEditText4;
                                    sd1 sd1Var = new sd1(mainActivity2, downloadInfo9, mi1Var2, z6, materialEditText5, materialEditText17, list2, appCompatButton, appCompatButton2, textView8, materialProgressBar, textView11, fileNameView, view3, view4, checkBox6);
                                    mainActivity3 = mainActivity2;
                                    LinearLayout linearLayout9 = linearLayout4;
                                    AtomicReference atomicReference6 = atomicReference2;
                                    AtomicReference atomicReference7 = atomicReference;
                                    mi1Var2.f9647.onNegative(new ck((Object) atomicBoolean4, atomicReference3, (Object) atomicReference6, (Serializable) atomicReference7, (Object) downloadInfo9, 7));
                                    String str2 = this.f16196;
                                    LinearLayout linearLayout10 = linearLayout3;
                                    View view5 = view3;
                                    View view6 = view;
                                    TextView textView12 = textView2;
                                    SeekBar seekBar10 = seekBar8;
                                    xd1 xd1Var = new xd1(mainActivity3, downloadInfo9, mi1Var2, checkBox6, atomicBoolean4, str2, checkBox3, checkBox13, checkBox14, checkBox17, checkBox15, seekBar3, materialEditText17, materialEditText5, view6, appCompatButton, appCompatButton2, sb2, materialEditText15, seekBar10, linearLayout, checkBox22, fileNameView, textView12, materialBetterSpinner2, linearLayout9, linearLayout10, atomicReference6, sd1Var, newCachedThreadPool, z6, textView6, materialProgressBar, textView11, list2, textView8, view5, view4);
                                    MaterialProgressBar materialProgressBar3 = materialProgressBar;
                                    AtomicBoolean atomicBoolean5 = this.f16197;
                                    checkBox7 = checkBox6;
                                    MaterialEditText materialEditText18 = materialEditText3;
                                    materialEditText5.addTextChangedListener(new yd1(mainActivity3, materialEditText5, downloadInfo9, atomicBoolean5, z6, list2, view6, textView6, appCompatButton, appCompatButton2, mi1Var2, checkBox7, textView8, fileNameView, materialEditText18, materialEditText16, checkBox21));
                                    materialEditText17.addTextChangedListener(new kb0(materialEditText17, downloadInfo9, 1));
                                    materialEditText3.addTextChangedListener(new lb0(materialEditText3, checkBox8, 4));
                                    materialEditText16.addTextChangedListener(new lb0(materialEditText16, checkBox8, 5));
                                    boolean z7 = this.f16195;
                                    dismissListener.onNeutral(new ge1(mainActivity3, materialEditText5, materialEditText15, downloadInfo9, fileNameView, textView11, materialBetterSpinner2, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar9, materialEditText18, materialEditText16, seekBar10, checkBox22, materialEditText6, materialEditText7, z7, list2, z3, checkBox7, mi1Var2, checkBox8, atomicBoolean3, checkBox21, checkBox11, z6, sb2));
                                    boolean z8 = this.f16193;
                                    list3 = list2;
                                    dismissListener.onPositive(new je1(mainActivity3, downloadInfo9, fileNameView, materialEditText5, materialEditText15, textView11, z8, checkBox7, checkBox3, atomicBoolean5, materialEditText17, materialProgressBar3, materialEditText18, materialEditText16, mi1Var2, atomicReference6, sd1Var, newCachedThreadPool, sb2, seekBar10, linearLayout, checkBox22, checkBox14, checkBox15, textView12, materialBetterSpinner2, linearLayout9, linearLayout10, atomicReference3, atomicReference7, xd1Var, str2, checkBox13, checkBox19, seekBar3, seekBar9, materialEditText6, materialEditText7, z7, list3, z3, checkBox8, atomicBoolean3, checkBox21, checkBox11, z6));
                                    if (this.f16194.get() || checkBox7.isChecked()) {
                                        if (list3.size() > 0) {
                                            rz0.m9047(textView8, downloadInfo9.getLength(), downloadInfo9.getApproxLengthForM3u8(list3), list3.size(), downloadInfo9.getRuntime());
                                        }
                                        if (!z2 || checkBox7.isChecked()) {
                                            mi1Var2.m7278(mainActivity3.getString(R.string.start));
                                        }
                                        mi1Var2.m7277(!checkBox7.isChecked() ? null : mainActivity3.getString(R.string.add));
                                    }
                                    materialEditText5.setEnabled(false);
                                    materialEditText17.setEnabled(false);
                                    materialProgressBar3.setVisibility(0);
                                    CharSequence charSequence2 = charSequence;
                                    textView11.setText(charSequence2);
                                    textView11.setTag(charSequence2);
                                    textView11.setVisibility(8);
                                    mi1Var2.m7277(mainActivity3.getString(R.string.add));
                                    mi1Var2.m7278(mainActivity3.getString(R.string.start));
                                    if (d43.f4106.get() && downloadInfo9.isTorrent()) {
                                        if (atomicReference6.get() != null) {
                                            ((zi0) atomicReference6.get()).m10368();
                                        }
                                        zi0 zi0Var = new zi0(mainActivity3, downloadInfo9.getUri(), downloadInfo9.getRefererAny(), downloadInfo9.getTorrent().getTorrentFile(), sd1Var, downloadInfo9.isProxy());
                                        atomicReference6.set(zi0Var);
                                        try {
                                            newCachedThreadPool.execute(zi0Var);
                                            return;
                                        } catch (Throwable th) {
                                            th = th;
                                            if (mi1Var2.m7289()) {
                                                return;
                                            } else {
                                                applicationContext = mainActivity3.getApplicationContext();
                                            }
                                        }
                                    } else {
                                        va3 va3Var = d43.m4675(downloadInfo9.getUri()) ? va3.REDDIT : d43.m4684(downloadInfo9.getUri()) ? va3.PINTEREST : d43.m4753(downloadInfo9.getUri()) ? va3.GOOGLE_APP_IMAGE : d43.m4279(downloadInfo9.getUri()) ? va3.TIKTOK : va3.NONE;
                                        if (!z8 && va3Var != va3.NONE) {
                                            new ke1(mainActivity3, va3Var, downloadInfo9, atomicReference3, mi1Var2, atomicReference7, materialEditText17, xd1Var, newCachedThreadPool, checkBox3).execute();
                                            return;
                                        }
                                        if (atomicReference7.get() != null) {
                                            ((pu) atomicReference7.get()).m8258();
                                        }
                                        pu puVar = new pu(mainActivity3, null, downloadInfo9.getUri(), downloadInfo9.getDir(), downloadInfo9.getFinished(), downloadInfo9.getUser(), downloadInfo9.getPass(), xd1Var, downloadInfo9.getUserAgent(), null, true, downloadInfo9.isProxy(), downloadInfo9.getReferer(), downloadInfo9.getRefererOriginal(), downloadInfo9.isWifiOnly(), d43.m4429(downloadInfo9.getNameTitle(), str2), downloadInfo9.getUseReferer(), downloadInfo9.getAdditionalHeadersMap());
                                        atomicReference7.set(puVar);
                                        try {
                                            newCachedThreadPool.execute(puVar);
                                            return;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (mi1Var2.m7289()) {
                                                return;
                                            } else {
                                                applicationContext = mainActivity3.getApplicationContext();
                                            }
                                        }
                                    }
                                    d43.m4315(applicationContext, th.getMessage(), 1);
                                    return;
                                }
                                seekBar3 = seekBar;
                                if (list5.size() <= 0) {
                                }
                                mainActivity.m10795(findViewById4, findViewById5, downloadInfo3, threadInfo);
                                if (downloadInfo3.isTorrent()) {
                                }
                                view3 = findViewById4;
                                downloadInfo4 = downloadInfo3;
                                list2 = list;
                                view4 = findViewById5;
                                linearLayout = linearLayout5;
                                linearLayout2 = linearLayout6;
                                textView2 = textView9;
                                linearLayout3 = linearLayout7;
                                checkBox5 = checkBox10;
                                linearLayout.setVisibility(8);
                                checkBox5.setVisibility(8);
                                fileNameView.setEnabled(true);
                                checkBox14.setVisibility(0);
                                checkBox15.setVisibility(0);
                                textView2.setVisibility(0);
                                materialBetterSpinner2.setVisibility(0);
                                linearLayout2.setVisibility(0);
                                final AtomicReference atomicReference32 = new AtomicReference();
                                final AtomicReference atomicReference42 = new AtomicReference();
                                final AtomicReference atomicReference52 = new AtomicReference();
                                CheckBox checkBox222 = checkBox5;
                                AtomicBoolean atomicBoolean42 = new AtomicBoolean(true);
                                MainActivity mainActivity52 = mainActivity;
                                ei1 dismissListener2 = new ei1(mainActivity).cancelable(false).neutralText(R.string.add).positiveText(mainActivity.getString(R.string.connect)).negativeText(mainActivity.getString(R.string.action_cancel)).autoDismiss(false).customView(inflate, false).dismissListener(new bb0(mainActivity52, atomicReference32, atomicReference42, atomicReference52, newCachedThreadPool, atomicBoolean42, 1));
                                final mi1 build2 = dismissListener2.build();
                                DownloadInfo downloadInfo72 = downloadInfo4;
                                va0 va0Var2 = new va0(mainActivity52, appCompatButton, downloadInfo72, textView8, appCompatButton2, view2, materialEditText5, inflate, build2, 1);
                                final DownloadInfo downloadInfo82 = downloadInfo72;
                                build2.f9646 = va0Var2;
                                build2.show();
                                if (z3) {
                                }
                                mi1Var2 = mi1Var;
                                MaterialEditText materialEditText152 = materialEditText14;
                                MaterialEditText materialEditText162 = materialEditText11;
                                SeekBar seekBar92 = seekBar2;
                                DownloadInfo downloadInfo92 = downloadInfo82;
                                TextView textView112 = textView;
                                textView112.setOnClickListener(new wa0(mainActivity2, textView112, downloadInfo92, materialEditText152, materialBetterSpinner2, materialEditText5, fileNameView, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar92, materialEditText3, materialEditText162, mi1Var2, 1));
                                boolean z62 = this.f16188;
                                MaterialEditText materialEditText172 = materialEditText4;
                                sd1 sd1Var2 = new sd1(mainActivity2, downloadInfo92, mi1Var2, z62, materialEditText5, materialEditText172, list2, appCompatButton, appCompatButton2, textView8, materialProgressBar, textView112, fileNameView, view3, view4, checkBox6);
                                mainActivity3 = mainActivity2;
                                LinearLayout linearLayout92 = linearLayout4;
                                AtomicReference atomicReference62 = atomicReference2;
                                AtomicReference atomicReference72 = atomicReference;
                                mi1Var2.f9647.onNegative(new ck((Object) atomicBoolean42, atomicReference32, (Object) atomicReference62, (Serializable) atomicReference72, (Object) downloadInfo92, 7));
                                String str22 = this.f16196;
                                LinearLayout linearLayout102 = linearLayout3;
                                View view52 = view3;
                                View view62 = view;
                                TextView textView122 = textView2;
                                SeekBar seekBar102 = seekBar8;
                                xd1 xd1Var2 = new xd1(mainActivity3, downloadInfo92, mi1Var2, checkBox6, atomicBoolean42, str22, checkBox3, checkBox13, checkBox14, checkBox17, checkBox15, seekBar3, materialEditText172, materialEditText5, view62, appCompatButton, appCompatButton2, sb2, materialEditText152, seekBar102, linearLayout, checkBox222, fileNameView, textView122, materialBetterSpinner2, linearLayout92, linearLayout102, atomicReference62, sd1Var2, newCachedThreadPool, z62, textView6, materialProgressBar, textView112, list2, textView8, view52, view4);
                                MaterialProgressBar materialProgressBar32 = materialProgressBar;
                                AtomicBoolean atomicBoolean52 = this.f16197;
                                checkBox7 = checkBox6;
                                MaterialEditText materialEditText182 = materialEditText3;
                                materialEditText5.addTextChangedListener(new yd1(mainActivity3, materialEditText5, downloadInfo92, atomicBoolean52, z62, list2, view62, textView6, appCompatButton, appCompatButton2, mi1Var2, checkBox7, textView8, fileNameView, materialEditText182, materialEditText162, checkBox21));
                                materialEditText172.addTextChangedListener(new kb0(materialEditText172, downloadInfo92, 1));
                                materialEditText3.addTextChangedListener(new lb0(materialEditText3, checkBox8, 4));
                                materialEditText162.addTextChangedListener(new lb0(materialEditText162, checkBox8, 5));
                                boolean z72 = this.f16195;
                                dismissListener2.onNeutral(new ge1(mainActivity3, materialEditText5, materialEditText152, downloadInfo92, fileNameView, textView112, materialBetterSpinner2, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar92, materialEditText182, materialEditText162, seekBar102, checkBox222, materialEditText6, materialEditText7, z72, list2, z3, checkBox7, mi1Var2, checkBox8, atomicBoolean3, checkBox21, checkBox11, z62, sb2));
                                boolean z82 = this.f16193;
                                list3 = list2;
                                dismissListener2.onPositive(new je1(mainActivity3, downloadInfo92, fileNameView, materialEditText5, materialEditText152, textView112, z82, checkBox7, checkBox3, atomicBoolean52, materialEditText172, materialProgressBar32, materialEditText182, materialEditText162, mi1Var2, atomicReference62, sd1Var2, newCachedThreadPool, sb2, seekBar102, linearLayout, checkBox222, checkBox14, checkBox15, textView122, materialBetterSpinner2, linearLayout92, linearLayout102, atomicReference32, atomicReference72, xd1Var2, str22, checkBox13, checkBox19, seekBar3, seekBar92, materialEditText6, materialEditText7, z72, list3, z3, checkBox8, atomicBoolean3, checkBox21, checkBox11, z62));
                                if (this.f16194.get()) {
                                }
                                if (list3.size() > 0) {
                                }
                                if (!z2) {
                                }
                                mi1Var2.m7278(mainActivity3.getString(R.string.start));
                                mi1Var2.m7277(!checkBox7.isChecked() ? null : mainActivity3.getString(R.string.add));
                            }
                            seekBar2 = seekBar7;
                            seekBar3 = seekBar;
                            if (list5.size() <= 0) {
                            }
                            mainActivity.m10795(findViewById4, findViewById5, downloadInfo3, threadInfo);
                            if (downloadInfo3.isTorrent()) {
                            }
                            view3 = findViewById4;
                            downloadInfo4 = downloadInfo3;
                            list2 = list;
                            view4 = findViewById5;
                            linearLayout = linearLayout5;
                            linearLayout2 = linearLayout6;
                            textView2 = textView9;
                            linearLayout3 = linearLayout7;
                            checkBox5 = checkBox10;
                            linearLayout.setVisibility(8);
                            checkBox5.setVisibility(8);
                            fileNameView.setEnabled(true);
                            checkBox14.setVisibility(0);
                            checkBox15.setVisibility(0);
                            textView2.setVisibility(0);
                            materialBetterSpinner2.setVisibility(0);
                            linearLayout2.setVisibility(0);
                            final AtomicReference atomicReference322 = new AtomicReference();
                            final AtomicReference atomicReference422 = new AtomicReference();
                            final AtomicReference atomicReference522 = new AtomicReference();
                            CheckBox checkBox2222 = checkBox5;
                            AtomicBoolean atomicBoolean422 = new AtomicBoolean(true);
                            MainActivity mainActivity522 = mainActivity;
                            ei1 dismissListener22 = new ei1(mainActivity).cancelable(false).neutralText(R.string.add).positiveText(mainActivity.getString(R.string.connect)).negativeText(mainActivity.getString(R.string.action_cancel)).autoDismiss(false).customView(inflate, false).dismissListener(new bb0(mainActivity522, atomicReference322, atomicReference422, atomicReference522, newCachedThreadPool, atomicBoolean422, 1));
                            final mi1 build22 = dismissListener22.build();
                            DownloadInfo downloadInfo722 = downloadInfo4;
                            va0 va0Var22 = new va0(mainActivity522, appCompatButton, downloadInfo722, textView8, appCompatButton2, view2, materialEditText5, inflate, build22, 1);
                            final DownloadInfo downloadInfo822 = downloadInfo722;
                            build22.f9646 = va0Var22;
                            build22.show();
                            if (z3) {
                            }
                            mi1Var2 = mi1Var;
                            MaterialEditText materialEditText1522 = materialEditText14;
                            MaterialEditText materialEditText1622 = materialEditText11;
                            SeekBar seekBar922 = seekBar2;
                            DownloadInfo downloadInfo922 = downloadInfo822;
                            TextView textView1122 = textView;
                            textView1122.setOnClickListener(new wa0(mainActivity2, textView1122, downloadInfo922, materialEditText1522, materialBetterSpinner2, materialEditText5, fileNameView, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar922, materialEditText3, materialEditText1622, mi1Var2, 1));
                            boolean z622 = this.f16188;
                            MaterialEditText materialEditText1722 = materialEditText4;
                            sd1 sd1Var22 = new sd1(mainActivity2, downloadInfo922, mi1Var2, z622, materialEditText5, materialEditText1722, list2, appCompatButton, appCompatButton2, textView8, materialProgressBar, textView1122, fileNameView, view3, view4, checkBox6);
                            mainActivity3 = mainActivity2;
                            LinearLayout linearLayout922 = linearLayout4;
                            AtomicReference atomicReference622 = atomicReference2;
                            AtomicReference atomicReference722 = atomicReference;
                            mi1Var2.f9647.onNegative(new ck((Object) atomicBoolean422, atomicReference322, (Object) atomicReference622, (Serializable) atomicReference722, (Object) downloadInfo922, 7));
                            String str222 = this.f16196;
                            LinearLayout linearLayout1022 = linearLayout3;
                            View view522 = view3;
                            View view622 = view;
                            TextView textView1222 = textView2;
                            SeekBar seekBar1022 = seekBar8;
                            xd1 xd1Var22 = new xd1(mainActivity3, downloadInfo922, mi1Var2, checkBox6, atomicBoolean422, str222, checkBox3, checkBox13, checkBox14, checkBox17, checkBox15, seekBar3, materialEditText1722, materialEditText5, view622, appCompatButton, appCompatButton2, sb2, materialEditText1522, seekBar1022, linearLayout, checkBox2222, fileNameView, textView1222, materialBetterSpinner2, linearLayout922, linearLayout1022, atomicReference622, sd1Var22, newCachedThreadPool, z622, textView6, materialProgressBar, textView1122, list2, textView8, view522, view4);
                            MaterialProgressBar materialProgressBar322 = materialProgressBar;
                            AtomicBoolean atomicBoolean522 = this.f16197;
                            checkBox7 = checkBox6;
                            MaterialEditText materialEditText1822 = materialEditText3;
                            materialEditText5.addTextChangedListener(new yd1(mainActivity3, materialEditText5, downloadInfo922, atomicBoolean522, z622, list2, view622, textView6, appCompatButton, appCompatButton2, mi1Var2, checkBox7, textView8, fileNameView, materialEditText1822, materialEditText1622, checkBox21));
                            materialEditText1722.addTextChangedListener(new kb0(materialEditText1722, downloadInfo922, 1));
                            materialEditText3.addTextChangedListener(new lb0(materialEditText3, checkBox8, 4));
                            materialEditText1622.addTextChangedListener(new lb0(materialEditText1622, checkBox8, 5));
                            boolean z722 = this.f16195;
                            dismissListener22.onNeutral(new ge1(mainActivity3, materialEditText5, materialEditText1522, downloadInfo922, fileNameView, textView1122, materialBetterSpinner2, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar922, materialEditText1822, materialEditText1622, seekBar1022, checkBox2222, materialEditText6, materialEditText7, z722, list2, z3, checkBox7, mi1Var2, checkBox8, atomicBoolean3, checkBox21, checkBox11, z622, sb2));
                            boolean z822 = this.f16193;
                            list3 = list2;
                            dismissListener22.onPositive(new je1(mainActivity3, downloadInfo922, fileNameView, materialEditText5, materialEditText1522, textView1122, z822, checkBox7, checkBox3, atomicBoolean522, materialEditText1722, materialProgressBar322, materialEditText1822, materialEditText1622, mi1Var2, atomicReference622, sd1Var22, newCachedThreadPool, sb2, seekBar1022, linearLayout, checkBox2222, checkBox14, checkBox15, textView1222, materialBetterSpinner2, linearLayout922, linearLayout1022, atomicReference322, atomicReference722, xd1Var22, str222, checkBox13, checkBox19, seekBar3, seekBar922, materialEditText6, materialEditText7, z722, list3, z3, checkBox8, atomicBoolean3, checkBox21, checkBox11, z622));
                            if (this.f16194.get()) {
                            }
                            if (list3.size() > 0) {
                            }
                            if (!z2) {
                            }
                            mi1Var2.m7278(mainActivity3.getString(R.string.start));
                            mi1Var2.m7277(!checkBox7.isChecked() ? null : mainActivity3.getString(R.string.add));
                        }
                        checkBox3 = checkBox16;
                        materialEditText3 = materialEditText10;
                        materialEditText3.setTextProgrammatically(m44782.getUsername());
                        charSequence = "";
                        materialEditText11.setTextProgrammatically(m44782.getPassword());
                        z4 = m44782.isUse4SubDomain();
                        checkBox4 = checkBox9;
                    }
                    checkBox4.setChecked(z4);
                    CheckBox checkBox212 = checkBox4;
                    if (downloadInfo3.getThreadnum() > seekBar.getMax() + 1) {
                    }
                    downloadInfo3.setThreadnum(seekBar.getProgress() + r11, r11);
                    seekBar7.setProgress(d43.m4602(downloadInfo3.getDownLimit(), false));
                    seekBar.setProgress(downloadInfo3.getThreadnum() - 1);
                    materialEditText5.setText(downloadInfo3.getUri());
                    materialEditText8.setText(downloadInfo3.getRefererAny());
                    final int i82 = 1;
                    inflate.findViewById(R.id.linkCopy).setOnClickListener(new View.OnClickListener() { // from class: i.bd1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view53) {
                            int i822 = i82;
                            MainActivity mainActivity53 = mainActivity;
                            MaterialEditText materialEditText132 = materialEditText5;
                            if (i822 == 0) {
                                int i92 = MainActivity.f17890;
                                try {
                                    ArrayList m7400 = t80.m9252().m9257().m7400();
                                    if (m7400.size() > 0) {
                                        new ce0(mainActivity53, view53, m7400, ContextCompat.getDrawable(mainActivity53, mainActivity53.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new fd1(1, mainActivity53, materialEditText132)).m3956();
                                        return;
                                    }
                                    return;
                                } catch (Throwable unused3) {
                                    return;
                                }
                            }
                            if (i822 != 1) {
                                int i10 = MainActivity.f17890;
                                String m4649 = d43.m4649(materialEditText132);
                                if (TextUtils.isEmpty(m4649)) {
                                    return;
                                }
                                d43.m4235(mainActivity53, m4649, null, false);
                                return;
                            }
                            int i11 = MainActivity.f17890;
                            String m46492 = d43.m4649(materialEditText132);
                            if (TextUtils.isEmpty(m46492)) {
                                return;
                            }
                            if (d43.m4371(mainActivity53.getApplicationContext(), m46492, false)) {
                                d43.m4244(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_copied), 1);
                            } else {
                                d43.m4315(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_not_copied), 1);
                            }
                        }
                    });
                    final int i92 = 2;
                    inflate.findViewById(R.id.linkShare).setOnClickListener(new View.OnClickListener() { // from class: i.bd1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view53) {
                            int i822 = i92;
                            MainActivity mainActivity53 = mainActivity;
                            MaterialEditText materialEditText132 = materialEditText5;
                            if (i822 == 0) {
                                int i922 = MainActivity.f17890;
                                try {
                                    ArrayList m7400 = t80.m9252().m9257().m7400();
                                    if (m7400.size() > 0) {
                                        new ce0(mainActivity53, view53, m7400, ContextCompat.getDrawable(mainActivity53, mainActivity53.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new fd1(1, mainActivity53, materialEditText132)).m3956();
                                        return;
                                    }
                                    return;
                                } catch (Throwable unused3) {
                                    return;
                                }
                            }
                            if (i822 != 1) {
                                int i10 = MainActivity.f17890;
                                String m4649 = d43.m4649(materialEditText132);
                                if (TextUtils.isEmpty(m4649)) {
                                    return;
                                }
                                d43.m4235(mainActivity53, m4649, null, false);
                                return;
                            }
                            int i11 = MainActivity.f17890;
                            String m46492 = d43.m4649(materialEditText132);
                            if (TextUtils.isEmpty(m46492)) {
                                return;
                            }
                            if (d43.m4371(mainActivity53.getApplicationContext(), m46492, false)) {
                                d43.m4244(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_copied), 1);
                            } else {
                                d43.m4315(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_not_copied), 1);
                            }
                        }
                    });
                    View findViewById42 = inflate.findViewById(R.id.linkStream);
                    View findViewById52 = inflate.findViewById(R.id.preview_audio_video);
                    if (TextUtils.isEmpty(downloadInfo3.getUri())) {
                    }
                    seekBar2 = seekBar7;
                    seekBar3 = seekBar;
                    if (list5.size() <= 0) {
                    }
                    mainActivity.m10795(findViewById42, findViewById52, downloadInfo3, threadInfo);
                    if (downloadInfo3.isTorrent()) {
                    }
                    view3 = findViewById42;
                    downloadInfo4 = downloadInfo3;
                    list2 = list;
                    view4 = findViewById52;
                    linearLayout = linearLayout5;
                    linearLayout2 = linearLayout6;
                    textView2 = textView9;
                    linearLayout3 = linearLayout7;
                    checkBox5 = checkBox10;
                    linearLayout.setVisibility(8);
                    checkBox5.setVisibility(8);
                    fileNameView.setEnabled(true);
                    checkBox14.setVisibility(0);
                    checkBox15.setVisibility(0);
                    textView2.setVisibility(0);
                    materialBetterSpinner2.setVisibility(0);
                    linearLayout2.setVisibility(0);
                    final AtomicReference atomicReference3222 = new AtomicReference();
                    final AtomicReference atomicReference4222 = new AtomicReference();
                    final AtomicReference atomicReference5222 = new AtomicReference();
                    CheckBox checkBox22222 = checkBox5;
                    AtomicBoolean atomicBoolean4222 = new AtomicBoolean(true);
                    MainActivity mainActivity5222 = mainActivity;
                    ei1 dismissListener222 = new ei1(mainActivity).cancelable(false).neutralText(R.string.add).positiveText(mainActivity.getString(R.string.connect)).negativeText(mainActivity.getString(R.string.action_cancel)).autoDismiss(false).customView(inflate, false).dismissListener(new bb0(mainActivity5222, atomicReference3222, atomicReference4222, atomicReference5222, newCachedThreadPool, atomicBoolean4222, 1));
                    final mi1 build222 = dismissListener222.build();
                    DownloadInfo downloadInfo7222 = downloadInfo4;
                    va0 va0Var222 = new va0(mainActivity5222, appCompatButton, downloadInfo7222, textView8, appCompatButton2, view2, materialEditText5, inflate, build222, 1);
                    final DownloadInfo downloadInfo8222 = downloadInfo7222;
                    build222.f9646 = va0Var222;
                    build222.show();
                    if (z3) {
                    }
                    mi1Var2 = mi1Var;
                    MaterialEditText materialEditText15222 = materialEditText14;
                    MaterialEditText materialEditText16222 = materialEditText11;
                    SeekBar seekBar9222 = seekBar2;
                    DownloadInfo downloadInfo9222 = downloadInfo8222;
                    TextView textView11222 = textView;
                    textView11222.setOnClickListener(new wa0(mainActivity2, textView11222, downloadInfo9222, materialEditText15222, materialBetterSpinner2, materialEditText5, fileNameView, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar9222, materialEditText3, materialEditText16222, mi1Var2, 1));
                    boolean z6222 = this.f16188;
                    MaterialEditText materialEditText17222 = materialEditText4;
                    sd1 sd1Var222 = new sd1(mainActivity2, downloadInfo9222, mi1Var2, z6222, materialEditText5, materialEditText17222, list2, appCompatButton, appCompatButton2, textView8, materialProgressBar, textView11222, fileNameView, view3, view4, checkBox6);
                    mainActivity3 = mainActivity2;
                    LinearLayout linearLayout9222 = linearLayout4;
                    AtomicReference atomicReference6222 = atomicReference2;
                    AtomicReference atomicReference7222 = atomicReference;
                    mi1Var2.f9647.onNegative(new ck((Object) atomicBoolean4222, atomicReference3222, (Object) atomicReference6222, (Serializable) atomicReference7222, (Object) downloadInfo9222, 7));
                    String str2222 = this.f16196;
                    LinearLayout linearLayout10222 = linearLayout3;
                    View view5222 = view3;
                    View view6222 = view;
                    TextView textView12222 = textView2;
                    SeekBar seekBar10222 = seekBar8;
                    xd1 xd1Var222 = new xd1(mainActivity3, downloadInfo9222, mi1Var2, checkBox6, atomicBoolean4222, str2222, checkBox3, checkBox13, checkBox14, checkBox17, checkBox15, seekBar3, materialEditText17222, materialEditText5, view6222, appCompatButton, appCompatButton2, sb2, materialEditText15222, seekBar10222, linearLayout, checkBox22222, fileNameView, textView12222, materialBetterSpinner2, linearLayout9222, linearLayout10222, atomicReference6222, sd1Var222, newCachedThreadPool, z6222, textView6, materialProgressBar, textView11222, list2, textView8, view5222, view4);
                    MaterialProgressBar materialProgressBar3222 = materialProgressBar;
                    AtomicBoolean atomicBoolean5222 = this.f16197;
                    checkBox7 = checkBox6;
                    MaterialEditText materialEditText18222 = materialEditText3;
                    materialEditText5.addTextChangedListener(new yd1(mainActivity3, materialEditText5, downloadInfo9222, atomicBoolean5222, z6222, list2, view6222, textView6, appCompatButton, appCompatButton2, mi1Var2, checkBox7, textView8, fileNameView, materialEditText18222, materialEditText16222, checkBox212));
                    materialEditText17222.addTextChangedListener(new kb0(materialEditText17222, downloadInfo9222, 1));
                    materialEditText3.addTextChangedListener(new lb0(materialEditText3, checkBox8, 4));
                    materialEditText16222.addTextChangedListener(new lb0(materialEditText16222, checkBox8, 5));
                    boolean z7222 = this.f16195;
                    dismissListener222.onNeutral(new ge1(mainActivity3, materialEditText5, materialEditText15222, downloadInfo9222, fileNameView, textView11222, materialBetterSpinner2, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar9222, materialEditText18222, materialEditText16222, seekBar10222, checkBox22222, materialEditText6, materialEditText7, z7222, list2, z3, checkBox7, mi1Var2, checkBox8, atomicBoolean3, checkBox212, checkBox11, z6222, sb2));
                    boolean z8222 = this.f16193;
                    list3 = list2;
                    dismissListener222.onPositive(new je1(mainActivity3, downloadInfo9222, fileNameView, materialEditText5, materialEditText15222, textView11222, z8222, checkBox7, checkBox3, atomicBoolean5222, materialEditText17222, materialProgressBar3222, materialEditText18222, materialEditText16222, mi1Var2, atomicReference6222, sd1Var222, newCachedThreadPool, sb2, seekBar10222, linearLayout, checkBox22222, checkBox14, checkBox15, textView12222, materialBetterSpinner2, linearLayout9222, linearLayout10222, atomicReference3222, atomicReference7222, xd1Var222, str2222, checkBox13, checkBox19, seekBar3, seekBar9222, materialEditText6, materialEditText7, z7222, list3, z3, checkBox8, atomicBoolean3, checkBox212, checkBox11, z6222));
                    if (this.f16194.get()) {
                    }
                    if (list3.size() > 0) {
                    }
                    if (!z2) {
                    }
                    mi1Var2.m7278(mainActivity3.getString(R.string.start));
                    mi1Var2.m7277(!checkBox7.isChecked() ? null : mainActivity3.getString(R.string.add));
                }
                materialBetterSpinner4.setText((CharSequence) rh1Var.getItem(m7935));
                downloadInfo2.setUserAgent(d43.m4567(mainActivity.getApplicationContext()).m7905(mainActivity.getApplicationContext(), m7935));
            }
            c2 = 0;
            atomicBoolean = d43.f4106;
            if (atomicBoolean.get()) {
            }
            Integer[] numArr22 = numArr;
            if (atomicBoolean.get()) {
            }
            materialBetterSpinner2.setAdapter(new rh1(mainActivity, m7854, strArr));
            downloadInfo3 = downloadInfo2;
            materialBetterSpinner2.setOnItemClickListener(new ab0(mainActivity, numArr22, materialBetterSpinner2, sb, sb2, downloadInfo3, materialEditText13, 1));
            materialBetterSpinner2.setTag(Integer.valueOf(downloadInfo3.getType()));
            switch (downloadInfo3.getType()) {
            }
            materialBetterSpinner2.setText(string);
            fileNameView.setListener(new ti((Object) mainActivity, (Object) downloadInfo3, (KeyEvent.Callback) materialBetterSpinner2, (Object) sb, (Object) sb2, (Object) materialEditText13, 11));
            AtomicBoolean atomicBoolean22 = new AtomicBoolean(false);
            checkBox11.setOnCheckedChangeListener(new zy0(linearLayout8, atomicBoolean22, 1));
            textView7.setText(Html.fromHtml(mainActivity.getString(R.string.no_of_parts, "<b>" + downloadInfo3.getThreadnum() + "</b>")));
            seekBar = seekBar4;
            seekBar.setOnSeekBarChangeListener(new pd1(mainActivity, textView7, 0));
            AtomicBoolean atomicBoolean32 = atomicBoolean22;
            SeekBar seekBar72 = seekBar5;
            seekBar72.setOnSeekBarChangeListener(new pd1(mainActivity, textView4, 1));
            MaterialEditText materialEditText142 = materialEditText13;
            pd1 pd1Var2 = new pd1(mainActivity, textView5, i6);
            SeekBar seekBar82 = seekBar6;
            seekBar82.setOnSeekBarChangeListener(pd1Var2);
            checkBox13.setChecked(downloadInfo3.isWifiOnly());
            checkBox14.setChecked(downloadInfo3.isRetry());
            checkBox15.setChecked(downloadInfo3.isAdvanceDownloadMethod());
            checkBox16.setChecked(downloadInfo3.isProxy());
            if (TextUtils.isEmpty(downloadInfo3.getUser())) {
            }
            charSequence = "";
            checkBox3 = checkBox16;
            materialEditText3 = materialEditText10;
            materialEditText3.setTextProgrammatically(downloadInfo3.getUser());
            materialEditText11.setTextProgrammatically(downloadInfo3.getPass());
            m4478 = d43.m4478(downloadInfo3.getUri());
            if (m4478 == null) {
            }
            materialEditText11 = materialEditText11;
            checkBox4 = checkBox9;
            z4 = false;
            checkBox4.setChecked(z4);
            CheckBox checkBox2122 = checkBox4;
            if (downloadInfo3.getThreadnum() > seekBar.getMax() + 1) {
            }
            downloadInfo3.setThreadnum(seekBar.getProgress() + r11, r11);
            seekBar72.setProgress(d43.m4602(downloadInfo3.getDownLimit(), false));
            seekBar.setProgress(downloadInfo3.getThreadnum() - 1);
            materialEditText5.setText(downloadInfo3.getUri());
            materialEditText8.setText(downloadInfo3.getRefererAny());
            final int i822 = 1;
            inflate.findViewById(R.id.linkCopy).setOnClickListener(new View.OnClickListener() { // from class: i.bd1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view53) {
                    int i8222 = i822;
                    MainActivity mainActivity53 = mainActivity;
                    MaterialEditText materialEditText132 = materialEditText5;
                    if (i8222 == 0) {
                        int i922 = MainActivity.f17890;
                        try {
                            ArrayList m7400 = t80.m9252().m9257().m7400();
                            if (m7400.size() > 0) {
                                new ce0(mainActivity53, view53, m7400, ContextCompat.getDrawable(mainActivity53, mainActivity53.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new fd1(1, mainActivity53, materialEditText132)).m3956();
                                return;
                            }
                            return;
                        } catch (Throwable unused3) {
                            return;
                        }
                    }
                    if (i8222 != 1) {
                        int i10 = MainActivity.f17890;
                        String m4649 = d43.m4649(materialEditText132);
                        if (TextUtils.isEmpty(m4649)) {
                            return;
                        }
                        d43.m4235(mainActivity53, m4649, null, false);
                        return;
                    }
                    int i11 = MainActivity.f17890;
                    String m46492 = d43.m4649(materialEditText132);
                    if (TextUtils.isEmpty(m46492)) {
                        return;
                    }
                    if (d43.m4371(mainActivity53.getApplicationContext(), m46492, false)) {
                        d43.m4244(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_copied), 1);
                    } else {
                        d43.m4315(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_not_copied), 1);
                    }
                }
            });
            final int i922 = 2;
            inflate.findViewById(R.id.linkShare).setOnClickListener(new View.OnClickListener() { // from class: i.bd1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view53) {
                    int i8222 = i922;
                    MainActivity mainActivity53 = mainActivity;
                    MaterialEditText materialEditText132 = materialEditText5;
                    if (i8222 == 0) {
                        int i9222 = MainActivity.f17890;
                        try {
                            ArrayList m7400 = t80.m9252().m9257().m7400();
                            if (m7400.size() > 0) {
                                new ce0(mainActivity53, view53, m7400, ContextCompat.getDrawable(mainActivity53, mainActivity53.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new fd1(1, mainActivity53, materialEditText132)).m3956();
                                return;
                            }
                            return;
                        } catch (Throwable unused3) {
                            return;
                        }
                    }
                    if (i8222 != 1) {
                        int i10 = MainActivity.f17890;
                        String m4649 = d43.m4649(materialEditText132);
                        if (TextUtils.isEmpty(m4649)) {
                            return;
                        }
                        d43.m4235(mainActivity53, m4649, null, false);
                        return;
                    }
                    int i11 = MainActivity.f17890;
                    String m46492 = d43.m4649(materialEditText132);
                    if (TextUtils.isEmpty(m46492)) {
                        return;
                    }
                    if (d43.m4371(mainActivity53.getApplicationContext(), m46492, false)) {
                        d43.m4244(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_copied), 1);
                    } else {
                        d43.m4315(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_not_copied), 1);
                    }
                }
            });
            View findViewById422 = inflate.findViewById(R.id.linkStream);
            View findViewById522 = inflate.findViewById(R.id.preview_audio_video);
            if (TextUtils.isEmpty(downloadInfo3.getUri())) {
            }
            seekBar2 = seekBar72;
            seekBar3 = seekBar;
            if (list5.size() <= 0) {
            }
            mainActivity.m10795(findViewById422, findViewById522, downloadInfo3, threadInfo);
            if (downloadInfo3.isTorrent()) {
            }
            view3 = findViewById422;
            downloadInfo4 = downloadInfo3;
            list2 = list;
            view4 = findViewById522;
            linearLayout = linearLayout5;
            linearLayout2 = linearLayout6;
            textView2 = textView9;
            linearLayout3 = linearLayout7;
            checkBox5 = checkBox10;
            linearLayout.setVisibility(8);
            checkBox5.setVisibility(8);
            fileNameView.setEnabled(true);
            checkBox14.setVisibility(0);
            checkBox15.setVisibility(0);
            textView2.setVisibility(0);
            materialBetterSpinner2.setVisibility(0);
            linearLayout2.setVisibility(0);
            final AtomicReference atomicReference32222 = new AtomicReference();
            final AtomicReference atomicReference42222 = new AtomicReference();
            final AtomicReference atomicReference52222 = new AtomicReference();
            CheckBox checkBox222222 = checkBox5;
            AtomicBoolean atomicBoolean42222 = new AtomicBoolean(true);
            MainActivity mainActivity52222 = mainActivity;
            ei1 dismissListener2222 = new ei1(mainActivity).cancelable(false).neutralText(R.string.add).positiveText(mainActivity.getString(R.string.connect)).negativeText(mainActivity.getString(R.string.action_cancel)).autoDismiss(false).customView(inflate, false).dismissListener(new bb0(mainActivity52222, atomicReference32222, atomicReference42222, atomicReference52222, newCachedThreadPool, atomicBoolean42222, 1));
            final mi1 build2222 = dismissListener2222.build();
            DownloadInfo downloadInfo72222 = downloadInfo4;
            va0 va0Var2222 = new va0(mainActivity52222, appCompatButton, downloadInfo72222, textView8, appCompatButton2, view2, materialEditText5, inflate, build2222, 1);
            final DownloadInfo downloadInfo82222 = downloadInfo72222;
            build2222.f9646 = va0Var2222;
            build2222.show();
            if (z3) {
            }
            mi1Var2 = mi1Var;
            MaterialEditText materialEditText152222 = materialEditText142;
            MaterialEditText materialEditText162222 = materialEditText11;
            SeekBar seekBar92222 = seekBar2;
            DownloadInfo downloadInfo92222 = downloadInfo82222;
            TextView textView112222 = textView;
            textView112222.setOnClickListener(new wa0(mainActivity2, textView112222, downloadInfo92222, materialEditText152222, materialBetterSpinner2, materialEditText5, fileNameView, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar92222, materialEditText3, materialEditText162222, mi1Var2, 1));
            boolean z62222 = this.f16188;
            MaterialEditText materialEditText172222 = materialEditText4;
            sd1 sd1Var2222 = new sd1(mainActivity2, downloadInfo92222, mi1Var2, z62222, materialEditText5, materialEditText172222, list2, appCompatButton, appCompatButton2, textView8, materialProgressBar, textView112222, fileNameView, view3, view4, checkBox6);
            mainActivity3 = mainActivity2;
            LinearLayout linearLayout92222 = linearLayout4;
            AtomicReference atomicReference62222 = atomicReference2;
            AtomicReference atomicReference72222 = atomicReference;
            mi1Var2.f9647.onNegative(new ck((Object) atomicBoolean42222, atomicReference32222, (Object) atomicReference62222, (Serializable) atomicReference72222, (Object) downloadInfo92222, 7));
            String str22222 = this.f16196;
            LinearLayout linearLayout102222 = linearLayout3;
            View view52222 = view3;
            View view62222 = view;
            TextView textView122222 = textView2;
            SeekBar seekBar102222 = seekBar82;
            xd1 xd1Var2222 = new xd1(mainActivity3, downloadInfo92222, mi1Var2, checkBox6, atomicBoolean42222, str22222, checkBox3, checkBox13, checkBox14, checkBox17, checkBox15, seekBar3, materialEditText172222, materialEditText5, view62222, appCompatButton, appCompatButton2, sb2, materialEditText152222, seekBar102222, linearLayout, checkBox222222, fileNameView, textView122222, materialBetterSpinner2, linearLayout92222, linearLayout102222, atomicReference62222, sd1Var2222, newCachedThreadPool, z62222, textView6, materialProgressBar, textView112222, list2, textView8, view52222, view4);
            MaterialProgressBar materialProgressBar32222 = materialProgressBar;
            AtomicBoolean atomicBoolean52222 = this.f16197;
            checkBox7 = checkBox6;
            MaterialEditText materialEditText182222 = materialEditText3;
            materialEditText5.addTextChangedListener(new yd1(mainActivity3, materialEditText5, downloadInfo92222, atomicBoolean52222, z62222, list2, view62222, textView6, appCompatButton, appCompatButton2, mi1Var2, checkBox7, textView8, fileNameView, materialEditText182222, materialEditText162222, checkBox2122));
            materialEditText172222.addTextChangedListener(new kb0(materialEditText172222, downloadInfo92222, 1));
            materialEditText3.addTextChangedListener(new lb0(materialEditText3, checkBox8, 4));
            materialEditText162222.addTextChangedListener(new lb0(materialEditText162222, checkBox8, 5));
            boolean z72222 = this.f16195;
            dismissListener2222.onNeutral(new ge1(mainActivity3, materialEditText5, materialEditText152222, downloadInfo92222, fileNameView, textView112222, materialBetterSpinner2, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar92222, materialEditText182222, materialEditText162222, seekBar102222, checkBox222222, materialEditText6, materialEditText7, z72222, list2, z3, checkBox7, mi1Var2, checkBox8, atomicBoolean32, checkBox2122, checkBox11, z62222, sb2));
            boolean z82222 = this.f16193;
            list3 = list2;
            dismissListener2222.onPositive(new je1(mainActivity3, downloadInfo92222, fileNameView, materialEditText5, materialEditText152222, textView112222, z82222, checkBox7, checkBox3, atomicBoolean52222, materialEditText172222, materialProgressBar32222, materialEditText182222, materialEditText162222, mi1Var2, atomicReference62222, sd1Var2222, newCachedThreadPool, sb2, seekBar102222, linearLayout, checkBox222222, checkBox14, checkBox15, textView122222, materialBetterSpinner2, linearLayout92222, linearLayout102222, atomicReference32222, atomicReference72222, xd1Var2222, str22222, checkBox13, checkBox19, seekBar3, seekBar92222, materialEditText6, materialEditText7, z72222, list3, z3, checkBox8, atomicBoolean32, checkBox2122, checkBox11, z62222));
            if (this.f16194.get()) {
            }
            if (list3.size() > 0) {
            }
            if (!z2) {
            }
            mi1Var2.m7278(mainActivity3.getString(R.string.start));
            mi1Var2.m7277(!checkBox7.isChecked() ? null : mainActivity3.getString(R.string.add));
        }
        inflate.findViewById(R.id.linkLL).setVisibility(8);
        inflate.findViewById(R.id.linkCopy).setVisibility(8);
        inflate.findViewById(R.id.linkShare).setVisibility(8);
        inflate.findViewById(R.id.linkToggle).setVisibility(8);
        ((TextView) inflate.findViewById(R.id.secureUri)).setText(Html.fromHtml("<u>" + mainActivity4.getString(R.string.this_is_secure_url) + "</u>"));
        findViewById = inflate.findViewById(R.id.secureUriLL);
        i3 = 0;
        findViewById.setVisibility(i3);
        materialEditText9.addTextChangedListener(new gc0(mainActivity4, textView3, materialEditText9, downloadInfo5, 2));
        int m44832 = d43.m4483(mainActivity4.getApplicationContext());
        checkBox13.m2624(m44832);
        checkBox13.setTextColor(m44832);
        z = this.f16187;
        if (z) {
        }
        materialEditText9.setTextProgrammatically(downloadInfo5.getDir());
        if (d43.m4567(mainActivity4.getApplicationContext()).f11004) {
        }
        if (d43.m4567(mainActivity4.getApplicationContext()).m7925()) {
        }
        z2 = z5;
        checkBox2 = checkBox12;
        z3 = z;
        textView = textView10;
        mainActivity = mainActivity4;
        downloadInfo2 = downloadInfo;
        materialEditText2 = materialEditText;
        materialBetterSpinner2 = materialBetterSpinner;
        fileNameView.setFileName(downloadInfo2.getName());
        final int i72 = 0;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: i.bd1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view53) {
                int i8222 = i72;
                MainActivity mainActivity53 = mainActivity;
                MaterialEditText materialEditText132 = materialEditText2;
                if (i8222 == 0) {
                    int i9222 = MainActivity.f17890;
                    try {
                        ArrayList m7400 = t80.m9252().m9257().m7400();
                        if (m7400.size() > 0) {
                            new ce0(mainActivity53, view53, m7400, ContextCompat.getDrawable(mainActivity53, mainActivity53.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new fd1(1, mainActivity53, materialEditText132)).m3956();
                            return;
                        }
                        return;
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                if (i8222 != 1) {
                    int i10 = MainActivity.f17890;
                    String m4649 = d43.m4649(materialEditText132);
                    if (TextUtils.isEmpty(m4649)) {
                        return;
                    }
                    d43.m4235(mainActivity53, m4649, null, false);
                    return;
                }
                int i11 = MainActivity.f17890;
                String m46492 = d43.m4649(materialEditText132);
                if (TextUtils.isEmpty(m46492)) {
                    return;
                }
                if (d43.m4371(mainActivity53.getApplicationContext(), m46492, false)) {
                    d43.m4244(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_copied), 1);
                } else {
                    d43.m4315(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_not_copied), 1);
                }
            }
        });
        imageView.setOnClickListener(new ad1(mainActivity, materialEditText2, downloadInfo2));
        Integer m78542 = d43.m4567(mainActivity.getApplicationContext()).m7854(null);
        rh1 rh1Var2 = new rh1(mainActivity, m78542, new ArrayList(), 1);
        rh1Var2.add(mainActivity.getString(R.string.agent_default));
        rh1Var2.add(mainActivity.getString(R.string.agent_desktop));
        rh1Var2.add(mainActivity.getString(R.string.agent_mobile));
        if (!d43.m4749(d43.m4567(mainActivity.getApplicationContext()).f11091)) {
        }
        materialBetterSpinner4.setAdapter(rh1Var2);
        MaterialEditText materialEditText132 = materialEditText2;
        materialBetterSpinner4.setOnItemClickListener(new ui(mainActivity, downloadInfo2, 3));
        if (d43.m4749(downloadInfo2.getUserAgent())) {
        }
        c2 = 0;
        atomicBoolean = d43.f4106;
        if (atomicBoolean.get()) {
        }
        Integer[] numArr222 = numArr;
        if (atomicBoolean.get()) {
        }
        materialBetterSpinner2.setAdapter(new rh1(mainActivity, m78542, strArr));
        downloadInfo3 = downloadInfo2;
        materialBetterSpinner2.setOnItemClickListener(new ab0(mainActivity, numArr222, materialBetterSpinner2, sb, sb2, downloadInfo3, materialEditText132, 1));
        materialBetterSpinner2.setTag(Integer.valueOf(downloadInfo3.getType()));
        switch (downloadInfo3.getType()) {
        }
        materialBetterSpinner2.setText(string);
        fileNameView.setListener(new ti((Object) mainActivity, (Object) downloadInfo3, (KeyEvent.Callback) materialBetterSpinner2, (Object) sb, (Object) sb2, (Object) materialEditText132, 11));
        AtomicBoolean atomicBoolean222 = new AtomicBoolean(false);
        checkBox11.setOnCheckedChangeListener(new zy0(linearLayout8, atomicBoolean222, 1));
        textView7.setText(Html.fromHtml(mainActivity.getString(R.string.no_of_parts, "<b>" + downloadInfo3.getThreadnum() + "</b>")));
        seekBar = seekBar4;
        seekBar.setOnSeekBarChangeListener(new pd1(mainActivity, textView7, 0));
        AtomicBoolean atomicBoolean322 = atomicBoolean222;
        SeekBar seekBar722 = seekBar5;
        seekBar722.setOnSeekBarChangeListener(new pd1(mainActivity, textView4, 1));
        MaterialEditText materialEditText1422 = materialEditText132;
        pd1 pd1Var22 = new pd1(mainActivity, textView5, i6);
        SeekBar seekBar822 = seekBar6;
        seekBar822.setOnSeekBarChangeListener(pd1Var22);
        checkBox13.setChecked(downloadInfo3.isWifiOnly());
        checkBox14.setChecked(downloadInfo3.isRetry());
        checkBox15.setChecked(downloadInfo3.isAdvanceDownloadMethod());
        checkBox16.setChecked(downloadInfo3.isProxy());
        if (TextUtils.isEmpty(downloadInfo3.getUser())) {
        }
        charSequence = "";
        checkBox3 = checkBox16;
        materialEditText3 = materialEditText10;
        materialEditText3.setTextProgrammatically(downloadInfo3.getUser());
        materialEditText11.setTextProgrammatically(downloadInfo3.getPass());
        m4478 = d43.m4478(downloadInfo3.getUri());
        if (m4478 == null) {
        }
        materialEditText11 = materialEditText11;
        checkBox4 = checkBox9;
        z4 = false;
        checkBox4.setChecked(z4);
        CheckBox checkBox21222 = checkBox4;
        if (downloadInfo3.getThreadnum() > seekBar.getMax() + 1) {
        }
        downloadInfo3.setThreadnum(seekBar.getProgress() + r11, r11);
        seekBar722.setProgress(d43.m4602(downloadInfo3.getDownLimit(), false));
        seekBar.setProgress(downloadInfo3.getThreadnum() - 1);
        materialEditText5.setText(downloadInfo3.getUri());
        materialEditText8.setText(downloadInfo3.getRefererAny());
        final int i8222 = 1;
        inflate.findViewById(R.id.linkCopy).setOnClickListener(new View.OnClickListener() { // from class: i.bd1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view53) {
                int i82222 = i8222;
                MainActivity mainActivity53 = mainActivity;
                MaterialEditText materialEditText1322 = materialEditText5;
                if (i82222 == 0) {
                    int i9222 = MainActivity.f17890;
                    try {
                        ArrayList m7400 = t80.m9252().m9257().m7400();
                        if (m7400.size() > 0) {
                            new ce0(mainActivity53, view53, m7400, ContextCompat.getDrawable(mainActivity53, mainActivity53.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new fd1(1, mainActivity53, materialEditText1322)).m3956();
                            return;
                        }
                        return;
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                if (i82222 != 1) {
                    int i10 = MainActivity.f17890;
                    String m4649 = d43.m4649(materialEditText1322);
                    if (TextUtils.isEmpty(m4649)) {
                        return;
                    }
                    d43.m4235(mainActivity53, m4649, null, false);
                    return;
                }
                int i11 = MainActivity.f17890;
                String m46492 = d43.m4649(materialEditText1322);
                if (TextUtils.isEmpty(m46492)) {
                    return;
                }
                if (d43.m4371(mainActivity53.getApplicationContext(), m46492, false)) {
                    d43.m4244(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_copied), 1);
                } else {
                    d43.m4315(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_not_copied), 1);
                }
            }
        });
        final int i9222 = 2;
        inflate.findViewById(R.id.linkShare).setOnClickListener(new View.OnClickListener() { // from class: i.bd1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view53) {
                int i82222 = i9222;
                MainActivity mainActivity53 = mainActivity;
                MaterialEditText materialEditText1322 = materialEditText5;
                if (i82222 == 0) {
                    int i92222 = MainActivity.f17890;
                    try {
                        ArrayList m7400 = t80.m9252().m9257().m7400();
                        if (m7400.size() > 0) {
                            new ce0(mainActivity53, view53, m7400, ContextCompat.getDrawable(mainActivity53, mainActivity53.isDarkTheme() ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new fd1(1, mainActivity53, materialEditText1322)).m3956();
                            return;
                        }
                        return;
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                if (i82222 != 1) {
                    int i10 = MainActivity.f17890;
                    String m4649 = d43.m4649(materialEditText1322);
                    if (TextUtils.isEmpty(m4649)) {
                        return;
                    }
                    d43.m4235(mainActivity53, m4649, null, false);
                    return;
                }
                int i11 = MainActivity.f17890;
                String m46492 = d43.m4649(materialEditText1322);
                if (TextUtils.isEmpty(m46492)) {
                    return;
                }
                if (d43.m4371(mainActivity53.getApplicationContext(), m46492, false)) {
                    d43.m4244(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_copied), 1);
                } else {
                    d43.m4315(mainActivity53.getApplicationContext(), mainActivity53.getString(R.string.download_link_not_copied), 1);
                }
            }
        });
        View findViewById4222 = inflate.findViewById(R.id.linkStream);
        View findViewById5222 = inflate.findViewById(R.id.preview_audio_video);
        if (TextUtils.isEmpty(downloadInfo3.getUri())) {
        }
        seekBar2 = seekBar722;
        seekBar3 = seekBar;
        if (list5.size() <= 0) {
        }
        mainActivity.m10795(findViewById4222, findViewById5222, downloadInfo3, threadInfo);
        if (downloadInfo3.isTorrent()) {
        }
        view3 = findViewById4222;
        downloadInfo4 = downloadInfo3;
        list2 = list;
        view4 = findViewById5222;
        linearLayout = linearLayout5;
        linearLayout2 = linearLayout6;
        textView2 = textView9;
        linearLayout3 = linearLayout7;
        checkBox5 = checkBox10;
        linearLayout.setVisibility(8);
        checkBox5.setVisibility(8);
        fileNameView.setEnabled(true);
        checkBox14.setVisibility(0);
        checkBox15.setVisibility(0);
        textView2.setVisibility(0);
        materialBetterSpinner2.setVisibility(0);
        linearLayout2.setVisibility(0);
        final AtomicReference atomicReference322222 = new AtomicReference();
        final AtomicReference atomicReference422222 = new AtomicReference();
        final AtomicReference atomicReference522222 = new AtomicReference();
        CheckBox checkBox2222222 = checkBox5;
        AtomicBoolean atomicBoolean422222 = new AtomicBoolean(true);
        MainActivity mainActivity522222 = mainActivity;
        ei1 dismissListener22222 = new ei1(mainActivity).cancelable(false).neutralText(R.string.add).positiveText(mainActivity.getString(R.string.connect)).negativeText(mainActivity.getString(R.string.action_cancel)).autoDismiss(false).customView(inflate, false).dismissListener(new bb0(mainActivity522222, atomicReference322222, atomicReference422222, atomicReference522222, newCachedThreadPool, atomicBoolean422222, 1));
        final mi1 build22222 = dismissListener22222.build();
        DownloadInfo downloadInfo722222 = downloadInfo4;
        va0 va0Var22222 = new va0(mainActivity522222, appCompatButton, downloadInfo722222, textView8, appCompatButton2, view2, materialEditText5, inflate, build22222, 1);
        final DownloadInfo downloadInfo822222 = downloadInfo722222;
        build22222.f9646 = va0Var22222;
        build22222.show();
        if (z3) {
        }
        mi1Var2 = mi1Var;
        MaterialEditText materialEditText1522222 = materialEditText1422;
        MaterialEditText materialEditText1622222 = materialEditText11;
        SeekBar seekBar922222 = seekBar2;
        DownloadInfo downloadInfo922222 = downloadInfo822222;
        TextView textView1122222 = textView;
        textView1122222.setOnClickListener(new wa0(mainActivity2, textView1122222, downloadInfo922222, materialEditText1522222, materialBetterSpinner2, materialEditText5, fileNameView, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar922222, materialEditText3, materialEditText1622222, mi1Var2, 1));
        boolean z622222 = this.f16188;
        MaterialEditText materialEditText1722222 = materialEditText4;
        sd1 sd1Var22222 = new sd1(mainActivity2, downloadInfo922222, mi1Var2, z622222, materialEditText5, materialEditText1722222, list2, appCompatButton, appCompatButton2, textView8, materialProgressBar, textView1122222, fileNameView, view3, view4, checkBox6);
        mainActivity3 = mainActivity2;
        LinearLayout linearLayout922222 = linearLayout4;
        AtomicReference atomicReference622222 = atomicReference2;
        AtomicReference atomicReference722222 = atomicReference;
        mi1Var2.f9647.onNegative(new ck((Object) atomicBoolean422222, atomicReference322222, (Object) atomicReference622222, (Serializable) atomicReference722222, (Object) downloadInfo922222, 7));
        String str222222 = this.f16196;
        LinearLayout linearLayout1022222 = linearLayout3;
        View view522222 = view3;
        View view622222 = view;
        TextView textView1222222 = textView2;
        SeekBar seekBar1022222 = seekBar822;
        xd1 xd1Var22222 = new xd1(mainActivity3, downloadInfo922222, mi1Var2, checkBox6, atomicBoolean422222, str222222, checkBox3, checkBox13, checkBox14, checkBox17, checkBox15, seekBar3, materialEditText1722222, materialEditText5, view622222, appCompatButton, appCompatButton2, sb2, materialEditText1522222, seekBar1022222, linearLayout, checkBox2222222, fileNameView, textView1222222, materialBetterSpinner2, linearLayout922222, linearLayout1022222, atomicReference622222, sd1Var22222, newCachedThreadPool, z622222, textView6, materialProgressBar, textView1122222, list2, textView8, view522222, view4);
        MaterialProgressBar materialProgressBar322222 = materialProgressBar;
        AtomicBoolean atomicBoolean522222 = this.f16197;
        checkBox7 = checkBox6;
        MaterialEditText materialEditText1822222 = materialEditText3;
        materialEditText5.addTextChangedListener(new yd1(mainActivity3, materialEditText5, downloadInfo922222, atomicBoolean522222, z622222, list2, view622222, textView6, appCompatButton, appCompatButton2, mi1Var2, checkBox7, textView8, fileNameView, materialEditText1822222, materialEditText1622222, checkBox21222));
        materialEditText1722222.addTextChangedListener(new kb0(materialEditText1722222, downloadInfo922222, 1));
        materialEditText3.addTextChangedListener(new lb0(materialEditText3, checkBox8, 4));
        materialEditText1622222.addTextChangedListener(new lb0(materialEditText1622222, checkBox8, 5));
        boolean z722222 = this.f16195;
        dismissListener22222.onNeutral(new ge1(mainActivity3, materialEditText5, materialEditText1522222, downloadInfo922222, fileNameView, textView1122222, materialBetterSpinner2, checkBox13, checkBox14, checkBox15, checkBox19, checkBox3, seekBar3, seekBar922222, materialEditText1822222, materialEditText1622222, seekBar1022222, checkBox2222222, materialEditText6, materialEditText7, z722222, list2, z3, checkBox7, mi1Var2, checkBox8, atomicBoolean322, checkBox21222, checkBox11, z622222, sb2));
        boolean z822222 = this.f16193;
        list3 = list2;
        dismissListener22222.onPositive(new je1(mainActivity3, downloadInfo922222, fileNameView, materialEditText5, materialEditText1522222, textView1122222, z822222, checkBox7, checkBox3, atomicBoolean522222, materialEditText1722222, materialProgressBar322222, materialEditText1822222, materialEditText1622222, mi1Var2, atomicReference622222, sd1Var22222, newCachedThreadPool, sb2, seekBar1022222, linearLayout, checkBox2222222, checkBox14, checkBox15, textView1222222, materialBetterSpinner2, linearLayout922222, linearLayout1022222, atomicReference322222, atomicReference722222, xd1Var22222, str222222, checkBox13, checkBox19, seekBar3, seekBar922222, materialEditText6, materialEditText7, z722222, list3, z3, checkBox8, atomicBoolean322, checkBox21222, checkBox11, z622222));
        if (this.f16194.get()) {
        }
        if (list3.size() > 0) {
        }
        if (!z2) {
        }
        mi1Var2.m7278(mainActivity3.getString(R.string.start));
        mi1Var2.m7277(!checkBox7.isChecked() ? null : mainActivity3.getString(R.string.add));
    }
}
