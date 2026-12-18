package i;

import java.io.IOException;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l70 extends am2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ int f8848;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ Object f8849;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l70(String str, int i2, Object obj) {
        super(str);
        this.f8848 = i2;
        this.f8849 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l70(String str, lq0 lq0Var) {
        super(str);
        this.f8848 = 2;
        this.f8849 = lq0Var;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, i.nf2] */
    @Override // i.am2
    /* renamed from: ۦۖ۫ */
    public final long mo3521() {
        g22 g22Var;
        long j;
        int i2 = this.f8848;
        Object obj = this.f8849;
        int i3 = 0;
        if (i2 == 0) {
            n70 n70Var = (n70) obj;
            synchronized (n70Var) {
                if (n70Var.f10041 && !n70Var.f10042) {
                    try {
                        n70Var.m7492();
                    } catch (IOException unused) {
                        n70Var.f10039 = true;
                    }
                    try {
                        if (n70Var.m7487()) {
                            n70Var.m7490();
                            n70Var.f10038 = 0;
                        }
                    } catch (IOException unused2) {
                        n70Var.O = true;
                        a22 a22Var = n70Var.f10043;
                        if (a22Var != null) {
                            te3.m9321(a22Var);
                        }
                        n70Var.f10043 = new a22(new Object());
                    }
                }
            }
        } else if (i2 != 1) {
            ((lq0) obj).invoke();
        } else {
            h22 h22Var = (h22) obj;
            long nanoTime = System.nanoTime();
            long j2 = (nanoTime - h22Var.f6423) + 1;
            Iterator it = h22Var.f6421.iterator();
            it.getClass();
            long j3 = Long.MAX_VALUE;
            g22 g22Var2 = null;
            long j4 = j2;
            g22 g22Var3 = null;
            int i4 = 0;
            while (it.hasNext()) {
                g22 g22Var4 = (g22) it.next();
                g22Var4.getClass();
                synchronized (g22Var4) {
                    if (h22Var.m5713(g22Var4, nanoTime) > 0) {
                        i4++;
                    } else {
                        long j5 = j4;
                        long j6 = g22Var4.f5884;
                        if (j6 < j5) {
                            g22Var3 = g22Var4;
                            j5 = j6;
                        }
                        i3++;
                        if (j6 < j3) {
                            g22Var2 = g22Var4;
                            j3 = j6;
                        }
                        j4 = j5;
                    }
                }
            }
            long j7 = j4;
            if (g22Var3 != null) {
                g22Var = g22Var3;
                j = j7;
            } else if (i3 > h22Var.f6424) {
                j = j3;
                g22Var = g22Var2;
            } else {
                g22Var = null;
                j = -1;
            }
            if (g22Var != null) {
                synchronized (g22Var) {
                    if (!g22Var.f5889.isEmpty() || g22Var.f5884 != j) {
                        return 0L;
                    }
                    g22Var.f5895 = true;
                    h22Var.f6421.remove(g22Var);
                    ve3.m9672(g22Var.f5891);
                    if (!h22Var.f6421.isEmpty()) {
                        return 0L;
                    }
                    h22Var.f6425.m4867();
                    return 0L;
                }
            }
            if (g22Var2 != null) {
                return (j3 + h22Var.f6423) - nanoTime;
            }
            if (i4 > 0) {
                return h22Var.f6423;
            }
        }
        return -1L;
    }
}
