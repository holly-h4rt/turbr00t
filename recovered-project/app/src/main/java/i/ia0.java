package i;

import acr.browser.lightning.activity.GrabberActivity;
import java.util.concurrent.ThreadFactory;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ia0 implements ThreadFactory {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f7119;

    public /* synthetic */ ia0(int i2) {
        this.f7119 = i2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread lambda$new$0;
        Thread lambda$new$1;
        int i2 = this.f7119;
        if (i2 == 0) {
            return new Thread(runnable, "DownloadDiagnostics");
        }
        if (i2 != 1) {
            lambda$new$1 = GrabberActivity.lambda$new$1(runnable);
            return lambda$new$1;
        }
        lambda$new$0 = GrabberActivity.lambda$new$0(runnable);
        return lambda$new$0;
    }
}
