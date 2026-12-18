package i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gh0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f6185 = true;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Method f6186;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f6187;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f6188;

    public gh0(Method method, Object obj) {
        if (obj == null) {
            jk.m6313("EventProducer target cannot be null.");
            throw null;
        }
        if (method == null) {
            jk.m6313("EventProducer method cannot be null.");
            throw null;
        }
        this.f6187 = obj;
        this.f6186 = method;
        method.setAccessible(true);
        this.f6188 = obj.hashCode() + ((method.hashCode() + 31) * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gh0.class == obj.getClass()) {
            gh0 gh0Var = (gh0) obj;
            if (this.f6186.equals(gh0Var.f6186) && this.f6187 == gh0Var.f6187) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6188;
    }

    public final String toString() {
        return "[EventProducer " + this.f6186 + "]";
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object m5572() {
        if (!this.f6185) {
            jk.m6318(toString().concat(" has been invalidated and can no longer produce events."));
            return null;
        }
        try {
            return this.f6186.invoke(this.f6187, null);
        } catch (IllegalAccessException e) {
            jk.m6315(e);
            return null;
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof Error) {
                throw ((Error) e2.getCause());
            }
            throw e2;
        }
    }
}
