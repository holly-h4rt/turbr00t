package i;

import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ne3 extends wj0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final zu1 f10229;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final zu1 f10230;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final LinkedHashMap f10231;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final wj0 f10232;

    static {
        String str = zu1.f17489;
        f10229 = bu0.m3837("/");
    }

    public ne3(zu1 zu1Var, wj0 wj0Var, LinkedHashMap linkedHashMap) {
        this.f10230 = zu1Var;
        this.f10232 = wj0Var;
        this.f10231 = linkedHashMap;
    }

    @Override // i.wj0
    /* renamed from: ۦۖۛ */
    public final void mo7182(zu1 zu1Var) {
        zu1Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // i.wj0
    /* renamed from: ۦۖ۟ */
    public final void mo7183(zu1 zu1Var) {
        zu1Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // i.wj0
    /* renamed from: ۦۖ۠ */
    public final void mo7184(zu1 zu1Var, zu1 zu1Var2) {
        zu1Var.getClass();
        zu1Var2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // i.wj0
    /* renamed from: ۦۖۢ */
    public final nf2 mo7185(zu1 zu1Var) {
        zu1Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // i.wj0
    /* renamed from: ۦۗۖ */
    public final r61 mo7186(zu1 zu1Var) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // i.wj0
    /* renamed from: ۦۗۢ */
    public final List mo7187(zu1 zu1Var) {
        zu1 zu1Var2 = f10229;
        zu1Var2.getClass();
        me3 me3Var = (me3) this.f10231.get(c.m3878(zu1Var2, zu1Var, true));
        if (me3Var != null) {
            return lr.m6836(me3Var.f9578);
        }
        c53.m3922(zu1Var, "not a directory: ");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0111  */
    @Override // i.wj0
    /* renamed from: ۦۗۦ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c30 mo7188(zu1 zu1Var) {
        Long valueOf;
        Long l;
        long time;
        Long l2;
        Long l3;
        Long valueOf2;
        Throwable th;
        Throwable th2;
        zu1Var.getClass();
        zu1 zu1Var2 = f10229;
        zu1Var2.getClass();
        me3 me3Var = (me3) this.f10231.get(c.m3878(zu1Var2, zu1Var, true));
        if (me3Var == null) {
            return null;
        }
        long j = me3Var.f9591;
        if (j != -1) {
            r61 mo7186 = this.f10232.mo7186(this.f10230);
            try {
                b22 b22Var = new b22(mo7186.m8763(j));
                try {
                    me3Var = qe3.m8529(b22Var, me3Var);
                    me3Var.getClass();
                    try {
                        b22Var.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        b22Var.close();
                    } catch (Throwable th5) {
                        uv2.m9561(th4, th5);
                    }
                    th2 = th4;
                    me3Var = null;
                }
            } catch (Throwable th6) {
                if (mo7186 != null) {
                    try {
                        mo7186.close();
                    } catch (Throwable th7) {
                        uv2.m9561(th6, th7);
                    }
                }
                th = th6;
                me3Var = null;
            }
            if (th2 != null) {
                throw th2;
            }
            try {
                mo7186.close();
                th = null;
            } catch (Throwable th8) {
                th = th8;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z = me3Var.f9592;
        boolean z2 = !z;
        Long valueOf3 = z ? null : Long.valueOf(me3Var.f9586);
        Long l4 = me3Var.f9579;
        if (l4 != null) {
            valueOf = Long.valueOf((l4.longValue() / 10000) - 11644473600000L);
        } else {
            valueOf = me3Var.f9583 != null ? Long.valueOf(r0.intValue() * 1000) : null;
        }
        Long l5 = me3Var.f9581;
        if (l5 != null) {
            time = (l5.longValue() / 10000) - 11644473600000L;
        } else {
            if (me3Var.f9580 == null) {
                int i2 = me3Var.f9589;
                if (i2 != -1) {
                    int i3 = me3Var.f9588;
                    if (i2 != -1) {
                        int i4 = (i2 >> 11) & 31;
                        int i5 = (i2 >> 5) & 63;
                        int i6 = (i2 & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i3 >> 9) & 127) + 1980, ((i3 >> 5) & 15) - 1, i3 & 31, i4, i5, i6);
                        time = gregorianCalendar.getTime().getTime();
                    }
                }
                l = null;
                l2 = me3Var.f9582;
                if (l2 == null) {
                    valueOf2 = Long.valueOf((l2.longValue() / 10000) - 11644473600000L);
                } else {
                    if (me3Var.f9584 == null) {
                        l3 = null;
                        return new c30(z2, z, null, valueOf3, valueOf, l, l3);
                    }
                    valueOf2 = Long.valueOf(r1.intValue() * 1000);
                }
                l3 = valueOf2;
                return new c30(z2, z, null, valueOf3, valueOf, l, l3);
            }
            time = r2.intValue() * 1000;
        }
        l = Long.valueOf(time);
        l2 = me3Var.f9582;
        if (l2 == null) {
        }
        l3 = valueOf2;
        return new c30(z2, z, null, valueOf3, valueOf, l, l3);
    }

    @Override // i.wj0
    /* renamed from: ۦۘۧ */
    public final fg2 mo7189(zu1 zu1Var) {
        Throwable th;
        b22 b22Var;
        zu1Var.getClass();
        zu1 zu1Var2 = f10229;
        zu1Var2.getClass();
        me3 me3Var = (me3) this.f10231.get(c.m3878(zu1Var2, zu1Var, true));
        if (me3Var == null) {
            l50.m6674(zu1Var, "no such file: ");
            return null;
        }
        long j = me3Var.f9586;
        r61 mo7186 = this.f10232.mo7186(this.f10230);
        try {
            b22Var = new b22(mo7186.m8763(me3Var.f9591));
            try {
                mo7186.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (mo7186 != null) {
                try {
                    mo7186.close();
                } catch (Throwable th4) {
                    uv2.m9561(th3, th4);
                }
            }
            th = th3;
            b22Var = null;
        }
        if (th != null) {
            throw th;
        }
        b22Var.getClass();
        qe3.m8529(b22Var, null);
        if (me3Var.f9590 == 0) {
            return new cl0(b22Var, j, true);
        }
        return new cl0(new z11(new b22(new cl0(b22Var, me3Var.f9585, true)), new Inflater(true)), j, false);
    }

    @Override // i.wj0
    /* renamed from: ۦۘ۬ */
    public final nf2 mo7190(zu1 zu1Var) {
        zu1Var.getClass();
        throw new IOException("zip file systems are read-only");
    }
}
