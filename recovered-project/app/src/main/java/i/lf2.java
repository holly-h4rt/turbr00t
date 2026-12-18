package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lf2 extends uk2 implements oq0 {
    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        return new uk2(2, bxVar);
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        lf2 lf2Var = (lf2) create((wl0) obj, (bx) obj2);
        zw2 zw2Var = zw2.f17509;
        lf2Var.invokeSuspend(zw2Var);
        return zw2Var;
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        qk0.m8597(obj);
        return zw2.f17509;
    }
}
