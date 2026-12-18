package i;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k00 extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ l00 f8080;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f8081;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f8082;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public x32 f8083;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f8084;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ x32 f8085;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ Object f8086;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k00(x32 x32Var, l00 l00Var, Object obj, boolean z, bx bxVar) {
        super(2, bxVar);
        this.f8085 = x32Var;
        this.f8080 = l00Var;
        this.f8081 = obj;
        this.f8082 = z;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        k00 k00Var = new k00(this.f8085, this.f8080, this.f8081, this.f8082, bxVar);
        k00Var.f8086 = obj;
        return k00Var;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((k00) create((yj0) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0066  */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        yj0 yj0Var;
        x32 x32Var;
        int i2 = this.f8084;
        Object obj2 = this.f8081;
        l00 l00Var = this.f8080;
        x32 x32Var2 = this.f8085;
        ux uxVar = ux.f14912;
        if (i2 == 0) {
            qk0.m8597(obj);
            yj0 yj0Var2 = (yj0) this.f8086;
            mf2 m6656 = l00Var.m6656();
            this.f8086 = yj0Var2;
            this.f8083 = x32Var2;
            this.f8084 = 1;
            Integer num = new Integer(((AtomicInteger) m6656.f9603.f9939).incrementAndGet());
            if (num == uxVar) {
                return uxVar;
            }
            yj0Var = yj0Var2;
            obj = num;
            x32Var = x32Var2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qk0.m8597(obj);
                if (this.f8082) {
                    l00Var.f8729.m7147(new lz(obj2 != null ? obj2.hashCode() : 0, x32Var2.f16055, obj2));
                }
                return zw2.f17509;
            }
            x32Var = this.f8083;
            yj0Var = (yj0) this.f8086;
            qk0.m8597(obj);
        }
        x32Var.f16055 = ((Number) obj).intValue();
        this.f8086 = null;
        this.f8083 = null;
        this.f8084 = 2;
        if (yj0Var.m10141(obj2, this) == uxVar) {
            return uxVar;
        }
        if (this.f8082) {
        }
        return zw2.f17509;
    }
}
