package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class bw {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f3439 = qb1.m8389("ConstraintTrkngWrkr");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m3855(em emVar, jd3 jd3Var, cx cxVar) {
        zv zvVar;
        int i2;
        if (cxVar instanceof zv) {
            zv zvVar2 = (zv) cxVar;
            int i3 = zvVar2.f17492;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zvVar2.f17492 = i3 - Integer.MIN_VALUE;
                zvVar = zvVar2;
                Object obj = zvVar.f17491;
                i2 = zvVar.f17492;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    yv yvVar = new yv(new em0(emVar.m5165(jd3Var), new aw(jd3Var, (bx) null)), 0);
                    zvVar.f17492 = 1;
                    obj = y21.m10001(yvVar, zvVar);
                    ux uxVar = ux.f14912;
                    if (obj == uxVar) {
                        return uxVar;
                    }
                } else {
                    if (i2 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qk0.m8597(obj);
                }
                return new Integer(((jw) obj).f8026);
            }
        }
        zvVar = new cx(cxVar);
        Object obj2 = zvVar.f17491;
        i2 = zvVar.f17492;
        if (i2 != 0) {
        }
        return new Integer(((jw) obj2).f8026);
    }
}
