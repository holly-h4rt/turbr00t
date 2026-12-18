package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.GrabberActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f155;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ CharSequence f156;

    public /* synthetic */ n(int i2, CharSequence charSequence) {
        this.f155 = i2;
        this.f156 = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f155;
        CharSequence charSequence = this.f156;
        if (i2 == 0) {
            BrowserActivity.AnonymousClass21.m325(charSequence);
        } else if (i2 != 1) {
            GrabberActivity.AnonymousClass6.m497(charSequence);
        } else {
            BrowserActivity.AnonymousClass54.AnonymousClass1.m340(charSequence);
        }
    }
}
