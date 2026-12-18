package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yv implements ul0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16992;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f16993;

    public /* synthetic */ yv(Object obj, int i2) {
        this.f16992 = i2;
        this.f16993 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Type inference failed for: r0v16, types: [i.nc3, i.uk2] */
    @Override // i.ul0
    /* renamed from: ۦۖۨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3458(wl0 wl0Var, bx bxVar) {
        Object mo3458;
        x xVar;
        int i2;
        ia2 ia2Var;
        int i3 = this.f16992;
        zw2 zw2Var = zw2.f17509;
        ux uxVar = ux.f14912;
        Object obj = this.f16993;
        if (i3 != 0) {
            int i4 = 1;
            if (i3 != 1) {
                int i5 = 2;
                if (i3 != 2) {
                    int i6 = 3;
                    if (i3 == 3) {
                        ((y12) obj).mo3458(new xv(wl0Var, i6), bxVar);
                    } else {
                        if (i3 == 4) {
                            if (bxVar instanceof x) {
                                xVar = (x) bxVar;
                                int i7 = xVar.f15963;
                                if ((i7 & Integer.MIN_VALUE) != 0) {
                                    xVar.f15963 = i7 - Integer.MIN_VALUE;
                                    Object obj2 = xVar.f15962;
                                    i2 = xVar.f15963;
                                    if (i2 != 0) {
                                        qk0.m8597(obj2);
                                        ia2 ia2Var2 = new ia2(wl0Var, xVar.getContext());
                                        try {
                                            xVar.f15961 = ia2Var2;
                                            xVar.f15963 = 1;
                                            Object invoke = ((oq0) obj).invoke(ia2Var2, xVar);
                                            if (invoke != uxVar) {
                                                invoke = zw2Var;
                                            }
                                            if (invoke != uxVar) {
                                                ia2Var = ia2Var2;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            ia2Var = ia2Var2;
                                            ia2Var.releaseIntercepted();
                                            throw th;
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        ia2Var = xVar.f15961;
                                        try {
                                            qk0.m8597(obj2);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            ia2Var.releaseIntercepted();
                                            throw th;
                                        }
                                    }
                                    ia2Var.releaseIntercepted();
                                    return zw2Var;
                                }
                            }
                            xVar = new x(this, bxVar);
                            Object obj22 = xVar.f15962;
                            i2 = xVar.f15963;
                            if (i2 != 0) {
                            }
                            ia2Var.releaseIntercepted();
                            return zw2Var;
                        }
                        ul0[] ul0VarArr = (ul0[]) obj;
                        ss ssVar = new ss(ul0VarArr, new mc3(ul0VarArr), new uk2(3, null), wl0Var, null);
                        ac2 ac2Var = new ac2(bxVar, bxVar.getContext());
                        mo3458 = gi.m5611(ac2Var, true, ac2Var, ssVar);
                        if (mo3458 != uxVar) {
                            mo3458 = zw2Var;
                        }
                        if (mo3458 != uxVar) {
                            return zw2Var;
                        }
                    }
                } else {
                    ((zh2) obj).mo3458(new xv(wl0Var, i5), bxVar);
                }
                return uxVar;
            }
            mo3458 = ((em0) obj).mo3458(new xv(wl0Var, i4), bxVar);
            if (mo3458 != uxVar) {
                return zw2Var;
            }
        } else {
            mo3458 = ((em0) obj).mo3458(new xv(wl0Var, 0), bxVar);
            if (mo3458 != uxVar) {
                return zw2Var;
            }
        }
        return mo3458;
    }
}
