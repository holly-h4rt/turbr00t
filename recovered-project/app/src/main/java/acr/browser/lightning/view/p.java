package acr.browser.lightning.view;

import acr.browser.lightning.view.JSInterface;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements JSInterface.BlobOperation {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f545;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ JSInterface f546;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f547;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ long f548;

    public /* synthetic */ p(JSInterface jSInterface, long j, String str, int i2) {
        this.f545 = i2;
        this.f546 = jSInterface;
        this.f548 = j;
        this.f547 = str;
    }

    @Override // acr.browser.lightning.view.JSInterface.BlobOperation
    public final boolean run() {
        int i2 = this.f545;
        String str = this.f547;
        long j = this.f548;
        JSInterface jSInterface = this.f546;
        return i2 != 0 ? i2 != 1 ? JSInterface.m1911(j, jSInterface, str) : JSInterface.m1876(j, jSInterface, str) : JSInterface.m1873(j, jSInterface, str);
    }
}
