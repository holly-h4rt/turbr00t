package i;

import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class dj1 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ LightningView f4495;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ EWebView f4496;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ View f4497;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4498 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MediaController f4499;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ View f4500;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Activity f4501;

    public /* synthetic */ dj1(MediaController mediaController, EWebView eWebView, LightningView lightningView, Activity activity, View view, View view2) {
        this.f4499 = mediaController;
        this.f4496 = eWebView;
        this.f4495 = lightningView;
        this.f4501 = activity;
        this.f4500 = view;
        this.f4497 = view2;
    }

    public /* synthetic */ dj1(MediaController mediaController, Activity activity, View view, LightningView lightningView, EWebView eWebView, View view2) {
        this.f4499 = mediaController;
        this.f4501 = activity;
        this.f4500 = view;
        this.f4495 = lightningView;
        this.f4496 = eWebView;
        this.f4497 = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f4498 == 0) {
            this.f4499.lambda$buildOverlayAfterMediaJs$5(this.f4496, this.f4495, this.f4501, this.f4500, this.f4497);
        } else {
            EWebView eWebView = this.f4496;
            View view = this.f4497;
            this.f4499.lambda$createOverlay$2(this.f4501, this.f4500, this.f4495, eWebView, view);
        }
    }
}
