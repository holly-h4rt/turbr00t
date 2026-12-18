package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dz extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4735;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ Object f4736;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ mq0 f4737;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dz(bx bxVar, mq0 mq0Var, int i2) {
        super(2, bxVar);
        this.f4735 = i2;
        this.f4737 = mq0Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f4735;
        mq0 mq0Var = this.f4737;
        dz dzVar = i2 != 0 ? new dz(bxVar, mq0Var, 1) : new dz(bxVar, mq0Var, 0);
        dzVar.f4736 = obj;
        return dzVar;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((dz) create((kw1) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        mq0 mq0Var = this.f4737;
        qk0.m8597(obj);
        kw1 kw1Var = (kw1) this.f4736;
        kw1Var.getClass();
        return mq0Var.invoke(kw1Var.mo6638());
    }
}
