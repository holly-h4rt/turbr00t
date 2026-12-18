package i;

import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b51 extends CancellationException {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final transient i51 f2992;

    public b51(String str, Throwable th, i51 i51Var) {
        super(str);
        this.f2992 = i51Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof b51) {
                b51 b51Var = (b51) obj;
                if (y21.m9980(b51Var.getMessage(), getMessage())) {
                    Object obj2 = b51Var.f2992;
                    if (obj2 == null) {
                        obj2 = zp1.f17434;
                    }
                    Object obj3 = this.f2992;
                    if (obj3 == null) {
                        obj3 = zp1.f17434;
                    }
                    if (!y21.m9980(obj2, obj3) || !y21.m9980(b51Var.getCause(), getCause())) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int hashCode = message.hashCode() * 31;
        Object obj = this.f2992;
        if (obj == null) {
            obj = zp1.f17434;
        }
        int hashCode2 = (hashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return hashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.f2992;
        if (obj == null) {
            obj = zp1.f17434;
        }
        sb.append(obj);
        return sb.toString();
    }
}
