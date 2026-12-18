package i;

import acr.browser.lightning.view.EWebView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class le0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8960;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ EWebView f8961;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f8962;

    public /* synthetic */ le0(EWebView eWebView, int i2, int i3) {
        this.f8960 = i3;
        this.f8961 = eWebView;
        this.f8962 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f8960;
        int i3 = this.f8962;
        EWebView eWebView = this.f8961;
        if (i2 != 0) {
            EWebView.m1786(eWebView, i3);
        } else {
            EWebView.m1783(eWebView, i3);
        }
    }
}
