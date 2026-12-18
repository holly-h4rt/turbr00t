package i;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s90 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f13391;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ boolean f13392;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f13393;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f13394 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Throwable f13395;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f13396;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f13397;

    public s90(DownloadService downloadService, boolean z, String str, boolean z2, boolean z3) {
        this.f13393 = downloadService;
        this.f13397 = z;
        this.f13396 = str;
        this.f13391 = z2;
        this.f13392 = z3;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        boolean z;
        DownloadService downloadService = this.f13393;
        try {
            boolean z2 = d43.m4561(downloadService.getApplicationContext(), false).f11001;
            boolean m7973 = d43.m4561(downloadService.getApplicationContext(), false).m7973();
            String m7897 = d43.m4567(downloadService.getApplicationContext()).m7897();
            ArrayList arrayList = new ArrayList();
            boolean z3 = this.f13397;
            String str = this.f13396;
            ArrayList<ck1> m4530 = z3 ? d43.m4530(downloadService, str, m7973, null) : d43.m4571(downloadService, str, m7973, null);
            if (m4530 == null || m4530.size() == 0) {
                throw new Exception();
            }
            HashSet m7379 = t80.m9252().m9257().m7379();
            long currentTimeMillis = System.currentTimeMillis();
            for (ck1 ck1Var : m4530) {
                if (m7379.contains(ck1Var.f3768)) {
                    z = z2;
                } else {
                    DownloadInfo dir = new DownloadInfo(true).setDir(m7897 + "/" + ck1Var.f3769);
                    z = z2;
                    dir.setWifiOnly(z2).setUri(ck1Var.f3768).setType(ck1Var.f3758).setResume(true).setLength(ck1Var.m4010(true)).setName(ck1Var.f3762).setReferer(ck1Var.f3768).setType(d43.m4533(ck1Var.f3762, null)).setRetry(d43.m4561(downloadService.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(downloadService.getApplicationContext(), false).f11026).setProxy(m7973).setAddedOn(currentTimeMillis).setThreadnum(d43.m4561(downloadService.getApplicationContext(), false).f11066, true).setDefaultLimits(downloadService.getApplicationContext()).setAdditionalFields(d43.m4459(d43.m4576("key", "iv", ck1Var.f3761, ck1Var.f3765)));
                    currentTimeMillis++;
                    downloadService.getApplicationContext();
                    dir.setName(d43.m4506(dir, false));
                    if (t80.m9252().m9257().m7415(dir, null, false)) {
                        arrayList.add(dir);
                    }
                }
                z2 = z;
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            if (this.f13391) {
                DownloadService.m10554(downloadService.getApplicationContext(), arrayList, false, R.id.date_asc);
            }
            this.f13394 = arrayList.size();
            downloadService.sendBroadcast(new Intent("com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED"));
            return null;
        } catch (Throwable th) {
            this.f13395 = th;
            return null;
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        Context applicationContext;
        String string;
        Throwable th = this.f13395;
        boolean z = th instanceof sp1;
        boolean z2 = this.f13392;
        DownloadService downloadService = this.f13393;
        if (z) {
            if (f30.m5290(downloadService, true)) {
                d43.m4535(downloadService.getApplicationContext(), 200L);
            }
            if (!z2 || !d43.m4567(downloadService.getApplicationContext()).f11378) {
                applicationContext = downloadService.getApplicationContext();
                string = downloadService.getString(R.string.no_download_links);
                d43.m4315(applicationContext, string, 1);
            }
        } else {
            int i2 = this.f13394;
            boolean z3 = this.f13391;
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
                    d43.m4244(applicationContext2, downloadService.getString(i3, Integer.valueOf(this.f13394)), 1);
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
                    string = this.f13395.getMessage();
                    d43.m4315(applicationContext, string, 1);
                }
            }
        }
        p7.m8078().m8118(new n1(this, 18), 3500L);
    }
}
