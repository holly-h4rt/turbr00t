package i;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class no extends xa3 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final ArrayList f10326;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f10327;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        r5.add(r0);
        r6 = r6.m4942(r4.f16163);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        if (r6 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        r0 = r4.f16163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (r0 != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (r0 != 1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        r0 = r6.f4640;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        r6 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        if (r6.hasNext() == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004e, code lost:
    
        r0 = (i.xa3) r6.next();
        r2 = r4.f16163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        if (r2 != 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r2 != 1) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r0.f16169.f4649 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0058, code lost:
    
        r0.f16169.f4647 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0066, code lost:
    
        if (r4.f16163 != 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0070, code lost:
    
        if (((i.ew) r4.f16169.f4672).f5239 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0076, code lost:
    
        if (r5.size() <= 1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0078, code lost:
    
        r4.f16169 = ((i.xa3) i.vs1.m9742(1, r5)).f16169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0082, code lost:
    
        r5 = r4.f16163;
        r6 = r4.f16169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0086, code lost:
    
        if (r5 != 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0088, code lost:
    
        r5 = r6.f4689;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008d, code lost:
    
        r4.f10327 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x008b, code lost:
    
        r5 = r6.f4690;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x002d, code lost:
    
        r0 = r6.f4640;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x002d, code lost:
    
        r0 = r6.f4642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (r0 == 1) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0042, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003d -> B:7:0x0042). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public no(dw dwVar, int i2) {
        super(dwVar);
        ArrayList arrayList = new ArrayList();
        this.f10326 = arrayList;
        this.f16163 = i2;
        dw dwVar2 = this.f16169;
        dw m4943 = dwVar2.m4943(i2);
        dw dwVar3 = dwVar2;
        while (m4943 != null) {
            dw dwVar4 = m4943;
            m4943 = m4943.m4943(this.f16163);
            dwVar3 = dwVar4;
        }
        this.f16169 = dwVar3;
        int i3 = this.f16163;
        if (i3 != 0) {
        }
        Object obj = dwVar3.f4642;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f16163 == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.f10326.iterator();
        while (it.hasNext()) {
            xa3 xa3Var = (xa3) it.next();
            sb.append("<");
            sb.append(xa3Var);
            sb.append("> ");
        }
        return sb.toString();
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final dw m7556() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f10326;
            if (i2 >= arrayList.size()) {
                return null;
            }
            dw dwVar = ((xa3) arrayList.get(i2)).f16169;
            if (dwVar.f4695 != 8) {
                return dwVar;
            }
            i2++;
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final dw m7557() {
        ArrayList arrayList = this.f10326;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            dw dwVar = ((xa3) arrayList.get(size)).f16169;
            if (dwVar.f4695 != 8) {
                return dwVar;
            }
        }
        return null;
    }

    @Override // i.xa3
    /* renamed from: ۦۖۚ */
    public final boolean mo3662() {
        ArrayList arrayList = this.f10326;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((xa3) arrayList.get(i2)).mo3662()) {
                return false;
            }
        }
        return true;
    }

    @Override // i.xa3
    /* renamed from: ۦۖ۠ */
    public final void mo3663() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f10326;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((xa3) arrayList.get(i2)).mo3663();
            i2++;
        }
    }

    @Override // i.xa3
    /* renamed from: ۦۖۡ */
    public final void mo3664() {
        this.f16171 = null;
        Iterator it = this.f10326.iterator();
        while (it.hasNext()) {
            ((xa3) it.next()).mo3664();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r1 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009e, code lost:
    
        i.xa3.m9910(r5, r1, -r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
    
        if (r1 != null) goto L29;
     */
    @Override // i.xa3
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3665() {
        d30 m9908;
        int m4926;
        ArrayList arrayList = this.f10326;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((xa3) it.next()).mo3665();
        }
        int size = arrayList.size();
        if (size >= 1) {
            dw dwVar = ((xa3) arrayList.get(0)).f16169;
            dw dwVar2 = ((xa3) arrayList.get(size - 1)).f16169;
            int i2 = this.f16163;
            d30 d30Var = this.f16165;
            d30 d30Var2 = this.f16168;
            if (i2 == 0) {
                dv dvVar = dwVar.f4651;
                dv dvVar2 = dwVar2.f4650;
                d30 m99082 = xa3.m9908(dvVar, 0);
                int m49262 = dvVar.m4926();
                dw m7556 = m7556();
                if (m7556 != null) {
                    m49262 = m7556.f4651.m4926();
                }
                if (m99082 != null) {
                    xa3.m9910(d30Var2, m99082, m49262);
                }
                m9908 = xa3.m9908(dvVar2, 0);
                m4926 = dvVar2.m4926();
                dw m7557 = m7557();
                if (m7557 != null) {
                    m4926 = m7557.f4650.m4926();
                }
            } else {
                dv dvVar3 = dwVar.f4652;
                dv dvVar4 = dwVar2.f4685;
                d30 m99083 = xa3.m9908(dvVar3, 1);
                int m49263 = dvVar3.m4926();
                dw m75562 = m7556();
                if (m75562 != null) {
                    m49263 = m75562.f4652.m4926();
                }
                if (m99083 != null) {
                    xa3.m9910(d30Var2, m99083, m49263);
                }
                m9908 = xa3.m9908(dvVar4, 1);
                m4926 = dvVar4.m4926();
                dw m75572 = m7557();
                if (m75572 != null) {
                    m4926 = m75572.f4685.m4926();
                }
            }
            d30Var2.f4038 = this;
            d30Var.f4038 = this;
        }
    }

    @Override // i.xa3
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final long mo7558() {
        ArrayList arrayList = this.f10326;
        int size = arrayList.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            j = r4.f16165.f4031 + ((xa3) arrayList.get(i2)).mo7558() + j + r4.f16168.f4031;
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00da  */
    @Override // i.x20
    /* renamed from: ۦۖ۫ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3666(x20 x20Var) {
        int i2;
        int i3;
        cw cwVar;
        boolean z;
        float f;
        int i4;
        int i5;
        int i6;
        int i7;
        float f2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        int i15;
        int i16;
        d30 d30Var = this.f16168;
        if (d30Var.f4034) {
            d30 d30Var2 = this.f16165;
            if (d30Var2.f4034) {
                dw dwVar = this.f16169.f4672;
                boolean z3 = dwVar instanceof ew ? ((ew) dwVar).f5239 : false;
                int i17 = d30Var2.f4035 - d30Var.f4035;
                ArrayList arrayList = this.f10326;
                int size = arrayList.size();
                int i18 = 0;
                while (true) {
                    i2 = -1;
                    i3 = 8;
                    if (i18 >= size) {
                        i18 = -1;
                        break;
                    } else if (((xa3) arrayList.get(i18)).f16169.f4695 != 8) {
                        break;
                    } else {
                        i18++;
                    }
                }
                int i19 = size - 1;
                int i20 = i19;
                while (true) {
                    if (i20 < 0) {
                        break;
                    }
                    if (((xa3) arrayList.get(i20)).f16169.f4695 != 8) {
                        i2 = i20;
                        break;
                    }
                    i20--;
                }
                int i21 = 0;
                while (true) {
                    cwVar = cw.f3901;
                    if (i21 >= 2) {
                        z = z3;
                        f = 0.0f;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        break;
                    }
                    f = 0.0f;
                    int i22 = 0;
                    i6 = 0;
                    i13 = 0;
                    i14 = 0;
                    while (i22 < size) {
                        xa3 xa3Var = (xa3) arrayList.get(i22);
                        boolean z4 = z3;
                        dw dwVar2 = xa3Var.f16169;
                        int i23 = i21;
                        if (dwVar2.f4695 != i3) {
                            i14++;
                            if (i22 > 0 && i22 >= i18) {
                                i6 += xa3Var.f16168.f4031;
                            }
                            e70 e70Var = xa3Var.f16162;
                            int i24 = e70Var.f4035;
                            boolean z5 = xa3Var.f16164 != cwVar;
                            if (z5) {
                                int i25 = this.f16163;
                                z2 = z5;
                                if (i25 == 0 && !dwVar2.f4642.f16162.f4034) {
                                    return;
                                }
                                if (i25 == 1 && !dwVar2.f4640.f16162.f4034) {
                                    return;
                                } else {
                                    i15 = i6;
                                }
                            } else {
                                z2 = z5;
                                i15 = i6;
                                if (xa3Var.f16170 == 1 && i23 == 0) {
                                    i16 = e70Var.f4898;
                                    i13++;
                                } else if (e70Var.f4034) {
                                    i16 = i24;
                                }
                                z2 = true;
                                if (z2) {
                                    i13++;
                                    float f3 = dwVar2.f4693[this.f16163];
                                    if (f3 >= 0.0f) {
                                        f += f3;
                                    }
                                    i6 = i15;
                                } else {
                                    i6 = i15 + i16;
                                }
                                if (i22 < i19 && i22 < i2) {
                                    i6 += -xa3Var.f16165.f4031;
                                }
                            }
                            i16 = i24;
                            if (z2) {
                            }
                            if (i22 < i19) {
                                i6 += -xa3Var.f16165.f4031;
                            }
                        }
                        i22++;
                        z3 = z4;
                        i21 = i23;
                        i3 = 8;
                    }
                    z = z3;
                    int i26 = i21;
                    if (i6 < i17 || i13 == 0) {
                        break;
                    }
                    i21 = i26 + 1;
                    z3 = z;
                    i3 = 8;
                }
                i4 = i13;
                i5 = i14;
                int i27 = d30Var.f4035;
                if (z) {
                    i27 = d30Var2.f4035;
                }
                float f4 = 0.5f;
                if (i6 > i17) {
                    int i28 = (int) (((i6 - i17) / 2.0f) + 0.5f);
                    i27 = z ? i27 + i28 : i27 - i28;
                }
                if (i4 > 0) {
                    float f5 = i17 - i6;
                    int i29 = (int) ((f5 / i4) + 0.5f);
                    int i30 = 0;
                    int i31 = 0;
                    while (i30 < size) {
                        float f6 = f4;
                        xa3 xa3Var2 = (xa3) arrayList.get(i30);
                        int i32 = i27;
                        dw dwVar3 = xa3Var2.f16169;
                        int i33 = i4;
                        e70 e70Var2 = xa3Var2.f16162;
                        float f7 = f5;
                        int i34 = i29;
                        if (dwVar3.f4695 == 8 || xa3Var2.f16164 != cwVar || e70Var2.f4034) {
                            i10 = i6;
                        } else {
                            int i35 = f > 0.0f ? (int) (((dwVar3.f4693[this.f16163] * f7) / f) + f6) : i34;
                            if (this.f16163 == 0) {
                                i11 = dwVar3.f4661;
                                i12 = dwVar3.f4667;
                            } else {
                                i11 = dwVar3.f4664;
                                i12 = dwVar3.f4660;
                            }
                            i10 = i6;
                            int max = Math.max(i12, xa3Var2.f16170 == 1 ? Math.min(i35, e70Var2.f4898) : i35);
                            if (i11 > 0) {
                                max = Math.min(i11, max);
                            }
                            if (max != i35) {
                                i31++;
                                i35 = max;
                            }
                            e70Var2.mo4196(i35);
                        }
                        i30++;
                        i27 = i32;
                        f4 = f6;
                        i4 = i33;
                        f5 = f7;
                        i29 = i34;
                        i6 = i10;
                    }
                    i7 = i27;
                    f2 = f4;
                    int i36 = i4;
                    int i37 = i6;
                    if (i31 > 0) {
                        i4 = i36 - i31;
                        i6 = 0;
                        for (int i38 = 0; i38 < size; i38++) {
                            xa3 xa3Var3 = (xa3) arrayList.get(i38);
                            if (xa3Var3.f16169.f4695 != 8) {
                                if (i38 > 0 && i38 >= i18) {
                                    i6 += xa3Var3.f16168.f4031;
                                }
                                i6 += xa3Var3.f16162.f4035;
                                if (i38 < i19 && i38 < i2) {
                                    i6 += -xa3Var3.f16165.f4031;
                                }
                            }
                        }
                    } else {
                        i4 = i36;
                        i6 = i37;
                    }
                    i9 = 2;
                    if (this.f10327 == 2 && i31 == 0) {
                        i8 = 0;
                        this.f10327 = 0;
                    } else {
                        i8 = 0;
                    }
                } else {
                    i7 = i27;
                    f2 = 0.5f;
                    i8 = 0;
                    i9 = 2;
                }
                if (i6 > i17) {
                    this.f10327 = i9;
                }
                if (i5 > 0 && i4 == 0 && i18 == i2) {
                    this.f10327 = i9;
                }
                int i39 = this.f10327;
                if (i39 == 1) {
                    int i40 = i5 > 1 ? (i17 - i6) / (i5 - 1) : i5 == 1 ? (i17 - i6) / 2 : i8;
                    if (i4 > 0) {
                        i40 = i8;
                    }
                    int i41 = i7;
                    for (int i42 = i8; i42 < size; i42++) {
                        xa3 xa3Var4 = (xa3) arrayList.get(z ? size - (i42 + 1) : i42);
                        dw dwVar4 = xa3Var4.f16169;
                        d30 d30Var3 = xa3Var4.f16165;
                        d30 d30Var4 = xa3Var4.f16168;
                        if (dwVar4.f4695 == 8) {
                            d30Var4.mo4196(i41);
                            d30Var3.mo4196(i41);
                        } else {
                            if (i42 > 0) {
                                i41 = z ? i41 - i40 : i41 + i40;
                            }
                            if (i42 > 0 && i42 >= i18) {
                                int i43 = d30Var4.f4031;
                                i41 = z ? i41 - i43 : i41 + i43;
                            }
                            if (z) {
                                d30Var3.mo4196(i41);
                            } else {
                                d30Var4.mo4196(i41);
                            }
                            e70 e70Var3 = xa3Var4.f16162;
                            int i44 = e70Var3.f4035;
                            if (xa3Var4.f16164 == cwVar && xa3Var4.f16170 == 1) {
                                i44 = e70Var3.f4898;
                            }
                            if (z) {
                                i41 -= i44;
                                d30Var4.mo4196(i41);
                            } else {
                                i41 += i44;
                                d30Var3.mo4196(i41);
                            }
                            xa3Var4.f16167 = true;
                            if (i42 < i19 && i42 < i2) {
                                int i45 = -d30Var3.f4031;
                                i41 = z ? i41 - i45 : i41 + i45;
                            }
                        }
                    }
                    return;
                }
                if (i39 == 0) {
                    int i46 = (i17 - i6) / (i5 + 1);
                    if (i4 > 0) {
                        i46 = i8;
                    }
                    int i47 = i7;
                    for (int i48 = i8; i48 < size; i48++) {
                        xa3 xa3Var5 = (xa3) arrayList.get(z ? size - (i48 + 1) : i48);
                        dw dwVar5 = xa3Var5.f16169;
                        d30 d30Var5 = xa3Var5.f16165;
                        d30 d30Var6 = xa3Var5.f16168;
                        if (dwVar5.f4695 == 8) {
                            d30Var6.mo4196(i47);
                            d30Var5.mo4196(i47);
                        } else {
                            int i49 = z ? i47 - i46 : i47 + i46;
                            if (i48 > 0 && i48 >= i18) {
                                int i50 = d30Var6.f4031;
                                i49 = z ? i49 - i50 : i49 + i50;
                            }
                            if (z) {
                                d30Var5.mo4196(i49);
                            } else {
                                d30Var6.mo4196(i49);
                            }
                            e70 e70Var4 = xa3Var5.f16162;
                            int i51 = e70Var4.f4035;
                            if (xa3Var5.f16164 == cwVar && xa3Var5.f16170 == 1) {
                                i51 = Math.min(i51, e70Var4.f4898);
                            }
                            if (z) {
                                i47 = i49 - i51;
                                d30Var6.mo4196(i47);
                            } else {
                                i47 = i49 + i51;
                                d30Var5.mo4196(i47);
                            }
                            if (i48 < i19 && i48 < i2) {
                                int i52 = -d30Var5.f4031;
                                i47 = z ? i47 - i52 : i47 + i52;
                            }
                        }
                    }
                    return;
                }
                if (i39 == 2) {
                    int i53 = this.f16163;
                    dw dwVar6 = this.f16169;
                    float f8 = i53 == 0 ? dwVar6.f4701 : dwVar6.f4696;
                    if (z) {
                        f8 = 1.0f - f8;
                    }
                    int i54 = (int) (((i17 - i6) * f8) + f2);
                    if (i54 < 0 || i4 > 0) {
                        i54 = i8;
                    }
                    int i55 = z ? i7 - i54 : i7 + i54;
                    for (int i56 = i8; i56 < size; i56++) {
                        xa3 xa3Var6 = (xa3) arrayList.get(z ? size - (i56 + 1) : i56);
                        dw dwVar7 = xa3Var6.f16169;
                        d30 d30Var7 = xa3Var6.f16165;
                        d30 d30Var8 = xa3Var6.f16168;
                        if (dwVar7.f4695 == 8) {
                            d30Var8.mo4196(i55);
                            d30Var7.mo4196(i55);
                        } else {
                            if (i56 > 0 && i56 >= i18) {
                                int i57 = d30Var8.f4031;
                                i55 = z ? i55 - i57 : i55 + i57;
                            }
                            if (z) {
                                d30Var7.mo4196(i55);
                            } else {
                                d30Var8.mo4196(i55);
                            }
                            e70 e70Var5 = xa3Var6.f16162;
                            int i58 = e70Var5.f4035;
                            if (xa3Var6.f16164 == cwVar && xa3Var6.f16170 == 1) {
                                i58 = e70Var5.f4898;
                            }
                            if (z) {
                                i55 -= i58;
                                d30Var8.mo4196(i55);
                            } else {
                                i55 += i58;
                                d30Var7.mo4196(i55);
                            }
                            if (i56 < i19 && i56 < i2) {
                                int i59 = -d30Var7.f4031;
                                i55 = z ? i55 - i59 : i55 + i59;
                            }
                        }
                    }
                }
            }
        }
    }
}
