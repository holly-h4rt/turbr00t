package i;

import android.database.SQLException;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uu implements ru {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final long f14857;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final hw1 f14858;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final hw1 f14859;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final AtomicBoolean f14860;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ThreadLocal f14861;

    public uu(yy yyVar) {
        this.f14861 = new ThreadLocal();
        this.f14860 = new AtomicBoolean(false);
        hq hqVar = gd0.f6101;
        this.f14857 = uv2.m9588(30);
        hw1 hw1Var = new hw1(new ga(yyVar, 2), 1);
        this.f14858 = hw1Var;
        this.f14859 = hw1Var;
    }

    public uu(final yy yyVar, final String str, int i2) {
        str.getClass();
        this.f14861 = new ThreadLocal();
        final int i3 = 0;
        this.f14860 = new AtomicBoolean(false);
        hq hqVar = gd0.f6101;
        this.f14857 = uv2.m9588(30);
        if (i2 <= 0) {
            jk.m6316("Maximum number of readers must be greater than 0");
            throw null;
        }
        this.f14858 = new hw1(new lq0() { // from class: i.su
            @Override // i.lq0
            public final Object invoke() {
                int i4 = i3;
                n72 mo5108 = yyVar.mo5108(str);
                if (i4 == 0) {
                    uv2.m9558(mo5108, "PRAGMA query_only = 1");
                }
                return mo5108;
            }
        }, i2);
        final int i4 = 1;
        this.f14859 = new hw1(new lq0() { // from class: i.su
            @Override // i.lq0
            public final Object invoke() {
                int i42 = i4;
                n72 mo5108 = yyVar.mo5108(str);
                if (i42 == 0) {
                    uv2.m9558(mo5108, "PRAGMA query_only = 1");
                }
                return mo5108;
            }
        }, 1);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f14860.compareAndSet(false, true)) {
            this.f14858.m5955();
            this.f14859.m5955();
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9548(boolean z) {
        String str = z ? "reader" : "writer";
        StringBuilder sb = new StringBuilder();
        sb.append("Timed out attempting to acquire a " + str + " connection.");
        sb.append("\n\nWriter pool:\n");
        this.f14859.m5957(sb);
        sb.append("Reader pool:");
        sb.append('\n');
        this.f14858.m5957(sb);
        uv2.m9594(5, sb.toString());
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0182 A[Catch: all -> 0x019a, TRY_LEAVE, TryCatch #7 {all -> 0x019a, blocks: (B:17:0x017c, B:19:0x0182, B:26:0x018c, B:21:0x0191), top: B:16:0x017c }] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011f A[Catch: all -> 0x01a8, TryCatch #6 {all -> 0x01a8, blocks: (B:63:0x0119, B:65:0x011f, B:69:0x0138, B:70:0x013d, B:74:0x0147, B:79:0x019b, B:80:0x01a2, B:81:0x01a3, B:82:0x01a4, B:83:0x01a7), top: B:62:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a4 A[Catch: all -> 0x01a8, TryCatch #6 {all -> 0x01a8, blocks: (B:63:0x0119, B:65:0x011f, B:69:0x0138, B:70:0x013d, B:74:0x0147, B:79:0x019b, B:80:0x01a2, B:81:0x01a3, B:82:0x01a4, B:83:0x01a7), top: B:62:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x006c  */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, i.z32] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, i.z32] */
    @Override // i.ru
    /* renamed from: ۦۗۤ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo6771(boolean z, oq0 oq0Var, cx cxVar) {
        tu tuVar;
        int i2;
        hw1 hw1Var;
        z32 obj;
        hw1 hw1Var2;
        z32 z32Var;
        oq0 oq0Var2;
        kx kxVar;
        uu uuVar;
        boolean z2;
        z32 z32Var2;
        z32 z32Var3;
        hw1 hw1Var3;
        yu yuVar;
        qw1 qw1Var;
        qw1 qw1Var2;
        try {
            if (cxVar instanceof tu) {
                tuVar = (tu) cxVar;
                int i3 = tuVar.f14259;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    tuVar.f14259 = i3 - Integer.MIN_VALUE;
                    Object obj2 = tuVar.f14260;
                    i2 = tuVar.f14259;
                    ux uxVar = ux.f14912;
                    int i4 = 4;
                    int i5 = 1;
                    kx kxVar2 = null;
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    Object[] objArr3 = 0;
                    Object[] objArr4 = 0;
                    if (i2 != 0) {
                        qk0.m8597(obj2);
                        if (this.f14860.get()) {
                            uv2.m9594(21, "Connection pool is closed");
                            throw null;
                        }
                        ThreadLocal threadLocal = this.f14861;
                        qw1 qw1Var3 = (qw1) threadLocal.get();
                        hq hqVar = qu.f12518;
                        if (qw1Var3 == null) {
                            qu quVar = (qu) tuVar.getContext().mo5993(hqVar);
                            qw1Var3 = quVar != null ? quVar.f12519 : null;
                        }
                        if (qw1Var3 == null) {
                            hw1Var = z ? this.f14858 : this.f14859;
                            obj = new Object();
                            try {
                                kx context = tuVar.getContext();
                                ?? obj3 = new Object();
                                try {
                                    long j = this.f14857;
                                    fp fpVar = new fp(obj3, hw1Var, objArr == true ? 1 : 0, i5);
                                    tuVar.f14255 = this;
                                    tuVar.f14256 = (Serializable) oq0Var;
                                    tuVar.f14258 = hw1Var;
                                    tuVar.f14257 = obj;
                                    tuVar.f14252 = context;
                                    tuVar.f14253 = obj3;
                                    tuVar.f14254 = z;
                                    tuVar.f14259 = 3;
                                    if (gi.m5623(j, fpVar, tuVar) != uxVar) {
                                        hw1Var2 = hw1Var;
                                        z32Var = obj;
                                        oq0Var2 = oq0Var;
                                        kxVar = context;
                                        uuVar = this;
                                        z2 = z;
                                        z32Var2 = obj3;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    hw1Var2 = hw1Var;
                                    z32Var = obj;
                                    oq0Var2 = oq0Var;
                                    kxVar = context;
                                    uuVar = this;
                                    z2 = z;
                                    z32Var2 = obj3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        } else {
                            if (!z && qw1Var3.f12558) {
                                uv2.m9594(1, "Cannot upgrade connection from reader to writer");
                                throw null;
                            }
                            if (tuVar.getContext().mo5993(hqVar) == null) {
                                kx m10019 = y21.m10019(new qu(qw1Var3), new qm2(qw1Var3, threadLocal));
                                xb xbVar = new xb(oq0Var, qw1Var3, objArr2 == true ? 1 : 0, i4);
                                tuVar.f14259 = 1;
                                Object m8536 = qe3.m8536(m10019, xbVar, tuVar);
                                if (m8536 != uxVar) {
                                    return m8536;
                                }
                            } else {
                                tuVar.f14259 = 2;
                                Object invoke = oq0Var.invoke(qw1Var3, tuVar);
                                if (invoke != uxVar) {
                                    return invoke;
                                }
                            }
                        }
                        return uxVar;
                    }
                    if (i2 == 1 || i2 == 2) {
                        qk0.m8597(obj2);
                        return obj2;
                    }
                    if (i2 == 3) {
                        z2 = tuVar.f14254;
                        z32Var2 = tuVar.f14253;
                        kxVar = tuVar.f14252;
                        z32Var = tuVar.f14257;
                        hw1Var2 = tuVar.f14258;
                        oq0Var2 = (oq0) tuVar.f14256;
                        uuVar = (uu) tuVar.f14255;
                        try {
                            qk0.m8597(obj2);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        if (i2 != 4) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z32Var3 = (z32) tuVar.f14256;
                        hw1Var3 = (hw1) tuVar.f14255;
                        try {
                            qk0.m8597(obj2);
                            try {
                                qw1Var2 = (qw1) z32Var3.f17119;
                                if (qw1Var2 != null) {
                                    return obj2;
                                }
                                if (qw1Var2.f12557.compareAndSet(false, true)) {
                                    try {
                                        uv2.m9558(qw1Var2.f12559, "ROLLBACK TRANSACTION");
                                    } catch (SQLException unused) {
                                    }
                                }
                                yu yuVar2 = qw1Var2.f12559;
                                yuVar2.f16989 = null;
                                yuVar2.f16988 = null;
                                hw1Var3.m5954(yuVar2);
                                return obj2;
                            } catch (Throwable unused2) {
                                return obj2;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            obj = z32Var3;
                            hw1Var = hw1Var3;
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    th = null;
                    yuVar = (yu) z32Var2.f17119;
                    if (yuVar == null) {
                        kxVar.getClass();
                        yuVar.f16989 = kxVar;
                        yuVar.f16988 = new Throwable();
                        qw1Var = new qw1(yuVar, uuVar.f14858 != uuVar.f14859 && z2);
                    } else {
                        qw1Var = null;
                    }
                    z32Var.f17119 = qw1Var;
                    if (!(th instanceof en2)) {
                        uuVar.m9548(z2);
                        throw null;
                    }
                    if (th != null) {
                        throw th;
                    }
                    if (qw1Var == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    uuVar.getClass();
                    qu quVar2 = new qu(qw1Var);
                    ThreadLocal threadLocal2 = uuVar.f14861;
                    threadLocal2.getClass();
                    kx m100192 = y21.m10019(quVar2, new qm2(qw1Var, threadLocal2));
                    xb xbVar2 = new xb(oq0Var2, z32Var, objArr3 == true ? 1 : 0, 5);
                    tuVar.f14255 = hw1Var2;
                    tuVar.f14256 = z32Var;
                    tuVar.f14258 = null;
                    tuVar.f14257 = null;
                    tuVar.f14252 = null;
                    tuVar.f14253 = null;
                    tuVar.f14259 = 4;
                    obj2 = qe3.m8536(m100192, xbVar2, tuVar);
                    if (obj2 != uxVar) {
                        z32Var3 = z32Var;
                        hw1Var3 = hw1Var2;
                        qw1Var2 = (qw1) z32Var3.f17119;
                        if (qw1Var2 != null) {
                        }
                    }
                    return uxVar;
                }
            }
            yuVar = (yu) z32Var2.f17119;
            if (yuVar == null) {
            }
            z32Var.f17119 = qw1Var;
            if (!(th instanceof en2)) {
            }
        } catch (Throwable th5) {
            th = th5;
            z32Var3 = z32Var;
            hw1Var3 = hw1Var2;
            obj = z32Var3;
            hw1Var = hw1Var3;
            throw th;
        }
        tuVar = new tu(this, cxVar);
        Object obj22 = tuVar.f14260;
        i2 = tuVar.f14259;
        ux uxVar2 = ux.f14912;
        int i42 = 4;
        int i52 = 1;
        kx kxVar22 = null;
        Object[] objArr5 = 0;
        Object[] objArr22 = 0;
        Object[] objArr32 = 0;
        Object[] objArr42 = 0;
        if (i2 != 0) {
        }
        th = null;
    }
}
