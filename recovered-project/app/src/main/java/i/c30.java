package i;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c30 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Object f3540;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Serializable f3541;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Object f3542;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public Object f3543;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public Serializable f3544;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public Object f3545;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f3546;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3547 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f3548;

    public /* synthetic */ c30() {
    }

    public /* synthetic */ c30(boolean z, boolean z2, zu1 zu1Var, Long l, Long l2, Long l3, Long l4) {
        this(z, z2, zu1Var, l, l2, l3, l4, yf0.f16742);
    }

    public c30(boolean z, boolean z2, zu1 zu1Var, Long l, Long l2, Long l3, Long l4, Map map) {
        map.getClass();
        this.f3546 = z;
        this.f3548 = z2;
        this.f3542 = zu1Var;
        this.f3540 = l;
        this.f3541 = l2;
        this.f3544 = l3;
        this.f3545 = l4;
        this.f3543 = kh1.m6544(map);
    }

    public String toString() {
        if (this.f3547 != 1) {
            return super.toString();
        }
        Map map = (Map) this.f3543;
        Long l = (Long) this.f3545;
        Long l2 = (Long) this.f3544;
        Long l3 = (Long) this.f3541;
        Long l4 = (Long) this.f3540;
        ArrayList arrayList = new ArrayList();
        if (this.f3546) {
            arrayList.add("isRegularFile");
        }
        if (this.f3548) {
            arrayList.add("isDirectory");
        }
        if (l4 != null) {
            arrayList.add("byteCount=" + l4.longValue());
        }
        if (l3 != null) {
            arrayList.add("createdAt=" + l3.longValue());
        }
        if (l2 != null) {
            arrayList.add("lastModifiedAt=" + l2.longValue());
        }
        if (l != null) {
            arrayList.add("lastAccessedAt=" + l.longValue());
        }
        if (!map.isEmpty()) {
            arrayList.add("extras=" + map);
        }
        return lr.m6817(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m3896(xa3 xa3Var, int i2, ArrayList arrayList) {
        d30 d30Var;
        d30 d30Var2;
        d30 d30Var3 = xa3Var.f16168;
        d30 d30Var4 = xa3Var.f16165;
        Iterator it = d30Var3.f4028.iterator();
        while (it.hasNext()) {
            x20 x20Var = (x20) it.next();
            if (x20Var instanceof d30) {
                d30Var2 = (d30) x20Var;
            } else if (x20Var instanceof xa3) {
                d30Var2 = ((xa3) x20Var).f16168;
            }
            m3901(d30Var2, i2, arrayList, null);
        }
        Iterator it2 = d30Var4.f4028.iterator();
        while (it2.hasNext()) {
            x20 x20Var2 = (x20) it2.next();
            if (x20Var2 instanceof d30) {
                d30Var = (d30) x20Var2;
            } else if (x20Var2 instanceof xa3) {
                d30Var = ((xa3) x20Var2).f16165;
            }
            m3901(d30Var, i2, arrayList, null);
        }
        if (i2 == 1) {
            Iterator it3 = ((b53) xa3Var).f2995.f4028.iterator();
            while (it3.hasNext()) {
                x20 x20Var3 = (x20) it3.next();
                if (x20Var3 instanceof d30) {
                    m3901((d30) x20Var3, i2, arrayList, null);
                }
            }
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m3897(dw dwVar, cw cwVar, int i2, cw cwVar2, int i3) {
        rg rgVar = (rg) this.f3543;
        rgVar.f12917 = cwVar;
        rgVar.f12916 = cwVar2;
        rgVar.f12918 = i2;
        rgVar.f12911 = i3;
        ((androidx.constraintlayout.widget.b) ((sg) this.f3545)).m2206(dwVar, rgVar);
        dwVar.m4975(rgVar.f12909);
        dwVar.m4978(rgVar.f12910);
        dwVar.f4656 = rgVar.f12915;
        dwVar.m4958(rgVar.f12914);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int m3898(ew ewVar, int i2) {
        ArrayList arrayList;
        long j;
        int i3;
        long j2;
        long j3;
        float f;
        ew ewVar2 = ewVar;
        ArrayList arrayList2 = (ArrayList) this.f3544;
        int size = arrayList2.size();
        long j4 = 0;
        int i4 = 0;
        long j5 = 0;
        while (i4 < size) {
            xa3 xa3Var = ((j72) arrayList2.get(i4)).f7632;
            if (!(xa3Var instanceof no) ? !(i2 != 0 ? (xa3Var instanceof b53) : (xa3Var instanceof ot0)) : ((no) xa3Var).f16163 != i2) {
                d30 d30Var = (i2 == 0 ? ewVar2.f4642 : ewVar2.f4640).f16168;
                d30 d30Var2 = (i2 == 0 ? ewVar2.f4642 : ewVar2.f4640).f16165;
                d30 d30Var3 = xa3Var.f16168;
                d30 d30Var4 = xa3Var.f16165;
                boolean contains = d30Var3.f4029.contains(d30Var);
                boolean contains2 = d30Var4.f4029.contains(d30Var2);
                long mo7558 = xa3Var.mo7558();
                if (!contains) {
                    arrayList = arrayList2;
                    i3 = i4;
                    if (contains2) {
                        j2 = (-d30Var4.f4031) + mo7558;
                        j3 = -j72.m6203(d30Var4, d30Var4.f4031);
                        j = Math.max(j3, j2);
                    } else {
                        j = (xa3Var.mo7558() + d30Var3.f4031) - d30Var4.f4031;
                    }
                } else if (contains2) {
                    long m6202 = j72.m6202(d30Var3, j4);
                    arrayList = arrayList2;
                    long m6203 = j72.m6203(d30Var4, j4);
                    long j6 = m6202 - mo7558;
                    int i5 = d30Var4.f4031;
                    i3 = i4;
                    if (j6 >= (-i5)) {
                        j6 += i5;
                    }
                    long j7 = d30Var3.f4031;
                    long j8 = ((-m6203) - mo7558) - j7;
                    if (j8 >= j7) {
                        j8 -= j7;
                    }
                    dw dwVar = xa3Var.f16169;
                    if (i2 == 0) {
                        f = dwVar.f4701;
                    } else if (i2 == 1) {
                        f = dwVar.f4696;
                    } else {
                        dwVar.getClass();
                        f = -1.0f;
                    }
                    float f2 = (float) (f > 0.0f ? (((float) j6) / (1.0f - f)) + (((float) j8) / f) : 0L);
                    j = (d30Var3.f4031 + ((((f2 * f) + 0.5f) + mo7558) + f30.m5282(1.0f, f, f2, 0.5f))) - d30Var4.f4031;
                } else {
                    arrayList = arrayList2;
                    i3 = i4;
                    j3 = j72.m6202(d30Var3, d30Var3.f4031);
                    j2 = d30Var3.f4031 + mo7558;
                    j = Math.max(j3, j2);
                }
            } else {
                arrayList = arrayList2;
                j = j4;
                i3 = i4;
            }
            j5 = Math.max(j5, j);
            i4 = i3 + 1;
            arrayList2 = arrayList;
            ewVar2 = ewVar;
            j4 = 0;
        }
        return (int) j5;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3899() {
        c30 c30Var;
        pg pgVar;
        Iterator it = ((ew) this.f3542).f5226.iterator();
        while (it.hasNext()) {
            dw dwVar = (dw) it.next();
            if (dwVar.f4648) {
                c30Var = this;
            } else {
                cw[] cwVarArr = dwVar.f4674;
                boolean z = false;
                cw cwVar = cwVarArr[0];
                cw cwVar2 = cwVarArr[1];
                int i2 = dwVar.f4632;
                int i3 = dwVar.f4633;
                cw cwVar3 = cw.f3901;
                cw cwVar4 = cw.f3899;
                boolean z2 = cwVar == cwVar4 || (cwVar == cwVar3 && i2 == 1);
                if (cwVar2 == cwVar4 || (cwVar2 == cwVar3 && i3 == 1)) {
                    z = true;
                }
                e70 e70Var = dwVar.f4642.f16162;
                boolean z3 = e70Var.f4034;
                e70 e70Var2 = dwVar.f4640.f16162;
                boolean z4 = e70Var2.f4034;
                boolean z5 = z;
                cw cwVar5 = cw.f3898;
                if (z3) {
                    if (z4) {
                        c30Var = this;
                        c30Var.m3897(dwVar, cwVar5, e70Var.f4035, cwVar5, e70Var2.f4035);
                        dwVar.f4648 = true;
                        if (!dwVar.f4648 && (pgVar = dwVar.f4640.f2996) != null) {
                            pgVar.mo4196(dwVar.f4668);
                        }
                    } else if (z5) {
                        this.m3897(dwVar, cwVar5, e70Var.f4035, cwVar4, e70Var2.f4035);
                        e70 e70Var3 = dwVar.f4640.f16162;
                        int m4945 = dwVar.m4945();
                        if (cwVar2 == cwVar3) {
                            e70Var3.f4898 = m4945;
                        } else {
                            e70Var3.mo4196(m4945);
                            dwVar.f4648 = true;
                        }
                        c30Var = this;
                        if (!dwVar.f4648) {
                            pgVar.mo4196(dwVar.f4668);
                        }
                    }
                }
                if (z4 && z2) {
                    c30Var = this;
                    c30Var.m3897(dwVar, cwVar4, e70Var.f4035, cwVar5, e70Var2.f4035);
                    e70 e70Var4 = dwVar.f4642.f16162;
                    int m4940 = dwVar.m4940();
                    if (cwVar == cwVar3) {
                        e70Var4.f4898 = m4940;
                        if (!dwVar.f4648) {
                        }
                    } else {
                        e70Var4.mo4196(m4940);
                        dwVar.f4648 = true;
                        if (!dwVar.f4648) {
                        }
                    }
                }
                c30Var = this;
                if (!dwVar.f4648) {
                }
            }
            this = c30Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01a1, code lost:
    
        if (r4[3].f4621 != null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        if (r3.f4633 == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x013c, code lost:
    
        if (r4[1].f4621 != null) goto L78;
     */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3900(ew ewVar) {
        Iterator it;
        int m4940;
        cw cwVar;
        int i2;
        int m4945;
        int i3;
        cw cwVar2;
        int i4;
        int m49452;
        e70 e70Var;
        int m49453;
        Iterator it2 = ewVar.f5226.iterator();
        while (it2.hasNext()) {
            dw dwVar = (dw) it2.next();
            cw[] cwVarArr = dwVar.f4674;
            dv[] dvVarArr = dwVar.f4683;
            dv dvVar = dwVar.f4685;
            dv dvVar2 = dwVar.f4652;
            dv dvVar3 = dwVar.f4650;
            dv dvVar4 = dwVar.f4651;
            cw cwVar3 = cwVarArr[0];
            cw cwVar4 = cwVarArr[1];
            if (dwVar.f4695 == 8) {
                dwVar.f4648 = true;
                it = it2;
            } else {
                float f = dwVar.f4659;
                cw cwVar5 = cw.f3901;
                int i5 = 0;
                if (f < 1.0f && cwVar3 == cwVar5) {
                    dwVar.f4632 = 2;
                }
                float f2 = dwVar.f4665;
                if (f2 < 1.0f && cwVar4 == cwVar5) {
                    dwVar.f4633 = 2;
                }
                float f3 = dwVar.f4677;
                cw cwVar6 = cw.f3899;
                cw cwVar7 = cw.f3898;
                if (f3 > 0.0f) {
                    if (cwVar3 == cwVar5 && (cwVar4 == cwVar6 || cwVar4 == cwVar7)) {
                        dwVar.f4632 = 3;
                    } else {
                        if (cwVar4 != cwVar5 || (cwVar3 != cwVar6 && cwVar3 != cwVar7)) {
                            if (cwVar3 == cwVar5 && cwVar4 == cwVar5) {
                                if (dwVar.f4632 == 0) {
                                    dwVar.f4632 = 3;
                                }
                            }
                        }
                        dwVar.f4633 = 3;
                    }
                }
                if (cwVar3 == cwVar5 && dwVar.f4632 == 1 && (dvVar4.f4621 == null || dvVar3.f4621 == null)) {
                    cwVar3 = cwVar6;
                }
                if (cwVar4 == cwVar5 && dwVar.f4633 == 1 && (dvVar2.f4621 == null || dvVar.f4621 == null)) {
                    cwVar4 = cwVar6;
                }
                ot0 ot0Var = dwVar.f4642;
                ot0Var.f16164 = cwVar3;
                int i6 = dwVar.f4632;
                ot0Var.f16170 = i6;
                b53 b53Var = dwVar.f4640;
                b53Var.f16164 = cwVar4;
                it = it2;
                int i7 = dwVar.f4633;
                b53Var.f16170 = i7;
                cw cwVar8 = cw.f3900;
                if ((cwVar3 == cwVar8 || cwVar3 == cwVar7 || cwVar3 == cwVar6) && (cwVar4 == cwVar8 || cwVar4 == cwVar7 || cwVar4 == cwVar6)) {
                    m4940 = dwVar.m4940();
                    if (cwVar3 == cwVar8) {
                        m4940 = (ewVar.m4940() - dvVar4.f4624) - dvVar3.f4624;
                        cwVar6 = cwVar7;
                    } else {
                        cwVar6 = cwVar3;
                    }
                    int m49454 = dwVar.m4945();
                    if (cwVar4 == cwVar8) {
                        m4945 = (ewVar.m4945() - dvVar2.f4624) - dvVar.f4624;
                        i5 = m4940;
                        i3 = m4945;
                        cwVar2 = cwVar7;
                        i4 = i5;
                    } else {
                        cwVar = cwVar4;
                        i2 = m49454;
                        i4 = m4940;
                        i3 = i2;
                        cwVar2 = cwVar;
                    }
                } else {
                    if (cwVar3 == cwVar5 && (cwVar4 == cwVar6 || cwVar4 == cwVar7)) {
                        if (i6 == 3) {
                            if (cwVar4 == cwVar6) {
                                m3897(dwVar, cwVar6, 0, cwVar6, 0);
                            }
                            int m49455 = dwVar.m4945();
                            m3897(dwVar, cwVar7, (int) ((m49455 * dwVar.f4677) + 0.5f), cwVar7, m49455);
                            dwVar.f4642.f16162.mo4196(dwVar.m4940());
                            dwVar.f4640.f16162.mo4196(dwVar.m4945());
                            dwVar.f4648 = true;
                        } else if (i6 == 1) {
                            m3897(dwVar, cwVar6, 0, cwVar4, 0);
                            e70Var = dwVar.f4642.f16162;
                            m49453 = dwVar.m4940();
                            e70Var.f4898 = m49453;
                        } else {
                            cwVar6 = cwVar6;
                            if (i6 == 2) {
                                cw cwVar9 = ewVar.f4674[0];
                                if (cwVar9 == cwVar7 || cwVar9 == cwVar8) {
                                    m4940 = (int) ((f * ewVar.m4940()) + 0.5f);
                                    m49452 = dwVar.m4945();
                                    cwVar = cwVar4;
                                    i2 = m49452;
                                    cwVar6 = cwVar7;
                                    i4 = m4940;
                                    i3 = i2;
                                    cwVar2 = cwVar;
                                }
                            } else {
                                if (dvVarArr[0].f4621 != null) {
                                }
                                cwVar7 = cwVar4;
                                m4945 = 0;
                                i3 = m4945;
                                cwVar2 = cwVar7;
                                i4 = i5;
                            }
                        }
                    }
                    if (cwVar4 == cwVar5 && (cwVar3 == cwVar6 || cwVar3 == cwVar7)) {
                        if (i7 == 3) {
                            if (cwVar3 == cwVar6) {
                                m3897(dwVar, cwVar6, 0, cwVar6, 0);
                            }
                            int m49402 = dwVar.m4940();
                            float f4 = dwVar.f4677;
                            if (dwVar.f4675 == -1) {
                                f4 = 1.0f / f4;
                            }
                            i4 = m49402;
                            i3 = (int) ((m49402 * f4) + 0.5f);
                            cwVar6 = cwVar7;
                            cwVar2 = cwVar6;
                        } else if (i7 == 1) {
                            m3897(dwVar, cwVar3, 0, cwVar6, 0);
                            e70Var = dwVar.f4640.f16162;
                            m49453 = dwVar.m4945();
                            e70Var.f4898 = m49453;
                        } else if (i7 == 2) {
                            cw cwVar10 = ewVar.f4674[1];
                            if (cwVar10 == cwVar7 || cwVar10 == cwVar8) {
                                i4 = dwVar.m4940();
                                i3 = (int) ((f2 * ewVar.m4945()) + 0.5f);
                                cwVar2 = cwVar7;
                                cwVar6 = cwVar3;
                            }
                        } else {
                            if (dvVarArr[2].f4621 != null) {
                            }
                            cwVar7 = cwVar4;
                            m4945 = 0;
                            i3 = m4945;
                            cwVar2 = cwVar7;
                            i4 = i5;
                        }
                    }
                    if (cwVar3 == cwVar5 && cwVar4 == cwVar5) {
                        if (i6 == 1 || i7 == 1) {
                            m3897(dwVar, cwVar6, 0, cwVar6, 0);
                            dwVar.f4642.f16162.f4898 = dwVar.m4940();
                            e70Var = dwVar.f4640.f16162;
                            m49453 = dwVar.m4945();
                            e70Var.f4898 = m49453;
                        } else if (i7 == 2 && i6 == 2) {
                            cw[] cwVarArr2 = ewVar.f4674;
                            if (cwVarArr2[0] == cwVar7 && cwVarArr2[1] == cwVar7) {
                                m4940 = (int) ((f * ewVar.m4940()) + 0.5f);
                                m49452 = (int) ((f2 * ewVar.m4945()) + 0.5f);
                                cwVar4 = cwVar7;
                                cwVar = cwVar4;
                                i2 = m49452;
                                cwVar6 = cwVar7;
                                i4 = m4940;
                                i3 = i2;
                                cwVar2 = cwVar;
                            }
                        }
                    }
                }
                m3897(dwVar, cwVar6, i4, cwVar2, i3);
                dwVar.f4642.f16162.mo4196(dwVar.m4940());
                dwVar.f4640.f16162.mo4196(dwVar.m4945());
                dwVar.f4648 = true;
            }
            it2 = it;
        }
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, i.j72] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m3901(d30 d30Var, int i2, ArrayList arrayList, j72 j72Var) {
        xa3 xa3Var = d30Var.f4032;
        j72 j72Var2 = xa3Var.f16171;
        d30 d30Var2 = xa3Var.f16165;
        d30 d30Var3 = xa3Var.f16168;
        if (j72Var2 == null) {
            ew ewVar = (ew) this.f3542;
            if (xa3Var != ewVar.f4642) {
                j72 j72Var3 = j72Var;
                if (xa3Var != ewVar.f4640) {
                    if (j72Var == null) {
                        ?? obj = new Object();
                        obj.f7632 = null;
                        obj.f7631 = new ArrayList();
                        obj.f7632 = xa3Var;
                        arrayList.add(obj);
                        j72Var3 = obj;
                    }
                    xa3Var.f16171 = j72Var3;
                    j72Var3.f7631.add(xa3Var);
                    Iterator it = d30Var3.f4028.iterator();
                    while (it.hasNext()) {
                        x20 x20Var = (x20) it.next();
                        if (x20Var instanceof d30) {
                            m3901((d30) x20Var, i2, arrayList, j72Var3);
                        }
                    }
                    Iterator it2 = d30Var2.f4028.iterator();
                    while (it2.hasNext()) {
                        x20 x20Var2 = (x20) it2.next();
                        if (x20Var2 instanceof d30) {
                            m3901((d30) x20Var2, i2, arrayList, j72Var3);
                        }
                    }
                    if (i2 == 1 && (xa3Var instanceof b53)) {
                        Iterator it3 = ((b53) xa3Var).f2995.f4028.iterator();
                        while (it3.hasNext()) {
                            x20 x20Var3 = (x20) it3.next();
                            if (x20Var3 instanceof d30) {
                                m3901((d30) x20Var3, i2, arrayList, j72Var3);
                            }
                        }
                    }
                    Iterator it4 = d30Var3.f4029.iterator();
                    while (it4.hasNext()) {
                        m3901((d30) it4.next(), i2, arrayList, j72Var3);
                    }
                    Iterator it5 = d30Var2.f4029.iterator();
                    while (it5.hasNext()) {
                        m3901((d30) it5.next(), i2, arrayList, j72Var3);
                    }
                    if (i2 == 1 && (xa3Var instanceof b53)) {
                        Iterator it6 = ((b53) xa3Var).f2995.f4029.iterator();
                        while (it6.hasNext()) {
                            m3901((d30) it6.next(), i2, arrayList, j72Var3);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void m3902() {
        xa3 xa3Var;
        ew ewVar = (ew) this.f3542;
        ArrayList arrayList = (ArrayList) this.f3544;
        ArrayList arrayList2 = (ArrayList) this.f3541;
        arrayList2.clear();
        ew ewVar2 = (ew) this.f3540;
        ewVar2.f4642.mo3664();
        ewVar2.f4640.mo3664();
        arrayList2.add(ewVar2.f4642);
        arrayList2.add(ewVar2.f4640);
        Iterator it = ewVar2.f5226.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            dw dwVar = (dw) it.next();
            if (dwVar instanceof ps0) {
                xa3Var = new xa3(dwVar);
                dwVar.f4642.mo3664();
                dwVar.f4640.mo3664();
                xa3Var.f16163 = ((ps0) dwVar).f11808;
            } else {
                if (dwVar.m4969()) {
                    if (dwVar.f4647 == null) {
                        dwVar.f4647 = new no(dwVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dwVar.f4647);
                } else {
                    arrayList2.add(dwVar.f4642);
                }
                if (dwVar.m4970()) {
                    if (dwVar.f4649 == null) {
                        dwVar.f4649 = new no(dwVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dwVar.f4649);
                } else {
                    arrayList2.add(dwVar.f4640);
                }
                if (dwVar instanceof kt0) {
                    xa3Var = new xa3(dwVar);
                }
            }
            arrayList2.add(xa3Var);
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((xa3) it2.next()).mo3664();
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            xa3 xa3Var2 = (xa3) it3.next();
            if (xa3Var2.f16169 != ewVar2) {
                xa3Var2.mo3665();
            }
        }
        arrayList.clear();
        m3896(ewVar.f4642, 0, arrayList);
        m3896(ewVar.f4640, 1, arrayList);
        this.f3546 = false;
    }
}
