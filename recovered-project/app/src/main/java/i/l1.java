package i;

import acr.browser.lightning.fragment.AccessibilitySettingsFragment;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.LightningView;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LruCache;
import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.core.ToolbarMenuInfo;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.IDMVpnService;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class l1 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f8747;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f8748;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8749;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f8750;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f8751;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f8752;

    public /* synthetic */ l1(JSInterface jSInterface, LightningView lightningView, String str, String str2, String str3) {
        this.f8749 = 6;
        this.f8752 = jSInterface;
        this.f8751 = lightningView;
        this.f8750 = str;
        this.f8748 = str2;
        this.f8747 = str3;
    }

    public /* synthetic */ l1(JSInterface jSInterface, String str, LinkedHashMap linkedHashMap, String str2, String str3) {
        this.f8749 = 7;
        this.f8752 = jSInterface;
        this.f8750 = str;
        this.f8751 = linkedHashMap;
        this.f8748 = str2;
        this.f8747 = str3;
    }

    public /* synthetic */ l1(hq hqVar, String str, lq0 lq0Var, rn1 rn1Var, fn fnVar) {
        this.f8749 = 9;
        this.f8752 = hqVar;
        this.f8750 = str;
        this.f8751 = lq0Var;
        this.f8747 = rn1Var;
        this.f8748 = fnVar;
    }

    public /* synthetic */ l1(lz2 lz2Var, String str, String str2, String str3, String str4) {
        this.f8749 = 10;
        this.f8752 = lz2Var;
        this.f8750 = str;
        this.f8748 = str2;
        this.f8751 = str3;
        this.f8747 = str4;
    }

    public /* synthetic */ l1(ye yeVar, mi1 mi1Var, String str, cr crVar, af afVar) {
        this.f8749 = 4;
        this.f8752 = yeVar;
        this.f8751 = mi1Var;
        this.f8750 = str;
        this.f8747 = crVar;
        this.f8748 = afVar;
    }

    public /* synthetic */ l1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f8749 = i2;
        this.f8752 = obj;
        this.f8751 = obj2;
        this.f8747 = obj3;
        this.f8750 = obj4;
        this.f8748 = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        af afVar;
        ConcurrentHashMap concurrentHashMap;
        int mo4054;
        int i2 = this.f8749;
        Object obj = this.f8747;
        Object obj2 = this.f8751;
        Object obj3 = this.f8748;
        Object obj4 = this.f8750;
        Object obj5 = this.f8752;
        int i3 = 0;
        switch (i2) {
            case 0:
                ((AccessibilitySettingsFragment) obj5).lambda$openAddressBarShortcutSetup$9((ToolbarMenuInfo) obj2, (List) obj, (String) obj4, (String) obj3);
                return;
            case 1:
                BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) obj5;
                cr crVar = (cr) obj2;
                mi1 mi1Var = (mi1) obj3;
                backupRestoreActivity.f18126.m10244(crVar, (Integer[]) obj, (String) obj4, new je(backupRestoreActivity, mi1Var, i3), new q7(backupRestoreActivity, mi1Var, crVar, 2));
                return;
            case 2:
                BackupRestoreActivity backupRestoreActivity2 = (BackupRestoreActivity) obj5;
                cr crVar2 = (cr) obj2;
                ArrayList arrayList = (ArrayList) obj;
                yy yyVar = backupRestoreActivity2.f18126;
                ye yeVar = new ye(backupRestoreActivity2, (mi1) obj4, arrayList, crVar2, (af) obj3);
                yyVar.getClass();
                crVar2.mo4052(arrayList, yeVar);
                return;
            case 3:
                ArrayList arrayList2 = (ArrayList) obj;
                cr crVar3 = (cr) obj4;
                afVar = (af) obj3;
                ((mi1) obj2).dismiss();
                BackupRestoreActivity backupRestoreActivity3 = ((ye) obj5).f16730;
                if (!backupRestoreActivity3.isFinishing()) {
                    d43.m4244(backupRestoreActivity3, backupRestoreActivity3.getString(R.string.x_records_deleted, Integer.valueOf(arrayList2.size())), 1);
                    concurrentHashMap = backupRestoreActivity3.f18142;
                    mo4054 = crVar3.mo4054();
                    break;
                } else {
                    return;
                }
            case 4:
                String str = (String) obj4;
                cr crVar4 = (cr) obj;
                afVar = (af) obj3;
                ((mi1) obj2).dismiss();
                BackupRestoreActivity backupRestoreActivity4 = ((ye) obj5).f16730;
                if (!backupRestoreActivity4.isFinishing()) {
                    d43.m4315(backupRestoreActivity4, str, 1);
                    concurrentHashMap = backupRestoreActivity4.f18142;
                    mo4054 = crVar4.mo4054();
                    break;
                } else {
                    return;
                }
            case 5:
                IDMVpnService iDMVpnService = (IDMVpnService) obj5;
                i31 i31Var = (i31) obj2;
                ct ctVar = (ct) obj;
                byte[] bArr = (byte[]) obj4;
                yy yyVar2 = (yy) obj3;
                LruCache lruCache = IDMVpnService.f17865;
                try {
                    byte[] m10742 = iDMVpnService.m10742(i31Var.f7006, i31Var.f7009, false, ctVar);
                    byte[] m6868 = m10742 != null ? lt2.m6868(bArr, i31Var, m10742) : null;
                    if (iDMVpnService.m10746(ctVar)) {
                        yyVar2.m10270(m6868);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            case 6:
                ((JSInterface) obj5).lambda$captureMegaFrame$9((LightningView) obj2, (String) obj4, (String) obj3, (String) obj);
                return;
            case 7:
                ((JSInterface) obj5).lambda$grabDownloadLink$12((String) obj4, (LinkedHashMap) obj2, (String) obj3, (String) obj);
                return;
            case 8:
                DownloadInfo downloadInfo = (DownloadInfo) obj2;
                downloadInfo.loadAdditionalFileDetails(((MainActivity.a) obj5).getActivity());
                p7.m8078().m8117(new xd((ETextView) obj, downloadInfo, (View) obj4, (View) obj3, 22));
                return;
            case 9:
                String str2 = (String) obj4;
                lq0 lq0Var = (lq0) obj2;
                rn1 rn1Var = (rn1) obj;
                fn fnVar = (fn) obj3;
                ((hq) obj5).getClass();
                boolean m6290 = ji.m6290();
                if (m6290) {
                    try {
                        Trace.beginSection(ji.m6280(str2));
                    } finally {
                        if (m6290) {
                            Trace.endSection();
                        }
                    }
                }
                try {
                    lq0Var.invoke();
                    ts1 ts1Var = us1.f14846;
                    rn1Var.m8842(ts1Var);
                    fnVar.m5400(ts1Var);
                } catch (Throwable th2) {
                    rn1Var.m8842(new ss1(th2));
                    fnVar.m5399(th2);
                }
                if (m6290) {
                    return;
                } else {
                    return;
                }
            default:
                lz2.f9224.execute(new ty2((lz2) obj5, (String) obj, (String) obj3, (String) obj4, (String) obj2, false, SystemClock.elapsedRealtime()));
                return;
        }
        concurrentHashMap.remove(Integer.valueOf(mo4054));
        afVar.run();
    }
}
