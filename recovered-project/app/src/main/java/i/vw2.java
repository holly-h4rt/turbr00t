package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vw2 extends uk2 implements qq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f15463;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ Throwable f15464;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ long f15465;

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f15463;
        if (i2 == 0) {
            qk0.m8597(obj);
            Throwable th = this.f15464;
            long j = this.f15465;
            qb1.m8390().m8393(xw2.f16431, "Cannot check for unfinished work", th);
            long min = Math.min(j * 30000, xw2.f16430);
            this.f15463 = 1;
            Object m5574 = gi.m5574(min, this);
            ux uxVar = ux.f14912;
            if (m5574 == uxVar) {
                return uxVar;
            }
        } else {
            if (i2 != 1) {
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qk0.m8597(obj);
        }
        return Boolean.TRUE;
    }
}
