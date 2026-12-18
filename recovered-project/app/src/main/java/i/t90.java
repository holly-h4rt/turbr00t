package i;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t90 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f13879;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ boolean f13880;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f13881;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f13882 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Throwable f13883;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f13884;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ va3 f13885;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f13886;

    public t90(DownloadService downloadService, va3 va3Var, String str, boolean z, boolean z2, boolean z3) {
        this.f13886 = downloadService;
        this.f13885 = va3Var;
        this.f13884 = str;
        this.f13879 = z;
        this.f13880 = z2;
        this.f13881 = z3;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        DownloadService downloadService;
        va3 va3Var;
        String m4666;
        LinkedHashMap linkedHashMap;
        try {
            StringBuilder sb = new StringBuilder();
            AtomicInteger atomicInteger = new AtomicInteger(0);
            va3 va3Var2 = va3.TWITTER;
            va3 va3Var3 = this.f13885;
            DownloadService downloadService2 = this.f13886;
            if (va3Var3 == va3Var2) {
                m4666 = "";
                va3Var = va3Var3;
                downloadService = downloadService2;
            } else {
                downloadService = downloadService2;
                va3Var = va3Var3;
                m4666 = d43.m4666(this.f13884, null, null, d43.m4567(downloadService2.getApplicationContext()).m7973(), 30000, d43.m4525(downloadService2.getApplicationContext()), null, atomicInteger, sb, null, false, null);
            }
            if (atomicInteger.get() > 0) {
                this.f13883 = atomicInteger.get() == 404 ? new Exception() : new Exception(sb.toString());
                return null;
            }
            if (TextUtils.isEmpty(m4666) && va3Var != va3Var2) {
                return null;
            }
            String replace = m4666.replace("&quot;", "\"");
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            va3 va3Var4 = va3.TUMBLR;
            String str = this.f13884;
            LinkedHashMap m4650 = va3Var == va3Var4 ? d43.m4650(replace, str) : va3Var == va3.REDDIT ? d43.m4639(sb3, replace, str) : va3Var == va3Var2 ? d43.m4648(null, str) : null;
            if (m4650 == null || m4650.size() == 0) {
                throw new Exception();
            }
            ArrayList arrayList = new ArrayList();
            HashSet m7379 = t80.m9252().m9257().m7379();
            long currentTimeMillis = System.currentTimeMillis();
            int i2 = 0;
            for (String str2 : m4650.keySet()) {
                i2++;
                if (m7379.contains(str2)) {
                    linkedHashMap = m4650;
                } else {
                    linkedHashMap = m4650;
                    DownloadInfo dir = new DownloadInfo(true).setDir(d43.m4505(downloadService.getApplicationContext(), d43.m4567(downloadService.getApplicationContext()).m7897(), 7, false));
                    dir.setWifiOnly(d43.m4561(downloadService.getApplicationContext(), false).f11001).setUri(str2).setRetry(d43.m4561(downloadService.getApplicationContext(), false).f11024).setAddedOn(currentTimeMillis).setMaxRetries(d43.m4561(downloadService.getApplicationContext(), false).f11026).setProxy(d43.m4561(downloadService.getApplicationContext(), false).m7973()).setThreadnum(d43.m4561(downloadService.getApplicationContext(), false).f11066, true).setDefaultLimits(downloadService.getApplicationContext()).setReferer(str).setSecureUri(this.f13879);
                    currentTimeMillis++;
                    if (sb3.length() > 0) {
                        dir.setNameOrig((i2 <= 0 || linkedHashMap.size() <= 1) ? sb3.toString() : TextUtils.concat(sb3, " - ", String.valueOf(i2)).toString());
                    }
                    if (t80.m9252().m9257().m7415(dir, null, false)) {
                        arrayList.add(dir);
                    }
                }
                m4650 = linkedHashMap;
            }
            if (arrayList.size() <= 0) {
                if (sb2.length() > 0) {
                    throw new Exception(sb2.toString());
                }
                return null;
            }
            if (this.f13880) {
                DownloadService.m10554(downloadService.getApplicationContext(), arrayList, false, R.id.date_asc);
            }
            this.f13882 = arrayList.size();
            downloadService.sendBroadcast(new Intent("com.turbr00t.idm:ACTION_DOWNLOAD_ROW_INSERTED"));
            return null;
        } catch (Throwable th) {
            this.f13883 = th;
            return null;
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        Context applicationContext;
        CharSequence string;
        Throwable th = this.f13883;
        boolean z = th instanceof sp1;
        boolean z2 = this.f13881;
        DownloadService downloadService = this.f13886;
        if (z) {
            if (f30.m5290(downloadService, true)) {
                d43.m4535(downloadService.getApplicationContext(), 200L);
            }
            if (!z2 || !d43.m4567(downloadService.getApplicationContext()).f11378) {
                va3 va3Var = va3.TUMBLR;
                va3 va3Var2 = this.f13885;
                if (va3Var2 == va3Var) {
                    applicationContext = downloadService.getApplicationContext();
                    string = TextUtils.concat(downloadService.getString(R.string.no_download_links), ". ", d43.m4451(downloadService, R.string.login_website_x, downloadService.getString(R.string.tumblr), downloadService.getString(R.string.app_name_browser)), ". ", downloadService.getString(R.string.reboot_required));
                } else if (va3Var2 == va3.REDDIT) {
                    applicationContext = downloadService.getApplicationContext();
                    string = TextUtils.concat(downloadService.getString(R.string.no_download_links), ". ", d43.m4451(downloadService, R.string.login_website_x, downloadService.getString(R.string.reddit), downloadService.getString(R.string.app_name_browser)), ". ", downloadService.getString(R.string.reboot_required));
                } else if (va3Var2 == va3.TWITTER) {
                    applicationContext = downloadService.getApplicationContext();
                    string = TextUtils.concat(downloadService.getString(R.string.no_download_links), ". ", d43.m4451(downloadService, R.string.login_website_x, downloadService.getString(R.string.twitter), downloadService.getString(R.string.app_name_browser)), ". ", downloadService.getString(R.string.reboot_required));
                }
                d43.m4315(applicationContext, string, 1);
            }
        } else {
            int i2 = this.f13882;
            boolean z3 = this.f13880;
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
                    d43.m4244(applicationContext2, downloadService.getString(i3, Integer.valueOf(this.f13882)), 1);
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
                    string = this.f13883.getMessage();
                    d43.m4315(applicationContext, string, 1);
                }
            }
        }
        p7.m8078().m8118(new n1(this, 19), 3500L);
    }
}
