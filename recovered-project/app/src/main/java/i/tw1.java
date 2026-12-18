package i;

import acr.browser.lightning.view.Barcode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class tw1 implements sw1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f14285;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object[] f14286;

    public tw1() {
        this.f14286 = new Object[Barcode.QR_CODE];
    }

    public tw1(int i2) {
        if (i2 > 0) {
            this.f14286 = new Object[i2];
        } else {
            jk.m6316("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // i.sw1
    /* renamed from: ۦۖۨ */
    public Object mo9196() {
        int i2 = this.f14285;
        if (i2 <= 0) {
            return null;
        }
        int i3 = i2 - 1;
        Object[] objArr = this.f14286;
        Object obj = objArr[i3];
        obj.getClass();
        objArr[i3] = null;
        this.f14285--;
        return obj;
    }

    @Override // i.sw1
    /* renamed from: ۦۖ۫ */
    public boolean mo9197(Object obj) {
        obj.getClass();
        int i2 = this.f14285;
        int i3 = 0;
        while (true) {
            Object[] objArr = this.f14286;
            if (i3 >= i2) {
                int i4 = this.f14285;
                if (i4 >= objArr.length) {
                    return false;
                }
                objArr[i4] = obj;
                this.f14285 = i4 + 1;
                return true;
            }
            if (objArr[i3] == obj) {
                jk.m6318("Already in the pool!");
                return false;
            }
            i3++;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void m9402(ba baVar) {
        int i2 = this.f14285;
        Object[] objArr = this.f14286;
        if (i2 < objArr.length) {
            objArr[i2] = baVar;
            this.f14285 = i2 + 1;
        }
    }
}
