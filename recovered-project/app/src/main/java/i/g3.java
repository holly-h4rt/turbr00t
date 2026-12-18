package i;

import acr.browser.lightning.utils.AdBlock;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class g3 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5908;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f5909;

    public /* synthetic */ g3(String str, int i2) {
        this.f5908 = i2;
        this.f5909 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f5908;
        String str = this.f5909;
        if (i2 == 0) {
            AdBlock.m1686(str);
            return;
        }
        if (i2 == 1) {
            AdBlock.m1689(str);
        } else if (i2 != 2) {
            AdBlock.m1688(str);
        } else {
            AdBlock.m1687(str);
        }
    }
}
