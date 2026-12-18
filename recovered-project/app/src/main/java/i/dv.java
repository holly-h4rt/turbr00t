package i;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dv {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f4620;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public dv f4621;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final dw f4622;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public eg2 f4623;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f4626;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f4628;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public HashSet f4627 = null;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f4624 = 0;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f4625 = Integer.MIN_VALUE;

    public dv(dw dwVar, int i2) {
        this.f4622 = dwVar;
        this.f4620 = i2;
    }

    public final String toString() {
        return this.f4622.f4699 + ":" + vs1.m9754(this.f4620);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m4924() {
        eg2 eg2Var = this.f4623;
        if (eg2Var == null) {
            this.f4623 = new eg2(1);
        } else {
            eg2Var.m5131();
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m4925(int i2) {
        this.f4626 = i2;
        this.f4628 = true;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int m4926() {
        dv dvVar;
        if (this.f4622.f4695 == 8) {
            return 0;
        }
        int i2 = this.f4625;
        return (i2 == Integer.MIN_VALUE || (dvVar = this.f4621) == null || dvVar.f4622.f4695 != 8) ? this.f4624 : i2;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final dv m4927() {
        int i2 = this.f4620;
        int m9748 = vs1.m9748(i2);
        dw dwVar = this.f4622;
        switch (m9748) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return dwVar.f4650;
            case 2:
                return dwVar.f4685;
            case 3:
                return dwVar.f4651;
            case 4:
                return dwVar.f4652;
            default:
                jk.m6315(vs1.m9754(i2));
                return null;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int m4928() {
        if (this.f4628) {
            return this.f4626;
        }
        return 0;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m4929(dv dvVar) {
        boolean z;
        if (dvVar == null) {
            return false;
        }
        dw dwVar = dvVar.f4622;
        int i2 = dvVar.f4620;
        int i3 = this.f4620;
        if (i2 != i3) {
            switch (vs1.m9748(i3)) {
                case 0:
                case 7:
                case 8:
                    return false;
                case 1:
                case 3:
                    z = i2 == 2 || i2 == 4;
                    if (dwVar instanceof ps0) {
                        if (!z && i2 != 8) {
                            return false;
                        }
                    }
                    return z;
                case 2:
                case 4:
                    z = i2 == 3 || i2 == 5;
                    if (dwVar instanceof ps0) {
                        if (!z && i2 != 9) {
                            return false;
                        }
                    }
                    return z;
                case 5:
                    if (i2 == 2 || i2 == 4) {
                        return false;
                    }
                    break;
                case 6:
                    if (i2 == 6 || i2 == 8 || i2 == 9) {
                        return false;
                    }
                    break;
                default:
                    jk.m6315(vs1.m9754(i3));
                    return false;
            }
        } else if (i3 == 6 && (!dwVar.f4656 || !this.f4622.f4656)) {
            return false;
        }
        return true;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m4930() {
        HashSet hashSet;
        dv dvVar = this.f4621;
        if (dvVar != null && (hashSet = dvVar.f4627) != null) {
            hashSet.remove(this);
            if (this.f4621.f4627.size() == 0) {
                this.f4621.f4627 = null;
            }
        }
        this.f4627 = null;
        this.f4621 = null;
        this.f4624 = 0;
        this.f4625 = Integer.MIN_VALUE;
        this.f4628 = false;
        this.f4626 = 0;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m4931() {
        HashSet hashSet = this.f4627;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((dv) it.next()).m4927().m4932()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean m4932() {
        return this.f4621 != null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m4933(dv dvVar, int i2, int i3, boolean z) {
        if (dvVar == null) {
            m4930();
            return true;
        }
        if (!z && !m4929(dvVar)) {
            return false;
        }
        this.f4621 = dvVar;
        if (dvVar.f4627 == null) {
            dvVar.f4627 = new HashSet();
        }
        HashSet hashSet = this.f4621.f4627;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f4624 = i2;
        this.f4625 = i3;
        return true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m4934(dv dvVar, int i2) {
        m4933(dvVar, i2, Integer.MIN_VALUE, false);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m4935(int i2, wa3 wa3Var, ArrayList arrayList) {
        HashSet hashSet = this.f4627;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ji.m6270(((dv) it.next()).f4622, i2, arrayList, wa3Var);
            }
        }
    }
}
