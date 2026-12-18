package i;

import android.app.Activity;
import android.util.LruCache;
import android.widget.TextView;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.rengwuxian.materialedittext.ESwitch;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.IDMVpnService;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.io.File;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ke implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f8355;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f8356;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f8357;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8358;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f8359;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f8360;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f8361;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f8362;

    public /* synthetic */ ke(IDMVpnService iDMVpnService, String str, yz0 yz0Var, byte[] bArr, i31 i31Var, byte[] bArr2, yy yyVar, ct ctVar) {
        this.f8358 = 3;
        this.f8359 = iDMVpnService;
        this.f8357 = str;
        this.f8361 = yz0Var;
        this.f8360 = i31Var;
        this.f8355 = bArr2;
        this.f8356 = yyVar;
        this.f8362 = ctVar;
    }

    public /* synthetic */ ke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i2) {
        this.f8358 = i2;
        this.f8359 = obj;
        this.f8361 = obj2;
        this.f8360 = obj3;
        this.f8355 = obj4;
        this.f8356 = obj5;
        this.f8357 = obj6;
        this.f8362 = obj7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mi1 mi1Var;
        Exception exc;
        lx0 lx0Var;
        int i2 = this.f8358;
        Object obj = this.f8359;
        int i3 = 1;
        if (i2 == 0) {
            BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) obj;
            cr crVar = (cr) this.f8361;
            mc mcVar = (mc) this.f8360;
            mi1 mi1Var2 = (mi1) this.f8355;
            List list = (List) this.f8356;
            String str = (String) this.f8357;
            bf bfVar = (bf) this.f8362;
            int i4 = BackupRestoreActivity.f18095;
            try {
                File file = new File(backupRestoreActivity.getCacheDir(), "restore_backup");
                if (!file.exists()) {
                    try {
                        file.mkdirs();
                    } catch (Exception e) {
                        exc = e;
                        mi1Var = mi1Var2;
                        backupRestoreActivity.runOnUiThread(new o7(backupRestoreActivity, mi1Var, exc, 5));
                        return;
                    }
                }
                lx0Var = new lx0(File.createTempFile("idm_restore_", ".1dmbak", file));
                mi1Var = mi1Var2;
            } catch (Exception e2) {
                e = e2;
                mi1Var = mi1Var2;
            }
            try {
                crVar.mo4058(mcVar.f9548, lx0Var, mcVar.f9550, new je(backupRestoreActivity, mi1Var2, i3), new ue(backupRestoreActivity, mi1Var2, lx0Var, list, str, bfVar));
                return;
            } catch (Exception e3) {
                e = e3;
                exc = e;
                backupRestoreActivity.runOnUiThread(new o7(backupRestoreActivity, mi1Var, exc, 5));
                return;
            }
        }
        if (i2 == 1) {
            CustomDNSInfo customDNSInfo = (CustomDNSInfo) obj;
            MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) this.f8361;
            Activity activity = (Activity) this.f8360;
            Integer num = (Integer) this.f8355;
            MaterialBetterSpinner materialBetterSpinner2 = (MaterialBetterSpinner) this.f8356;
            String[] strArr = (String[]) this.f8357;
            String[] strArr2 = (String[]) this.f8362;
            List<String> allDnsOptionsForDropdown = customDNSInfo.getAllDnsOptionsForDropdown(customDNSInfo.getType(), false);
            List<String> allDnsOptionsForDropdown2 = customDNSInfo.getAllDnsOptionsForDropdown(customDNSInfo.getType(), true);
            materialBetterSpinner.setAdapter(new rh1(activity, num, allDnsOptionsForDropdown, 3));
            materialBetterSpinner2.setAdapter(new rh1(activity, num, allDnsOptionsForDropdown2, 3));
            if (!idm.internet.download.manager.a.m10868(materialBetterSpinner, customDNSInfo, false, strArr[0])) {
                idm.internet.download.manager.a.m10865(materialBetterSpinner, allDnsOptionsForDropdown, customDNSInfo.getDnsServerIpv4());
            }
            if (idm.internet.download.manager.a.m10868(materialBetterSpinner2, customDNSInfo, true, strArr2[0])) {
                return;
            }
            idm.internet.download.manager.a.m10865(materialBetterSpinner2, allDnsOptionsForDropdown2, customDNSInfo.getDnsServerIpv6());
            return;
        }
        if (i2 == 2) {
            MaterialBetterSpinner materialBetterSpinner3 = (MaterialBetterSpinner) this.f8361;
            MaterialBetterSpinner materialBetterSpinner4 = (MaterialBetterSpinner) this.f8360;
            TextView textView = (TextView) this.f8355;
            TextView textView2 = (TextView) this.f8356;
            TextView textView3 = (TextView) this.f8357;
            TextView textView4 = (TextView) this.f8362;
            boolean isChecked = ((ESwitch) obj).isChecked();
            materialBetterSpinner3.setEnabled(isChecked);
            materialBetterSpinner4.setEnabled(isChecked);
            textView.setEnabled(isChecked);
            textView2.setEnabled(isChecked);
            textView3.setEnabled(isChecked);
            textView4.setEnabled(isChecked);
            return;
        }
        IDMVpnService iDMVpnService = (IDMVpnService) obj;
        String str2 = (String) this.f8357;
        yz0 yz0Var = (yz0) this.f8361;
        i31 i31Var = (i31) this.f8360;
        byte[] bArr = (byte[]) this.f8355;
        yy yyVar = (yy) this.f8356;
        ct ctVar = (ct) this.f8362;
        LruCache lruCache = IDMVpnService.f17865;
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (iDMVpnService.f17876.get(str2) == yz0Var) {
            byte[] m10742 = iDMVpnService.m10742(bArr, i31Var.f7009, true, ctVar);
            if (m10742 == null || !iDMVpnService.m10746(ctVar)) {
                synchronized (yz0Var.f17051) {
                    if (iDMVpnService.f17876.get(str2) == yz0Var) {
                        int i5 = yz0Var.f17044;
                        if (i5 > 0) {
                            yz0Var.f17044 = i5 - 1;
                        }
                        iDMVpnService.m10752(str2, yz0Var, i31Var, yyVar);
                    }
                }
                return;
            }
            byte[] bArr2 = new byte[m10742.length + 2];
            bArr2[0] = (byte) ((m10742.length >> 8) & 255);
            bArr2[1] = (byte) (m10742.length & 255);
            System.arraycopy(m10742, 0, bArr2, 2, m10742.length);
            synchronized (yz0Var.f17051) {
                try {
                    if (iDMVpnService.f17876.get(str2) == yz0Var && iDMVpnService.m10746(ctVar)) {
                        yz0Var.f17041.add(bArr2);
                        int i6 = yz0Var.f17044;
                        if (i6 > 0) {
                            yz0Var.f17044 = i6 - 1;
                        }
                        iDMVpnService.m10752(str2, yz0Var, i31Var, yyVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
            th.getMessage();
        }
    }
}
