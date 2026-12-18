package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class iz extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ a72 f7462;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ mq0 f7463;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ls2 f7464;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f7465;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f7466;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ Object f7467;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz(bx bxVar, mq0 mq0Var, a72 a72Var, boolean z) {
        super(2, bxVar);
        this.f7466 = z;
        this.f7462 = a72Var;
        this.f7463 = mq0Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        iz izVar = new iz(bxVar, this.f7463, this.f7462, this.f7466);
        izVar.f7467 = obj;
        return izVar;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((iz) create((ms2) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ls2 ls2Var;
        ls2 ls2Var2;
        ms2 ms2Var;
        ms2 ms2Var2;
        Object obj2;
        int i2 = this.f7465;
        mq0 mq0Var = this.f7463;
        if (i2 == 0) {
            qk0.m8597(obj);
            ms2 ms2Var3 = (ms2) this.f7467;
            ms2Var3.getClass();
            return mq0Var.invoke(((m12) ms2Var3).mo6638());
        }
        a72 a72Var = this.f7462;
        ux uxVar = ux.f14912;
        bx bxVar = null;
        int i3 = 1;
        if (i2 == 1) {
            ls2Var = this.f7464;
            ms2 ms2Var4 = (ms2) this.f7467;
            qk0.m8597(obj);
            if (((Boolean) obj).booleanValue()) {
                ls2Var2 = ls2Var;
                ms2Var = ms2Var4;
                dz dzVar = new dz(bxVar, mq0Var, i3);
                this.f7467 = ms2Var;
                this.f7464 = null;
                this.f7465 = 3;
                obj = ms2Var.mo7322(ls2Var2, dzVar, this);
                if (obj == uxVar) {
                    return uxVar;
                }
                if (this.f7466) {
                }
            } else {
                e31 m3365 = a72Var.m3365();
                this.f7467 = ms2Var4;
                this.f7464 = ls2Var;
                this.f7465 = 2;
                if (m3365.m5070(this) == uxVar) {
                    return uxVar;
                }
                ms2Var2 = ms2Var4;
            }
        } else if (i2 == 2) {
            ls2Var = this.f7464;
            ms2Var2 = (ms2) this.f7467;
            qk0.m8597(obj);
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Object obj3 = this.f7467;
                qk0.m8597(obj);
                obj2 = obj3;
                if (!((Boolean) obj).booleanValue()) {
                    return obj2;
                }
                e31 m33652 = a72Var.m3365();
                m33652.f4827.m3853(m33652.f4823, m33652.f4824);
                return obj2;
            }
            ms2Var = (ms2) this.f7467;
            qk0.m8597(obj);
            if (this.f7466) {
                return obj;
            }
            this.f7467 = obj;
            this.f7465 = 4;
            Object mo7321 = ms2Var.mo7321(this);
            if (mo7321 == uxVar) {
                return uxVar;
            }
            obj2 = obj;
            obj = mo7321;
            if (!((Boolean) obj).booleanValue()) {
            }
        }
        ls2Var2 = ls2Var;
        ms2Var = ms2Var2;
        dz dzVar2 = new dz(bxVar, mq0Var, i3);
        this.f7467 = ms2Var;
        this.f7464 = null;
        this.f7465 = 3;
        obj = ms2Var.mo7322(ls2Var2, dzVar2, this);
        if (obj == uxVar) {
        }
        if (this.f7466) {
        }
    }
}
