package i;

import acr.browser.lightning.view.JSInterface;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class v31 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14972;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ JSInterface f14973;

    public /* synthetic */ v31(JSInterface jSInterface, int i2) {
        this.f14972 = i2;
        this.f14973 = jSInterface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14972;
        JSInterface jSInterface = this.f14973;
        if (i2 == 0) {
            jSInterface.lambda$pageFinished$3();
            return;
        }
        if (i2 == 1) {
            jSInterface.lambda$onTranslatedContentChanged$37();
            return;
        }
        if (i2 == 2) {
            jSInterface.lambda$startVoiceSearch$33();
            return;
        }
        if (i2 == 3) {
            jSInterface.lambda$openStartPageImageUpload$23();
            return;
        }
        if (i2 == 4) {
            jSInterface.lambda$clearStartPagePastedImage$24();
        } else if (i2 != 5) {
            jSInterface.lambda$destroy$1();
        } else {
            jSInterface.lambda$showHtmlMulti$13();
        }
    }
}
