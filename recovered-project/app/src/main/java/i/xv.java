package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xv implements wl0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16409;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ wl0 f16410;

    public /* synthetic */ xv(wl0 wl0Var, int i2) {
        this.f16409 = i2;
        this.f16410 = wl0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (r11 == 1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00e7, code lost:
    
        r9 = "call to 'resume' before 'invoke' with coroutine";
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00e3, code lost:
    
        i.qk0.m8597(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005e, code lost:
    
        if (r11 == 1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0094, code lost:
    
        if (r11 == 1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00e1, code lost:
    
        if (r11 == 1) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    @Override // i.wl0
    /* renamed from: ۦۖ۬ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3371(Object obj, bx bxVar) {
        wv wvVar;
        Object obj2;
        int i2;
        String str;
        yz yzVar;
        int i3;
        ok0 ok0Var;
        int i4;
        qm0 qm0Var;
        int i5;
        int i6 = this.f16409;
        zw2 zw2Var = zw2.f17509;
        wl0 wl0Var = this.f16410;
        ux uxVar = ux.f14912;
        if (i6 == 0) {
            if (bxVar instanceof wv) {
                wvVar = (wv) bxVar;
                int i7 = wvVar.f15915;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    wvVar.f15915 = i7 - Integer.MIN_VALUE;
                    obj2 = wvVar.f15914;
                    i2 = wvVar.f15915;
                    if (i2 != 0) {
                        qk0.m8597(obj2);
                        if (!(obj instanceof jw)) {
                            return zw2Var;
                        }
                        wvVar.f15915 = 1;
                        if (wl0Var.mo3371(obj, wvVar) != uxVar) {
                            return zw2Var;
                        }
                        return uxVar;
                    }
                }
            }
            wvVar = new wv(this, bxVar);
            obj2 = wvVar.f15914;
            i2 = wvVar.f15915;
            if (i2 != 0) {
            }
        } else if (i6 == 1) {
            if (bxVar instanceof yz) {
                yzVar = (yz) bxVar;
                int i8 = yzVar.f17038;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    yzVar.f17038 = i8 - Integer.MIN_VALUE;
                    obj2 = yzVar.f17037;
                    i3 = yzVar.f17038;
                    if (i3 != 0) {
                        qk0.m8597(obj2);
                        wh2 wh2Var = (wh2) obj;
                        if (wh2Var instanceof r12) {
                            throw ((r12) wh2Var).f12666;
                        }
                        if (wh2Var instanceof lz) {
                            Object obj3 = ((lz) wh2Var).f9200;
                            yzVar.f17038 = 1;
                            if (wl0Var.mo3371(obj3, yzVar) != uxVar) {
                                return zw2Var;
                            }
                            return uxVar;
                        }
                        if (!(wh2Var instanceof ek0 ? true : wh2Var instanceof qw2)) {
                            jw0.m6365();
                            return null;
                        }
                        str = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542";
                    }
                }
            }
            yzVar = new yz(this, bxVar);
            obj2 = yzVar.f17037;
            i3 = yzVar.f17038;
            if (i3 != 0) {
            }
        } else if (i6 != 2) {
            if (bxVar instanceof qm0) {
                qm0Var = (qm0) bxVar;
                int i9 = qm0Var.f12396;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    qm0Var.f12396 = i9 - Integer.MIN_VALUE;
                    obj2 = qm0Var.f12395;
                    i5 = qm0Var.f12396;
                    if (i5 != 0) {
                        qk0.m8597(obj2);
                        if (obj == null) {
                            return zw2Var;
                        }
                        qm0Var.f12396 = 1;
                        if (wl0Var.mo3371(obj, qm0Var) != uxVar) {
                            return zw2Var;
                        }
                        return uxVar;
                    }
                }
            }
            qm0Var = new qm0(this, bxVar);
            obj2 = qm0Var.f12395;
            i5 = qm0Var.f12396;
            if (i5 != 0) {
            }
        } else {
            if (bxVar instanceof ok0) {
                ok0Var = (ok0) bxVar;
                int i10 = ok0Var.f10760;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    ok0Var.f10760 = i10 - Integer.MIN_VALUE;
                    obj2 = ok0Var.f10759;
                    i4 = ok0Var.f10760;
                    if (i4 != 0) {
                        qk0.m8597(obj2);
                        if (!((Boolean) obj).booleanValue()) {
                            return zw2Var;
                        }
                        ok0Var.f10760 = 1;
                        if (wl0Var.mo3371(obj, ok0Var) != uxVar) {
                            return zw2Var;
                        }
                        return uxVar;
                    }
                }
            }
            ok0Var = new ok0(this, bxVar);
            obj2 = ok0Var.f10759;
            i4 = ok0Var.f10760;
            if (i4 != 0) {
            }
        }
        jk.m6318(str);
        return null;
    }
}
