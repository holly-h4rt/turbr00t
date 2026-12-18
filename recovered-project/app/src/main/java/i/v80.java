package i;

import android.os.Handler;
import android.os.Process;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class v80 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15056;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f15057;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ long f15058;

    public /* synthetic */ v80(DownloadService downloadService, long j, int i2) {
        this.f15056 = i2;
        this.f15057 = downloadService;
        this.f15058 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean m10564;
        int i2 = this.f15056;
        if (i2 != 0) {
            boolean z = true;
            if (i2 == 1) {
                DownloadService downloadService = this.f15057;
                long j = this.f15058;
                kr2 kr2Var = DownloadService.f17625;
                try {
                    HashSet hashSet = new HashSet();
                    downloadService.f17643.m10268(new z80(hashSet, 1));
                    synchronized (DownloadService.f17633) {
                        Iterator it = downloadService.f17644.values().iterator();
                        while (it.hasNext()) {
                            hashSet.add(Long.valueOf(((u90) it.next()).f14514));
                        }
                        Iterator it2 = downloadService.f17641.values().iterator();
                        while (it2.hasNext()) {
                            DownloadInfo mo5748 = ((ym) it2.next()).mo5748();
                            if (mo5748.isSystemDownload() && !mo5748.isFinished() && !mo5748.isDeleted() && mo5748.getSystemDownloadId() >= 0) {
                                hashSet.add(Long.valueOf(mo5748.getSystemDownloadId()));
                            }
                        }
                        m10564 = DownloadService.m10564(downloadService.getApplicationContext(), hashSet);
                    }
                    z = m10564;
                } catch (RuntimeException unused) {
                }
                if (z) {
                    return;
                }
                downloadService.f17668.post(new v80(downloadService, j, 0));
                return;
            }
            int i3 = 4;
            if (i2 == 2) {
                DownloadService downloadService2 = this.f15057;
                long j2 = this.f15058;
                kr2 kr2Var2 = DownloadService.f17625;
                if (kr2Var2 != null && (kr2Var2.f8543.get() > 0 || !DownloadService.f17625.f8546.isEmpty())) {
                    downloadService2.f17668.postDelayed(new v80(downloadService2, j2, i3), 500L);
                    return;
                }
                if (!DownloadService.f17626 && downloadService2.f17645.get() && j2 == DownloadService.f17631.get()) {
                    Handler handler = DownloadService.f17627;
                    e5 e5Var = DownloadService.f17637;
                    handler.removeCallbacks(e5Var);
                    e5Var.run();
                    v80 v80Var = new v80(downloadService2, j2, 5);
                    if (downloadService2.f17688 == null) {
                        v80Var.run();
                        return;
                    }
                    ma0 ma0Var = downloadService2.f17688;
                    z4 z4Var = new z4(24, downloadService2, v80Var);
                    synchronized (ma0Var) {
                        if (ma0Var.f9504) {
                            z4Var.run();
                        } else {
                            ma0Var.f9505.add(z4Var);
                            if (!ma0Var.f9501) {
                                ma0Var.f9501 = true;
                                try {
                                    ma0Var.f9500.execute(new n1(ma0Var, 20));
                                    ma0Var.f9500.shutdown();
                                    return;
                                } catch (Throwable unused2) {
                                    ma0Var.f9500.shutdownNow();
                                    return;
                                }
                            }
                        }
                        return;
                    }
                }
                return;
            }
            if (i2 != 3) {
                DownloadService downloadService3 = this.f15057;
                long j3 = this.f15058;
                if (i2 == 4) {
                    kr2 kr2Var3 = DownloadService.f17625;
                    downloadService3.m10604(j3);
                    return;
                } else {
                    if (downloadService3.f17645.get() && j3 == DownloadService.f17631.get()) {
                        Process.killProcess(Process.myPid());
                        return;
                    }
                    return;
                }
            }
        }
        DownloadService downloadService4 = this.f15057;
        long j4 = this.f15058;
        kr2 kr2Var4 = DownloadService.f17625;
        downloadService4.m10604(j4);
    }
}
