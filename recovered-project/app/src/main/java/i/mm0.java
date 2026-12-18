package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mm0 implements wl0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9701;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f9702;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f9703;

    public /* synthetic */ mm0(int i2, Object obj, Object obj2) {
        this.f9701 = i2;
        this.f9703 = obj;
        this.f9702 = obj2;
    }

    public mm0(wl0 wl0Var, oq0 oq0Var) {
        this.f9701 = 1;
        this.f9702 = wl0Var;
        this.f9703 = oq0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a3  */
    @Override // i.wl0
    /* renamed from: ۦۖ۬ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3371(Object obj, bx bxVar) {
        lm0 lm0Var;
        Object obj2;
        int i2;
        rm0 rm0Var;
        int i3;
        Object obj3;
        wl0 wl0Var;
        int i4 = this.f9701;
        ux uxVar = ux.f14912;
        Object obj4 = this.f9702;
        zw2 zw2Var = zw2.f17509;
        Object obj5 = this.f9703;
        boolean z = true;
        if (i4 != 0) {
            if (i4 != 1) {
                ((hs1) obj5).mo5161((jd3) obj4, (kw) obj);
            } else {
                if (bxVar instanceof rm0) {
                    rm0Var = (rm0) bxVar;
                    int i5 = rm0Var.f12966;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        rm0Var.f12966 = i5 - Integer.MIN_VALUE;
                        Object obj6 = rm0Var.f12965;
                        i3 = rm0Var.f12966;
                        if (i3 != 0) {
                            qk0.m8597(obj6);
                            wl0 wl0Var2 = (wl0) obj4;
                            rm0Var.f12967 = obj;
                            rm0Var.f12964 = wl0Var2;
                            rm0Var.f12966 = 1;
                            if (((oq0) obj5).invoke(obj, rm0Var) == uxVar) {
                                return uxVar;
                            }
                            obj3 = obj;
                            wl0Var = wl0Var2;
                        } else {
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    qk0.m8597(obj6);
                                }
                                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            wl0Var = rm0Var.f12964;
                            obj3 = rm0Var.f12967;
                            qk0.m8597(obj6);
                        }
                        rm0Var.f12967 = null;
                        rm0Var.f12964 = null;
                        rm0Var.f12966 = 2;
                        if (wl0Var.mo3371(obj3, rm0Var) == uxVar) {
                            return uxVar;
                        }
                    }
                }
                rm0Var = new rm0(this, bxVar);
                Object obj62 = rm0Var.f12965;
                i3 = rm0Var.f12966;
                if (i3 != 0) {
                }
                rm0Var.f12967 = null;
                rm0Var.f12964 = null;
                rm0Var.f12966 = 2;
                if (wl0Var.mo3371(obj3, rm0Var) == uxVar) {
                }
            }
            return zw2Var;
        }
        if (bxVar instanceof lm0) {
            lm0Var = (lm0) bxVar;
            int i6 = lm0Var.f9044;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                lm0Var.f9044 = i6 - Integer.MIN_VALUE;
                obj2 = lm0Var.f9042;
                i2 = lm0Var.f9044;
                if (i2 != 0) {
                    qk0.m8597(obj2);
                    lm0Var.f9041 = this;
                    lm0Var.f9040 = obj;
                    lm0Var.f9044 = 1;
                    obj2 = ((aw) obj5).invoke(obj, lm0Var);
                    if (obj2 == uxVar) {
                        return uxVar;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            this = lm0Var.f9041;
                            qk0.m8597(obj2);
                            if (!z) {
                                throw new f(this);
                            }
                            return zw2Var;
                        }
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = lm0Var.f9040;
                    this = lm0Var.f9041;
                    qk0.m8597(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    z = false;
                } else {
                    wl0 wl0Var3 = (wl0) this.f9702;
                    lm0Var.f9041 = this;
                    lm0Var.f9040 = null;
                    lm0Var.f9044 = 2;
                    if (wl0Var3.mo3371(obj, lm0Var) == uxVar) {
                        return uxVar;
                    }
                }
                if (!z) {
                }
                return zw2Var;
            }
        }
        lm0Var = new lm0(this, bxVar);
        obj2 = lm0Var.f9042;
        i2 = lm0Var.f9044;
        if (i2 != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
        if (!z) {
        }
        return zw2Var;
    }
}
