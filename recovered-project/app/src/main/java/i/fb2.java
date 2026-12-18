package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fb2 implements i81, AutoCloseable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f5484;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final eb2 f5485;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f5486;

    public fb2(String str, eb2 eb2Var) {
        this.f5484 = str;
        this.f5485 = eb2Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // i.i81
    public final void onStateChanged(k81 k81Var, c81 c81Var) {
        if (c81Var == c81.ON_DESTROY) {
            this.f5486 = false;
            k81Var.getLifecycle().mo5098(this);
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m5333(e81 e81Var, lb2 lb2Var) {
        lb2Var.getClass();
        e81Var.getClass();
        if (this.f5486) {
            jk.m6318("Already attached to lifecycleOwner");
            return;
        }
        this.f5486 = true;
        e81Var.mo5099(this);
        lb2Var.m6743(this.f5484, (gt) this.f5485.f4976.f13003);
    }
}
