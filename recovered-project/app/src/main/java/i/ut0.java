package i;

import acr.browser.lightning.utils.AdBlock;
import android.app.Activity;
import android.content.Context;
import idm.internet.download.manager.HostsManagement;
import java.io.File;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ut0 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14847;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final File f14848;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ wt0 f14849;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Throwable f14850;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut0(wt0 wt0Var, Activity activity, int i2) {
        super(activity, false, -1);
        this.f14847 = i2;
        this.f14849 = wt0Var;
        this.f14848 = new File(((HostsManagement) wt0Var.f15902.f16384.f5395).getFilesDir(), AdBlock.BLOCKED_DOMAINS_LIST_FILE_NAME);
        this.f14850 = null;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        try {
            f5.m5307(this.f14849.f15902.f16384, this.f14848);
        } catch (Throwable th) {
            this.f14850 = th;
        }
        return null;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r7) {
        Context applicationContext;
        f5 f5Var;
        int i2 = this.f14847;
        File file = this.f14848;
        wt0 wt0Var = this.f14849;
        Throwable th = this.f14850;
        if (i2 != 0) {
            xt0 xt0Var = wt0Var.f15902;
            if (th == null) {
                try {
                    d43.m4236((HostsManagement) xt0Var.f16384.f5395, "Checkout " + xt0Var.f16383.f12508, "", file.getAbsolutePath());
                } catch (Exception e) {
                    d43.m4315(((HostsManagement) xt0Var.f16384.f5395).getApplicationContext(), e.getMessage(), 1);
                }
                super.onPostExecute(r7);
            }
            f5Var = xt0Var.f16384;
        } else {
            xt0 xt0Var2 = wt0Var.f15902;
            if (th == null) {
                try {
                    d43.m4304((HostsManagement) xt0Var2.f16384.f5395, file.getAbsolutePath());
                } catch (Exception e2) {
                    e = e2;
                    applicationContext = ((HostsManagement) xt0Var2.f16384.f5395).getApplicationContext();
                }
                super.onPostExecute(r7);
            }
            f5Var = xt0Var2.f16384;
        }
        applicationContext = ((HostsManagement) f5Var.f5395).getApplicationContext();
        e = this.f14850;
        d43.m4315(applicationContext, e.getMessage(), 1);
        super.onPostExecute(r7);
    }
}
