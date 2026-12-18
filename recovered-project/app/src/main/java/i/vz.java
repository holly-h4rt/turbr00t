package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vz extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15489;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f15490;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ l00 f15491;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vz(l00 l00Var, bx bxVar, int i2) {
        super(2, bxVar);
        this.f15489 = i2;
        this.f15491 = l00Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f15489;
        l00 l00Var = this.f15491;
        if (i2 != 0) {
            return i2 != 1 ? new vz(l00Var, bxVar, 2) : new vz(l00Var, bxVar, 1);
        }
        return new vz(l00Var, bxVar, 0);
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((vz) create(this.f15489 != 0 ? (tx) obj : (wl0) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (r7 != r2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0036, code lost:
    
        if (r3.m6657(r6) != r2) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0053, code lost:
    
        if (r0 == 2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
    
        i.qk0.m8597(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x006c, code lost:
    
        if (r7 != r2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008a, code lost:
    
        if (r0 == 1) goto L39;
     */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f15489;
        zw2 zw2Var = zw2.f17509;
        ux uxVar = ux.f14912;
        l00 l00Var = this.f15491;
        if (i2 != 0) {
            int i3 = 2;
            if (i2 == 1) {
                int i4 = this.f15490;
                if (i4 == 0) {
                    qk0.m8597(obj);
                    p7 p7Var = l00Var.f8726;
                    this.f15490 = 1;
                    Object m9942 = ((xs) p7Var.f11549).m9942(this);
                    if (m9942 != uxVar) {
                        m9942 = zw2Var;
                    }
                } else if (i4 == 1) {
                    qk0.m8597(obj);
                }
                ul0 m10002 = y21.m10002(l00Var.m6656().f9605);
                nm0 nm0Var = new nm0(l00Var, i3);
                this.f15490 = 2;
                if (m10002.mo3458(nm0Var, this) != uxVar) {
                    return zw2Var;
                }
                return uxVar;
            }
            m00 m00Var = l00Var.f8729;
            int i5 = this.f15490;
            try {
                if (i5 == 0) {
                    qk0.m8597(obj);
                    if (m00Var.m7145() instanceof ek0) {
                        return m00Var.m7145();
                    }
                    this.f15490 = 1;
                } else {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            qk0.m8597(obj);
                            return (wh2) obj;
                        }
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qk0.m8597(obj);
                }
                this.f15490 = 2;
                obj = l00.m6649(l00Var, false, this);
            } catch (Throwable th) {
                return new r12(-1, th);
            }
        } else {
            int i6 = this.f15490;
            if (i6 == 0) {
                qk0.m8597(obj);
                this.f15490 = 1;
                if (l00.m6651(l00Var, this) != uxVar) {
                    return zw2Var;
                }
                return uxVar;
            }
        }
    }
}
