package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fn {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f5675;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public in f5676;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Object f5677;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public n52 f5678;

    public final void finalize() {
        n52 n52Var;
        in inVar = this.f5676;
        if (inVar != null) {
            hn hnVar = inVar.f7343;
            if (!hnVar.isDone()) {
                hnVar.setException(new l0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f5677, 1));
            }
        }
        if (this.f5675 || (n52Var = this.f5678) == null) {
            return;
        }
        n52Var.set(null);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5399(Throwable th) {
        this.f5675 = true;
        in inVar = this.f5676;
        if (inVar == null || !inVar.f7343.setException(th)) {
            return;
        }
        this.f5677 = null;
        this.f5676 = null;
        this.f5678 = null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5400(Object obj) {
        this.f5675 = true;
        in inVar = this.f5676;
        if (inVar == null || !inVar.f7343.set(obj)) {
            return;
        }
        this.f5677 = null;
        this.f5676 = null;
        this.f5678 = null;
    }
}
