package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class em0 implements ul0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5093;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f5094;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f5095;

    public /* synthetic */ em0(int i2, Object obj, Object obj2) {
        this.f5093 = i2;
        this.f5094 = obj;
        this.f5095 = obj2;
    }

    public em0(ul0 ul0Var, oq0 oq0Var) {
        this.f5093 = 4;
        this.f5095 = ul0Var;
        this.f5094 = oq0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0092, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008f, code lost:
    
        if (r0 == r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0129, code lost:
    
        if (r2 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r0 == r6) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0166  */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object, i.w32] */
    /* JADX WARN: Type inference failed for: r2v10, types: [i.vw2, i.uk2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0112 -> B:54:0x0114). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0122 -> B:57:0x0123). Please report as a decompilation issue!!! */
    @Override // i.ul0
    /* renamed from: ۦۖۨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3458(wl0 wl0Var, bx bxVar) {
        dm0 dm0Var;
        int i2;
        ia2 ia2Var;
        ia2 ia2Var2;
        ul0 ul0Var;
        hm0 hm0Var;
        int i3;
        long j;
        em0 em0Var;
        wl0 wl0Var2;
        long j2;
        Throwable th;
        boolean z;
        Object mo3458;
        km0 km0Var;
        int i4;
        mm0 mm0Var;
        em0 em0Var2 = this;
        wl0 wl0Var3 = wl0Var;
        int i5 = em0Var2.f5093;
        Object obj = em0Var2.f5095;
        Object obj2 = em0Var2.f5094;
        Object obj3 = ux.f14912;
        zw2 zw2Var = zw2.f17509;
        if (i5 == 0) {
            if (bxVar instanceof dm0) {
                dm0Var = (dm0) bxVar;
                int i6 = dm0Var.f4528;
                if ((i6 & Integer.MIN_VALUE) != 0) {
                    dm0Var.f4528 = i6 - Integer.MIN_VALUE;
                    Object obj4 = dm0Var.f4527;
                    i2 = dm0Var.f4528;
                    if (i2 != 0) {
                        qk0.m8597(obj4);
                        ia2Var = new ia2(wl0Var3, dm0Var.getContext());
                        try {
                            dm0Var.f4529 = em0Var2;
                            dm0Var.f4525 = wl0Var3;
                            dm0Var.f4526 = ia2Var;
                            dm0Var.f4528 = 1;
                            if (((vz) obj2).invoke(ia2Var, dm0Var) == obj3) {
                                return obj3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            ia2Var2 = ia2Var;
                            ia2Var2.releaseIntercepted();
                            throw th;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                qk0.m8597(obj4);
                                return zw2Var;
                            }
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ia2Var2 = dm0Var.f4526;
                        wl0 wl0Var4 = dm0Var.f4525;
                        em0 em0Var3 = dm0Var.f4529;
                        try {
                            qk0.m8597(obj4);
                            ia2Var = ia2Var2;
                            wl0Var3 = wl0Var4;
                            em0Var2 = em0Var3;
                        } catch (Throwable th3) {
                            th = th3;
                            ia2Var2.releaseIntercepted();
                            throw th;
                        }
                    }
                    ia2Var.releaseIntercepted();
                    ul0Var = (ul0) em0Var2.f5095;
                    dm0Var.f4529 = null;
                    dm0Var.f4525 = null;
                    dm0Var.f4526 = null;
                    dm0Var.f4528 = 2;
                    if (ul0Var.mo3458(wl0Var3, dm0Var) == obj3) {
                        return obj3;
                    }
                    return zw2Var;
                }
            }
            dm0Var = new dm0(em0Var2, bxVar);
            Object obj42 = dm0Var.f4527;
            i2 = dm0Var.f4528;
            if (i2 != 0) {
            }
            ia2Var.releaseIntercepted();
            ul0Var = (ul0) em0Var2.f5095;
            dm0Var.f4529 = null;
            dm0Var.f4525 = null;
            dm0Var.f4526 = null;
            dm0Var.f4528 = 2;
            if (ul0Var.mo3458(wl0Var3, dm0Var) == obj3) {
            }
            return zw2Var;
        }
        if (i5 == 1) {
            if (bxVar instanceof hm0) {
                hm0Var = (hm0) bxVar;
                int i7 = hm0Var.f6730;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    hm0Var.f6730 = i7 - Integer.MIN_VALUE;
                    Object obj5 = hm0Var.f6729;
                    i3 = hm0Var.f6730;
                    if (i3 != 0) {
                        qk0.m8597(obj5);
                        j = 0;
                        tm0 tm0Var = (tm0) em0Var2.f5094;
                        hm0Var.f6731 = em0Var2;
                        hm0Var.f6726 = wl0Var3;
                        hm0Var.f6727 = null;
                        hm0Var.f6728 = j;
                        hm0Var.f6730 = 1;
                        obj5 = y21.m9983(tm0Var, wl0Var3, hm0Var);
                        if (obj5 == obj3) {
                            return obj3;
                        }
                        em0Var = em0Var2;
                        wl0Var2 = wl0Var3;
                        j2 = j;
                        th = (Throwable) obj5;
                        if (th == null) {
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                j2 = hm0Var.f6728;
                                th = hm0Var.f6727;
                                wl0Var2 = hm0Var.f6726;
                                em0Var = hm0Var.f6731;
                                qk0.m8597(obj5);
                                if (((Boolean) obj5).booleanValue()) {
                                    throw th;
                                }
                                j2++;
                                z = true;
                                wl0Var3 = wl0Var2;
                                j = j2;
                                em0Var2 = em0Var;
                            }
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j2 = hm0Var.f6728;
                        wl0 wl0Var5 = hm0Var.f6726;
                        em0 em0Var4 = hm0Var.f6731;
                        qk0.m8597(obj5);
                        em0Var = em0Var4;
                        wl0Var2 = wl0Var5;
                        th = (Throwable) obj5;
                        if (th == null) {
                            Object obj6 = em0Var.f5095;
                            Long l = new Long(j2);
                            hm0Var.f6731 = em0Var;
                            hm0Var.f6726 = wl0Var2;
                            hm0Var.f6727 = th;
                            hm0Var.f6728 = j2;
                            hm0Var.f6730 = 2;
                            long longValue = l.longValue();
                            ?? uk2Var = new uk2(4, hm0Var);
                            uk2Var.f15464 = th;
                            uk2Var.f15465 = longValue;
                            obj5 = uk2Var.invokeSuspend(zw2Var);
                            if (obj5 == obj3) {
                                return obj3;
                            }
                            if (((Boolean) obj5).booleanValue()) {
                            }
                        } else {
                            z = false;
                            wl0Var3 = wl0Var2;
                            j = j2;
                            em0Var2 = em0Var;
                        }
                    }
                }
            }
            hm0Var = new hm0(em0Var2, bxVar);
            Object obj52 = hm0Var.f6729;
            i3 = hm0Var.f6730;
            if (i3 != 0) {
            }
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    mo3458 = ((ul0) obj).mo3458(new mm0(wl0Var3, (oq0) obj2), bxVar);
                } else {
                    if (bxVar instanceof km0) {
                        km0Var = (km0) bxVar;
                        int i8 = km0Var.f8470;
                        if ((i8 & Integer.MIN_VALUE) != 0) {
                            km0Var.f8470 = i8 - Integer.MIN_VALUE;
                            Object obj7 = km0Var.f8469;
                            i4 = km0Var.f8470;
                            if (i4 == 0) {
                                if (i4 == 1) {
                                    mm0Var = km0Var.f8471;
                                    try {
                                        qk0.m8597(obj7);
                                    } catch (f e) {
                                        e = e;
                                        if (e.f5289 == mm0Var) {
                                            throw e;
                                        }
                                        bd3.m3763(km0Var.getContext());
                                        return zw2Var;
                                    }
                                }
                                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            qk0.m8597(obj7);
                            em0 em0Var5 = (em0) obj2;
                            mm0 mm0Var2 = new mm0(0, (aw) obj, wl0Var3);
                            try {
                                km0Var.f8471 = mm0Var2;
                                km0Var.f8470 = 1;
                                if (em0Var5.mo3458(mm0Var2, km0Var) == obj3) {
                                    return obj3;
                                }
                            } catch (f e2) {
                                e = e2;
                                mm0Var = mm0Var2;
                                if (e.f5289 == mm0Var) {
                                }
                            }
                        }
                    }
                    km0Var = new km0(em0Var2, bxVar);
                    Object obj72 = km0Var.f8469;
                    i4 = km0Var.f8470;
                    if (i4 == 0) {
                    }
                }
                return zw2Var;
            }
            mo3458 = ((em0) obj2).mo3458(new jm0((w32) new Object(), wl0Var3, (wz) obj), bxVar);
        }
    }
}
