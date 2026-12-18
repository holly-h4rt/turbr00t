package i;

import android.database.SQLException;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qw1 implements ms2, m12 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final AtomicBoolean f12557;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f12558;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final yu f12559;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final t9 f12560;

    public qw1(yu yuVar, boolean z) {
        yuVar.getClass();
        this.f12559 = yuVar;
        this.f12558 = z;
        this.f12560 = new t9();
        this.f12557 = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[Catch: all -> 0x0098, TryCatch #0 {all -> 0x0098, blocks: (B:11:0x004f, B:13:0x005b, B:19:0x0086, B:23:0x0069, B:24:0x006e, B:27:0x0075), top: B:10:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075 A[Catch: all -> 0x0098, TryCatch #0 {all -> 0x0098, blocks: (B:11:0x004f, B:13:0x005b, B:19:0x0086, B:23:0x0069, B:24:0x006e, B:27:0x0075), top: B:10:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8715(ls2 ls2Var, cx cxVar) {
        mw1 mw1Var;
        int i2;
        yu yuVar;
        t9 t9Var;
        String str;
        try {
            if (cxVar instanceof mw1) {
                mw1Var = (mw1) cxVar;
                int i3 = mw1Var.f9867;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    mw1Var.f9867 = i3 - Integer.MIN_VALUE;
                    Object obj = mw1Var.f9870;
                    i2 = mw1Var.f9867;
                    if (i2 != 0) {
                        qk0.m8597(obj);
                        mw1Var.f9868 = this;
                        mw1Var.f9869 = ls2Var;
                        yuVar = this.f12559;
                        mw1Var.f9871 = yuVar;
                        mw1Var.f9867 = 1;
                        Object mo4019 = yuVar.f16987.mo4019(mw1Var);
                        ux uxVar = ux.f14912;
                        if (mo4019 == uxVar) {
                            return uxVar;
                        }
                    } else {
                        if (i2 != 1) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yu yuVar2 = mw1Var.f9871;
                        ls2Var = mw1Var.f9869;
                        qw1 qw1Var = mw1Var.f9868;
                        qk0.m8597(obj);
                        yuVar = yuVar2;
                        this = qw1Var;
                    }
                    t9Var = this.f12560;
                    yu yuVar3 = this.f12559;
                    int i4 = t9Var.f13878;
                    if (t9Var.isEmpty()) {
                        str = "SAVEPOINT '" + i4 + '\'';
                    } else {
                        int ordinal = ls2Var.ordinal();
                        if (ordinal == 0) {
                            str = "BEGIN DEFERRED TRANSACTION";
                        } else if (ordinal == 1) {
                            str = "BEGIN IMMEDIATE TRANSACTION";
                        } else {
                            if (ordinal != 2) {
                                throw new RuntimeException();
                            }
                            str = "BEGIN EXCLUSIVE TRANSACTION";
                        }
                    }
                    uv2.m9558(yuVar3, str);
                    t9Var.addLast(new lw1(i4));
                    return zw2.f17509;
                }
            }
            t9Var = this.f12560;
            yu yuVar32 = this.f12559;
            int i42 = t9Var.f13878;
            if (t9Var.isEmpty()) {
            }
            uv2.m9558(yuVar32, str);
            t9Var.addLast(new lw1(i42));
            return zw2.f17509;
        } finally {
            yuVar.mo4021(null);
        }
        mw1Var = new mw1(this, cxVar);
        Object obj2 = mw1Var.f9870;
        i2 = mw1Var.f9867;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[Catch: all -> 0x00a3, TryCatch #0 {all -> 0x00a3, blocks: (B:11:0x0051, B:13:0x005b, B:15:0x0063, B:18:0x0091, B:22:0x006f, B:23:0x0083, B:24:0x0075, B:27:0x007e, B:28:0x009b, B:29:0x00a2), top: B:10:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b A[Catch: all -> 0x00a3, TRY_ENTER, TryCatch #0 {all -> 0x00a3, blocks: (B:11:0x0051, B:13:0x005b, B:15:0x0063, B:18:0x0091, B:22:0x006f, B:23:0x0083, B:24:0x0075, B:27:0x007e, B:28:0x009b, B:29:0x00a2), top: B:10:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8716(boolean z, cx cxVar) {
        nw1 nw1Var;
        int i2;
        yu yuVar;
        t9 t9Var;
        StringBuilder sb;
        String str;
        try {
            if (cxVar instanceof nw1) {
                nw1Var = (nw1) cxVar;
                int i3 = nw1Var.f10404;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    nw1Var.f10404 = i3 - Integer.MIN_VALUE;
                    Object obj = nw1Var.f10407;
                    i2 = nw1Var.f10404;
                    if (i2 != 0) {
                        qk0.m8597(obj);
                        nw1Var.f10405 = this;
                        yuVar = this.f12559;
                        nw1Var.f10406 = yuVar;
                        nw1Var.f10408 = z;
                        nw1Var.f10404 = 1;
                        Object mo4019 = yuVar.f16987.mo4019(nw1Var);
                        ux uxVar = ux.f14912;
                        if (mo4019 == uxVar) {
                            return uxVar;
                        }
                    } else {
                        if (i2 != 1) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = nw1Var.f10408;
                        yu yuVar2 = nw1Var.f10406;
                        qw1 qw1Var = nw1Var.f10405;
                        qk0.m8597(obj);
                        yuVar = yuVar2;
                        this = qw1Var;
                    }
                    t9Var = this.f12560;
                    yu yuVar3 = this.f12559;
                    if (!t9Var.isEmpty()) {
                        throw new IllegalStateException("Not in a transaction");
                    }
                    lw1 lw1Var = (lw1) lr.m6839(t9Var);
                    if (z) {
                        lw1Var.getClass();
                        if (t9Var.isEmpty()) {
                            str = "END TRANSACTION";
                        } else {
                            sb = new StringBuilder("RELEASE SAVEPOINT '");
                            sb.append(lw1Var.f9176);
                            sb.append('\'');
                            str = sb.toString();
                        }
                    } else if (t9Var.isEmpty()) {
                        str = "ROLLBACK TRANSACTION";
                    } else {
                        sb = new StringBuilder("ROLLBACK TRANSACTION TO SAVEPOINT '");
                        sb.append(lw1Var.f9176);
                        sb.append('\'');
                        str = sb.toString();
                    }
                    uv2.m9558(yuVar3, str);
                    return zw2.f17509;
                }
            }
            t9Var = this.f12560;
            yu yuVar32 = this.f12559;
            if (!t9Var.isEmpty()) {
            }
        } finally {
            yuVar.mo4021(null);
        }
        nw1Var = new nw1(this, cxVar);
        Object obj2 = nw1Var.f10407;
        i2 = nw1Var.f10404;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // i.iw1
    /* renamed from: ۦۖۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo6173(String str, mq0 mq0Var, cx cxVar) {
        pw1 pw1Var;
        int i2;
        yu yuVar;
        try {
            try {
                if (cxVar instanceof pw1) {
                    pw1Var = (pw1) cxVar;
                    int i3 = pw1Var.f11881;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        pw1Var.f11881 = i3 - Integer.MIN_VALUE;
                        Object obj = pw1Var.f11879;
                        i2 = pw1Var.f11881;
                        if (i2 != 0) {
                            qk0.m8597(obj);
                            if (this.f12557.get()) {
                                uv2.m9594(21, "Connection is recycled");
                                throw null;
                            }
                            qu quVar = (qu) pw1Var.getContext().mo5993(qu.f12518);
                            if (quVar == null || quVar.f12519 != this) {
                                uv2.m9594(21, "Attempted to use connection on a different coroutine");
                                throw null;
                            }
                            pw1Var.f11882 = this;
                            pw1Var.f11883 = str;
                            pw1Var.f11885 = mq0Var;
                            yuVar = this.f12559;
                            pw1Var.f11884 = yuVar;
                            pw1Var.f11881 = 1;
                            Object mo4019 = yuVar.f16987.mo4019(pw1Var);
                            ux uxVar = ux.f14912;
                            if (mo4019 == uxVar) {
                                return uxVar;
                            }
                        } else {
                            if (i2 != 1) {
                                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yu yuVar2 = pw1Var.f11884;
                            mq0Var = pw1Var.f11885;
                            str = pw1Var.f11883;
                            qw1 qw1Var = pw1Var.f11882;
                            qk0.m8597(obj);
                            yuVar = yuVar2;
                            this = qw1Var;
                        }
                        jw1 jw1Var = new jw1(this, this.f12559.mo6558(str));
                        Object invoke = mq0Var.invoke(jw1Var);
                        y21.m9972(jw1Var, null);
                        return invoke;
                    }
                }
                Object invoke2 = mq0Var.invoke(jw1Var);
                y21.m9972(jw1Var, null);
                return invoke2;
            } finally {
            }
            jw1 jw1Var2 = new jw1(this, this.f12559.mo6558(str));
        } finally {
            yuVar.mo4021(null);
        }
        pw1Var = new pw1(this, cxVar);
        Object obj2 = pw1Var.f11879;
        i2 = pw1Var.f11881;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8717(ls2 ls2Var, oq0 oq0Var, cx cxVar) {
        ow1 ow1Var;
        Object obj;
        int i2;
        ux uxVar;
        qw1 qw1Var;
        int i3;
        SQLException e;
        Throwable th;
        try {
            if (cxVar instanceof ow1) {
                ow1Var = (ow1) cxVar;
                int i4 = ow1Var.f10900;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    ow1Var.f10900 = i4 - Integer.MIN_VALUE;
                    obj = ow1Var.f10903;
                    i2 = ow1Var.f10900;
                    uxVar = ux.f14912;
                    Object[] objArr = 0;
                    if (i2 != 0) {
                        qk0.m8597(obj);
                        if (ls2Var == null) {
                            ls2Var = ls2.f9138;
                        }
                        ow1Var.f10901 = this;
                        ow1Var.f10902 = (Serializable) oq0Var;
                        ow1Var.f10900 = 1;
                        if (m8715(ls2Var, ow1Var) == uxVar) {
                            return uxVar;
                        }
                    } else if (i2 == 1) {
                        oq0Var = (oq0) ow1Var.f10902;
                        this = (qw1) ow1Var.f10901;
                        qk0.m8597(obj);
                    } else {
                        if (i2 == 2) {
                            i3 = ow1Var.f10904;
                            qw1Var = (qw1) ow1Var.f10901;
                            try {
                                qk0.m8597(obj);
                                boolean z = i3 != 0;
                                ow1Var.f10901 = obj;
                                ow1Var.f10900 = 3;
                                return qw1Var.m8716(z, ow1Var) == uxVar ? obj : uxVar;
                            } catch (Throwable th2) {
                                th = th2;
                                this = qw1Var;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    try {
                                        ow1Var.f10901 = th;
                                        ow1Var.f10902 = th3;
                                        ow1Var.f10900 = 5;
                                        if (this.m8716(false, ow1Var) != uxVar) {
                                            throw th3;
                                        }
                                        return uxVar;
                                    } catch (SQLException e2) {
                                        e = e2;
                                        th = th3;
                                        if (th != null) {
                                            throw e;
                                        }
                                        uv2.m9561(th, e);
                                        throw th;
                                    }
                                }
                            }
                        }
                        if (i2 == 3 || i2 == 4) {
                            Object obj2 = ow1Var.f10901;
                            qk0.m8597(obj);
                            return obj2;
                        }
                        if (i2 != 5) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = (Throwable) ow1Var.f10902;
                        th = (Throwable) ow1Var.f10901;
                        try {
                            qk0.m8597(obj);
                            throw th;
                        } catch (SQLException e3) {
                            e = e3;
                            if (th != null) {
                            }
                        }
                    }
                    kw1 kw1Var = new kw1(this, objArr == true ? 1 : 0);
                    ow1Var.f10901 = this;
                    ow1Var.f10902 = null;
                    ow1Var.f10904 = 1;
                    ow1Var.f10900 = 2;
                    obj = oq0Var.invoke(kw1Var, ow1Var);
                    if (obj != uxVar) {
                        return uxVar;
                    }
                    qw1Var = this;
                    i3 = 1;
                    if (i3 != 0) {
                    }
                    ow1Var.f10901 = obj;
                    ow1Var.f10900 = 3;
                    if (qw1Var.m8716(z, ow1Var) == uxVar) {
                    }
                }
            }
            kw1 kw1Var2 = new kw1(this, objArr == true ? 1 : 0);
            ow1Var.f10901 = this;
            ow1Var.f10902 = null;
            ow1Var.f10904 = 1;
            ow1Var.f10900 = 2;
            obj = oq0Var.invoke(kw1Var2, ow1Var);
            if (obj != uxVar) {
            }
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
        ow1Var = new ow1(this, cxVar);
        obj = ow1Var.f10903;
        i2 = ow1Var.f10900;
        uxVar = ux.f14912;
        Object[] objArr2 = 0;
        if (i2 != 0) {
        }
    }

    @Override // i.ms2
    /* renamed from: ۦۖۨ */
    public final Object mo7321(uk2 uk2Var) {
        if (this.f12557.get()) {
            uv2.m9594(21, "Connection is recycled");
            throw null;
        }
        qu quVar = (qu) uk2Var.getContext().mo5993(qu.f12518);
        if (quVar != null && quVar.f12519 == this) {
            return Boolean.valueOf(!this.f12560.isEmpty());
        }
        uv2.m9594(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // i.ms2
    /* renamed from: ۦۖ۫ */
    public final Object mo7322(ls2 ls2Var, oq0 oq0Var, uk2 uk2Var) {
        if (this.f12557.get()) {
            uv2.m9594(21, "Connection is recycled");
            throw null;
        }
        qu quVar = (qu) uk2Var.getContext().mo5993(qu.f12518);
        if (quVar != null && quVar.f12519 == this) {
            return m8717(ls2Var, oq0Var, uk2Var);
        }
        uv2.m9594(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // i.m12
    /* renamed from: ۦۖ۬ */
    public final n72 mo6638() {
        return this.f12559;
    }
}
