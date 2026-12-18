package i;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rs extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ gl f13047;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f13048;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ul0[] f13049;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ AtomicInteger f13050;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f13051;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs(ul0[] ul0VarArr, int i2, AtomicInteger atomicInteger, gl glVar, bx bxVar) {
        super(2, bxVar);
        this.f13049 = ul0VarArr;
        this.f13051 = i2;
        this.f13050 = atomicInteger;
        this.f13047 = glVar;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        return new rs(this.f13049, this.f13051, this.f13050, this.f13047, bxVar);
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((rs) create((tx) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f13048;
        AtomicInteger atomicInteger = this.f13050;
        gl glVar = this.f13047;
        try {
            if (i2 == 0) {
                qk0.m8597(obj);
                ul0[] ul0VarArr = this.f13049;
                int i3 = this.f13051;
                ul0 ul0Var = ul0VarArr[i3];
                qs qsVar = new qs(glVar, i3);
                this.f13048 = 1;
                Object mo3458 = ul0Var.mo3458(qsVar, this);
                ux uxVar = ux.f14912;
                if (mo3458 == uxVar) {
                    return uxVar;
                }
            } else {
                if (i2 != 1) {
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qk0.m8597(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                glVar.m5655(null);
            }
            return zw2.f17509;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                glVar.m5655(null);
            }
        }
    }
}
