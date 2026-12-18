package i;

import acr.browser.lightning.activity.ReadingActivity;
import acr.browser.lightning.view.JSInterface;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class f90 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5440;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f5441;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f5442;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f5443;

    public /* synthetic */ f90(Object obj, boolean z, boolean z2, int i2) {
        this.f5440 = i2;
        this.f5442 = obj;
        this.f5441 = z;
        this.f5443 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p7 m8078;
        Runnable h90Var;
        int i2 = this.f5440;
        boolean z = this.f5443;
        boolean z2 = this.f5441;
        Object obj = this.f5442;
        int i3 = 2;
        if (i2 == 0) {
            i90 i90Var = (i90) obj;
            DownloadService downloadService = i90Var.f7097;
            if (z2) {
                if (f30.m5290(downloadService, true)) {
                    d43.m4535(downloadService.getApplicationContext(), 200L);
                }
                if (!z || !d43.m4567(downloadService.getApplicationContext()).f11378) {
                    d43.m4315(downloadService.getApplicationContext(), downloadService.getString(R.string.torrent_exists), 1);
                }
            }
            m8078 = p7.m8078();
            h90Var = new h90(i90Var, i3);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    ((ReadingActivity) obj).lambda$toggleTTSIcon$2(z2, z);
                    return;
                } else {
                    ((JSInterface) obj).lambda$notifyMediaPlaying$40(z2, z);
                    return;
                }
            }
            l90 l90Var = (l90) obj;
            DownloadService downloadService2 = l90Var.f8881;
            if (z2) {
                if (f30.m5290(downloadService2, true)) {
                    d43.m4535(downloadService2.getApplicationContext(), 200L);
                }
                if (!z || !d43.m4567(downloadService2.getApplicationContext()).f11378) {
                    d43.m4315(downloadService2.getApplicationContext(), downloadService2.getString(R.string.download_exists), 1);
                }
            }
            m8078 = p7.m8078();
            h90Var = new j90(l90Var, 4);
        }
        m8078.m8118(h90Var, 3500L);
    }
}
