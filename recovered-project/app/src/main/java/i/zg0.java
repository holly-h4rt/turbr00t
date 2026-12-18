package i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zg0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f17307 = true;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Method f17308;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f17309;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f17310;

    public zg0(Method method, Object obj) {
        if (obj == null) {
            jk.m6313("EventHandler target cannot be null.");
            throw null;
        }
        if (method == null) {
            jk.m6313("EventHandler method cannot be null.");
            throw null;
        }
        this.f17309 = obj;
        this.f17308 = method;
        method.setAccessible(true);
        this.f17310 = obj.hashCode() + ((method.hashCode() + 31) * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zg0.class == obj.getClass()) {
            zg0 zg0Var = (zg0) obj;
            if (this.f17308.equals(zg0Var.f17308) && this.f17309 == zg0Var.f17309) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f17310;
    }

    public final String toString() {
        return "[EventHandler " + this.f17308 + "]";
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10362(Object obj) {
        if (!this.f17307) {
            jk.m6318(toString().concat(" has been invalidated and can no longer handle events."));
            return;
        }
        try {
            this.f17308.invoke(this.f17309, obj);
        } catch (IllegalAccessException e) {
            jk.m6315(e);
        } catch (InvocationTargetException e2) {
            if (!(e2.getCause() instanceof Error)) {
                throw e2;
            }
            throw ((Error) e2.getCause());
        }
    }
}
