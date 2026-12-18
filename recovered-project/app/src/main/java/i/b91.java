package i;

import acr.browser.lightning.view.LightningView;
import java.util.concurrent.CountDownLatch;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class b91 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3083;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ LightningView f3084;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ CountDownLatch f3085;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f3086;

    public /* synthetic */ b91(LightningView lightningView, StringBuilder sb, CountDownLatch countDownLatch, int i2) {
        this.f3083 = i2;
        this.f3084 = lightningView;
        this.f3086 = sb;
        this.f3085 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f3083;
        CountDownLatch countDownLatch = this.f3085;
        StringBuilder sb = this.f3086;
        LightningView lightningView = this.f3084;
        if (i2 != 0) {
            LightningView.m1976(lightningView, sb, countDownLatch);
        } else {
            LightningView.m1973(lightningView, sb, countDownLatch);
        }
    }
}
