package i;

import idm.internet.download.manager.IDMVpnService;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class sz0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13680;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ IDMVpnService f13681;

    public /* synthetic */ sz0(IDMVpnService iDMVpnService, int i2) {
        this.f13680 = i2;
        this.f13681 = iDMVpnService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f13680;
        IDMVpnService iDMVpnService = this.f13681;
        if (i2 != 0) {
            if (iDMVpnService.f17886 || !iDMVpnService.f17867.get()) {
                return;
            }
            iDMVpnService.m10758(true);
            return;
        }
        ThreadPoolExecutor threadPoolExecutor = iDMVpnService.f17887;
        try {
            iDMVpnService.m10749();
        } catch (RuntimeException unused) {
        } catch (Throwable th) {
            threadPoolExecutor.shutdownNow();
            throw th;
        }
        threadPoolExecutor.shutdownNow();
    }
}
