package acr.browser.lightning.activity;

import acr.browser.lightning.view.LightningView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class c1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f25;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TranslationBarController f26;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f27;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ LightningView f28;

    public /* synthetic */ c1(int i2, TranslationBarController translationBarController, LightningView lightningView, String str) {
        this.f25 = i2;
        this.f26 = translationBarController;
        this.f28 = lightningView;
        this.f27 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f25;
        String str = this.f27;
        LightningView lightningView = this.f28;
        TranslationBarController translationBarController = this.f26;
        if (i2 != 0) {
            translationBarController.lambda$chooseLanguage$9(lightningView, str);
        } else {
            translationBarController.lambda$translateCurrentPage$4(lightningView, str);
        }
    }
}
