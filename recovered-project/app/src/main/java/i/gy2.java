package i;

import acr.browser.lightning.view.LightningView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class gy2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6390 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ lz2 f6391;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f6392;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f6393;

    public /* synthetic */ gy2(lz2 lz2Var, int i2, String str) {
        this.f6391 = lz2Var;
        this.f6393 = i2;
        this.f6392 = str;
    }

    public /* synthetic */ gy2(lz2 lz2Var, String str, int i2) {
        this.f6391 = lz2Var;
        this.f6392 = str;
        this.f6393 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        int i2 = this.f6390;
        String str2 = this.f6392;
        int i3 = this.f6393;
        lz2 lz2Var = this.f6391;
        if (i2 != 0) {
            try {
                lz2Var.f9254.getUserscriptUIMethods().focusTabForUserscript(i3);
                return;
            } catch (Throwable th) {
                th = th;
                str = "GM_notification";
            }
        } else {
            LightningView lightningView = lz2Var.f9254;
            try {
                lightningView.getUserscriptUIMethods().closeTabForUserscript(lightningView.getId(), str2, i3);
                return;
            } catch (Throwable th2) {
                th = th2;
                str = "window.close";
            }
        }
        lz2Var.m7122(str2, str, th.getMessage());
    }
}
