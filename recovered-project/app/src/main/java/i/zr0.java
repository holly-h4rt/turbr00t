package i;

import acr.browser.lightning.activity.GrabberActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class zr0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17444;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ GrabberActivity f17445;

    public /* synthetic */ zr0(GrabberActivity grabberActivity, int i2) {
        this.f17444 = i2;
        this.f17445 = grabberActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f17444;
        GrabberActivity grabberActivity = this.f17445;
        if (i2 == 0) {
            grabberActivity.lambda$updateProgress$25();
        } else if (i2 != 1) {
            grabberActivity.lambda$finishGrabIfIdle$11();
        } else {
            grabberActivity.lambda$onResponse$30();
        }
    }
}
