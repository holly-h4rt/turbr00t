package j$.time.chrono;

import j$.time.LocalTime;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface b extends j$.time.temporal.m, j$.time.temporal.o, Comparable {
    default long A() {
        return g(j$.time.temporal.a.EPOCH_DAY);
    }

    default e B(LocalTime localTime) {
        return new g(this, localTime);
    }

    default n C() {
        return d().u(e(j$.time.temporal.a.ERA));
    }

    @Override // java.lang.Comparable
    /* renamed from: F */
    default int compareTo(b bVar) {
        int compare = Long.compare(A(), bVar.A());
        if (compare != 0) {
            return compare;
        }
        return ((a) d()).getId().compareTo(bVar.d().getId());
    }

    @Override // j$.time.temporal.m
    default b a(long j, j$.time.temporal.s sVar) {
        return d.r(d(), super.a(j, sVar));
    }

    @Override // j$.time.temporal.n
    default Object b(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.a || aVar == j$.time.temporal.r.e || aVar == j$.time.temporal.r.d || aVar == j$.time.temporal.r.g) {
            return null;
        }
        return aVar == j$.time.temporal.r.b ? d() : aVar == j$.time.temporal.r.c ? j$.time.temporal.b.DAYS : aVar.a(this);
    }

    @Override // j$.time.temporal.o
    default j$.time.temporal.m c(j$.time.temporal.m mVar) {
        return mVar.h(A(), j$.time.temporal.a.EPOCH_DAY);
    }

    m d();

    @Override // j$.time.temporal.n
    default boolean f(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).isDateBased() : qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.m
    b h(long j, j$.time.temporal.q qVar);

    int hashCode();

    @Override // j$.time.temporal.m
    b k(long j, j$.time.temporal.s sVar);

    String toString();
}
