package i;

import acr.browser.lightning.utils.AdBlock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class i3 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6989;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdBlock.Delegate f6990;

    public /* synthetic */ i3(AdBlock.Delegate delegate, int i2) {
        this.f6989 = i2;
        this.f6990 = delegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6989;
        AdBlock.Delegate delegate = this.f6990;
        if (i2 != 0) {
            delegate.lambda$refreshWhitelist$5();
        } else {
            delegate.lambda$refreshBadFilters$6();
        }
    }
}
