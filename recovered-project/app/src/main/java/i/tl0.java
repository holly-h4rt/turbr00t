package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tl0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f14151;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ vl0 f14152;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f14155;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public dv f14159;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public dv f14160;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public dv f14161;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f14162;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f14163;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public dv f14164;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f14165;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f14167;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public dw f14166 = null;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f14168 = 0;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f14156 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f14153 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f14154 = 0;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f14158 = 0;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f14157 = 0;

    public tl0(vl0 vl0Var, int i2, dv dvVar, dv dvVar2, dv dvVar3, dv dvVar4, int i3) {
        this.f14152 = vl0Var;
        this.f14167 = i2;
        this.f14161 = dvVar;
        this.f14159 = dvVar2;
        this.f14160 = dvVar3;
        this.f14164 = dvVar4;
        this.f14165 = vl0Var.f7111;
        this.f14162 = vl0Var.f7116;
        this.f14163 = vl0Var.f7115;
        this.f14155 = vl0Var.f7112;
        this.f14151 = i3;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9347(int i2) {
        vl0 vl0Var;
        int i3;
        int i4 = this.f14157;
        if (i4 != 0) {
            int i5 = this.f14158;
            int i6 = i2 / i4;
            int i7 = 0;
            while (true) {
                vl0Var = this.f14152;
                if (i7 >= i5 || (i3 = this.f14154 + i7) >= vl0Var.f15299) {
                    break;
                }
                dw dwVar = vl0Var.f15298[i3];
                int i8 = this.f14167;
                cw cwVar = cw.f3898;
                cw cwVar2 = cw.f3901;
                if (i8 == 0) {
                    if (dwVar != null) {
                        cw[] cwVarArr = dwVar.f4674;
                        if (cwVarArr[0] == cwVar2 && dwVar.f4632 == 0) {
                            vl0Var.m6080(dwVar, cwVar, i6, cwVarArr[1], dwVar.m4945());
                        }
                    }
                } else if (dwVar != null) {
                    cw[] cwVarArr2 = dwVar.f4674;
                    if (cwVarArr2[1] == cwVar2 && dwVar.f4633 == 0) {
                        int i9 = i6;
                        vl0Var.m6080(dwVar, cwVarArr2[0], dwVar.m4940(), cwVar, i9);
                        i6 = i9;
                    }
                }
                i7++;
            }
            this.f14156 = 0;
            this.f14153 = 0;
            this.f14166 = null;
            this.f14168 = 0;
            int i10 = this.f14158;
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = this.f14154 + i11;
                if (i12 >= vl0Var.f15299) {
                    return;
                }
                dw dwVar2 = vl0Var.f15298[i12];
                if (this.f14167 == 0) {
                    int m4940 = dwVar2.m4940();
                    int i13 = vl0Var.f15312;
                    if (dwVar2.f4695 == 8) {
                        i13 = 0;
                    }
                    this.f14156 = m4940 + i13 + this.f14156;
                    int m9718 = vl0Var.m9718(dwVar2, this.f14151);
                    if (this.f14166 == null || this.f14168 < m9718) {
                        this.f14166 = dwVar2;
                        this.f14168 = m9718;
                        this.f14153 = m9718;
                    }
                } else {
                    int m9719 = vl0Var.m9719(dwVar2, this.f14151);
                    int m97182 = vl0Var.m9718(dwVar2, this.f14151);
                    int i14 = vl0Var.f15302;
                    if (dwVar2.f4695 == 8) {
                        i14 = 0;
                    }
                    this.f14153 = m97182 + i14 + this.f14153;
                    if (this.f14166 == null || this.f14168 < m9719) {
                        this.f14166 = dwVar2;
                        this.f14168 = m9719;
                        this.f14156 = m9719;
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m9348(int i2, dv dvVar, dv dvVar2, dv dvVar3, dv dvVar4, int i3, int i4, int i5, int i6, int i7) {
        this.f14167 = i2;
        this.f14161 = dvVar;
        this.f14159 = dvVar2;
        this.f14160 = dvVar3;
        this.f14164 = dvVar4;
        this.f14165 = i3;
        this.f14162 = i4;
        this.f14163 = i5;
        this.f14155 = i6;
        this.f14151 = i7;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m9349() {
        int i2 = this.f14167;
        int i3 = this.f14156;
        return i2 == 0 ? i3 - this.f14152.f15312 : i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x0271, code lost:
    
        if (r8 != 2) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00f9, code lost:
    
        if (r24 != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0109, code lost:
    
        r8 = 1.0f - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0107, code lost:
    
        if (r24 != false) goto L89;
     */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9350(int i2, boolean z, boolean z2) {
        vl0 vl0Var;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        dw dwVar;
        boolean z3;
        int i7;
        int i8;
        int i9;
        float f2;
        int i10;
        float f3;
        int i11;
        int i12 = this.f14158;
        int i13 = 0;
        while (true) {
            vl0Var = this.f14152;
            if (i13 >= i12 || (i11 = this.f14154 + i13) >= vl0Var.f15299) {
                break;
            }
            dw dwVar2 = vl0Var.f15298[i11];
            if (dwVar2 != null) {
                dwVar2.m4963();
            }
            i13++;
        }
        if (i12 == 0 || this.f14166 == null) {
            return;
        }
        boolean z4 = z2 && i2 == 0;
        int i14 = -1;
        int i15 = -1;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = this.f14154 + (z ? (i12 - 1) - i16 : i16);
            if (i17 >= vl0Var.f15299) {
                break;
            }
            dw dwVar3 = vl0Var.f15298[i17];
            if (dwVar3 != null && dwVar3.f4695 == 0) {
                if (i15 == -1) {
                    i15 = i16;
                }
                i14 = i16;
            }
        }
        int i18 = this.f14167;
        dw dwVar4 = this.f14166;
        if (i18 != 0) {
            boolean z5 = z4;
            int i19 = i14;
            dwVar4.f4689 = vl0Var.f15294;
            dv dvVar = dwVar4.f4651;
            dv dvVar2 = dwVar4.f4650;
            int i20 = this.f14165;
            if (i2 > 0) {
                i20 += vl0Var.f15312;
            }
            if (z) {
                dvVar2.m4934(this.f14160, i20);
                if (z2) {
                    dvVar.m4934(this.f14161, this.f14163);
                }
                if (i2 > 0) {
                    this.f14160.f4622.f4651.m4934(dvVar2, 0);
                }
            } else {
                dvVar.m4934(this.f14161, i20);
                if (z2) {
                    dvVar2.m4934(this.f14160, this.f14163);
                }
                if (i2 > 0) {
                    this.f14161.f4622.f4650.m4934(dvVar, 0);
                }
            }
            int i21 = 0;
            dw dwVar5 = null;
            for (int i22 = i12; i21 < i22; i22 = i3) {
                int i23 = this.f14154 + i21;
                if (i23 >= vl0Var.f15299) {
                    return;
                }
                dw dwVar6 = vl0Var.f15298[i23];
                if (dwVar6 == null) {
                    i3 = i22;
                } else {
                    dv dvVar3 = dwVar6.f4651;
                    dv dvVar4 = dwVar6.f4652;
                    dv dvVar5 = dwVar6.f4650;
                    if (i21 == 0) {
                        dwVar6.m4948(dvVar4, this.f14159, this.f14162);
                        int i24 = vl0Var.f15288;
                        float f4 = vl0Var.f15309;
                        if (this.f14154 == 0) {
                            i6 = vl0Var.f15292;
                            i3 = i22;
                            i5 = -1;
                            if (i6 != -1) {
                                f = vl0Var.f15307;
                                f4 = f;
                                i24 = i6;
                                dwVar6.f4690 = i24;
                                dwVar6.f4696 = f4;
                            }
                        } else {
                            i3 = i22;
                            i5 = -1;
                        }
                        if (z2 && (i6 = vl0Var.f15290) != i5) {
                            f = vl0Var.f15311;
                            f4 = f;
                            i24 = i6;
                        }
                        dwVar6.f4690 = i24;
                        dwVar6.f4696 = f4;
                    } else {
                        i3 = i22;
                    }
                    if (i21 == i3 - 1) {
                        dwVar6.m4948(dwVar6.f4685, this.f14164, this.f14155);
                    }
                    if (dwVar5 != null) {
                        dv dvVar6 = dwVar5.f4685;
                        dvVar4.m4934(dvVar6, vl0Var.f15302);
                        if (i21 == i15) {
                            int i25 = this.f14162;
                            if (dvVar4.m4932()) {
                                dvVar4.f4625 = i25;
                            }
                        }
                        dvVar6.m4934(dvVar4, 0);
                        if (i21 == i19 + 1) {
                            int i26 = this.f14155;
                            if (dvVar6.m4932()) {
                                dvVar6.f4625 = i26;
                            }
                        }
                    }
                    if (dwVar6 != dwVar4) {
                        int i27 = vl0Var.f15303;
                        if (z) {
                            if (i27 != 0) {
                                if (i27 != 1) {
                                }
                                dvVar3.m4934(dvVar, 0);
                            }
                            i4 = 0;
                            dvVar5.m4934(dvVar2, i4);
                        } else {
                            if (i27 != 0) {
                                if (i27 != 1) {
                                    if (i27 == 2) {
                                        if (z5) {
                                            dvVar3.m4934(this.f14161, this.f14165);
                                            dvVar5.m4934(this.f14160, this.f14163);
                                        }
                                        i4 = 0;
                                        dvVar3.m4934(dvVar, 0);
                                        dvVar5.m4934(dvVar2, i4);
                                    }
                                }
                                i4 = 0;
                                dvVar5.m4934(dvVar2, i4);
                            }
                            dvVar3.m4934(dvVar, 0);
                        }
                    }
                    dwVar5 = dwVar6;
                }
                i21++;
            }
            return;
        }
        dwVar4.f4690 = vl0Var.f15288;
        dv dvVar7 = dwVar4.f4685;
        dv dvVar8 = dwVar4.f4652;
        int i28 = this.f14162;
        if (i2 > 0) {
            i28 += vl0Var.f15302;
        }
        dvVar8.m4934(this.f14159, i28);
        if (z2) {
            dvVar7.m4934(this.f14164, this.f14155);
        }
        if (i2 > 0) {
            this.f14159.f4622.f4685.m4934(dvVar8, 0);
        }
        if (vl0Var.f15306 == 3 && !dwVar4.f4656) {
            for (int i29 = 0; i29 < i12; i29++) {
                int i30 = this.f14154 + (z ? (i12 - 1) - i29 : i29);
                if (i30 >= vl0Var.f15299) {
                    break;
                }
                dwVar = vl0Var.f15298[i30];
                if (dwVar.f4656) {
                    break;
                }
            }
        }
        dwVar = dwVar4;
        int i31 = 0;
        dw dwVar7 = null;
        while (i31 < i12) {
            int i32 = z ? (i12 - 1) - i31 : i31;
            int i33 = this.f14154 + i32;
            if (i33 >= vl0Var.f15299) {
                return;
            }
            dw dwVar8 = vl0Var.f15298[i33];
            if (dwVar8 == null) {
                i8 = i12;
                z3 = z4;
                i7 = i14;
            } else {
                dv dvVar9 = dwVar8.f4652;
                dv dvVar10 = dwVar8.f4685;
                dv dvVar11 = dwVar8.f4651;
                z3 = z4;
                if (i31 == 0) {
                    i7 = i14;
                    dwVar8.m4948(dvVar11, this.f14161, this.f14165);
                } else {
                    i7 = i14;
                }
                if (i32 == 0) {
                    int i34 = vl0Var.f15294;
                    float f5 = vl0Var.f15291;
                    if (z) {
                        f5 = 1.0f - f5;
                    }
                    if (this.f14154 == 0) {
                        i10 = vl0Var.f15289;
                        f2 = f5;
                        if (i10 != -1) {
                            f3 = vl0Var.f15310;
                        }
                    } else {
                        f2 = f5;
                    }
                    if (!z2 || (i10 = vl0Var.f15293) == -1) {
                        i10 = i34;
                        f3 = f2;
                    } else {
                        f3 = vl0Var.f15308;
                    }
                    dwVar8.f4689 = i10;
                    dwVar8.f4701 = f3;
                }
                if (i31 == i12 - 1) {
                    i8 = i12;
                    dwVar8.m4948(dwVar8.f4650, this.f14160, this.f14163);
                } else {
                    i8 = i12;
                }
                if (dwVar7 != null) {
                    dv dvVar12 = dwVar7.f4650;
                    dvVar11.m4934(dvVar12, vl0Var.f15312);
                    if (i31 == i15) {
                        int i35 = this.f14165;
                        if (dvVar11.m4932()) {
                            dvVar11.f4625 = i35;
                        }
                    }
                    dvVar12.m4934(dvVar11, 0);
                    if (i31 == i7 + 1) {
                        int i36 = this.f14163;
                        if (dvVar12.m4932()) {
                            dvVar12.f4625 = i36;
                        }
                    }
                }
                if (dwVar8 != dwVar4) {
                    int i37 = vl0Var.f15306;
                    if (i37 == 3 && dwVar.f4656 && dwVar8 != dwVar && dwVar8.f4656) {
                        dwVar8.f4684.m4934(dwVar.f4684, 0);
                    } else if (i37 != 0) {
                        if (i37 == 1) {
                            i9 = 0;
                        } else if (z3) {
                            dvVar9.m4934(this.f14159, this.f14162);
                            dvVar10.m4934(this.f14164, this.f14155);
                        } else {
                            i9 = 0;
                            dvVar9.m4934(dvVar8, 0);
                        }
                        dvVar10.m4934(dvVar7, i9);
                    } else {
                        dvVar9.m4934(dvVar8, 0);
                    }
                }
                dwVar7 = dwVar8;
            }
            i31++;
            z4 = z3;
            i14 = i7;
            i12 = i8;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9351(dw dwVar) {
        int i2 = this.f14167;
        int i3 = this.f14151;
        cw cwVar = cw.f3901;
        vl0 vl0Var = this.f14152;
        if (i2 == 0) {
            int m9719 = vl0Var.m9719(dwVar, i3);
            if (dwVar.f4674[0] == cwVar) {
                this.f14157++;
                m9719 = 0;
            }
            this.f14156 = m9719 + (dwVar.f4695 != 8 ? vl0Var.f15312 : 0) + this.f14156;
            int m9718 = vl0Var.m9718(dwVar, this.f14151);
            if (this.f14166 == null || this.f14168 < m9718) {
                this.f14166 = dwVar;
                this.f14168 = m9718;
                this.f14153 = m9718;
            }
        } else {
            int m97192 = vl0Var.m9719(dwVar, i3);
            int m97182 = vl0Var.m9718(dwVar, this.f14151);
            if (dwVar.f4674[1] == cwVar) {
                this.f14157++;
                m97182 = 0;
            }
            this.f14153 = m97182 + (dwVar.f4695 != 8 ? vl0Var.f15302 : 0) + this.f14153;
            if (this.f14166 == null || this.f14168 < m97192) {
                this.f14166 = dwVar;
                this.f14168 = m97192;
                this.f14156 = m97192;
            }
        }
        this.f14158++;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m9352() {
        int i2 = this.f14167;
        int i3 = this.f14153;
        return i2 == 1 ? i3 - this.f14152.f15302 : i3;
    }
}
