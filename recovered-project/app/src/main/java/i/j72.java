package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j72 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ArrayList f7631;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public xa3 f7632;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static long m6202(d30 d30Var, long j) {
        xa3 xa3Var = d30Var.f4032;
        ArrayList arrayList = d30Var.f4028;
        if (xa3Var instanceof jt0) {
            return j;
        }
        int size = arrayList.size();
        long j2 = j;
        for (int i2 = 0; i2 < size; i2++) {
            x20 x20Var = (x20) arrayList.get(i2);
            if (x20Var instanceof d30) {
                d30 d30Var2 = (d30) x20Var;
                if (d30Var2.f4032 != xa3Var) {
                    j2 = Math.max(j2, m6202(d30Var2, d30Var2.f4031 + j));
                }
            }
        }
        d30 d30Var3 = xa3Var.f16168;
        d30 d30Var4 = xa3Var.f16165;
        if (d30Var != d30Var3) {
            return j2;
        }
        long mo7558 = xa3Var.mo7558() + j;
        return Math.max(Math.max(j2, m6202(d30Var4, mo7558)), mo7558 - d30Var4.f4031);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static long m6203(d30 d30Var, long j) {
        xa3 xa3Var = d30Var.f4032;
        ArrayList arrayList = d30Var.f4028;
        if (xa3Var instanceof jt0) {
            return j;
        }
        int size = arrayList.size();
        long j2 = j;
        for (int i2 = 0; i2 < size; i2++) {
            x20 x20Var = (x20) arrayList.get(i2);
            if (x20Var instanceof d30) {
                d30 d30Var2 = (d30) x20Var;
                if (d30Var2.f4032 != xa3Var) {
                    j2 = Math.min(j2, m6203(d30Var2, d30Var2.f4031 + j));
                }
            }
        }
        d30 d30Var3 = xa3Var.f16165;
        d30 d30Var4 = xa3Var.f16168;
        if (d30Var != d30Var3) {
            return j2;
        }
        long mo7558 = j - xa3Var.mo7558();
        return Math.min(Math.min(j2, m6203(d30Var4, mo7558)), mo7558 - d30Var4.f4031);
    }
}
