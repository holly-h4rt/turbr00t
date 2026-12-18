package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.view.FileNameView;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xd1 implements lu {
    public final /* synthetic */ AppCompatButton O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ String f16212;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16213;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16214;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f16215;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f16216;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f16217;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16218;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f16219;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f16220;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f16221;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ LinearLayout f16222;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16223;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f16224;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f16225;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f16226;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ TextView f16227;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f16228;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f16229;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16230;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ AppCompatButton f16231;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f16232;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f16233;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ View f16234;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16235;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f16236;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final /* synthetic */ View f16237;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final /* synthetic */ View f16238;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final /* synthetic */ TextView f16239;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f16240;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final /* synthetic */ TextView f16241;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final /* synthetic */ ExecutorService f16242;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16243;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final /* synthetic */ TextView f16244;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final /* synthetic */ List f16245;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f16246;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final /* synthetic */ sd1 f16247;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f16248;

    public xd1(MainActivity mainActivity, DownloadInfo downloadInfo, mi1 mi1Var, CheckBox checkBox, AtomicBoolean atomicBoolean, String str, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, CheckBox checkBox6, SeekBar seekBar, MaterialEditText materialEditText, MaterialEditText materialEditText2, View view, AppCompatButton appCompatButton, AppCompatButton appCompatButton2, StringBuilder sb, MaterialEditText materialEditText3, SeekBar seekBar2, LinearLayout linearLayout, CheckBox checkBox7, FileNameView fileNameView, TextView textView, MaterialBetterSpinner materialBetterSpinner, LinearLayout linearLayout2, LinearLayout linearLayout3, AtomicReference atomicReference, sd1 sd1Var, ExecutorService executorService, boolean z, TextView textView2, MaterialProgressBar materialProgressBar, TextView textView3, List list, TextView textView4, View view2, View view3) {
        this.f16240 = mainActivity;
        this.f16215 = downloadInfo;
        this.f16216 = mi1Var;
        this.f16218 = checkBox;
        this.f16217 = atomicBoolean;
        this.f16212 = str;
        this.f16213 = checkBox2;
        this.f16214 = checkBox3;
        this.f16235 = checkBox4;
        this.f16236 = checkBox5;
        this.f16230 = checkBox6;
        this.f16228 = seekBar;
        this.f16229 = materialEditText;
        this.f16233 = materialEditText2;
        this.f16234 = view;
        this.f16231 = appCompatButton;
        this.O = appCompatButton2;
        this.f16232 = sb;
        this.f16224 = materialEditText3;
        this.f16225 = seekBar2;
        this.f16222 = linearLayout;
        this.f16223 = checkBox7;
        this.f16226 = fileNameView;
        this.f16227 = textView;
        this.f16220 = materialBetterSpinner;
        this.f16221 = linearLayout2;
        this.f16219 = linearLayout3;
        this.f16248 = atomicReference;
        this.f16247 = sd1Var;
        this.f16242 = executorService;
        this.f16243 = z;
        this.f16241 = textView2;
        this.f16246 = materialProgressBar;
        this.f16244 = textView3;
        this.f16245 = list;
        this.f16239 = textView4;
        this.f16237 = view2;
        this.f16238 = view3;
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
        this.f16215.setConnecting(false);
    }

    @Override // i.lu
    public final void onConnectFailed(final q80 q80Var, final int i2, final long j) {
        this.f16215.setConnecting(false);
        final mi1 mi1Var = this.f16216;
        final MaterialEditText materialEditText = this.f16233;
        final MaterialEditText materialEditText2 = this.f16229;
        final MaterialProgressBar materialProgressBar = this.f16246;
        final DownloadInfo downloadInfo = this.f16215;
        final TextView textView = this.f16244;
        final AppCompatButton appCompatButton = this.f16231;
        final AppCompatButton appCompatButton2 = this.O;
        final View view = this.f16237;
        final View view2 = this.f16238;
        final List list = this.f16245;
        final CheckBox checkBox = this.f16218;
        this.f16240.runOnUiThread(new Runnable() { // from class: i.ud1
            @Override // java.lang.Runnable
            public final void run() {
                TextView textView2;
                DownloadInfo downloadInfo2;
                DownloadInfo downloadInfo3;
                mi1 mi1Var2 = mi1Var;
                MaterialEditText materialEditText3 = materialEditText;
                MaterialEditText materialEditText4 = materialEditText2;
                MaterialProgressBar materialProgressBar2 = materialProgressBar;
                int i3 = i2;
                AppCompatButton appCompatButton3 = appCompatButton;
                AppCompatButton appCompatButton4 = appCompatButton2;
                View view3 = view;
                View view4 = view2;
                List list2 = list;
                CheckBox checkBox2 = checkBox;
                MainActivity mainActivity = xd1.this.f16240;
                try {
                    if (mi1Var2.isShowing()) {
                        materialEditText3.setEnabled(true);
                        materialEditText4.setEnabled(true);
                        materialProgressBar2.setVisibility(8);
                        boolean m4272 = d43.m4272(i3, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, R.styleable.AppCompatTheme_textColorAlertDialogListItem, R.styleable.AppCompatTheme_windowActionBar, R.styleable.AppCompatTheme_windowFixedHeightMinor, R.styleable.AppCompatTheme_windowFixedWidthMajor, 127, 157);
                        DownloadInfo downloadInfo4 = downloadInfo;
                        TextView textView3 = textView;
                        q80 q80Var2 = q80Var;
                        long j2 = j;
                        String str = "";
                        if (m4272) {
                            if (downloadInfo4.isSecureUri()) {
                                textView2 = textView3;
                                downloadInfo3 = downloadInfo4;
                                textView2.setText(Html.fromHtml(TextUtils.concat(mainActivity.getString(com.turbr00t.idm.R.string.title_error), ": ", q80Var2.m8371(mainActivity, false, j2, downloadInfo3)).toString()));
                            } else {
                                textView2 = textView3;
                                downloadInfo3 = downloadInfo4;
                                textView2.setText(Html.fromHtml(TextUtils.concat(mainActivity.getString(com.turbr00t.idm.R.string.title_error), ": ", d43.m4519(q80Var2.m8371(mainActivity, false, j2, downloadInfo3).trim(), ".").trim(), " (", mainActivity.getString(com.turbr00t.idm.R.string.tap_open_browser), ")").toString()));
                                str = "-9999";
                            }
                            textView2.setTag(str);
                            downloadInfo2 = downloadInfo3;
                        } else {
                            textView2 = textView3;
                            StringBuilder sb = new StringBuilder();
                            sb.append(mainActivity.getString(com.turbr00t.idm.R.string.title_error));
                            sb.append(": ");
                            String m8371 = q80Var2.m8371(mainActivity, true, j2, downloadInfo4);
                            downloadInfo2 = downloadInfo4;
                            sb.append(m8371);
                            textView2.setText(Html.fromHtml(sb.toString()));
                            textView2.setTag("");
                        }
                        textView2.setVisibility(0);
                        appCompatButton3.setVisibility(8);
                        appCompatButton4.setVisibility(8);
                        ThreadInfo threadInfo = list2.size() > 0 ? (ThreadInfo) list2.get(0) : null;
                        int i4 = MainActivity.f17890;
                        mainActivity.m10795(view3, view4, downloadInfo2, threadInfo);
                        mi1Var2.m7278(mainActivity.getString(checkBox2.isChecked() ? com.turbr00t.idm.R.string.start : com.turbr00t.idm.R.string.connect));
                        if (checkBox2.isChecked() || i3 == 117 || i3 == 127) {
                            mi1Var2.m7277(null);
                        } else {
                            mi1Var2.m7277(mainActivity.getString(com.turbr00t.idm.R.string.add));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // i.lu
    public final void onConnectPaused() {
        this.f16215.setConnecting(false);
        final mi1 mi1Var = this.f16216;
        final MaterialEditText materialEditText = this.f16233;
        final MaterialEditText materialEditText2 = this.f16229;
        final MaterialProgressBar materialProgressBar = this.f16246;
        final TextView textView = this.f16244;
        final AppCompatButton appCompatButton = this.f16231;
        final AppCompatButton appCompatButton2 = this.O;
        final View view = this.f16237;
        final View view2 = this.f16238;
        final DownloadInfo downloadInfo = this.f16215;
        final List list = this.f16245;
        final CheckBox checkBox = this.f16218;
        this.f16240.runOnUiThread(new Runnable() { // from class: i.vd1
            @Override // java.lang.Runnable
            public final void run() {
                mi1 mi1Var2 = mi1Var;
                MaterialEditText materialEditText3 = materialEditText;
                MaterialEditText materialEditText4 = materialEditText2;
                MaterialProgressBar materialProgressBar2 = materialProgressBar;
                TextView textView2 = textView;
                AppCompatButton appCompatButton3 = appCompatButton;
                AppCompatButton appCompatButton4 = appCompatButton2;
                View view3 = view;
                View view4 = view2;
                DownloadInfo downloadInfo2 = downloadInfo;
                List list2 = list;
                CheckBox checkBox2 = checkBox;
                MainActivity mainActivity = xd1.this.f16240;
                try {
                    if (mi1Var2.isShowing()) {
                        materialEditText3.setEnabled(true);
                        materialEditText4.setEnabled(true);
                        materialProgressBar2.setVisibility(8);
                        textView2.setText("");
                        textView2.setTag("");
                        textView2.setVisibility(8);
                        appCompatButton3.setVisibility(8);
                        appCompatButton4.setVisibility(8);
                        ThreadInfo threadInfo = list2.size() > 0 ? (ThreadInfo) list2.get(0) : null;
                        int i2 = MainActivity.f17890;
                        mainActivity.m10795(view3, view4, downloadInfo2, threadInfo);
                        mi1Var2.m7278(mainActivity.getString(checkBox2.isChecked() ? com.turbr00t.idm.R.string.start : com.turbr00t.idm.R.string.connect));
                        mi1Var2.m7277(checkBox2.isChecked() ? null : mainActivity.getString(com.turbr00t.idm.R.string.add));
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // i.lu
    public final void onConnectTorrent(String str) {
    }

    @Override // i.lu
    public final void onConnected(final String str, final String str2, final String str3, long j, final long j2, final boolean z, final String str4, final int i2, final String str5, final String str6, final ArrayList arrayList, final boolean z2, final String str7, final int i3, final String str8, final int i4, final int i5, String str9, final boolean z3, final double d, boolean z4, final boolean z5, final boolean z6, final int i6, final String str10, final String str11, final boolean z7, final String str12, final String str13) {
        this.f16215.setConnecting(false);
        final mi1 mi1Var = this.f16216;
        final DownloadInfo downloadInfo = this.f16215;
        final MaterialEditText materialEditText = this.f16229;
        final MaterialEditText materialEditText2 = this.f16233;
        final View view = this.f16234;
        final AppCompatButton appCompatButton = this.f16231;
        final AppCompatButton appCompatButton2 = this.O;
        final StringBuilder sb = this.f16232;
        final MaterialEditText materialEditText3 = this.f16224;
        final SeekBar seekBar = this.f16225;
        final LinearLayout linearLayout = this.f16222;
        final CheckBox checkBox = this.f16223;
        final FileNameView fileNameView = this.f16226;
        final CheckBox checkBox2 = this.f16235;
        final CheckBox checkBox3 = this.f16230;
        final TextView textView = this.f16227;
        final MaterialBetterSpinner materialBetterSpinner = this.f16220;
        final LinearLayout linearLayout2 = this.f16221;
        final LinearLayout linearLayout3 = this.f16219;
        final AtomicReference atomicReference = this.f16248;
        final sd1 sd1Var = this.f16247;
        final ExecutorService executorService = this.f16242;
        final boolean z8 = this.f16243;
        final TextView textView2 = this.f16241;
        final MaterialProgressBar materialProgressBar = this.f16246;
        final TextView textView3 = this.f16244;
        final List list = this.f16245;
        final TextView textView4 = this.f16239;
        final View view2 = this.f16237;
        final View view3 = this.f16238;
        final CheckBox checkBox4 = this.f16218;
        this.f16240.runOnUiThread(new Runnable() { // from class: i.td1
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0174, code lost:
            
                if (r9.equalsIgnoreCase("application/x-bittorrent") != false) goto L26;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                String str14;
                String string;
                mi1 mi1Var2 = mi1Var;
                DownloadInfo downloadInfo2 = downloadInfo;
                String str15 = str;
                String str16 = str8;
                String str17 = str2;
                String str18 = str3;
                String str19 = str6;
                String str20 = str7;
                int i7 = i3;
                int i8 = i4;
                int i9 = i5;
                boolean z9 = z3;
                double d2 = d;
                boolean z10 = z2;
                String str21 = str10;
                String str22 = str11;
                boolean z11 = z7;
                String str23 = str12;
                String str24 = str13;
                boolean z12 = z5;
                boolean z13 = z6;
                int i10 = i6;
                MaterialEditText materialEditText4 = materialEditText2;
                View view4 = view;
                AppCompatButton appCompatButton3 = appCompatButton;
                AppCompatButton appCompatButton4 = appCompatButton2;
                StringBuilder sb2 = sb;
                MaterialEditText materialEditText5 = materialEditText3;
                SeekBar seekBar2 = seekBar;
                AtomicReference atomicReference2 = atomicReference;
                sd1 sd1Var2 = sd1Var;
                ExecutorService executorService2 = executorService;
                boolean z14 = z8;
                boolean z15 = z;
                long j3 = j2;
                int i11 = i2;
                MaterialProgressBar materialProgressBar2 = materialProgressBar;
                TextView textView5 = textView3;
                List list2 = list;
                TextView textView6 = textView4;
                View view5 = view2;
                View view6 = view3;
                CheckBox checkBox5 = checkBox4;
                MainActivity mainActivity = xd1.this.f16240;
                try {
                    if (mi1Var2.isShowing()) {
                        downloadInfo2.setUri(str15).setCookies(str16);
                        downloadInfo2.setAudioUri(str17);
                        downloadInfo2.setUserAgent(str18);
                        downloadInfo2.setContentEncoding(str19);
                        boolean isEmpty = TextUtils.isEmpty(str20);
                        MaterialEditText materialEditText6 = materialEditText;
                        if (!isEmpty) {
                            downloadInfo2.setReferer(str20);
                            materialEditText6.setTextProgrammatically(str20);
                        }
                        downloadInfo2.setUseReferer(i7).setLinkType(i8).setSpecialType(i9).setConversionNeeded(z9).setRuntime(d2).setM3u8(z10).setIdentifier(str21).setAdditionalHeaders(str22).setM3u8DecryptionKeyRequired(z11).setInitialUrl(str23).setAdditionalFields(str24);
                        downloadInfo2.setM3u8EncryptedStream(z12).setSplitFileType(z13).setTotalPartsCount(i10);
                        materialEditText4.setTextProgrammatically(str15);
                        MyAppCompatActivity.setVisibility(view4, downloadInfo2.isM3u8DecryptionKeyRequired() ? 0 : 8);
                        appCompatButton3.setVisibility(8);
                        appCompatButton4.setVisibility(8);
                        boolean z16 = d43.f4106.get();
                        String str25 = str4;
                        String str26 = str5;
                        LinearLayout linearLayout4 = linearLayout;
                        CheckBox checkBox6 = checkBox;
                        FileNameView fileNameView2 = fileNameView;
                        CheckBox checkBox7 = checkBox2;
                        CheckBox checkBox8 = checkBox3;
                        TextView textView7 = textView;
                        MaterialBetterSpinner materialBetterSpinner2 = materialBetterSpinner;
                        LinearLayout linearLayout5 = linearLayout2;
                        LinearLayout linearLayout6 = linearLayout3;
                        if (z16) {
                            if (!d43.m4749(str25)) {
                                str14 = str25;
                                if (!str25.toLowerCase(Locale.ROOT).endsWith(".torrent")) {
                                }
                                if (!downloadInfo2.isTorrent()) {
                                    Torrent torrent = new Torrent();
                                    torrent.setSequential(d43.m4567(mainActivity.getApplicationContext()).f11080);
                                    downloadInfo2.setDir(d43.m4505(mainActivity.getApplicationContext(), sb2.toString(), 8, false));
                                    materialEditText5.setTextProgrammatically(downloadInfo2.getDir());
                                    downloadInfo2.setTorrent(torrent);
                                    seekBar2.setProgress(d43.m4602(downloadInfo2.getUpLimit(), true));
                                    linearLayout4.setVisibility(0);
                                    checkBox6.setChecked(downloadInfo2.getTorrent().isSequential());
                                    checkBox6.setVisibility(0);
                                }
                                fileNameView2.setEnabled(false);
                                checkBox7.setVisibility(8);
                                checkBox8.setVisibility(8);
                                textView7.setVisibility(8);
                                materialBetterSpinner2.setVisibility(8);
                                linearLayout5.setVisibility(8);
                                linearLayout6.setVisibility(8);
                                if (atomicReference2.get() != null) {
                                    ((zi0) atomicReference2.get()).m10368();
                                }
                                zi0 zi0Var = new zi0(mainActivity, downloadInfo2.getUri(), downloadInfo2.getRefererAny(), downloadInfo2.getTorrent().getTorrentFile(), sd1Var2, downloadInfo2.isProxy());
                                atomicReference2.set(zi0Var);
                                try {
                                    executorService2.execute(zi0Var);
                                    return;
                                } catch (Throwable th) {
                                    if (mi1Var2.m7289()) {
                                        return;
                                    }
                                    d43.m4315(mainActivity.getApplicationContext(), th.getMessage(), 1);
                                    return;
                                }
                            }
                            str14 = str25;
                            if (!d43.m4749(str26)) {
                            }
                        } else {
                            str14 = str25;
                        }
                        linearLayout4.setVisibility(8);
                        checkBox6.setVisibility(8);
                        fileNameView2.setEnabled(true);
                        checkBox7.setVisibility(0);
                        checkBox8.setVisibility(0);
                        textView7.setVisibility(0);
                        materialBetterSpinner2.setVisibility(0);
                        linearLayout5.setVisibility(0);
                        linearLayout6.setVisibility(0);
                        materialEditText4.setEnabled(true);
                        materialEditText6.setEnabled(true);
                        downloadInfo2.resetDynamicData(true, z14);
                        downloadInfo2.setConnectOk(true);
                        downloadInfo2.setAcceptRanges(z15);
                        downloadInfo2.setLength(j3);
                        downloadInfo2.setResume(z15);
                        downloadInfo2.setContentType(str26);
                        downloadInfo2.setType(i11);
                        TextView textView8 = textView2;
                        if (z15) {
                            string = mainActivity.getString(com.turbr00t.idm.R.string.link_resume, "<font color='" + d43.m4481(mainActivity.getApplicationContext()) + "'>" + mainActivity.getString(com.turbr00t.idm.R.string.action_yes) + "</font>");
                        } else {
                            string = mainActivity.getString(com.turbr00t.idm.R.string.link_resume, "<font color='" + d43.m4482(mainActivity.getApplicationContext()) + "'>" + mainActivity.getString(com.turbr00t.idm.R.string.action_no) + "</font>");
                        }
                        textView8.setText(Html.fromHtml(string));
                        materialProgressBar2.setVisibility(8);
                        textView5.setText("");
                        textView5.setTag("");
                        textView5.setVisibility(8);
                        String fileNameWithExtension = fileNameView2.getFileNameWithExtension();
                        if (fileNameWithExtension.length() <= 0) {
                            fileNameView2.setFileName(str14);
                        } else {
                            String str27 = str14;
                            if (!fileNameWithExtension.contains(".") && str27.contains(".")) {
                                fileNameView2.setFileName(fileNameWithExtension.concat(str27.substring(str27.lastIndexOf(46))));
                            }
                        }
                        downloadInfo2.setName(d43.m4354(fileNameView2.getFileNameWithExtension()));
                        list2.clear();
                        ArrayList arrayList2 = arrayList;
                        if (arrayList2 != null) {
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                ThreadInfo threadInfo = (ThreadInfo) it.next();
                                threadInfo.m2644(downloadInfo2.getUUID());
                                List list3 = list2;
                                list3.add(threadInfo);
                                list2 = list3;
                            }
                        }
                        rz0.m9047(textView6, downloadInfo2.getLength(), downloadInfo2.getApproxLengthForM3u8(arrayList2), arrayList2 != null ? arrayList2.size() : 0, downloadInfo2.getRuntime());
                        ThreadInfo threadInfo2 = (arrayList2 == null || arrayList2.size() <= 0) ? null : (ThreadInfo) arrayList2.get(0);
                        int i12 = MainActivity.f17890;
                        mainActivity.m10795(view5, view6, downloadInfo2, threadInfo2);
                        mi1Var2.m7278(mainActivity.getString(com.turbr00t.idm.R.string.start));
                        mi1Var2.m7277(checkBox5.isChecked() ? null : mainActivity.getString(com.turbr00t.idm.R.string.add));
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // i.lu
    public final void onConnecting() {
        this.f16215.setConnecting(true);
        MainActivity mainActivity = this.f16240;
        String string = mainActivity.getString(com.turbr00t.idm.R.string.start);
        mi1 mi1Var = this.f16216;
        mi1Var.m7278(string);
        mi1Var.m7277(this.f16218.isChecked() ? null : mainActivity.getString(com.turbr00t.idm.R.string.add));
    }

    @Override // i.lu
    public final void onCreateFile(long j, long j2) {
    }

    @Override // i.lu
    public final void onM3u8Connected(List list, long j, final int i2, final String str, final int i3, final int i4) {
        this.f16215.setConnecting(false);
        this.f16217.set(false);
        final ArrayList arrayList = (ArrayList) list;
        final DownloadInfo downloadInfo = this.f16215;
        final String str2 = this.f16212;
        final CheckBox checkBox = this.f16213;
        final CheckBox checkBox2 = this.f16214;
        final CheckBox checkBox3 = this.f16235;
        final CheckBox checkBox4 = this.f16236;
        final CheckBox checkBox5 = this.f16230;
        final SeekBar seekBar = this.f16228;
        final mi1 mi1Var = this.f16216;
        this.f16240.runOnUiThread(new Runnable() { // from class: i.wd1
            @Override // java.lang.Runnable
            public final void run() {
                mi1 mi1Var2 = mi1Var;
                xd1 xd1Var = xd1.this;
                MainActivity mainActivity = xd1Var.f16240;
                DownloadInfo downloadInfo2 = downloadInfo;
                new fc1(mainActivity, arrayList, d43.m4429(downloadInfo2.getNameTitle(), str2), downloadInfo2.getUserAgent(), downloadInfo2.getReferer(), checkBox.isChecked(), checkBox2.isChecked(), checkBox3.isChecked(), checkBox4.isChecked(), checkBox5.isChecked(), seekBar.getProgress() + 1, i2, str, i3, i4, downloadInfo2.isSecureUri(), new ed1(xd1Var, 1)).m5346();
                try {
                    mi1Var2.dismiss();
                } catch (Throwable unused) {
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
