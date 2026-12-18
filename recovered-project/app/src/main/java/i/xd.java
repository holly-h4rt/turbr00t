package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.constant.StartPageShortcutStore;
import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.IDMDownloadListener;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.work.impl.WorkDatabase;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.IDMVpnService;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class xd implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f16206;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16207;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f16208;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f16209;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f16210;

    public /* synthetic */ xd(kr0 kr0Var, DownloadInfo downloadInfo, List list, mi1 mi1Var, int i2) {
        this.f16207 = i2;
        this.f16208 = kr0Var;
        this.f16210 = downloadInfo;
        this.f16209 = list;
        this.f16206 = mi1Var;
    }

    public /* synthetic */ xd(ma maVar, c01 c01Var, g62 g62Var, n9 n9Var, String str) {
        this.f16207 = 9;
        this.f16208 = c01Var;
        this.f16206 = g62Var;
        this.f16210 = n9Var;
        this.f16209 = str;
    }

    public /* synthetic */ xd(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f16207 = i2;
        this.f16208 = obj;
        this.f16206 = obj2;
        this.f16210 = obj3;
        this.f16209 = obj4;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m9914() {
        DataUsageInfo dataUsageInfo;
        j8 j8Var = (j8) this.f16208;
        String str = (String) this.f16206;
        Intent intent = (Intent) this.f16210;
        Context context = (Context) this.f16209;
        v00 v00Var = v00.f14937;
        v00 v00Var2 = v00.f14940;
        try {
            try {
                if (str.compareTo("android.intent.action.BATTERY_CHANGED") == 0) {
                    float intExtra = intent.getIntExtra("level", 0);
                    ((DownloadService) j8Var.f7633).f17677 = Float.valueOf((intExtra * 100.0f) / intent.getIntExtra("scale", 100));
                    ((DownloadService) j8Var.f7633).f17669 = Integer.valueOf(intent.getIntExtra("status", -1));
                    if (((DownloadService) j8Var.f7633).m10632(context)) {
                        kr2 kr2Var = ((DownloadService) j8Var.f7633).f17650;
                        if (kr2Var != null) {
                            kr2Var.m6610(148);
                        }
                        t80.m9252().m9267();
                        DownloadService downloadService = (DownloadService) j8Var.f7633;
                        DownloadService.m10537(148, downloadService, downloadService.getString(R.string.download_stopped_battery_level_below_x, Integer.valueOf(d43.m4567(context).f11160)));
                        return;
                    }
                    return;
                }
                if (str.compareTo("android.net.conn.CONNECTIVITY_CHANGE") == 0) {
                    kr2 kr2Var2 = ((DownloadService) j8Var.f7633).f17650;
                    if (kr2Var2 != null) {
                        kr2Var2.m6612();
                    }
                    t80.m9252().m9269();
                    return;
                }
                if (str.compareTo("com.turbr00t.idm:ACTION_APP_RESUMED_OVERLAY_UPDATE") == 0) {
                    ((DownloadService) j8Var.f7633).f17648.f3850 = true;
                    return;
                }
                if (str.compareTo("com.turbr00t.idm:ACTION_APP_STOPPED_OVERLAY_UPDATE") == 0) {
                    ((DownloadService) j8Var.f7633).f17648.f3850 = false;
                    return;
                }
                if (d43.m4677(str)) {
                    d43.m4632(context, true, false);
                    return;
                }
                if (d43.m4626(str)) {
                    d43.m4461(context);
                    return;
                }
                try {
                    if (str.compareTo("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_CHANGE") == 0) {
                        String stringExtra = intent.getStringExtra("sid");
                        ox0 m4567 = d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext());
                        if (TextUtils.isEmpty(stringExtra)) {
                            stringExtra = null;
                        }
                        m4567.f11320 = stringExtra;
                        d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).f11321 = intent.getBooleanExtra("ediv", d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).f11321);
                        if (intent.getBooleanExtra("extra_delete_file", false)) {
                            if (((DownloadService) j8Var.f7633).f17671 != null) {
                                ((DownloadService) j8Var.f7633).f17671.setDiscarded(true);
                                ((DownloadService) j8Var.f7633).f17671 = null;
                            }
                            if (((DownloadService) j8Var.f7633).f17672 != null) {
                                ((DownloadService) j8Var.f7633).f17672.setDiscarded(true);
                                ((DownloadService) j8Var.f7633).f17672 = null;
                            }
                            if (((DownloadService) j8Var.f7633).f17670 != null) {
                                ((DownloadService) j8Var.f7633).f17670.setDiscarded(true);
                                ((DownloadService) j8Var.f7633).f17670 = null;
                            }
                            SystemClock.sleep(50L);
                            d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).getClass();
                            ox0.m7823();
                            return;
                        }
                        String stringExtra2 = intent.getStringExtra("ext_mobile");
                        String stringExtra3 = intent.getStringExtra("ext_wifi");
                        String stringExtra4 = intent.getStringExtra("ext_wifi_mobile");
                        if (stringExtra2 != null) {
                            if (((DownloadService) j8Var.f7633).f17671 != null) {
                                ((DownloadService) j8Var.f7633).f17671.setDiscarded(true);
                            }
                            ((DownloadService) j8Var.f7633).f17671 = null;
                            d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).getClass();
                            DataUsageInfo m7825 = ox0.m7825(stringExtra2);
                            if (m7825 != null) {
                                SystemClock.sleep(50L);
                                m7825.resetSession();
                                m7825.process(true);
                                d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).getClass();
                                ox0.m7832(m7825, v00Var2);
                            }
                            ((DownloadService) j8Var.f7633).f17671 = m7825;
                        }
                        if (stringExtra3 != null) {
                            if (((DownloadService) j8Var.f7633).f17672 != null) {
                                ((DownloadService) j8Var.f7633).f17672.setDiscarded(true);
                            }
                            ((DownloadService) j8Var.f7633).f17672 = null;
                            d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).getClass();
                            DataUsageInfo m78252 = ox0.m7825(stringExtra3);
                            if (m78252 != null) {
                                SystemClock.sleep(50L);
                                m78252.resetSession();
                                m78252.process(true);
                                d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).getClass();
                                ox0.m7833(m78252, v00Var2);
                            }
                            ((DownloadService) j8Var.f7633).f17672 = m78252;
                        }
                        if (stringExtra4 != null) {
                            if (((DownloadService) j8Var.f7633).f17670 != null) {
                                ((DownloadService) j8Var.f7633).f17670.setDiscarded(true);
                            }
                            ((DownloadService) j8Var.f7633).f17670 = null;
                            d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).getClass();
                            dataUsageInfo = ox0.m7825(stringExtra4);
                            if (dataUsageInfo != null) {
                                SystemClock.sleep(50L);
                            }
                            ((DownloadService) j8Var.f7633).f17670 = dataUsageInfo;
                        }
                        return;
                    }
                    if (str.compareTo("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_TOGGLE") == 0) {
                        if (((DownloadService) j8Var.f7633).f17671 != null && (intent.hasExtra("ext_mobile") || intent.hasExtra("ext_mobile2"))) {
                            ((DownloadService) j8Var.f7633).f17671.setEnabled(intent.getBooleanExtra("ext_mobile", ((DownloadService) j8Var.f7633).f17671.isEnabled()));
                            ((DownloadService) j8Var.f7633).f17671.setIncludeUpload(intent.getBooleanExtra("ext_mobile2", ((DownloadService) j8Var.f7633).f17671.isIncludeUpload()));
                            ox0 m45672 = d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext());
                            DataUsageInfo dataUsageInfo2 = ((DownloadService) j8Var.f7633).f17671;
                            m45672.getClass();
                            ox0.m7832(dataUsageInfo2, v00Var);
                        }
                        if (((DownloadService) j8Var.f7633).f17672 != null && (intent.hasExtra("ext_wifi") || intent.hasExtra("ext_wifi2"))) {
                            ((DownloadService) j8Var.f7633).f17672.setEnabled(intent.getBooleanExtra("ext_wifi", ((DownloadService) j8Var.f7633).f17672.isEnabled()));
                            ((DownloadService) j8Var.f7633).f17672.setIncludeUpload(intent.getBooleanExtra("ext_wifi2", ((DownloadService) j8Var.f7633).f17672.isIncludeUpload()));
                            ox0 m45673 = d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext());
                            DataUsageInfo dataUsageInfo3 = ((DownloadService) j8Var.f7633).f17672;
                            m45673.getClass();
                            ox0.m7833(dataUsageInfo3, v00Var);
                        }
                        if (((DownloadService) j8Var.f7633).f17670 != null) {
                            if (intent.hasExtra("ext_wifi_mobile") || intent.hasExtra("ext_wifi_mobile2")) {
                                ((DownloadService) j8Var.f7633).f17670.setEnabled(intent.getBooleanExtra("ext_wifi_mobile", ((DownloadService) j8Var.f7633).f17670.isEnabled()));
                                ((DownloadService) j8Var.f7633).f17670.setIncludeUpload(intent.getBooleanExtra("ext_wifi_mobile2", ((DownloadService) j8Var.f7633).f17670.isIncludeUpload()));
                                ox0 m45674 = d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext());
                                DataUsageInfo dataUsageInfo4 = ((DownloadService) j8Var.f7633).f17670;
                                m45674.getClass();
                                ox0.m7834(dataUsageInfo4, v00Var);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (str.compareTo("com.turbr00t.idm:ACTION_DATA_USAGE_LIMIT_RESET") != 0) {
                        if (str.equals("com.turbr00t.idm:action_exit_service_tile")) {
                            DownloadService downloadService2 = (DownloadService) j8Var.f7633;
                            downloadService2.f17656.set(true);
                            downloadService2.m10647(-1L, true);
                            return;
                        } else {
                            if (str.compareTo("com.turbr00t.idm:ACTION_SET_MEGA_SID") == 0 && intent.hasExtra("extra_data")) {
                                d43.m4567(context).f11390 = intent.getStringExtra("extra_data");
                                return;
                            }
                            return;
                        }
                    }
                    if (((DownloadService) j8Var.f7633).f17671 != null && intent.getBooleanExtra("ext_mobile", false)) {
                        ((DownloadService) j8Var.f7633).f17671.setDiscarded(true);
                        DataUsageInfo dataUsageInfo5 = ((DownloadService) j8Var.f7633).f17671;
                        ((DownloadService) j8Var.f7633).f17671 = null;
                        SystemClock.sleep(50L);
                        dataUsageInfo5.setDiscarded(false);
                        dataUsageInfo5.resetSession();
                        dataUsageInfo5.process(true);
                        d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).getClass();
                        ox0.m7832(dataUsageInfo5, v00Var2);
                        ((DownloadService) j8Var.f7633).f17671 = dataUsageInfo5;
                    }
                    if (((DownloadService) j8Var.f7633).f17672 != null && intent.getBooleanExtra("ext_wifi", false)) {
                        ((DownloadService) j8Var.f7633).f17672.setDiscarded(true);
                        DataUsageInfo dataUsageInfo6 = ((DownloadService) j8Var.f7633).f17672;
                        ((DownloadService) j8Var.f7633).f17672 = null;
                        SystemClock.sleep(50L);
                        dataUsageInfo6.setDiscarded(false);
                        dataUsageInfo6.resetSession();
                        dataUsageInfo6.process(true);
                        d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).getClass();
                        ox0.m7833(dataUsageInfo6, v00Var2);
                        ((DownloadService) j8Var.f7633).f17672 = dataUsageInfo6;
                    }
                    if (((DownloadService) j8Var.f7633).f17670 == null || !intent.getBooleanExtra("ext_wifi_mobile", false)) {
                        return;
                    }
                    ((DownloadService) j8Var.f7633).f17670.setDiscarded(true);
                    dataUsageInfo = ((DownloadService) j8Var.f7633).f17670;
                    ((DownloadService) j8Var.f7633).f17670 = null;
                    SystemClock.sleep(50L);
                    dataUsageInfo.setDiscarded(false);
                    dataUsageInfo.resetSession();
                    dataUsageInfo.process(true);
                    d43.m4567(((DownloadService) j8Var.f7633).getApplicationContext()).getClass();
                    ox0.m7834(dataUsageInfo, v00Var2);
                    ((DownloadService) j8Var.f7633).f17670 = dataUsageInfo;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01d0 A[Catch: all -> 0x01e8, LOOP:2: B:43:0x01ca->B:45:0x01d0, LOOP_END, TryCatch #2 {all -> 0x01e8, blocks: (B:26:0x00d2, B:28:0x00d8, B:30:0x00de, B:31:0x0191, B:33:0x0197, B:35:0x01a3, B:37:0x01ab, B:42:0x01c6, B:43:0x01ca, B:45:0x01d0, B:47:0x01de), top: B:25:0x00d2 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        View view;
        int i2;
        xg0 j60Var;
        Exception exc;
        boolean z;
        String m4429;
        Iterator it;
        String str = null;
        switch (this.f16207) {
            case 0:
                BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) this.f16208;
                mi1 mi1Var = (mi1) this.f16206;
                ArrayList arrayList = (ArrayList) this.f16210;
                StringBuilder sb = (StringBuilder) this.f16209;
                int i3 = BackupRestoreActivity.f18095;
                mi1Var.dismiss();
                backupRestoreActivity.f18142.clear();
                if (arrayList.contains(3)) {
                    backupRestoreActivity.f18132.setText("");
                    backupRestoreActivity.f18136.setText("");
                    backupRestoreActivity.f18133.setText("");
                    backupRestoreActivity.f18131.setText("");
                    backupRestoreActivity.f18132.setError(null);
                    backupRestoreActivity.f18128 = backupRestoreActivity.m10925();
                    backupRestoreActivity.f18103 = null;
                    backupRestoreActivity.m10932();
                }
                if (arrayList.contains(0)) {
                    backupRestoreActivity.f18129 = null;
                    backupRestoreActivity.f18123 = null;
                }
                backupRestoreActivity.m10956();
                backupRestoreActivity.m10955();
                StringBuilder sb2 = new StringBuilder();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Integer num = (Integer) it2.next();
                    if (sb2.length() > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(backupRestoreActivity.f18143[num.intValue()]);
                }
                if (!arrayList.isEmpty()) {
                    d43.m4244(backupRestoreActivity, backupRestoreActivity.getString(R.string.reset_x_successful, sb2), 1);
                }
                if (sb.length() > 0) {
                    d43.m4315(backupRestoreActivity, sb, 1);
                    return;
                }
                return;
            case 1:
                BackupRestoreActivity backupRestoreActivity2 = (BackupRestoreActivity) this.f16208;
                Integer[] numArr = (Integer[]) this.f16206;
                ArrayList arrayList2 = (ArrayList) this.f16210;
                StringBuilder sb3 = (StringBuilder) this.f16209;
                int i4 = BackupRestoreActivity.f18095;
                for (Integer num2 : numArr) {
                    try {
                        if (num2.intValue() == 0) {
                            ox0 m4567 = d43.m4567(backupRestoreActivity2.getApplicationContext());
                            m4567.getClass();
                            if (!d43.m4566(d43.f4112).m7590("local_backup_path", "")) {
                                throw new IOException(backupRestoreActivity2.getString(R.string.backup_settings_save_failed));
                            }
                            m4567.f10951 = null;
                        }
                        cr m10930 = backupRestoreActivity2.m10930(num2.intValue());
                        if (m10930 != null) {
                            m10930.mo4060();
                        }
                        if (num2.intValue() == 3) {
                            ox0 m45672 = d43.m4567(backupRestoreActivity2.getApplicationContext());
                            m45672.getClass();
                            if (!d43.m4566(d43.f4112).m7590("custom_rest_server_config", "")) {
                                throw new IOException(backupRestoreActivity2.getString(R.string.backup_settings_save_failed));
                            }
                            m45672.f11175 = null;
                        }
                        arrayList2.add(num2);
                    } catch (Exception e) {
                        if (sb3.length() > 0) {
                            sb3.append('\n');
                        }
                        sb3.append(backupRestoreActivity2.f18143[num2.intValue()]);
                        sb3.append(": ");
                        sb3.append(e.getMessage());
                    }
                }
                return;
            case 2:
                we weVar = (we) this.f16208;
                mi1 mi1Var2 = (mi1) this.f16206;
                mi1 mi1Var3 = (mi1) this.f16210;
                String str2 = (String) this.f16209;
                BackupRestoreActivity backupRestoreActivity3 = weVar.f15734;
                if (mi1Var2 != null) {
                    mi1Var2.dismiss();
                }
                if (mi1Var3 != null) {
                    mi1Var3.dismiss();
                }
                if (backupRestoreActivity3.isFinishing()) {
                    return;
                }
                new ei1(backupRestoreActivity3).title(R.string.title_error).content(backupRestoreActivity3.getString(R.string.restore_failed_partial_with_error, str2)).positiveText(R.string.close).show();
                return;
            case 3:
                ye yeVar = (ye) this.f16208;
                mi1 mi1Var4 = (mi1) this.f16206;
                cr crVar = (cr) this.f16210;
                af afVar = (af) this.f16209;
                mi1Var4.dismiss();
                BackupRestoreActivity backupRestoreActivity4 = yeVar.f16730;
                backupRestoreActivity4.f18142.remove(Integer.valueOf(crVar.mo4054()));
                if (backupRestoreActivity4.isFinishing()) {
                    return;
                }
                afVar.run();
                return;
            case 4:
                ((BrowserActivity) this.f16208).lambda$saveHideElementFilter$101((Context) this.f16206, (String) this.f16210, (String) this.f16209);
                return;
            case 5:
                ((BrowserActivity) this.f16208).lambda$deleteHideElementFilters$112((Context) this.f16206, (String) this.f16210, (Set) this.f16209);
                return;
            case 6:
                DefaultScheduler.m2776((DefaultScheduler) this.f16208, (TransportContext) this.f16206, (TransportScheduleCallback) this.f16210, (EventInternal) this.f16209);
                return;
            case 7:
                AtomicReference atomicReference = (AtomicReference) this.f16208;
                ImageView imageView = (ImageView) this.f16206;
                TextView textView = (TextView) this.f16210;
                TextView textView2 = (TextView) this.f16209;
                if (atomicReference.get() == null) {
                    imageView.setVisibility(8);
                    textView2.setText(R.string.powered_by_google);
                    textView.setVisibility(8);
                    return;
                } else {
                    imageView.setImageBitmap((Bitmap) atomicReference.get());
                    imageView.setVisibility(0);
                    textView.setVisibility(0);
                    atomicReference.set(null);
                    return;
                }
            case 8:
                CustomDNSInfo customDNSInfo = (CustomDNSInfo) this.f16208;
                ETextView eTextView = (ETextView) this.f16206;
                ETextView eTextView2 = (ETextView) this.f16210;
                view = (View) this.f16209;
                if (customDNSInfo.getType() == 1) {
                    eTextView.setText(R.string.custom_dns_dot_ipv4);
                    i2 = R.string.custom_dns_dot_ipv6;
                } else if (customDNSInfo.getType() == 2) {
                    eTextView.setText(R.string.custom_dns_doh_url);
                    view.setVisibility(8);
                    return;
                } else {
                    eTextView.setText(R.string.custom_dns_ipv4);
                    i2 = R.string.custom_dns_ipv6;
                }
                eTextView2.setText(i2);
                view.setVisibility(0);
                return;
            case 9:
                c01 c01Var = (c01) this.f16208;
                g62 g62Var = (g62) this.f16206;
                n9 n9Var = (n9) this.f16210;
                String str3 = (String) this.f16209;
                g9 g9Var = new g9(c01Var, g62Var, n9Var);
                g9Var.f6002 = str3;
                g9Var.execute();
                return;
            case 10:
                m9914();
                return;
            case 11:
                Downloader downloader = (Downloader) this.f16208;
                Uri uri = (Uri) this.f16206;
                String str4 = (String) this.f16210;
                Intent intent = (Intent) this.f16209;
                int i5 = Downloader.f17708;
                if (downloader.isFinishing() || downloader.isDestroyed() || !uri.equals(downloader.f17716)) {
                    return;
                }
                downloader.f17716 = null;
                downloader.f17717 = uri;
                downloader.f17720 = str4;
                downloader.m10707(intent);
                return;
            case 12:
                tb0 tb0Var = (tb0) this.f16208;
                j60Var = new j60(tb0Var, ((ub0) tb0Var.f13947).f14548, (DownloadInfo) this.f16210, (List) this.f16209, (mi1) this.f16206, 1);
                j60Var.execute();
                return;
            case 13:
                tb0 tb0Var2 = (tb0) this.f16208;
                j60Var = new j60(tb0Var2, ((bc0) tb0Var2.f13947).f3147, (DownloadInfo) this.f16210, (List) this.f16209, (mi1) this.f16206, 2);
                j60Var.execute();
                return;
            case 14:
                ((IDMDownloadListener) this.f16208).lambda$evaluateBlobMetadata$1((AtomicBoolean) this.f16206, (EWebView) this.f16210, (n9) this.f16209);
                return;
            case 15:
                Activity activity = (Activity) this.f16208;
                j60Var = new zt0(activity, activity, (String) this.f16206, (String) this.f16210, (String) this.f16209);
                j60Var.execute();
                return;
            case 16:
                IDMVpnService iDMVpnService = (IDMVpnService) this.f16208;
                ResultReceiver resultReceiver = (ResultReceiver) this.f16206;
                String str5 = (String) this.f16210;
                CustomDNSInfo customDNSInfo2 = (CustomDNSInfo) this.f16209;
                if (iDMVpnService.f17886) {
                    m4429 = iDMVpnService.getString(R.string.vpn_service_shutting_down);
                } else {
                    try {
                        try {
                            if (!"com.turbr00t.idm.action.VPN_DISCONNECT_ON_EXIT".equals(str5) || (iDMVpnService.f17879 != null && iDMVpnService.f17879.isDisconnectOnExit())) {
                                if ("com.turbr00t.idm.action.VPN_DISCONNECT".equals(str5) || "com.turbr00t.idm.action.VPN_DISCONNECT_ON_EXIT".equals(str5)) {
                                    try {
                                        iDMVpnService.m10749();
                                        iDMVpnService.stopForeground(true);
                                        iDMVpnService.stopSelf();
                                    } catch (Exception e2) {
                                        exc = e2;
                                        z = true;
                                        str = d43.m4429(exc.getMessage(), exc.toString());
                                        if (!z && !iDMVpnService.f17886) {
                                            try {
                                                iDMVpnService.m10749();
                                                iDMVpnService.stopForeground(true);
                                                iDMVpnService.stopSelf();
                                            } catch (Exception e3) {
                                                exc.addSuppressed(e3);
                                            }
                                        }
                                        m4429 = d43.m4429(str, iDMVpnService.getString(R.string.vpn_operation_incomplete));
                                        IDMVpnService.m10739(resultReceiver, m4429);
                                        return;
                                    }
                                } else {
                                    if (customDNSInfo2 == null || !customDNSInfo2.isEnabled()) {
                                        throw new IOException(iDMVpnService.getString(R.string.custom_dns_not_enabled));
                                    }
                                    if ("com.turbr00t.idm.action.VPN_RESTART".equals(str5)) {
                                        iDMVpnService.m10749();
                                        iDMVpnService.m10750(customDNSInfo2, true);
                                    } else {
                                        if (!"com.turbr00t.idm.action.VPN_CONNECT".equals(str5)) {
                                            throw new IOException("Unknown VPN action: " + str5);
                                        }
                                        iDMVpnService.m10750(customDNSInfo2, false);
                                    }
                                }
                            }
                            IDMVpnService.m10739(resultReceiver, null);
                            return;
                        } catch (Throwable th) {
                            IDMVpnService.m10739(resultReceiver, d43.m4429(str, iDMVpnService.getString(R.string.vpn_operation_incomplete)));
                            throw th;
                        }
                    } catch (Exception e4) {
                        exc = e4;
                        z = false;
                    }
                }
                IDMVpnService.m10739(resultReceiver, m4429);
                return;
            case 17:
                ((JSInterface) this.f16208).lambda$deliverStartPageTileIconError$35((LightningView) this.f16206, (String) this.f16210, (String) this.f16209);
                return;
            case 18:
                ((JSInterface) this.f16208).lambda$deliverStartPageTileIconSelected$34((LightningView) this.f16206, (String) this.f16210, (StartPageShortcutStore.TileIconDraft) this.f16209);
                return;
            case 19:
                ((JSInterface) this.f16208).lambda$saveStartPageSettings$22((Context) this.f16206, (String) this.f16210, (String) this.f16209);
                return;
            case 20:
                fe1 fe1Var = (fe1) this.f16208;
                j60Var = new j60(fe1Var, ((ge1) fe1Var.f5568).f6144, (DownloadInfo) this.f16210, (List) this.f16209, (mi1) this.f16206, 6);
                j60Var.execute();
                return;
            case 21:
                fe1 fe1Var2 = (fe1) this.f16208;
                j60Var = new j60(fe1Var2, ((je1) fe1Var2.f5568).f7775, (DownloadInfo) this.f16210, (List) this.f16209, (mi1) this.f16206, 7);
                j60Var.execute();
                return;
            case 22:
                ETextView eTextView3 = (ETextView) this.f16208;
                DownloadInfo downloadInfo = (DownloadInfo) this.f16206;
                View view2 = (View) this.f16210;
                view = (View) this.f16209;
                eTextView3.setTextIfChanged("-");
                try {
                    Map<CharSequence, CharSequence> additionalFileDetails = downloadInfo.getAdditionalFileDetails();
                    if (additionalFileDetails == null || additionalFileDetails.size() <= 0) {
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList(5);
                    arrayList3.add(new du2(view2.findViewById(R.id.additional_information_tr_1), (ETextView) view2.findViewById(R.id.additional_information_label_1), (ETextView) view2.findViewById(R.id.additional_information_value_1)));
                    arrayList3.add(new du2(view2.findViewById(R.id.additional_information_tr_2), (ETextView) view2.findViewById(R.id.additional_information_label_2), (ETextView) view2.findViewById(R.id.additional_information_value_2)));
                    arrayList3.add(new du2(view2.findViewById(R.id.additional_information_tr_3), (ETextView) view2.findViewById(R.id.additional_information_label_3), (ETextView) view2.findViewById(R.id.additional_information_value_3)));
                    arrayList3.add(new du2(view2.findViewById(R.id.additional_information_tr_4), (ETextView) view2.findViewById(R.id.additional_information_label_4), (ETextView) view2.findViewById(R.id.additional_information_value_4)));
                    arrayList3.add(new du2(view2.findViewById(R.id.additional_information_tr_5), (ETextView) view2.findViewById(R.id.additional_information_label_5), (ETextView) view2.findViewById(R.id.additional_information_value_5)));
                    for (Map.Entry<CharSequence, CharSequence> entry : additionalFileDetails.entrySet()) {
                        if (arrayList3.size() == 0) {
                            it = arrayList3.iterator();
                            while (it.hasNext()) {
                                ((View) ((du2) it.next()).f4618).setVisibility(8);
                            }
                            arrayList3.clear();
                            eTextView3.setVisibility(8);
                            view.setVisibility(0);
                            return;
                        }
                        du2 du2Var = (du2) arrayList3.remove(0);
                        if (du2Var != null) {
                            ((ETextView) du2Var.f4617).setText(entry.getKey());
                            ((ETextView) du2Var.f4619).setText(entry.getValue());
                        }
                    }
                    it = arrayList3.iterator();
                    while (it.hasNext()) {
                    }
                    arrayList3.clear();
                    eTextView3.setVisibility(8);
                    view.setVisibility(0);
                    return;
                } catch (Throwable unused) {
                    eTextView3.setVisibility(0);
                    break;
                }
                break;
            case 23:
                ((MediaController) this.f16208).lambda$onShowCustomViewComplete$6((LightningView) this.f16206, (EWebView) this.f16210, (View) this.f16209);
                return;
            case 24:
                ((PasswordAutofillManager) this.f16208).lambda$decryptAndFill$15((Activity) this.f16206, (String) this.f16210, (PasswordAutofillBottomSheet.AutofillPrompt) this.f16209);
                return;
            case 25:
                ((PasswordAutofillManager) this.f16208).lambda$trackAutofillSheet$14((PasswordAutofillBottomSheet.AutofillPrompt) this.f16206, (String) this.f16210, (Runnable) this.f16209);
                return;
            case 26:
                ((PreviewBottomSheet) this.f16208).lambda$isMailOrIntent$33((String) this.f16206, (Activity) this.f16210, (WebView) this.f16209);
                return;
            case 27:
                WorkDatabase workDatabase = (WorkDatabase) this.f16208;
                xc3 xc3Var = (xc3) this.f16206;
                List list = (List) this.f16210;
                gu guVar = (gu) this.f16209;
                nd3 mo2603 = workDatabase.mo2603();
                String str6 = xc3Var.f16205;
                mo2603.getClass();
                str6.getClass();
                if (((Boolean) lt2.m6906(mo2603.f10214, true, false, new y20(str6, 14))).booleanValue()) {
                    return;
                }
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    ((tb2) it3.next()).mo6332(xc3Var.f16205);
                }
                wb2.m9790(guVar, workDatabase, list);
                return;
            default:
                ((VideoPlayerOverlay) this.f16208).lambda$triggerDownloadForUrl$71((LightningView) this.f16206, (String) this.f16210, (String) this.f16209);
                return;
        }
    }
}
