package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class dr0 implements Cloneable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final fr0 f4571;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public fr0 f4572;

    public dr0(fr0 fr0Var) {
        this.f4571 = fr0Var;
        if (fr0Var.m5437()) {
            jk.m6316("Default instance must be immutable.");
            throw null;
        }
        this.f4572 = fr0Var.m5436();
    }

    public final Object clone() {
        dr0 dr0Var = (dr0) this.f4571.mo5439(5);
        dr0Var.f4572 = m4903();
        return dr0Var;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final fr0 m4903() {
        boolean m5437 = this.f4572.m5437();
        fr0 fr0Var = this.f4572;
        if (!m5437) {
            return fr0Var;
        }
        fr0Var.getClass();
        oz1 oz1Var = oz1.f11418;
        oz1Var.getClass();
        oz1Var.m8018(fr0Var.getClass()).mo8630(fr0Var);
        fr0Var.m5438();
        return this.f4572;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final fr0 m4904() {
        fr0 m4903 = m4903();
        m4903.getClass();
        if (fr0.m5432(m4903, true)) {
            return m4903;
        }
        throw new yw2();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m4905() {
        if (this.f4572.m5437()) {
            return;
        }
        fr0 m5436 = this.f4571.m5436();
        fr0 fr0Var = this.f4572;
        oz1 oz1Var = oz1.f11418;
        oz1Var.getClass();
        oz1Var.m8018(m5436.getClass()).mo8629(m5436, fr0Var);
        this.f4572 = m5436;
    }
}
