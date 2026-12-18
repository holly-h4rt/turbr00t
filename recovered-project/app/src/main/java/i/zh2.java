package i;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zh2 extends u0 implements ul0, wq0, xh2, xd2, wl0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f17319 = AtomicReferenceFieldUpdater.newUpdater(zh2.class, Object.class, "_state$volatile");

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ long f17320 = sa2.f13416.objectFieldOffset(zh2.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f17321;

    public zh2(Object obj) {
        this._state$volatile = obj;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object m10365() {
        ne0 ne0Var = uv2.f14893;
        f17319.getClass();
        Object objectVolatile = sa2.f13416.getObjectVolatile(this, f17320);
        if (objectVolatile == ne0Var) {
            return null;
        }
        return objectVolatile;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean m10366(Object obj, Object obj2) {
        int i2;
        v0[] v0VarArr;
        ne0 ne0Var;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17319;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !y21.m9980(obj3, obj)) {
                return false;
            }
            if (!y21.m9980(obj3, obj2)) {
                atomicReferenceFieldUpdater.set(this, obj2);
                int i3 = this.f17321;
                if ((i3 & 1) == 0) {
                    int i4 = i3 + 1;
                    this.f17321 = i4;
                    v0[] v0VarArr2 = (v0[]) this.f14322;
                    while (true) {
                        ai2[] ai2VarArr = (ai2[]) v0VarArr2;
                        if (ai2VarArr != null) {
                            for (ai2 ai2Var : ai2VarArr) {
                                if (ai2Var != null) {
                                    AtomicReference atomicReference = ai2Var.f2742;
                                    while (true) {
                                        Object obj4 = atomicReference.get();
                                        if (obj4 != null && obj4 != (ne0Var = uv2.f14895)) {
                                            ne0 ne0Var2 = uv2.f14891;
                                            if (obj4 != ne0Var2) {
                                                while (!atomicReference.compareAndSet(obj4, ne0Var2)) {
                                                    if (atomicReference.get() != obj4) {
                                                        break;
                                                    }
                                                }
                                                ((qn) obj4).resumeWith(zw2.f17509);
                                                break;
                                            }
                                            while (!atomicReference.compareAndSet(obj4, ne0Var)) {
                                                if (atomicReference.get() == obj4) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        synchronized (this) {
                            i2 = this.f17321;
                            if (i2 == i4) {
                                break;
                            }
                            v0VarArr = (v0[]) this.f14322;
                        }
                        v0VarArr2 = v0VarArr;
                        i4 = i2;
                    }
                    this.f17321 = i4 + 1;
                } else {
                    this.f17321 = i3 + 2;
                }
            }
            return true;
        }
    }

    @Override // i.u0
    /* renamed from: ۦۖ۠ */
    public final v0 mo3456() {
        return new ai2();
    }

    @Override // i.u0
    /* renamed from: ۦۖۡ */
    public final v0[] mo3457() {
        return new ai2[2];
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00fa, code lost:
    
        if (r12 != r4) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0082, code lost:
    
        if (r0 == r4) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008a A[Catch: all -> 0x00fe, TryCatch #2 {all -> 0x00fe, blocks: (B:13:0x003a, B:14:0x0082, B:16:0x008a, B:18:0x0090, B:19:0x0094, B:23:0x0097, B:25:0x00b7, B:27:0x00c6, B:28:0x00e2, B:30:0x00e8, B:34:0x00ee, B:35:0x00f3, B:42:0x009d, B:45:0x00a4, B:52:0x004f), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0097 A[Catch: all -> 0x00fe, TryCatch #2 {all -> 0x00fe, blocks: (B:13:0x003a, B:14:0x0082, B:16:0x008a, B:18:0x0090, B:19:0x0094, B:23:0x0097, B:25:0x00b7, B:27:0x00c6, B:28:0x00e2, B:30:0x00e8, B:34:0x00ee, B:35:0x00f3, B:42:0x009d, B:45:0x00a4, B:52:0x004f), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6 A[Catch: all -> 0x00fe, TryCatch #2 {all -> 0x00fe, blocks: (B:13:0x003a, B:14:0x0082, B:16:0x008a, B:18:0x0090, B:19:0x0094, B:23:0x0097, B:25:0x00b7, B:27:0x00c6, B:28:0x00e2, B:30:0x00e8, B:34:0x00ee, B:35:0x00f3, B:42:0x009d, B:45:0x00a4, B:52:0x004f), top: B:7:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00c4 -> B:14:0x0082). Please report as a decompilation issue!!! */
    @Override // i.ul0
    /* renamed from: ۦۖۨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3458(wl0 wl0Var, bx bxVar) {
        yh2 yh2Var;
        zh2 zh2Var;
        int i2;
        ux uxVar;
        zh2 zh2Var2;
        ai2 ai2Var;
        wl0 wl0Var2;
        zh2 zh2Var3;
        ai2 ai2Var2;
        wl0 wl0Var3;
        Object obj;
        a51 a51Var;
        Object andSet;
        Object obj2;
        Object obj3;
        try {
            try {
                if (bxVar instanceof yh2) {
                    yh2Var = (yh2) bxVar;
                    int i3 = yh2Var.f16766;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        yh2Var.f16766 = i3 - Integer.MIN_VALUE;
                        zh2Var = this;
                        Object obj4 = yh2Var.f16760;
                        i2 = yh2Var.f16766;
                        uxVar = ux.f14912;
                        if (i2 != 0) {
                            qk0.m8597(obj4);
                            wl0Var2 = wl0Var;
                            ai2Var = (ai2) zh2Var.m9414();
                        } else {
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    obj = yh2Var.f16759;
                                    a51Var = yh2Var.f16764;
                                    ai2Var = yh2Var.f16765;
                                    wl0Var3 = yh2Var.f16763;
                                    zh2Var2 = yh2Var.f16762;
                                    qk0.m8597(obj4);
                                    AtomicReference atomicReference = ai2Var.f2742;
                                    ne0 ne0Var = uv2.f14891;
                                    andSet = atomicReference.getAndSet(ne0Var);
                                    andSet.getClass();
                                    if (andSet != uv2.f14895) {
                                    }
                                    obj2 = f17319.get(zh2Var2);
                                    if (a51Var == null) {
                                    }
                                    if (obj != null) {
                                    }
                                    if (obj2 == uv2.f14893) {
                                    }
                                    yh2Var.f16762 = zh2Var2;
                                    yh2Var.f16763 = wl0Var3;
                                    yh2Var.f16765 = ai2Var;
                                    yh2Var.f16764 = a51Var;
                                    yh2Var.f16759 = obj2;
                                    yh2Var.f16766 = 2;
                                    if (wl0Var3.mo3371(obj3, yh2Var) != uxVar) {
                                    }
                                    return uxVar;
                                }
                                if (i2 != 3) {
                                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = yh2Var.f16759;
                                a51Var = yh2Var.f16764;
                                ai2Var = yh2Var.f16765;
                                wl0Var3 = yh2Var.f16763;
                                zh2Var2 = yh2Var.f16762;
                                qk0.m8597(obj4);
                                obj2 = f17319.get(zh2Var2);
                                if (a51Var == null && !a51Var.isActive()) {
                                    throw a51Var.mo3329();
                                }
                                if (obj != null || !obj.equals(obj2)) {
                                    obj3 = obj2 == uv2.f14893 ? null : obj2;
                                    yh2Var.f16762 = zh2Var2;
                                    yh2Var.f16763 = wl0Var3;
                                    yh2Var.f16765 = ai2Var;
                                    yh2Var.f16764 = a51Var;
                                    yh2Var.f16759 = obj2;
                                    yh2Var.f16766 = 2;
                                    if (wl0Var3.mo3371(obj3, yh2Var) != uxVar) {
                                        obj = obj2;
                                    }
                                    return uxVar;
                                }
                                AtomicReference atomicReference2 = ai2Var.f2742;
                                ne0 ne0Var2 = uv2.f14891;
                                andSet = atomicReference2.getAndSet(ne0Var2);
                                andSet.getClass();
                                if (andSet != uv2.f14895) {
                                    yh2Var.f16762 = zh2Var2;
                                    yh2Var.f16763 = wl0Var3;
                                    yh2Var.f16765 = ai2Var;
                                    yh2Var.f16764 = a51Var;
                                    yh2Var.f16759 = obj;
                                    yh2Var.f16766 = 3;
                                    zw2 zw2Var = zw2.f17509;
                                    qn qnVar = new qn(1, y21.m9996(yh2Var));
                                    qnVar.m8683();
                                    AtomicReference atomicReference3 = ai2Var.f2742;
                                    while (true) {
                                        if (atomicReference3.compareAndSet(ne0Var2, qnVar)) {
                                            break;
                                        }
                                        if (atomicReference3.get() != ne0Var2) {
                                            qnVar.resumeWith(zw2Var);
                                            break;
                                        }
                                    }
                                    Object m8664 = qnVar.m8664();
                                    if (m8664 == uxVar) {
                                    }
                                }
                                obj2 = f17319.get(zh2Var2);
                                if (a51Var == null) {
                                }
                                if (obj != null) {
                                }
                                if (obj2 == uv2.f14893) {
                                }
                                yh2Var.f16762 = zh2Var2;
                                yh2Var.f16763 = wl0Var3;
                                yh2Var.f16765 = ai2Var;
                                yh2Var.f16764 = a51Var;
                                yh2Var.f16759 = obj2;
                                yh2Var.f16766 = 2;
                                if (wl0Var3.mo3371(obj3, yh2Var) != uxVar) {
                                }
                                return uxVar;
                            }
                            ai2Var2 = yh2Var.f16765;
                            wl0Var2 = yh2Var.f16763;
                            zh2Var3 = yh2Var.f16762;
                            try {
                                qk0.m8597(obj4);
                                ai2Var = ai2Var2;
                                zh2Var = zh2Var3;
                            } catch (Throwable th) {
                                th = th;
                                zh2Var2 = zh2Var3;
                                ai2Var = ai2Var2;
                                zh2Var2.m9417(ai2Var);
                                throw th;
                            }
                        }
                        zh2Var2 = zh2Var;
                        wl0Var3 = wl0Var2;
                        obj = null;
                        a51Var = (a51) yh2Var.getContext().mo5993(p12.f11460);
                        obj2 = f17319.get(zh2Var2);
                        if (a51Var == null) {
                        }
                        if (obj != null) {
                        }
                        if (obj2 == uv2.f14893) {
                        }
                        yh2Var.f16762 = zh2Var2;
                        yh2Var.f16763 = wl0Var3;
                        yh2Var.f16765 = ai2Var;
                        yh2Var.f16764 = a51Var;
                        yh2Var.f16759 = obj2;
                        yh2Var.f16766 = 2;
                        if (wl0Var3.mo3371(obj3, yh2Var) != uxVar) {
                        }
                        return uxVar;
                    }
                }
                zh2Var2 = zh2Var;
                wl0Var3 = wl0Var2;
                obj = null;
                a51Var = (a51) yh2Var.getContext().mo5993(p12.f11460);
                obj2 = f17319.get(zh2Var2);
                if (a51Var == null) {
                }
                if (obj != null) {
                }
                if (obj2 == uv2.f14893) {
                }
                yh2Var.f16762 = zh2Var2;
                yh2Var.f16763 = wl0Var3;
                yh2Var.f16765 = ai2Var;
                yh2Var.f16764 = a51Var;
                yh2Var.f16759 = obj2;
                yh2Var.f16766 = 2;
                if (wl0Var3.mo3371(obj3, yh2Var) != uxVar) {
                }
                return uxVar;
            } catch (Throwable th2) {
                th = th2;
                ai2 ai2Var3 = ai2Var;
                zh2Var3 = zh2Var;
                ai2Var2 = ai2Var3;
                zh2Var2 = zh2Var3;
                ai2Var = ai2Var2;
                zh2Var2.m9417(ai2Var);
                throw th;
            }
            if (i2 != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        zh2Var = this;
        yh2Var = new yh2(zh2Var, bxVar);
        Object obj42 = yh2Var.f16760;
        i2 = yh2Var.f16766;
        uxVar = ux.f14912;
    }

    @Override // i.wq0
    /* renamed from: ۦۖ۫ */
    public final ul0 mo3459(kx kxVar, int i2, al alVar) {
        return (((i2 < 0 || i2 >= 2) && i2 != -2) || alVar != al.f2771) ? y21.m9994(this, kxVar, i2, alVar) : this;
    }

    @Override // i.wl0
    /* renamed from: ۦۖ۬ */
    public final Object mo3371(Object obj, bx bxVar) {
        if (obj == null) {
            obj = uv2.f14893;
        }
        m10366(null, obj);
        return zw2.f17509;
    }
}
