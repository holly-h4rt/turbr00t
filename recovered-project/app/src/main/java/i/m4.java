package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import com.aspsine.multithreaddownload.util.AdblockerListSource;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class m4 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9344;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdblockerSourceManagementActivity f9345;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ AdblockerListSource f9346;

    public /* synthetic */ m4(AdblockerSourceManagementActivity adblockerSourceManagementActivity, AdblockerListSource adblockerListSource, int i2) {
        this.f9344 = i2;
        this.f9345 = adblockerSourceManagementActivity;
        this.f9346 = adblockerListSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f9344;
        AdblockerListSource adblockerListSource = this.f9346;
        AdblockerSourceManagementActivity adblockerSourceManagementActivity = this.f9345;
        if (i2 != 0) {
            adblockerSourceManagementActivity.lambda$showManualFilterSourceShareInfo$23(adblockerListSource);
        } else {
            adblockerSourceManagementActivity.lambda$showManualFilterSourceCopyInfo$24(adblockerListSource);
        }
    }
}
