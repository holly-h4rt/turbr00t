package i;

import acr.browser.lightning.view.JSInterface;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class z31 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17115;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ JSInterface f17116;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f17117;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f17118;

    public /* synthetic */ z31(JSInterface jSInterface, String str, String str2, int i2) {
        this.f17115 = i2;
        this.f17116 = jSInterface;
        this.f17118 = str;
        this.f17117 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f17115;
        String str = this.f17117;
        String str2 = this.f17118;
        JSInterface jSInterface = this.f17116;
        if (i2 != 0) {
            jSInterface.lambda$showPreview$16(str2, str);
        } else {
            jSInterface.lambda$shareStartPageNews$31(str2, str);
        }
    }
}
