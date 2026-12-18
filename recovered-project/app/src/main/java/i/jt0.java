package i;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jt0 extends xa3 {
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m6350(d30 d30Var) {
        d30 d30Var2 = this.f16168;
        d30Var2.f4028.add(d30Var);
        d30Var.f4029.add(d30Var2);
    }

    @Override // i.xa3
    /* renamed from: ۦۖۚ */
    public final boolean mo3662() {
        return false;
    }

    @Override // i.xa3
    /* renamed from: ۦۖ۠ */
    public final void mo3663() {
        dw dwVar = this.f16169;
        if (dwVar instanceof gg) {
            int i2 = ((gg) dwVar).f6171;
            d30 d30Var = this.f16168;
            if (i2 == 0 || i2 == 1) {
                dwVar.f4670 = d30Var.f4035;
            } else {
                dwVar.f4671 = d30Var.f4035;
            }
        }
    }

    @Override // i.xa3
    /* renamed from: ۦۖۡ */
    public final void mo3664() {
        this.f16171 = null;
        this.f16168.m4198();
    }

    @Override // i.xa3
    /* renamed from: ۦۖۢ */
    public final void mo3665() {
        xa3 xa3Var;
        dw dwVar = this.f16169;
        if (dwVar instanceof gg) {
            d30 d30Var = this.f16168;
            d30Var.f4037 = true;
            ArrayList arrayList = d30Var.f4029;
            gg ggVar = (gg) dwVar;
            int i2 = ggVar.f6171;
            boolean z = ggVar.f6169;
            int i3 = 0;
            if (i2 == 0) {
                d30Var.f4030 = 4;
                while (i3 < ggVar.f8571) {
                    dw dwVar2 = ggVar.f8570[i3];
                    if (z || dwVar2.f4695 != 8) {
                        d30 d30Var2 = dwVar2.f4642.f16168;
                        d30Var2.f4028.add(d30Var);
                        arrayList.add(d30Var2);
                    }
                    i3++;
                }
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        d30Var.f4030 = 6;
                        while (i3 < ggVar.f8571) {
                            dw dwVar3 = ggVar.f8570[i3];
                            if (z || dwVar3.f4695 != 8) {
                                d30 d30Var3 = dwVar3.f4640.f16168;
                                d30Var3.f4028.add(d30Var);
                                arrayList.add(d30Var3);
                            }
                            i3++;
                        }
                    } else {
                        if (i2 != 3) {
                            return;
                        }
                        d30Var.f4030 = 7;
                        while (i3 < ggVar.f8571) {
                            dw dwVar4 = ggVar.f8570[i3];
                            if (z || dwVar4.f4695 != 8) {
                                d30 d30Var4 = dwVar4.f4640.f16165;
                                d30Var4.f4028.add(d30Var);
                                arrayList.add(d30Var4);
                            }
                            i3++;
                        }
                    }
                    m6350(this.f16169.f4640.f16168);
                    xa3Var = this.f16169.f4640;
                    m6350(xa3Var.f16165);
                }
                d30Var.f4030 = 5;
                while (i3 < ggVar.f8571) {
                    dw dwVar5 = ggVar.f8570[i3];
                    if (z || dwVar5.f4695 != 8) {
                        d30 d30Var5 = dwVar5.f4642.f16165;
                        d30Var5.f4028.add(d30Var);
                        arrayList.add(d30Var5);
                    }
                    i3++;
                }
            }
            m6350(this.f16169.f4642.f16168);
            xa3Var = this.f16169.f4642;
            m6350(xa3Var.f16165);
        }
    }

    @Override // i.x20
    /* renamed from: ۦۖ۫ */
    public final void mo3666(x20 x20Var) {
        gg ggVar = (gg) this.f16169;
        int i2 = ggVar.f6171;
        d30 d30Var = this.f16168;
        Iterator it = d30Var.f4029.iterator();
        int i3 = 0;
        int i4 = -1;
        while (it.hasNext()) {
            int i5 = ((d30) it.next()).f4035;
            if (i4 == -1 || i5 < i4) {
                i4 = i5;
            }
            if (i3 < i5) {
                i3 = i5;
            }
        }
        if (i2 == 0 || i2 == 2) {
            d30Var.mo4196(i4 + ggVar.f6170);
        } else {
            d30Var.mo4196(i3 + ggVar.f6170);
        }
    }
}
