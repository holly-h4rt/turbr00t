package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wz extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15951;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ Object f15952;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f15953;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wz(Object obj, bx bxVar, int i2) {
        super(2, bxVar);
        this.f15951 = i2;
        this.f15953 = obj;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        wz wzVar;
        int i2 = this.f15951;
        Object obj2 = this.f15953;
        if (i2 != 0) {
            int i3 = 1;
            if (i2 != 1) {
                wzVar = i2 != 2 ? new wz((Set) obj2, bxVar, 3) : new wz((oq0) obj2, bxVar, 2);
            } else {
                wzVar = new wz((f81) obj2, bxVar, i3);
            }
        } else {
            wzVar = new wz((wh2) obj2, bxVar, 0);
        }
        wzVar.f15952 = obj;
        return wzVar;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        int i2 = this.f15951;
        zw2 zw2Var = zw2.f17509;
        if (i2 == 0) {
            obj3 = (wh2) obj;
        } else {
            if (i2 == 1) {
                ((wz) create((tx) obj, (bx) obj2)).invokeSuspend(zw2Var);
                return zw2Var;
            }
            obj3 = i2 != 2 ? (ox1) obj : (tx) obj;
        }
        return ((wz) create(obj3, (bx) obj2)).invokeSuspend(zw2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00fa, code lost:
    
        if (r6.f15783 <= ((i.wh2) r1).f15783) goto L52;
     */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f15951;
        Object obj2 = this.f15953;
        boolean z = true;
        qk0.m8597(obj);
        Object obj3 = this.f15952;
        if (i2 == 0) {
            wh2 wh2Var = (wh2) obj3;
            if (wh2Var instanceof lz) {
            }
            z = false;
            return Boolean.valueOf(z);
        }
        bx bxVar = null;
        if (i2 == 1) {
            tx txVar = (tx) obj3;
            f81 f81Var = (f81) obj2;
            e81 e81Var = f81Var.f5430;
            if (((n81) e81Var).f10101.compareTo(d81.f4274) >= 0) {
                e81Var.mo5099(f81Var);
            } else {
                bd3.m3748(txVar.mo5326(), null);
            }
            return zw2.f17509;
        }
        if (i2 != 2) {
            Set keySet = ((ox1) obj3).mo7983().keySet();
            ArrayList arrayList = new ArrayList(nr.m7566(keySet, 10));
            Iterator it = keySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((mx1) it.next()).f9887);
            }
            Set set = (Set) obj2;
            if (set != ie2.f7237) {
                if (set == null || !set.isEmpty()) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                            break;
                        }
                    }
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }
        kx mo5326 = ((tx) obj3).mo5326();
        p12 p12Var = p12.f11452;
        ix mo5993 = mo5326.mo5993(p12Var);
        mo5993.getClass();
        nx nxVar = (nx) mo5993;
        xs m6279 = ji.m6279();
        fp fpVar = new fp(m6279, (oq0) obj2, bxVar, 6);
        kx m6887 = lt2.m6887(vf0.f15229, nxVar, true);
        e20 e20Var = u70.f14475;
        if (m6887 != e20Var && m6887.mo5993(p12Var) == null) {
            m6887 = m6887.mo5989(e20Var);
        }
        u uVar = new u(m6887, true);
        uVar.m9411(wx.f15928, uVar, fpVar);
        while (m6279.m6000() instanceof t11) {
            try {
                return qe3.m8523(nxVar, new rv(m6279, bxVar, 3));
            } catch (InterruptedException unused) {
            }
        }
        Object m6000 = m6279.m6000();
        if (m6000 instanceof t11) {
            jk.m6318("This job has not completed yet");
            return bxVar;
        }
        if (m6000 instanceof at) {
            throw ((at) m6000).f2842;
        }
        return b23.m3653(m6000);
    }
}
