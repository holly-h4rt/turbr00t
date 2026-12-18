package i;

import acr.browser.lightning.view.JSInterface;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class w31 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15542;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ JSInterface f15543;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f15544;

    public /* synthetic */ w31(JSInterface jSInterface, String str, int i2) {
        this.f15542 = i2;
        this.f15543 = jSInterface;
        this.f15544 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f15542;
        String str = this.f15544;
        JSInterface jSInterface = this.f15543;
        if (i2 == 0) {
            jSInterface.lambda$saveStartPageSettings$21(str);
            return;
        }
        if (i2 == 1) {
            jSInterface.lambda$showStartPageNewsPreview$27(str);
            return;
        }
        if (i2 == 2) {
            jSInterface.lambda$selectStartPageTileIcon$20(str);
        } else if (i2 != 3) {
            jSInterface.lambda$showStartPageNewsMenu$28(str);
        } else {
            jSInterface.lambda$openStartPageTileUrl$30(str);
        }
    }
}
