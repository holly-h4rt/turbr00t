package i;

import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class g90 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f6005;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6006;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f6007;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6008;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f6009;

    public /* synthetic */ g90(Object obj, boolean z, boolean z2, Object obj2, int i2) {
        this.f6006 = i2;
        this.f6007 = obj;
        this.f6009 = z;
        this.f6008 = z2;
        this.f6005 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p7 m8078;
        Runnable h90Var;
        Context applicationContext;
        String string;
        Context applicationContext2;
        String string2;
        int i2 = this.f6006;
        Object obj = this.f6005;
        boolean z = this.f6008;
        boolean z2 = this.f6009;
        Object obj2 = this.f6007;
        int i3 = 0;
        int i4 = 1;
        if (i2 == 0) {
            i90 i90Var = (i90) obj2;
            DownloadInfo downloadInfo = (DownloadInfo) obj;
            DownloadService downloadService = i90Var.f7097;
            if (z2) {
                if ((d43.m4567(downloadService.getApplicationContext()).m7934() <= 0 || !d43.m4567(downloadService.getApplicationContext()).f11013) && f30.m5290(downloadService, false)) {
                    d43.m4535(downloadService.getApplicationContext(), 200L);
                }
                if (!z || !d43.m4567(downloadService.getApplicationContext()).f11378) {
                    if (d43.m4567(downloadService.getApplicationContext()).f11013) {
                        applicationContext = downloadService.getApplicationContext();
                        string = downloadService.getString(R.string.downloading_file, downloadInfo.getName());
                    } else {
                        applicationContext = downloadService.getApplicationContext();
                        string = downloadService.getString(R.string.added_file, downloadInfo.getName());
                    }
                    d43.m4244(applicationContext, string, 1);
                }
            }
            m8078 = p7.m8078();
            h90Var = new h90(i90Var, i3);
        } else if (i2 != 1) {
            l90 l90Var = (l90) obj2;
            DownloadInfo downloadInfo2 = (DownloadInfo) obj;
            DownloadService downloadService2 = l90Var.f8881;
            if (z2) {
                if ((d43.m4567(downloadService2.getApplicationContext()).m7934() <= 0 || !d43.m4567(downloadService2.getApplicationContext()).f11013) && f30.m5290(downloadService2, false)) {
                    d43.m4535(downloadService2.getApplicationContext(), 200L);
                }
                if (!z || !d43.m4567(downloadService2.getApplicationContext()).f11378) {
                    if (d43.m4567(downloadService2.getApplicationContext()).f11013) {
                        applicationContext2 = downloadService2.getApplicationContext();
                        string2 = downloadService2.getString(R.string.downloading_file, downloadInfo2.getName());
                    } else {
                        applicationContext2 = downloadService2.getApplicationContext();
                        string2 = downloadService2.getString(R.string.added_file, downloadInfo2.getName());
                    }
                    d43.m4244(applicationContext2, string2, 1);
                }
            }
            m8078 = p7.m8078();
            h90Var = new j90(l90Var, 3);
        } else {
            i90 i90Var2 = (i90) obj2;
            String str = (String) obj;
            DownloadService downloadService3 = i90Var2.f7097;
            if (z2) {
                if (f30.m5290(downloadService3, true)) {
                    d43.m4535(downloadService3.getApplicationContext(), 200L);
                }
                if (!z || !d43.m4567(downloadService3.getApplicationContext()).f11378) {
                    d43.m4315(downloadService3.getApplicationContext(), str, 1);
                }
            }
            m8078 = p7.m8078();
            h90Var = new h90(i90Var2, i4);
        }
        m8078.m8118(h90Var, 3500L);
    }
}
