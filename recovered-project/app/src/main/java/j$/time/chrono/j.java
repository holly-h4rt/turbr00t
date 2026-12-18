package j$.time.chrono;

import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface j extends j$.time.temporal.m, Comparable {
    default long H() {
        return ((l().A() * 86400) + toLocalTime().P()) - getOffset().getTotalSeconds();
    }

    @Override // j$.time.temporal.m
    default j a(long j, j$.time.temporal.s sVar) {
        return l.r(d(), super.a(j, sVar));
    }

    @Override // j$.time.temporal.n
    default Object b(j$.time.format.a aVar) {
        return (aVar == j$.time.temporal.r.e || aVar == j$.time.temporal.r.a) ? getZone() : aVar == j$.time.temporal.r.d ? getOffset() : aVar == j$.time.temporal.r.g ? toLocalTime() : aVar == j$.time.temporal.r.b ? d() : aVar == j$.time.temporal.r.c ? j$.time.temporal.b.NANOS : aVar.a(this);
    }

    default m d() {
        return l().d();
    }

    @Override // j$.time.temporal.n
    default int e(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return super.e(qVar);
        }
        int i2 = i.a[((j$.time.temporal.a) qVar).ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? s().e(qVar) : getOffset().getTotalSeconds();
        }
        throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    @Override // j$.time.temporal.n
    default long g(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.E(this);
        }
        int i2 = i.a[((j$.time.temporal.a) qVar).ordinal()];
        return i2 != 1 ? i2 != 2 ? s().g(qVar) : getOffset().getTotalSeconds() : H();
    }

    ZoneOffset getOffset();

    ZoneId getZone();

    @Override // j$.time.temporal.n
    default j$.time.temporal.u j(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? (qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.OFFSET_SECONDS) ? ((j$.time.temporal.a) qVar).b : s().j(qVar) : qVar.t(this);
    }

    default b l() {
        return s().l();
    }

    @Override // java.lang.Comparable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    default int compareTo(j jVar) {
        int compare = Long.compare(H(), jVar.H());
        if (compare != 0) {
            return compare;
        }
        int nano = toLocalTime().getNano() - jVar.toLocalTime().getNano();
        if (nano != 0) {
            return nano;
        }
        int compareTo = s().compareTo(jVar.s());
        if (compareTo != 0) {
            return compareTo;
        }
        int compareTo2 = getZone().getId().compareTo(jVar.getZone().getId());
        if (compareTo2 != 0) {
            return compareTo2;
        }
        return ((a) d()).getId().compareTo(jVar.d().getId());
    }

    e s();

    default LocalTime toLocalTime() {
        return s().toLocalTime();
    }

    j v(ZoneId zoneId);

    @Override // j$.time.temporal.m
    default j w(j$.time.temporal.o oVar) {
        return l.r(d(), oVar.c(this));
    }
}
