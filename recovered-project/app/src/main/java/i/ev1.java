package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ev1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5223;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f5224;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ fv1 f5225;

    public /* synthetic */ ev1(fv1 fv1Var, String str, int i2) {
        this.f5223 = i2;
        this.f5225 = fv1Var;
        this.f5224 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5225.onDenied(this.f5224);
    }
}
