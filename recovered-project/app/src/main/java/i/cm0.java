package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cm0 implements ul0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ yv f3785;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ xz f3786;

    public cm0(yv yvVar, xz xzVar) {
        this.f3785 = yvVar;
        this.f3786 = xzVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // i.ul0
    /* renamed from: ۦۖۨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3458(wl0 wl0Var, bx bxVar) {
        bm0 bm0Var;
        int i2;
        ux uxVar;
        ia2 ia2Var;
        Throwable th;
        ia2 ia2Var2;
        xz xzVar;
        try {
            try {
                if (bxVar instanceof bm0) {
                    bm0Var = (bm0) bxVar;
                    int i3 = bm0Var.f3324;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        bm0Var.f3324 = i3 - Integer.MIN_VALUE;
                        Object obj = bm0Var.f3323;
                        i2 = bm0Var.f3324;
                        uxVar = ux.f14912;
                        if (i2 != 0) {
                            qk0.m8597(obj);
                            yv yvVar = this.f3785;
                            bm0Var.f3325 = this;
                            bm0Var.f3322 = wl0Var;
                            bm0Var.f3324 = 1;
                            if (yvVar.mo3458(wl0Var, bm0Var) == uxVar) {
                                return uxVar;
                            }
                        } else {
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    Throwable th2 = (Throwable) bm0Var.f3325;
                                    qk0.m8597(obj);
                                    throw th2;
                                }
                                if (i2 != 3) {
                                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ia2Var2 = (ia2) bm0Var.f3325;
                                try {
                                    qk0.m8597(obj);
                                    ia2Var2.releaseIntercepted();
                                    return zw2.f17509;
                                } catch (Throwable th3) {
                                    th = th3;
                                    ia2Var2.releaseIntercepted();
                                    throw th;
                                }
                            }
                            wl0Var = bm0Var.f3322;
                            this = (cm0) bm0Var.f3325;
                            qk0.m8597(obj);
                        }
                        ia2Var = new ia2(wl0Var, bm0Var.getContext());
                        xzVar = this.f3786;
                        bm0Var.f3325 = ia2Var;
                        bm0Var.f3322 = null;
                        bm0Var.f3324 = 3;
                        if (xzVar.invoke(ia2Var, null, bm0Var) != uxVar) {
                            return uxVar;
                        }
                        ia2Var2 = ia2Var;
                        ia2Var2.releaseIntercepted();
                        return zw2.f17509;
                    }
                }
                xzVar = this.f3786;
                bm0Var.f3325 = ia2Var;
                bm0Var.f3322 = null;
                bm0Var.f3324 = 3;
                if (xzVar.invoke(ia2Var, null, bm0Var) != uxVar) {
                }
            } catch (Throwable th4) {
                th = th4;
                ia2Var2 = ia2Var;
                ia2Var2.releaseIntercepted();
                throw th;
            }
            if (i2 != 0) {
            }
            ia2Var = new ia2(wl0Var, bm0Var.getContext());
        } catch (Throwable th5) {
            wm2 wm2Var = new wm2(th5);
            xz xzVar2 = this.f3786;
            bm0Var.f3325 = th5;
            bm0Var.f3322 = null;
            bm0Var.f3324 = 2;
            if (uv2.m9566(wm2Var, xzVar2, th5, bm0Var) == uxVar) {
                return uxVar;
            }
            throw th5;
        }
        bm0Var = new bm0(this, bxVar);
        Object obj2 = bm0Var.f3323;
        i2 = bm0Var.f3324;
        uxVar = ux.f14912;
    }
}
