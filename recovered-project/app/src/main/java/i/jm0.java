package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jm0 implements wl0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7882 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f7883;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final nq0 f7884;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f7885;

    public jm0(w32 w32Var, wl0 wl0Var, wz wzVar) {
        this.f7885 = w32Var;
        this.f7883 = wl0Var;
        this.f7884 = wzVar;
    }

    public jm0(wl0 wl0Var, a72 a72Var, lx lxVar) {
        this.f7883 = wl0Var;
        this.f7885 = a72Var;
        this.f7884 = lxVar;
    }

    public jm0(wl0 wl0Var, kx kxVar) {
        this.f7885 = kxVar;
        this.f7883 = qe3.m8539(kxVar);
        this.f7884 = new xb(wl0Var, null, 12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0091, code lost:
    
        if (r7 != 3) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c6, code lost:
    
        if (r15 != r2) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a6  */
    @Override // i.wl0
    /* renamed from: ۦۖ۬ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3371(Object obj, bx bxVar) {
        im0 im0Var;
        Object obj2;
        int i2;
        sm0 sm0Var;
        Object obj3;
        int i3;
        wl0 wl0Var;
        int i4 = this.f7882;
        zw2 zw2Var = zw2.f17509;
        ux uxVar = ux.f14912;
        nq0 nq0Var = this.f7884;
        Object obj4 = this.f7883;
        Object obj5 = this.f7885;
        if (i4 != 0) {
            if (i4 != 1) {
                Object m6299 = ji.m6299((kx) obj5, obj, obj4, (xb) nq0Var, bxVar);
                return m6299 == uxVar ? m6299 : zw2Var;
            }
            if (bxVar instanceof sm0) {
                sm0Var = (sm0) bxVar;
                int i5 = sm0Var.f13534;
                if ((i5 & Integer.MIN_VALUE) != 0) {
                    sm0Var.f13534 = i5 - Integer.MIN_VALUE;
                    obj3 = sm0Var.f13533;
                    i3 = sm0Var.f13534;
                    if (i3 != 0) {
                        qk0.m8597(obj3);
                        wl0 wl0Var2 = (wl0) obj4;
                        sm0Var.f13536 = wl0Var2;
                        sm0Var.f13534 = 1;
                        Object m6911 = lt2.m6911((a72) obj5, true, (lx) nq0Var, sm0Var);
                        if (m6911 != uxVar) {
                            wl0Var = wl0Var2;
                            obj3 = m6911;
                        }
                        return uxVar;
                    }
                    if (i3 != 1) {
                        if (i3 == 2) {
                            qk0.m8597(obj3);
                            return zw2Var;
                        }
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wl0Var = sm0Var.f13536;
                    qk0.m8597(obj3);
                    sm0Var.f13536 = null;
                    sm0Var.f13534 = 2;
                    if (wl0Var.mo3371(obj3, sm0Var) != uxVar) {
                        return zw2Var;
                    }
                    return uxVar;
                }
            }
            sm0Var = new sm0(this, bxVar);
            obj3 = sm0Var.f13533;
            i3 = sm0Var.f13534;
            if (i3 != 0) {
            }
            sm0Var.f13536 = null;
            sm0Var.f13534 = 2;
            if (wl0Var.mo3371(obj3, sm0Var) != uxVar) {
            }
            return uxVar;
        }
        if (bxVar instanceof im0) {
            im0Var = (im0) bxVar;
            int i6 = im0Var.f7332;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                im0Var.f7332 = i6 - Integer.MIN_VALUE;
                obj2 = im0Var.f7336;
                i2 = im0Var.f7332;
                if (i2 == 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            obj = im0Var.f7334;
                            this = im0Var.f7333;
                            qk0.m8597(obj2);
                        }
                    }
                    qk0.m8597(obj2);
                    return zw2Var;
                }
                qk0.m8597(obj2);
                if (((w32) obj5).f15545) {
                    im0Var.f7332 = 1;
                    if (((wl0) obj4).mo3371(obj, im0Var) != uxVar) {
                        return zw2Var;
                    }
                } else {
                    im0Var.f7333 = this;
                    im0Var.f7334 = obj;
                    im0Var.f7332 = 2;
                    obj2 = ((wz) nq0Var).invoke(obj, im0Var);
                }
                return uxVar;
                if (!((Boolean) obj2).booleanValue()) {
                    return zw2Var;
                }
                ((w32) this.f7885).f15545 = true;
                wl0 wl0Var3 = (wl0) this.f7883;
                im0Var.f7333 = null;
                im0Var.f7334 = null;
                im0Var.f7332 = 3;
                if (wl0Var3.mo3371(obj, im0Var) != uxVar) {
                    return zw2Var;
                }
                return uxVar;
            }
        }
        im0Var = new im0(this, bxVar);
        obj2 = im0Var.f7336;
        i2 = im0Var.f7332;
        if (i2 == 0) {
        }
        if (!((Boolean) obj2).booleanValue()) {
        }
    }
}
