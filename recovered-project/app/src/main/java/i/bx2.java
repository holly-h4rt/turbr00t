package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bx2 {
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m3870(int i2, lq lqVar, Object obj) {
        long mo4877;
        ax2 ax2Var;
        int i3;
        Object valueOf;
        fr frVar = (fr) lqVar.f9089;
        int i4 = lqVar.f9091;
        int i5 = i4 >>> 3;
        int i6 = i4 & 7;
        if (i6 == 0) {
            lqVar.m6810(0);
            mo4877 = frVar.mo4877();
            ax2Var = (ax2) obj;
            i3 = i5 << 3;
        } else {
            if (i6 != 1) {
                if (i6 == 2) {
                    valueOf = lqVar.m6790();
                    ax2Var = (ax2) obj;
                    i3 = (i5 << 3) | 2;
                } else {
                    if (i6 == 3) {
                        ax2 ax2Var2 = new ax2(0, new int[8], new Object[8], true);
                        int i7 = i5 << 3;
                        int i8 = i7 | 4;
                        int i9 = i2 + 1;
                        if (i9 >= 100) {
                            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                        }
                        while (lqVar.m6796() != Integer.MAX_VALUE && m3870(i9, lqVar, ax2Var2)) {
                        }
                        if (i8 != lqVar.f9091) {
                            throw new IOException("Protocol message end-group tag did not match expected tag.");
                        }
                        if (ax2Var2.f2894) {
                            ax2Var2.f2894 = false;
                        }
                        ((ax2) obj).m3565(i7 | 3, ax2Var2);
                        return true;
                    }
                    if (i6 == 4) {
                        return false;
                    }
                    if (i6 != 5) {
                        throw c31.m3905();
                    }
                    lqVar.m6810(5);
                    ax2Var = (ax2) obj;
                    i3 = (i5 << 3) | 5;
                    valueOf = Integer.valueOf(frVar.mo4886());
                }
                ax2Var.m3565(i3, valueOf);
                return true;
            }
            lqVar.m6810(1);
            mo4877 = frVar.mo4878();
            ax2Var = (ax2) obj;
            i3 = (i5 << 3) | 1;
        }
        valueOf = Long.valueOf(mo4877);
        ax2Var.m3565(i3, valueOf);
        return true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ax2 m3871(Object obj) {
        fr0 fr0Var = (fr0) obj;
        ax2 ax2Var = fr0Var.unknownFields;
        if (ax2Var != ax2.f2893) {
            return ax2Var;
        }
        ax2 ax2Var2 = new ax2(0, new int[8], new Object[8], true);
        fr0Var.unknownFields = ax2Var2;
        return ax2Var2;
    }
}
