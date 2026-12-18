package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f00 extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ int f5290;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Object f5291;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5292;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f5293;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ l00 f5294;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ boolean f5295;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f00(l00 l00Var, int i2, bx bxVar, int i3) {
        super(2, bxVar);
        this.f5292 = i3;
        this.f5294 = l00Var;
        this.f5290 = i2;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f5292;
        int i3 = this.f5290;
        l00 l00Var = this.f5294;
        f00 f00Var = i2 != 0 ? new f00(l00Var, i3, bxVar, 1) : new f00(l00Var, i3, bxVar, 0);
        f00Var.f5295 = ((Boolean) obj).booleanValue();
        return f00Var;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        zw2 zw2Var = zw2.f17509;
        Boolean bool = (Boolean) obj;
        bool.getClass();
        return ((f00) create(bool, (bx) obj2)).invokeSuspend(zw2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x002d, code lost:
    
        if (r9 != r2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
    
        if (r9 != r2) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6 */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        wh2 wh2Var;
        boolean z;
        boolean z2;
        Object obj2;
        boolean z3 = this.f5292;
        int i2 = this.f5290;
        Object obj3 = ux.f14912;
        l00 l00Var = this.f5294;
        int i3 = this.f5293;
        if (z3 != 0) {
            if (i3 == 0) {
                qk0.m8597(obj);
                z2 = this.f5295;
                this.f5295 = z2;
                this.f5293 = 1;
                obj = l00Var.m6654(this);
            } else if (i3 == 1) {
                z2 = this.f5295;
                qk0.m8597(obj);
            } else if (i3 == 2) {
                obj2 = this.f5291;
                qk0.m8597(obj);
                i2 = ((Number) obj).intValue();
                obj = obj2;
                return new lz(obj == null ? obj.hashCode() : 0, i2, obj);
            }
            if (z2) {
                mf2 m6656 = l00Var.m6656();
                this.f5291 = obj;
                this.f5293 = 2;
                Integer m7219 = m6656.m7219();
                if (m7219 != obj3) {
                    Object obj4 = obj;
                    obj = m7219;
                    obj2 = obj4;
                    i2 = ((Number) obj).intValue();
                    obj = obj2;
                }
                return obj3;
            }
            return new lz(obj == null ? obj.hashCode() : 0, i2, obj);
        }
        try {
        } catch (Throwable th2) {
            th = th2;
            if (z3 != 0) {
                mf2 m66562 = l00Var.m6656();
                this.f5291 = th;
                this.f5295 = z3;
                this.f5293 = 2;
                Integer m72192 = m66562.m7219();
                if (m72192 != obj3) {
                    obj = m72192;
                    th = th;
                    z3 = z3;
                }
            }
        }
        if (i3 == 0) {
            qk0.m8597(obj);
            boolean z4 = this.f5295;
            this.f5295 = z4;
            this.f5293 = 1;
            obj = l00.m6650(l00Var, z4, this);
            z3 = z4;
        } else if (i3 == 1) {
            boolean z5 = this.f5295;
            qk0.m8597(obj);
            z3 = z5;
        } else if (i3 == 2) {
            boolean z6 = this.f5295;
            th = (Throwable) this.f5291;
            qk0.m8597(obj);
            z3 = z6;
            i2 = ((Number) obj).intValue();
            th = th;
            wh2Var = new r12(i2, th);
            z = z3;
            obj3 = new ut1(wh2Var, Boolean.valueOf(z));
            return obj3;
        }
        wh2Var = (wh2) obj;
        z = z3;
        obj3 = new ut1(wh2Var, Boolean.valueOf(z));
        return obj3;
        jk.m6318("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
