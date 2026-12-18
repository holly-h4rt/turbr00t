package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ba {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final u9 f3093;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public eg2 f3095 = null;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float f3094 = 0.0f;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f3096 = new ArrayList();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f3092 = false;

    public ba(t80 t80Var) {
        this.f3093 = new u9(this, t80Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String str;
        String concat = (this.f3095 == null ? "0" : String.valueOf(this.f3095)).concat(" = ");
        if (this.f3094 != 0.0f) {
            StringBuilder m10436 = zw1.m10436(concat);
            m10436.append(this.f3094);
            concat = m10436.toString();
            z = true;
        } else {
            z = false;
        }
        u9 u9Var = this.f3093;
        int m9456 = u9Var.m9456();
        for (int i2 = 0; i2 < m9456; i2++) {
            eg2 m9454 = u9Var.m9454(i2);
            if (m9454 != null) {
                float m9455 = u9Var.m9455(i2);
                if (m9455 != 0.0f) {
                    String eg2Var = m9454.toString();
                    if (!z) {
                        if (m9455 < 0.0f) {
                            str = "- ";
                            concat = concat.concat(str);
                            m9455 *= -1.0f;
                        }
                        concat = m9455 == 1.0f ? concat.concat(eg2Var) : concat + m9455 + " " + eg2Var;
                        z = true;
                    } else if (m9455 > 0.0f) {
                        concat = concat.concat(" + ");
                        if (m9455 == 1.0f) {
                        }
                        z = true;
                    } else {
                        str = " - ";
                        concat = concat.concat(str);
                        m9455 *= -1.0f;
                        if (m9455 == 1.0f) {
                        }
                        z = true;
                    }
                }
            }
        }
        return !z ? concat.concat("0.0") : concat;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean mo3710() {
        return this.f3095 == null && this.f3094 == 0.0f && this.f3093.m9456() == 0;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final eg2 m3711(boolean[] zArr, eg2 eg2Var) {
        int i2;
        u9 u9Var = this.f3093;
        int m9456 = u9Var.m9456();
        eg2 eg2Var2 = null;
        float f = 0.0f;
        for (int i3 = 0; i3 < m9456; i3++) {
            float m9455 = u9Var.m9455(i3);
            if (m9455 < 0.0f) {
                eg2 m9454 = u9Var.m9454(i3);
                if ((zArr == null || !zArr[m9454.f5034]) && m9454 != eg2Var && (((i2 = m9454.f5038) == 3 || i2 == 4) && m9455 < f)) {
                    f = m9455;
                    eg2Var2 = m9454;
                }
            }
        }
        return eg2Var2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public eg2 mo3712(boolean[] zArr) {
        return m3711(zArr, null);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public void mo3713(r91 r91Var, ba baVar, boolean z) {
        u9 u9Var = this.f3093;
        u9Var.getClass();
        float m9461 = u9Var.m9461(baVar.f3095);
        u9Var.m9458(baVar.f3095, z);
        u9 u9Var2 = baVar.f3093;
        int m9456 = u9Var2.m9456();
        for (int i2 = 0; i2 < m9456; i2++) {
            eg2 m9454 = u9Var2.m9454(i2);
            u9Var.m9460(m9454, u9Var2.m9461(m9454) * m9461, z);
        }
        this.f3094 = (baVar.f3094 * m9461) + this.f3094;
        if (z) {
            baVar.f3095.m5129(this);
        }
        if (this.f3095 == null || u9Var.m9456() != 0) {
            return;
        }
        this.f3092 = true;
        r91Var.f12824 = true;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m3714(eg2 eg2Var) {
        eg2 eg2Var2 = this.f3095;
        u9 u9Var = this.f3093;
        if (eg2Var2 != null) {
            u9Var.m9457(eg2Var2, -1.0f);
            this.f3095.f5036 = -1;
            this.f3095 = null;
        }
        float m9458 = u9Var.m9458(eg2Var, true) * (-1.0f);
        this.f3095 = eg2Var;
        if (m9458 != 1.0f) {
            this.f3094 /= m9458;
            int i2 = u9Var.f14506;
            for (int i3 = 0; i2 != -1 && i3 < u9Var.f14508; i3++) {
                float[] fArr = u9Var.f14505;
                fArr[i2] = fArr[i2] / m9458;
                i2 = u9Var.f14501[i2];
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m3715(r91 r91Var, eg2 eg2Var, boolean z) {
        if (eg2Var.f5031) {
            u9 u9Var = this.f3093;
            float m9461 = u9Var.m9461(eg2Var);
            this.f3094 = (eg2Var.f5030 * m9461) + this.f3094;
            u9Var.m9458(eg2Var, z);
            if (z) {
                eg2Var.m5129(this);
            }
            if (u9Var.m9456() == 0) {
                this.f3092 = true;
                r91Var.f12824 = true;
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3716(eg2 eg2Var, eg2 eg2Var2, eg2 eg2Var3, int i2) {
        boolean z = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z = true;
            }
            this.f3094 = i2;
        }
        u9 u9Var = this.f3093;
        if (z) {
            u9Var.m9457(eg2Var, 1.0f);
            u9Var.m9457(eg2Var2, -1.0f);
            u9Var.m9457(eg2Var3, -1.0f);
        } else {
            u9Var.m9457(eg2Var, -1.0f);
            u9Var.m9457(eg2Var2, 1.0f);
            u9Var.m9457(eg2Var3, 1.0f);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3717(r91 r91Var, int i2) {
        eg2 m8787 = r91Var.m8787(i2);
        u9 u9Var = this.f3093;
        u9Var.m9457(m8787, 1.0f);
        u9Var.m9457(r91Var.m8787(i2), -1.0f);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m3718(eg2 eg2Var, eg2 eg2Var2, eg2 eg2Var3, int i2) {
        boolean z = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z = true;
            }
            this.f3094 = i2;
        }
        u9 u9Var = this.f3093;
        if (z) {
            u9Var.m9457(eg2Var, 1.0f);
            u9Var.m9457(eg2Var2, -1.0f);
            u9Var.m9457(eg2Var3, 1.0f);
        } else {
            u9Var.m9457(eg2Var, -1.0f);
            u9Var.m9457(eg2Var2, 1.0f);
            u9Var.m9457(eg2Var3, -1.0f);
        }
    }
}
