package i;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bu2 {

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final String[] f3425 = {"INSERT", "UPDATE", "DELETE"};

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final d31 f3427;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f3429;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final m00 f3430;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final String[] f3432;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final qm f3433;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final LinkedHashMap f3434;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final WorkDatabase_Impl f3435;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final LinkedHashMap f3436;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final AtomicBoolean f3431 = new AtomicBoolean(false);

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public lq0 f3426 = new qb(9);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final LinkedHashMap f3428 = new LinkedHashMap();

    public bu2(WorkDatabase_Impl workDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z, d31 d31Var) {
        String str;
        this.f3435 = workDatabase_Impl;
        this.f3434 = linkedHashMap;
        this.f3436 = linkedHashMap2;
        this.f3429 = z;
        this.f3427 = d31Var;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = strArr[i2];
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            lowerCase.getClass();
            this.f3428.put(lowerCase, Integer.valueOf(i2));
            String str3 = (String) this.f3434.get(strArr[i2]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                str.getClass();
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i2] = lowerCase;
        }
        this.f3432 = strArr2;
        for (Map.Entry entry : this.f3434.entrySet()) {
            String str4 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase2 = str4.toLowerCase(locale2);
            lowerCase2.getClass();
            if (this.f3428.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase3.getClass();
                LinkedHashMap linkedHashMap3 = this.f3428;
                linkedHashMap3.put(lowerCase3, kh1.m6545(linkedHashMap3, lowerCase2));
            }
        }
        this.f3433 = new qm(this.f3432.length);
        this.f3430 = new m00(this.f3432.length);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r3v5, types: [i.iw1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x008c -> B:10:0x0090). Please report as a decompilation issue!!! */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m3849(bu2 bu2Var, ms2 ms2Var, int i2, cx cxVar) {
        yt2 yt2Var;
        int i3;
        String str;
        int i4;
        ms2 ms2Var2;
        int i5;
        String[] strArr;
        bu2Var.getClass();
        if (cxVar instanceof yt2) {
            yt2Var = (yt2) cxVar;
            int i6 = yt2Var.f16985;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                yt2Var.f16985 = i6 - Integer.MIN_VALUE;
                Object obj = yt2Var.f16979;
                i3 = yt2Var.f16985;
                if (i3 != 0) {
                    qk0.m8597(obj);
                    str = bu2Var.f3432[i2];
                    i4 = 3;
                    ms2Var2 = ms2Var;
                    i5 = 0;
                    strArr = f3425;
                    if (i5 < i4) {
                    }
                } else {
                    if (i3 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i4 = yt2Var.f16978;
                    i5 = yt2Var.f16983;
                    String[] strArr2 = yt2Var.f16984;
                    str = yt2Var.f16982;
                    ?? r3 = yt2Var.f16981;
                    qk0.m8597(obj);
                    strArr = strArr2;
                    ms2Var2 = r3;
                    i5++;
                    if (i5 < i4) {
                        String str2 = "DROP TRIGGER IF EXISTS `" + ("room_table_modification_trigger_" + str + '_' + strArr[i5]) + '`';
                        yt2Var.f16981 = ms2Var2;
                        yt2Var.f16982 = str;
                        yt2Var.f16984 = strArr;
                        yt2Var.f16983 = i5;
                        yt2Var.f16978 = i4;
                        yt2Var.f16985 = 1;
                        Object m8551 = qk0.m8551(ms2Var2, str2, yt2Var);
                        ux uxVar = ux.f14912;
                        if (m8551 == uxVar) {
                            return uxVar;
                        }
                        i5++;
                        if (i5 < i4) {
                            return zw2.f17509;
                        }
                    }
                }
            }
        }
        yt2Var = new yt2(bu2Var, cxVar);
        Object obj2 = yt2Var.f16979;
        i3 = yt2Var.f16985;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0079 A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:13:0x0070, B:15:0x0079, B:17:0x0084, B:18:0x0086, B:20:0x0093, B:22:0x009d, B:24:0x00a3, B:25:0x00a1, B:28:0x00a8, B:31:0x00ad, B:35:0x00b4, B:53:0x0047, B:55:0x004f, B:57:0x005d), top: B:52:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m3850(bu2 bu2Var, cx cxVar) {
        vt2 vt2Var;
        int i2;
        yy yyVar;
        Object m3358;
        Throwable th;
        yy yyVar2;
        Set set;
        Object m10365;
        int[] iArr;
        WorkDatabase_Impl workDatabase_Impl = bu2Var.f3435;
        if (cxVar instanceof vt2) {
            vt2Var = (vt2) cxVar;
            int i3 = vt2Var.f15434;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vt2Var.f15434 = i3 - Integer.MIN_VALUE;
                Object obj = vt2Var.f15438;
                i2 = vt2Var.f15434;
                int i4 = 1;
                bx bxVar = null;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    yyVar = workDatabase_Impl.f2586;
                    boolean m10240 = yyVar.m10240();
                    ag0 ag0Var = ag0.f2710;
                    if (m10240) {
                        try {
                            if (bu2Var.f3431.compareAndSet(true, false) && ((Boolean) bu2Var.f3426.invoke()).booleanValue()) {
                                wt2 wt2Var = new wt2(bu2Var, bxVar, i4);
                                vt2Var.f15435 = bu2Var;
                                vt2Var.f15436 = yyVar;
                                vt2Var.f15434 = 1;
                                m3358 = workDatabase_Impl.m3358(false, wt2Var, vt2Var);
                                ux uxVar = ux.f14912;
                                if (m3358 == uxVar) {
                                    return uxVar;
                                }
                            } else {
                                yyVar.m10273();
                            }
                        } catch (Throwable th2) {
                            yy yyVar3 = yyVar;
                            th = th2;
                            yyVar2 = yyVar3;
                            yyVar2.m10273();
                            throw th;
                        }
                    }
                    return ag0Var;
                }
                if (i2 != 1) {
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yyVar2 = vt2Var.f15436;
                bu2 bu2Var2 = vt2Var.f15435;
                try {
                    qk0.m8597(obj);
                    yyVar = yyVar2;
                    bu2Var = bu2Var2;
                    m3358 = obj;
                } catch (Throwable th3) {
                    th = th3;
                    yyVar2.m10273();
                    throw th;
                }
                set = (Set) m3358;
                if (!set.isEmpty()) {
                    m00 m00Var = bu2Var.f3430;
                    m00Var.getClass();
                    if (!set.isEmpty()) {
                        zh2 zh2Var = m00Var.f9282;
                        do {
                            m10365 = zh2Var.m10365();
                            int[] iArr2 = (int[]) m10365;
                            int length = iArr2.length;
                            iArr = new int[length];
                            for (int i5 = 0; i5 < length; i5++) {
                                iArr[i5] = set.contains(Integer.valueOf(i5)) ? iArr2[i5] + 1 : iArr2[i5];
                            }
                            ne0 ne0Var = uv2.f14893;
                            if (m10365 == null) {
                                m10365 = ne0Var;
                            }
                        } while (!zh2Var.m10366(m10365, iArr));
                    }
                    bu2Var.f3427.invoke(set);
                }
                yyVar.m10273();
                return set;
            }
        }
        vt2Var = new vt2(bu2Var, cxVar);
        Object obj2 = vt2Var.f15438;
        i2 = vt2Var.f15434;
        int i42 = 1;
        bx bxVar2 = null;
        if (i2 != 0) {
        }
        set = (Set) m3358;
        if (!set.isEmpty()) {
        }
        yyVar.m10273();
        return set;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m3851(bu2 bu2Var, iw1 iw1Var, cx cxVar) {
        st2 st2Var;
        int i2;
        Set set;
        if (cxVar instanceof st2) {
            st2Var = (st2) cxVar;
            int i3 = st2Var.f13618;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                st2Var.f13618 = i3 - Integer.MIN_VALUE;
                Object obj = st2Var.f13617;
                i2 = st2Var.f13618;
                ux uxVar = ux.f14912;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    lx lxVar = new lx(10);
                    st2Var.f13616 = iw1Var;
                    st2Var.f13618 = 1;
                    obj = iw1Var.mo6173("SELECT * FROM room_table_modification_log WHERE invalidated = 1", lxVar, st2Var);
                    if (obj == uxVar) {
                        return uxVar;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Set set2 = (Set) st2Var.f13616;
                        qk0.m8597(obj);
                        return set2;
                    }
                    iw1Var = (iw1) st2Var.f13616;
                    qk0.m8597(obj);
                }
                set = (Set) obj;
                if (!set.isEmpty()) {
                    st2Var.f13616 = set;
                    st2Var.f13618 = 2;
                    if (qk0.m8551(iw1Var, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", st2Var) == uxVar) {
                        return uxVar;
                    }
                }
                return set;
            }
        }
        st2Var = new st2(bu2Var, cxVar);
        Object obj2 = st2Var.f13617;
        i2 = st2Var.f13618;
        ux uxVar2 = ux.f14912;
        if (i2 != 0) {
        }
        set = (Set) obj2;
        if (!set.isEmpty()) {
        }
        return set;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00dd -> B:11:0x00df). Please report as a decompilation issue!!! */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m3852(bu2 bu2Var, ms2 ms2Var, int i2, cx cxVar) {
        xt2 xt2Var;
        int i3;
        String[] strArr;
        bu2 bu2Var2;
        int i4;
        iw1 iw1Var;
        int i5;
        String str;
        bu2 bu2Var3 = bu2Var;
        iw1 iw1Var2 = ms2Var;
        int i6 = i2;
        bu2Var3.getClass();
        if (cxVar instanceof xt2) {
            xt2Var = (xt2) cxVar;
            int i7 = xt2Var.f16394;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                xt2Var.f16394 = i7 - Integer.MIN_VALUE;
                Object obj = xt2Var.f16395;
                i3 = xt2Var.f16394;
                ux uxVar = ux.f14912;
                boolean z = true;
                if (i3 != 0) {
                    qk0.m8597(obj);
                    String str2 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i6 + ", 0)";
                    xt2Var.f16390 = bu2Var3;
                    xt2Var.f16391 = iw1Var2;
                    xt2Var.f16387 = i6;
                    xt2Var.f16394 = 1;
                    if (qk0.m8551(iw1Var2, str2, xt2Var) == uxVar) {
                        return uxVar;
                    }
                } else if (i3 == 1) {
                    int i8 = xt2Var.f16387;
                    iw1Var2 = xt2Var.f16391;
                    bu2 bu2Var4 = xt2Var.f16390;
                    qk0.m8597(obj);
                    i6 = i8;
                    bu2Var3 = bu2Var4;
                } else {
                    if (i3 != 2) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i4 = xt2Var.f16389;
                    i5 = xt2Var.f16388;
                    i6 = xt2Var.f16387;
                    strArr = xt2Var.f16392;
                    str = xt2Var.f16393;
                    iw1Var = xt2Var.f16391;
                    bu2Var2 = xt2Var.f16390;
                    qk0.m8597(obj);
                    boolean z2 = true;
                    i5++;
                    z = z2;
                    if (i5 >= i4) {
                        String str3 = strArr[i5];
                        z2 = z;
                        StringBuilder m10437 = zw1.m10437("CREATE ", bu2Var2.f3429 ? "TEMP" : "", " TRIGGER IF NOT EXISTS `", "room_table_modification_trigger_" + str + '_' + str3, "` AFTER ");
                        zw1.m10434(m10437, str3, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
                        String m9731 = vs1.m9731(m10437, i6, " AND invalidated = 0; END");
                        xt2Var.f16390 = bu2Var2;
                        xt2Var.f16391 = iw1Var;
                        xt2Var.f16393 = str;
                        xt2Var.f16392 = strArr;
                        xt2Var.f16387 = i6;
                        xt2Var.f16388 = i5;
                        xt2Var.f16389 = i4;
                        xt2Var.f16394 = 2;
                        if (qk0.m8551(iw1Var, m9731, xt2Var) == uxVar) {
                            return uxVar;
                        }
                        i5++;
                        z = z2;
                        if (i5 >= i4) {
                            return zw2.f17509;
                        }
                    }
                }
                String str4 = bu2Var3.f3432[i6];
                strArr = f3425;
                bu2Var2 = bu2Var3;
                i4 = 3;
                iw1Var = iw1Var2;
                i5 = 0;
                str = str4;
                if (i5 >= i4) {
                }
            }
        }
        xt2Var = new xt2(bu2Var3, cxVar);
        Object obj2 = xt2Var.f16395;
        i3 = xt2Var.f16394;
        ux uxVar2 = ux.f14912;
        boolean z3 = true;
        if (i3 != 0) {
        }
        String str42 = bu2Var3.f3432[i6];
        strArr = f3425;
        bu2Var2 = bu2Var3;
        i4 = 3;
        iw1Var = iw1Var2;
        i5 = 0;
        str = str42;
        if (i5 >= i4) {
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m3853(lq0 lq0Var, lq0 lq0Var2) {
        lq0Var.getClass();
        lq0Var2.getClass();
        if (this.f3431.compareAndSet(false, true)) {
            lq0Var.invoke();
            zw zwVar = this.f3435.f2593;
            bx bxVar = null;
            if (zwVar != null) {
                qe3.m8504(zwVar, new px(), null, new xb(this, lq0Var2, bxVar, 11), 2);
            } else {
                y21.m10008("coroutineScope");
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3854(cx cxVar) {
        zt2 zt2Var;
        int i2;
        Throwable th;
        yy yyVar;
        if (cxVar instanceof zt2) {
            zt2Var = (zt2) cxVar;
            int i3 = zt2Var.f17487;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zt2Var.f17487 = i3 - Integer.MIN_VALUE;
                Object obj = zt2Var.f17486;
                i2 = zt2Var.f17487;
                bx bxVar = null;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    WorkDatabase_Impl workDatabase_Impl = this.f3435;
                    yy yyVar2 = workDatabase_Impl.f2586;
                    if (yyVar2.m10240()) {
                        try {
                            wt2 wt2Var = new wt2(this, bxVar, 2);
                            zt2Var.f17485 = yyVar2;
                            zt2Var.f17487 = 1;
                            Object m3358 = workDatabase_Impl.m3358(false, wt2Var, zt2Var);
                            ux uxVar = ux.f14912;
                            if (m3358 == uxVar) {
                                return uxVar;
                            }
                            yyVar = yyVar2;
                        } catch (Throwable th2) {
                            th = th2;
                            yyVar = yyVar2;
                            yyVar.m10273();
                            throw th;
                        }
                    }
                    return zw2.f17509;
                }
                if (i2 != 1) {
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yyVar = zt2Var.f17485;
                try {
                    qk0.m8597(obj);
                } catch (Throwable th3) {
                    th = th3;
                    yyVar.m10273();
                    throw th;
                }
                yyVar.m10273();
                return zw2.f17509;
            }
        }
        zt2Var = new zt2(this, cxVar);
        Object obj2 = zt2Var.f17486;
        i2 = zt2Var.f17487;
        bx bxVar2 = null;
        if (i2 != 0) {
        }
        yyVar.m10273();
        return zw2.f17509;
    }
}
