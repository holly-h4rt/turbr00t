package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class xa3 implements x20 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public cw f16164;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public dw f16169;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f16170;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public j72 f16171;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final e70 f16162 = new e70(this);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f16163 = 0;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f16167 = false;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final d30 f16168 = new d30(this);

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final d30 f16165 = new d30(this);

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f16166 = 1;

    public xa3(dw dwVar) {
        this.f16169 = dwVar;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static d30 m9908(dv dvVar, int i2) {
        dv dvVar2 = dvVar.f4621;
        if (dvVar2 != null) {
            dw dwVar = dvVar2.f4622;
            xa3 xa3Var = i2 == 0 ? dwVar.f4642 : dwVar.f4640;
            int m9748 = vs1.m9748(dvVar2.f4620);
            if (m9748 == 1 || m9748 == 2) {
                return xa3Var.f16168;
            }
            if (m9748 == 3 || m9748 == 4) {
                return xa3Var.f16165;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static d30 m9909(dv dvVar) {
        xa3 xa3Var;
        xa3 xa3Var2;
        dv dvVar2 = dvVar.f4621;
        if (dvVar2 != null) {
            dw dwVar = dvVar2.f4622;
            int m9748 = vs1.m9748(dvVar2.f4620);
            if (m9748 == 1) {
                xa3Var = dwVar.f4642;
            } else {
                if (m9748 != 2) {
                    if (m9748 == 3) {
                        xa3Var2 = dwVar.f4642;
                    } else if (m9748 == 4) {
                        xa3Var2 = dwVar.f4640;
                    } else if (m9748 == 5) {
                        return dwVar.f4640.f2995;
                    }
                    return xa3Var2.f16165;
                }
                xa3Var = dwVar.f4640;
            }
            return xa3Var.f16168;
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m9910(d30 d30Var, d30 d30Var2, int i2) {
        d30Var.f4029.add(d30Var2);
        d30Var.f4031 = i2;
        d30Var2.f4028.add(d30Var);
    }

    /* renamed from: ۦۖۚ */
    public abstract boolean mo3662();

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
    
        if (r10.f16170 == 3) goto L48;
     */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9911(dv dvVar, dv dvVar2, int i2) {
        int m9912;
        d30 m9909 = m9909(dvVar);
        d30 m99092 = m9909(dvVar2);
        if (m9909.f4034 && m99092.f4034) {
            int m4926 = dvVar.m4926() + m9909.f4035;
            int m49262 = m99092.f4035 - dvVar2.m4926();
            int i3 = m49262 - m4926;
            e70 e70Var = this.f16162;
            if (!e70Var.f4034) {
                cw cwVar = this.f16164;
                cw cwVar2 = cw.f3901;
                if (cwVar == cwVar2) {
                    int i4 = this.f16170;
                    if (i4 == 0) {
                        m9912 = m9912(i3, i2);
                    } else if (i4 == 1) {
                        m9912 = Math.min(m9912(e70Var.f4898, i2), i3);
                    } else if (i4 == 2) {
                        dw dwVar = this.f16169;
                        dw dwVar2 = dwVar.f4672;
                        if (dwVar2 != null) {
                            if ((i2 == 0 ? dwVar2.f4642 : dwVar2.f4640).f16162.f4034) {
                                m9912 = m9912((int) ((r6.f4035 * (i2 == 0 ? dwVar.f4659 : dwVar.f4665)) + 0.5f), i2);
                            }
                        }
                    } else if (i4 == 3) {
                        dw dwVar3 = this.f16169;
                        xa3 xa3Var = dwVar3.f4642;
                        if (xa3Var.f16164 == cwVar2 && xa3Var.f16170 == 3) {
                            b53 b53Var = dwVar3.f4640;
                            if (b53Var.f16164 == cwVar2) {
                            }
                        }
                        if (i2 == 0) {
                            xa3Var = dwVar3.f4640;
                        }
                        e70 e70Var2 = xa3Var.f16162;
                        if (e70Var2.f4034) {
                            float f = dwVar3.f4677;
                            float f2 = e70Var2.f4035;
                            m9912 = i2 == 1 ? (int) ((f2 / f) + 0.5f) : (int) ((f * f2) + 0.5f);
                        }
                    }
                    e70Var.mo4196(m9912);
                }
            }
            if (e70Var.f4034) {
                int i5 = e70Var.f4035;
                d30 d30Var = this.f16165;
                d30 d30Var2 = this.f16168;
                if (i5 == i3) {
                    d30Var2.mo4196(m4926);
                    d30Var.mo4196(m49262);
                    return;
                }
                dw dwVar4 = this.f16169;
                float f3 = i2 == 0 ? dwVar4.f4701 : dwVar4.f4696;
                if (m9909 == m99092) {
                    m4926 = m9909.f4035;
                    m49262 = m99092.f4035;
                    f3 = 0.5f;
                }
                d30Var2.mo4196((int) ((((m49262 - m4926) - i5) * f3) + m4926 + 0.5f));
                d30Var.mo4196(d30Var2.f4035 + e70Var.f4035);
            }
        }
    }

    /* renamed from: ۦۖ۠ */
    public abstract void mo3663();

    /* renamed from: ۦۖۡ */
    public abstract void mo3664();

    /* renamed from: ۦۖۢ */
    public abstract void mo3665();

    /* renamed from: ۦۖۥ */
    public long mo7558() {
        if (this.f16162.f4034) {
            return r2.f4035;
        }
        return 0L;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int m9912(int i2, int i3) {
        int max;
        dw dwVar = this.f16169;
        if (i3 == 0) {
            int i4 = dwVar.f4661;
            max = Math.max(dwVar.f4667, i2);
            if (i4 > 0) {
                max = Math.min(i4, i2);
            }
            if (max == i2) {
                return i2;
            }
        } else {
            int i5 = dwVar.f4664;
            max = Math.max(dwVar.f4660, i2);
            if (i5 > 0) {
                max = Math.min(i5, i2);
            }
            if (max == i2) {
                return i2;
            }
        }
        return max;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9913(d30 d30Var, d30 d30Var2, int i2, e70 e70Var) {
        d30Var.f4029.add(d30Var2);
        d30Var.f4029.add(this.f16162);
        d30Var.f4036 = i2;
        d30Var.f4033 = e70Var;
        d30Var2.f4028.add(d30Var);
        e70Var.f4028.add(d30Var);
    }
}
