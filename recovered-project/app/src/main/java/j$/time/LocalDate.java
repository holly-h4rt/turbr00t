package j$.time;

import j$.time.chrono.t;
import j$.time.temporal.r;
import j$.time.temporal.s;
import j$.time.temporal.u;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class LocalDate implements j$.time.temporal.m, j$.time.temporal.o, j$.time.chrono.b, Serializable {
    public static final LocalDate d = of(-999999999, 1, 1);
    public static final LocalDate e = of(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;
    public final int a;
    public final short b;
    public final short c;

    static {
        of(1970, 1, 1);
    }

    public LocalDate(int i2, int i3, int i4) {
        this.a = i2;
        this.b = (short) i3;
        this.c = (short) i4;
    }

    public static LocalDate L(long j) {
        long j2;
        j$.time.temporal.a.EPOCH_DAY.I(j);
        long j3 = 719468 + j;
        if (j3 < 0) {
            long j4 = ((j + 719469) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((j5 / 400) + (((j5 / 4) + (j5 * 365)) - (j5 / 100)));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((j5 / 400) + (((j5 / 4) + (365 * j5)) - (j5 / 100)));
        }
        int i2 = (int) j6;
        int i3 = ((i2 * 5) + 2) / 153;
        int i4 = ((i3 + 2) % 12) + 1;
        int i5 = (i2 - (((i3 * 306) + 5) / 10)) + 1;
        long j7 = j5 + j2 + (i3 / 10);
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return new LocalDate(aVar.b.a(j7, aVar), i4, i5);
    }

    public static LocalDate Q(int i2, int i3, int i4) {
        int i5;
        if (i3 != 2) {
            if (i3 == 4 || i3 == 6 || i3 == 9 || i3 == 11) {
                i5 = 30;
            }
            return new LocalDate(i2, i3, i4);
        }
        t.c.getClass();
        i5 = t.t((long) i2) ? 29 : 28;
        i4 = Math.min(i4, i5);
        return new LocalDate(i2, i3, i4);
    }

    public static LocalDate of(int i2, int i3, int i4) {
        j$.time.temporal.a.YEAR.I(i2);
        j$.time.temporal.a.MONTH_OF_YEAR.I(i3);
        j$.time.temporal.a.DAY_OF_MONTH.I(i4);
        return t(i2, i3, i4);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static LocalDate t(int i2, int i3, int i4) {
        int i5 = 28;
        if (i4 > 28) {
            if (i3 != 2) {
                i5 = (i3 == 4 || i3 == 6 || i3 == 9 || i3 == 11) ? 30 : 31;
            } else {
                t.c.getClass();
                if (t.t(i2)) {
                    i5 = 29;
                }
            }
            if (i4 > i5) {
                if (i4 == 29) {
                    f.b("Invalid date 'February 29' as '", i2, "' is not a leap year");
                    return null;
                }
                throw new RuntimeException("Invalid date '" + j.E(i3).name() + " " + i4 + "'");
            }
        }
        return new LocalDate(i2, i3, i4);
    }

    private Object writeReplace() {
        return new m((byte) 3, this);
    }

    public static LocalDate z(j$.time.temporal.n nVar) {
        Objects.requireNonNull(nVar, "temporal");
        LocalDate localDate = (LocalDate) nVar.b(r.f);
        if (localDate != null) {
            return localDate;
        }
        throw new RuntimeException("Unable to obtain LocalDate from TemporalAccessor: " + nVar + " of type " + nVar.getClass().getName());
    }

    @Override // j$.time.chrono.b
    public final long A() {
        long j = this.a;
        long j2 = this.b;
        long j3 = 365 * j;
        long j4 = (((367 * j2) - 362) / 12) + (j >= 0 ? ((j + 399) / 400) + (((3 + j) / 4) - ((99 + j) / 100)) + j3 : j3 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + (this.c - 1);
        if (j2 > 2) {
            j4 = !J() ? j4 - 2 : j4 - 1;
        }
        return j4 - 719528;
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.e B(LocalTime localTime) {
        return LocalDateTime.of(this, localTime);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
    public final int E(j$.time.temporal.q qVar) {
        int i2;
        int i3;
        int i4;
        switch (e.a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.c;
            case 2:
                return I();
            case 3:
                i2 = this.c;
                i4 = (i2 - 1) / 7;
                return 1 + i4;
            case 4:
                int i5 = this.a;
                return i5 >= 1 ? i5 : 1 - i5;
            case 5:
                return G().getValue();
            case 6:
                i3 = this.c;
                i4 = (i3 - 1) % 7;
                return 1 + i4;
            case 7:
                i3 = I();
                i4 = (i3 - 1) % 7;
                return 1 + i4;
            case 8:
                throw new RuntimeException("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                i2 = I();
                i4 = (i2 - 1) / 7;
                return 1 + i4;
            case 10:
                return this.b;
            case 11:
                throw new RuntimeException("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.a;
            case 13:
                return this.a < 1 ? 0 : 1;
            default:
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.b, java.lang.Comparable
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j$.time.chrono.b bVar) {
        return bVar instanceof LocalDate ? r((LocalDate) bVar) : super.compareTo(bVar);
    }

    public final c G() {
        return c.r(((int) Math.floorMod(A() + 3, 7L)) + 1);
    }

    public final int I() {
        return (j.E(this.b).r(J()) + this.c) - 1;
    }

    public final boolean J() {
        t tVar = t.c;
        long j = this.a;
        tVar.getClass();
        return t.t(j);
    }

    public final int K() {
        short s = this.b;
        return s != 2 ? (s == 4 || s == 6 || s == 9 || s == 11) ? 30 : 31 : J() ? 29 : 28;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000f. Please report as an issue. */
    @Override // j$.time.temporal.m
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public final LocalDate k(long j, s sVar) {
        long j2;
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (LocalDate) sVar.r(this, j);
        }
        switch (e.b[((j$.time.temporal.b) sVar).ordinal()]) {
            case 2:
                j = Math.multiplyExact(j, 7L);
            case 1:
                return N(j);
            case 3:
                return O(j);
            case 4:
                return P(j);
            case 5:
                j2 = 10;
                j = Math.multiplyExact(j, j2);
                return P(j);
            case 6:
                j2 = 100;
                j = Math.multiplyExact(j, j2);
                return P(j);
            case 7:
                j2 = 1000;
                j = Math.multiplyExact(j, j2);
                return P(j);
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return h(Math.addExact(g(aVar), j), aVar);
            default:
                f.c("Unsupported unit: ", sVar);
                return null;
        }
    }

    public final LocalDate N(long j) {
        LocalDate localDate;
        if (j == 0) {
            return this;
        }
        long j2 = this.c + j;
        if (j2 > 0) {
            if (j2 <= 28) {
                localDate = new LocalDate(this.a, this.b, (int) j2);
            } else if (j2 <= 59) {
                long K = K();
                if (j2 > K) {
                    short s = this.b;
                    if (s < 12) {
                        return new LocalDate(this.a, s + 1, (int) (j2 - K));
                    }
                    j$.time.temporal.a.YEAR.I(this.a + 1);
                    return new LocalDate(this.a + 1, 1, (int) (j2 - K));
                }
                localDate = new LocalDate(this.a, this.b, (int) j2);
            }
            return localDate;
        }
        return L(Math.addExact(A(), j));
    }

    public final LocalDate O(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.a * 12) + (this.b - 1) + j;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return Q(aVar.b.a(Math.floorDiv(j2, 12L), aVar), ((int) Math.floorMod(j2, 12L)) + 1, this.c);
    }

    public final LocalDate P(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return Q(aVar.b.a(this.a + j, aVar), this.b, this.c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    @Override // j$.time.temporal.m
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final LocalDate h(long j, j$.time.temporal.q qVar) {
        j$.time.temporal.a aVar;
        long value;
        j$.time.temporal.a aVar2;
        long j2;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (LocalDate) qVar.G(this, j);
        }
        j$.time.temporal.a aVar3 = (j$.time.temporal.a) qVar;
        aVar3.I(j);
        switch (e.a[aVar3.ordinal()]) {
            case 1:
                int i2 = (int) j;
                return this.c != i2 ? of(this.a, this.b, i2) : this;
            case 2:
                return T((int) j);
            case 3:
                aVar = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
                j2 = Math.multiplyExact(j - g(aVar), 7L);
                return N(j2);
            case 4:
                if (this.a < 1) {
                    j = 1 - j;
                }
                return U((int) j);
            case 5:
                value = G().getValue();
                j2 = j - value;
                return N(j2);
            case 6:
                aVar2 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                value = g(aVar2);
                j2 = j - value;
                return N(j2);
            case 7:
                aVar2 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
                value = g(aVar2);
                j2 = j - value;
                return N(j2);
            case 8:
                return L(j);
            case 9:
                aVar = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
                j2 = Math.multiplyExact(j - g(aVar), 7L);
                return N(j2);
            case 10:
                int i3 = (int) j;
                if (this.b == i3) {
                    return this;
                }
                j$.time.temporal.a.MONTH_OF_YEAR.I(i3);
                return Q(this.a, i3, this.c);
            case 11:
                return O(j - (((this.a * 12) + this.b) - 1));
            case 12:
                return U((int) j);
            case 13:
                return g(j$.time.temporal.a.ERA) != j ? U(1 - this.a) : this;
            default:
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.temporal.m
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public final LocalDate w(j$.time.temporal.o oVar) {
        return oVar instanceof LocalDate ? (LocalDate) oVar : (LocalDate) oVar.c(this);
    }

    public final LocalDate T(int i2) {
        if (I() == i2) {
            return this;
        }
        int i3 = this.a;
        long j = i3;
        j$.time.temporal.a.YEAR.I(j);
        j$.time.temporal.a.DAY_OF_YEAR.I(i2);
        t.c.getClass();
        boolean t = t.t(j);
        if (i2 == 366 && !t) {
            f.b("Invalid date 'DayOfYear 366' as '", i3, "' is not a leap year");
            return null;
        }
        j E = j.E(((i2 - 1) / 31) + 1);
        if (i2 > (E.t(t) + E.r(t)) - 1) {
            E = j.a[(E.ordinal() + 13) % 12];
        }
        return new LocalDate(i3, E.getValue(), (i2 - E.r(t)) + 1);
    }

    public final LocalDate U(int i2) {
        if (this.a == i2) {
            return this;
        }
        j$.time.temporal.a.YEAR.I(i2);
        return Q(i2, this.b, this.c);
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
        return aVar != r.f ? super.b(aVar) : this;
    }

    @Override // j$.time.chrono.b
    public final j$.time.chrono.m d() {
        return t.c;
    }

    @Override // j$.time.temporal.n
    public final int e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? E(qVar) : super.e(qVar);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof LocalDate) && r((LocalDate) obj) == 0;
        }
        return true;
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.EPOCH_DAY ? A() : qVar == j$.time.temporal.a.PROLEPTIC_MONTH ? ((this.a * 12) + this.b) - 1 : E(qVar) : qVar.E(this);
    }

    public int getDayOfMonth() {
        return this.c;
    }

    public int getMonthValue() {
        return this.b;
    }

    public int getYear() {
        return this.a;
    }

    @Override // j$.time.chrono.b
    public final int hashCode() {
        int i2 = this.a;
        return (i2 & (-2048)) ^ (((i2 << 11) + (this.b << 6)) + this.c);
    }

    @Override // j$.time.temporal.n
    public final u j(j$.time.temporal.q qVar) {
        int K;
        long j;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.t(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        if (!aVar.isDateBased()) {
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        int i2 = e.a[aVar.ordinal()];
        if (i2 == 1) {
            K = K();
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    j = (j.E(this.b) != j.FEBRUARY || J()) ? 5L : 4L;
                } else {
                    if (i2 != 4) {
                        return aVar.b;
                    }
                    j = getYear() <= 0 ? 1000000000L : 999999999L;
                }
                return u.e(1L, j);
            }
            K = J() ? 366 : 365;
        }
        j = K;
        return u.e(1L, j);
    }

    public final int r(LocalDate localDate) {
        int i2 = this.a - localDate.a;
        if (i2 != 0) {
            return i2;
        }
        int i3 = this.b - localDate.b;
        return i3 == 0 ? this.c - localDate.c : i3;
    }

    @Override // j$.time.chrono.b
    public final String toString() {
        int i2;
        int i3 = this.a;
        short s = this.b;
        short s2 = this.c;
        int abs = Math.abs(i3);
        StringBuilder sb = new StringBuilder(10);
        if (abs < 1000) {
            if (i3 < 0) {
                sb.append(i3 - 10000);
                i2 = 1;
            } else {
                sb.append(i3 + 10000);
                i2 = 0;
            }
            sb.deleteCharAt(i2);
        } else {
            if (i3 > 9999) {
                sb.append('+');
            }
            sb.append(i3);
        }
        sb.append(s < 10 ? "-0" : "-");
        sb.append((int) s);
        sb.append(s2 < 10 ? "-0" : "-");
        sb.append((int) s2);
        return sb.toString();
    }
}
