package i;

import com.google.firebase.datastorage.JavaDataStorage;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l00 implements pz {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final al2 f8721;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final p7 f8722;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f8724;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final p7 f8726;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public jh2 f8728;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ed1 f8730;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final sj0 f8731;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final tx f8732;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final yv f8725 = new yv(new fp(this, null), 4);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final co1 f8723 = new co1();

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final m00 f8729 = new m00();

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final al2 f8727 = new al2(new uz(this, 1));

    public l00(sj0 sj0Var, List list, ed1 ed1Var, tx txVar) {
        this.f8731 = sj0Var;
        this.f8730 = ed1Var;
        this.f8732 = txVar;
        this.f8726 = new p7(this, list);
        int i2 = 0;
        this.f8721 = new al2(new uz(this, i2));
        this.f8722 = new p7(txVar, new i00(this, i2), new xb(this, null, 8));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6649(l00 l00Var, boolean z, bx bxVar) {
        d00 d00Var;
        int i2;
        String str;
        l00 l00Var2;
        wh2 wh2Var;
        boolean z2;
        Object m7220;
        l00 l00Var3;
        ut1 ut1Var;
        if (bxVar instanceof d00) {
            d00Var = (d00) bxVar;
            int i3 = d00Var.f3954;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                d00Var.f3954 = i3 - Integer.MIN_VALUE;
                Object obj = d00Var.f3957;
                i2 = d00Var.f3954;
                ux uxVar = ux.f14912;
                bx bxVar2 = null;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    wh2 m7145 = l00Var.f8729.m7145();
                    if (m7145 instanceof qw2) {
                        str = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542";
                        jk.m6318(str);
                        return null;
                    }
                    mf2 m6656 = l00Var.m6656();
                    d00Var.f3955 = l00Var;
                    d00Var.f3956 = m7145;
                    d00Var.f3958 = z;
                    d00Var.f3954 = 1;
                    Integer m7219 = m6656.m7219();
                    if (m7219 == uxVar) {
                        return uxVar;
                    }
                    l00Var2 = l00Var;
                    wh2Var = m7145;
                    obj = m7219;
                    int intValue = ((Number) obj).intValue();
                    z2 = wh2Var instanceof lz;
                    if (!z2) {
                    }
                    if (!z2) {
                    }
                    mf2 m66562 = l00Var2.m6656();
                    if (z) {
                    }
                    obj = m7220;
                    l00Var3 = l00Var2;
                } else if (i2 == 1) {
                    z = d00Var.f3958;
                    wh2Var = d00Var.f3956;
                    l00Var2 = d00Var.f3955;
                    qk0.m8597(obj);
                    int intValue2 = ((Number) obj).intValue();
                    z2 = wh2Var instanceof lz;
                    int i4 = !z2 ? wh2Var.f15783 : -1;
                    if (!z2 && intValue2 == i4) {
                        return wh2Var;
                    }
                    mf2 m665622 = l00Var2.m6656();
                    if (z) {
                        f00 f00Var = new f00(l00Var2, i4, bxVar2, 0);
                        d00Var.f3955 = l00Var2;
                        d00Var.f3956 = null;
                        d00Var.f3954 = 3;
                        m7220 = m665622.m7220(f00Var, d00Var);
                        if (m7220 == uxVar) {
                            return uxVar;
                        }
                    } else {
                        e00 e00Var = new e00(l00Var2, null);
                        d00Var.f3955 = l00Var2;
                        d00Var.f3956 = null;
                        d00Var.f3954 = 2;
                        m7220 = m665622.m7218(e00Var, d00Var);
                        if (m7220 == uxVar) {
                            return uxVar;
                        }
                    }
                    obj = m7220;
                    l00Var3 = l00Var2;
                } else {
                    if (i2 != 2 && i2 != 3) {
                        str = "call to 'resume' before 'invoke' with coroutine";
                        jk.m6318(str);
                        return null;
                    }
                    l00Var3 = d00Var.f3955;
                    qk0.m8597(obj);
                }
                ut1Var = (ut1) obj;
                wh2 wh2Var2 = (wh2) ut1Var.f14851;
                if (((Boolean) ut1Var.f14852).booleanValue()) {
                    return wh2Var2;
                }
                l00Var3.f8729.m7147(wh2Var2);
                return wh2Var2;
            }
        }
        d00Var = new d00(l00Var, bxVar);
        Object obj2 = d00Var.f3957;
        i2 = d00Var.f3954;
        ux uxVar2 = ux.f14912;
        bx bxVar22 = null;
        if (i2 != 0) {
        }
        ut1Var = (ut1) obj2;
        wh2 wh2Var22 = (wh2) ut1Var.f14851;
        if (((Boolean) ut1Var.f14852).booleanValue()) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(2:3|(4:5|6|7|8))|73|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f2, code lost:
    
        if (r12 != r2) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0093, code lost:
    
        if (r12 != r2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d6, code lost:
    
        if (r12 != r2) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f8, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f9, code lost:
    
        r7 = r10;
        r10 = r12;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0021. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0137 A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:28:0x0125, B:30:0x0137, B:33:0x013f), top: B:27:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013f A[Catch: all -> 0x0160, TRY_LEAVE, TryCatch #0 {all -> 0x0160, blocks: (B:28:0x0125, B:30:0x0137, B:33:0x013f), top: B:27:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, i.x32, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, i.z32, java.io.Serializable] */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6650(l00 l00Var, boolean z, cx cxVar) {
        g00 g00Var;
        int i2;
        l00 l00Var2;
        Object dataStore_delegate$lambda$0;
        ay ayVar;
        boolean z2;
        z32 z32Var;
        z32 z32Var2;
        ay ayVar2;
        Object m7218;
        x32 x32Var;
        z32 z32Var3;
        l00 l00Var3;
        int i3;
        Object obj;
        if (cxVar instanceof g00) {
            g00Var = (g00) cxVar;
            int i4 = g00Var.f5845;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                g00Var.f5845 = i4 - Integer.MIN_VALUE;
                Object obj2 = g00Var.f5839;
                i2 = g00Var.f5845;
                Object obj3 = ux.f14912;
                int i5 = 1;
                bx bxVar = null;
                switch (i2) {
                    case 0:
                        qk0.m8597(obj2);
                        if (!z) {
                            mf2 m6656 = l00Var.m6656();
                            g00Var.f5840 = l00Var;
                            g00Var.f5837 = z;
                            g00Var.f5845 = 3;
                            obj2 = m6656.m7219();
                            break;
                        } else {
                            g00Var.f5840 = l00Var;
                            g00Var.f5837 = z;
                            g00Var.f5845 = 1;
                            obj2 = l00Var.m6654(g00Var);
                            break;
                        }
                        return obj3;
                    case 1:
                        z = g00Var.f5837;
                        l00Var = (l00) g00Var.f5840;
                        qk0.m8597(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        mf2 m66562 = l00Var.m6656();
                        g00Var.f5840 = l00Var;
                        g00Var.f5841 = obj2;
                        g00Var.f5837 = z;
                        g00Var.f5838 = hashCode;
                        g00Var.f5845 = 2;
                        Integer m7219 = m66562.m7219();
                        if (m7219 != obj3) {
                            l00Var3 = l00Var;
                            i3 = hashCode;
                            obj = obj2;
                            obj2 = m7219;
                            return new lz(i3, ((Number) obj2).intValue(), obj);
                        }
                        return obj3;
                    case 2:
                        i3 = g00Var.f5838;
                        z = g00Var.f5837;
                        obj = g00Var.f5841;
                        l00Var3 = (l00) g00Var.f5840;
                        try {
                            qk0.m8597(obj2);
                            return new lz(i3, ((Number) obj2).intValue(), obj);
                        } catch (ay e) {
                            ay e2 = e;
                            l00Var2 = l00Var3;
                            ?? obj4 = new Object();
                            ed1 ed1Var = l00Var2.f8730;
                            g00Var.f5840 = l00Var2;
                            g00Var.f5841 = e2;
                            g00Var.f5843 = obj4;
                            g00Var.f5842 = obj4;
                            g00Var.f5837 = z;
                            g00Var.f5845 = 5;
                            dataStore_delegate$lambda$0 = JavaDataStorage.dataStore_delegate$lambda$0(((j41) ed1Var.f4996).f7557, e2);
                            if (dataStore_delegate$lambda$0 != obj3) {
                                ayVar = e2;
                                z2 = z;
                                z32Var = obj4;
                                z32Var2 = obj4;
                                z32Var.f17119 = dataStore_delegate$lambda$0;
                                ?? obj5 = new Object();
                                try {
                                    h00 h00Var = new h00(z32Var2, l00Var2, (x32) obj5, (bx) null);
                                    g00Var.f5840 = ayVar;
                                    g00Var.f5841 = z32Var2;
                                    g00Var.f5843 = obj5;
                                    g00Var.f5842 = null;
                                    g00Var.f5845 = 6;
                                    if (z2) {
                                    }
                                    if (m7218 != obj3) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    ayVar2 = ayVar;
                                    uv2.m9561(ayVar2, th);
                                    throw ayVar2;
                                }
                            }
                            return obj3;
                        }
                    case 3:
                        z = g00Var.f5837;
                        l00Var = (l00) g00Var.f5840;
                        qk0.m8597(obj2);
                        int intValue = ((Number) obj2).intValue();
                        mf2 m66563 = l00Var.m6656();
                        f00 f00Var = new f00(l00Var, intValue, bxVar, i5);
                        g00Var.f5840 = l00Var;
                        g00Var.f5837 = z;
                        g00Var.f5845 = 4;
                        obj2 = m66563.m7220(f00Var, g00Var);
                        break;
                    case 4:
                        boolean z3 = g00Var.f5837;
                        qk0.m8597(obj2);
                        return (lz) obj2;
                    case 5:
                        z2 = g00Var.f5837;
                        z32Var = g00Var.f5842;
                        z32 z32Var4 = (z32) g00Var.f5843;
                        ayVar = (ay) g00Var.f5841;
                        l00Var2 = (l00) g00Var.f5840;
                        qk0.m8597(obj2);
                        dataStore_delegate$lambda$0 = obj2;
                        z32Var2 = z32Var4;
                        z32Var.f17119 = dataStore_delegate$lambda$0;
                        ?? obj52 = new Object();
                        h00 h00Var2 = new h00(z32Var2, l00Var2, (x32) obj52, (bx) null);
                        g00Var.f5840 = ayVar;
                        g00Var.f5841 = z32Var2;
                        g00Var.f5843 = obj52;
                        g00Var.f5842 = null;
                        g00Var.f5845 = 6;
                        if (z2) {
                            m7218 = l00Var2.m6656().m7218(new oz(h00Var2, bxVar, i5), g00Var);
                        } else {
                            l00Var2.getClass();
                            m7218 = h00Var2.invoke(g00Var);
                        }
                        if (m7218 != obj3) {
                            x32Var = obj52;
                            z32Var3 = z32Var2;
                            Object obj6 = z32Var3.f17119;
                            obj3 = new lz(obj6 != null ? obj6.hashCode() : 0, x32Var.f16055, obj6);
                        }
                        return obj3;
                    case 6:
                        x32Var = (x32) g00Var.f5843;
                        z32Var3 = (z32) g00Var.f5841;
                        ayVar2 = (ay) g00Var.f5840;
                        try {
                            qk0.m8597(obj2);
                            Object obj62 = z32Var3.f17119;
                            obj3 = new lz(obj62 != null ? obj62.hashCode() : 0, x32Var.f16055, obj62);
                            return obj3;
                        } catch (Throwable th2) {
                            th = th2;
                            uv2.m9561(ayVar2, th);
                            throw ayVar2;
                        }
                    default:
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        g00Var = new g00(l00Var, cxVar);
        Object obj22 = g00Var.f5839;
        i2 = g00Var.f5845;
        Object obj32 = ux.f14912;
        int i52 = 1;
        bx bxVar2 = null;
        switch (i2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {all -> 0x0062, blocks: (B:11:0x0047, B:13:0x004e), top: B:10:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6651(l00 l00Var, cx cxVar) {
        b00 b00Var;
        int i2;
        co1 co1Var;
        int i3;
        try {
            if (cxVar instanceof b00) {
                b00Var = (b00) cxVar;
                int i4 = b00Var.f2935;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    b00Var.f2935 = i4 - Integer.MIN_VALUE;
                    Object obj = b00Var.f2939;
                    i2 = b00Var.f2935;
                    int i5 = 1;
                    bx bxVar = null;
                    if (i2 != 0) {
                        qk0.m8597(obj);
                        co1Var = l00Var.f8723;
                        b00Var.f2936 = l00Var;
                        b00Var.f2937 = co1Var;
                        b00Var.f2935 = 1;
                        Object mo4019 = co1Var.mo4019(b00Var);
                        ux uxVar = ux.f14912;
                        if (mo4019 == uxVar) {
                            return uxVar;
                        }
                    } else {
                        if (i2 != 1) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        co1 co1Var2 = b00Var.f2937;
                        l00 l00Var2 = b00Var.f2936;
                        qk0.m8597(obj);
                        co1Var = co1Var2;
                        l00Var = l00Var2;
                    }
                    i3 = l00Var.f8724 + 1;
                    l00Var.f8724 = i3;
                    if (i3 == 1) {
                        l00Var.f8728 = qe3.m8504(l00Var.f8732, null, null, new vz(l00Var, bxVar, i5), 3);
                    }
                    co1Var.mo4021(null);
                    return zw2.f17509;
                }
            }
            i3 = l00Var.f8724 + 1;
            l00Var.f8724 = i3;
            if (i3 == 1) {
            }
            co1Var.mo4021(null);
            return zw2.f17509;
        } catch (Throwable th) {
            co1Var.mo4021(null);
            throw th;
        }
        b00Var = new b00(l00Var, cxVar);
        Object obj2 = b00Var.f2939;
        i2 = b00Var.f2935;
        int i52 = 1;
        bx bxVar2 = null;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:11:0x0047, B:13:0x004f, B:15:0x0053, B:16:0x0056), top: B:10:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6652(l00 l00Var, cx cxVar) {
        zz zzVar;
        int i2;
        co1 co1Var;
        int i3;
        try {
            if (cxVar instanceof zz) {
                zzVar = (zz) cxVar;
                int i4 = zzVar.f17523;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    zzVar.f17523 = i4 - Integer.MIN_VALUE;
                    Object obj = zzVar.f17527;
                    i2 = zzVar.f17523;
                    if (i2 != 0) {
                        qk0.m8597(obj);
                        co1Var = l00Var.f8723;
                        zzVar.f17524 = l00Var;
                        zzVar.f17525 = co1Var;
                        zzVar.f17523 = 1;
                        Object mo4019 = co1Var.mo4019(zzVar);
                        ux uxVar = ux.f14912;
                        if (mo4019 == uxVar) {
                            return uxVar;
                        }
                    } else {
                        if (i2 != 1) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        co1 co1Var2 = zzVar.f17525;
                        l00 l00Var2 = zzVar.f17524;
                        qk0.m8597(obj);
                        co1Var = co1Var2;
                        l00Var = l00Var2;
                    }
                    i3 = l00Var.f8724 - 1;
                    l00Var.f8724 = i3;
                    if (i3 == 0) {
                        jh2 jh2Var = l00Var.f8728;
                        if (jh2Var != null) {
                            jh2Var.mo3328(null);
                        }
                        l00Var.f8728 = null;
                    }
                    co1Var.mo4021(null);
                    return zw2.f17509;
                }
            }
            i3 = l00Var.f8724 - 1;
            l00Var.f8724 = i3;
            if (i3 == 0) {
            }
            co1Var.mo4021(null);
            return zw2.f17509;
        } catch (Throwable th) {
            co1Var.mo4021(null);
            throw th;
        }
        zzVar = new zz(l00Var, cxVar);
        Object obj2 = zzVar.f17527;
        i2 = zzVar.f17523;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0049  */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6653(l00 l00Var, nl1 nl1Var, cx cxVar) {
        a00 a00Var;
        int i2;
        l00 l00Var2;
        nl1 nl1Var2;
        xs xsVar;
        xs xsVar2;
        xs xsVar3;
        Throwable m3675;
        if (cxVar instanceof a00) {
            a00Var = (a00) cxVar;
            int i3 = a00Var.f2459;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                a00Var.f2459 = i3 - Integer.MIN_VALUE;
                Object obj = a00Var.f2462;
                i2 = a00Var.f2459;
                ux uxVar = ux.f14912;
                if (i2 == 0) {
                    try {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                xs xsVar4 = a00Var.f2463;
                                l00Var2 = a00Var.f2461;
                                nl1Var2 = (nl1) a00Var.f2460;
                                qk0.m8597(obj);
                                xsVar2 = xsVar4;
                                try {
                                    oq0 oq0Var = nl1Var2.f10291;
                                    kx kxVar = nl1Var2.f10289;
                                    a00Var.f2460 = xsVar2;
                                    a00Var.f2461 = null;
                                    a00Var.f2463 = null;
                                    a00Var.f2459 = 3;
                                    obj = l00Var2.m6656().m7218(new h00(l00Var2, kxVar, oq0Var, (bx) null), a00Var);
                                    xsVar3 = xsVar2;
                                    if (obj == uxVar) {
                                        return uxVar;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    xsVar = xsVar2;
                                    l00Var = xsVar;
                                    obj = new a62(th);
                                    xsVar3 = l00Var;
                                    m3675 = b62.m3675(obj);
                                    if (m3675 != null) {
                                    }
                                    xsVar3.m5996(obj);
                                    return zw2.f17509;
                                }
                            } else if (i2 != 3) {
                                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        xs xsVar5 = (xs) a00Var.f2460;
                        qk0.m8597(obj);
                        xsVar3 = xsVar5;
                    } catch (Throwable th2) {
                        th = th2;
                        obj = new a62(th);
                        xsVar3 = l00Var;
                        m3675 = b62.m3675(obj);
                        if (m3675 != null) {
                        }
                        xsVar3.m5996(obj);
                        return zw2.f17509;
                    }
                } else {
                    qk0.m8597(obj);
                    xsVar = nl1Var.f10290;
                    try {
                        wh2 m7145 = l00Var.f8729.m7145();
                        if (m7145 instanceof lz) {
                            oq0 oq0Var2 = nl1Var.f10291;
                            kx kxVar2 = nl1Var.f10289;
                            a00Var.f2460 = xsVar;
                            a00Var.f2459 = 1;
                            Object m7218 = l00Var.m6656().m7218(new h00(l00Var, kxVar2, oq0Var2, (bx) null), a00Var);
                            if (m7218 == uxVar) {
                                return uxVar;
                            }
                            obj = m7218;
                            xsVar3 = xsVar;
                        } else {
                            if (!(m7145 instanceof r12 ? true : m7145 instanceof qw2)) {
                                if (m7145 instanceof ek0) {
                                    throw ((ek0) m7145).f5071;
                                }
                                throw new RuntimeException();
                            }
                            if (m7145 != nl1Var.f10292) {
                                m7145.getClass();
                                throw ((r12) m7145).f12666;
                            }
                            a00Var.f2460 = nl1Var;
                            a00Var.f2461 = l00Var;
                            a00Var.f2463 = xsVar;
                            a00Var.f2459 = 2;
                            if (l00Var.m6657(a00Var) == uxVar) {
                                return uxVar;
                            }
                            nl1Var2 = nl1Var;
                            l00Var2 = l00Var;
                            xsVar2 = xsVar;
                            oq0 oq0Var3 = nl1Var2.f10291;
                            kx kxVar3 = nl1Var2.f10289;
                            a00Var.f2460 = xsVar2;
                            a00Var.f2461 = null;
                            a00Var.f2463 = null;
                            a00Var.f2459 = 3;
                            obj = l00Var2.m6656().m7218(new h00(l00Var2, kxVar3, oq0Var3, (bx) null), a00Var);
                            xsVar3 = xsVar2;
                            if (obj == uxVar) {
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        l00Var = xsVar;
                        obj = new a62(th);
                        xsVar3 = l00Var;
                        m3675 = b62.m3675(obj);
                        if (m3675 != null) {
                        }
                        xsVar3.m5996(obj);
                        return zw2.f17509;
                    }
                }
                m3675 = b62.m3675(obj);
                if (m3675 != null) {
                    xsVar3.getClass();
                    obj = new at(false, m3675);
                }
                xsVar3.m5996(obj);
                return zw2.f17509;
            }
        }
        a00Var = new a00(l00Var, cxVar);
        Object obj2 = a00Var.f2462;
        i2 = a00Var.f2459;
        ux uxVar2 = ux.f14912;
        if (i2 == 0) {
        }
        m3675 = b62.m3675(obj2);
        if (m3675 != null) {
        }
        xsVar3.m5996(obj2);
        return zw2.f17509;
    }

    @Override // i.pz
    public final ul0 getData() {
        return this.f8725;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final Object m6654(cx cxVar) {
        return ((vj0) this.f8727.getValue()).m9703(new xz(3, (bx) null), cxVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, i.x32] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m6655(Object obj, boolean z, cx cxVar) {
        j00 j00Var;
        int i2;
        Object obj2;
        x32 x32Var;
        if (cxVar instanceof j00) {
            j00Var = (j00) cxVar;
            int i3 = j00Var.f7478;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                j00Var.f7478 = i3 - Integer.MIN_VALUE;
                Object obj3 = j00Var.f7477;
                i2 = j00Var.f7478;
                if (i2 != 0) {
                    qk0.m8597(obj3);
                    ?? obj4 = new Object();
                    vj0 vj0Var = (vj0) this.f8727.getValue();
                    k00 k00Var = new k00(obj4, this, obj, z, null);
                    j00Var.f7476 = obj4;
                    j00Var.f7478 = 1;
                    Object m9702 = vj0Var.m9702(k00Var, j00Var);
                    obj2 = ux.f14912;
                    if (m9702 != obj2) {
                        x32Var = obj4;
                    }
                    return obj2;
                }
                if (i2 != 1) {
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32Var = j00Var.f7476;
                qk0.m8597(obj3);
                obj2 = new Integer(x32Var.f16055);
                return obj2;
            }
        }
        j00Var = new j00(this, cxVar);
        Object obj32 = j00Var.f7477;
        i2 = j00Var.f7478;
        if (i2 != 0) {
        }
        obj2 = new Integer(x32Var.f16055);
        return obj2;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final mf2 m6656() {
        return (mf2) this.f8721.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m6657(cx cxVar) {
        c00 c00Var;
        int i2;
        Object obj;
        int intValue;
        l00 l00Var;
        int i3;
        Throwable th;
        p7 p7Var;
        try {
            if (cxVar instanceof c00) {
                c00Var = (c00) cxVar;
                int i4 = c00Var.f3517;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    c00Var.f3517 = i4 - Integer.MIN_VALUE;
                    Object obj2 = c00Var.f3521;
                    i2 = c00Var.f3517;
                    obj = ux.f14912;
                    if (i2 != 0) {
                        qk0.m8597(obj2);
                        mf2 m6656 = m6656();
                        c00Var.f3518 = this;
                        c00Var.f3517 = 1;
                        obj2 = m6656.m7219();
                        if (obj2 == obj) {
                            return obj;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i3 = c00Var.f3519;
                            l00Var = c00Var.f3518;
                            try {
                                qk0.m8597(obj2);
                                return zw2.f17509;
                            } catch (Throwable th2) {
                                th = th2;
                                l00Var.f8729.m7147(new r12(i3, th));
                                throw th;
                            }
                        }
                        this = c00Var.f3518;
                        qk0.m8597(obj2);
                    }
                    intValue = ((Number) obj2).intValue();
                    p7Var = this.f8726;
                    c00Var.f3518 = this;
                    c00Var.f3519 = intValue;
                    c00Var.f3517 = 2;
                    if (p7Var.m8093(c00Var) == obj) {
                        return obj;
                    }
                    return zw2.f17509;
                }
            }
            p7Var = this.f8726;
            c00Var.f3518 = this;
            c00Var.f3519 = intValue;
            c00Var.f3517 = 2;
            if (p7Var.m8093(c00Var) == obj) {
            }
            return zw2.f17509;
        } catch (Throwable th3) {
            l00Var = this;
            i3 = intValue;
            th = th3;
            l00Var.f8729.m7147(new r12(i3, th));
            throw th;
        }
        c00Var = new c00(this, cxVar);
        Object obj22 = c00Var.f3521;
        i2 = c00Var.f3517;
        obj = ux.f14912;
        if (i2 != 0) {
        }
        intValue = ((Number) obj22).intValue();
    }

    @Override // i.pz
    /* renamed from: ۦۖ۫ */
    public final Object mo6174(oq0 oq0Var, uk2 uk2Var) {
        rx2 rx2Var = (rx2) uk2Var.getContext().mo5993(p12.O);
        if (rx2Var != null) {
            rx2Var.m8929(this);
        }
        return qe3.m8536(new rx2(rx2Var, this), new fp(this, oq0Var, null, 3), uk2Var);
    }
}
