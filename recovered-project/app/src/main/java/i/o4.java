package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class o4 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10521;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdblockerSourceManagementActivity f10522;

    public /* synthetic */ o4(AdblockerSourceManagementActivity adblockerSourceManagementActivity, int i2) {
        this.f10521 = i2;
        this.f10522 = adblockerSourceManagementActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f10521;
        AdblockerSourceManagementActivity adblockerSourceManagementActivity = this.f10522;
        if (i2 != 0) {
            adblockerSourceManagementActivity.finish();
        } else {
            adblockerSourceManagementActivity.lambda$onBackPressed$15();
        }
    }
}
