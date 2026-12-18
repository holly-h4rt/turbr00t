package j$.time.temporal;

import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface n {
    default Object b(j$.time.format.a aVar) {
        if (aVar == r.a || aVar == r.b || aVar == r.c) {
            return null;
        }
        return aVar.a(this);
    }

    default int e(q qVar) {
        u j = j(qVar);
        if (j.a < -2147483648L || j.d > 2147483647L) {
            throw new RuntimeException("Invalid field " + qVar + " for get() method, use getLong() instead");
        }
        long g = g(qVar);
        if (j.d(g)) {
            return (int) g;
        }
        throw new RuntimeException("Invalid value for " + qVar + " (valid values " + j + "): " + g);
    }

    boolean f(q qVar);

    long g(q qVar);

    default u j(q qVar) {
        if (!(qVar instanceof a)) {
            Objects.requireNonNull(qVar, "field");
            return qVar.t(this);
        }
        if (f(qVar)) {
            return ((a) qVar).b;
        }
        throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
    }
}
