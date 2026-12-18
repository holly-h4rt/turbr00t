package i;

import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class w80 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15600;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f15601;

    public /* synthetic */ w80(DownloadService downloadService, int i2) {
        this.f15600 = i2;
        this.f15601 = downloadService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f15600;
        DownloadService downloadService = this.f15601;
        switch (i2) {
            case 0:
                kr2 kr2Var = DownloadService.f17625;
                if (downloadService.f17641.size() == 0 && downloadService.f17643.m10272() == 0) {
                    downloadService.m10643();
                    return;
                }
                return;
            case 1:
                kr2 kr2Var2 = DownloadService.f17625;
                try {
                    downloadService.f17694.m9271(downloadService, null);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                kr2 kr2Var3 = DownloadService.f17625;
                rz0.m9058(downloadService.getApplicationContext());
                return;
            case 8:
                kr2 kr2Var4 = DownloadService.f17625;
                try {
                    downloadService.O.decrementAndGet();
                    if (downloadService.f17641.size() == 0 && downloadService.f17643.m10272() == 0) {
                        downloadService.m10693();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            case 9:
                int i3 = downloadService.f17698.get();
                do {
                    try {
                        synchronized (downloadService.f17697) {
                            kr2 kr2Var5 = downloadService.f17650;
                            if (kr2Var5 != null && downloadService.m10617(downloadService.f17693.get())) {
                                kr2Var5.stop();
                                downloadService.f17650 = null;
                            }
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    i3 = downloadService.f17698.addAndGet(-i3);
                } while (i3 > 0);
                return;
            case 10:
                kr2 kr2Var6 = DownloadService.f17625;
                downloadService.m10672(rz0.m8997(downloadService.getApplicationContext(), -1), null, true);
                return;
            default:
                kr2 kr2Var7 = DownloadService.f17625;
                d43.m4315(downloadService.getApplicationContext(), downloadService.getString(R.string.ip_filter_add_error), 1);
                return;
        }
    }
}
