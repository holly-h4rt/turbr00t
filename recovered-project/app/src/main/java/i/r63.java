package i;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class r63 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final df2 f12773 = new df2(0);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final rb1 f12772 = new rb1();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8764(androidx.recyclerview.widget.y yVar) {
        rb1 rb1Var = this.f12772;
        int m8801 = rb1Var.m8801() - 1;
        while (true) {
            if (m8801 < 0) {
                break;
            }
            if (yVar == rb1Var.m8799(m8801)) {
                Object[] objArr = rb1Var.f12850;
                Object obj = objArr[m8801];
                Object obj2 = ji.f7830;
                if (obj != obj2) {
                    objArr[m8801] = obj2;
                    rb1Var.f12847 = true;
                }
            } else {
                m8801--;
            }
        }
        p63 p63Var = (p63) this.f12773.remove(yVar);
        if (p63Var != null) {
            p63Var.f11541 = 0;
            p63Var.f11540 = null;
            p63Var.f11542 = null;
            p63.f11539.mo9197(p63Var);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final f32 m8765(androidx.recyclerview.widget.y yVar, int i2) {
        p63 p63Var;
        f32 f32Var;
        df2 df2Var = this.f12773;
        int m4824 = df2Var.m4824(yVar);
        if (m4824 < 0 || (p63Var = (p63) df2Var.m4825(m4824)) == null) {
            return null;
        }
        int i3 = p63Var.f11541;
        if ((i3 & i2) == 0) {
            return null;
        }
        int i4 = i3 & (~i2);
        p63Var.f11541 = i4;
        if (i2 == 4) {
            f32Var = p63Var.f11540;
        } else {
            if (i2 != 8) {
                jk.m6316("Must provide flag PRE or POST");
                return null;
            }
            f32Var = p63Var.f11542;
        }
        if ((i4 & 12) == 0) {
            df2Var.m4826(m4824);
            p63Var.f11541 = 0;
            p63Var.f11540 = null;
            p63Var.f11542 = null;
            p63.f11539.mo9197(p63Var);
        }
        return f32Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8766(androidx.recyclerview.widget.y yVar, f32 f32Var) {
        df2 df2Var = this.f12773;
        p63 p63Var = (p63) df2Var.get(yVar);
        if (p63Var == null) {
            p63Var = p63.m8074();
            df2Var.put(yVar, p63Var);
        }
        p63Var.f11542 = f32Var;
        p63Var.f11541 |= 8;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m8767(androidx.recyclerview.widget.y yVar) {
        p63 p63Var = (p63) this.f12773.get(yVar);
        if (p63Var != null) {
            p63Var.f11541 &= -2;
        }
    }
}
