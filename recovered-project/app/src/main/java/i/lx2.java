package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lx2 implements s71, Serializable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public lq0 f9192;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f9193;

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new a21(getValue());
    }

    @Override // i.s71
    public final Object getValue() {
        Object obj = this.f9193;
        if (obj != p12.f11456) {
            return obj;
        }
        lq0 lq0Var = this.f9192;
        lq0Var.getClass();
        Object invoke = lq0Var.invoke();
        this.f9193 = invoke;
        this.f9192 = null;
        return invoke;
    }

    public final String toString() {
        return this.f9193 != p12.f11456 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
