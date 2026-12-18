package i;

import acr.browser.lightning.view.Barcode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ew extends dw {

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public ArrayList f5226 = new ArrayList();

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public final t80 f5227 = new t80(this);

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public boolean f5228;

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public boolean f5229;

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public WeakReference f5230;

    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public WeakReference f5231;

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public WeakReference f5232;

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public WeakReference f5233;

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public int f5234;

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public int f5235;

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public mo[] f5236;

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public int f5237;

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public mo[] f5238;

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public boolean f5239;

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public final r91 f5240;

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public int f5241;

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public sg f5242;

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public int f5243;

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public int f5244;

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public final c30 f5245;

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public final HashSet f5246;

    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public final rg f5247;

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, i.rg] */
    public ew() {
        c30 c30Var = new c30();
        c30Var.f3546 = true;
        c30Var.f3548 = true;
        c30Var.f3541 = new ArrayList();
        c30Var.f3545 = null;
        c30Var.f3543 = new Object();
        c30Var.f3544 = new ArrayList();
        c30Var.f3542 = this;
        c30Var.f3540 = this;
        this.f5245 = c30Var;
        this.f5242 = null;
        this.f5239 = false;
        this.f5240 = new r91();
        this.f5235 = 0;
        this.f5234 = 0;
        this.f5238 = new mo[4];
        this.f5236 = new mo[4];
        this.f5237 = 257;
        this.f5228 = false;
        this.f5229 = false;
        this.f5232 = null;
        this.f5233 = null;
        this.f5230 = null;
        this.f5231 = null;
        this.f5246 = new HashSet();
        this.f5247 = new Object();
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static void m5212(dw dwVar, sg sgVar, rg rgVar) {
        int i2;
        int i3;
        if (sgVar != null) {
            int i4 = dwVar.f4695;
            int[] iArr = dwVar.f4666;
            if (i4 == 8 || (dwVar instanceof ps0) || (dwVar instanceof gg)) {
                rgVar.f12909 = 0;
                rgVar.f12910 = 0;
                return;
            }
            cw[] cwVarArr = dwVar.f4674;
            rgVar.f12917 = cwVarArr[0];
            rgVar.f12916 = cwVarArr[1];
            rgVar.f12918 = dwVar.m4940();
            rgVar.f12911 = dwVar.m4945();
            rgVar.f12912 = false;
            rgVar.f12913 = 0;
            cw cwVar = rgVar.f12917;
            cw cwVar2 = cw.f3901;
            boolean z = cwVar == cwVar2;
            boolean z2 = rgVar.f12916 == cwVar2;
            boolean z3 = z && dwVar.f4677 > 0.0f;
            boolean z4 = z2 && dwVar.f4677 > 0.0f;
            cw cwVar3 = cw.f3899;
            cw cwVar4 = cw.f3898;
            if (z && dwVar.m4972(0) && dwVar.f4632 == 0 && !z3) {
                rgVar.f12917 = cwVar3;
                if (z2 && dwVar.f4633 == 0) {
                    rgVar.f12917 = cwVar4;
                }
                z = false;
            }
            if (z2 && dwVar.m4972(1) && dwVar.f4633 == 0 && !z4) {
                rgVar.f12916 = cwVar3;
                if (z && dwVar.f4632 == 0) {
                    rgVar.f12916 = cwVar4;
                }
                z2 = false;
            }
            if (dwVar.O()) {
                rgVar.f12917 = cwVar4;
                z = false;
            }
            if (dwVar.mo4968()) {
                rgVar.f12916 = cwVar4;
                z2 = false;
            }
            if (z3) {
                if (iArr[0] == 4) {
                    rgVar.f12917 = cwVar4;
                } else if (!z2) {
                    if (rgVar.f12916 == cwVar4) {
                        i3 = rgVar.f12911;
                    } else {
                        rgVar.f12917 = cwVar3;
                        ((androidx.constraintlayout.widget.b) sgVar).m2206(dwVar, rgVar);
                        i3 = rgVar.f12910;
                    }
                    rgVar.f12917 = cwVar4;
                    rgVar.f12918 = (int) (dwVar.f4677 * i3);
                }
            }
            if (z4) {
                if (iArr[1] == 4) {
                    rgVar.f12916 = cwVar4;
                } else if (!z) {
                    if (rgVar.f12917 == cwVar4) {
                        i2 = rgVar.f12918;
                    } else {
                        rgVar.f12916 = cwVar3;
                        ((androidx.constraintlayout.widget.b) sgVar).m2206(dwVar, rgVar);
                        i2 = rgVar.f12909;
                    }
                    rgVar.f12916 = cwVar4;
                    int i5 = dwVar.f4675;
                    float f = dwVar.f4677;
                    float f2 = i2;
                    rgVar.f12911 = i5 == -1 ? (int) (f2 / f) : (int) (f * f2);
                }
            }
            ((androidx.constraintlayout.widget.b) sgVar).m2206(dwVar, rgVar);
            dwVar.m4975(rgVar.f12909);
            dwVar.m4978(rgVar.f12910);
            dwVar.f4656 = rgVar.f12915;
            dwVar.m4958(rgVar.f12914);
            rgVar.f12913 = 0;
        }
    }

    @Override // i.dw
    /* renamed from: ۦۖ۟ */
    public final void mo4946(StringBuilder sb) {
        sb.append(this.f4644 + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f4673);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.f4676);
        sb.append("\n");
        Iterator it = this.f5226.iterator();
        while (it.hasNext()) {
            ((dw) it.next()).mo4946(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    @Override // i.dw
    /* renamed from: ۦۗۚ */
    public final void mo4961(t80 t80Var) {
        super.mo4961(t80Var);
        int size = this.f5226.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((dw) this.f5226.get(i2)).mo4961(t80Var);
        }
    }

    @Override // i.dw
    /* renamed from: ۦۗۛ */
    public final void mo4962() {
        this.f5240.m8793();
        this.f5244 = 0;
        this.f5243 = 0;
        this.f5226.clear();
        super.mo4962();
    }

    /* JADX WARN: Removed duplicated region for block: B:269:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0827 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0834 A[LOOP:14: B:286:0x0832->B:287:0x0834, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0649 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:605:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0678  */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v107, types: [java.lang.Object, i.rg] */
    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5213() {
        boolean[] zArr;
        int i2;
        dv dvVar;
        int i3;
        dv dvVar2;
        int i4;
        int i5;
        boolean z;
        char c;
        boolean z2;
        cw cwVar;
        boolean z3;
        boolean z4;
        int max;
        int max2;
        ?? r15;
        int i6;
        int max3;
        int max4;
        wa3 wa3Var;
        wa3 wa3Var2;
        int m9787;
        int m97872;
        int i7;
        cw cwVar2;
        wa3 wa3Var3;
        wa3 wa3Var4;
        boolean z5;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i8;
        int i9;
        int i10;
        dv dvVar3;
        boolean[] zArr2 = bd3.f3196;
        this.f4670 = 0;
        this.f4671 = 0;
        this.f5228 = false;
        this.f5229 = false;
        int size = this.f5226.size();
        int max5 = Math.max(0, m4940());
        int max6 = Math.max(0, m4945());
        cw[] cwVarArr = this.f4674;
        cw cwVar3 = cwVarArr[1];
        cw cwVar4 = cwVarArr[0];
        int i11 = this.f5241;
        cw cwVar5 = cw.f3901;
        dv dvVar4 = this.f4652;
        dv dvVar5 = this.f4651;
        cw cwVar6 = cw.f3898;
        if (i11 == 0 && bd3.m3769(this.f5237, 1)) {
            sg sgVar = this.f5242;
            cw[] cwVarArr2 = this.f4674;
            cw cwVar7 = cwVarArr2[0];
            cw cwVar8 = cwVarArr2[1];
            m4960();
            ArrayList arrayList3 = this.f5226;
            int size2 = arrayList3.size();
            zArr = zArr2;
            for (int i12 = 0; i12 < size2; i12++) {
                ((dw) arrayList3.get(i12)).m4960();
            }
            boolean z6 = this.f5239;
            if (cwVar7 == cwVar6) {
                i2 = max6;
                m4959(0, m4940());
            } else {
                i2 = max6;
                dvVar5.m4925(0);
                this.f4670 = 0;
            }
            boolean z7 = false;
            int i13 = 0;
            boolean z8 = false;
            while (i13 < size2) {
                boolean z9 = z7;
                dw dwVar = (dw) arrayList3.get(i13);
                int i14 = i13;
                if (dwVar instanceof ps0) {
                    ps0 ps0Var = (ps0) dwVar;
                    dvVar3 = dvVar5;
                    if (ps0Var.f11808 == 1) {
                        int i15 = ps0Var.f11805;
                        if (i15 == -1) {
                            if (ps0Var.f11809 == -1 || !O()) {
                                if (O()) {
                                    i15 = (int) ((ps0Var.f11804 * m4940()) + 0.5f);
                                }
                                z7 = true;
                            } else {
                                i15 = m4940() - ps0Var.f11809;
                            }
                        }
                        ps0Var.m8243(i15);
                        z7 = true;
                    }
                    z7 = z9;
                } else {
                    dvVar3 = dvVar5;
                    if ((dwVar instanceof gg) && ((gg) dwVar).m5542() == 0) {
                        z7 = z9;
                        z8 = true;
                    }
                    z7 = z9;
                }
                i13 = i14 + 1;
                dvVar5 = dvVar3;
            }
            dvVar = dvVar5;
            if (z7) {
                int i16 = 0;
                while (i16 < size2) {
                    dw dwVar2 = (dw) arrayList3.get(i16);
                    if (dwVar2 instanceof ps0) {
                        ps0 ps0Var2 = (ps0) dwVar2;
                        i10 = i16;
                        if (ps0Var2.f11808 == 1) {
                            gi.m5593(0, sgVar, ps0Var2, z6);
                        }
                    } else {
                        i10 = i16;
                    }
                    i16 = i10 + 1;
                }
            }
            gi.m5593(0, sgVar, this, z6);
            if (z8) {
                for (int i17 = 0; i17 < size2; i17++) {
                    dw dwVar3 = (dw) arrayList3.get(i17);
                    if (dwVar3 instanceof gg) {
                        gg ggVar = (gg) dwVar3;
                        if (ggVar.m5542() == 0 && ggVar.m5541()) {
                            gi.m5593(1, sgVar, ggVar, z6);
                        }
                    }
                }
            }
            if (cwVar8 == cwVar6) {
                m4957(0, m4945());
            } else {
                dvVar4.m4925(0);
                this.f4671 = 0;
            }
            boolean z10 = false;
            int i18 = 0;
            boolean z11 = false;
            while (i18 < size2) {
                dw dwVar4 = (dw) arrayList3.get(i18);
                boolean z12 = z10;
                if (dwVar4 instanceof ps0) {
                    ps0 ps0Var3 = (ps0) dwVar4;
                    if (ps0Var3.f11808 == 0) {
                        int i19 = ps0Var3.f11805;
                        i9 = i18;
                        if (i19 == -1) {
                            if (ps0Var3.f11809 == -1 || !mo4968()) {
                                if (mo4968()) {
                                    i19 = (int) ((ps0Var3.f11804 * m4945()) + 0.5f);
                                }
                                z10 = true;
                            } else {
                                i19 = m4945() - ps0Var3.f11809;
                            }
                        }
                        ps0Var3.m8243(i19);
                        z10 = true;
                    } else {
                        i9 = i18;
                        z10 = z12;
                    }
                } else {
                    i9 = i18;
                    if ((dwVar4 instanceof gg) && ((gg) dwVar4).m5542() == 1) {
                        z10 = z12;
                        z11 = true;
                    }
                    z10 = z12;
                }
                i18 = i9 + 1;
            }
            if (z10) {
                for (int i20 = 0; i20 < size2; i20++) {
                    dw dwVar5 = (dw) arrayList3.get(i20);
                    if (dwVar5 instanceof ps0) {
                        ps0 ps0Var4 = (ps0) dwVar5;
                        if (ps0Var4.f11808 == 0) {
                            gi.m5627(1, sgVar, ps0Var4);
                        }
                    }
                }
            }
            gi.m5627(0, sgVar, this);
            if (z11) {
                for (int i21 = 0; i21 < size2; i21++) {
                    dw dwVar6 = (dw) arrayList3.get(i21);
                    if (dwVar6 instanceof gg) {
                        gg ggVar2 = (gg) dwVar6;
                        if (ggVar2.m5542() == 1 && ggVar2.m5541()) {
                            gi.m5627(1, sgVar, ggVar2);
                        }
                    }
                }
            }
            for (int i22 = 0; i22 < size2; i22++) {
                dw dwVar7 = (dw) arrayList3.get(i22);
                if (dwVar7.m4967() && gi.m5586(dwVar7)) {
                    m5212(dwVar7, sgVar, gi.f6194);
                    if (!(dwVar7 instanceof ps0)) {
                        i8 = 0;
                        gi.m5593(0, sgVar, dwVar7, z6);
                    } else if (((ps0) dwVar7).f11808 == 0) {
                        i8 = 0;
                    } else {
                        gi.m5593(0, sgVar, dwVar7, z6);
                    }
                    gi.m5627(i8, sgVar, dwVar7);
                }
            }
            for (int i23 = 0; i23 < size; i23++) {
                dw dwVar8 = (dw) this.f5226.get(i23);
                if (dwVar8.m4967() && !(dwVar8 instanceof ps0) && !(dwVar8 instanceof gg) && !(dwVar8 instanceof i93) && !dwVar8.f4654) {
                    cw m4944 = dwVar8.m4944(0);
                    cw m49442 = dwVar8.m4944(1);
                    if (m4944 != cwVar5 || dwVar8.f4632 == 1 || m49442 != cwVar5 || dwVar8.f4633 == 1) {
                        m5212(dwVar8, this.f5242, new Object());
                    }
                }
            }
        } else {
            zArr = zArr2;
            i2 = max6;
            dvVar = dvVar5;
        }
        cw cwVar9 = cw.f3899;
        r91 r91Var = this.f5240;
        if (size <= 2 || !((cwVar4 == cwVar9 || cwVar3 == cwVar9) && bd3.m3769(this.f5237, Barcode.UPC_E))) {
            i3 = size;
            dvVar2 = dvVar4;
        } else {
            sg sgVar2 = this.f5242;
            ArrayList arrayList4 = this.f5226;
            int size3 = arrayList4.size();
            int i24 = 0;
            while (true) {
                if (i24 < size3) {
                    dw dwVar9 = (dw) arrayList4.get(i24);
                    cw[] cwVarArr3 = this.f4674;
                    int i25 = i24;
                    cw cwVar10 = cwVarArr3[0];
                    cw cwVar11 = cwVarArr3[1];
                    dvVar2 = dvVar4;
                    cw[] cwVarArr4 = dwVar9.f4674;
                    i3 = size;
                    if (!ji.m6301(cwVar10, cwVar11, cwVarArr4[0], cwVarArr4[1]) || (dwVar9 instanceof vl0)) {
                        break;
                    }
                    i24 = i25 + 1;
                    dvVar4 = dvVar2;
                    size = i3;
                } else {
                    i3 = size;
                    dvVar2 = dvVar4;
                    int i26 = 0;
                    ArrayList arrayList5 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    ArrayList arrayList9 = null;
                    ArrayList arrayList10 = null;
                    while (i26 < size3) {
                        int i27 = i26;
                        dw dwVar10 = (dw) arrayList4.get(i26);
                        ArrayList arrayList11 = arrayList5;
                        cw[] cwVarArr5 = this.f4674;
                        cw cwVar12 = cwVarArr5[0];
                        ArrayList arrayList12 = arrayList6;
                        cw cwVar13 = cwVarArr5[1];
                        ArrayList arrayList13 = arrayList7;
                        cw[] cwVarArr6 = dwVar10.f4674;
                        ArrayList arrayList14 = arrayList8;
                        if (!ji.m6301(cwVar12, cwVar13, cwVarArr6[0], cwVarArr6[1])) {
                            m5212(dwVar10, sgVar2, this.f5247);
                        }
                        boolean z13 = dwVar10 instanceof ps0;
                        if (z13) {
                            ps0 ps0Var5 = (ps0) dwVar10;
                            if (ps0Var5.f11808 == 0) {
                                arrayList7 = arrayList13 == null ? new ArrayList() : arrayList13;
                                arrayList7.add(ps0Var5);
                            } else {
                                arrayList7 = arrayList13;
                            }
                            z5 = z13;
                            if (ps0Var5.f11808 == 1) {
                                arrayList = arrayList11 == null ? new ArrayList() : arrayList11;
                                arrayList.add(ps0Var5);
                            } else {
                                arrayList = arrayList11;
                            }
                        } else {
                            z5 = z13;
                            arrayList = arrayList11;
                            arrayList7 = arrayList13;
                        }
                        if (!(dwVar10 instanceof kt0)) {
                            arrayList2 = arrayList;
                            arrayList6 = arrayList12;
                            arrayList8 = arrayList14;
                        } else if (dwVar10 instanceof gg) {
                            gg ggVar3 = (gg) dwVar10;
                            if (ggVar3.m5542() == 0) {
                                ArrayList arrayList15 = arrayList12 == null ? new ArrayList() : arrayList12;
                                arrayList15.add(ggVar3);
                                arrayList12 = arrayList15;
                            }
                            arrayList2 = arrayList;
                            if (ggVar3.m5542() == 1) {
                                arrayList8 = arrayList14 == null ? new ArrayList() : arrayList14;
                                arrayList8.add(ggVar3);
                            } else {
                                arrayList8 = arrayList14;
                            }
                            arrayList6 = arrayList12;
                        } else {
                            arrayList2 = arrayList;
                            kt0 kt0Var = (kt0) dwVar10;
                            arrayList6 = arrayList12 == null ? new ArrayList() : arrayList12;
                            arrayList6.add(kt0Var);
                            arrayList8 = arrayList14 == null ? new ArrayList() : arrayList14;
                            arrayList8.add(kt0Var);
                        }
                        if (dwVar10.f4651.f4621 == null && dwVar10.f4650.f4621 == null && !z5 && !(dwVar10 instanceof gg)) {
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                            }
                            ArrayList arrayList16 = arrayList9;
                            arrayList16.add(dwVar10);
                            arrayList9 = arrayList16;
                        }
                        if (dwVar10.f4652.f4621 == null && dwVar10.f4685.f4621 == null && dwVar10.f4684.f4621 == null && !z5 && !(dwVar10 instanceof gg)) {
                            if (arrayList10 == null) {
                                arrayList10 = new ArrayList();
                            }
                            ArrayList arrayList17 = arrayList10;
                            arrayList17.add(dwVar10);
                            arrayList10 = arrayList17;
                        }
                        i26 = i27 + 1;
                        arrayList5 = arrayList2;
                    }
                    ArrayList arrayList18 = arrayList5;
                    ArrayList arrayList19 = arrayList6;
                    ArrayList arrayList20 = arrayList7;
                    ArrayList arrayList21 = arrayList8;
                    ArrayList arrayList22 = new ArrayList();
                    if (arrayList18 != null) {
                        Iterator it = arrayList18.iterator();
                        while (it.hasNext()) {
                            ji.m6270((ps0) it.next(), 0, arrayList22, null);
                        }
                    }
                    wa3 wa3Var5 = null;
                    int i28 = 0;
                    if (arrayList19 != null) {
                        Iterator it2 = arrayList19.iterator();
                        while (it2.hasNext()) {
                            kt0 kt0Var2 = (kt0) it2.next();
                            wa3 m6270 = ji.m6270(kt0Var2, i28, arrayList22, wa3Var5);
                            kt0Var2.m6628(i28, m6270, arrayList22);
                            m6270.m9788(arrayList22);
                            wa3Var5 = null;
                            i28 = 0;
                        }
                    }
                    HashSet hashSet = mo4951(2).f4627;
                    if (hashSet != null) {
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            ji.m6270(((dv) it3.next()).f4622, 0, arrayList22, null);
                        }
                    }
                    HashSet hashSet2 = mo4951(4).f4627;
                    if (hashSet2 != null) {
                        Iterator it4 = hashSet2.iterator();
                        while (it4.hasNext()) {
                            ji.m6270(((dv) it4.next()).f4622, 0, arrayList22, null);
                        }
                    }
                    HashSet hashSet3 = mo4951(7).f4627;
                    if (hashSet3 != null) {
                        Iterator it5 = hashSet3.iterator();
                        while (it5.hasNext()) {
                            ji.m6270(((dv) it5.next()).f4622, 0, arrayList22, null);
                        }
                    }
                    wa3 wa3Var6 = null;
                    if (arrayList9 != null) {
                        Iterator it6 = arrayList9.iterator();
                        while (it6.hasNext()) {
                            ji.m6270((dw) it6.next(), 0, arrayList22, null);
                        }
                    }
                    if (arrayList20 != null) {
                        Iterator it7 = arrayList20.iterator();
                        while (it7.hasNext()) {
                            ji.m6270((ps0) it7.next(), 1, arrayList22, null);
                        }
                    }
                    int i29 = 1;
                    if (arrayList21 != null) {
                        Iterator it8 = arrayList21.iterator();
                        while (it8.hasNext()) {
                            kt0 kt0Var3 = (kt0) it8.next();
                            wa3 m62702 = ji.m6270(kt0Var3, i29, arrayList22, wa3Var6);
                            kt0Var3.m6628(i29, m62702, arrayList22);
                            m62702.m9788(arrayList22);
                            wa3Var6 = null;
                            i29 = 1;
                        }
                    }
                    HashSet hashSet4 = mo4951(3).f4627;
                    if (hashSet4 != null) {
                        Iterator it9 = hashSet4.iterator();
                        while (it9.hasNext()) {
                            ji.m6270(((dv) it9.next()).f4622, 1, arrayList22, null);
                        }
                    }
                    HashSet hashSet5 = mo4951(6).f4627;
                    if (hashSet5 != null) {
                        Iterator it10 = hashSet5.iterator();
                        while (it10.hasNext()) {
                            ji.m6270(((dv) it10.next()).f4622, 1, arrayList22, null);
                        }
                    }
                    HashSet hashSet6 = mo4951(5).f4627;
                    if (hashSet6 != null) {
                        Iterator it11 = hashSet6.iterator();
                        while (it11.hasNext()) {
                            ji.m6270(((dv) it11.next()).f4622, 1, arrayList22, null);
                        }
                    }
                    HashSet hashSet7 = mo4951(7).f4627;
                    if (hashSet7 != null) {
                        Iterator it12 = hashSet7.iterator();
                        while (it12.hasNext()) {
                            ji.m6270(((dv) it12.next()).f4622, 1, arrayList22, null);
                        }
                    }
                    char c2 = 1;
                    if (arrayList10 != null) {
                        Iterator it13 = arrayList10.iterator();
                        while (it13.hasNext()) {
                            ji.m6270((dw) it13.next(), 1, arrayList22, null);
                        }
                    }
                    int i30 = 0;
                    while (i30 < size3) {
                        dw dwVar11 = (dw) arrayList4.get(i30);
                        cw[] cwVarArr7 = dwVar11.f4674;
                        if (cwVarArr7[0] == cwVar5 && cwVarArr7[c2] == cwVar5) {
                            int i31 = dwVar11.f4687;
                            int size4 = arrayList22.size();
                            int i32 = 0;
                            while (true) {
                                if (i32 >= size4) {
                                    i7 = i30;
                                    cwVar2 = cwVar5;
                                    wa3Var3 = null;
                                    break;
                                }
                                i7 = i30;
                                wa3Var3 = (wa3) arrayList22.get(i32);
                                cwVar2 = cwVar5;
                                if (i31 == wa3Var3.f15684) {
                                    break;
                                }
                                i32++;
                                cwVar5 = cwVar2;
                                i30 = i7;
                            }
                            int i33 = dwVar11.f4688;
                            int size5 = arrayList22.size();
                            int i34 = 0;
                            while (true) {
                                if (i34 >= size5) {
                                    wa3Var4 = null;
                                    break;
                                }
                                wa3Var4 = (wa3) arrayList22.get(i34);
                                if (i33 == wa3Var4.f15684) {
                                    break;
                                } else {
                                    i34++;
                                }
                            }
                            if (wa3Var3 != null && wa3Var4 != null) {
                                wa3Var3.m9789(0, wa3Var4);
                                wa3Var4.f15686 = 2;
                                arrayList22.remove(wa3Var3);
                            }
                        } else {
                            i7 = i30;
                            cwVar2 = cwVar5;
                        }
                        i30 = i7 + 1;
                        cwVar5 = cwVar2;
                        c2 = 1;
                    }
                    int i35 = 1;
                    if (arrayList22.size() > 1) {
                        int i36 = 0;
                        if (this.f4674[0] == cwVar9) {
                            Iterator it14 = arrayList22.iterator();
                            int i37 = 0;
                            wa3Var = null;
                            while (it14.hasNext()) {
                                wa3 wa3Var7 = (wa3) it14.next();
                                if (wa3Var7.f15686 != i35 && (m97872 = wa3Var7.m9787(r91Var, i36)) > i37) {
                                    wa3Var = wa3Var7;
                                    i37 = m97872;
                                }
                                i35 = 1;
                                i36 = 0;
                            }
                            if (wa3Var != null) {
                                m4977(cwVar6);
                                m4975(i37);
                                int i38 = 1;
                                if (this.f4674[1] == cwVar9) {
                                    Iterator it15 = arrayList22.iterator();
                                    int i39 = 0;
                                    wa3Var2 = null;
                                    while (it15.hasNext()) {
                                        wa3 wa3Var8 = (wa3) it15.next();
                                        if (wa3Var8.f15686 != 0 && (m9787 = wa3Var8.m9787(r91Var, i38)) > i39) {
                                            wa3Var2 = wa3Var8;
                                            i39 = m9787;
                                        }
                                        i38 = 1;
                                    }
                                    if (wa3Var2 != null) {
                                        m4974(cwVar6);
                                        m4978(i39);
                                        if (wa3Var == null || wa3Var2 != null) {
                                            if (cwVar4 == cwVar9) {
                                                if (max5 >= m4940() || max5 <= 0) {
                                                    max5 = m4940();
                                                } else {
                                                    m4975(max5);
                                                    this.f5228 = true;
                                                }
                                            }
                                            if (cwVar3 == cwVar9) {
                                                i4 = i2;
                                                if (i4 >= m4945() || i4 <= 0) {
                                                    i4 = m4945();
                                                } else {
                                                    m4978(i4);
                                                    this.f5229 = true;
                                                }
                                            } else {
                                                i4 = i2;
                                            }
                                            i5 = max5;
                                            z = true;
                                        }
                                    }
                                }
                                wa3Var2 = null;
                                if (wa3Var == null) {
                                }
                                if (cwVar4 == cwVar9) {
                                }
                                if (cwVar3 == cwVar9) {
                                }
                                i5 = max5;
                                z = true;
                            }
                        }
                        wa3Var = null;
                        int i382 = 1;
                        if (this.f4674[1] == cwVar9) {
                        }
                        wa3Var2 = null;
                        if (wa3Var == null) {
                        }
                        if (cwVar4 == cwVar9) {
                        }
                        if (cwVar3 == cwVar9) {
                        }
                        i5 = max5;
                        z = true;
                    }
                }
            }
        }
        i4 = i2;
        i5 = max5;
        z = false;
        boolean z14 = m5215(64) || m5215(128);
        r91Var.getClass();
        r91Var.f12823 = false;
        if (this.f5237 == 0 || !z14) {
            c = 1;
        } else {
            c = 1;
            r91Var.f12823 = true;
        }
        ArrayList arrayList23 = this.f5226;
        cw[] cwVarArr8 = this.f4674;
        boolean z15 = cwVarArr8[0] == cwVar9 || cwVarArr8[c] == cwVar9;
        this.f5235 = 0;
        this.f5234 = 0;
        int i40 = i3;
        for (int i41 = 0; i41 < i40; i41++) {
            dw dwVar12 = (dw) this.f5226.get(i41);
            if (dwVar12 instanceof ew) {
                ((ew) dwVar12).m5213();
            }
        }
        boolean m5215 = m5215(64);
        boolean z16 = z;
        int i42 = 0;
        boolean z17 = true;
        while (z17) {
            int i43 = i42 + 1;
            try {
                r91Var.m8793();
                z2 = z15;
            } catch (Exception e) {
                e = e;
                z2 = z15;
            }
            try {
                this.f5235 = 0;
                this.f5234 = 0;
                m4953(r91Var);
                for (int i44 = 0; i44 < i40; i44++) {
                    ((dw) this.f5226.get(i44)).m4953(r91Var);
                }
                m5217(r91Var);
                try {
                    WeakReference weakReference = this.f5232;
                    if (weakReference == null || weakReference.get() == null) {
                        cwVar = cwVar6;
                    } else {
                        dv dvVar6 = dvVar2;
                        try {
                            dvVar2 = dvVar6;
                            cwVar = cwVar6;
                            try {
                                r91Var.m8784(r91Var.m8779((dv) this.f5232.get()), r91Var.m8779(dvVar6), 0, 5);
                                this.f5232 = null;
                            } catch (Exception e2) {
                                e = e2;
                                z17 = true;
                                e.printStackTrace();
                                z3 = z16;
                                System.out.println("EXCEPTION : " + e);
                                if (z17) {
                                }
                                if (z2) {
                                }
                                max = Math.max(this.f4669, m4940());
                                if (max > m4940()) {
                                }
                                max2 = Math.max(this.f4700, m4945());
                                if (max2 > m4945()) {
                                }
                                if (!z3) {
                                }
                                if (i43 > 8) {
                                }
                                i42 = i43;
                                z15 = z2;
                                cwVar6 = cwVar;
                                z16 = z3;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            dvVar2 = dvVar6;
                            cwVar = cwVar6;
                            z17 = true;
                            e.printStackTrace();
                            z3 = z16;
                            System.out.println("EXCEPTION : " + e);
                            if (z17) {
                            }
                            if (z2) {
                            }
                            max = Math.max(this.f4669, m4940());
                            if (max > m4940()) {
                            }
                            max2 = Math.max(this.f4700, m4945());
                            if (max2 > m4945()) {
                            }
                            if (!z3) {
                            }
                            if (i43 > 8) {
                            }
                            i42 = i43;
                            z15 = z2;
                            cwVar6 = cwVar;
                            z16 = z3;
                        }
                    }
                    WeakReference weakReference2 = this.f5230;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        r91Var.m8784(r91Var.m8779(this.f4685), r91Var.m8779((dv) this.f5230.get()), 0, 5);
                        this.f5230 = null;
                    }
                    WeakReference weakReference3 = this.f5233;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        dv dvVar7 = dvVar;
                        try {
                            dvVar = dvVar7;
                            r91Var.m8784(r91Var.m8779((dv) this.f5233.get()), r91Var.m8779(dvVar7), 0, 5);
                            this.f5233 = null;
                        } catch (Exception e4) {
                            e = e4;
                            dvVar = dvVar7;
                            z17 = true;
                            e.printStackTrace();
                            z3 = z16;
                            System.out.println("EXCEPTION : " + e);
                            if (z17) {
                            }
                            if (z2) {
                                int i45 = 0;
                                int i46 = 0;
                                while (i6 < i40) {
                                }
                                max3 = Math.max(this.f4669, i46);
                                max4 = Math.max(this.f4700, i45);
                                if (cwVar4 == cwVar9) {
                                    m4975(max3);
                                    this.f4674[0] = cwVar9;
                                    z4 = true;
                                    z3 = true;
                                }
                                if (cwVar3 == cwVar9) {
                                    m4978(max4);
                                    this.f4674[1] = cwVar9;
                                    z4 = true;
                                    z3 = true;
                                }
                            }
                            max = Math.max(this.f4669, m4940());
                            if (max > m4940()) {
                            }
                            max2 = Math.max(this.f4700, m4945());
                            if (max2 > m4945()) {
                            }
                            if (!z3) {
                            }
                            if (i43 > 8) {
                            }
                            i42 = i43;
                            z15 = z2;
                            cwVar6 = cwVar;
                            z16 = z3;
                        }
                    }
                    WeakReference weakReference4 = this.f5231;
                    if (weakReference4 != null && weakReference4.get() != null) {
                        r91Var.m8784(r91Var.m8779(this.f4650), r91Var.m8779((dv) this.f5231.get()), 0, 5);
                        this.f5231 = null;
                    }
                    r91Var.m8781();
                    z3 = z16;
                    z17 = true;
                } catch (Exception e5) {
                    e = e5;
                }
            } catch (Exception e6) {
                e = e6;
                cwVar = cwVar6;
                e.printStackTrace();
                z3 = z16;
                System.out.println("EXCEPTION : " + e);
                if (z17) {
                }
                if (z2) {
                }
                max = Math.max(this.f4669, m4940());
                if (max > m4940()) {
                }
                max2 = Math.max(this.f4700, m4945());
                if (max2 > m4945()) {
                }
                if (!z3) {
                }
                if (i43 > 8) {
                }
                i42 = i43;
                z15 = z2;
                cwVar6 = cwVar;
                z16 = z3;
            }
            if (z17) {
                zArr[2] = false;
                boolean m52152 = m5215(64);
                mo4976(r91Var, m52152);
                int size6 = this.f5226.size();
                z4 = false;
                int i47 = 0;
                while (i47 < size6) {
                    dw dwVar13 = (dw) this.f5226.get(i47);
                    dwVar13.mo4976(r91Var, m52152);
                    boolean z18 = m52152;
                    int i48 = size6;
                    if (dwVar13.f4646 != -1 || dwVar13.f4643 != -1) {
                        z4 = true;
                    }
                    i47++;
                    m52152 = z18;
                    size6 = i48;
                }
            } else {
                mo4976(r91Var, m5215);
                for (int i49 = 0; i49 < i40; i49++) {
                    ((dw) this.f5226.get(i49)).mo4976(r91Var, m5215);
                }
                z4 = false;
            }
            if (z2 && i43 < 8 && zArr[2]) {
                int i452 = 0;
                int i462 = 0;
                for (i6 = 0; i6 < i40; i6++) {
                    dw dwVar14 = (dw) this.f5226.get(i6);
                    i462 = Math.max(i462, dwVar14.m4940() + dwVar14.f4670);
                    i452 = Math.max(i452, dwVar14.m4945() + dwVar14.f4671);
                }
                max3 = Math.max(this.f4669, i462);
                max4 = Math.max(this.f4700, i452);
                if (cwVar4 == cwVar9 && m4940() < max3) {
                    m4975(max3);
                    this.f4674[0] = cwVar9;
                    z4 = true;
                    z3 = true;
                }
                if (cwVar3 == cwVar9 && m4945() < max4) {
                    m4978(max4);
                    this.f4674[1] = cwVar9;
                    z4 = true;
                    z3 = true;
                }
            }
            max = Math.max(this.f4669, m4940());
            if (max > m4940()) {
                m4975(max);
                this.f4674[0] = cwVar;
                z4 = true;
                z3 = true;
            }
            max2 = Math.max(this.f4700, m4945());
            if (max2 > m4945()) {
                m4978(max2);
                r15 = 1;
                this.f4674[1] = cwVar;
                z4 = true;
                z3 = true;
            } else {
                r15 = 1;
            }
            if (!z3) {
                if (this.f4674[0] == cwVar9 && i5 > 0 && m4940() > i5) {
                    this.f5228 = r15;
                    this.f4674[0] = cwVar;
                    m4975(i5);
                    z4 = r15;
                    z3 = z4;
                }
                if (this.f4674[r15] == cwVar9 && i4 > 0 && m4945() > i4) {
                    this.f5229 = r15;
                    this.f4674[r15] = cwVar;
                    m4978(i4);
                    z4 = true;
                    z3 = true;
                }
            }
            z17 = i43 > 8 ? false : z4;
            i42 = i43;
            z15 = z2;
            cwVar6 = cwVar;
            z16 = z3;
        }
        boolean z19 = z16;
        this.f5226 = arrayList23;
        if (z19) {
            cw[] cwVarArr9 = this.f4674;
            cwVarArr9[0] = cwVar4;
            cwVarArr9[1] = cwVar3;
        }
        mo4961(r91Var.f12811);
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final boolean m5214(int i2, boolean z) {
        boolean z2;
        cw cwVar;
        e70 e70Var;
        int m4945;
        c30 c30Var = this.f5245;
        ArrayList arrayList = (ArrayList) c30Var.f3541;
        ew ewVar = (ew) c30Var.f3542;
        boolean z3 = false;
        cw m4944 = ewVar.m4944(0);
        cw m49442 = ewVar.m4944(1);
        int m4941 = ewVar.m4941();
        int m4971 = ewVar.m4971();
        cw cwVar2 = cw.f3898;
        if (z && (m4944 == (cwVar = cw.f3899) || m49442 == cwVar)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                xa3 xa3Var = (xa3) it.next();
                if (xa3Var.f16163 == i2 && !xa3Var.mo3662()) {
                    z = false;
                    break;
                }
            }
            if (i2 == 0) {
                if (z && m4944 == cwVar) {
                    ewVar.m4977(cwVar2);
                    ewVar.m4975(c30Var.m3898(ewVar, 0));
                    e70Var = ewVar.f4642.f16162;
                    m4945 = ewVar.m4940();
                    e70Var.mo4196(m4945);
                }
            } else if (z && m49442 == cwVar) {
                ewVar.m4974(cwVar2);
                ewVar.m4978(c30Var.m3898(ewVar, 1));
                e70Var = ewVar.f4640.f16162;
                m4945 = ewVar.m4945();
                e70Var.mo4196(m4945);
            }
        }
        cw[] cwVarArr = ewVar.f4674;
        cw cwVar3 = cw.f3900;
        if (i2 == 0) {
            cw cwVar4 = cwVarArr[0];
            if (cwVar4 == cwVar2 || cwVar4 == cwVar3) {
                int m4940 = ewVar.m4940() + m4941;
                ewVar.f4642.f16165.mo4196(m4940);
                ewVar.f4642.f16162.mo4196(m4940 - m4941);
                z2 = true;
            }
            z2 = false;
        } else {
            cw cwVar5 = cwVarArr[1];
            if (cwVar5 == cwVar2 || cwVar5 == cwVar3) {
                int m49452 = ewVar.m4945() + m4971;
                ewVar.f4640.f16165.mo4196(m49452);
                ewVar.f4640.f16162.mo4196(m49452 - m4971);
                z2 = true;
            }
            z2 = false;
        }
        c30Var.m3899();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            xa3 xa3Var2 = (xa3) it2.next();
            if (xa3Var2.f16163 == i2 && (xa3Var2.f16169 != ewVar || xa3Var2.f16167)) {
                xa3Var2.mo3663();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z3 = true;
                break;
            }
            xa3 xa3Var3 = (xa3) it3.next();
            if (xa3Var3.f16163 == i2 && (z2 || xa3Var3.f16169 != ewVar)) {
                if (!xa3Var3.f16168.f4034) {
                    break;
                }
                if (!xa3Var3.f16165.f4034) {
                    break;
                }
                if (!(xa3Var3 instanceof no) && !xa3Var3.f16162.f4034) {
                    break;
                }
            }
        }
        ewVar.m4977(m4944);
        ewVar.m4974(m49442);
        return z3;
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final boolean m5215(int i2) {
        return (this.f5237 & i2) == i2;
    }

    @Override // i.dw
    /* renamed from: ۦۘۢ */
    public final void mo4973(boolean z, boolean z2) {
        super.mo4973(z, z2);
        int size = this.f5226.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((dw) this.f5226.get(i2)).mo4973(z, z2);
        }
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final void m5216(dw dwVar, int i2) {
        if (i2 == 0) {
            int i3 = this.f5235 + 1;
            mo[] moVarArr = this.f5236;
            int length = moVarArr.length;
            if (i3 >= length) {
                moVarArr = (mo[]) Arrays.copyOf(moVarArr, length << 1);
                this.f5236 = moVarArr;
            }
            int i4 = this.f5235;
            moVarArr[i4] = new mo(dwVar, 0, this.f5239);
            this.f5235 = i4 + 1;
            return;
        }
        if (i2 == 1) {
            int i5 = this.f5234 + 1;
            mo[] moVarArr2 = this.f5238;
            int length2 = moVarArr2.length;
            if (i5 >= length2) {
                moVarArr2 = (mo[]) Arrays.copyOf(moVarArr2, length2 << 1);
                this.f5238 = moVarArr2;
            }
            int i6 = this.f5234;
            moVarArr2[i6] = new mo(dwVar, 1, this.f5239);
            this.f5234 = i6 + 1;
        }
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final void m5217(r91 r91Var) {
        ew ewVar;
        r91 r91Var2;
        boolean m5215 = m5215(64);
        mo4954(r91Var, m5215);
        int size = this.f5226.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            dw dwVar = (dw) this.f5226.get(i2);
            boolean[] zArr = dwVar.f4682;
            zArr[0] = false;
            zArr[1] = false;
            if (dwVar instanceof gg) {
                z = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                dw dwVar2 = (dw) this.f5226.get(i3);
                if (dwVar2 instanceof gg) {
                    gg ggVar = (gg) dwVar2;
                    for (int i4 = 0; i4 < ggVar.f8571; i4++) {
                        dw dwVar3 = ggVar.f8570[i4];
                        if (ggVar.f6169 || dwVar3.mo4956()) {
                            int i5 = ggVar.f6171;
                            if (i5 == 0 || i5 == 1) {
                                dwVar3.f4682[0] = true;
                            } else if (i5 == 2 || i5 == 3) {
                                dwVar3.f4682[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f5246;
        hashSet.clear();
        for (int i6 = 0; i6 < size; i6++) {
            dw dwVar4 = (dw) this.f5226.get(i6);
            dwVar4.getClass();
            if (dwVar4 instanceof i93) {
                hashSet.add(dwVar4);
            } else if (dwVar4 instanceof ps0) {
                dwVar4.mo4954(r91Var, m5215);
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                i93 i93Var = (i93) ((dw) it.next());
                for (int i7 = 0; i7 < i93Var.f8571; i7++) {
                    if (hashSet.contains(i93Var.f8570[i7])) {
                        i93Var.mo4954(r91Var, m5215);
                        hashSet.remove(i93Var);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((dw) it2.next()).mo4954(r91Var, m5215);
                }
                hashSet.clear();
            }
        }
        boolean z2 = r91.f12810;
        cw cwVar = cw.f3899;
        if (z2) {
            HashSet hashSet2 = new HashSet();
            for (int i8 = 0; i8 < size; i8++) {
                dw dwVar5 = (dw) this.f5226.get(i8);
                dwVar5.getClass();
                if (!(dwVar5 instanceof i93) && !(dwVar5 instanceof ps0)) {
                    hashSet2.add(dwVar5);
                }
            }
            ewVar = this;
            r91Var2 = r91Var;
            ewVar.m4955(this, r91Var2, hashSet2, this.f4674[0] == cwVar ? 0 : 1, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                dw dwVar6 = (dw) it3.next();
                bd3.m3740(ewVar, r91Var2, dwVar6);
                dwVar6.mo4954(r91Var2, m5215);
            }
        } else {
            ewVar = this;
            r91Var2 = r91Var;
            for (int i9 = 0; i9 < size; i9++) {
                dw dwVar7 = (dw) ewVar.f5226.get(i9);
                if (dwVar7 instanceof ew) {
                    cw[] cwVarArr = dwVar7.f4674;
                    cw cwVar2 = cwVarArr[0];
                    cw cwVar3 = cwVarArr[1];
                    cw cwVar4 = cw.f3898;
                    if (cwVar2 == cwVar) {
                        dwVar7.m4977(cwVar4);
                    }
                    if (cwVar3 == cwVar) {
                        dwVar7.m4974(cwVar4);
                    }
                    dwVar7.mo4954(r91Var2, m5215);
                    if (cwVar2 == cwVar) {
                        dwVar7.m4977(cwVar2);
                    }
                    if (cwVar3 == cwVar) {
                        dwVar7.m4974(cwVar3);
                    }
                } else {
                    bd3.m3740(ewVar, r91Var2, dwVar7);
                    if (!(dwVar7 instanceof i93) && !(dwVar7 instanceof ps0)) {
                        dwVar7.mo4954(r91Var2, m5215);
                    }
                }
            }
        }
        if (ewVar.f5235 > 0) {
            gi.m5583(ewVar, r91Var2, null, 0);
        }
        if (ewVar.f5234 > 0) {
            gi.m5583(ewVar, r91Var2, null, 1);
        }
    }
}
