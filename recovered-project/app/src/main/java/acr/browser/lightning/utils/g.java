package acr.browser.lightning.utils;

import acr.browser.lightning.utils.PageTranslator;
import java.util.concurrent.ThreadFactory;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements ThreadFactory {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f440;

    public /* synthetic */ g(int i2) {
        this.f440 = i2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return this.f440 != 0 ? PageTranslator.Worker.lambda$create$0(runnable) : PageTranslator.CollectWorker.lambda$create$0(runnable);
    }
}
