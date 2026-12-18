package j$.time.chrono;

import j$.time.LocalTime;
import j$.time.ZoneOffset;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface e extends j$.time.temporal.m, j$.time.temporal.o, Comparable {
    @Override // java.lang.Comparable
    /* renamed from: D */
    default int compareTo(e eVar) {
        int compareTo = l().compareTo(eVar.l());
        if (compareTo != 0) {
            return compareTo;
        }
        int compareTo2 = toLocalTime().compareTo(eVar.toLocalTime());
        if (compareTo2 != 0) {
            return compareTo2;
        }
        return ((a) d()).getId().compareTo(eVar.d().getId());
    }

    @Override // j$.time.temporal.m
    default e a(long j, j$.time.temporal.s sVar) {
        return g.r(d(), super.a(j, sVar));
    }

    @Override // j$.time.temporal.n
    default Object b(j$.time.format.a aVar) {
        if (aVar == j$.time.temporal.r.a || aVar == j$.time.temporal.r.e || aVar == j$.time.temporal.r.d) {
            return null;
        }
        return aVar == j$.time.temporal.r.g ? toLocalTime() : aVar == j$.time.temporal.r.b ? d() : aVar == j$.time.temporal.r.c ? j$.time.temporal.b.NANOS : aVar.a(this);
    }

    @Override // j$.time.temporal.o
    default j$.time.temporal.m c(j$.time.temporal.m mVar) {
        return mVar.h(l().A(), j$.time.temporal.a.EPOCH_DAY).h(toLocalTime().O(), j$.time.temporal.a.NANO_OF_DAY);
    }

    default m d() {
        return l().d();
    }

    b l();

    j o(ZoneOffset zoneOffset);

    default long q(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((l().A() * 86400) + toLocalTime().P()) - zoneOffset.getTotalSeconds();
    }

    LocalTime toLocalTime();
}
