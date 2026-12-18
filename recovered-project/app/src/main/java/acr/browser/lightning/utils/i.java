package acr.browser.lightning.utils;

import acr.browser.lightning.utils.PageTranslator;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f443;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f444;

    public /* synthetic */ i(Object obj, int i2) {
        this.f443 = i2;
        this.f444 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f443;
        Object obj = this.f444;
        if (i2 == 0) {
            ((PageTranslator.Collection) obj).lambda$request$0();
        } else if (i2 != 1) {
            PageTranslator.lambda$scheduleUpdate$10((PageTranslator.Session) obj);
        } else {
            ((PageTranslator.Collection) obj).lambda$accept$6();
        }
    }
}
