package i;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.HostsManagement;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vt0 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15430;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f15431;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vt0(li1 li1Var, Activity activity, int i2) {
        super(activity, false, -1);
        this.f15430 = i2;
        this.f15431 = li1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt0(MainActivity mainActivity, Activity activity) {
        super(activity, true, -1, activity.getString(R.string.working));
        this.f15430 = 1;
        this.f15431 = mainActivity;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f15430;
        Object obj = this.f15431;
        if (i2 == 0) {
            wt0 wt0Var = (wt0) ((mz) obj).f9939;
            try {
                new lx0(((HostsManagement) wt0Var.f15902.f16384.f5395).getFilesDir(), wt0Var.f15902.f16383.f12510).m7000();
            } catch (Throwable unused) {
            }
            try {
                mz m9257 = t80.m9252().m9257();
                qt0 qt0Var = wt0Var.f15902.f16383;
                int i3 = qt0Var.f12509;
                String str = qt0Var.f12510;
                om2 om2Var = (om2) m9257.f9939;
                om2Var.getClass();
                ((cz) om2Var.f10826).getWritableDatabase().execSQL("delete from hosts_files where _id = ? or file_name = ?", new Object[]{Integer.valueOf(i3), str});
            } catch (Throwable unused2) {
            }
        } else if (i2 == 1) {
            ((ActivityManager) ((MainActivity) obj).getSystemService("activity")).clearApplicationUserData();
        } else if (i2 == 2) {
            pf1 pf1Var = (pf1) ((fd1) obj).f5531;
            try {
                t80.m9252().m9258(pf1Var.f11678.getUUID());
            } catch (Throwable unused3) {
            }
            t80.m9252().m9257().m7422(pf1Var.f11678, pf1Var.f11681);
        } else {
            if (i2 != 3) {
                if (i2 == 4) {
                    pf1 pf1Var2 = (pf1) ((fd1) obj).f5531;
                    try {
                        t80.m9252().m9258(pf1Var2.f11678.getUUID());
                    } catch (Throwable unused4) {
                    }
                    t80.m9252().m9257().m7422(pf1Var2.f11678, pf1Var2.f11681);
                    DownloadService.m10560(pf1Var2.f11680.getApplicationContext(), pf1Var2.f11678, false);
                    return null;
                }
                pf1 pf1Var3 = (pf1) obj;
                DownloadInfo downloadInfo = pf1Var3.f11678;
                try {
                    t80.m9252().m9258(downloadInfo.getUUID());
                } catch (Throwable unused5) {
                }
                t80.m9252().m9257().m7422(downloadInfo, pf1Var3.f11681);
                DownloadService.m10560(pf1Var3.f11680.getApplicationContext(), downloadInfo, false);
                return null;
            }
            pf1 pf1Var4 = (pf1) obj;
            DownloadInfo downloadInfo2 = pf1Var4.f11678;
            try {
                t80.m9252().m9258(downloadInfo2.getUUID());
            } catch (Throwable unused6) {
            }
            t80.m9252().m9257().m7422(downloadInfo2, pf1Var4.f11681);
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        int i2 = this.f15430;
        if (i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) {
            onPostExecute((Void) obj);
        } else {
            super.onPostExecute(obj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r0 == 5) goto L12;
     */
    @Override // i.kr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPostExecute(Void r5) {
        Context applicationContext;
        MainActivity mainActivity;
        int i2 = this.f15430;
        Object obj = this.f15431;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                    }
                }
                super.onPostExecute(r5);
                mainActivity = ((pf1) obj).f11680;
                applicationContext = mainActivity.getApplicationContext();
                d43.m4244(applicationContext, mainActivity.getString(R.string.import_download_success), 1);
                return;
            }
            super.onPostExecute(r5);
            pf1 pf1Var = (pf1) ((fd1) obj).f5531;
            applicationContext = pf1Var.f11680.getApplicationContext();
            mainActivity = pf1Var.f11680;
            d43.m4244(applicationContext, mainActivity.getString(R.string.import_download_success), 1);
            return;
        }
        wt0 wt0Var = (wt0) ((mz) obj).f9939;
        new tt0((HostsManagement) wt0Var.f15902.f16384.f5395).execute();
        d43.m4244(((HostsManagement) wt0Var.f15902.f16384.f5395).getApplicationContext(), ((HostsManagement) wt0Var.f15902.f16384.f5395).getString(R.string.success_action), 1);
        super.onPostExecute(r5);
    }
}
