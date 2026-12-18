package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.database.passwords.PasswordDatabase;
import acr.browser.lightning.dialog.BrowserDialog;
import acr.browser.lightning.fragment.AdvancedSettingsFragment;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.preference.Preference;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class z4 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17122;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f17123;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f17124;

    public /* synthetic */ z4(int i2, Object obj, Object obj2) {
        this.f17122 = i2;
        this.f17123 = obj;
        this.f17124 = obj2;
    }

    public /* synthetic */ z4(tp0 tp0Var, View view, Rect rect) {
        this.f17122 = 18;
        this.f17123 = view;
        this.f17124 = rect;
    }

    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.Object, i.rh] */
    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        DownloadInfo downloadInfo;
        DownloadService downloadService;
        int i2 = 10;
        int i3 = 2;
        switch (this.f17122) {
            case 0:
                AdvancedSettingsFragment.m1561((AdvancedSettingsFragment) this.f17123, (Preference) this.f17124);
                return;
            case 1:
                z7 z7Var = (z7) this.f17123;
                try {
                    ((Runnable) this.f17124).run();
                    return;
                } finally {
                    z7Var.m10332();
                }
            case 2:
                ib ibVar = (ib) this.f17123;
                View view = (View) this.f17124;
                ArrayList m7400 = t80.m9252().m9257().m7400();
                if (m7400.isEmpty()) {
                    return;
                }
                ibVar.f7145.runOnUiThread(new o7(ibVar, view, m7400, i3));
                return;
            case 3:
                gb gbVar = (gb) this.f17123;
                Runnable runnable2 = (Runnable) this.f17124;
                int i4 = gbVar.f6061;
                ib ibVar2 = (ib) gbVar.f6062;
                if (i4 == ibVar2.f7149 && ibVar2.f7151.isShowing()) {
                    ibVar2.f7146.setConnecting(false);
                    ibVar2.m6092(true);
                    runnable2.run();
                    return;
                }
                return;
            case 4:
                hb hbVar = (hb) this.f17123;
                String str = (String) this.f17124;
                hbVar.f6553 = true;
                xa xaVar = hbVar.f6547;
                hbVar.m5789();
                if (hbVar.f6554 || xaVar == null) {
                    return;
                }
                xaVar.accept(str);
                return;
            case 5:
                BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) this.f17123;
                mi1 mi1Var = (mi1) this.f17124;
                int i5 = BackupRestoreActivity.f18095;
                backupRestoreActivity.m10952(mi1Var, R.string.backup_restoring, true);
                return;
            case 6:
                BackupRestoreActivity backupRestoreActivity2 = (BackupRestoreActivity) this.f17123;
                lf lfVar = (lf) this.f17124;
                int i6 = BackupRestoreActivity.f18095;
                try {
                    backupRestoreActivity2.runOnUiThread(new j(backupRestoreActivity2, PasswordDatabase.getInstance(backupRestoreActivity2.getApplicationContext()).hasPasswords(), lfVar, r7));
                    return;
                } catch (Exception e) {
                    backupRestoreActivity2.runOnUiThread(new z4(7, backupRestoreActivity2, e));
                    return;
                }
            case 7:
                BackupRestoreActivity backupRestoreActivity3 = (BackupRestoreActivity) this.f17123;
                Exception exc = (Exception) this.f17124;
                int i7 = BackupRestoreActivity.f18095;
                if (backupRestoreActivity3.isFinishing()) {
                    return;
                }
                d43.m4243(backupRestoreActivity3, exc);
                return;
            case 8:
                cf cfVar = (cf) this.f17123;
                String str2 = (String) this.f17124;
                df dfVar = cfVar.f3696;
                BackupRestoreActivity backupRestoreActivity4 = dfVar.O;
                if (backupRestoreActivity4.isFinishing() || !dfVar.m4820()) {
                    return;
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = dfVar.getString(R.string.unable_to_load_backups);
                }
                dfVar.f4424 = null;
                dfVar.f4422.setAdapter(null);
                dfVar.f4423.setVisibility(8);
                dfVar.f4420.setText(R.string.unable_to_load_backups);
                dfVar.f4416.setVisibility(8);
                dfVar.f4422.setVisibility(8);
                dfVar.f4421.setText(str2);
                dfVar.f4421.setVisibility(0);
                dfVar.f4426.setVisibility(0);
                BackupRestoreActivity.m10919(backupRestoreActivity4, false, new View[]{dfVar.f4419, dfVar.f4414, dfVar.f4415});
                BackupRestoreActivity.m10918(backupRestoreActivity4, dfVar.f4425, dfVar.f4418, null);
                return;
            case 9:
                cf cfVar2 = (cf) this.f17123;
                mj0 mj0Var = (mj0) this.f17124;
                df dfVar2 = cfVar2.f3696;
                BackupRestoreActivity backupRestoreActivity5 = dfVar2.O;
                boolean z = dfVar2.f4418;
                if (backupRestoreActivity5.isFinishing() || !dfVar2.m4820()) {
                    return;
                }
                dfVar2.f4423.setVisibility(8);
                List list = mj0Var != null ? mj0Var.f9666 : Collections.EMPTY_LIST;
                if (!list.isEmpty()) {
                    kf kfVar = new kf(backupRestoreActivity5, list, z, new bi1(cfVar2, 6));
                    dfVar2.f4424 = kfVar;
                    kfVar.f8394 = new z4(i2, cfVar2, kfVar);
                    dfVar2.f4422.setAdapter(kfVar);
                    BackupRestoreActivity.m10919(backupRestoreActivity5, true, new View[]{dfVar2.f4419, dfVar2.f4414, dfVar2.f4415});
                    BackupRestoreActivity.m10918(backupRestoreActivity5, dfVar2.f4425, z, kfVar);
                    kfVar.m6527();
                    return;
                }
                dfVar2.f4424 = null;
                dfVar2.f4422.setAdapter(null);
                dfVar2.f4420.setText(dfVar2.getString(R.string.backup_count_format, 0, 0));
                dfVar2.f4416.setVisibility(8);
                dfVar2.f4422.setVisibility(8);
                dfVar2.f4421.setText(R.string.no_backups_found);
                dfVar2.f4421.setVisibility(0);
                BackupRestoreActivity.m10919(backupRestoreActivity5, false, new View[]{dfVar2.f4419, dfVar2.f4414, dfVar2.f4415});
                BackupRestoreActivity.m10918(backupRestoreActivity5, dfVar2.f4425, z, null);
                return;
            case 10:
                cf cfVar3 = (cf) this.f17123;
                kf kfVar2 = (kf) this.f17124;
                df dfVar3 = cfVar3.f3696;
                dfVar3.f4420.setText(dfVar3.getString(R.string.backup_count_format, Integer.valueOf(kfVar2.f8391.size()), Integer.valueOf(kfVar2.f8390.size())));
                r7 = kfVar2.f8391.size() <= 0 ? 0 : 1;
                dfVar3.f4422.setVisibility(r7 != 0 ? 0 : 8);
                dfVar3.f4421.setText(R.string.no_matching_backups);
                dfVar3.f4421.setVisibility(r7 == 0 ? 0 : 8);
                BackupRestoreActivity.m10918(dfVar3.O, dfVar3.f4425, dfVar3.f4418, kfVar2);
                return;
            case 11:
                oh ohVar = (oh) this.f17123;
                sh shVar = (sh) this.f17124;
                wh whVar = ohVar.f10722;
                rh rhVar = whVar.f15771;
                rh rhVar2 = rhVar;
                if (rhVar == null) {
                    ?? obj = new Object();
                    whVar.f15771 = obj;
                    rhVar2 = obj;
                }
                rhVar2.onAuthenticationSucceeded(shVar);
                return;
            case 12:
                ((BrowserActivity) this.f17123).lambda$openAllPageSources$76((ArrayList) this.f17124);
                return;
            case 13:
                BrowserActivity.lambda$onBackPressed$166((LightningView) this.f17123, (qj) this.f17124);
                return;
            case 14:
                BrowserDialog.lambda$showWithDismissListener$0((BrowserDialog.Item) this.f17123, (mi1) this.f17124);
                return;
            case 15:
                zc3 zc3Var = (zc3) this.f17123;
                String uuid = ((UUID) this.f17124).toString();
                uuid.getClass();
                uv2.m9562(zc3Var, uuid);
                return;
            case 16:
                r0.getLifecycle().mo5099(new jt(0, (ds1) this.f17124, (tt) this.f17123));
                return;
            case 17:
                List<kg> list2 = (List) this.f17123;
                ov ovVar = (ov) this.f17124;
                for (kg kgVar : list2) {
                    Object obj2 = ovVar.f10893;
                    lg lgVar = kgVar.f8406;
                    Object jwVar = lgVar.mo5684(obj2) ? new jw(lgVar.mo5685()) : iw.f7444;
                    qy1 qy1Var = kgVar.f8405;
                    qy1Var.getClass();
                    qy1Var.mo5659(jwVar);
                }
                return;
            case 18:
                tp0.m9373((View) this.f17123, (Rect) this.f17124);
                return;
            case 19:
                i20 i20Var = (i20) this.f17123;
                androidx.fragment.app.z zVar = (androidx.fragment.app.z) this.f17124;
                i20Var.m2297();
                if (FragmentManager.isLoggingEnabled(2)) {
                    zVar.toString();
                    return;
                }
                return;
            case 20:
                Activity activity = (Activity) this.f17123;
                AtomicReference atomicReference = (AtomicReference) this.f17124;
                try {
                    InputStream open = activity.getAssets().open("google.png");
                    try {
                        atomicReference.set(BitmapFactory.decodeStream(open));
                        if (open != null) {
                            open.close();
                            return;
                        }
                        return;
                    } finally {
                    }
                } catch (Throwable unused) {
                    return;
                }
            case 21:
                DownloadService downloadService2 = (DownloadService) this.f17123;
                ArrayList arrayList = (ArrayList) this.f17124;
                AtomicInteger atomicInteger = downloadService2.f17658;
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ca0 ca0Var = (ca0) it.next();
                        try {
                            downloadService2.m10655(new v90(0L, ca0Var.f3619, true), new z4(23, downloadService2, ca0Var));
                        } catch (RuntimeException e2) {
                            downloadService2.m10615("recovery_start_failed", e2);
                        }
                    }
                    return;
                } finally {
                    atomicInteger.decrementAndGet();
                }
            case 22:
                DownloadService downloadService3 = (DownloadService) this.f17123;
                String str3 = (String) this.f17124;
                while (true) {
                    synchronized (downloadService3.f17653) {
                        ArrayDeque arrayDeque = (ArrayDeque) downloadService3.f17653.get(str3);
                        aa0 aa0Var = arrayDeque == null ? null : (aa0) arrayDeque.poll();
                        if (aa0Var == null) {
                            downloadService3.f17653.remove(str3);
                            return;
                        }
                        runnable = aa0Var.f2610;
                    }
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            case 23:
                DownloadService downloadService4 = (DownloadService) this.f17123;
                ca0 ca0Var2 = (ca0) this.f17124;
                ConcurrentHashMap concurrentHashMap = downloadService4.f17638;
                DownloadInfo downloadInfo2 = ca0Var2.f3618;
                ym ymVar = ca0Var2.f3617;
                try {
                    if (!downloadService4.f17645.get() && downloadService4.f17641.get(downloadInfo2.getUUID()) == ymVar && !downloadService4.m10684(downloadInfo2.getUUID())) {
                        if (downloadInfo2.isTorrent()) {
                            downloadService4.m10668(downloadInfo2, ymVar);
                        } else if (!t80.m9252().m9273(downloadInfo2.getUUID())) {
                            try {
                                downloadService4.m10674(downloadInfo2, new rd0(downloadInfo2.clone(false), false), ymVar, false);
                            } catch (Exception e3) {
                                downloadService4.m10613(downloadInfo2, (z90) ymVar, e3);
                                downloadService4.m10643();
                            }
                        }
                    }
                    return;
                } finally {
                    concurrentHashMap.remove(downloadInfo2.getUUID(), ymVar);
                }
            case 24:
                ((DownloadService) this.f17123).f17668.post((v80) this.f17124);
                return;
            case 25:
                Context context = (Context) this.f17123;
                j jVar = (j) this.f17124;
                kr2 kr2Var = DownloadService.f17625;
                try {
                    new p7(context).m8112(new l50(i2));
                } catch (Throwable unused2) {
                }
                p7.m8078().m8117(jVar);
                return;
            case 26:
                i90 i90Var = (i90) this.f17123;
                downloadInfo = (DownloadInfo) this.f17124;
                downloadService = i90Var.f7097;
                break;
            case 27:
                l90 l90Var = (l90) this.f17123;
                downloadInfo = (DownloadInfo) this.f17124;
                downloadService = l90Var.f8881;
                break;
            case 28:
                r90 r90Var = (r90) this.f17123;
                downloadInfo = (DownloadInfo) this.f17124;
                downloadService = r90Var.f12809;
                break;
            default:
                z90 z90Var = (z90) this.f17123;
                ha0 ha0Var = (ha0) this.f17124;
                DownloadService downloadService5 = z90Var.f17196;
                DownloadInfo downloadInfo3 = z90Var.f17194;
                kr2 kr2Var2 = DownloadService.f17625;
                downloadService5.m10668(downloadInfo3, ha0Var);
                return;
        }
        DownloadService.m10543(downloadService, downloadInfo, false);
    }
}
