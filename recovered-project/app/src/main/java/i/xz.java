package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xz extends uk2 implements pq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16459 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f16460;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ Object f16461;

    public /* synthetic */ xz(int i2, bx bxVar) {
        super(i2, bxVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz(l00 l00Var, bx bxVar) {
        super(3, bxVar);
        this.f16461 = l00Var;
    }

    @Override // i.pq0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f16459;
        zw2 zw2Var = zw2.f17509;
        if (i2 == 0) {
            return new xz((l00) this.f16461, (bx) obj3).invokeSuspend(zw2Var);
        }
        ((Boolean) obj2).getClass();
        xz xzVar = new xz(3, (bx) obj3);
        xzVar.f16461 = (pj0) obj;
        return xzVar.invokeSuspend(zw2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (i.l00.m6652(r5, r4) == r1) goto L16;
     */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f16459;
        ux uxVar = ux.f14912;
        int i3 = this.f16460;
        if (i2 == 0) {
            if (i3 != 0) {
                if (i3 == 1) {
                    qk0.m8597(obj);
                }
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qk0.m8597(obj);
            l00 l00Var = (l00) this.f16461;
            this.f16460 = 1;
            return zw2.f17509;
        }
        if (i3 != 0) {
            if (i3 == 1) {
                qk0.m8597(obj);
                return obj;
            }
            jk.m6318("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        qk0.m8597(obj);
        pj0 pj0Var = (pj0) this.f16461;
        this.f16460 = 1;
        pj0Var.getClass();
        Object m8214 = pj0.m8214(pj0Var, this);
        if (m8214 != uxVar) {
            return m8214;
        }
        return uxVar;
    }
}
