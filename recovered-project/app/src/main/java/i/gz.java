package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gz extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f6394;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ a72 f6395;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ mq0 f6396;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f6397;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz(bx bxVar, mq0 mq0Var, a72 a72Var, boolean z) {
        super(2, bxVar);
        this.f6395 = a72Var;
        this.f6397 = z;
        this.f6396 = mq0Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        return new gz(bxVar, this.f6396, this.f6395, this.f6397);
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((gz) create((tx) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f6394;
        if (i2 != 0) {
            if (i2 == 1) {
                qk0.m8597(obj);
                return obj;
            }
            jk.m6318("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        qk0.m8597(obj);
        mq0 mq0Var = this.f6396;
        a72 a72Var = this.f6395;
        boolean z = this.f6397;
        iz izVar = new iz(null, mq0Var, a72Var, z);
        this.f6394 = 1;
        Object m3358 = a72Var.m3358(z, izVar, this);
        ux uxVar = ux.f14912;
        return m3358 == uxVar ? uxVar : m3358;
    }
}
