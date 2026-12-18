package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hr1 implements uj2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ir1 f6823;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public volatile ns1 f6824;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f6825 = false;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f6822 = false;

    public hr1(ns1 ns1Var, ir1 ir1Var) {
        this.f6824 = ns1Var;
        this.f6823 = ir1Var;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5922(Throwable th) {
        ns1 ns1Var = this.f6824;
        if (ns1Var != null) {
            this.f6822 = true;
            ir1.m6150(this.f6823, new xq0(10, ns1Var, th));
        }
        this.f6824 = null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5923() {
        ns1 ns1Var = this.f6824;
        boolean z = this.f6825;
        if (!z && ns1Var != null && !this.f6822) {
            this.f6825 = true;
            ir1.m6150(this.f6823, new fs1(ns1Var, 0));
        } else if (!this.f6822 && z) {
            jw0.m6363("onComplete called more than once");
            return;
        }
        this.f6824 = null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5924(Object obj) {
        ns1 ns1Var = this.f6824;
        boolean z = this.f6825;
        if (!z && ns1Var != null && !this.f6822) {
            ir1.m6150(this.f6823, new xq0(11, ns1Var, obj));
        } else if (z) {
            jw0.m6363("onNext should not be called after onComplete has been called");
        }
    }
}
