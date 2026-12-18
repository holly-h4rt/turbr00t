package i;

import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hx1 extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6907;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f6908;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ oq0 f6909;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ Object f6910;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hx1(oq0 oq0Var, bx bxVar, int i2) {
        super(2, bxVar);
        this.f6907 = i2;
        this.f6909 = oq0Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f6907;
        oq0 oq0Var = this.f6909;
        hx1 hx1Var = i2 != 0 ? new hx1(oq0Var, bxVar, 1) : new hx1(oq0Var, bxVar, 0);
        hx1Var.f6910 = obj;
        return hx1Var;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((hx1) create((ox1) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f6907;
        oq0 oq0Var = this.f6909;
        ux uxVar = ux.f14912;
        int i3 = this.f6908;
        if (i2 == 0) {
            if (i3 == 0) {
                qk0.m8597(obj);
                ox1 ox1Var = (ox1) this.f6910;
                this.f6908 = 1;
                obj = oq0Var.invoke(ox1Var, this);
                if (obj == uxVar) {
                    return uxVar;
                }
            } else if (i3 == 1) {
                qk0.m8597(obj);
            }
            ox1 ox1Var2 = (ox1) obj;
            ox1Var2.getClass();
            ((sn1) ox1Var2).f13551.f11588.set(true);
            return ox1Var2;
        }
        if (i3 == 0) {
            qk0.m8597(obj);
            sn1 sn1Var = new sn1(new LinkedHashMap(((ox1) this.f6910).mo7983()), false);
            this.f6910 = sn1Var;
            this.f6908 = 1;
            return oq0Var.invoke(sn1Var, this) != uxVar ? sn1Var : uxVar;
        }
        if (i3 == 1) {
            sn1 sn1Var2 = (sn1) this.f6910;
            qk0.m8597(obj);
            return sn1Var2;
        }
        jk.m6318("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
