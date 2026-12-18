package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vl0 extends i93 {

    /* renamed from: ۦۛۙ, reason: contains not printable characters */
    public dw[] f15298;

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public int f15294 = -1;

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public int f15288 = -1;

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public int f15289 = -1;

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public int f15292 = -1;

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public int f15293 = -1;

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public int f15290 = -1;

    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public float f15291 = 0.5f;

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public float f15309 = 0.5f;

    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public float f15310 = 0.5f;

    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    public float f15307 = 0.5f;

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public float f15308 = 0.5f;

    /* renamed from: ۦۛ۫, reason: contains not printable characters */
    public float f15311 = 0.5f;

    /* renamed from: ۦۛ۬, reason: contains not printable characters */
    public int f15312 = 0;

    /* renamed from: ۦۛ۟, reason: contains not printable characters */
    public int f15302 = 0;

    /* renamed from: ۦۛ۠, reason: contains not printable characters */
    public int f15303 = 2;

    /* renamed from: ۦۛۤ, reason: contains not printable characters */
    public int f15306 = 2;

    /* renamed from: ۦۛۡ, reason: contains not printable characters */
    public int f15304 = 0;

    /* renamed from: ۦۛۢ, reason: contains not printable characters */
    public int f15305 = -1;

    /* renamed from: ۦۛۗ, reason: contains not printable characters */
    public int f15296 = 0;

    /* renamed from: ۦۛۘ, reason: contains not printable characters */
    public final ArrayList f15297 = new ArrayList();

    /* renamed from: ۦۛۖ, reason: contains not printable characters */
    public dw[] f15295 = null;

    /* renamed from: ۦۛۛ, reason: contains not printable characters */
    public dw[] f15300 = null;

    /* renamed from: ۦۛۜ, reason: contains not printable characters */
    public int[] f15301 = null;

    /* renamed from: ۦۛۚ, reason: contains not printable characters */
    public int f15299 = 0;

    @Override // i.kt0, i.dw
    /* renamed from: ۦۖۦ */
    public final void mo4952(dw dwVar, HashMap hashMap) {
        super.mo4952(dwVar, hashMap);
        vl0 vl0Var = (vl0) dwVar;
        this.f15294 = vl0Var.f15294;
        this.f15288 = vl0Var.f15288;
        this.f15289 = vl0Var.f15289;
        this.f15292 = vl0Var.f15292;
        this.f15293 = vl0Var.f15293;
        this.f15290 = vl0Var.f15290;
        this.f15291 = vl0Var.f15291;
        this.f15309 = vl0Var.f15309;
        this.f15310 = vl0Var.f15310;
        this.f15307 = vl0Var.f15307;
        this.f15308 = vl0Var.f15308;
        this.f15311 = vl0Var.f15311;
        this.f15312 = vl0Var.f15312;
        this.f15302 = vl0Var.f15302;
        this.f15303 = vl0Var.f15303;
        this.f15306 = vl0Var.f15306;
        this.f15304 = vl0Var.f15304;
        this.f15305 = vl0Var.f15305;
        this.f15296 = vl0Var.f15296;
    }

    @Override // i.dw
    /* renamed from: ۦۖۨ */
    public final void mo4954(r91 r91Var, boolean z) {
        dw dwVar;
        float f;
        int i2;
        super.mo4954(r91Var, z);
        dw dwVar2 = this.f4672;
        boolean z2 = dwVar2 != null && ((ew) dwVar2).f5239;
        int i3 = this.f15304;
        ArrayList arrayList = this.f15297;
        if (i3 != 0) {
            if (i3 == 1) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    ((tl0) arrayList.get(i4)).m9350(i4, z2, i4 == size + (-1));
                    i4++;
                }
            } else if (i3 != 2) {
                if (i3 == 3) {
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        ((tl0) arrayList.get(i5)).m9350(i5, z2, i5 == size2 + (-1));
                        i5++;
                    }
                }
            } else if (this.f15301 != null && this.f15300 != null && this.f15295 != null) {
                for (int i6 = 0; i6 < this.f15299; i6++) {
                    this.f15298[i6].m4963();
                }
                int[] iArr = this.f15301;
                int i7 = iArr[0];
                int i8 = iArr[1];
                float f2 = this.f15291;
                dw dwVar3 = null;
                int i9 = 0;
                while (i9 < i7) {
                    if (z2) {
                        i2 = (i7 - i9) - 1;
                        f = 1.0f - this.f15291;
                    } else {
                        f = f2;
                        i2 = i9;
                    }
                    dw dwVar4 = this.f15300[i2];
                    if (dwVar4 != null) {
                        dv dvVar = dwVar4.f4651;
                        if (dwVar4.f4695 != 8) {
                            if (i9 == 0) {
                                dwVar4.m4948(dvVar, this.f4651, this.f7111);
                                dwVar4.f4689 = this.f15294;
                                dwVar4.f4701 = f;
                            }
                            if (i9 == i7 - 1) {
                                dwVar4.m4948(dwVar4.f4650, this.f4650, this.f7115);
                            }
                            if (i9 > 0 && dwVar3 != null) {
                                dv dvVar2 = dwVar3.f4650;
                                dwVar4.m4948(dvVar, dvVar2, this.f15312);
                                dwVar3.m4948(dvVar2, dvVar, 0);
                            }
                            dwVar3 = dwVar4;
                        }
                    }
                    i9++;
                    f2 = f;
                }
                for (int i10 = 0; i10 < i8; i10++) {
                    dw dwVar5 = this.f15295[i10];
                    if (dwVar5 != null) {
                        dv dvVar3 = dwVar5.f4652;
                        if (dwVar5.f4695 != 8) {
                            if (i10 == 0) {
                                dwVar5.m4948(dvVar3, this.f4652, this.f7116);
                                dwVar5.f4690 = this.f15288;
                                dwVar5.f4696 = this.f15309;
                            }
                            if (i10 == i8 - 1) {
                                dwVar5.m4948(dwVar5.f4685, this.f4685, this.f7112);
                            }
                            if (i10 > 0 && dwVar3 != null) {
                                dv dvVar4 = dwVar3.f4685;
                                dwVar5.m4948(dvVar3, dvVar4, this.f15302);
                                dwVar3.m4948(dvVar4, dvVar3, 0);
                            }
                            dwVar3 = dwVar5;
                        }
                    }
                }
                for (int i11 = 0; i11 < i7; i11++) {
                    for (int i12 = 0; i12 < i8; i12++) {
                        int i13 = (i12 * i7) + i11;
                        if (this.f15296 == 1) {
                            i13 = (i11 * i8) + i12;
                        }
                        dw[] dwVarArr = this.f15298;
                        if (i13 < dwVarArr.length && (dwVar = dwVarArr[i13]) != null && dwVar.f4695 != 8) {
                            dw dwVar6 = this.f15300[i11];
                            dw dwVar7 = this.f15295[i12];
                            if (dwVar != dwVar6) {
                                dwVar.m4948(dwVar.f4651, dwVar6.f4651, 0);
                                dwVar.m4948(dwVar.f4650, dwVar6.f4650, 0);
                            }
                            if (dwVar != dwVar7) {
                                dwVar.m4948(dwVar.f4652, dwVar7.f4652, 0);
                                dwVar.m4948(dwVar.f4685, dwVar7.f4685, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((tl0) arrayList.get(0)).m9350(0, z2, true);
        }
        this.f7114 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0098, code lost:
    
        if (r38.f15288 == (-1)) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x00a3, code lost:
    
        r38.f15288 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x00a1, code lost:
    
        if (r38.f15288 == (-1)) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0696  */
    @Override // i.i93
    /* renamed from: ۦۘۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo6079(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        dw[] dwVarArr;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        tl0 tl0Var;
        char c;
        int i12;
        int i13;
        int i14;
        Object obj;
        dw dwVar;
        int i15;
        int i16;
        int i17;
        int i18 = this.f8571;
        cw cwVar = cw.f3901;
        cw cwVar2 = cw.f3899;
        if (i18 > 0) {
            dw dwVar2 = this.f4672;
            sg sgVar = dwVar2 != null ? ((ew) dwVar2).f5242 : null;
            if (sgVar == null) {
                this.f7107 = 0;
                this.f7106 = 0;
                this.f7114 = false;
                return;
            }
            for (int i19 = 0; i19 < this.f8571; i19++) {
                dw dwVar3 = this.f8570[i19];
                if (dwVar3 != null && !(dwVar3 instanceof ps0)) {
                    cw m4944 = dwVar3.m4944(0);
                    cw m49442 = dwVar3.m4944(1);
                    if (m4944 != cwVar || dwVar3.f4632 == 1 || m49442 != cwVar || dwVar3.f4633 == 1) {
                        if (m4944 == cwVar) {
                            m4944 = cwVar2;
                        }
                        if (m49442 == cwVar) {
                            m49442 = cwVar2;
                        }
                        rg rgVar = this.f7109;
                        rgVar.f12917 = m4944;
                        rgVar.f12916 = m49442;
                        rgVar.f12918 = dwVar3.m4940();
                        rgVar.f12911 = dwVar3.m4945();
                        ((androidx.constraintlayout.widget.b) sgVar).m2206(dwVar3, rgVar);
                        dwVar3.m4975(rgVar.f12909);
                        dwVar3.m4978(rgVar.f12910);
                        dwVar3.m4958(rgVar.f12914);
                    }
                }
            }
        }
        int i20 = this.f7111;
        int i21 = this.f7115;
        int i22 = this.f7116;
        int i23 = this.f7112;
        int[] iArr2 = new int[2];
        int i24 = (i3 - i20) - i21;
        int i25 = this.f15296;
        if (i25 == 1) {
            i24 = (i5 - i22) - i23;
        }
        int i26 = i24;
        int i27 = this.f15294;
        if (i25 == 0) {
            if (i27 == -1) {
                this.f15294 = 0;
            }
        } else if (i27 == -1) {
            this.f15294 = 0;
        }
        dw[] dwVarArr2 = this.f8570;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        while (true) {
            i6 = this.f8571;
            i7 = i20;
            if (i28 >= i6) {
                break;
            }
            if (this.f8570[i28].f4695 == 8) {
                i29++;
            }
            i28++;
            i20 = i7;
        }
        if (i29 > 0) {
            dw[] dwVarArr3 = new dw[i6 - i29];
            int i31 = 0;
            int i32 = 0;
            while (i31 < this.f8571) {
                dw dwVar4 = this.f8570[i31];
                dw[] dwVarArr4 = dwVarArr3;
                if (dwVar4.f4695 != 8) {
                    dwVarArr4[i32] = dwVar4;
                    i32++;
                }
                i31++;
                dwVarArr3 = dwVarArr4;
            }
            i6 = i32;
            dwVarArr = dwVarArr3;
        } else {
            dwVarArr = dwVarArr2;
        }
        this.f15298 = dwVarArr;
        this.f15299 = i6;
        int i33 = this.f15304;
        ArrayList arrayList = this.f15297;
        if (i33 == 0) {
            i8 = i21;
            i9 = i22;
            i10 = i23;
            iArr = iArr2;
            i11 = i7;
            int i34 = this.f15296;
            if (i6 != 0) {
                if (arrayList.size() == 0) {
                    tl0Var = new tl0(this, i34, this.f4651, this.f4652, this.f4650, this.f4685, i26);
                    arrayList.add(tl0Var);
                } else {
                    tl0 tl0Var2 = (tl0) arrayList.get(0);
                    tl0Var2.f14168 = 0;
                    tl0Var2.f14166 = null;
                    tl0Var2.f14156 = 0;
                    tl0Var2.f14153 = 0;
                    tl0Var2.f14154 = 0;
                    tl0Var2.f14158 = 0;
                    tl0Var2.f14157 = 0;
                    tl0Var2.m9348(i34, this.f4651, this.f4652, this.f4650, this.f4685, this.f7111, this.f7116, this.f7115, this.f7112, i26);
                    tl0Var = tl0Var2;
                }
                for (int i35 = 0; i35 < i6; i35++) {
                    tl0Var.m9351(dwVarArr[i35]);
                }
                i30 = 0;
                iArr[0] = tl0Var.m9349();
                c = 1;
                iArr[1] = tl0Var.m9352();
                int i36 = iArr[i30] + i11 + i8;
                int i37 = iArr[c] + i9 + i10;
                if (i2 != 1073741824) {
                }
                if (i4 != 1073741824) {
                }
                this.f7107 = i36;
                this.f7106 = i37;
                m4975(i36);
                m4978(i37);
                this.f7114 = this.f8571 <= 0 ? c : i30;
            }
            c = 1;
            int i362 = iArr[i30] + i11 + i8;
            int i372 = iArr[c] + i9 + i10;
            if (i2 != 1073741824) {
            }
            if (i4 != 1073741824) {
            }
            this.f7107 = i362;
            this.f7106 = i372;
            m4975(i362);
            m4978(i372);
            this.f7114 = this.f8571 <= 0 ? c : i30;
        }
        dv dvVar = this.f4652;
        dv dvVar2 = this.f4651;
        dv dvVar3 = this.f4650;
        dv dvVar4 = this.f4685;
        if (i33 == 1) {
            i8 = i21;
            i9 = i22;
            i10 = i23;
            iArr = iArr2;
            i11 = i7;
            int i38 = this.f15296;
            if (i6 != 0) {
                arrayList.clear();
                tl0 tl0Var3 = new tl0(this, i38, this.f4651, this.f4652, this.f4650, this.f4685, i26);
                arrayList.add(tl0Var3);
                int i39 = 0;
                int i40 = 0;
                int i41 = 0;
                if (i38 == 0) {
                    while (i41 < i6) {
                        dw dwVar5 = dwVarArr[i41];
                        int m9719 = m9719(dwVar5, i26);
                        if (dwVar5.f4674[0] == cwVar) {
                            i39++;
                        }
                        int i42 = i39;
                        boolean z = (i40 == i26 || (this.f15312 + i40) + m9719 > i26) && tl0Var3.f14166 != null;
                        if (!z && i41 > 0 && (i13 = this.f15305) > 0 && i41 % i13 == 0) {
                            z = true;
                        }
                        if (z) {
                            tl0Var3 = new tl0(this, i38, this.f4651, this.f4652, this.f4650, this.f4685, i26);
                            tl0Var3.f14154 = i41;
                            arrayList.add(tl0Var3);
                        } else if (i41 > 0) {
                            i40 = this.f15312 + m9719 + i40;
                            tl0Var3.m9351(dwVar5);
                            i41++;
                            i39 = i42;
                        }
                        i40 = m9719;
                        tl0Var3.m9351(dwVar5);
                        i41++;
                        i39 = i42;
                    }
                } else {
                    while (i41 < i6) {
                        dw dwVar6 = dwVarArr[i41];
                        int m9718 = m9718(dwVar6, i26);
                        if (dwVar6.f4674[1] == cwVar) {
                            i39++;
                        }
                        int i43 = i39;
                        boolean z2 = (i40 == i26 || (this.f15302 + i40) + m9718 > i26) && tl0Var3.f14166 != null;
                        if (!z2 && i41 > 0 && (i12 = this.f15305) > 0 && i41 % i12 == 0) {
                            z2 = true;
                        }
                        if (z2) {
                            tl0Var3 = new tl0(this, i38, this.f4651, this.f4652, this.f4650, this.f4685, i26);
                            tl0Var3.f14154 = i41;
                            arrayList.add(tl0Var3);
                        } else if (i41 > 0) {
                            i40 = this.f15302 + m9718 + i40;
                            tl0Var3.m9351(dwVar6);
                            i41++;
                            i39 = i43;
                        }
                        i40 = m9718;
                        tl0Var3.m9351(dwVar6);
                        i41++;
                        i39 = i43;
                    }
                }
                int size = arrayList.size();
                int i44 = this.f7111;
                int i45 = this.f7116;
                int i46 = this.f7115;
                int i47 = this.f7112;
                cw[] cwVarArr = this.f4674;
                boolean z3 = cwVarArr[0] == cwVar2 || cwVarArr[1] == cwVar2;
                if (i39 > 0 && z3) {
                    for (int i48 = 0; i48 < size; i48++) {
                        tl0 tl0Var4 = (tl0) arrayList.get(i48);
                        tl0Var4.m9347(i26 - (i38 == 0 ? tl0Var4.m9349() : tl0Var4.m9352()));
                    }
                }
                int i49 = i44;
                int i50 = i45;
                int i51 = i46;
                int i52 = i47;
                dv dvVar5 = dvVar;
                dv dvVar6 = dvVar2;
                int i53 = 0;
                int i54 = 0;
                dv dvVar7 = dvVar3;
                dv dvVar8 = dvVar4;
                for (int i55 = 0; i55 < size; i55++) {
                    tl0 tl0Var5 = (tl0) arrayList.get(i55);
                    int i56 = size - 1;
                    if (i38 == 0) {
                        if (i55 < i56) {
                            dvVar8 = ((tl0) arrayList.get(i55 + 1)).f14166.f4652;
                            i52 = 0;
                        } else {
                            i52 = this.f7112;
                            dvVar8 = dvVar4;
                        }
                        dv dvVar9 = tl0Var5.f14166.f4685;
                        tl0Var5.m9348(i38, dvVar6, dvVar5, dvVar7, dvVar8, i49, i50, i51, i52, i26);
                        i53 = Math.max(i53, tl0Var5.m9349());
                        int m9352 = tl0Var5.m9352() + i54;
                        if (i55 > 0) {
                            m9352 += this.f15302;
                        }
                        i54 = m9352;
                        dvVar5 = dvVar9;
                        i50 = 0;
                    } else {
                        if (i55 < i56) {
                            dvVar7 = ((tl0) arrayList.get(i55 + 1)).f14166.f4651;
                            i51 = 0;
                        } else {
                            i51 = this.f7115;
                            dvVar7 = dvVar3;
                        }
                        dv dvVar10 = tl0Var5.f14166.f4650;
                        tl0Var5.m9348(i38, dvVar6, dvVar5, dvVar7, dvVar8, i49, i50, i51, i52, i26);
                        int m9349 = tl0Var5.m9349() + i53;
                        int max = Math.max(i54, tl0Var5.m9352());
                        if (i55 > 0) {
                            m9349 += this.f15312;
                        }
                        i54 = max;
                        i53 = m9349;
                        dvVar6 = dvVar10;
                        i49 = 0;
                    }
                }
                iArr[0] = i53;
                iArr[1] = i54;
            }
        } else {
            if (i33 == 2) {
                i8 = i21;
                i9 = i22;
                i10 = i23;
                iArr = iArr2;
                i11 = i7;
                int i57 = this.f15296;
                int i58 = this.f15305;
                if (i57 == 0) {
                    if (i58 <= 0) {
                        int i59 = 0;
                        int i60 = 0;
                        for (int i61 = 0; i61 < i6; i61++) {
                            if (i61 > 0) {
                                i59 += this.f15312;
                            }
                            dw dwVar7 = dwVarArr[i61];
                            if (dwVar7 != null) {
                                int m97192 = m9719(dwVar7, i26) + i59;
                                if (m97192 > i26) {
                                    break;
                                }
                                i60++;
                                i59 = m97192;
                            }
                        }
                        i58 = i60;
                    }
                    i14 = i58;
                    i58 = 0;
                } else {
                    if (i58 <= 0) {
                        int i62 = 0;
                        int i63 = 0;
                        for (int i64 = 0; i64 < i6; i64++) {
                            if (i64 > 0) {
                                i62 += this.f15302;
                            }
                            dw dwVar8 = dwVarArr[i64];
                            if (dwVar8 != null) {
                                int m97182 = m9718(dwVar8, i26) + i62;
                                if (m97182 > i26) {
                                    break;
                                }
                                i63++;
                                i62 = m97182;
                            }
                        }
                        i58 = i63;
                    }
                    i14 = 0;
                }
                if (this.f15301 == null) {
                    this.f15301 = new int[2];
                }
                boolean z4 = (i58 == 0 && i57 == 1) || (i14 == 0 && i57 == 0);
                while (!z4) {
                    if (i57 == 0) {
                        i58 = (int) Math.ceil(i6 / i14);
                    } else {
                        i14 = (int) Math.ceil(i6 / i58);
                    }
                    dw[] dwVarArr5 = this.f15300;
                    if (dwVarArr5 == null || dwVarArr5.length < i14) {
                        obj = null;
                        this.f15300 = new dw[i14];
                    } else {
                        obj = null;
                        Arrays.fill(dwVarArr5, (Object) null);
                    }
                    dw[] dwVarArr6 = this.f15295;
                    if (dwVarArr6 == null || dwVarArr6.length < i58) {
                        this.f15295 = new dw[i58];
                    } else {
                        Arrays.fill(dwVarArr6, obj);
                    }
                    for (int i65 = 0; i65 < i14; i65++) {
                        for (int i66 = 0; i66 < i58; i66++) {
                            int i67 = (i66 * i14) + i65;
                            if (i57 == 1) {
                                i67 = (i65 * i58) + i66;
                            }
                            if (i67 < dwVarArr.length && (dwVar = dwVarArr[i67]) != null) {
                                int m97193 = m9719(dwVar, i26);
                                dw dwVar9 = this.f15300[i65];
                                if (dwVar9 == null || dwVar9.m4940() < m97193) {
                                    this.f15300[i65] = dwVar;
                                }
                                int m97183 = m9718(dwVar, i26);
                                dw dwVar10 = this.f15295[i66];
                                if (dwVar10 == null || dwVar10.m4945() < m97183) {
                                    this.f15295[i66] = dwVar;
                                }
                            }
                        }
                    }
                    int i68 = 0;
                    for (int i69 = 0; i69 < i14; i69++) {
                        dw dwVar11 = this.f15300[i69];
                        if (dwVar11 != null) {
                            if (i69 > 0) {
                                i68 += this.f15312;
                            }
                            i68 = m9719(dwVar11, i26) + i68;
                        }
                    }
                    int i70 = 0;
                    for (int i71 = 0; i71 < i58; i71++) {
                        dw dwVar12 = this.f15295[i71];
                        if (dwVar12 != null) {
                            if (i71 > 0) {
                                i70 += this.f15302;
                            }
                            i70 = m9718(dwVar12, i26) + i70;
                        }
                    }
                    iArr[0] = i68;
                    iArr[1] = i70;
                    if (i57 == 0) {
                        if (i68 > i26 && i14 > 1) {
                            i14--;
                        }
                        z4 = true;
                    } else {
                        if (i70 > i26 && i58 > 1) {
                            i58--;
                        }
                        z4 = true;
                    }
                }
                int[] iArr3 = this.f15301;
                iArr3[0] = i14;
                iArr3[1] = i58;
                c = 1;
                int i3622 = iArr[i30] + i11 + i8;
                int i3722 = iArr[c] + i9 + i10;
                if (i2 != 1073741824) {
                    i3622 = i3;
                } else if (i2 == Integer.MIN_VALUE) {
                    i3622 = Math.min(i3622, i3);
                } else if (i2 != 0) {
                    i3622 = i30;
                }
                if (i4 != 1073741824) {
                    i3722 = i5;
                } else if (i4 == Integer.MIN_VALUE) {
                    i3722 = Math.min(i3722, i5);
                } else if (i4 != 0) {
                    i3722 = i30;
                }
                this.f7107 = i3622;
                this.f7106 = i3722;
                m4975(i3622);
                m4978(i3722);
                this.f7114 = this.f8571 <= 0 ? c : i30;
            }
            if (i33 == 3) {
                int i72 = this.f15296;
                if (i6 != 0) {
                    arrayList.clear();
                    iArr = iArr2;
                    i10 = i23;
                    i11 = i7;
                    i8 = i21;
                    i9 = i22;
                    tl0 tl0Var6 = new tl0(this, i72, this.f4651, this.f4652, this.f4650, this.f4685, i26);
                    arrayList.add(tl0Var6);
                    int i73 = 0;
                    int i74 = 0;
                    int i75 = 0;
                    if (i72 == 0) {
                        int i76 = 0;
                        while (i73 < i6) {
                            i74++;
                            dw dwVar13 = dwVarArr[i73];
                            int m97194 = m9719(dwVar13, i26);
                            int i77 = i72;
                            if (dwVar13.f4674[0] == cwVar) {
                                i75++;
                            }
                            int i78 = i75;
                            boolean z5 = (i76 == i26 || (this.f15312 + i76) + m97194 > i26) && tl0Var6.f14166 != null;
                            if (!z5 && i73 > 0 && (i17 = this.f15305) > 0 && i74 > i17) {
                                z5 = true;
                            }
                            if (z5) {
                                i16 = i73;
                                i72 = i77;
                                tl0Var6 = new tl0(this, i72, this.f4651, this.f4652, this.f4650, this.f4685, i26);
                                tl0Var6.f14154 = i16;
                                arrayList.add(tl0Var6);
                                i76 = m97194;
                                i74 = 1;
                            } else {
                                i16 = i73;
                                i72 = i77;
                                i76 = i16 > 0 ? this.f15312 + m97194 + i76 : m97194;
                            }
                            tl0Var6.m9351(dwVar13);
                            i73 = i16 + 1;
                            i75 = i78;
                        }
                    } else {
                        int i79 = 0;
                        while (i79 < i6) {
                            i74++;
                            dw dwVar14 = dwVarArr[i79];
                            int m97184 = m9718(dwVar14, i26);
                            if (dwVar14.f4674[1] == cwVar) {
                                i73++;
                            }
                            int i80 = i73;
                            boolean z6 = (i75 == i26 || (this.f15302 + i75) + m97184 > i26) && tl0Var6.f14166 != null;
                            if (!z6 && i79 > 0 && (i15 = this.f15305) > 0 && i74 > i15) {
                                z6 = true;
                            }
                            if (z6) {
                                tl0Var6 = new tl0(this, i72, this.f4651, this.f4652, this.f4650, this.f4685, i26);
                                tl0Var6.f14154 = i79;
                                arrayList.add(tl0Var6);
                                i75 = m97184;
                                i74 = 1;
                            } else {
                                i75 = i79 > 0 ? this.f15302 + m97184 + i75 : m97184;
                            }
                            tl0Var6.m9351(dwVar14);
                            i79++;
                            i73 = i80;
                        }
                        i75 = i73;
                    }
                    int size2 = arrayList.size();
                    int i81 = this.f7111;
                    int i82 = this.f7116;
                    int i83 = this.f7115;
                    int i84 = this.f7112;
                    cw[] cwVarArr2 = this.f4674;
                    boolean z7 = cwVarArr2[0] == cwVar2 || cwVarArr2[1] == cwVar2;
                    if (i75 > 0 && z7) {
                        for (int i85 = 0; i85 < size2; i85++) {
                            tl0 tl0Var7 = (tl0) arrayList.get(i85);
                            tl0Var7.m9347(i26 - (i72 == 0 ? tl0Var7.m9349() : tl0Var7.m9352()));
                        }
                    }
                    int i86 = i81;
                    int i87 = i82;
                    int i88 = i83;
                    int i89 = i84;
                    dv dvVar11 = dvVar;
                    dv dvVar12 = dvVar2;
                    int i90 = 0;
                    int i91 = 0;
                    dv dvVar13 = dvVar3;
                    dv dvVar14 = dvVar4;
                    for (int i92 = 0; i92 < size2; i92++) {
                        tl0 tl0Var8 = (tl0) arrayList.get(i92);
                        int i93 = size2 - 1;
                        if (i72 == 0) {
                            if (i92 < i93) {
                                dvVar14 = ((tl0) arrayList.get(i92 + 1)).f14166.f4652;
                                i89 = 0;
                            } else {
                                i89 = this.f7112;
                                dvVar14 = dvVar4;
                            }
                            dv dvVar15 = tl0Var8.f14166.f4685;
                            tl0Var8.m9348(i72, dvVar12, dvVar11, dvVar13, dvVar14, i86, i87, i88, i89, i26);
                            i90 = Math.max(i90, tl0Var8.m9349());
                            int m93522 = tl0Var8.m9352() + i91;
                            if (i92 > 0) {
                                m93522 += this.f15302;
                            }
                            i91 = m93522;
                            dvVar11 = dvVar15;
                            i87 = 0;
                        } else {
                            if (i92 < i93) {
                                dvVar13 = ((tl0) arrayList.get(i92 + 1)).f14166.f4651;
                                i88 = 0;
                            } else {
                                i88 = this.f7115;
                                dvVar13 = dvVar3;
                            }
                            dv dvVar16 = tl0Var8.f14166.f4650;
                            tl0Var8.m9348(i72, dvVar12, dvVar11, dvVar13, dvVar14, i86, i87, i88, i89, i26);
                            int m93492 = tl0Var8.m9349() + i90;
                            int max2 = Math.max(i91, tl0Var8.m9352());
                            if (i92 > 0) {
                                m93492 += this.f15312;
                            }
                            i91 = max2;
                            i90 = m93492;
                            dvVar12 = dvVar16;
                            i86 = 0;
                        }
                    }
                    iArr[0] = i90;
                    iArr[1] = i91;
                }
            }
            i8 = i21;
            i9 = i22;
            i10 = i23;
            iArr = iArr2;
            i11 = i7;
        }
        c = 1;
        int i36222 = iArr[i30] + i11 + i8;
        int i37222 = iArr[c] + i9 + i10;
        if (i2 != 1073741824) {
        }
        if (i4 != 1073741824) {
        }
        this.f7107 = i36222;
        this.f7106 = i37222;
        m4975(i36222);
        m4978(i37222);
        this.f7114 = this.f8571 <= 0 ? c : i30;
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final int m9718(dw dwVar, int i2) {
        dw dwVar2;
        if (dwVar == null) {
            return 0;
        }
        if (dwVar.f4674[1] == cw.f3901) {
            int i3 = dwVar.f4633;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (dwVar.f4665 * i2);
                if (i4 != dwVar.m4945()) {
                    dwVar.f4645 = true;
                    m6080(dwVar, dwVar.f4674[0], dwVar.m4940(), cw.f3898, i4);
                }
                return i4;
            }
            dwVar2 = dwVar;
            if (i3 != 1 && i3 == 3) {
                return (int) ((dwVar2.m4940() * dwVar2.f4677) + 0.5f);
            }
        } else {
            dwVar2 = dwVar;
        }
        return dwVar2.m4945();
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final int m9719(dw dwVar, int i2) {
        dw dwVar2;
        if (dwVar == null) {
            return 0;
        }
        if (dwVar.f4674[0] == cw.f3901) {
            int i3 = dwVar.f4632;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (dwVar.f4659 * i2);
                if (i4 != dwVar.m4940()) {
                    dwVar.f4645 = true;
                    m6080(dwVar, cw.f3898, i4, dwVar.f4674[1], dwVar.m4945());
                }
                return i4;
            }
            dwVar2 = dwVar;
            if (i3 != 1 && i3 == 3) {
                return (int) ((dwVar2.m4945() * dwVar2.f4677) + 0.5f);
            }
        } else {
            dwVar2 = dwVar;
        }
        return dwVar2.m4940();
    }
}
