package i;

import android.database.sqlite.SQLiteDatabase;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pk2 implements ms2, m12 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final kk2 f11731;

    public pk2(kk2 kk2Var) {
        this.f11731 = kk2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8216(ls2 ls2Var, oq0 oq0Var, cx cxVar) {
        ok2 ok2Var;
        int i2;
        bq0 bq0Var;
        Throwable th;
        Object invoke;
        Object obj;
        pk2 pk2Var;
        bq0 bq0Var2;
        if (cxVar instanceof ok2) {
            ok2Var = (ok2) cxVar;
            int i3 = ok2Var.f10772;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ok2Var.f10772 = i3 - Integer.MIN_VALUE;
                Object obj2 = ok2Var.f10776;
                i2 = ok2Var.f10772;
                if (i2 != 0) {
                    qk0.m8597(obj2);
                    bq0Var = this.f11731.f8454;
                    bq0Var.m3820();
                    int ordinal = ls2Var.ordinal();
                    if (ordinal == 0) {
                        SQLiteDatabase sQLiteDatabase = bq0Var.f3378;
                        s71 s71Var = bq0.f3374;
                        if (((Method) s71Var.getValue()) != null) {
                            s71 s71Var2 = bq0.f3376;
                            if (((Method) s71Var2.getValue()) != null) {
                                Method method = (Method) s71Var.getValue();
                                method.getClass();
                                Method method2 = (Method) s71Var2.getValue();
                                method2.getClass();
                                Object invoke2 = method2.invoke(sQLiteDatabase, null);
                                if (invoke2 != null) {
                                    method.invoke(invoke2, 0, null, 0, null);
                                } else {
                                    jk.m6318("Required value was null.");
                                }
                                Object kw1Var = new kw1(this, 1);
                                ok2Var.f10773 = this;
                                ok2Var.f10774 = bq0Var;
                                ok2Var.f10772 = 1;
                                invoke = oq0Var.invoke(kw1Var, ok2Var);
                                obj = ux.f14912;
                                if (invoke != obj) {
                                }
                            }
                        }
                        bq0Var.m3817();
                        Object kw1Var2 = new kw1(this, 1);
                        ok2Var.f10773 = this;
                        ok2Var.f10774 = bq0Var;
                        ok2Var.f10772 = 1;
                        invoke = oq0Var.invoke(kw1Var2, ok2Var);
                        obj = ux.f14912;
                        if (invoke != obj) {
                        }
                    } else if (ordinal != 1) {
                        if (ordinal != 2) {
                            jw0.m6365();
                            return null;
                        }
                        bq0Var.m3817();
                        try {
                            Object kw1Var22 = new kw1(this, 1);
                            ok2Var.f10773 = this;
                            ok2Var.f10774 = bq0Var;
                            ok2Var.f10772 = 1;
                            invoke = oq0Var.invoke(kw1Var22, ok2Var);
                            obj = ux.f14912;
                            if (invoke != obj) {
                                return obj;
                            }
                            pk2Var = this;
                            bq0Var2 = bq0Var;
                            obj2 = invoke;
                        } catch (Throwable th2) {
                            th = th2;
                            bq0Var.m3815();
                            if (!bq0Var.m3820()) {
                            }
                        }
                    } else {
                        bq0Var.m3816();
                        Object kw1Var222 = new kw1(this, 1);
                        ok2Var.f10773 = this;
                        ok2Var.f10774 = bq0Var;
                        ok2Var.f10772 = 1;
                        invoke = oq0Var.invoke(kw1Var222, ok2Var);
                        obj = ux.f14912;
                        if (invoke != obj) {
                        }
                    }
                } else {
                    if (i2 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bq0Var2 = ok2Var.f10774;
                    pk2Var = ok2Var.f10773;
                    try {
                        qk0.m8597(obj2);
                    } catch (Throwable th3) {
                        th = th3;
                        bq0Var = bq0Var2;
                        this = pk2Var;
                        bq0Var.m3815();
                        if (!bq0Var.m3820()) {
                            throw th;
                        }
                        this.getClass();
                        throw th;
                    }
                }
                bq0Var2.m3819();
                bq0Var2.m3815();
                if (!bq0Var2.m3820()) {
                    pk2Var.getClass();
                }
                return obj2;
            }
        }
        ok2Var = new ok2(this, cxVar);
        Object obj22 = ok2Var.f10776;
        i2 = ok2Var.f10772;
        if (i2 != 0) {
        }
        bq0Var2.m3819();
        bq0Var2.m3815();
        if (!bq0Var2.m3820()) {
        }
        return obj22;
    }

    @Override // i.iw1
    /* renamed from: ۦۖۢ */
    public final Object mo6173(String str, mq0 mq0Var, cx cxVar) {
        tk2 mo6558 = this.f11731.mo6558(str);
        try {
            Object invoke = mq0Var.invoke(mo6558);
            y21.m9972(mo6558, null);
            return invoke;
        } finally {
        }
    }

    @Override // i.ms2
    /* renamed from: ۦۖۨ */
    public final Object mo7321(uk2 uk2Var) {
        return Boolean.valueOf(this.f11731.f8454.m3820());
    }

    @Override // i.ms2
    /* renamed from: ۦۖ۫ */
    public final Object mo7322(ls2 ls2Var, oq0 oq0Var, uk2 uk2Var) {
        return m8216(ls2Var, oq0Var, uk2Var);
    }

    @Override // i.m12
    /* renamed from: ۦۖ۬ */
    public final n72 mo6638() {
        return this.f11731;
    }
}
