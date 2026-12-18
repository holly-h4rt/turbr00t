package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ee3 implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ sa1 f5007;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ la1 f5008;

    public ee3(sa1 sa1Var, la1 la1Var) {
        this.f5007 = sa1Var;
        this.f5008 = la1Var;
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof rd3) {
            this.f5007.f13415.compareAndSet(-256, ((rd3) th).f12893);
        }
        this.f5008.cancel(false);
        return zw2.f17509;
    }
}
