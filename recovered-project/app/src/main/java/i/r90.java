package i;

import android.content.Context;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r90 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f12801;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ boolean f12802;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ v90 f12803;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f12804 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Throwable f12805;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f12806;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ va3 f12807;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ boolean f12808;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f12809;

    public r90(DownloadService downloadService, va3 va3Var, String str, boolean z, boolean z2, v90 v90Var, boolean z3) {
        this.f12809 = downloadService;
        this.f12807 = va3Var;
        this.f12806 = str;
        this.f12801 = z;
        this.f12802 = z2;
        this.f12803 = v90Var;
        this.f12808 = z3;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        ak0 m4600;
        DownloadService downloadService = this.f12809;
        try {
            va3 va3Var = this.f12807;
            va3 va3Var2 = va3.PINTEREST;
            String str = this.f12806;
            m4600 = va3Var == va3Var2 ? d43.m4600(null, str) : va3Var == va3.GOOGLE_APP_IMAGE ? d43.m4527(null, str) : d43.m4654(null, str);
        } catch (Throwable th) {
            this.f12805 = th;
        }
        if (m4600 == null) {
            throw new Exception();
        }
        String str2 = m4600.f2765;
        String str3 = m4600.f2764;
        if (!t80.m9252().m9257().m7379().contains(str3)) {
            DownloadInfo dir = new DownloadInfo(true).setDir(d43.m4505(downloadService.getApplicationContext(), d43.m4567(downloadService.getApplicationContext()).m7897(), 7, false));
            dir.setWifiOnly(d43.m4561(downloadService.getApplicationContext(), false).f11001).setUri(str3).setRetry(d43.m4561(downloadService.getApplicationContext(), false).f11024).setSecureUri(this.f12801).setMaxRetries(d43.m4561(downloadService.getApplicationContext(), false).f11026).setProxy(d43.m4561(downloadService.getApplicationContext(), false).m7973()).setThreadnum(d43.m4561(downloadService.getApplicationContext(), false).f11066, true).setDefaultLimits(downloadService.getApplicationContext()).setReferer(m4600.f2763).setNameTitle(str2);
            boolean z = this.f12802;
            if (!z) {
                dir.setNameOrig(str2);
            }
            if (!t80.m9252().m9257().m7422(dir, null)) {
                dir = null;
            }
            if (dir != null) {
                if (z) {
                    v90 v90Var = this.f12803;
                    z4 z4Var = new z4(28, this, dir);
                    kr2 kr2Var = DownloadService.f17625;
                    downloadService.m10655(v90Var, z4Var);
                }
                this.f12804 = 1;
            }
        }
        return null;
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        Context applicationContext;
        String string;
        Throwable th = this.f12805;
        boolean z = th instanceof sp1;
        boolean z2 = this.f12808;
        DownloadService downloadService = this.f12809;
        if (z) {
            if (f30.m5290(downloadService, true)) {
                d43.m4535(downloadService.getApplicationContext(), 200L);
            }
            if (!z2 || !d43.m4567(downloadService.getApplicationContext()).f11378) {
                va3 va3Var = va3.PINTEREST;
                va3 va3Var2 = this.f12807;
                d43.m4315(downloadService.getApplicationContext(), TextUtils.concat(downloadService.getString(R.string.no_download_links), ". ", d43.m4451(downloadService, R.string.login_website_x, downloadService.getString(va3Var2 == va3Var ? R.string.pinterest : va3Var2 == va3.GOOGLE_APP_IMAGE ? R.string.google : R.string.tiktok), downloadService.getString(R.string.app_name_browser)), ". ", downloadService.getString(R.string.reboot_required)), 1);
            }
        } else {
            int i2 = this.f12804;
            boolean z3 = this.f12802;
            int i3 = R.string.n_links_added;
            if (i2 > 0) {
                if ((d43.m4567(downloadService.getApplicationContext()).m7934() <= 0 || !z3) && f30.m5290(downloadService, false)) {
                    d43.m4535(downloadService.getApplicationContext(), 200L);
                }
                if (!z2 || !d43.m4567(downloadService.getApplicationContext()).f11378) {
                    Context applicationContext2 = downloadService.getApplicationContext();
                    if (z3) {
                        i3 = R.string.n_links_downloaded;
                    }
                    d43.m4244(applicationContext2, downloadService.getString(i3, Integer.valueOf(this.f12804)), 1);
                }
            } else if (th == null || TextUtils.isEmpty(th.getMessage())) {
                if (f30.m5290(downloadService, true)) {
                    d43.m4535(downloadService.getApplicationContext(), 200L);
                }
                if (!z2 || !d43.m4567(downloadService.getApplicationContext()).f11378) {
                    applicationContext = downloadService.getApplicationContext();
                    if (z3) {
                        i3 = R.string.n_links_downloaded;
                    }
                    string = downloadService.getString(i3, 0);
                    d43.m4315(applicationContext, string, 1);
                }
            } else {
                if (f30.m5290(downloadService, true)) {
                    d43.m4535(downloadService.getApplicationContext(), 200L);
                }
                if (!z2 || !d43.m4567(downloadService.getApplicationContext()).f11378) {
                    applicationContext = downloadService.getApplicationContext();
                    string = this.f12805.getMessage();
                    d43.m4315(applicationContext, string, 1);
                }
            }
        }
        p7.m8078().m8118(new n1(this, 17), 3500L);
    }
}
