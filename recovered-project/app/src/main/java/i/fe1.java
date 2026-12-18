package i;

import acr.browser.lightning.view.FileNameView;
import acr.browser.lightning.view.IDMDownloadListener;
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
import idm.internet.download.manager.MainActivity;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fe1 extends kr0 {
    public final /* synthetic */ CheckBox O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f5539;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final zi2 f5540;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public String f5541;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5542 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public DownloadInfo f5543;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f5544;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f5545;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f5546;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f5547;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f5548;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f5549;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f5550;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f5551;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f5552;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f5553;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f5554;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f5555;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ String f5556;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ String f5557;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f5558;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f5559;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f5560;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f5561;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public String f5562;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f5563;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f5564;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f5565;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f5566;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final /* synthetic */ boolean f5567;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final /* synthetic */ li1 f5568;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f5569;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final /* synthetic */ TextView f5570;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final /* synthetic */ boolean f5571;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f5572;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f5573;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f5574;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final /* synthetic */ List f5575;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ boolean f5576;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe1(ge1 ge1Var, Activity activity, DownloadInfo downloadInfo, String str, MaterialBetterSpinner materialBetterSpinner, String str2, FileNameView fileNameView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText, MaterialEditText materialEditText2, SeekBar seekBar3, CheckBox checkBox6, MaterialEditText materialEditText3, MaterialEditText materialEditText4, boolean z, List list, TextView textView, boolean z2, CheckBox checkBox7, mi1 mi1Var, mi1 mi1Var2, CheckBox checkBox8, AtomicBoolean atomicBoolean, CheckBox checkBox9, CheckBox checkBox10, boolean z3) {
        super(activity, true, -1, activity.getString(R.string.working));
        this.f5568 = ge1Var;
        this.f5563 = downloadInfo;
        this.f5557 = str;
        this.f5555 = materialBetterSpinner;
        this.f5556 = str2;
        this.f5560 = fileNameView;
        this.f5561 = checkBox;
        this.f5558 = checkBox2;
        this.O = checkBox3;
        this.f5559 = checkBox4;
        this.f5551 = checkBox5;
        this.f5552 = seekBar;
        this.f5549 = seekBar2;
        this.f5550 = materialEditText;
        this.f5553 = materialEditText2;
        this.f5554 = seekBar3;
        this.f5547 = checkBox6;
        this.f5548 = materialEditText3;
        this.f5546 = materialEditText4;
        this.f5576 = z;
        this.f5575 = list;
        this.f5570 = textView;
        this.f5571 = z2;
        this.f5569 = checkBox7;
        this.f5574 = mi1Var;
        this.f5572 = mi1Var2;
        this.f5573 = checkBox8;
        this.f5566 = atomicBoolean;
        this.f5564 = checkBox9;
        this.f5565 = checkBox10;
        this.f5567 = z3;
        this.f5545 = false;
        this.f5544 = false;
        this.f5539 = false;
        this.f5540 = new zi2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe1(je1 je1Var, Activity activity, DownloadInfo downloadInfo, String str, MaterialBetterSpinner materialBetterSpinner, String str2, FileNameView fileNameView, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText, MaterialEditText materialEditText2, SeekBar seekBar3, CheckBox checkBox6, MaterialEditText materialEditText3, MaterialEditText materialEditText4, boolean z, List list, TextView textView, boolean z2, CheckBox checkBox7, mi1 mi1Var, mi1 mi1Var2, CheckBox checkBox8, AtomicBoolean atomicBoolean, CheckBox checkBox9, CheckBox checkBox10, boolean z3) {
        super(activity, true, -1, activity.getString(R.string.working));
        this.f5568 = je1Var;
        this.f5563 = downloadInfo;
        this.f5557 = str;
        this.f5555 = materialBetterSpinner;
        this.f5556 = str2;
        this.f5560 = fileNameView;
        this.f5561 = checkBox;
        this.f5558 = checkBox2;
        this.O = checkBox3;
        this.f5559 = checkBox4;
        this.f5551 = checkBox5;
        this.f5552 = seekBar;
        this.f5549 = seekBar2;
        this.f5550 = materialEditText;
        this.f5553 = materialEditText2;
        this.f5554 = seekBar3;
        this.f5547 = checkBox6;
        this.f5548 = materialEditText3;
        this.f5546 = materialEditText4;
        this.f5576 = z;
        this.f5575 = list;
        this.f5570 = textView;
        this.f5571 = z2;
        this.f5569 = checkBox7;
        this.f5574 = mi1Var;
        this.f5572 = mi1Var2;
        this.f5573 = checkBox8;
        this.f5566 = atomicBoolean;
        this.f5564 = checkBox9;
        this.f5565 = checkBox10;
        this.f5567 = z3;
        this.f5545 = false;
        this.f5544 = false;
        this.f5539 = false;
        this.f5540 = new zi2();
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f5542;
        li1 li1Var = this.f5568;
        List<ThreadInfo> list = this.f5575;
        zi2 zi2Var = this.f5540;
        boolean z = this.f5576;
        String str = this.f5557;
        DownloadInfo downloadInfo = this.f5563;
        boolean z2 = false;
        if (i2 != 0) {
            lx0 lx0Var = new lx0(str);
            lx0Var.m7027();
            if (lx0Var.m7005()) {
                if (!lx0Var.m7014()) {
                    throw new FileNotFoundException(((je1) li1Var).f7775.getString(R.string.err_location_not_found));
                }
                if (downloadInfo.isTorrent() && d43.f4106.get()) {
                    DownloadInfo m7709 = ((om2) t80.m9252().m9257().f9939).m7709(downloadInfo.getTorrent().getHash());
                    this.f5543 = m7709;
                    if (m7709 != null) {
                        m7709.setWifiOnly(downloadInfo.isWifiOnly());
                        this.f5543.setRetry(downloadInfo.isRetry());
                        this.f5543.setMoveFile(downloadInfo.isMoveFile());
                        this.f5543.setProxy(downloadInfo.isProxy());
                        this.f5543.setDownLimit(downloadInfo.getDownLimitReal());
                        this.f5543.setUpLimit(downloadInfo.getUpLimitReal());
                        this.f5543.getTorrent().setSequential(downloadInfo.getTorrent().isSequential());
                    }
                } else {
                    if (!z) {
                        if (((mz) t80.m9252().f13863).m7448(downloadInfo.getUri())) {
                            z2 = true;
                        }
                    }
                    this.f5545 = z2;
                    this.f5544 = downloadInfo.fileExists(zi2Var, downloadInfo.getLength());
                    this.f5539 = d43.m4423(downloadInfo.getFile());
                }
                if (!TextUtils.isEmpty(this.f5541)) {
                    for (ThreadInfo threadInfo : list) {
                        threadInfo.f1797 = this.f5541;
                        threadInfo.f1795 = this.f5562;
                    }
                }
            }
            mw.m7326("permission denied");
        } else {
            lx0 lx0Var2 = new lx0(str);
            lx0Var2.m7027();
            if (lx0Var2.m7005()) {
                if (!lx0Var2.m7014()) {
                    throw new FileNotFoundException(((ge1) li1Var).f6144.getString(R.string.err_location_not_found));
                }
                if (downloadInfo.isTorrent() && d43.f4106.get()) {
                    DownloadInfo m77092 = ((om2) t80.m9252().m9257().f9939).m7709(downloadInfo.getTorrent().getHash());
                    this.f5543 = m77092;
                    if (m77092 != null) {
                        m77092.setWifiOnly(downloadInfo.isWifiOnly());
                        this.f5543.setRetry(downloadInfo.isRetry());
                        this.f5543.setMoveFile(downloadInfo.isMoveFile());
                        this.f5543.setProxy(downloadInfo.isProxy());
                        this.f5543.setDownLimit(downloadInfo.getDownLimitReal());
                        this.f5543.setUpLimit(downloadInfo.getUpLimitReal());
                        this.f5543.getTorrent().setSequential(downloadInfo.getTorrent().isSequential());
                    }
                } else {
                    if (!z) {
                        if (((mz) t80.m9252().f13863).m7448(downloadInfo.getUri())) {
                            z2 = true;
                        }
                    }
                    this.f5545 = z2;
                    this.f5544 = downloadInfo.fileExists(zi2Var, downloadInfo.getLength());
                    this.f5539 = d43.m4423(downloadInfo.getFile());
                }
                if (!TextUtils.isEmpty(this.f5541)) {
                    for (ThreadInfo threadInfo2 : list) {
                        threadInfo2.f1797 = this.f5541;
                        threadInfo2.f1795 = this.f5562;
                    }
                }
            }
            mw.m7326("permission denied");
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onError(Throwable th) {
        MainActivity mainActivity;
        StringBuilder sb;
        StringBuilder sb2;
        String message;
        int i2 = this.f5542;
        TextView textView = this.f5570;
        Integer valueOf = Integer.valueOf(me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay);
        li1 li1Var = this.f5568;
        int i3 = R.string.err_location_not_found;
        if (i2 != 0) {
            mainActivity = ((je1) li1Var).f7775;
            super.onError(th);
            if (d43.m4749(th.getMessage())) {
                sb = new StringBuilder();
                sb.append(mainActivity.getString(R.string.title_error));
                sb.append(": ");
                i3 = R.string.some_error_occurred;
                message = mainActivity.getString(i3);
                sb.append(message);
                ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
            }
            String message2 = th.getMessage();
            Locale locale = Locale.ROOT;
            if (message2.toLowerCase(locale).contains("permission denied")) {
                sb2 = new StringBuilder();
                sb2.append(mainActivity.getString(R.string.title_error));
                sb2.append(": ");
                sb2.append(mainActivity.getString(R.string.err_permission_denied));
                sb2.append(" (");
                sb2.append(mainActivity.getString(R.string.tap_give_permission));
                sb2.append(")");
                textView.setText(sb2);
                textView.setTag(valueOf);
                textView.setVisibility(0);
                return;
            }
            if (th.getMessage().toLowerCase(locale).contains("read-only file system") || th.getMessage().toLowerCase(locale).contains("read only file system") || th.getMessage().toLowerCase(locale).contains("readonly file system")) {
                sb = new StringBuilder();
                sb.append(mainActivity.getString(R.string.title_error));
                sb.append(": ");
                i3 = R.string.err_read_only;
                message = mainActivity.getString(i3);
                sb.append(message);
                ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
            }
            if (th instanceof FileNotFoundException) {
                sb = new StringBuilder();
                sb.append(mainActivity.getString(R.string.title_error));
                sb.append(": ");
                message = mainActivity.getString(i3);
                sb.append(message);
                ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
            }
            sb = new StringBuilder();
            sb.append(mainActivity.getString(R.string.title_error));
            sb.append(": ");
            message = th.getMessage();
            sb.append(message);
            ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
        }
        mainActivity = ((ge1) li1Var).f6144;
        super.onError(th);
        if (d43.m4749(th.getMessage())) {
            sb = new StringBuilder();
            sb.append(mainActivity.getString(R.string.title_error));
            sb.append(": ");
            i3 = R.string.some_error_occurred;
            message = mainActivity.getString(i3);
            sb.append(message);
            ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
        }
        String message3 = th.getMessage();
        Locale locale2 = Locale.ROOT;
        if (message3.toLowerCase(locale2).contains("permission denied")) {
            sb2 = new StringBuilder();
            sb2.append(mainActivity.getString(R.string.title_error));
            sb2.append(": ");
            sb2.append(mainActivity.getString(R.string.err_permission_denied));
            sb2.append(" (");
            sb2.append(mainActivity.getString(R.string.tap_give_permission));
            sb2.append(")");
            textView.setText(sb2);
            textView.setTag(valueOf);
            textView.setVisibility(0);
            return;
        }
        if (th.getMessage().toLowerCase(locale2).contains("read-only file system") || th.getMessage().toLowerCase(locale2).contains("read only file system") || th.getMessage().toLowerCase(locale2).contains("readonly file system")) {
            sb = new StringBuilder();
            sb.append(mainActivity.getString(R.string.title_error));
            sb.append(": ");
            i3 = R.string.err_read_only;
            message = mainActivity.getString(i3);
            sb.append(message);
            ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
        }
        if (th instanceof FileNotFoundException) {
            sb = new StringBuilder();
            sb.append(mainActivity.getString(R.string.title_error));
            sb.append(": ");
            message = mainActivity.getString(i3);
            sb.append(message);
            ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
        }
        sb = new StringBuilder();
        sb.append(mainActivity.getString(R.string.title_error));
        sb.append(": ");
        message = th.getMessage();
        sb.append(message);
        ab2.AnonymousClass0.m(textView, sb.toString(), "", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v25 */
    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r37) {
        xg0 ce1Var;
        ei1 onPositive;
        final ae1 ae1Var;
        String[] strArr;
        ?? r4;
        int i2;
        ei1 onNegative;
        li1 li1Var;
        xd xdVar;
        String[] strArr2;
        int i3 = this.f5542;
        CheckBox checkBox = this.f5569;
        boolean z = this.f5571;
        li1 li1Var2 = this.f5568;
        zi2 zi2Var = this.f5540;
        int i4 = 1;
        int i5 = 3;
        int i6 = 0;
        if (i3 == 0) {
            MainActivity mainActivity = ((ge1) li1Var2).f6144;
            super.onPostExecute(r37);
            DownloadInfo downloadInfo = this.f5563;
            if (z) {
                IDMDownloadListener.applySystemDownloadManagerSelection(downloadInfo, checkBox.isChecked());
            }
            DownloadInfo downloadInfo2 = this.f5543;
            mi1 mi1Var = this.f5574;
            final mi1 mi1Var2 = this.f5572;
            final List list = this.f5575;
            if (downloadInfo2 != null) {
                xdVar = new xd((kr0) this, downloadInfo, list, mi1Var, 20);
                if (!d43.m4567(mainActivity.getApplicationContext()).f11128) {
                    onPositive = new ei1(mainActivity).cancelable(false).title(mainActivity.getString(R.string.torrent_exists)).content(mainActivity.getString(R.string.q_add_trackers)).positiveText(mainActivity.getString(R.string.action_yes)).negativeText(mainActivity.getString(R.string.action_no)).onPositive(new z80(xdVar, 28)).onNegative(new a40(mi1Var2, 2));
                }
                xdVar.run();
                return;
            }
            if (downloadInfo.isTorrent() && d43.f4106.get()) {
                ce1Var = new ce1(this, mainActivity, 0);
            } else {
                if (this.f5545) {
                    idm.internet.download.manager.a.m10893(mi1Var, true, this.f5563, list, this.f5539, this.f5573.isChecked() && this.f5565.isChecked(), this.f5564.isChecked(), false, false, null, false, false);
                    return;
                }
                if (this.f5544) {
                    DownloadInfo downloadInfo3 = this.f5563;
                    boolean z2 = this.f5567;
                    CheckBox checkBox2 = this.f5573;
                    final AtomicBoolean atomicBoolean = this.f5566;
                    ae1Var = new ae1(this, downloadInfo3, z2, checkBox2, atomicBoolean, this.f5564, list, mi1Var2, 0);
                    if (z2 || zi2Var == null || !zi2Var.m10369(null, downloadInfo3.getLength())) {
                        if (!d43.m4567(mainActivity.getApplicationContext()).f11049) {
                            r4 = 0;
                            i2 = 3;
                            strArr = new String[]{mainActivity.getString(R.string.add_numbered_file), mainActivity.getString(R.string.overwrite_file), mainActivity.getString(R.string.overwrite_file_remove_download), mainActivity.getString(R.string.action_cancel)};
                        }
                        ae1Var.mo1159(null);
                        return;
                    }
                    strArr = new String[]{mainActivity.getString(R.string.add_numbered_file), mainActivity.getString(R.string.overwrite_file), mainActivity.getString(R.string.overwrite_file_remove_download), mainActivity.getString(R.string.update_existing_link), mainActivity.getString(R.string.action_cancel)};
                    r4 = 0;
                    i2 = 3;
                    ei1 title = new ei1(mainActivity).canceledOnTouchOutside(r4).title(mainActivity.getString(R.string.file_exists));
                    CharSequence[] charSequenceArr = new CharSequence[i2];
                    charSequenceArr[r4] = mainActivity.getString(R.string.file_name);
                    CharSequence m4327 = d43.m4327(zi2Var.f17335);
                    charSequenceArr[1] = ": ";
                    charSequenceArr[2] = m4327;
                    onNegative = title.content(TextUtils.concat(charSequenceArr)).items(strArr).itemsCallbackSingleChoice(r4, new jw0(16)).positiveText(mainActivity.getString(R.string.action_ok)).negativeText(mainActivity.getString(R.string.action_rename)).onNegative(new y40(this.f5560, 1));
                    final String[] strArr3 = strArr;
                    final DownloadInfo downloadInfo4 = this.f5563;
                    final boolean z3 = this.f5567;
                    final CheckBox checkBox3 = this.f5573;
                    final CheckBox checkBox4 = this.f5564;
                    li1Var = new li1() { // from class: i.be1
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var3, m30 m30Var) {
                            xg0 de1Var;
                            fe1 fe1Var = fe1.this;
                            MainActivity mainActivity2 = ((ge1) fe1Var.f5568).f6144;
                            if (mi1Var3.m7286() == 0) {
                                ae1Var.mo1159(mi1Var3);
                                return;
                            }
                            int m7286 = mi1Var3.m7286();
                            DownloadInfo downloadInfo5 = downloadInfo4;
                            List list2 = list;
                            mi1 mi1Var4 = mi1Var2;
                            if (m7286 == 1 || mi1Var3.m7286() == 2) {
                                de1Var = new de1(fe1Var, mainActivity2, downloadInfo5, z3, mi1Var3, checkBox3, atomicBoolean, checkBox4, list2, mi1Var4);
                            } else {
                                if (strArr3.length <= 4 || mi1Var3.m7286() != 3) {
                                    mi1Var3.dismiss();
                                    mi1Var4.dismiss();
                                    return;
                                }
                                de1Var = new ec0(fe1Var, mainActivity2, downloadInfo5, list2, mi1Var3, mi1Var4, 1);
                            }
                            de1Var.execute();
                        }
                    };
                    onPositive = onNegative.onPositive(li1Var);
                } else if (this.f5567 || zi2Var == null || !zi2Var.m10369(null, downloadInfo.getLength())) {
                    ce1Var = new ce1(this, mainActivity, 1);
                } else {
                    onPositive = new ei1(mainActivity).canceledOnTouchOutside(false).title(mainActivity.getString(R.string.file_exists)).content(TextUtils.concat(mainActivity.getString(R.string.file_name), ": ", d43.m4327(zi2Var.f17335))).items(mainActivity.getString(R.string.new_download), mainActivity.getString(R.string.update_existing_link), mainActivity.getString(R.string.action_cancel)).itemsCallbackSingleChoice(0, new bu0(12, (byte) 0)).positiveText(mainActivity.getString(R.string.action_ok)).onPositive(new ed1(this, 2));
                }
            }
            ce1Var.execute();
            return;
        }
        MainActivity mainActivity2 = ((je1) li1Var2).f7775;
        super.onPostExecute(r37);
        DownloadInfo downloadInfo5 = this.f5563;
        if (z) {
            IDMDownloadListener.applySystemDownloadManagerSelection(downloadInfo5, checkBox.isChecked());
        }
        DownloadInfo downloadInfo6 = this.f5543;
        mi1 mi1Var3 = this.f5574;
        mi1 mi1Var4 = this.f5572;
        List list2 = this.f5575;
        if (downloadInfo6 != null) {
            xdVar = new xd((kr0) this, downloadInfo5, list2, mi1Var3, 21);
            if (!d43.m4567(mainActivity2.getApplicationContext()).f11128) {
                onPositive = new ei1(mainActivity2).cancelable(false).title(mainActivity2.getString(R.string.torrent_exists)).content(mainActivity2.getString(R.string.q_add_trackers)).positiveText(mainActivity2.getString(R.string.action_yes)).negativeText(mainActivity2.getString(R.string.action_no)).onPositive(new z80(xdVar, 29)).onNegative(new ma1(this, downloadInfo5, mi1Var4, i5));
            }
            xdVar.run();
            return;
        }
        if (downloadInfo5.isTorrent() && d43.f4106.get()) {
            new he1(this, mainActivity2, i6).execute();
            return;
        }
        if (this.f5545) {
            idm.internet.download.manager.a.m10893(mi1Var3, true, this.f5563, list2, this.f5539, this.f5573.isChecked() && this.f5565.isChecked(), this.f5564.isChecked(), true, false, null, false, false);
            return;
        }
        boolean z4 = this.f5544;
        AtomicBoolean atomicBoolean2 = this.f5566;
        if (z4) {
            DownloadInfo downloadInfo7 = this.f5563;
            boolean z5 = this.f5567;
            ae1Var = new ae1(this, downloadInfo7, z5, this.f5573, atomicBoolean2, this.f5564, list2, mi1Var4, 1);
            if (z5 || zi2Var == null || !zi2Var.m10369(null, downloadInfo7.getLength())) {
                if (!d43.m4567(mainActivity2.getApplicationContext()).f11049) {
                    strArr2 = new String[]{mainActivity2.getString(R.string.add_numbered_file), mainActivity2.getString(R.string.overwrite_file), mainActivity2.getString(R.string.overwrite_file_remove_download), mainActivity2.getString(R.string.action_cancel)};
                }
                ae1Var.mo1159(null);
                return;
            }
            strArr2 = new String[]{mainActivity2.getString(R.string.add_numbered_file), mainActivity2.getString(R.string.overwrite_file), mainActivity2.getString(R.string.overwrite_file_remove_download), mainActivity2.getString(R.string.update_existing_link), mainActivity2.getString(R.string.action_cancel)};
            String[] strArr4 = strArr2;
            onNegative = new ei1(mainActivity2).canceledOnTouchOutside(false).title(mainActivity2.getString(R.string.file_exists)).content(TextUtils.concat(mainActivity2.getString(R.string.file_name), ": ", d43.m4327(zi2Var.f17335))).items(strArr4).itemsCallbackSingleChoice(0, new jw0(16)).positiveText(mainActivity2.getString(R.string.action_ok)).negativeText(mainActivity2.getString(R.string.action_rename)).onNegative(new y40(this.f5560, 2));
            li1Var = new vk(this, ae1Var, this.f5563, this.f5573, atomicBoolean2, this.f5564, list2, mi1Var4, strArr4, 3);
            onPositive = onNegative.onPositive(li1Var);
        } else {
            if (this.f5567 || zi2Var == null || !zi2Var.m10369(null, downloadInfo5.getLength())) {
                ce1Var = new he1(this, mainActivity2, i4);
                ce1Var.execute();
                return;
            }
            onPositive = new ei1(mainActivity2).canceledOnTouchOutside(false).title(mainActivity2.getString(R.string.file_exists)).content(TextUtils.concat(mainActivity2.getString(R.string.file_name), ": ", d43.m4327(zi2Var.f17335))).items(mainActivity2.getString(R.string.new_download), mainActivity2.getString(R.string.update_existing_link), mainActivity2.getString(R.string.action_cancel)).itemsCallbackSingleChoice(0, new jw0(16)).positiveText(mainActivity2.getString(R.string.action_ok)).onPositive(new l40(this, this.f5563, this.f5567, this.f5573, atomicBoolean2, this.f5564, list2, mi1Var4));
        }
        onPositive.show();
    }

    @Override // i.xg0
    public final void onPreExecute() {
        int i2 = this.f5542;
        MaterialEditText materialEditText = this.f5546;
        MaterialEditText materialEditText2 = this.f5548;
        CheckBox checkBox = this.f5547;
        SeekBar seekBar = this.f5554;
        MaterialEditText materialEditText3 = this.f5553;
        MaterialEditText materialEditText4 = this.f5550;
        SeekBar seekBar2 = this.f5549;
        SeekBar seekBar3 = this.f5552;
        CheckBox checkBox2 = this.f5551;
        CheckBox checkBox3 = this.f5559;
        CheckBox checkBox4 = this.O;
        CheckBox checkBox5 = this.f5558;
        CheckBox checkBox6 = this.f5561;
        FileNameView fileNameView = this.f5560;
        String str = this.f5556;
        MaterialBetterSpinner materialBetterSpinner = this.f5555;
        String str2 = this.f5557;
        DownloadInfo downloadInfo = this.f5563;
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
        this.f5541 = vs1.m9734(materialEditText2);
        this.f5562 = vs1.m9734(materialEditText);
    }
}
