package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class el extends cx {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public /* synthetic */ Object f5074;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ gl f5075;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f5076;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el(gl glVar, cx cxVar) {
        super(cxVar);
        this.f5075 = glVar;
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        this.f5074 = obj;
        this.f5076 |= Integer.MIN_VALUE;
        Object m5643 = gl.m5643(this.f5075, this);
        return m5643 != ux.f14912 ? new kp(m5643) : m5643;
    }
}
