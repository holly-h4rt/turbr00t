package j$.time;

import j$.time.format.DateTimeFormatter;
import j$.time.temporal.r;
import j$.time.temporal.s;
import j$.time.temporal.u;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class LocalDateTime implements j$.time.temporal.m, j$.time.temporal.o, j$.time.chrono.e, Serializable {
    public static final LocalDateTime c = of(LocalDate.d, LocalTime.e);
    public static final LocalDateTime d = of(LocalDate.e, LocalTime.f);
    private static final long serialVersionUID = 6207766400415563566L;
    public final LocalDate a;
    public final LocalTime b;

    public LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.a = localDate;
        this.b = localTime;
    }

    public static LocalDateTime E(long j, int i2, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j2 = i2;
        j$.time.temporal.a.NANO_OF_SECOND.I(j2);
        return new LocalDateTime(LocalDate.L(Math.floorDiv(j + zoneOffset.getTotalSeconds(), 86400L)), LocalTime.G((((int) Math.floorMod(r5, 86400L)) * 1000000000) + j2));
    }

    public static LocalDateTime of(LocalDate localDate, LocalTime localTime) {
        Objects.requireNonNull(localDate, "date");
        Objects.requireNonNull(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static LocalDateTime t(j$.time.temporal.n nVar) {
        if (nVar instanceof LocalDateTime) {
            return (LocalDateTime) nVar;
        }
        if (nVar instanceof ZonedDateTime) {
            return ((ZonedDateTime) nVar).s();
        }
        if (nVar instanceof OffsetDateTime) {
            return ((OffsetDateTime) nVar).toLocalDateTime();
        }
        try {
            return new LocalDateTime(LocalDate.z(nVar), LocalTime.z(nVar));
        } catch (a e) {
            throw new RuntimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + nVar + " of type " + nVar.getClass().getName(), e);
        }
    }

    private Object writeReplace() {
        return new m((byte) 5, this);
    }

    @Override // j$.time.chrono.e, java.lang.Comparable
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j$.time.chrono.e eVar) {
        return eVar instanceof LocalDateTime ? r((LocalDateTime) eVar) : super.compareTo(eVar);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0011. Please report as an issue. */
    @Override // j$.time.temporal.m
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime k(long j, s sVar) {
        LocalDateTime localDateTime;
        long j2;
        long j3;
        LocalDate localDate;
        long j4;
        long j5;
        long j6;
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (LocalDateTime) sVar.r(this, j);
        }
        switch (g.a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                localDateTime = this;
                j2 = j;
                j3 = 0;
                localDate = this.a;
                j4 = 0;
                return localDateTime.J(localDate, j4, j3, 0L, j2);
            case 2:
                this = L(this.a.N(j / 86400000000L), this.b);
                j5 = j % 86400000000L;
                j6 = 1000;
                j = j5 * j6;
                localDateTime = this;
                j2 = j;
                j3 = 0;
                localDate = this.a;
                j4 = 0;
                return localDateTime.J(localDate, j4, j3, 0L, j2);
            case 3:
                this = L(this.a.N(j / 86400000), this.b);
                j5 = j % 86400000;
                j6 = 1000000;
                j = j5 * j6;
                localDateTime = this;
                j2 = j;
                j3 = 0;
                localDate = this.a;
                j4 = 0;
                return localDateTime.J(localDate, j4, j3, 0L, j2);
            case 4:
                return I(j);
            case 5:
                localDateTime = this;
                j3 = j;
                j2 = 0;
                localDate = this.a;
                j4 = 0;
                return localDateTime.J(localDate, j4, j3, 0L, j2);
            case 6:
                localDateTime = this;
                j3 = 0;
                j2 = 0;
                j4 = j;
                localDate = this.a;
                return localDateTime.J(localDate, j4, j3, 0L, j2);
            case 7:
                LocalDateTime L = L(this.a.N(j / 256), this.b);
                return L.J(L.a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return L(this.a.k(j, sVar), this.b);
        }
    }

    public final LocalDateTime I(long j) {
        return J(this.a, 0L, 0L, j, 0L);
    }

    public final LocalDateTime J(LocalDate localDate, long j, long j2, long j3, long j4) {
        long j5 = j | j2 | j3 | j4;
        LocalTime localTime = this.b;
        if (j5 == 0) {
            return L(localDate, localTime);
        }
        long j6 = j / 24;
        long O = localTime.O();
        long j7 = ((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * 1000000000) + (j4 % 86400000000000L) + O;
        long floorDiv = Math.floorDiv(j7, 86400000000000L) + j6 + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L);
        long floorMod = Math.floorMod(j7, 86400000000000L);
        return L(localDate.N(floorDiv), floorMod == O ? this.b : LocalTime.G(floorMod));
    }

    @Override // j$.time.temporal.m
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime h(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (LocalDateTime) qVar.G(this, j);
        }
        boolean J = ((j$.time.temporal.a) qVar).J();
        LocalDate localDate = this.a;
        return J ? L(localDate, this.b.h(j, qVar)) : L(localDate.h(j, qVar), this.b);
    }

    public final LocalDateTime L(LocalDate localDate, LocalTime localTime) {
        return (this.a == localDate && this.b == localTime) ? this : new LocalDateTime(localDate, localTime);
    }

    @Override // j$.time.temporal.m
    public final j$.time.chrono.e a(long j, s sVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = k(Long.MAX_VALUE, sVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.k(j2, sVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m a(long j, s sVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = k(Long.MAX_VALUE, sVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.k(j2, sVar);
    }

    @Override // j$.time.temporal.n
    public final Object b(j$.time.format.a aVar) {
        return aVar == r.f ? this.a : super.b(aVar);
    }

    @Override // j$.time.temporal.n
    public final int e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).J() ? this.b.e(qVar) : this.a.e(qVar) : super.e(qVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.a.equals(localDateTime.a) && this.b.equals(localDateTime.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[RETURN, SYNTHETIC] */
    @Override // j$.time.temporal.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            return aVar.isDateBased() || aVar.J();
        }
        if (qVar == null || !qVar.r(this)) {
        }
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.a(this);
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).J() ? this.b.g(qVar) : this.a.g(qVar) : qVar.E(this);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ this.a.hashCode();
    }

    @Override // j$.time.temporal.m
    /* renamed from: i */
    public final j$.time.temporal.m w(LocalDate localDate) {
        return L(localDate, this.b);
    }

    @Override // j$.time.temporal.n
    public final u j(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).J() ? this.b.j(qVar) : this.a.j(qVar) : qVar.t(this);
    }

    @Override // j$.time.chrono.e
    public final j$.time.chrono.j o(ZoneOffset zoneOffset) {
        return ZonedDateTime.t(this, null, zoneOffset);
    }

    public final int r(LocalDateTime localDateTime) {
        int r = this.a.r(localDateTime.l());
        return r == 0 ? this.b.compareTo(localDateTime.toLocalTime()) : r;
    }

    @Override // j$.time.chrono.e
    /* renamed from: toLocalDate, reason: merged with bridge method [inline-methods] */
    public LocalDate l() {
        return this.a;
    }

    @Override // j$.time.chrono.e
    public LocalTime toLocalTime() {
        return this.b;
    }

    public final String toString() {
        return this.a.toString() + "T" + this.b.toString();
    }

    public final boolean z(j$.time.chrono.e eVar) {
        if (!(eVar instanceof LocalDateTime)) {
            long A = ((LocalDate) l()).A();
            long A2 = eVar.l().A();
            if (A >= A2 && (A != A2 || toLocalTime().O() >= eVar.toLocalTime().O())) {
                return false;
            }
        } else if (r((LocalDateTime) eVar) >= 0) {
            return false;
        }
        return true;
    }
}
