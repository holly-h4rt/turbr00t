package i;

import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gg extends kt0 {

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public int f6171 = 0;

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public boolean f6169 = true;

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public int f6170 = 0;

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public boolean f6168 = false;

    @Override // i.dw
    public final boolean O() {
        return this.f6168;
    }

    @Override // i.dw
    public final String toString() {
        String m9757 = vs1.m9757(new StringBuilder("[Barrier] "), this.f4699, " {");
        for (int i2 = 0; i2 < this.f8571; i2++) {
            dw dwVar = this.f8570[i2];
            if (i2 > 0) {
                m9757 = m9757.concat(", ");
            }
            StringBuilder m10436 = zw1.m10436(m9757);
            m10436.append(dwVar.f4699);
            m9757 = m10436.toString();
        }
        return m9757.concat("}");
    }

    @Override // i.kt0, i.dw
    /* renamed from: ۦۖۦ */
    public final void mo4952(dw dwVar, HashMap hashMap) {
        super.mo4952(dwVar, hashMap);
        gg ggVar = (gg) dwVar;
        this.f6171 = ggVar.f6171;
        this.f6169 = ggVar.f6169;
        this.f6170 = ggVar.f6170;
    }

    @Override // i.dw
    /* renamed from: ۦۖۨ */
    public final void mo4954(r91 r91Var, boolean z) {
        boolean z2;
        eg2 eg2Var;
        dv dvVar;
        int i2;
        eg2 eg2Var2;
        int i3;
        dv[] dvVarArr = this.f4683;
        dv dvVar2 = this.f4651;
        dvVarArr[0] = dvVar2;
        dv dvVar3 = this.f4652;
        int i4 = 2;
        dvVarArr[2] = dvVar3;
        dv dvVar4 = this.f4650;
        dvVarArr[1] = dvVar4;
        dv dvVar5 = this.f4685;
        dvVarArr[3] = dvVar5;
        for (dv dvVar6 : dvVarArr) {
            dvVar6.f4623 = r91Var.m8779(dvVar6);
        }
        int i5 = this.f6171;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        dv dvVar7 = dvVarArr[i5];
        if (!this.f6168) {
            m5541();
        }
        if (this.f6168) {
            this.f6168 = false;
            int i6 = this.f6171;
            if (i6 == 0 || i6 == 1) {
                r91Var.m8785(dvVar2.f4623, this.f4670);
                eg2Var2 = dvVar4.f4623;
                i3 = this.f4670;
            } else {
                if (i6 != 2 && i6 != 3) {
                    return;
                }
                r91Var.m8785(dvVar3.f4623, this.f4671);
                eg2Var2 = dvVar5.f4623;
                i3 = this.f4671;
            }
            r91Var.m8785(eg2Var2, i3);
            return;
        }
        for (int i7 = 0; i7 < this.f8571; i7++) {
            dw dwVar = this.f8570[i7];
            if (this.f6169 || dwVar.mo4956()) {
                int i8 = this.f6171;
                cw cwVar = cw.f3901;
                if (((i8 == 0 || i8 == 1) && dwVar.f4674[0] == cwVar && dwVar.f4651.f4621 != null && dwVar.f4650.f4621 != null) || ((i8 == 2 || i8 == 3) && dwVar.f4674[1] == cwVar && dwVar.f4652.f4621 != null && dwVar.f4685.f4621 != null)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        boolean z3 = dvVar2.m4931() || dvVar4.m4931();
        boolean z4 = dvVar3.m4931() || dvVar5.m4931();
        int i9 = (z2 || !(((i2 = this.f6171) == 0 && z3) || ((i2 == 2 && z4) || ((i2 == 1 && z3) || (i2 == 3 && z4))))) ? 4 : 5;
        int i10 = 0;
        while (i10 < this.f8571) {
            dw dwVar2 = this.f8570[i10];
            if (this.f6169 || dwVar2.mo4956()) {
                eg2 m8779 = r91Var.m8779(dwVar2.f4683[this.f6171]);
                dv[] dvVarArr2 = dwVar2.f4683;
                int i11 = this.f6171;
                dv dvVar8 = dvVarArr2[i11];
                dvVar8.f4623 = m8779;
                dv dvVar9 = dvVar8.f4621;
                int i12 = (dvVar9 == null || dvVar9.f4622 != this) ? 0 : dvVar8.f4624;
                if (i11 == 0 || i11 == i4) {
                    eg2 eg2Var3 = dvVar7.f4623;
                    int i13 = this.f6170 - i12;
                    ba m8780 = r91Var.m8780();
                    eg2 m8778 = r91Var.m8778();
                    m8778.f5035 = 0;
                    m8780.m3718(eg2Var3, m8779, m8778, i13);
                    r91Var.m8792(m8780);
                } else {
                    eg2 eg2Var4 = dvVar7.f4623;
                    int i14 = this.f6170 + i12;
                    ba m87802 = r91Var.m8780();
                    eg2 m87782 = r91Var.m8778();
                    m87782.f5035 = 0;
                    m87802.m3716(eg2Var4, m8779, m87782, i14);
                    r91Var.m8792(m87802);
                }
                r91Var.m8783(dvVar7.f4623, m8779, this.f6170 + i12, i9);
            }
            i10++;
            i4 = 2;
        }
        int i15 = this.f6171;
        if (i15 == 0) {
            r91Var.m8783(dvVar4.f4623, dvVar2.f4623, 0, 8);
            r91Var.m8783(dvVar2.f4623, this.f4672.f4650.f4623, 0, 4);
            eg2Var = dvVar2.f4623;
            dvVar = this.f4672.f4651;
        } else if (i15 == 1) {
            r91Var.m8783(dvVar2.f4623, dvVar4.f4623, 0, 8);
            r91Var.m8783(dvVar2.f4623, this.f4672.f4651.f4623, 0, 4);
            eg2Var = dvVar2.f4623;
            dvVar = this.f4672.f4650;
        } else if (i15 == 2) {
            r91Var.m8783(dvVar5.f4623, dvVar3.f4623, 0, 8);
            r91Var.m8783(dvVar3.f4623, this.f4672.f4685.f4623, 0, 4);
            eg2Var = dvVar3.f4623;
            dvVar = this.f4672.f4652;
        } else {
            if (i15 != 3) {
                return;
            }
            r91Var.m8783(dvVar3.f4623, dvVar5.f4623, 0, 8);
            r91Var.m8783(dvVar3.f4623, this.f4672.f4652.f4623, 0, 4);
            eg2Var = dvVar3.f4623;
            dvVar = this.f4672.f4685;
        }
        r91Var.m8783(eg2Var, dvVar.f4623, 0, 0);
    }

    @Override // i.dw
    /* renamed from: ۦۖ۬ */
    public final boolean mo4956() {
        return true;
    }

    @Override // i.dw
    /* renamed from: ۦۗۦ */
    public final boolean mo4968() {
        return this.f6168;
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final boolean m5541() {
        int i2;
        dv mo4951;
        dv mo49512;
        dv mo49513;
        int i3;
        int i4;
        boolean z = true;
        int i5 = 0;
        while (true) {
            i2 = this.f8571;
            if (i5 >= i2) {
                break;
            }
            dw dwVar = this.f8570[i5];
            if ((this.f6169 || dwVar.mo4956()) && ((((i3 = this.f6171) == 0 || i3 == 1) && !dwVar.O()) || (((i4 = this.f6171) == 2 || i4 == 3) && !dwVar.mo4968()))) {
                z = false;
            }
            i5++;
        }
        if (!z || i2 <= 0) {
            return false;
        }
        int i6 = 0;
        boolean z2 = false;
        for (int i7 = 0; i7 < this.f8571; i7++) {
            dw dwVar2 = this.f8570[i7];
            if (this.f6169 || dwVar2.mo4956()) {
                if (!z2) {
                    int i8 = this.f6171;
                    if (i8 == 0) {
                        mo49513 = dwVar2.mo4951(2);
                    } else if (i8 == 1) {
                        mo49513 = dwVar2.mo4951(4);
                    } else if (i8 == 2) {
                        mo49513 = dwVar2.mo4951(3);
                    } else {
                        if (i8 == 3) {
                            mo49513 = dwVar2.mo4951(5);
                        }
                        z2 = true;
                    }
                    i6 = mo49513.m4928();
                    z2 = true;
                }
                int i9 = this.f6171;
                if (i9 == 0) {
                    mo49512 = dwVar2.mo4951(2);
                } else {
                    if (i9 == 1) {
                        mo4951 = dwVar2.mo4951(4);
                    } else if (i9 == 2) {
                        mo49512 = dwVar2.mo4951(3);
                    } else if (i9 == 3) {
                        mo4951 = dwVar2.mo4951(5);
                    }
                    i6 = Math.max(i6, mo4951.m4928());
                }
                i6 = Math.min(i6, mo49512.m4928());
            }
        }
        int i10 = i6 + this.f6170;
        int i11 = this.f6171;
        if (i11 == 0 || i11 == 1) {
            m4959(i10, i10);
        } else {
            m4957(i10, i10);
        }
        this.f6168 = true;
        return true;
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final int m5542() {
        int i2 = this.f6171;
        if (i2 == 0 || i2 == 1) {
            return 0;
        }
        return (i2 == 2 || i2 == 3) ? 1 : -1;
    }
}
