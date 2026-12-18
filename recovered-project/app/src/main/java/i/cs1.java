package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class cs1 extends vq0 implements lq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3836;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cs1(int i2, Object obj, Class cls, String str, String str2, int i3, int i4) {
        super(obj, str, i2, str2, i3, cls);
        this.f3836 = i4;
    }

    @Override // i.lq0
    public final Object invoke() {
        int i2 = this.f3836;
        zw2 zw2Var = zw2.f17509;
        Object obj = this.receiver;
        if (i2 == 0 || i2 == 1) {
            ((ds1) obj).m4910();
            return zw2Var;
        }
        a72 a72Var = (a72) obj;
        zw zwVar = a72Var.f2593;
        if (zwVar == null) {
            y21.m10008("coroutineScope");
            throw null;
        }
        a51 a51Var = (a51) zwVar.f17500.mo5993(p12.f11460);
        if (a51Var == null) {
            l50.m6675(zwVar, "Scope cannot be cancelled because it does not have a job: ");
            return null;
        }
        a51Var.mo3328(null);
        a72Var.m3365();
        x62 x62Var = a72Var.f2587;
        if (x62Var != null) {
            x62Var.f16110.close();
            return zw2Var;
        }
        y21.m10008("connectionManager");
        throw null;
    }
}
