package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ah1 extends ch1 implements Iterator, t61 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ int f2724;

    public ah1(dh1 dh1Var, int i2) {
        this.f2724 = i2;
        dh1Var.getClass();
        this.f3721 = dh1Var;
        this.f3720 = -1;
        this.f3722 = dh1Var.f4468;
        m3966();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object bh1Var;
        int i2 = this.f2724;
        m3970();
        int i3 = this.f3719;
        if (i2 == 0) {
            dh1 dh1Var = (dh1) this.f3721;
            if (i3 < dh1Var.f4458) {
                this.f3719 = i3 + 1;
                this.f3720 = i3;
                bh1Var = new bh1(dh1Var, i3);
                m3966();
                return bh1Var;
            }
            jw0.m6360();
            return null;
        }
        dh1 dh1Var2 = (dh1) this.f3721;
        if (i2 == 1) {
            if (i3 < dh1Var2.f4458) {
                this.f3719 = i3 + 1;
                this.f3720 = i3;
                bh1Var = dh1Var2.f4460[i3];
                m3966();
                return bh1Var;
            }
            jw0.m6360();
            return null;
        }
        if (i3 < dh1Var2.f4458) {
            this.f3719 = i3 + 1;
            this.f3720 = i3;
            Object[] objArr = dh1Var2.f4461;
            objArr.getClass();
            bh1Var = objArr[this.f3720];
            m3966();
            return bh1Var;
        }
        jw0.m6360();
        return null;
    }
}
