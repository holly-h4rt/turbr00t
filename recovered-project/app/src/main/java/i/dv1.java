package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dv1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4629;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ fv1 f4630;

    public /* synthetic */ dv1(fv1 fv1Var, int i2) {
        this.f4629 = i2;
        this.f4630 = fv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4630.onGranted();
    }
}
