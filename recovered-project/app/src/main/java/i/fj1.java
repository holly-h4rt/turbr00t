package i;

import acr.browser.lightning.activity.MediaController;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class fj1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5629;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MediaController f5630;

    public /* synthetic */ fj1(MediaController mediaController, int i2) {
        this.f5629 = i2;
        this.f5630 = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f5629;
        MediaController mediaController = this.f5630;
        if (i2 == 0) {
            mediaController.lambda$onPictureInPictureModeChanged$14();
        } else if (i2 != 1) {
            mediaController.checkProgressAlive();
        } else {
            mediaController.removePipTransitionOverlay();
        }
    }
}
