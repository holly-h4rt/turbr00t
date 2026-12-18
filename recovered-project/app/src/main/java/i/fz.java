package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fz extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ mq0 f5827;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f5828;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ a72 f5829;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f5830;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f5831;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz(bx bxVar, mq0 mq0Var, a72 a72Var, boolean z, boolean z2) {
        super(2, bxVar);
        this.f5829 = a72Var;
        this.f5831 = z;
        this.f5830 = z2;
        this.f5827 = mq0Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        return new fz(bxVar, this.f5827, this.f5829, this.f5831, this.f5830);
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((fz) create((tx) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f5828;
        if (i2 != 0) {
            if (i2 == 1) {
                qk0.m8597(obj);
                return obj;
            }
            jk.m6318("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        qk0.m8597(obj);
        mq0 mq0Var = this.f5827;
        a72 a72Var = this.f5829;
        boolean z = this.f5830;
        boolean z2 = this.f5831;
        ez ezVar = new ez(null, mq0Var, a72Var, z, z2);
        this.f5828 = 1;
        Object m3358 = a72Var.m3358(z2, ezVar, this);
        ux uxVar = ux.f14912;
        return m3358 == uxVar ? uxVar : m3358;
    }
}
