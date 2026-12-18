package i;

import android.os.Looper;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class rn1 extends wa1 {
    @Override // i.wa1
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void mo8841(Object obj) {
        wa1.m9781("setValue");
        this.f15676++;
        this.f15671 = obj;
        m9785(null);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m8842(Object obj) {
        boolean z;
        synchronized (this.f15679) {
            z = this.f15672 == wa1.f15670;
            this.f15672 = obj;
        }
        if (z) {
            y8 m10053 = y8.m10053();
            zh1 zh1Var = this.f15675;
            m20 m20Var = m10053.f16627;
            if (m20Var.f9332 == null) {
                synchronized (m20Var.f9330) {
                    if (m20Var.f9332 == null) {
                        m20Var.f9332 = m20.m7151(Looper.getMainLooper());
                    }
                }
            }
            m20Var.f9332.post(zh1Var);
        }
    }
}
