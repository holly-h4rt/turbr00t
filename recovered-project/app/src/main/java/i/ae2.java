package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ae2 extends u0 implements xd2, wl0, ul0, wq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Object[] f2688;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public long f2689;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public long f2690;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f2691;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f2692;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f2693;

    public ae2(int i2) {
        this.f2691 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[Catch: all -> 0x00ac, TRY_ENTER, TryCatch #2 {all -> 0x00ac, blocks: (B:14:0x002f, B:18:0x006e, B:21:0x0078, B:29:0x008b, B:31:0x0091, B:32:0x0095, B:34:0x0096, B:40:0x0042), top: B:7:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* JADX WARN: Type inference failed for: r4v2, types: [i.ae2] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [i.wl0] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v6, types: [i.be2] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a4 -> B:15:0x00a7). Please report as a decompilation issue!!! */
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m3450(ae2 ae2Var, wl0 wl0Var, bx bxVar) {
        zd2 zd2Var;
        int i2;
        Throwable th;
        be2 be2Var;
        ae2 ae2Var2;
        be2 be2Var2;
        wl0 wl0Var2;
        a51 a51Var;
        a51 a51Var2;
        ?? r4;
        wl0 wl0Var3;
        Object m3460;
        ne0 ne0Var;
        ux uxVar;
        wl0 wl0Var4;
        try {
            try {
                if (bxVar instanceof zd2) {
                    zd2Var = (zd2) bxVar;
                    int i3 = zd2Var.f17292;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        zd2Var.f17292 = i3 - Integer.MIN_VALUE;
                        Object obj = zd2Var.f17290;
                        i2 = zd2Var.f17292;
                        if (i2 != 0) {
                            qk0.m8597(obj);
                            be2Var2 = (be2) ae2Var.m9414();
                            wl0Var2 = wl0Var;
                        } else {
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    a51Var2 = zd2Var.f17295;
                                    be2 be2Var3 = zd2Var.f17296;
                                    wl0Var3 = zd2Var.f17294;
                                    ae2 ae2Var3 = zd2Var.f17293;
                                    qk0.m8597(obj);
                                    r4 = ae2Var3;
                                    wl0Var = be2Var3;
                                    do {
                                        m3460 = r4.m3460(wl0Var);
                                        ne0Var = y21.f16516;
                                        uxVar = ux.f14912;
                                        if (m3460 == ne0Var) {
                                        }
                                    } while (r4.m3454(wl0Var, zd2Var) != uxVar);
                                    return;
                                }
                                if (i2 != 3) {
                                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                    return;
                                }
                                a51Var2 = zd2Var.f17295;
                                be2 be2Var4 = zd2Var.f17296;
                                wl0Var3 = zd2Var.f17294;
                                ae2 ae2Var4 = zd2Var.f17293;
                                qk0.m8597(obj);
                                ae2 ae2Var5 = ae2Var4;
                                be2 be2Var5 = be2Var4;
                                be2Var2 = be2Var5;
                                wl0Var4 = wl0Var3;
                                a51Var = a51Var2;
                                ae2Var = ae2Var5;
                                r4 = ae2Var;
                                a51Var2 = a51Var;
                                wl0Var3 = wl0Var4;
                                wl0Var = be2Var2;
                                do {
                                    m3460 = r4.m3460(wl0Var);
                                    ne0Var = y21.f16516;
                                    uxVar = ux.f14912;
                                    if (m3460 == ne0Var) {
                                        if (a51Var2 != null && !a51Var2.isActive()) {
                                            throw a51Var2.mo3329();
                                        }
                                        zd2Var.f17293 = r4;
                                        zd2Var.f17294 = wl0Var3;
                                        zd2Var.f17296 = wl0Var;
                                        zd2Var.f17295 = a51Var2;
                                        zd2Var.f17292 = 3;
                                        ae2Var5 = r4;
                                        be2Var5 = wl0Var;
                                        if (wl0Var3.mo3371(m3460, zd2Var) == uxVar) {
                                            return;
                                        }
                                        be2Var2 = be2Var5;
                                        wl0Var4 = wl0Var3;
                                        a51Var = a51Var2;
                                        ae2Var = ae2Var5;
                                        r4 = ae2Var;
                                        a51Var2 = a51Var;
                                        wl0Var3 = wl0Var4;
                                        wl0Var = be2Var2;
                                        m3460 = r4.m3460(wl0Var);
                                        ne0Var = y21.f16516;
                                        uxVar = ux.f14912;
                                        if (m3460 == ne0Var) {
                                            zd2Var.f17293 = r4;
                                            zd2Var.f17294 = wl0Var3;
                                            zd2Var.f17296 = wl0Var;
                                            zd2Var.f17295 = a51Var2;
                                            zd2Var.f17292 = 2;
                                        }
                                    }
                                } while (r4.m3454(wl0Var, zd2Var) != uxVar);
                                return;
                            }
                            be2Var = zd2Var.f17296;
                            wl0 wl0Var5 = zd2Var.f17294;
                            ae2Var2 = zd2Var.f17293;
                            try {
                                qk0.m8597(obj);
                                be2Var2 = be2Var;
                                ae2Var = ae2Var2;
                                wl0Var2 = wl0Var5;
                            } catch (Throwable th2) {
                                th = th2;
                                ae2Var2.m9417(be2Var);
                                throw th;
                            }
                        }
                        a51Var = (a51) zd2Var.getContext().mo5993(p12.f11460);
                        wl0Var4 = wl0Var2;
                        r4 = ae2Var;
                        a51Var2 = a51Var;
                        wl0Var3 = wl0Var4;
                        wl0Var = be2Var2;
                        do {
                            m3460 = r4.m3460(wl0Var);
                            ne0Var = y21.f16516;
                            uxVar = ux.f14912;
                            if (m3460 == ne0Var) {
                            }
                        } while (r4.m3454(wl0Var, zd2Var) != uxVar);
                        return;
                    }
                }
                a51Var = (a51) zd2Var.getContext().mo5993(p12.f11460);
                wl0Var4 = wl0Var2;
                r4 = ae2Var;
                a51Var2 = a51Var;
                wl0Var3 = wl0Var4;
                wl0Var = be2Var2;
                do {
                    m3460 = r4.m3460(wl0Var);
                    ne0Var = y21.f16516;
                    uxVar = ux.f14912;
                    if (m3460 == ne0Var) {
                    }
                } while (r4.m3454(wl0Var, zd2Var) != uxVar);
                return;
            } catch (Throwable th3) {
                th = th3;
                ae2Var2 = ae2Var;
                be2Var = be2Var2;
                ae2Var2.m9417(be2Var);
                throw th;
            }
            if (i2 != 0) {
            }
        } catch (Throwable th4) {
            be2 be2Var6 = wl0Var;
            th = th4;
            be2Var = be2Var6;
            ae2Var2 = r4;
        }
        zd2Var = new zd2(ae2Var, bxVar);
        Object obj2 = zd2Var.f17290;
        i2 = zd2Var.f17292;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m3451(Object obj) {
        int i2 = this.f2692 + this.f2693;
        Object[] objArr = this.f2688;
        if (objArr == null) {
            objArr = m3464(0, 2, null);
        } else {
            int length = objArr.length;
            if (i2 >= length) {
                objArr = m3464(i2, length << 1, objArr);
            }
        }
        y21.m9981(objArr, m3453() + i2, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final bx[] m3452(bx[] bxVarArr) {
        v0[] v0VarArr;
        be2 be2Var;
        qn qnVar;
        int length = bxVarArr.length;
        if (this.f14320 != 0 && (v0VarArr = (v0[]) this.f14322) != null) {
            int length2 = v0VarArr.length;
            int i2 = 0;
            bxVarArr = bxVarArr;
            while (i2 < length2) {
                v0 v0Var = v0VarArr[i2];
                if (v0Var != null && (qnVar = (be2Var = (be2) v0Var).f3236) != null && m3462(be2Var) >= 0) {
                    int length3 = bxVarArr.length;
                    bxVarArr = bxVarArr;
                    if (length >= length3) {
                        bxVarArr = Arrays.copyOf(bxVarArr, Math.max(2, length3 << 1));
                    }
                    bxVarArr[length] = qnVar;
                    be2Var.f3236 = null;
                    length++;
                }
                i2++;
                bxVarArr = bxVarArr;
            }
        }
        return bxVarArr;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final long m3453() {
        return Math.min(this.f2690, this.f2689);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object m3454(be2 be2Var, zd2 zd2Var) {
        qn qnVar = new qn(1, y21.m9996(zd2Var));
        qnVar.m8683();
        synchronized (this) {
            if (m3462(be2Var) < 0) {
                be2Var.f3236 = qnVar;
            } else {
                qnVar.resumeWith(zw2.f17509);
            }
        }
        Object m8664 = qnVar.m8664();
        return m8664 != ux.f14912 ? zw2.f17509 : m8664;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m3455() {
        if (this.f2691 != 0 || this.f2693 > 1) {
            Object[] objArr = this.f2688;
            objArr.getClass();
            while (this.f2693 > 0) {
                long m3453 = m3453();
                int i2 = this.f2692;
                int i3 = this.f2693;
                if (objArr[((int) ((m3453 + (i2 + i3)) - 1)) & (objArr.length - 1)] != y21.f16516) {
                    return;
                }
                this.f2693 = i3 - 1;
                y21.m9981(objArr, m3453() + this.f2692 + this.f2693, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [i.be2, java.lang.Object, i.v0] */
    @Override // i.u0
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final v0 mo3456() {
        ?? obj = new Object();
        obj.f3237 = -1L;
        return obj;
    }

    @Override // i.u0
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final v0[] mo3457() {
        return new be2[2];
    }

    @Override // i.ul0
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object mo3458(wl0 wl0Var, bx bxVar) {
        m3450(this, wl0Var, bxVar);
        return ux.f14912;
    }

    @Override // i.wq0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ul0 mo3459(kx kxVar, int i2, al alVar) {
        return y21.m9994(this, kxVar, i2, alVar);
    }

    @Override // i.wl0
    /* renamed from: ۦۖ۬ */
    public final Object mo3371(Object obj, bx bxVar) {
        ae2 ae2Var;
        Throwable th;
        int i2;
        boolean z;
        bx[] bxVarArr;
        yd2 yd2Var;
        bx[] bxVarArr2 = gi.f6195;
        synchronized (this) {
            try {
                if (m3465(obj)) {
                    try {
                        bxVarArr2 = m3452(bxVarArr2);
                        z = true;
                    } catch (Throwable th2) {
                        th = th2;
                        ae2Var = this;
                        throw th;
                    }
                } else {
                    z = false;
                }
            } catch (Throwable th3) {
                ae2Var = this;
                th = th3;
            }
        }
        for (bx bxVar2 : bxVarArr2) {
            if (bxVar2 != null) {
                bxVar2.resumeWith(zw2.f17509);
            }
        }
        if (!z) {
            qn qnVar = new qn(1, y21.m9996(bxVar));
            qnVar.m8683();
            bx[] bxVarArr3 = gi.f6195;
            synchronized (this) {
                try {
                    if (m3465(obj)) {
                        qnVar.resumeWith(zw2.f17509);
                        bxVarArr = m3452(bxVarArr3);
                        yd2Var = null;
                        ae2Var = this;
                    } else {
                        ae2Var = this;
                        try {
                            yd2 yd2Var2 = new yd2(ae2Var, m3453() + this.f2692 + this.f2693, obj, qnVar);
                            ae2Var.m3451(yd2Var2);
                            ae2Var.f2693++;
                            if (ae2Var.f2691 == 0) {
                                bxVarArr3 = ae2Var.m3452(bxVarArr3);
                            }
                            bxVarArr = bxVarArr3;
                            yd2Var = yd2Var2;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th;
                            throw th;
                        }
                    }
                    if (yd2Var != null) {
                        qnVar.m8678(new ln(yd2Var, 2));
                    }
                    for (bx bxVar3 : bxVarArr) {
                        if (bxVar3 != null) {
                            bxVar3.resumeWith(zw2.f17509);
                        }
                    }
                    Object m8664 = qnVar.m8664();
                    ux uxVar = ux.f14912;
                    if (m8664 != uxVar) {
                        m8664 = zw2.f17509;
                    }
                    if (m8664 == uxVar) {
                        return m8664;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    ae2Var = this;
                }
            }
        }
        return zw2.f17509;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Object m3460(be2 be2Var) {
        Object obj;
        bx[] bxVarArr = gi.f6195;
        synchronized (this) {
            long m3462 = m3462(be2Var);
            if (m3462 < 0) {
                obj = y21.f16516;
            } else {
                long j = be2Var.f3237;
                Object[] objArr = this.f2688;
                objArr.getClass();
                Object obj2 = objArr[((int) m3462) & (objArr.length - 1)];
                if (obj2 instanceof yd2) {
                    obj2 = ((yd2) obj2).f16727;
                }
                be2Var.f3237 = m3462 + 1;
                Object obj3 = obj2;
                bxVarArr = m3463(j);
                obj = obj3;
            }
        }
        for (bx bxVar : bxVarArr) {
            if (bxVar != null) {
                bxVar.resumeWith(zw2.f17509);
            }
        }
        return obj;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void m3461(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        for (long m3453 = m3453(); m3453 < min; m3453++) {
            Object[] objArr = this.f2688;
            objArr.getClass();
            y21.m9981(objArr, m3453, null);
        }
        this.f2689 = j;
        this.f2690 = j2;
        this.f2692 = (int) (j3 - min);
        this.f2693 = (int) (j4 - j3);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final long m3462(be2 be2Var) {
        long j = be2Var.f3237;
        if (j < m3453() + this.f2692) {
            return j;
        }
        if (this.f2691 > 0 || j > m3453() || this.f2693 == 0) {
            return -1L;
        }
        return j;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final bx[] m3463(long j) {
        long j2;
        bx[] bxVarArr;
        bx[] bxVarArr2;
        v0[] v0VarArr;
        ne0 ne0Var = y21.f16516;
        bx[] bxVarArr3 = gi.f6195;
        if (j <= this.f2690) {
            long m3453 = m3453();
            long j3 = this.f2692 + m3453;
            int i2 = this.f2691;
            if (i2 == 0 && this.f2693 > 0) {
                j3++;
            }
            if (this.f14320 != 0 && (v0VarArr = (v0[]) this.f14322) != null) {
                for (v0 v0Var : v0VarArr) {
                    if (v0Var != null) {
                        long j4 = ((be2) v0Var).f3237;
                        if (j4 >= 0 && j4 < j3) {
                            j3 = j4;
                        }
                    }
                }
            }
            if (j3 > this.f2690) {
                long m34532 = m3453() + this.f2692;
                int i3 = this.f14320;
                int i4 = this.f2693;
                if (i3 > 0) {
                    i4 = Math.min(i4, i2 - ((int) (m34532 - j3)));
                }
                long j5 = this.f2693 + m34532;
                if (i4 > 0) {
                    bx[] bxVarArr4 = new bx[i4];
                    Object[] objArr = this.f2688;
                    objArr.getClass();
                    long j6 = m34532;
                    int i5 = 0;
                    while (true) {
                        if (m34532 >= j5) {
                            bxVarArr2 = bxVarArr4;
                            j2 = m3453;
                            m34532 = j6;
                            break;
                        }
                        bxVarArr2 = bxVarArr4;
                        Object obj = objArr[(objArr.length - 1) & ((int) m34532)];
                        if (obj != ne0Var) {
                            obj.getClass();
                            yd2 yd2Var = (yd2) obj;
                            int i6 = i5 + 1;
                            j2 = m3453;
                            bxVarArr2[i5] = yd2Var.f16726;
                            y21.m9981(objArr, m34532, ne0Var);
                            long j7 = j6;
                            y21.m9981(objArr, j7, yd2Var.f16727);
                            j6 = j7 + 1;
                            if (i6 >= i4) {
                                m34532 = j6;
                                break;
                            }
                            i5 = i6;
                        } else {
                            j2 = m3453;
                        }
                        m34532++;
                        bxVarArr4 = bxVarArr2;
                        m3453 = j2;
                    }
                    bxVarArr = bxVarArr2;
                } else {
                    j2 = m3453;
                    bxVarArr = bxVarArr3;
                }
                int i7 = (int) (m34532 - j2);
                long j8 = this.f14320 == 0 ? m34532 : j3;
                long max = Math.max(this.f2689, m34532 - Math.min(0, i7));
                if (i2 == 0 && max < j5) {
                    Object[] objArr2 = this.f2688;
                    objArr2.getClass();
                    if (y21.m9980(objArr2[((int) max) & (objArr2.length - 1)], ne0Var)) {
                        m34532++;
                        max++;
                    }
                }
                m3461(max, j8, m34532, j5);
                m3455();
                return bxVarArr.length == 0 ? bxVarArr : m3452(bxVarArr);
            }
        }
        return bxVarArr3;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final Object[] m3464(int i2, int i3, Object[] objArr) {
        if (i3 <= 0) {
            jk.m6318("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i3];
        this.f2688 = objArr2;
        if (objArr != null) {
            long m3453 = m3453();
            for (int i4 = 0; i4 < i2; i4++) {
                long j = i4 + m3453;
                y21.m9981(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final boolean m3465(Object obj) {
        v0[] v0VarArr;
        if (this.f14320 != 0) {
            int i2 = this.f2692;
            int i3 = this.f2691;
            if (i2 >= i3 && this.f2690 <= this.f2689) {
                return false;
            }
            m3451(obj);
            int i4 = this.f2692 + 1;
            this.f2692 = i4;
            if (i4 > i3) {
                Object[] objArr = this.f2688;
                objArr.getClass();
                y21.m9981(objArr, m3453(), null);
                this.f2692--;
                long m3453 = m3453() + 1;
                if (this.f2689 < m3453) {
                    this.f2689 = m3453;
                }
                if (this.f2690 < m3453) {
                    if (this.f14320 != 0 && (v0VarArr = (v0[]) this.f14322) != null) {
                        for (v0 v0Var : v0VarArr) {
                            if (v0Var != null) {
                                be2 be2Var = (be2) v0Var;
                                long j = be2Var.f3237;
                                if (j >= 0 && j < m3453) {
                                    be2Var.f3237 = m3453;
                                }
                            }
                        }
                    }
                    this.f2690 = m3453;
                }
            }
            long m34532 = m3453() + this.f2692;
            long j2 = this.f2689;
            if (((int) (m34532 - j2)) > 0) {
                m3461(j2 + 1, this.f2690, m3453() + this.f2692, m3453() + this.f2692 + this.f2693);
            }
        }
        return true;
    }
}
