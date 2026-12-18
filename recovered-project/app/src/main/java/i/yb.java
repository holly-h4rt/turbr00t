package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yb extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16681;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f16682;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ zb f16683;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(zb zbVar, bx bxVar, int i2) {
        super(2, bxVar);
        this.f16681 = i2;
        this.f16683 = zbVar;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f16681;
        zb zbVar = this.f16683;
        return i2 != 0 ? new yb(zbVar, bxVar, 1) : new yb(zbVar, bxVar, 0);
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((yb) create((tx) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0029, code lost:
    
        if (r4 == 1) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r4 == 1) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002f, code lost:
    
        i.jk.m6318("call to 'resume' before 'invoke' with coroutine");
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        i.qk0.m8597(r7);
     */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f16681;
        zb zbVar = this.f16683;
        ux uxVar = ux.f14912;
        zw2 zw2Var = zw2.f17509;
        int i3 = this.f16682;
        if (i2 != 0) {
            if (i3 == 0) {
                qk0.m8597(obj);
                sb sbVar = zbVar.f17229;
                this.f16682 = 1;
                Object mo3371 = ((tb) sbVar).f13915.mo3371(zw2Var, this);
                if (mo3371 != uxVar) {
                    mo3371 = zw2Var;
                }
                if (mo3371 == uxVar) {
                    return uxVar;
                }
                return zw2Var;
            }
        } else if (i3 == 0) {
            qk0.m8597(obj);
            sb sbVar2 = zbVar.f17229;
            this.f16682 = 1;
            Object mo33712 = ((tb) sbVar2).f13913.mo3371(zw2Var, this);
            if (mo33712 != uxVar) {
                mo33712 = zw2Var;
            }
            if (mo33712 == uxVar) {
                return uxVar;
            }
            return zw2Var;
        }
    }
}
