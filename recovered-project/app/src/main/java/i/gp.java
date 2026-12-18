package i;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class gp implements wq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final kx f6267;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f6268;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final al f6269;

    public gp(kx kxVar, int i2, al alVar) {
        this.f6267 = kxVar;
        this.f6268 = i2;
        this.f6269 = alVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        vf0 vf0Var = vf0.f15229;
        kx kxVar = this.f6267;
        if (kxVar != vf0Var) {
            arrayList.add("context=" + kxVar);
        }
        int i2 = this.f6268;
        if (i2 != -3) {
            arrayList.add("capacity=" + i2);
        }
        al alVar = al.f2770;
        al alVar2 = this.f6269;
        if (alVar2 != alVar) {
            arrayList.add("onBufferOverflow=" + alVar2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return zw1.m10446(sb, lr.m6817(arrayList, ", ", null, null, null, 62), ']');
    }

    /* renamed from: ۦۖۢ */
    public abstract gp mo5180(kx kxVar, int i2, al alVar);

    @Override // i.ul0
    /* renamed from: ۦۖۨ */
    public Object mo3458(wl0 wl0Var, bx bxVar) {
        fp fpVar = new fp(wl0Var, this, null, 0);
        ac2 ac2Var = new ac2(bxVar, bxVar.getContext());
        Object m5611 = gi.m5611(ac2Var, true, ac2Var, fpVar);
        return m5611 != ux.f14912 ? zw2.f17509 : m5611;
    }

    @Override // i.wq0
    /* renamed from: ۦۖ۫ */
    public final ul0 mo3459(kx kxVar, int i2, al alVar) {
        kx kxVar2 = this.f6267;
        kx mo5989 = kxVar.mo5989(kxVar2);
        al alVar2 = al.f2770;
        al alVar3 = this.f6269;
        int i3 = this.f6268;
        if (alVar == alVar2) {
            if (i3 != -3) {
                if (i2 != -3) {
                    if (i3 != -2) {
                        if (i2 != -2) {
                            i2 += i3;
                            if (i2 < 0) {
                                i2 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i2 = i3;
            }
            alVar = alVar3;
        }
        return (y21.m9980(mo5989, kxVar2) && i2 == i3 && alVar == alVar3) ? this : mo5180(mo5989, i2, alVar);
    }

    /* renamed from: ۦۖ۬ */
    public abstract Object mo5181(qy1 qy1Var, bx bxVar);
}
