package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bh0 extends dh0 {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ fh0 f3263;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final qn f3264;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh0(fh0 fh0Var, long j, qn qnVar) {
        super(j);
        this.f3263 = fh0Var;
        this.f3264 = qnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3264.m8676(this.f3263);
    }

    @Override // i.dh0
    public final String toString() {
        return super.toString() + this.f3264;
    }
}
