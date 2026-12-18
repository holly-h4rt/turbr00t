package i;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uv extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Object f14874;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public /* synthetic */ Object f14875;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f14876;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14877 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f14878;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f14879;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f14880;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f14881;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv(sa1 sa1Var, em emVar, jd3 jd3Var, bx bxVar) {
        super(2, bxVar);
        this.f14875 = sa1Var;
        this.f14876 = emVar;
        this.f14881 = jd3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv(List list, ArrayList arrayList, bx bxVar) {
        super(2, bxVar);
        this.f14876 = list;
        this.f14881 = arrayList;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f14877;
        Object obj2 = this.f14881;
        Object obj3 = this.f14876;
        if (i2 != 0) {
            uv uvVar = new uv((List) obj3, (ArrayList) obj2, bxVar);
            uvVar.f14875 = obj;
            return uvVar;
        }
        uv uvVar2 = new uv((sa1) this.f14875, (em) obj3, (jd3) obj2, bxVar);
        uvVar2.f14878 = obj;
        return uvVar2;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f14877;
        zw2 zw2Var = zw2.f17509;
        if (i2 == 0) {
            obj = (tx) obj;
        }
        return ((uv) create(obj, (bx) obj2)).invokeSuspend(zw2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012c  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [i.a51] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v4, types: [i.a51] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9, types: [i.la1] */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AtomicInteger atomicInteger;
        in mo2599;
        Object m5581;
        AtomicInteger atomicInteger2;
        ?? r3;
        Object obj2;
        List list;
        Iterator it;
        Object obj3;
        List list2;
        ge2 ge2Var;
        int i2 = this.f14877;
        ?? r2 = this.f14881;
        Object obj4 = this.f14876;
        ux uxVar = ux.f14912;
        CancellationException cancellationException = null;
        boolean z = false;
        boolean z2 = false;
        if (i2 == 0) {
            sa1 sa1Var = (sa1) this.f14875;
            int i3 = this.f14880;
            try {
                if (i3 == 0) {
                    qk0.m8597(obj);
                    tx txVar = (tx) this.f14878;
                    atomicInteger = new AtomicInteger(-256);
                    mo2599 = sa1Var.mo2599();
                    jh2 m8504 = qe3.m8504(txVar, null, null, new tv((em) obj4, (jd3) r2, atomicInteger, mo2599, null, 0), 3);
                    try {
                        this.f14878 = atomicInteger;
                        this.f14879 = mo2599;
                        this.f14874 = m8504;
                        this.f14880 = 1;
                        m5581 = gi.m5581(mo2599, this);
                        if (m5581 == uxVar) {
                            return uxVar;
                        }
                        atomicInteger2 = atomicInteger;
                        r3 = mo2599;
                        r2 = m8504;
                    } catch (CancellationException e) {
                        e = e;
                        String str = bw.f3439;
                        qb1 m8390 = qb1.m8390();
                        sa1Var.getClass().toString();
                        m8390.getClass();
                        if (atomicInteger.get() != -256) {
                        }
                        if (mo2599.isCancelled()) {
                        }
                        throw e;
                    }
                } else if (i3 == 1) {
                    jh2 jh2Var = (jh2) this.f14874;
                    r3 = (la1) this.f14879;
                    atomicInteger2 = (AtomicInteger) this.f14878;
                    try {
                        qk0.m8597(obj);
                        m5581 = obj;
                        r2 = jh2Var;
                        r3 = r3;
                    } catch (CancellationException e2) {
                        e = e2;
                        mo2599 = r3;
                        atomicInteger = atomicInteger2;
                        String str2 = bw.f3439;
                        qb1 m83902 = qb1.m8390();
                        sa1Var.getClass().toString();
                        m83902.getClass();
                        r5 = atomicInteger.get() != -256 ? 1 : 0;
                        if (mo2599.isCancelled() || r5 == 0) {
                            throw e;
                        }
                        throw new qv(atomicInteger.get());
                    }
                }
                return (ra1) m5581;
            } catch (Throwable th) {
                String str3 = bw.f3439;
                qb1 m83903 = qb1.m8390();
                sa1Var.getClass().toString();
                m83903.getClass();
                throw th;
            } finally {
            }
        }
        int i4 = this.f14880;
        if (i4 == 0) {
            qk0.m8597(obj);
            obj2 = this.f14875;
            list = (ArrayList) r2;
            it = ((List) obj4).iterator();
        } else if (i4 == 1) {
            obj2 = this.f14878;
            ge2Var = (ge2) this.f14874;
            it = (Iterator) this.f14879;
            list2 = (List) this.f14875;
            qk0.m8597(obj);
            obj3 = obj;
            if (((Boolean) obj3).booleanValue()) {
                list2.add(new oz(ge2Var, z ? 1 : 0, r5));
                this.f14875 = list2;
                this.f14879 = it;
                this.f14874 = null;
                this.f14878 = null;
                this.f14880 = 2;
                obj2 = ge2Var.f6152.invoke(new ke2((SharedPreferences) ge2Var.f6149.getValue(), ge2Var.f6150), obj2, this);
                if (obj2 == uxVar) {
                    return uxVar;
                }
            }
            list = list2;
        } else if (i4 == 2) {
            Iterator it2 = (Iterator) this.f14879;
            list = (List) this.f14875;
            qk0.m8597(obj);
            it = it2;
            obj2 = obj;
        }
        if (!it.hasNext()) {
            ge2 ge2Var2 = (ge2) it.next();
            this.f14875 = list;
            this.f14879 = it;
            this.f14874 = ge2Var2;
            this.f14878 = obj2;
            this.f14880 = 1;
            obj3 = ge2Var2.m5539(obj2, this);
            if (obj3 == uxVar) {
                return uxVar;
            }
            list2 = list;
            ge2Var = ge2Var2;
            if (((Boolean) obj3).booleanValue()) {
            }
            list = list2;
            if (!it.hasNext()) {
                return obj2;
            }
        }
        jk.m6318("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
