package i;

import acr.browser.lightning.view.FileNameView;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.SeekBar;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.ab2;
import idm.internet.download.manager.Downloader;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tb0 extends kr0 {
    public final /* synthetic */ CheckBox O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f13918;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final zi2 f13919;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public String f13920;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13921 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public DownloadInfo f13922;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f13923;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f13924;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13925;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13926;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13927;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f13928;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13929;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13930;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f13931;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13932;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f13933;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f13934;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ String f13935;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ String f13936;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13937;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13938;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f13939;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13940;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public String f13941;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f13942;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13943;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f13944;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f13945;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13946;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final /* synthetic */ li1 f13947;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13948;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final /* synthetic */ TextView f13949;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ List f13950;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb0(bc0 bc0Var, Activity activity, DownloadInfo downloadInfo, String str, MaterialBetterSpinner materialBetterSpinner, String str2, FileNameView fileNameView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText, MaterialEditText materialEditText2, SeekBar seekBar3, CheckBox checkBox6, MaterialEditText materialEditText3, MaterialEditText materialEditText4, List list, TextView textView, mi1 mi1Var, mi1 mi1Var2, CheckBox checkBox7, CheckBox checkBox8, CheckBox checkBox9) {
        super(activity, true, -1, activity.getString(R.string.working));
        this.f13947 = bc0Var;
        this.f13942 = downloadInfo;
        this.f13936 = str;
        this.f13934 = materialBetterSpinner;
        this.f13935 = str2;
        this.f13939 = fileNameView;
        this.f13940 = checkBox;
        this.f13937 = checkBox2;
        this.O = checkBox3;
        this.f13938 = checkBox4;
        this.f13930 = checkBox5;
        this.f13931 = seekBar;
        this.f13928 = seekBar2;
        this.f13929 = materialEditText;
        this.f13932 = materialEditText2;
        this.f13933 = seekBar3;
        this.f13926 = checkBox6;
        this.f13927 = materialEditText3;
        this.f13925 = materialEditText4;
        this.f13950 = list;
        this.f13949 = textView;
        this.f13944 = mi1Var;
        this.f13945 = mi1Var2;
        this.f13943 = checkBox7;
        this.f13948 = checkBox8;
        this.f13946 = checkBox9;
        this.f13924 = false;
        this.f13923 = false;
        this.f13918 = false;
        this.f13919 = new zi2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb0(ub0 ub0Var, Activity activity, DownloadInfo downloadInfo, String str, MaterialBetterSpinner materialBetterSpinner, String str2, FileNameView fileNameView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText, MaterialEditText materialEditText2, SeekBar seekBar3, CheckBox checkBox6, MaterialEditText materialEditText3, MaterialEditText materialEditText4, List list, TextView textView, mi1 mi1Var, mi1 mi1Var2, CheckBox checkBox7, CheckBox checkBox8, CheckBox checkBox9) {
        super(activity, true, -1, activity.getString(R.string.working));
        this.f13947 = ub0Var;
        this.f13942 = downloadInfo;
        this.f13936 = str;
        this.f13934 = materialBetterSpinner;
        this.f13935 = str2;
        this.f13939 = fileNameView;
        this.f13940 = checkBox;
        this.f13937 = checkBox2;
        this.O = checkBox3;
        this.f13938 = checkBox4;
        this.f13930 = checkBox5;
        this.f13931 = seekBar;
        this.f13928 = seekBar2;
        this.f13929 = materialEditText;
        this.f13932 = materialEditText2;
        this.f13933 = seekBar3;
        this.f13926 = checkBox6;
        this.f13927 = materialEditText3;
        this.f13925 = materialEditText4;
        this.f13950 = list;
        this.f13949 = textView;
        this.f13944 = mi1Var;
        this.f13945 = mi1Var2;
        this.f13943 = checkBox7;
        this.f13948 = checkBox8;
        this.f13946 = checkBox9;
        this.f13924 = false;
        this.f13923 = false;
        this.f13918 = false;
        this.f13919 = new zi2();
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f13921;
        li1 li1Var = this.f13947;
        List<ThreadInfo> list = this.f13950;
        zi2 zi2Var = this.f13919;
        String str = this.f13936;
        DownloadInfo downloadInfo = this.f13942;
        if (i2 != 0) {
            lx0 lx0Var = new lx0(str);
            lx0Var.m7027();
            if (lx0Var.m7005()) {
                if (!lx0Var.m7014()) {
                    throw new FileNotFoundException(((bc0) li1Var).f3147.getString(R.string.err_location_not_found));
                }
                if (downloadInfo.isTorrent() && d43.f4106.get()) {
                    mz m9257 = t80.m9252().m9257();
                    DownloadInfo m7709 = ((om2) m9257.f9939).m7709(downloadInfo.getTorrent().getHash());
                    this.f13922 = m7709;
                    if (m7709 != null) {
                        m7709.setWifiOnly(downloadInfo.isWifiOnly());
                        this.f13922.setRetry(downloadInfo.isRetry());
                        this.f13922.setMoveFile(downloadInfo.isMoveFile());
                        this.f13922.setProxy(downloadInfo.isProxy());
                        this.f13922.setDownLimit(downloadInfo.getDownLimitReal());
                        this.f13922.setUpLimit(downloadInfo.getUpLimitReal());
                        this.f13922.getTorrent().setSequential(downloadInfo.getTorrent().isSequential());
                    }
                } else {
                    t80 m9252 = t80.m9252();
                    this.f13924 = ((mz) m9252.f13863).m7448(downloadInfo.getUri());
                    this.f13923 = downloadInfo.fileExists(zi2Var, downloadInfo.getLength());
                    this.f13918 = d43.m4423(downloadInfo.getFile());
                }
                if (!TextUtils.isEmpty(this.f13920)) {
                    for (ThreadInfo threadInfo : list) {
                        threadInfo.f1797 = this.f13920;
                        threadInfo.f1795 = this.f13941;
                    }
                }
            }
            mw.m7326("permission denied");
        } else {
            lx0 lx0Var2 = new lx0(str);
            lx0Var2.m7027();
            if (lx0Var2.m7005()) {
                if (!lx0Var2.m7014()) {
                    throw new FileNotFoundException(((ub0) li1Var).f14548.getString(R.string.err_location_not_found));
                }
                if (downloadInfo.isTorrent() && d43.f4106.get()) {
                    mz m92572 = t80.m9252().m9257();
                    DownloadInfo m77092 = ((om2) m92572.f9939).m7709(downloadInfo.getTorrent().getHash());
                    this.f13922 = m77092;
                    if (m77092 != null) {
                        m77092.setWifiOnly(downloadInfo.isWifiOnly());
                        this.f13922.setRetry(downloadInfo.isRetry());
                        this.f13922.setMoveFile(downloadInfo.isMoveFile());
                        this.f13922.setProxy(downloadInfo.isProxy());
                        this.f13922.setDownLimit(downloadInfo.getDownLimitReal());
                        this.f13922.setUpLimit(downloadInfo.getUpLimitReal());
                        this.f13922.getTorrent().setSequential(downloadInfo.getTorrent().isSequential());
                    }
                } else {
                    t80 m92522 = t80.m9252();
                    this.f13924 = ((mz) m92522.f13863).m7448(downloadInfo.getUri());
                    this.f13923 = downloadInfo.fileExists(zi2Var, downloadInfo.getLength());
                    this.f13918 = d43.m4423(downloadInfo.getFile());
                }
                if (!TextUtils.isEmpty(this.f13920)) {
                    for (ThreadInfo threadInfo2 : list) {
                        threadInfo2.f1797 = this.f13920;
                        threadInfo2.f1795 = this.f13941;
                    }
                }
            }
            mw.m7326("permission denied");
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onError(Throwable th) {
        Downloader downloader;
        StringBuilder sb;
        StringBuilder sb2;
        String message;
        int i2 = this.f13921;
        TextView textView = this.f13949;
        Integer valueOf = Integer.valueOf(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay);
        li1 li1Var = this.f13947;
        int i3 = R.string.err_location_not_found;
        if (i2 != 0) {
            downloader = ((bc0) li1Var).f3147;
            super.onError(th);
            if (d43.m4749(th.getMessage())) {
                sb = new StringBuilder();
                sb.append(downloader.getString(R.string.title_error));
                sb.append(": ");
                i3 = R.string.some_error_occurred;
                message = downloader.getString(i3);
                sb.append(message);
                ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
            }
            String message2 = th.getMessage();
            Locale locale = Locale.ROOT;
            if (message2.toLowerCase(locale).contains("permission denied")) {
                sb2 = new StringBuilder();
                sb2.append(downloader.getString(R.string.title_error));
                sb2.append(": ");
                sb2.append(downloader.getString(R.string.err_permission_denied));
                sb2.append(" (");
                sb2.append(downloader.getString(R.string.tap_give_permission));
                sb2.append(")");
                textView.setText(sb2);
                textView.setTag(valueOf);
                textView.setVisibility(0);
                return;
            }
            if (th.getMessage().toLowerCase(locale).contains("read-only file system") || th.getMessage().toLowerCase(locale).contains("read only file system") || th.getMessage().toLowerCase(locale).contains("readonly file system")) {
                sb = new StringBuilder();
                sb.append(downloader.getString(R.string.title_error));
                sb.append(": ");
                i3 = R.string.err_read_only;
                message = downloader.getString(i3);
                sb.append(message);
                ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
            }
            if (th instanceof FileNotFoundException) {
                sb = new StringBuilder();
                sb.append(downloader.getString(R.string.title_error));
                sb.append(": ");
                message = downloader.getString(i3);
                sb.append(message);
                ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
            }
            sb = new StringBuilder();
            sb.append(downloader.getString(R.string.title_error));
            sb.append(": ");
            message = th.getMessage();
            sb.append(message);
            ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
        }
        downloader = ((ub0) li1Var).f14548;
        super.onError(th);
        if (d43.m4749(th.getMessage())) {
            sb = new StringBuilder();
            sb.append(downloader.getString(R.string.title_error));
            sb.append(": ");
            i3 = R.string.some_error_occurred;
            message = downloader.getString(i3);
            sb.append(message);
            ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
        }
        String message3 = th.getMessage();
        Locale locale2 = Locale.ROOT;
        if (message3.toLowerCase(locale2).contains("permission denied")) {
            sb2 = new StringBuilder();
            sb2.append(downloader.getString(R.string.title_error));
            sb2.append(": ");
            sb2.append(downloader.getString(R.string.err_permission_denied));
            sb2.append(" (");
            sb2.append(downloader.getString(R.string.tap_give_permission));
            sb2.append(")");
            textView.setText(sb2);
            textView.setTag(valueOf);
            textView.setVisibility(0);
            return;
        }
        if (th.getMessage().toLowerCase(locale2).contains("read-only file system") || th.getMessage().toLowerCase(locale2).contains("read only file system") || th.getMessage().toLowerCase(locale2).contains("readonly file system")) {
            sb = new StringBuilder();
            sb.append(downloader.getString(R.string.title_error));
            sb.append(": ");
            i3 = R.string.err_read_only;
            message = downloader.getString(i3);
            sb.append(message);
            ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
        }
        if (th instanceof FileNotFoundException) {
            sb = new StringBuilder();
            sb.append(downloader.getString(R.string.title_error));
            sb.append(": ");
            message = downloader.getString(i3);
            sb.append(message);
            ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
        }
        sb = new StringBuilder();
        sb.append(downloader.getString(R.string.title_error));
        sb.append(": ");
        message = th.getMessage();
        sb.append(message);
        ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r36) {
        Object obj;
        xg0 ob0Var;
        ei1 positiveText;
        li1 rb0Var;
        nb0 nb0Var;
        String[] strArr;
        ?? r4;
        int i2;
        ei1 onNegative;
        t80 t80Var;
        xd xdVar;
        ei1 onPositive;
        m1 m1Var;
        ei1 onPositive2;
        String[] strArr2;
        int i3 = this.f13921;
        li1 li1Var = this.f13947;
        zi2 zi2Var = this.f13919;
        int i4 = 0;
        int i5 = 1;
        if (i3 != 0) {
            Downloader downloader = ((bc0) li1Var).f3147;
            super.onPostExecute(r36);
            DownloadInfo downloadInfo = this.f13922;
            mi1 mi1Var = this.f13945;
            mi1 mi1Var2 = this.f13944;
            List list = this.f13950;
            DownloadInfo downloadInfo2 = this.f13942;
            if (downloadInfo != null) {
                xdVar = new xd((kr0) this, downloadInfo2, list, mi1Var2, 13);
                if (!d43.m4567(downloader.getApplicationContext()).f11128) {
                    onPositive = new ei1(downloader).cancelable(false).title(downloader.getString(R.string.torrent_exists)).content(downloader.getString(R.string.q_add_trackers)).positiveText(downloader.getString(R.string.action_yes)).negativeText(downloader.getString(R.string.action_no)).onPositive(new z80(xdVar, 5));
                    m1Var = new m1(this, downloadInfo2, mi1Var, 18);
                    onPositive2 = onPositive.onNegative(m1Var);
                }
                xdVar.run();
                return;
            }
            if (downloadInfo2.isTorrent() && d43.f4106.get()) {
                ob0Var = new xb0(this, downloader, i5);
            } else {
                boolean z = this.f13924;
                CheckBox checkBox = this.f13948;
                if (z) {
                    idm.internet.download.manager.a.m10893(mi1Var2, true, downloadInfo2, list, this.f13918, this.f13943.isChecked() && checkBox.isChecked(), this.f13946.isChecked(), true, true, null, false, false);
                    return;
                }
                if (this.f13923) {
                    obj = null;
                    nb0Var = new nb0(this, downloadInfo2, this.f13943, checkBox, this.f13946, list, mi1Var, 1);
                    if (zi2Var == null || !zi2Var.m10369(null, downloadInfo2.getLength())) {
                        if (!d43.m4567(downloader.getApplicationContext()).f11049) {
                            strArr2 = new String[]{downloader.getString(R.string.add_numbered_file), downloader.getString(R.string.overwrite_file), downloader.getString(R.string.overwrite_file_remove_download), downloader.getString(R.string.action_cancel)};
                        }
                        nb0Var.mo1159(obj);
                        return;
                    }
                    strArr2 = new String[]{downloader.getString(R.string.add_numbered_file), downloader.getString(R.string.overwrite_file), downloader.getString(R.string.overwrite_file_remove_download), downloader.getString(R.string.update_existing_link), downloader.getString(R.string.action_cancel)};
                    String[] strArr3 = strArr2;
                    onNegative = new ei1(downloader).canceledOnTouchOutside(false).title(downloader.getString(R.string.file_exists)).content(TextUtils.concat(downloader.getString(R.string.file_name), ": ", d43.m4327(zi2Var.f17335))).items(strArr3).itemsCallbackSingleChoice(0, new hq(12)).positiveText(downloader.getString(R.string.action_ok)).negativeText(downloader.getString(R.string.action_rename)).onNegative(new zb0(this, i4));
                    t80Var = new t80(this, nb0Var, strArr3, 10, false);
                    onPositive2 = onNegative.onPositive(t80Var);
                } else if (zi2Var == null || !zi2Var.m10369(null, downloadInfo2.getLength())) {
                    ob0Var = new xb0(this, downloader, 0);
                } else {
                    positiveText = new ei1(downloader).canceledOnTouchOutside(false).title(downloader.getString(R.string.file_exists)).content(TextUtils.concat(downloader.getString(R.string.file_name), ": ", d43.m4327(zi2Var.f17335))).items(downloader.getString(R.string.new_download), downloader.getString(R.string.update_existing_link), downloader.getString(R.string.action_cancel)).itemsCallbackSingleChoice(0, new hq(13)).positiveText(downloader.getString(R.string.action_ok));
                    rb0Var = new zb0(this, i5);
                    onPositive2 = positiveText.onPositive(rb0Var);
                }
            }
            ob0Var.execute();
            return;
        }
        obj = null;
        Downloader downloader2 = ((ub0) li1Var).f14548;
        super.onPostExecute(r36);
        DownloadInfo downloadInfo3 = this.f13922;
        mi1 mi1Var3 = this.f13945;
        mi1 mi1Var4 = this.f13944;
        List list2 = this.f13950;
        DownloadInfo downloadInfo4 = this.f13942;
        if (downloadInfo3 != null) {
            xdVar = new xd((kr0) this, downloadInfo4, list2, mi1Var4, 12);
            if (!d43.m4567(downloader2.getApplicationContext()).f11128) {
                onPositive = new ei1(downloader2).cancelable(false).title(downloader2.getString(R.string.torrent_exists)).content(downloader2.getString(R.string.q_add_trackers)).positiveText(downloader2.getString(R.string.action_yes)).negativeText(downloader2.getString(R.string.action_no)).onPositive(new z80(xdVar, 4));
                m1Var = new m1(this, downloadInfo4, mi1Var3, 17);
                onPositive2 = onPositive.onNegative(m1Var);
            }
            xdVar.run();
            return;
        }
        if (downloadInfo4.isTorrent() && d43.f4106.get()) {
            ob0Var = new ob0(this, downloader2, 0);
        } else {
            boolean z2 = this.f13924;
            CheckBox checkBox2 = this.f13948;
            if (z2) {
                idm.internet.download.manager.a.m10893(mi1Var4, true, downloadInfo4, list2, this.f13918, this.f13943.isChecked() && checkBox2.isChecked(), this.f13946.isChecked(), false, true, null, false, false);
                return;
            }
            if (this.f13923) {
                nb0Var = new nb0(this, downloadInfo4, this.f13943, checkBox2, this.f13946, list2, mi1Var3, 0);
                if (zi2Var == null || !zi2Var.m10369(null, downloadInfo4.getLength())) {
                    if (!d43.m4567(downloader2.getApplicationContext()).f11049) {
                        r4 = 0;
                        i2 = 3;
                        strArr = new String[]{downloader2.getString(R.string.add_numbered_file), downloader2.getString(R.string.overwrite_file), downloader2.getString(R.string.overwrite_file_remove_download), downloader2.getString(R.string.action_cancel)};
                    }
                    nb0Var.mo1159(obj);
                    return;
                }
                strArr = new String[]{downloader2.getString(R.string.add_numbered_file), downloader2.getString(R.string.overwrite_file), downloader2.getString(R.string.overwrite_file_remove_download), downloader2.getString(R.string.update_existing_link), downloader2.getString(R.string.action_cancel)};
                r4 = 0;
                i2 = 3;
                String[] strArr4 = strArr;
                ei1 title = new ei1(downloader2).canceledOnTouchOutside(r4).title(downloader2.getString(R.string.file_exists));
                CharSequence[] charSequenceArr = new CharSequence[i2];
                charSequenceArr[r4] = downloader2.getString(R.string.file_name);
                CharSequence m4327 = d43.m4327(zi2Var.f17335);
                charSequenceArr[1] = ": ";
                charSequenceArr[2] = m4327;
                onNegative = title.content(TextUtils.concat(charSequenceArr)).items(strArr4).itemsCallbackSingleChoice(r4, new hq(10)).positiveText(downloader2.getString(R.string.action_ok)).negativeText(downloader2.getString(R.string.action_rename)).onNegative(new rb0(this, r4));
                t80Var = new t80(this, nb0Var, strArr4, 9, false);
                onPositive2 = onNegative.onPositive(t80Var);
            } else if (zi2Var == null || !zi2Var.m10369(null, downloadInfo4.getLength())) {
                ob0Var = new ob0(this, downloader2, 1);
            } else {
                positiveText = new ei1(downloader2).canceledOnTouchOutside(false).title(downloader2.getString(R.string.file_exists)).content(TextUtils.concat(downloader2.getString(R.string.file_name), ": ", d43.m4327(zi2Var.f17335))).items(downloader2.getString(R.string.new_download), downloader2.getString(R.string.update_existing_link), downloader2.getString(R.string.action_cancel)).itemsCallbackSingleChoice(0, new hq(11)).positiveText(downloader2.getString(R.string.action_ok));
                rb0Var = new rb0(this, 1);
                onPositive2 = positiveText.onPositive(rb0Var);
            }
        }
        ob0Var.execute();
        return;
        onPositive2.show();
    }

    @Override // i.xg0
    public final void onPreExecute() {
        int i2 = this.f13921;
        MaterialEditText materialEditText = this.f13925;
        MaterialEditText materialEditText2 = this.f13927;
        CheckBox checkBox = this.f13926;
        SeekBar seekBar = this.f13933;
        MaterialEditText materialEditText3 = this.f13932;
        MaterialEditText materialEditText4 = this.f13929;
        SeekBar seekBar2 = this.f13928;
        SeekBar seekBar3 = this.f13931;
        CheckBox checkBox2 = this.f13930;
        CheckBox checkBox3 = this.f13938;
        CheckBox checkBox4 = this.O;
        CheckBox checkBox5 = this.f13937;
        CheckBox checkBox6 = this.f13940;
        FileNameView fileNameView = this.f13939;
        String str = this.f13935;
        MaterialBetterSpinner materialBetterSpinner = this.f13934;
        String str2 = this.f13936;
        DownloadInfo downloadInfo = this.f13942;
        super.onPreExecute();
        downloadInfo.setDir(str2);
        downloadInfo.setType(d43.m4499(7, materialBetterSpinner.getTag()));
        downloadInfo.setUri(str);
        downloadInfo.setName(d43.m4354(fileNameView.getFileNameWithExtension()));
        downloadInfo.setWifiOnly(checkBox6.isChecked());
        downloadInfo.setRetry(checkBox5.isChecked());
        downloadInfo.setAdvanceDownloadMethod(checkBox4.isChecked());
        downloadInfo.setMoveFile(checkBox3.m2625());
        downloadInfo.setProxy(checkBox2.isChecked());
        downloadInfo.setThreadnum(seekBar3.getProgress() + 1, true);
        downloadInfo.setDownLimit(d43.m4617(seekBar2.getProgress(), false));
        downloadInfo.setCredentials(vs1.m9734(materialEditText4), materialEditText3.getText().toString().trim());
        boolean isTorrent = downloadInfo.isTorrent();
        if (i2 != 0) {
            if (isTorrent && d43.f4106.get()) {
                downloadInfo.setUpLimit(d43.m4617(seekBar.getProgress(), true));
                downloadInfo.getTorrent().setSequential(checkBox.isChecked());
            }
            if (!downloadInfo.isM3u8DecryptionKeyRequired()) {
                return;
            }
        } else {
            if (isTorrent && d43.f4106.get()) {
                downloadInfo.setUpLimit(d43.m4617(seekBar.getProgress(), true));
                downloadInfo.getTorrent().setSequential(checkBox.isChecked());
            }
            if (!downloadInfo.isM3u8DecryptionKeyRequired()) {
                return;
            }
        }
        this.f13920 = vs1.m9734(materialEditText2);
        this.f13941 = vs1.m9734(materialEditText);
    }
}
