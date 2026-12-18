package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class us implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14844;

    public /* synthetic */ us(int i2) {
        this.f14844 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r2 == 0) goto L40;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // i.oq0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        Object wsVar;
        int intValue;
        switch (this.f14844) {
            case 0:
                String str = (String) obj;
                ix ixVar = (ix) obj2;
                str.getClass();
                ixVar.getClass();
                if (str.length() == 0) {
                    return ixVar.toString();
                }
                return str + ", " + ixVar;
            case 1:
                kx kxVar = (kx) obj;
                ix ixVar2 = (ix) obj2;
                kxVar.getClass();
                ixVar2.getClass();
                kx mo5994 = kxVar.mo5994(ixVar2.getKey());
                vf0 vf0Var = vf0.f15229;
                if (mo5994 == vf0Var) {
                    return ixVar2;
                }
                p12 p12Var = p12.f11452;
                nx nxVar = (nx) mo5994.mo5993(p12Var);
                if (nxVar == null) {
                    wsVar = new ws(ixVar2, mo5994);
                } else {
                    kx mo59942 = mo5994.mo5994(p12Var);
                    if (mo59942 == vf0Var) {
                        return new ws(nxVar, ixVar2);
                    }
                    wsVar = new ws(nxVar, new ws(ixVar2, mo59942));
                }
                return wsVar;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                return bool;
            case 3:
            case 4:
                return ((kx) obj).mo5989((ix) obj2);
            case 5:
                intValue = ((Integer) obj).intValue();
                return Integer.valueOf(intValue + 1);
            case 6:
                wsVar = (ix) obj2;
                if (!(wsVar instanceof qm2)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                if (num == null) {
                    intValue = 1;
                    break;
                } else {
                    intValue = num.intValue();
                    break;
                }
            case 7:
                qm2 qm2Var = (qm2) obj;
                ix ixVar3 = (ix) obj2;
                if (qm2Var != null) {
                    return qm2Var;
                }
                if (ixVar3 instanceof qm2) {
                    return (qm2) ixVar3;
                }
                return null;
            default:
                um2 um2Var = (um2) obj;
                ix ixVar4 = (ix) obj2;
                if (!(ixVar4 instanceof qm2)) {
                    return um2Var;
                }
                qm2 qm2Var2 = (qm2) ixVar4;
                kx kxVar2 = um2Var.f14751;
                ThreadLocal threadLocal = qm2Var2.f12404;
                Object obj3 = threadLocal.get();
                threadLocal.set(qm2Var2.f12403);
                Object[] objArr = um2Var.f14750;
                int i2 = um2Var.f14749;
                objArr[i2] = obj3;
                qm2[] qm2VarArr = um2Var.f14752;
                um2Var.f14749 = i2 + 1;
                qm2VarArr[i2] = qm2Var2;
                return um2Var;
        }
    }
}
