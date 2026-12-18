package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class af implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2694;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ df f2695;

    public /* synthetic */ af(df dfVar, int i2) {
        this.f2694 = i2;
        this.f2695 = dfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2694;
        df dfVar = this.f2695;
        if (i2 == 0) {
            yy yyVar = dfVar.O.f18126;
            cr crVar = dfVar.f4417;
            cf cfVar = new cf(dfVar);
            yyVar.getClass();
            crVar.mo4055(cfVar);
            return;
        }
        if (i2 != 1) {
            dfVar.m4821();
        } else if (dfVar.m4820()) {
            dfVar.dismiss();
        }
    }
}
