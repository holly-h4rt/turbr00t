package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qs implements wl0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ gl f12492;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f12493;

    public qs(gl glVar, int i2) {
        this.f12492 = glVar;
        this.f12493 = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // i.wl0
    /* renamed from: ۦۖ۬ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3371(Object obj, bx bxVar) {
        ps psVar;
        int i2;
        Object obj2;
        p70 p70Var;
        Object obj3;
        if (bxVar instanceof ps) {
            psVar = (ps) bxVar;
            int i3 = psVar.f11803;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                psVar.f11803 = i3 - Integer.MIN_VALUE;
                Object obj4 = psVar.f11801;
                i2 = psVar.f11803;
                obj2 = ux.f14912;
                Object obj5 = zw2.f17509;
                if (i2 != 0) {
                    qk0.m8597(obj4);
                    v11 v11Var = new v11(this.f12493, obj);
                    psVar.f11803 = 1;
                    if (this.f12492.mo5658(psVar, v11Var) == obj2) {
                        return obj2;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            qk0.m8597(obj4);
                            return obj5;
                        }
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qk0.m8597(obj4);
                }
                psVar.f11803 = 2;
                kx context = psVar.getContext();
                bd3.m3763(context);
                bx m9996 = y21.m9996(psVar);
                p70Var = m9996 instanceof p70 ? (p70) m9996 : null;
                if (p70Var != null) {
                    obj3 = obj5;
                } else {
                    nx nxVar = p70Var.f11555;
                    if (!ji.m6283(nxVar, context)) {
                        context = context.mo5989(new v(le3.f8965));
                    }
                    p70Var.f11553 = obj5;
                    p70Var.f12778 = 1;
                    nxVar.mo4123(context, p70Var);
                    obj3 = obj2;
                }
                if (obj3 != obj2) {
                    obj3 = obj5;
                }
                if (obj3 == obj2) {
                    return obj2;
                }
                return obj5;
            }
        }
        psVar = new ps(this, bxVar);
        Object obj42 = psVar.f11801;
        i2 = psVar.f11803;
        obj2 = ux.f14912;
        Object obj52 = zw2.f17509;
        if (i2 != 0) {
        }
        psVar.f11803 = 2;
        kx context2 = psVar.getContext();
        bd3.m3763(context2);
        bx m99962 = y21.m9996(psVar);
        if (m99962 instanceof p70) {
        }
        if (p70Var != null) {
        }
        if (obj3 != obj2) {
        }
        if (obj3 == obj2) {
        }
        return obj52;
    }
}
