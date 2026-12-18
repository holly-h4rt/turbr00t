package i;

import android.content.Context;
import androidx.work.OverwritingInputMerger;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class de3 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final c51 f4399;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f4400;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final ArrayList f4401;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final String f4402;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ArrayList f4403;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final gu f4404;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final fc2 f4405;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final rr f4406;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final nd3 f4407;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final b30 f4408;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final my1 f4409;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final WorkDatabase f4410;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Context f4411;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final jd3 f4412;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f4413;

    public de3(vd3 vd3Var) {
        jd3 jd3Var = vd3Var.f15189;
        this.f4412 = jd3Var;
        this.f4411 = vd3Var.f15192;
        String str = jd3Var.f7716;
        this.f4413 = str;
        this.f4406 = vd3Var.f15193;
        gu guVar = vd3Var.f15194;
        this.f4404 = guVar;
        this.f4405 = guVar.f6312;
        this.f4409 = vd3Var.f15195;
        WorkDatabase workDatabase = vd3Var.f15191;
        this.f4410 = workDatabase;
        this.f4407 = workDatabase.mo2603();
        this.f4408 = workDatabase.mo2601();
        ArrayList arrayList = vd3Var.f15190;
        this.f4401 = arrayList;
        String str2 = jd3Var.f7717;
        this.f4402 = vs1.m9757(zw1.m10437("Work [ id=", str, ", class=", str2, ", tags={ "), lr.m6817(arrayList, ",", null, null, null, 62), " } ]");
        this.f4399 = bd3.m3750();
        this.f4400 = new ArrayList();
        this.f4403 = new ArrayList();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(4:18|(1:21)|22|(2:24|25)(9:26|(5:28|29|30|31|(3:33|34|35)(4:36|(2:39|37)|40|41))|45|46|47|48|(1:50)(2:51|(1:53)(3:54|55|56))|34|35))|11|12|13))|65|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:26|(5:28|29|30|31|(3:33|34|35)(4:36|(2:39|37)|40|41))|45|46|47|48|(1:50)(2:51|(1:53)(3:54|55|56))|34|35) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01a9, code lost:
    
        if (r0 != r2) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01e5, code lost:
    
        r0 = i.fe3.f5581;
        i.qb1.m8390().m8394(r0, "Could not create Worker " + r13);
        r0 = new i.zd3(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01da, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01db, code lost:
    
        r1 = i.fe3.f5581;
        i.qb1.m8390().getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01e4, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01b7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01b8, code lost:
    
        r2 = i.fe3.f5581;
        i.qb1.m8390().m8393(r2, r16.f4402 + " failed because it threw an exception/error", r0);
        r0 = new java.lang.Object();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.work.WorkerParameters, java.lang.Object] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m4815(final de3 de3Var, cx cxVar) {
        ce3 ce3Var;
        int i2;
        Object obj;
        Object obj2;
        OverwritingInputMerger overwritingInputMerger;
        String str = de3Var.f4413;
        rr rrVar = de3Var.f4406;
        WorkDatabase workDatabase = de3Var.f4410;
        gu guVar = de3Var.f4404;
        hq hqVar = guVar.f6306;
        jd3 jd3Var = de3Var.f4412;
        if (cxVar instanceof ce3) {
            ce3Var = (ce3) cxVar;
            int i3 = ce3Var.f3695;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ce3Var.f3695 = i3 - Integer.MIN_VALUE;
                Object obj3 = ce3Var.f3693;
                i2 = ce3Var.f3695;
                if (i2 != 0) {
                    qk0.m8597(obj3);
                    p12 p12Var = guVar.f6310;
                    hqVar.getClass();
                    final boolean m6290 = ji.m6290();
                    final String str2 = jd3Var.f7719;
                    String str3 = jd3Var.f7717;
                    String str4 = jd3Var.f7710;
                    kz kzVar = jd3Var.f7708;
                    if (m6290 && str2 != null) {
                        gs2.m5698(jd3Var.hashCode(), ji.m6280(str2));
                    }
                    final int i4 = 0;
                    if (((Boolean) workDatabase.m3360(new Callable(de3Var) { // from class: i.td3

                        /* renamed from: ۦۖۨ, reason: contains not printable characters */
                        public final /* synthetic */ de3 f14033;

                        {
                            this.f14033 = de3Var;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            qb1 m8390;
                            int i5 = i4;
                            yc3 yc3Var = yc3.f16702;
                            de3 de3Var2 = this.f14033;
                            if (i5 != 0) {
                                nd3 nd3Var = de3Var2.f4407;
                                String str5 = de3Var2.f4413;
                                boolean z = false;
                                if (nd3Var.m7536(str5) == yc3Var) {
                                    nd3Var.m7535(yc3.f16703, str5);
                                    ((Number) lt2.m6906(nd3Var.f10214, false, true, new y20(str5, 18))).intValue();
                                    nd3Var.m7533(-256, str5);
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            }
                            jd3 jd3Var2 = de3Var2.f4412;
                            if (jd3Var2.f7715 == yc3Var) {
                                if (jd3Var2.m6243() || (jd3Var2.f7715 == yc3Var && jd3Var2.f7704 > 0)) {
                                    de3Var2.f4405.getClass();
                                    if (System.currentTimeMillis() < jd3Var2.m6242()) {
                                        m8390 = qb1.m8390();
                                        String str6 = fe3.f5581;
                                    }
                                }
                                return Boolean.FALSE;
                            }
                            String str7 = fe3.f5581;
                            m8390 = qb1.m8390();
                            m8390.getClass();
                            return Boolean.TRUE;
                        }
                    })).booleanValue()) {
                        return new zd3(true);
                    }
                    if (!jd3Var.m6243()) {
                        guVar.f6311.getClass();
                        str4.getClass();
                        String str5 = h21.f6420;
                        try {
                            Object newInstance = Class.forName(str4).getDeclaredConstructor(null).newInstance(null);
                            newInstance.getClass();
                            overwritingInputMerger = (OverwritingInputMerger) newInstance;
                        } catch (Exception e) {
                            qb1.m8390().m8393(h21.f6420, "Trouble instantiating ".concat(str4), e);
                            overwritingInputMerger = null;
                        }
                        if (overwritingInputMerger == null) {
                            qb1.m8390().m8394(fe3.f5581, "Could not create Input Merger ".concat(str4));
                            obj = new zd3(false);
                            return obj;
                        }
                        List m8502 = qe3.m8502(kzVar);
                        nd3 nd3Var = de3Var.f4407;
                        nd3Var.getClass();
                        str.getClass();
                        ArrayList m6848 = lr.m6848((List) lt2.m6906(nd3Var.f10214, true, false, new y20(str, 17)), m8502);
                        jz jzVar = new jz(0);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator it = m6848.iterator();
                        while (it.hasNext()) {
                            Map unmodifiableMap = Collections.unmodifiableMap(((kz) it.next()).f8714);
                            unmodifiableMap.getClass();
                            linkedHashMap.putAll(unmodifiableMap);
                        }
                        jzVar.m6380(linkedHashMap);
                        kzVar = new kz(jzVar.f8051);
                        uv2.m9592(kzVar);
                    }
                    UUID fromString = UUID.fromString(str);
                    ArrayList arrayList = de3Var.f4401;
                    Executor executor = guVar.f6318;
                    e20 e20Var = guVar.f6317;
                    wc3 wc3Var = new wc3(workDatabase, de3Var.f4409, rrVar);
                    ?? obj4 = new Object();
                    obj4.f1716 = fromString;
                    obj4.f1715 = kzVar;
                    new HashSet(arrayList);
                    obj4.f1717 = executor;
                    obj4.f1714 = e20Var;
                    obj4.f1712 = rrVar;
                    obj4.f1713 = p12Var;
                    final sa1 m8031 = p12Var.m8031(de3Var.f4411, str3, obj4);
                    final int i5 = 1;
                    m8031.f13412 = true;
                    ix mo5993 = ce3Var.getContext().mo5993(p12.f11460);
                    mo5993.getClass();
                    a51 a51Var = (a51) mo5993;
                    a51Var.mo3327(new mq0() { // from class: i.ud3
                        @Override // i.mq0
                        public final Object invoke(Object obj5) {
                            String str6;
                            Throwable th = (Throwable) obj5;
                            if (th instanceof rd3) {
                                sa1.this.f13415.compareAndSet(-256, ((rd3) th).f12893);
                            }
                            if (m6290 && (str6 = str2) != null) {
                                de3 de3Var2 = de3Var;
                                hq hqVar2 = de3Var2.f4404.f6306;
                                int hashCode = de3Var2.f4412.hashCode();
                                hqVar2.getClass();
                                gs2.m5697(hashCode, ji.m6280(str6));
                            }
                            return zw2.f17509;
                        }
                    });
                    Object m3360 = workDatabase.m3360(new Callable(de3Var) { // from class: i.td3

                        /* renamed from: ۦۖۨ, reason: contains not printable characters */
                        public final /* synthetic */ de3 f14033;

                        {
                            this.f14033 = de3Var;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            qb1 m8390;
                            int i52 = i5;
                            yc3 yc3Var = yc3.f16702;
                            de3 de3Var2 = this.f14033;
                            if (i52 != 0) {
                                nd3 nd3Var2 = de3Var2.f4407;
                                String str52 = de3Var2.f4413;
                                boolean z = false;
                                if (nd3Var2.m7536(str52) == yc3Var) {
                                    nd3Var2.m7535(yc3.f16703, str52);
                                    ((Number) lt2.m6906(nd3Var2.f10214, false, true, new y20(str52, 18))).intValue();
                                    nd3Var2.m7533(-256, str52);
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            }
                            jd3 jd3Var2 = de3Var2.f4412;
                            if (jd3Var2.f7715 == yc3Var) {
                                if (jd3Var2.m6243() || (jd3Var2.f7715 == yc3Var && jd3Var2.f7704 > 0)) {
                                    de3Var2.f4405.getClass();
                                    if (System.currentTimeMillis() < jd3Var2.m6242()) {
                                        m8390 = qb1.m8390();
                                        String str6 = fe3.f5581;
                                    }
                                }
                                return Boolean.FALSE;
                            }
                            String str7 = fe3.f5581;
                            m8390 = qb1.m8390();
                            m8390.getClass();
                            return Boolean.TRUE;
                        }
                    });
                    m3360.getClass();
                    if (!((Boolean) m3360).booleanValue()) {
                        obj = new zd3(true);
                    } else if (a51Var.isCancelled()) {
                        obj = new zd3(true);
                    } else {
                        mh mhVar = (mh) rrVar.f13003;
                        mhVar.getClass();
                        nx m3764 = bd3.m3764(mhVar);
                        fp fpVar = new fp(de3Var, m8031, wc3Var, null, 8);
                        ce3Var.f3695 = 1;
                        obj3 = qe3.m8536(m3764, fpVar, ce3Var);
                        obj2 = ux.f14912;
                    }
                    return obj;
                }
                if (i2 != 1) {
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qk0.m8597(obj3);
                ra1 ra1Var = (ra1) obj3;
                ra1Var.getClass();
                obj2 = new xd3(ra1Var);
                return obj2;
            }
        }
        ce3Var = new ce3(de3Var, cxVar);
        Object obj32 = ce3Var.f3693;
        i2 = ce3Var.f3695;
        if (i2 != 0) {
        }
        ra1 ra1Var2 = (ra1) obj32;
        ra1Var2.getClass();
        obj2 = new xd3(ra1Var2);
        return obj2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final boolean m4816(de3 de3Var, int i2) {
        String str = de3Var.f4413;
        nd3 nd3Var = de3Var.f4407;
        if (y21.m9980(de3Var.f4412.f7721, Boolean.TRUE)) {
            String str2 = fe3.f5581;
            qb1.m8390().getClass();
            de3Var.m4819(i2);
            return true;
        }
        yc3 m7536 = nd3Var.m7536(str);
        if (m7536 == null || m7536.m10139()) {
            String str3 = fe3.f5581;
            qb1 m8390 = qb1.m8390();
            Objects.toString(m7536);
            m8390.getClass();
            return false;
        }
        String str4 = fe3.f5581;
        qb1 m83902 = qb1.m8390();
        m7536.toString();
        m83902.getClass();
        nd3Var.m7535(yc3.f16702, str);
        nd3Var.m7533(i2, str);
        nd3Var.m7530(-1L, str);
        return true;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m4817(ra1 ra1Var) {
        String str = this.f4413;
        ArrayList m7315 = mr.m7315(str);
        m7315.addAll(ji.m6268(this.f4408, str));
        Iterator it = m7315.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            nd3 nd3Var = this.f4407;
            if (!hasNext) {
                kz kzVar = ((oa1) ra1Var).f10640;
                kzVar.getClass();
                nd3Var.m7531(this.f4412.f7720, str);
                lt2.m6906(nd3Var.f10214, false, true, new z20(8, kzVar, str));
                return;
            }
            String str2 = (String) it.next();
            if (nd3Var.m7536(str2) != yc3.f16700) {
                nd3Var.m7535(yc3.f16704, str2);
                if (!str2.equals(str)) {
                    this.f4403.add(str2);
                }
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m4818() {
        this.f4405.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        nd3 nd3Var = this.f4407;
        String str = this.f4413;
        nd3Var.m7534(currentTimeMillis, str);
        nd3Var.m7535(yc3.f16702, str);
        a72 a72Var = nd3Var.f10214;
        ((Number) lt2.m6906(a72Var, false, true, new y20(str, 15))).intValue();
        nd3Var.m7531(this.f4412.f7720, str);
        lt2.m6906(a72Var, false, true, new y20(str, 16));
        nd3Var.m7530(-1L, str);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m4819(int i2) {
        nd3 nd3Var = this.f4407;
        yc3 yc3Var = yc3.f16702;
        String str = this.f4413;
        nd3Var.m7535(yc3Var, str);
        this.f4405.getClass();
        nd3Var.m7534(System.currentTimeMillis(), str);
        nd3Var.m7531(this.f4412.f7720, str);
        nd3Var.m7530(-1L, str);
        nd3Var.m7533(i2, str);
    }
}
