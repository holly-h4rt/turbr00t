package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class oh2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10732;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ xm f10733;

    public /* synthetic */ oh2(xm xmVar, int i2) {
        this.f10732 = i2;
        this.f10733 = xmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10733.cancel();
    }
}
