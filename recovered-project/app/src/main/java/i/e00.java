package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e00 extends uk2 implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Throwable f4765;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f4766;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ l00 f4767;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e00(l00 l00Var, bx bxVar) {
        super(1, bxVar);
        this.f4767 = l00Var;
    }

    @Override // i.mg
    public final bx create(bx bxVar) {
        return new e00(this.f4767, bxVar);
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        return ((e00) create((bx) obj)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0028, code lost:
    
        if (r7 != r2) goto L13;
     */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        wh2 wh2Var;
        int i2 = this.f4766;
        l00 l00Var = this.f4767;
        Object obj2 = ux.f14912;
        try {
        } catch (Throwable th2) {
            mf2 m6656 = l00Var.m6656();
            this.f4765 = th2;
            this.f4766 = 2;
            Integer m7219 = m6656.m7219();
            if (m7219 != obj2) {
                obj = m7219;
                th = th2;
            }
        }
        if (i2 == 0) {
            qk0.m8597(obj);
            this.f4766 = 1;
            obj = l00.m6650(l00Var, true, this);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    jk.m6318("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.f4765;
                qk0.m8597(obj);
                wh2Var = new r12(((Number) obj).intValue(), th);
                obj2 = new ut1(wh2Var, Boolean.TRUE);
                return obj2;
            }
            qk0.m8597(obj);
        }
        wh2Var = (wh2) obj;
        obj2 = new ut1(wh2Var, Boolean.TRUE);
        return obj2;
    }
}
