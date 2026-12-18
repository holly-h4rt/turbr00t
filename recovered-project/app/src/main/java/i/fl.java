package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fl extends cx {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public /* synthetic */ Object f5659;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ gl f5660;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f5661;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl(gl glVar, cx cxVar) {
        super(cxVar);
        this.f5660 = glVar;
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        this.f5659 = obj;
        this.f5661 |= Integer.MIN_VALUE;
        Object m5665 = this.f5660.m5665(null, 0, 0L, this);
        return m5665 != ux.f14912 ? new kp(m5665) : m5665;
    }
}
