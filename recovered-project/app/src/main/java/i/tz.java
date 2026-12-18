package i;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tz extends uk2 implements mq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Iterator f14305;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f14306;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f14307;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Object f14308;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Serializable f14309;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f14310;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f14311;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ l00 f14312;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ p7 f14313;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz(l00 l00Var, p7 p7Var, bx bxVar) {
        super(1, bxVar);
        this.f14312 = l00Var;
        this.f14313 = p7Var;
    }

    @Override // i.mg
    public final bx create(bx bxVar) {
        return new tz(this.f14312, this.f14313, bxVar);
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        return ((tz) create((bx) obj)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v3, types: [i.z32] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [i.z32] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9, types: [i.z32] */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zn1 zn1Var;
        w32 w32Var;
        ?? r10;
        ?? r0;
        sz szVar;
        Iterator it;
        zn1 zn1Var2;
        z32 z32Var;
        w32 w32Var2;
        int hashCode;
        Integer m7219;
        Object obj2;
        int i2 = this.f14307;
        p7 p7Var = this.f14313;
        l00 l00Var = this.f14312;
        ux uxVar = ux.f14912;
        if (i2 == 0) {
            qk0.m8597(obj);
            co1 co1Var = new co1();
            ?? obj3 = new Object();
            Object obj4 = new Object();
            this.f14308 = co1Var;
            this.f14309 = obj3;
            this.f14311 = obj4;
            this.f14310 = obj4;
            this.f14307 = 1;
            Object m6650 = l00.m6650(l00Var, true, this);
            if (m6650 == uxVar) {
                return uxVar;
            }
            zn1Var = co1Var;
            w32Var = obj3;
            Object obj5 = obj4;
            obj = m6650;
            r10 = obj5;
            r0 = obj5;
        } else if (i2 == 1) {
            z32 z32Var2 = (z32) this.f14310;
            z32 z32Var3 = (z32) this.f14311;
            w32 w32Var3 = (w32) this.f14309;
            zn1 zn1Var3 = (zn1) this.f14308;
            qk0.m8597(obj);
            zn1Var = zn1Var3;
            w32Var = w32Var3;
            r10 = z32Var3;
            r0 = z32Var2;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f14306;
                    obj2 = this.f14308;
                    qk0.m8597(obj);
                    return new lz(hashCode, ((Number) obj).intValue(), obj2);
                }
                zn1Var2 = (zn1) this.f14311;
                z32Var = (z32) this.f14309;
                w32Var2 = (w32) this.f14308;
                qk0.m8597(obj);
                try {
                    w32Var2.f15545 = true;
                    zn1Var2.mo4021(null);
                    Object obj6 = z32Var.f17119;
                    hashCode = obj6 == null ? obj6.hashCode() : 0;
                    mf2 m6656 = l00Var.m6656();
                    this.f14308 = obj6;
                    this.f14309 = null;
                    this.f14311 = null;
                    this.f14306 = hashCode;
                    this.f14307 = 4;
                    m7219 = m6656.m7219();
                    if (m7219 != uxVar) {
                        return uxVar;
                    }
                    obj = m7219;
                    obj2 = obj6;
                    return new lz(hashCode, ((Number) obj).intValue(), obj2);
                } catch (Throwable th) {
                    zn1Var2.mo4021(null);
                    throw th;
                }
            }
            it = this.f14305;
            szVar = (sz) this.f14310;
            r10 = (z32) this.f14311;
            w32Var = (w32) this.f14309;
            zn1Var = (zn1) this.f14308;
            qk0.m8597(obj);
            while (it.hasNext()) {
                oq0 oq0Var = (oq0) it.next();
                this.f14308 = zn1Var;
                this.f14309 = w32Var;
                this.f14311 = r10;
                this.f14310 = szVar;
                this.f14305 = it;
                this.f14307 = 2;
                if (oq0Var.invoke(szVar, this) == uxVar) {
                    return uxVar;
                }
            }
            zn1Var2 = zn1Var;
            p7Var.f11548 = null;
            this.f14308 = w32Var;
            this.f14309 = r10;
            this.f14311 = zn1Var2;
            this.f14310 = null;
            this.f14305 = null;
            this.f14307 = 3;
            if (zn1Var2.mo4019(this) != uxVar) {
                return uxVar;
            }
            z32Var = r10;
            w32Var2 = w32Var;
            w32Var2.f15545 = true;
            zn1Var2.mo4021(null);
            Object obj62 = z32Var.f17119;
            if (obj62 == null) {
            }
            mf2 m66562 = l00Var.m6656();
            this.f14308 = obj62;
            this.f14309 = null;
            this.f14311 = null;
            this.f14306 = hashCode;
            this.f14307 = 4;
            m7219 = m66562.m7219();
            if (m7219 != uxVar) {
            }
        }
        r0.f17119 = ((lz) obj).f9200;
        szVar = new sz(zn1Var, w32Var, r10, l00Var);
        List list = (List) p7Var.f11548;
        if (list != null) {
            it = list.iterator();
            while (it.hasNext()) {
            }
        }
        zn1Var2 = zn1Var;
        p7Var.f11548 = null;
        this.f14308 = w32Var;
        this.f14309 = r10;
        this.f14311 = zn1Var2;
        this.f14310 = null;
        this.f14305 = null;
        this.f14307 = 3;
        if (zn1Var2.mo4019(this) != uxVar) {
        }
    }
}
