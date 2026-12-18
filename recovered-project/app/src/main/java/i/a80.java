package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a80 implements wl0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2596 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ wl0 f2597;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ z32 f2598;

    public a80(b80 b80Var, z32 z32Var, wl0 wl0Var) {
        this.f2598 = z32Var;
        this.f2597 = wl0Var;
    }

    public a80(wl0 wl0Var, z32 z32Var) {
        this.f2597 = wl0Var;
        this.f2598 = z32Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
    
        if (r8 == r3) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    @Override // i.wl0
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3371(Object obj, bx bxVar) {
        z70 z70Var;
        int i2;
        a80 a80Var;
        gm0 gm0Var;
        int i3;
        int i4 = this.f2596;
        Object obj2 = zw2.f17509;
        wl0 wl0Var = this.f2597;
        Object obj3 = ux.f14912;
        if (i4 != 0) {
            try {
                if (bxVar instanceof gm0) {
                    gm0Var = (gm0) bxVar;
                    int i5 = gm0Var.f6244;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        gm0Var.f6244 = i5 - Integer.MIN_VALUE;
                        Object obj4 = gm0Var.f6243;
                        i3 = gm0Var.f6244;
                        if (i3 == 0) {
                            if (i3 == 1) {
                                a80 a80Var2 = gm0Var.f6242;
                                qk0.m8597(obj4);
                                this = a80Var2;
                            }
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        qk0.m8597(obj4);
                        gm0Var.f6242 = this;
                        gm0Var.f6244 = 1;
                        Object mo3371 = wl0Var.mo3371(obj, gm0Var);
                        this = mo3371;
                        a80Var = mo3371;
                    }
                }
                if (i3 == 0) {
                }
            } catch (Throwable th) {
                this.f2598.f17119 = th;
                throw th;
            }
            gm0Var = new gm0(this, bxVar);
            Object obj42 = gm0Var.f6243;
            i3 = gm0Var.f6244;
        } else {
            if (bxVar instanceof z70) {
                z70Var = (z70) bxVar;
                int i6 = z70Var.f17173;
                if ((i6 & Integer.MIN_VALUE) != 0) {
                    z70Var.f17173 = i6 - Integer.MIN_VALUE;
                    Object obj5 = z70Var.f17171;
                    i2 = z70Var.f17173;
                    if (i2 == 0) {
                        if (i2 == 1) {
                            qk0.m8597(obj5);
                            return obj2;
                        }
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qk0.m8597(obj5);
                    z32 z32Var = this.f2598;
                    Object obj6 = z32Var.f17119;
                    if (obj6 != uv2.f14893 && y21.m9980(obj6, obj)) {
                        return obj2;
                    }
                    z32Var.f17119 = obj;
                    z70Var.f17173 = 1;
                    Object mo33712 = wl0Var.mo3371(obj, z70Var);
                    a80Var = mo33712;
                    if (mo33712 != obj3) {
                        return obj2;
                    }
                    obj2 = obj3;
                    this = a80Var;
                }
            }
            z70Var = new z70(this, bxVar);
            Object obj52 = z70Var.f17171;
            i2 = z70Var.f17173;
            if (i2 == 0) {
            }
        }
        return obj2;
    }
}
