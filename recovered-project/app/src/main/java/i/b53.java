package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b53 extends xa3 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public d30 f2995;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public pg f2996;

    public final String toString() {
        return "VerticalRun " + this.f16169.f4699;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m3661() {
        this.f16167 = false;
        d30 d30Var = this.f16168;
        d30Var.m4198();
        d30Var.f4034 = false;
        d30 d30Var2 = this.f16165;
        d30Var2.m4198();
        d30Var2.f4034 = false;
        d30 d30Var3 = this.f2995;
        d30Var3.m4198();
        d30Var3.f4034 = false;
        this.f16162.f4034 = false;
    }

    @Override // i.xa3
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean mo3662() {
        return this.f16164 != cw.f3901 || this.f16169.f4633 == 0;
    }

    @Override // i.xa3
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo3663() {
        d30 d30Var = this.f16168;
        if (d30Var.f4034) {
            this.f16169.f4671 = d30Var.f4035;
        }
    }

    @Override // i.xa3
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void mo3664() {
        this.f16171 = null;
        this.f16168.m4198();
        this.f16165.m4198();
        this.f2995.m4198();
        this.f16162.m4198();
        this.f16167 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x028d, code lost:
    
        if (r1.f16164 == r8) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0308, code lost:
    
        r1.f16162.f4028.add(r4);
        r5.add(r17.f16169.f4642.f16162);
        r4.f4038 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02b5, code lost:
    
        if (r17.f16169.f4656 != false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0306, code lost:
    
        if (r1.f16164 == r8) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0256, code lost:
    
        if (r17.f16169.f4656 != false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02b7, code lost:
    
        m9913(r1, r10, 1, r17.f2996);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v99, types: [i.e70, i.pg] */
    @Override // i.xa3
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3665() {
        dw dwVar;
        dw dwVar2;
        xa3 xa3Var;
        dv dvVar;
        dw dwVar3;
        ot0 ot0Var;
        dw dwVar4;
        dw dwVar5;
        d30 d30Var = this.f2995;
        dw dwVar6 = this.f16169;
        boolean z = dwVar6.f4648;
        e70 e70Var = this.f16162;
        if (z) {
            e70Var.mo4196(dwVar6.m4945());
        }
        boolean z2 = e70Var.f4034;
        ArrayList arrayList = e70Var.f4028;
        ArrayList arrayList2 = e70Var.f4029;
        cw cwVar = cw.f3900;
        cw cwVar2 = cw.f3898;
        cw cwVar3 = cw.f3901;
        d30 d30Var2 = this.f16165;
        d30 d30Var3 = this.f16168;
        if (!z2) {
            dw dwVar7 = this.f16169;
            this.f16164 = dwVar7.f4674[1];
            if (dwVar7.f4656) {
                this.f2996 = new e70(this);
            }
            cw cwVar4 = this.f16164;
            if (cwVar4 != cwVar3) {
                if (cwVar4 == cwVar && (dwVar5 = this.f16169.f4672) != null && dwVar5.f4674[1] == cwVar2) {
                    int m4945 = (dwVar5.m4945() - this.f16169.f4652.m4926()) - this.f16169.f4685.m4926();
                    xa3.m9910(d30Var3, dwVar5.f4640.f16168, this.f16169.f4652.m4926());
                    xa3.m9910(d30Var2, dwVar5.f4640.f16165, -this.f16169.f4685.m4926());
                    e70Var.mo4196(m4945);
                    return;
                }
                if (cwVar4 == cwVar2) {
                    e70Var.mo4196(this.f16169.m4945());
                }
            }
        } else if (this.f16164 == cwVar && (dwVar2 = (dwVar = this.f16169).f4672) != null && dwVar2.f4674[1] == cwVar2) {
            xa3.m9910(d30Var3, dwVar2.f4640.f16168, dwVar.f4652.m4926());
            xa3.m9910(d30Var2, dwVar2.f4640.f16165, -this.f16169.f4685.m4926());
            return;
        }
        if (e70Var.f4034) {
            dw dwVar8 = this.f16169;
            if (dwVar8.f4648) {
                dv[] dvVarArr = dwVar8.f4683;
                dv dvVar2 = dvVarArr[2];
                if (dvVar2.f4621 == null) {
                    dv dvVar3 = dvVarArr[3];
                    if (dvVar3.f4621 != null) {
                        d30 m9909 = xa3.m9909(dvVar3);
                        if (m9909 != null) {
                            xa3.m9910(d30Var2, m9909, -this.f16169.f4683[3].m4926());
                            xa3.m9910(d30Var3, d30Var2, -e70Var.f4035);
                        }
                        dwVar4 = this.f16169;
                        if (!dwVar4.f4656) {
                            return;
                        }
                    } else {
                        dv dvVar4 = dvVarArr[4];
                        if (dvVar4.f4621 != null) {
                            d30 m99092 = xa3.m9909(dvVar4);
                            if (m99092 != null) {
                                xa3.m9910(d30Var, m99092, 0);
                                xa3.m9910(d30Var3, d30Var, -this.f16169.f4668);
                                xa3.m9910(d30Var2, d30Var3, e70Var.f4035);
                                return;
                            }
                            return;
                        }
                        if ((dwVar8 instanceof kt0) || dwVar8.f4672 == null || dwVar8.mo4951(7).f4621 != null) {
                            return;
                        }
                        dw dwVar9 = this.f16169;
                        xa3.m9910(d30Var3, dwVar9.f4672.f4640.f16168, dwVar9.m4971());
                        xa3.m9910(d30Var2, d30Var3, e70Var.f4035);
                        dwVar4 = this.f16169;
                        if (!dwVar4.f4656) {
                            return;
                        }
                    }
                } else if (dvVarArr[3].f4621 != null) {
                    boolean m4970 = dwVar8.m4970();
                    dw dwVar10 = this.f16169;
                    if (m4970) {
                        d30Var3.f4031 = dwVar10.f4683[2].m4926();
                        d30Var2.f4031 = -this.f16169.f4683[3].m4926();
                    } else {
                        d30 m99093 = xa3.m9909(dwVar10.f4683[2]);
                        if (m99093 != null) {
                            xa3.m9910(d30Var3, m99093, this.f16169.f4683[2].m4926());
                        }
                        d30 m99094 = xa3.m9909(this.f16169.f4683[3]);
                        if (m99094 != null) {
                            xa3.m9910(d30Var2, m99094, -this.f16169.f4683[3].m4926());
                        }
                        d30Var3.f4037 = true;
                        d30Var2.f4037 = true;
                    }
                    dwVar4 = this.f16169;
                    if (!dwVar4.f4656) {
                        return;
                    }
                } else {
                    d30 m99095 = xa3.m9909(dvVar2);
                    if (m99095 == null) {
                        return;
                    }
                    xa3.m9910(d30Var3, m99095, this.f16169.f4683[2].m4926());
                    xa3.m9910(d30Var2, d30Var3, e70Var.f4035);
                    dwVar4 = this.f16169;
                    if (!dwVar4.f4656) {
                        return;
                    }
                }
                xa3.m9910(d30Var, d30Var3, dwVar4.f4668);
                return;
            }
        } else if (this.f16164 == cwVar3) {
            dw dwVar11 = this.f16169;
            int i2 = dwVar11.f4633;
            if (i2 == 2) {
                dw dwVar12 = dwVar11.f4672;
                if (dwVar12 != null) {
                    xa3Var = dwVar12.f4640;
                    e70 e70Var2 = xa3Var.f16162;
                    arrayList2.add(e70Var2);
                    e70Var2.f4028.add(e70Var);
                    e70Var.f4037 = true;
                    arrayList.add(d30Var3);
                    arrayList.add(d30Var2);
                }
            } else if (i2 == 3 && !dwVar11.m4970()) {
                dw dwVar13 = this.f16169;
                if (dwVar13.f4632 != 3) {
                    xa3Var = dwVar13.f4642;
                    e70 e70Var22 = xa3Var.f16162;
                    arrayList2.add(e70Var22);
                    e70Var22.f4028.add(e70Var);
                    e70Var.f4037 = true;
                    arrayList.add(d30Var3);
                    arrayList.add(d30Var2);
                }
            }
            dw dwVar14 = this.f16169;
            dv[] dvVarArr2 = dwVar14.f4683;
            dv dvVar5 = dvVarArr2[2];
            dvVar = dvVar5.f4621;
            if (dvVar == null && dvVarArr2[3].f4621 != null) {
                boolean m49702 = dwVar14.m4970();
                dw dwVar15 = this.f16169;
                if (m49702) {
                    d30Var3.f4031 = dwVar15.f4683[2].m4926();
                    d30Var2.f4031 = -this.f16169.f4683[3].m4926();
                } else {
                    d30 m99096 = xa3.m9909(dwVar15.f4683[2]);
                    d30 m99097 = xa3.m9909(this.f16169.f4683[3]);
                    if (m99096 != null) {
                        m99096.m4197(this);
                    }
                    if (m99097 != null) {
                        m99097.m4197(this);
                    }
                    this.f16166 = 4;
                }
            } else if (dvVar == null) {
                d30 m99098 = xa3.m9909(dvVar5);
                if (m99098 != null) {
                    xa3.m9910(d30Var3, m99098, this.f16169.f4683[2].m4926());
                    m9913(d30Var2, d30Var3, 1, e70Var);
                    if (this.f16169.f4656) {
                        m9913(d30Var, d30Var3, 1, this.f2996);
                    }
                    if (this.f16164 == cwVar3) {
                        dw dwVar16 = this.f16169;
                        if (dwVar16.f4677 > 0.0f) {
                            ot0Var = dwVar16.f4642;
                        }
                    }
                }
            } else {
                dv dvVar6 = dvVarArr2[3];
                if (dvVar6.f4621 != null) {
                    d30 m99099 = xa3.m9909(dvVar6);
                    if (m99099 != null) {
                        xa3.m9910(d30Var2, m99099, -this.f16169.f4683[3].m4926());
                        m9913(d30Var3, d30Var2, -1, e70Var);
                    }
                } else {
                    dv dvVar7 = dvVarArr2[4];
                    if (dvVar7.f4621 != null) {
                        d30 m990910 = xa3.m9909(dvVar7);
                        if (m990910 != null) {
                            xa3.m9910(d30Var, m990910, 0);
                            m9913(d30Var3, d30Var, -1, this.f2996);
                            m9913(d30Var2, d30Var3, 1, e70Var);
                        }
                    } else if (!(dwVar14 instanceof kt0) && (dwVar3 = dwVar14.f4672) != null) {
                        xa3.m9910(d30Var3, dwVar3.f4640.f16168, dwVar14.m4971());
                        m9913(d30Var2, d30Var3, 1, e70Var);
                        if (this.f16169.f4656) {
                            m9913(d30Var, d30Var3, 1, this.f2996);
                        }
                        if (this.f16164 == cwVar3) {
                            dw dwVar17 = this.f16169;
                            if (dwVar17.f4677 > 0.0f) {
                                ot0Var = dwVar17.f4642;
                            }
                        }
                    }
                }
            }
            if (arrayList2.size() != 0) {
                e70Var.f4039 = true;
                return;
            }
            return;
        }
        e70Var.m4197(this);
        dw dwVar142 = this.f16169;
        dv[] dvVarArr22 = dwVar142.f4683;
        dv dvVar52 = dvVarArr22[2];
        dvVar = dvVar52.f4621;
        if (dvVar == null) {
        }
        if (dvVar == null) {
        }
        if (arrayList2.size() != 0) {
        }
    }

    @Override // i.x20
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo3666(x20 x20Var) {
        float f;
        float f2;
        float f3;
        int i2;
        if (vs1.m9748(this.f16166) == 3) {
            dw dwVar = this.f16169;
            m9911(dwVar.f4652, dwVar.f4685, 1);
            return;
        }
        e70 e70Var = this.f16162;
        boolean z = e70Var.f4039;
        cw cwVar = cw.f3901;
        if (z && !e70Var.f4034 && this.f16164 == cwVar) {
            dw dwVar2 = this.f16169;
            int i3 = dwVar2.f4633;
            if (i3 == 2) {
                dw dwVar3 = dwVar2.f4672;
                if (dwVar3 != null) {
                    e70 e70Var2 = dwVar3.f4640.f16162;
                    if (e70Var2.f4034) {
                        f = dwVar2.f4665;
                        f2 = e70Var2.f4035;
                        f3 = f2 * f;
                    }
                }
            } else if (i3 == 3) {
                e70 e70Var3 = dwVar2.f4642.f16162;
                if (e70Var3.f4034) {
                    int i4 = dwVar2.f4675;
                    if (i4 != -1) {
                        if (i4 == 0) {
                            f2 = e70Var3.f4035;
                            f = dwVar2.f4677;
                            f3 = f2 * f;
                        } else if (i4 != 1) {
                            i2 = 0;
                            e70Var.mo4196(i2);
                        }
                    }
                    f3 = e70Var3.f4035 / dwVar2.f4677;
                }
            }
            i2 = (int) (f3 + 0.5f);
            e70Var.mo4196(i2);
        }
        d30 d30Var = this.f16168;
        boolean z2 = d30Var.f4039;
        ArrayList arrayList = d30Var.f4029;
        if (z2) {
            d30 d30Var2 = this.f16165;
            boolean z3 = d30Var2.f4039;
            ArrayList arrayList2 = d30Var2.f4029;
            if (z3) {
                if (d30Var.f4034 && d30Var2.f4034 && e70Var.f4034) {
                    return;
                }
                if (!e70Var.f4034 && this.f16164 == cwVar) {
                    dw dwVar4 = this.f16169;
                    if (dwVar4.f4632 == 0 && !dwVar4.m4970()) {
                        d30 d30Var3 = (d30) arrayList.get(0);
                        d30 d30Var4 = (d30) arrayList2.get(0);
                        int i5 = d30Var3.f4035 + d30Var.f4031;
                        int i6 = d30Var4.f4035 + d30Var2.f4031;
                        d30Var.mo4196(i5);
                        d30Var2.mo4196(i6);
                        e70Var.mo4196(i6 - i5);
                        return;
                    }
                }
                if (!e70Var.f4034 && this.f16164 == cwVar && this.f16170 == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    d30 d30Var5 = (d30) arrayList.get(0);
                    int i7 = (((d30) arrayList2.get(0)).f4035 + d30Var2.f4031) - (d30Var5.f4035 + d30Var.f4031);
                    int i8 = e70Var.f4898;
                    if (i7 < i8) {
                        e70Var.mo4196(i7);
                    } else {
                        e70Var.mo4196(i8);
                    }
                }
                if (!e70Var.f4034 || arrayList.size() <= 0 || arrayList2.size() <= 0) {
                    return;
                }
                d30 d30Var6 = (d30) arrayList.get(0);
                d30 d30Var7 = (d30) arrayList2.get(0);
                int i9 = d30Var6.f4035;
                int i10 = d30Var.f4031 + i9;
                int i11 = d30Var7.f4035;
                int i12 = d30Var2.f4031 + i11;
                float f4 = this.f16169.f4696;
                if (d30Var6 == d30Var7) {
                    f4 = 0.5f;
                } else {
                    i9 = i10;
                    i11 = i12;
                }
                d30Var.mo4196((int) ((((i11 - i9) - e70Var.f4035) * f4) + i9 + 0.5f));
                d30Var2.mo4196(d30Var.f4035 + e70Var.f4035);
            }
        }
    }
}
