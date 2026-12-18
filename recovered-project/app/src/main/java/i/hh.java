package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class hh implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6644;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ oh f6645;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ CharSequence f6646;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f6647;

    public /* synthetic */ hh(oh ohVar, int i2, CharSequence charSequence, int i3) {
        this.f6644 = i3;
        this.f6645 = ohVar;
        this.f6647 = i2;
        this.f6646 = charSequence;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, i.rh] */
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6644;
        CharSequence charSequence = this.f6646;
        int i3 = this.f6647;
        oh ohVar = this.f6645;
        if (i2 == 0) {
            ohVar.m7662(i3, charSequence);
            return;
        }
        wh whVar = ohVar.f10722;
        rh rhVar = whVar.f15771;
        rh rhVar2 = rhVar;
        if (rhVar == null) {
            ?? obj = new Object();
            whVar.f15771 = obj;
            rhVar2 = obj;
        }
        rhVar2.onAuthenticationError(i3, charSequence);
    }
}
