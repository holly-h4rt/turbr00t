package i;

import acr.browser.lightning.view.Barcode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hg0 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f6632;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f6633;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final gg0 f6634 = new gg0();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f6635;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f6636;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f6637;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f6638;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public lg0 f6639;

    public hg0(int i2) {
        int max = Math.max(m62.m7174(i2 << 1), Barcode.QR_CODE);
        this.f6638 = max;
        this.f6637 = max - 1;
        this.f6639 = new lg0(i2, 1);
    }
}
