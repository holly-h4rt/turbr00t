package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nc3 extends uk2 implements pq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f10202;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ wl0 f10203;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ Object[] f10204;

    /* JADX WARN: Type inference failed for: r1v1, types: [i.nc3, i.uk2] */
    @Override // i.pq0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ?? uk2Var = new uk2(3, (bx) obj3);
        uk2Var.f10203 = (wl0) obj;
        uk2Var.f10204 = (Object[]) obj2;
        return uk2Var.invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        kw kwVar;
        int i2 = this.f10202;
        kw kwVar2 = null;
        if (i2 == 0) {
            qk0.m8597(obj);
            wl0 wl0Var = this.f10203;
            kw[] kwVarArr = (kw[]) this.f10204;
            int length = kwVarArr.length;
            int i3 = 0;
            while (true) {
                kwVar = iw.f7444;
                if (i3 >= length) {
                    break;
                }
                kw kwVar3 = kwVarArr[i3];
                if (!y21.m9980(kwVar3, kwVar)) {
                    kwVar2 = kwVar3;
                    break;
                }
                i3++;
            }
            if (kwVar2 != null) {
                kwVar = kwVar2;
            }
            this.f10202 = 1;
            Object mo3371 = wl0Var.mo3371(kwVar, this);
            ux uxVar = ux.f14912;
            if (mo3371 == uxVar) {
                return uxVar;
            }
        } else {
            if (i2 != 1) {
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qk0.m8597(obj);
        }
        return zw2.f17509;
    }
}
