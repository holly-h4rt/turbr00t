package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ot0 extends xa3 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final int[] f10872 = new int[2];

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m7755(int[] iArr, int i2, int i3, int i4, int i5, float f, int i6) {
        int i7 = i3 - i2;
        int i8 = i5 - i4;
        if (i6 != -1) {
            if (i6 == 0) {
                iArr[0] = (int) ((i8 * f) + 0.5f);
                iArr[1] = i8;
                return;
            } else {
                if (i6 == 1) {
                    iArr[0] = i7;
                    iArr[1] = (int) ((i7 * f) + 0.5f);
                    return;
                }
                return;
            }
        }
        int i9 = (int) ((i8 * f) + 0.5f);
        int i10 = (int) ((i7 / f) + 0.5f);
        if (i9 <= i7) {
            iArr[0] = i9;
            iArr[1] = i8;
        } else if (i10 <= i8) {
            iArr[0] = i7;
            iArr[1] = i10;
        }
    }

    public final String toString() {
        return "HorizontalRun " + this.f16169.f4699;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m7756() {
        this.f16167 = false;
        d30 d30Var = this.f16168;
        d30Var.m4198();
        d30Var.f4034 = false;
        d30 d30Var2 = this.f16165;
        d30Var2.m4198();
        d30Var2.f4034 = false;
        this.f16162.f4034 = false;
    }

    @Override // i.xa3
    /* renamed from: ۦۖۚ */
    public final boolean mo3662() {
        return this.f16164 != cw.f3901 || this.f16169.f4632 == 0;
    }

    @Override // i.xa3
    /* renamed from: ۦۖ۠ */
    public final void mo3663() {
        d30 d30Var = this.f16168;
        if (d30Var.f4034) {
            this.f16169.f4670 = d30Var.f4035;
        }
    }

    @Override // i.xa3
    /* renamed from: ۦۖۡ */
    public final void mo3664() {
        this.f16171 = null;
        this.f16168.m4198();
        this.f16165.m4198();
        this.f16162.m4198();
        this.f16167 = false;
    }

    @Override // i.xa3
    /* renamed from: ۦۖۢ */
    public final void mo3665() {
        dw dwVar;
        dw dwVar2;
        cw cwVar;
        dw dwVar3;
        dv dvVar;
        ArrayList arrayList;
        d30 d30Var;
        int m4941;
        dw dwVar4;
        cw cwVar2;
        dw dwVar5 = this.f16169;
        boolean z = dwVar5.f4648;
        e70 e70Var = this.f16162;
        if (z) {
            e70Var.mo4196(dwVar5.m4940());
        }
        boolean z2 = e70Var.f4034;
        ArrayList arrayList2 = e70Var.f4028;
        ArrayList arrayList3 = e70Var.f4029;
        cw cwVar3 = cw.f3900;
        cw cwVar4 = cw.f3901;
        cw cwVar5 = cw.f3898;
        d30 d30Var2 = this.f16165;
        d30 d30Var3 = this.f16168;
        if (!z2) {
            dw dwVar6 = this.f16169;
            cw cwVar6 = dwVar6.f4674[0];
            this.f16164 = cwVar6;
            if (cwVar6 != cwVar4) {
                if (cwVar6 == cwVar3 && (dwVar4 = dwVar6.f4672) != null && ((cwVar2 = dwVar4.f4674[0]) == cwVar5 || cwVar2 == cwVar3)) {
                    int m4940 = (dwVar4.m4940() - this.f16169.f4651.m4926()) - this.f16169.f4650.m4926();
                    xa3.m9910(d30Var3, dwVar4.f4642.f16168, this.f16169.f4651.m4926());
                    xa3.m9910(d30Var2, dwVar4.f4642.f16165, -this.f16169.f4650.m4926());
                    e70Var.mo4196(m4940);
                    return;
                }
                if (cwVar6 == cwVar5) {
                    e70Var.mo4196(dwVar6.m4940());
                }
            }
        } else if (this.f16164 == cwVar3 && (dwVar2 = (dwVar = this.f16169).f4672) != null && ((cwVar = dwVar2.f4674[0]) == cwVar5 || cwVar == cwVar3)) {
            xa3.m9910(d30Var3, dwVar2.f4642.f16168, dwVar.f4651.m4926());
            xa3.m9910(d30Var2, dwVar2.f4642.f16165, -this.f16169.f4650.m4926());
            return;
        }
        if (e70Var.f4034) {
            dw dwVar7 = this.f16169;
            if (dwVar7.f4648) {
                dv[] dvVarArr = dwVar7.f4683;
                dv dvVar2 = dvVarArr[0];
                if (dvVar2.f4621 == null) {
                    dv dvVar3 = dvVarArr[1];
                    if (dvVar3.f4621 != null) {
                        d30 m9909 = xa3.m9909(dvVar3);
                        if (m9909 != null) {
                            xa3.m9910(d30Var2, m9909, -this.f16169.f4683[1].m4926());
                            xa3.m9910(d30Var3, d30Var2, -e70Var.f4035);
                            return;
                        }
                        return;
                    }
                    if ((dwVar7 instanceof kt0) || dwVar7.f4672 == null || dwVar7.mo4951(7).f4621 != null) {
                        return;
                    }
                    dw dwVar8 = this.f16169;
                    d30Var = dwVar8.f4672.f4642.f16168;
                    m4941 = dwVar8.m4941();
                } else {
                    if (dvVarArr[1].f4621 != null) {
                        boolean m4969 = dwVar7.m4969();
                        dw dwVar9 = this.f16169;
                        if (m4969) {
                            d30Var3.f4031 = dwVar9.f4683[0].m4926();
                            dvVar = this.f16169.f4683[1];
                            d30Var2.f4031 = -dvVar.m4926();
                            return;
                        }
                        d30 m99092 = xa3.m9909(dwVar9.f4683[0]);
                        if (m99092 != null) {
                            xa3.m9910(d30Var3, m99092, this.f16169.f4683[0].m4926());
                        }
                        d30 m99093 = xa3.m9909(this.f16169.f4683[1]);
                        if (m99093 != null) {
                            xa3.m9910(d30Var2, m99093, -this.f16169.f4683[1].m4926());
                        }
                        d30Var3.f4037 = true;
                        d30Var2.f4037 = true;
                        return;
                    }
                    d30Var = xa3.m9909(dvVar2);
                    if (d30Var == null) {
                        return;
                    } else {
                        m4941 = this.f16169.f4683[0].m4926();
                    }
                }
                xa3.m9910(d30Var3, d30Var, m4941);
                xa3.m9910(d30Var2, d30Var3, e70Var.f4035);
                return;
            }
        }
        if (this.f16164 == cwVar4) {
            dw dwVar10 = this.f16169;
            int i2 = dwVar10.f4632;
            if (i2 == 2) {
                dw dwVar11 = dwVar10.f4672;
                if (dwVar11 != null) {
                    e70 e70Var2 = dwVar11.f4640.f16162;
                    arrayList3.add(e70Var2);
                    e70Var2.f4028.add(e70Var);
                    e70Var.f4037 = true;
                    arrayList2.add(d30Var3);
                    arrayList2.add(d30Var2);
                }
            } else if (i2 == 3) {
                if (dwVar10.f4633 == 3) {
                    d30Var3.f4038 = this;
                    d30Var2.f4038 = this;
                    b53 b53Var = dwVar10.f4640;
                    b53Var.f16168.f4038 = this;
                    b53Var.f16165.f4038 = this;
                    e70Var.f4038 = this;
                    boolean m4970 = dwVar10.m4970();
                    dw dwVar12 = this.f16169;
                    if (m4970) {
                        arrayList3.add(dwVar12.f4640.f16162);
                        this.f16169.f4640.f16162.f4028.add(e70Var);
                        b53 b53Var2 = this.f16169.f4640;
                        b53Var2.f16162.f4038 = this;
                        arrayList3.add(b53Var2.f16168);
                        arrayList3.add(this.f16169.f4640.f16165);
                        this.f16169.f4640.f16168.f4028.add(e70Var);
                        arrayList = this.f16169.f4640.f16165.f4028;
                    } else {
                        boolean m49692 = dwVar12.m4969();
                        dw dwVar13 = this.f16169;
                        if (m49692) {
                            dwVar13.f4640.f16162.f4029.add(e70Var);
                            arrayList2.add(this.f16169.f4640.f16162);
                        } else {
                            arrayList = dwVar13.f4640.f16162.f4029;
                        }
                    }
                } else {
                    e70 e70Var3 = dwVar10.f4640.f16162;
                    arrayList3.add(e70Var3);
                    e70Var3.f4028.add(e70Var);
                    this.f16169.f4640.f16168.f4028.add(e70Var);
                    this.f16169.f4640.f16165.f4028.add(e70Var);
                    e70Var.f4037 = true;
                    arrayList2.add(d30Var3);
                    arrayList2.add(d30Var2);
                    d30Var3.f4029.add(e70Var);
                    arrayList = d30Var2.f4029;
                }
                arrayList.add(e70Var);
            }
        }
        dw dwVar14 = this.f16169;
        dv[] dvVarArr2 = dwVar14.f4683;
        dv dvVar4 = dvVarArr2[0];
        if (dvVar4.f4621 == null) {
            dv dvVar5 = dvVarArr2[1];
            if (dvVar5.f4621 != null) {
                d30 m99094 = xa3.m9909(dvVar5);
                if (m99094 != null) {
                    xa3.m9910(d30Var2, m99094, -this.f16169.f4683[1].m4926());
                    m9913(d30Var3, d30Var2, -1, e70Var);
                    return;
                }
                return;
            }
            if ((dwVar14 instanceof kt0) || (dwVar3 = dwVar14.f4672) == null) {
                return;
            } else {
                xa3.m9910(d30Var3, dwVar3.f4642.f16168, dwVar14.m4941());
            }
        } else {
            if (dvVarArr2[1].f4621 != null) {
                boolean m49693 = dwVar14.m4969();
                dw dwVar15 = this.f16169;
                if (m49693) {
                    d30Var3.f4031 = dwVar15.f4683[0].m4926();
                    dvVar = this.f16169.f4683[1];
                    d30Var2.f4031 = -dvVar.m4926();
                    return;
                }
                d30 m99095 = xa3.m9909(dwVar15.f4683[0]);
                d30 m99096 = xa3.m9909(this.f16169.f4683[1]);
                if (m99095 != null) {
                    m99095.m4197(this);
                }
                if (m99096 != null) {
                    m99096.m4197(this);
                }
                this.f16166 = 4;
                return;
            }
            d30 m99097 = xa3.m9909(dvVar4);
            if (m99097 == null) {
                return;
            } else {
                xa3.m9910(d30Var3, m99097, this.f16169.f4683[0].m4926());
            }
        }
        m9913(d30Var2, d30Var3, 1, e70Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x0219, code lost:
    
        if (r8 != 1) goto L115;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0274  */
    @Override // i.x20
    /* renamed from: ۦۖ۫ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3666(x20 x20Var) {
        float f;
        boolean z;
        int m9912;
        int m99122;
        float f2;
        int m99123;
        int m99124;
        float f3;
        float f4;
        int i2;
        if (vs1.m9748(this.f16166) == 3) {
            dw dwVar = this.f16169;
            m9911(dwVar.f4651, dwVar.f4650, 0);
            return;
        }
        e70 e70Var = this.f16162;
        boolean z2 = e70Var.f4034;
        cw cwVar = cw.f3901;
        d30 d30Var = this.f16168;
        d30 d30Var2 = this.f16165;
        if (!z2 && this.f16164 == cwVar) {
            dw dwVar2 = this.f16169;
            int i3 = dwVar2.f4632;
            if (i3 == 2) {
                f = 0.5f;
                dw dwVar3 = dwVar2.f4672;
                if (dwVar3 != null) {
                    if (dwVar3.f4642.f16162.f4034) {
                        e70Var.mo4196((int) ((r3.f4035 * dwVar2.f4659) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                int i4 = dwVar2.f4633;
                if (i4 == 0 || i4 == 3) {
                    b53 b53Var = dwVar2.f4640;
                    d30 d30Var3 = b53Var.f16168;
                    d30 d30Var4 = b53Var.f16165;
                    boolean z3 = dwVar2.f4651.f4621 != null;
                    boolean z4 = dwVar2.f4652.f4621 != null;
                    boolean z5 = dwVar2.f4650.f4621 != null;
                    boolean z6 = dwVar2.f4685.f4621 != null;
                    f = 0.5f;
                    int i5 = dwVar2.f4675;
                    if (z3 && z4 && z5 && z6) {
                        float f5 = dwVar2.f4677;
                        boolean z7 = d30Var3.f4034;
                        ArrayList arrayList = d30Var3.f4029;
                        int[] iArr = f10872;
                        if (z7 && d30Var4.f4034) {
                            if (d30Var.f4039 && d30Var2.f4039) {
                                m7755(iArr, ((d30) d30Var.f4029.get(0)).f4035 + d30Var.f4031, ((d30) d30Var2.f4029.get(0)).f4035 - d30Var2.f4031, d30Var3.f4035 + d30Var3.f4031, d30Var4.f4035 - d30Var4.f4031, f5, i5);
                                e70Var.mo4196(iArr[0]);
                                this.f16169.f4640.f16162.mo4196(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (d30Var.f4034 && d30Var2.f4034) {
                            if (!d30Var3.f4039 || !d30Var4.f4039) {
                                return;
                            }
                            m7755(iArr, d30Var.f4035 + d30Var.f4031, d30Var2.f4035 - d30Var2.f4031, ((d30) arrayList.get(0)).f4035 + d30Var3.f4031, ((d30) d30Var4.f4029.get(0)).f4035 - d30Var4.f4031, f5, i5);
                            e70Var.mo4196(iArr[0]);
                            this.f16169.f4640.f16162.mo4196(iArr[1]);
                        }
                        if (!d30Var.f4039 || !d30Var2.f4039 || !d30Var3.f4039 || !d30Var4.f4039) {
                            return;
                        }
                        m7755(iArr, ((d30) d30Var.f4029.get(0)).f4035 + d30Var.f4031, ((d30) d30Var2.f4029.get(0)).f4035 - d30Var2.f4031, ((d30) arrayList.get(0)).f4035 + d30Var3.f4031, ((d30) d30Var4.f4029.get(0)).f4035 - d30Var4.f4031, f5, i5);
                        e70Var.mo4196(iArr[0]);
                        this.f16169.f4640.f16162.mo4196(iArr[1]);
                    } else if (z3 && z5) {
                        if (!d30Var.f4039 || !d30Var2.f4039) {
                            return;
                        }
                        float f6 = dwVar2.f4677;
                        int i6 = ((d30) d30Var.f4029.get(0)).f4035 + d30Var.f4031;
                        int i7 = ((d30) d30Var2.f4029.get(0)).f4035 - d30Var2.f4031;
                        if (i5 == -1 || i5 == 0) {
                            m99123 = m9912(i7 - i6, 0);
                            int i8 = (int) ((m99123 * f6) + 0.5f);
                            m99124 = m9912(i8, 1);
                            if (i8 != m99124) {
                                f3 = m99124 / f6;
                                m99123 = (int) (f3 + 0.5f);
                            }
                            e70Var.mo4196(m99123);
                            this.f16169.f4640.f16162.mo4196(m99124);
                        } else if (i5 == 1) {
                            m99123 = m9912(i7 - i6, 0);
                            int i9 = (int) ((m99123 / f6) + 0.5f);
                            m99124 = m9912(i9, 1);
                            if (i9 != m99124) {
                                f3 = m99124 * f6;
                                m99123 = (int) (f3 + 0.5f);
                            }
                            e70Var.mo4196(m99123);
                            this.f16169.f4640.f16162.mo4196(m99124);
                        }
                    } else if (z4 && z6) {
                        if (!d30Var3.f4039 || !d30Var4.f4039) {
                            return;
                        }
                        float f7 = dwVar2.f4677;
                        int i10 = ((d30) d30Var3.f4029.get(0)).f4035 + d30Var3.f4031;
                        int i11 = ((d30) d30Var4.f4029.get(0)).f4035 - d30Var4.f4031;
                        if (i5 != -1) {
                            if (i5 == 0) {
                                m9912 = m9912(i11 - i10, 1);
                                int i12 = (int) ((m9912 * f7) + 0.5f);
                                m99122 = m9912(i12, 0);
                                if (i12 != m99122) {
                                    f2 = m99122 / f7;
                                    m9912 = (int) (f2 + 0.5f);
                                }
                                e70Var.mo4196(m99122);
                                this.f16169.f4640.f16162.mo4196(m9912);
                            }
                        }
                        m9912 = m9912(i11 - i10, 1);
                        int i13 = (int) ((m9912 / f7) + 0.5f);
                        m99122 = m9912(i13, 0);
                        if (i13 != m99122) {
                            f2 = m99122 * f7;
                            m9912 = (int) (f2 + 0.5f);
                        }
                        e70Var.mo4196(m99122);
                        this.f16169.f4640.f16162.mo4196(m9912);
                    }
                } else {
                    int i14 = dwVar2.f4675;
                    if (i14 != -1) {
                        if (i14 == 0) {
                            f4 = dwVar2.f4640.f16162.f4035 / dwVar2.f4677;
                            i2 = (int) (f4 + 0.5f);
                            e70Var.mo4196(i2);
                        } else if (i14 != 1) {
                            i2 = 0;
                            e70Var.mo4196(i2);
                        }
                    }
                    f4 = dwVar2.f4640.f16162.f4035 * dwVar2.f4677;
                    i2 = (int) (f4 + 0.5f);
                    e70Var.mo4196(i2);
                }
            }
            z = d30Var.f4039;
            ArrayList arrayList2 = d30Var.f4029;
            if (z) {
                return;
            }
            boolean z8 = d30Var2.f4039;
            ArrayList arrayList3 = d30Var2.f4029;
            if (z8) {
                if (d30Var.f4034 && d30Var2.f4034 && e70Var.f4034) {
                    return;
                }
                if (!e70Var.f4034 && this.f16164 == cwVar) {
                    dw dwVar4 = this.f16169;
                    if (dwVar4.f4632 == 0 && !dwVar4.m4969()) {
                        d30 d30Var5 = (d30) arrayList2.get(0);
                        d30 d30Var6 = (d30) arrayList3.get(0);
                        int i15 = d30Var5.f4035 + d30Var.f4031;
                        int i16 = d30Var6.f4035 + d30Var2.f4031;
                        d30Var.mo4196(i15);
                        d30Var2.mo4196(i16);
                        e70Var.mo4196(i16 - i15);
                        return;
                    }
                }
                if (!e70Var.f4034 && this.f16164 == cwVar && this.f16170 == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int min = Math.min((((d30) arrayList3.get(0)).f4035 + d30Var2.f4031) - (((d30) arrayList2.get(0)).f4035 + d30Var.f4031), e70Var.f4898);
                    dw dwVar5 = this.f16169;
                    int i17 = dwVar5.f4661;
                    int max = Math.max(dwVar5.f4667, min);
                    if (i17 > 0) {
                        max = Math.min(i17, max);
                    }
                    e70Var.mo4196(max);
                }
                if (e70Var.f4034) {
                    d30 d30Var7 = (d30) arrayList2.get(0);
                    d30 d30Var8 = (d30) arrayList3.get(0);
                    int i18 = d30Var7.f4035;
                    int i19 = d30Var.f4031 + i18;
                    int i20 = d30Var8.f4035;
                    int i21 = d30Var2.f4031 + i20;
                    float f8 = this.f16169.f4701;
                    if (d30Var7 == d30Var8) {
                        f8 = f;
                    } else {
                        i18 = i19;
                        i20 = i21;
                    }
                    d30Var.mo4196((int) ((((i20 - i18) - e70Var.f4035) * f8) + i18 + f));
                    d30Var2.mo4196(d30Var.f4035 + e70Var.f4035);
                    return;
                }
                return;
            }
            return;
        }
        f = 0.5f;
        z = d30Var.f4039;
        ArrayList arrayList22 = d30Var.f4029;
        if (z) {
        }
    }
}
