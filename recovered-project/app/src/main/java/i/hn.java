package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hn extends s0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ in f6757;

    public hn(in inVar) {
        this.f6757 = inVar;
    }

    @Override // i.s0
    public final String pendingToString() {
        fn fnVar = (fn) this.f6757.f7342.get();
        if (fnVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + fnVar.f5677 + "]";
    }
}
