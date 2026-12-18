package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class je3 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7777;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f7778;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ke3 f7779;

    public je3(ke3 ke3Var, int i2, int i3) {
        this.f7779 = ke3Var;
        this.f7777 = i2;
        this.f7778 = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f7777;
        int i3 = this.f7778;
        ke3 ke3Var = this.f7779;
        ke3Var.setSelectionFromTop(i2, i3);
        ke3Var.requestLayout();
    }
}
