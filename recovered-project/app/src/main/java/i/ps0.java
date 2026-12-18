package i;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ps0 extends dw {

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public boolean f11806;

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public float f11804 = -1.0f;

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public int f11805 = -1;

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public int f11809 = -1;

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public dv f11807 = this.f4652;

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public int f11808 = 0;

    public ps0() {
        this.f4681.clear();
        this.f4681.add(this.f11807);
        int length = this.f4683.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f4683[i2] = this.f11807;
        }
    }

    @Override // i.dw
    public final boolean O() {
        return this.f11806;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0012, code lost:
    
        if (r2.f11808 == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return r2.f11807;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0017, code lost:
    
        if (r2.f11808 == 1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r3 == 4) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        return null;
     */
    @Override // i.dw
    /* renamed from: ۦۖۥ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dv mo4951(int i2) {
        int m9748 = vs1.m9748(i2);
        if (m9748 != 1) {
            if (m9748 != 2) {
                if (m9748 != 3) {
                }
            }
        }
    }

    @Override // i.dw
    /* renamed from: ۦۖۦ */
    public final void mo4952(dw dwVar, HashMap hashMap) {
        super.mo4952(dwVar, hashMap);
        ps0 ps0Var = (ps0) dwVar;
        this.f11804 = ps0Var.f11804;
        this.f11805 = ps0Var.f11805;
        this.f11809 = ps0Var.f11809;
        m8244(ps0Var.f11808);
    }

    @Override // i.dw
    /* renamed from: ۦۖۨ */
    public final void mo4954(r91 r91Var, boolean z) {
        ew ewVar = (ew) this.f4672;
        if (ewVar != null) {
            Object mo4951 = ewVar.mo4951(2);
            Object mo49512 = ewVar.mo4951(4);
            dw dwVar = this.f4672;
            cw cwVar = cw.f3899;
            boolean z2 = dwVar != null && dwVar.f4674[0] == cwVar;
            if (this.f11808 == 0) {
                mo4951 = ewVar.mo4951(3);
                mo49512 = ewVar.mo4951(5);
                dw dwVar2 = this.f4672;
                z2 = dwVar2 != null && dwVar2.f4674[1] == cwVar;
            }
            if (this.f11806) {
                dv dvVar = this.f11807;
                if (dvVar.f4628) {
                    eg2 m8779 = r91Var.m8779(dvVar);
                    r91Var.m8785(m8779, this.f11807.m4928());
                    if (this.f11805 != -1) {
                        if (z2) {
                            r91Var.m8784(r91Var.m8779(mo49512), m8779, 0, 5);
                        }
                    } else if (this.f11809 != -1 && z2) {
                        eg2 m87792 = r91Var.m8779(mo49512);
                        r91Var.m8784(m8779, r91Var.m8779(mo4951), 0, 5);
                        r91Var.m8784(m87792, m8779, 0, 5);
                    }
                    this.f11806 = false;
                    return;
                }
            }
            if (this.f11805 != -1) {
                eg2 m87793 = r91Var.m8779(this.f11807);
                r91Var.m8783(m87793, r91Var.m8779(mo4951), this.f11805, 8);
                if (z2) {
                    r91Var.m8784(r91Var.m8779(mo49512), m87793, 0, 5);
                    return;
                }
                return;
            }
            if (this.f11809 != -1) {
                eg2 m87794 = r91Var.m8779(this.f11807);
                eg2 m87795 = r91Var.m8779(mo49512);
                r91Var.m8783(m87794, m87795, -this.f11809, 8);
                if (z2) {
                    r91Var.m8784(m87794, r91Var.m8779(mo4951), 0, 5);
                    r91Var.m8784(m87795, m87794, 0, 5);
                    return;
                }
                return;
            }
            if (this.f11804 != -1.0f) {
                eg2 m87796 = r91Var.m8779(this.f11807);
                eg2 m87797 = r91Var.m8779(mo49512);
                float f = this.f11804;
                ba m8780 = r91Var.m8780();
                m8780.f3093.m9457(m87796, -1.0f);
                m8780.f3093.m9457(m87797, f);
                r91Var.m8792(m8780);
            }
        }
    }

    @Override // i.dw
    /* renamed from: ۦۖ۬ */
    public final boolean mo4956() {
        return true;
    }

    @Override // i.dw
    /* renamed from: ۦۗۦ */
    public final boolean mo4968() {
        return this.f11806;
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final void m8243(int i2) {
        this.f11807.m4925(i2);
        this.f11806 = true;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final void m8244(int i2) {
        if (this.f11808 != i2) {
            this.f11808 = i2;
            ArrayList arrayList = this.f4681;
            arrayList.clear();
            dv dvVar = this.f11808 == 1 ? this.f4651 : this.f4652;
            this.f11807 = dvVar;
            arrayList.add(dvVar);
            dv[] dvVarArr = this.f4683;
            int length = dvVarArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                dvVarArr[i3] = this.f11807;
            }
        }
    }

    @Override // i.dw
    /* renamed from: ۦۘۨ */
    public final void mo4976(r91 r91Var, boolean z) {
        if (this.f4672 != null) {
            dv dvVar = this.f11807;
            r91Var.getClass();
            int m8774 = r91.m8774(dvVar);
            if (this.f11808 == 1) {
                this.f4670 = m8774;
                this.f4671 = 0;
                m4978(this.f4672.m4945());
                m4975(0);
                return;
            }
            this.f4670 = 0;
            this.f4671 = m8774;
            m4975(this.f4672.m4940());
            m4978(0);
        }
    }
}
