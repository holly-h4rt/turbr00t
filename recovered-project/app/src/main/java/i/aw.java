package i;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class aw extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2869 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ Object f2870;

    public /* synthetic */ aw(int i2, bx bxVar) {
        super(i2, bxVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(jd3 jd3Var, bx bxVar) {
        super(2, bxVar);
        this.f2870 = jd3Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        if (this.f2869 == 0) {
            return new aw((jd3) this.f2870, bxVar);
        }
        aw awVar = new aw(2, bxVar);
        awVar.f2870 = obj;
        return awVar;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f2869;
        zw2 zw2Var = zw2.f17509;
        if (i2 != 0) {
            return ((aw) create((wh2) obj, (bx) obj2)).invokeSuspend(zw2Var);
        }
        ((aw) create((kw) obj, (bx) obj2)).invokeSuspend(zw2Var);
        return zw2Var;
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f2869;
        qk0.m8597(obj);
        if (i2 != 0) {
            return Boolean.valueOf(!(((wh2) this.f2870) instanceof ek0));
        }
        String str = bw.f3439;
        jd3 jd3Var = (jd3) this.f2870;
        qb1 m8390 = qb1.m8390();
        Objects.toString(jd3Var);
        m8390.getClass();
        return zw2.f17509;
    }
}
