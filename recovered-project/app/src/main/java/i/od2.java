package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class od2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final n81 f10678;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final c81 f10679;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f10680;

    public od2(n81 n81Var, c81 c81Var) {
        n81Var.getClass();
        c81Var.getClass();
        this.f10678 = n81Var;
        this.f10679 = c81Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f10680) {
            return;
        }
        this.f10678.m7516(this.f10679);
        this.f10680 = true;
    }
}
