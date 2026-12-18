package j$.time.chrono;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface n extends j$.time.temporal.n, j$.time.temporal.o {
    @Override // j$.time.temporal.n
    default Object b(j$.time.format.a aVar) {
        return aVar == j$.time.temporal.r.c ? j$.time.temporal.b.ERAS : super.b(aVar);
    }

    @Override // j$.time.temporal.o
    default j$.time.temporal.m c(j$.time.temporal.m mVar) {
        return mVar.h(getValue(), j$.time.temporal.a.ERA);
    }

    @Override // j$.time.temporal.n
    default int e(j$.time.temporal.q qVar) {
        return qVar == j$.time.temporal.a.ERA ? getValue() : super.e(qVar);
    }

    @Override // j$.time.temporal.n
    default boolean f(j$.time.temporal.q qVar) {
        return !(qVar instanceof j$.time.temporal.a) ? qVar == null || !qVar.r(this) : qVar != j$.time.temporal.a.ERA;
    }

    @Override // j$.time.temporal.n
    default long g(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.ERA) {
            return getValue();
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
        }
        return qVar.E(this);
    }

    int getValue();
}
