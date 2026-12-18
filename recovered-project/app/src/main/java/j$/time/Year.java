package j$.time;

import j$.time.format.t;
import j$.time.format.u;
import j$.time.temporal.r;
import j$.time.temporal.s;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class Year implements j$.time.temporal.m, j$.time.temporal.o, Comparable<Year>, Serializable {
    public static final /* synthetic */ int b = 0;
    private static final long serialVersionUID = -23038383694477807L;
    public final int a;

    static {
        j$.time.format.n nVar = new j$.time.format.n();
        nVar.h(j$.time.temporal.a.YEAR, 4, 10, u.EXCEEDS_PAD);
        nVar.l(Locale.getDefault(), t.SMART, null);
    }

    public Year(int i2) {
        this.a = i2;
    }

    public static Year of(int i2) {
        j$.time.temporal.a.YEAR.I(i2);
        return new Year(i2);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new m((byte) 11, this);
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
        return aVar == r.b ? j$.time.chrono.t.c : aVar == r.c ? j$.time.temporal.b.YEARS : super.b(aVar);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m c(j$.time.temporal.m mVar) {
        if (!j$.time.chrono.m.m(mVar).equals(j$.time.chrono.t.c)) {
            throw new RuntimeException("Adjustment only supported on ISO date-time");
        }
        return mVar.h(this.a, j$.time.temporal.a.YEAR);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Year year) {
        return this.a - year.a;
    }

    @Override // j$.time.temporal.n
    public final int e(j$.time.temporal.q qVar) {
        return j(qVar).a(g(qVar), qVar);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Year) && this.a == ((Year) obj).a;
        }
        return true;
    }

    @Override // j$.time.temporal.n
    public final boolean f(j$.time.temporal.q qVar) {
        return !(qVar instanceof j$.time.temporal.a) ? qVar == null || !qVar.r(this) : !(qVar == j$.time.temporal.a.YEAR || qVar == j$.time.temporal.a.YEAR_OF_ERA || qVar == j$.time.temporal.a.ERA);
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        int i2;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.E(this);
        }
        int i3 = n.a[((j$.time.temporal.a) qVar).ordinal()];
        if (i3 == 1) {
            i2 = this.a;
            if (i2 < 1) {
                i2 = 1 - i2;
            }
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    return this.a < 1 ? 0 : 1;
                }
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
            }
            i2 = this.a;
        }
        return i2;
    }

    public int getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a;
    }

    @Override // j$.time.temporal.m
    /* renamed from: i */
    public final j$.time.temporal.m w(LocalDate localDate) {
        return (Year) localDate.c(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.u.e(1L, this.a <= 0 ? 1000000000L : 999999999L);
        }
        return super.j(qVar);
    }

    @Override // j$.time.temporal.m
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final Year k(long j, s sVar) {
        long j2;
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (Year) sVar.r(this, j);
        }
        int i2 = n.b[((j$.time.temporal.b) sVar).ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                j2 = 10;
            } else if (i2 == 3) {
                j2 = 100;
            } else {
                if (i2 != 4) {
                    if (i2 == 5) {
                        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                        return h(Math.addExact(g(aVar), j), aVar);
                    }
                    f.c("Unsupported unit: ", sVar);
                    return null;
                }
                j2 = 1000;
            }
            j = Math.multiplyExact(j, j2);
        }
        return t(j);
    }

    public final Year t(long j) {
        if (j == 0) {
            return this;
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        return of(aVar.b.a(this.a + j, aVar));
    }

    public final String toString() {
        return Integer.toString(this.a);
    }

    @Override // j$.time.temporal.m
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final Year h(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (Year) qVar.G(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.I(j);
        int i2 = n.a[aVar.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    return g(j$.time.temporal.a.ERA) != j ? of(1 - this.a) : this;
                }
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
            }
        } else if (this.a < 1) {
            j = 1 - j;
        }
        return of((int) j);
    }
}
