package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class gh implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6183;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ oh f6184;

    public /* synthetic */ gh(oh ohVar, int i2) {
        this.f6183 = i2;
        this.f6184 = ohVar;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, i.rh] */
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6183;
        wh whVar = this.f6184.f10722;
        if (i2 == 0) {
            whVar.f15777 = false;
            return;
        }
        rh rhVar = whVar.f15771;
        rh rhVar2 = rhVar;
        if (rhVar == null) {
            ?? obj = new Object();
            whVar.f15771 = obj;
            rhVar2 = obj;
        }
        rhVar2.onAuthenticationFailed();
    }
}
