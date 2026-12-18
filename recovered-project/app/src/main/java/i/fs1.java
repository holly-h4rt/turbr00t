package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fs1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5736;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ns1 f5737;

    public /* synthetic */ fs1(ns1 ns1Var, int i2) {
        this.f5736 = i2;
        this.f5737 = ns1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f5736;
        ns1 ns1Var = this.f5737;
        if (i2 != 0) {
            ns1Var.onStart();
        } else {
            ns1Var.onComplete();
        }
    }
}
