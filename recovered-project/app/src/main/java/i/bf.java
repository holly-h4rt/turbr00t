package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class bf implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3241;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ cf f3242;

    public /* synthetic */ bf(cf cfVar, int i2) {
        this.f3241 = i2;
        this.f3242 = cfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f3241;
        df dfVar = this.f3242.f3696;
        if (i2 != 0) {
            if (!dfVar.m4820()) {
                return;
            }
        } else if (!dfVar.m4820()) {
            return;
        }
        dfVar.dismiss();
    }
}
