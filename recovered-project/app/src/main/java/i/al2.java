package i;

import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class al2 implements s71, Serializable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public lq0 f2777;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public volatile Object f2778;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f2779;

    public al2(lq0 lq0Var) {
        lq0Var.getClass();
        this.f2777 = lq0Var;
        this.f2778 = p12.f11456;
        this.f2779 = this;
    }

    private final Object writeReplace() {
        return new a21(getValue());
    }

    @Override // i.s71
    public final Object getValue() {
        Object invoke;
        Object obj = this.f2778;
        p12 p12Var = p12.f11456;
        if (obj != p12Var) {
            return obj;
        }
        synchronized (this.f2779) {
            Object obj2 = this.f2778;
            if (obj2 != p12Var) {
                invoke = obj2;
            } else {
                lq0 lq0Var = this.f2777;
                lq0Var.getClass();
                invoke = lq0Var.invoke();
                this.f2778 = invoke;
                this.f2777 = null;
            }
        }
        return invoke;
    }

    public final String toString() {
        return this.f2778 != p12.f11456 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
