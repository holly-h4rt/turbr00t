package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ky2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8711;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ lz2 f8712;

    public /* synthetic */ ky2(lz2 lz2Var, int i2) {
        this.f8711 = i2;
        this.f8712 = lz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f8711;
        lz2 lz2Var = this.f8712;
        if (i2 != 0) {
            lz2Var.m7128();
            return;
        }
        mi1 mi1Var = lz2Var.f9239;
        lz2Var.f9247 = null;
        lz2Var.f9239 = null;
        if (mi1Var != null) {
            try {
                lz2.f9226.getClass();
                mi1Var.dismiss();
            } catch (RuntimeException unused) {
            }
        }
    }
}
