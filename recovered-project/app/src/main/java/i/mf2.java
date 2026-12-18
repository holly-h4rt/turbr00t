package i;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mf2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final co1 f9604 = new co1();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final mz f9603 = new mz(6, (byte) 0);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final yv f9605 = new yv(new uk2(2, null), 4);

    public mf2(String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [i.mf2] */
    /* JADX WARN: Type inference failed for: r6v1, types: [i.zn1] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [i.zn1] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7218(mq0 mq0Var, cx cxVar) {
        jf2 jf2Var;
        Object obj;
        int i2;
        ux uxVar;
        co1 co1Var;
        try {
            if (cxVar instanceof jf2) {
                jf2Var = (jf2) cxVar;
                int i3 = jf2Var.f7787;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    jf2Var.f7787 = i3 - Integer.MIN_VALUE;
                    obj = jf2Var.f7791;
                    i2 = jf2Var.f7787;
                    uxVar = ux.f14912;
                    if (i2 != 0) {
                        qk0.m8597(obj);
                        jf2Var.f7788 = mq0Var;
                        co1 co1Var2 = this.f9604;
                        jf2Var.f7789 = co1Var2;
                        jf2Var.f7787 = 1;
                        Object mo4019 = co1Var2.mo4019(jf2Var);
                        co1Var = co1Var2;
                        if (mo4019 == uxVar) {
                            return uxVar;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            zn1 zn1Var = (zn1) jf2Var.f7788;
                            qk0.m8597(obj);
                            this = zn1Var;
                            this.mo4021(null);
                            return obj;
                        }
                        co1 co1Var3 = jf2Var.f7789;
                        mq0Var = (mq0) jf2Var.f7788;
                        qk0.m8597(obj);
                        co1Var = co1Var3;
                    }
                    jf2Var.f7788 = co1Var;
                    jf2Var.f7789 = null;
                    jf2Var.f7787 = 2;
                    obj = mq0Var.invoke(jf2Var);
                    this = co1Var;
                    if (obj == uxVar) {
                        return uxVar;
                    }
                    this.mo4021(null);
                    return obj;
                }
            }
            if (i2 != 0) {
            }
            jf2Var.f7788 = co1Var;
            jf2Var.f7789 = null;
            jf2Var.f7787 = 2;
            obj = mq0Var.invoke(jf2Var);
            this = co1Var;
            if (obj == uxVar) {
            }
            this.mo4021(null);
            return obj;
        } catch (Throwable th) {
            this.mo4021(null);
            throw th;
        }
        jf2Var = new jf2(this, cxVar);
        obj = jf2Var.f7791;
        i2 = jf2Var.f7787;
        uxVar = ux.f14912;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Integer m7219() {
        return new Integer(((AtomicInteger) this.f9603.f9939).get());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7220(oq0 oq0Var, cx cxVar) {
        kf2 kf2Var;
        int i2;
        co1 co1Var;
        boolean z;
        Throwable th;
        if (cxVar instanceof kf2) {
            kf2Var = (kf2) cxVar;
            int i3 = kf2Var.f8400;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kf2Var.f8400 = i3 - Integer.MIN_VALUE;
                Object obj = kf2Var.f8404;
                i2 = kf2Var.f8400;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    co1 co1Var2 = this.f9604;
                    boolean m4020 = co1Var2.m4020();
                    try {
                        Object valueOf = Boolean.valueOf(m4020);
                        kf2Var.f8401 = co1Var2;
                        kf2Var.f8402 = m4020;
                        kf2Var.f8400 = 1;
                        Object invoke = oq0Var.invoke(valueOf, kf2Var);
                        Object obj2 = ux.f14912;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        co1Var = co1Var2;
                        z = m4020;
                        obj = invoke;
                    } catch (Throwable th2) {
                        co1Var = co1Var2;
                        z = m4020;
                        th = th2;
                        if (z) {
                            co1Var.mo4021(null);
                        }
                        throw th;
                    }
                } else {
                    if (i2 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = kf2Var.f8402;
                    co1Var = kf2Var.f8401;
                    try {
                        qk0.m8597(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    co1Var.mo4021(null);
                }
                return obj;
            }
        }
        kf2Var = new kf2(this, cxVar);
        Object obj3 = kf2Var.f8404;
        i2 = kf2Var.f8400;
        if (i2 != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
