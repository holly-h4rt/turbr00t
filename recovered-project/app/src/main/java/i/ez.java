package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ez extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f5275;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ a72 f5276;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ mq0 f5277;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ls2 f5278;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f5279;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f5280;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ Object f5281;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez(bx bxVar, mq0 mq0Var, a72 a72Var, boolean z, boolean z2) {
        super(2, bxVar);
        this.f5280 = z;
        this.f5275 = z2;
        this.f5276 = a72Var;
        this.f5277 = mq0Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        ez ezVar = new ez(bxVar, this.f5277, this.f5276, this.f5280, this.f5275);
        ezVar.f5281 = obj;
        return ezVar;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((ez) create((ms2) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ls2 ls2Var;
        ms2 ms2Var;
        ls2 ls2Var2;
        ms2 ms2Var2;
        ms2 ms2Var3;
        Object obj2;
        int i2 = this.f5279;
        mq0 mq0Var = this.f5277;
        a72 a72Var = this.f5276;
        boolean z = this.f5275;
        ux uxVar = ux.f14912;
        if (i2 == 0) {
            qk0.m8597(obj);
            ms2 ms2Var4 = (ms2) this.f5281;
            if (!this.f5280) {
                ms2Var4.getClass();
                return mq0Var.invoke(((m12) ms2Var4).mo6638());
            }
            ls2Var = z ? ls2.f9138 : ls2.f9139;
            if (z) {
                ls2 ls2Var3 = ls2Var;
                ms2Var = ms2Var4;
                ls2Var2 = ls2Var3;
                dz dzVar = new dz(null, mq0Var, 0);
                this.f5281 = ms2Var;
                this.f5278 = null;
                this.f5279 = 3;
                obj = ms2Var.mo7322(ls2Var2, dzVar, this);
                if (obj == uxVar) {
                }
                if (z) {
                }
            } else {
                this.f5281 = ms2Var4;
                this.f5278 = ls2Var;
                this.f5279 = 1;
                Object mo7321 = ms2Var4.mo7321(this);
                if (mo7321 == uxVar) {
                    return uxVar;
                }
                ms2Var2 = ms2Var4;
                obj = mo7321;
            }
        } else if (i2 == 1) {
            ls2Var = this.f5278;
            ms2Var2 = (ms2) this.f5281;
            qk0.m8597(obj);
        } else if (i2 == 2) {
            ls2Var = this.f5278;
            ms2Var3 = (ms2) this.f5281;
            qk0.m8597(obj);
            ls2Var2 = ls2Var;
            ms2Var = ms2Var3;
            dz dzVar2 = new dz(null, mq0Var, 0);
            this.f5281 = ms2Var;
            this.f5278 = null;
            this.f5279 = 3;
            obj = ms2Var.mo7322(ls2Var2, dzVar2, this);
            if (obj == uxVar) {
                return uxVar;
            }
            if (z) {
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Object obj3 = this.f5281;
                qk0.m8597(obj);
                obj2 = obj3;
                if (!((Boolean) obj).booleanValue()) {
                    return obj2;
                }
                e31 m3365 = a72Var.m3365();
                m3365.f4827.m3853(m3365.f4823, m3365.f4824);
                return obj2;
            }
            ms2Var = (ms2) this.f5281;
            qk0.m8597(obj);
            if (z) {
                return obj;
            }
            this.f5281 = obj;
            this.f5279 = 4;
            Object mo73212 = ms2Var.mo7321(this);
            if (mo73212 == uxVar) {
                return uxVar;
            }
            obj2 = obj;
            obj = mo73212;
            if (!((Boolean) obj).booleanValue()) {
            }
        }
        if (((Boolean) obj).booleanValue()) {
            ls2Var2 = ls2Var;
            ms2Var = ms2Var2;
            dz dzVar22 = new dz(null, mq0Var, 0);
            this.f5281 = ms2Var;
            this.f5278 = null;
            this.f5279 = 3;
            obj = ms2Var.mo7322(ls2Var2, dzVar22, this);
            if (obj == uxVar) {
            }
            if (z) {
            }
        } else {
            e31 m33652 = a72Var.m3365();
            this.f5281 = ms2Var2;
            this.f5278 = ls2Var;
            this.f5279 = 2;
            if (m33652.m5070(this) == uxVar) {
                return uxVar;
            }
            ms2Var3 = ms2Var2;
            ls2Var2 = ls2Var;
            ms2Var = ms2Var3;
            dz dzVar222 = new dz(null, mq0Var, 0);
            this.f5281 = ms2Var;
            this.f5278 = null;
            this.f5279 = 3;
            obj = ms2Var.mo7322(ls2Var2, dzVar222, this);
            if (obj == uxVar) {
            }
            if (z) {
            }
        }
    }
}
