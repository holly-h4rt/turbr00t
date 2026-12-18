package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y extends d {
    public static final LocalDate d = LocalDate.of(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;
    public final transient LocalDate a;
    public final transient z b;
    public final transient int c;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r6.A() >= r0.A()) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r6.r(r0) >= 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x003c, code lost:
    
        throw new java.lang.RuntimeException("JapaneseDate before Meiji 6 is not supported");
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        r0 = j$.time.chrono.z.m(r6);
        r5.b = r0;
        r5.c = (r6.getYear() - r0.b.getYear()) + 1;
        r5.a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y(LocalDate localDate) {
        LocalDate localDate2 = d;
        if (localDate2 != null) {
            localDate.getClass();
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 4, this);
    }

    @Override // j$.time.chrono.b
    public final long A() {
        return this.a.A();
    }

    @Override // j$.time.chrono.b
    public final e B(LocalTime localTime) {
        return new g(this, localTime);
    }

    @Override // j$.time.chrono.b
    public final n C() {
        return this.b;
    }

    @Override // j$.time.chrono.d
    public final b E(long j) {
        return J(this.a.P(j));
    }

    @Override // j$.time.chrono.d
    /* renamed from: G */
    public final b w(j$.time.temporal.o oVar) {
        return (y) super.w(oVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public final y h(long j, j$.time.temporal.q qVar) {
        LocalDate U;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (y) super.h(j, qVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        if (g(aVar) == j) {
            return this;
        }
        int[] iArr = x.a;
        int i2 = iArr[aVar.ordinal()];
        if (i2 == 3 || i2 == 8 || i2 == 9) {
            int a = w.c.t(aVar).a(j, aVar);
            int i3 = iArr[aVar.ordinal()];
            if (i3 == 3) {
                return K(this.b, a);
            }
            if (i3 == 8) {
                return K(z.r(a), this.c);
            }
            if (i3 == 9) {
                U = this.a.U(a);
                return J(U);
            }
        }
        U = this.a.h(j, qVar);
        return J(U);
    }

    public final y J(LocalDate localDate) {
        return !localDate.equals(this.a) ? new y(localDate) : this;
    }

    public final y K(z zVar, int i2) {
        w.c.getClass();
        if (zVar == null) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        int year = (zVar.b.getYear() + i2) - 1;
        if (i2 == 1 || (year >= -999999999 && year <= 999999999 && year >= zVar.b.getYear() && zVar == z.m(LocalDate.of(year, 1, 1)))) {
            return J(this.a.U(year));
        }
        throw new RuntimeException("Invalid yearOfEra value");
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final b a(long j, j$.time.temporal.s sVar) {
        return (y) super.a(j, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return (y) super.a(j, sVar);
    }

    @Override // j$.time.chrono.b
    public final m d() {
        return w.c;
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            return this.a.equals(((y) obj).a);
        }
        return false;
    }

    @Override // j$.time.chrono.b, j$.time.temporal.n
    public final boolean f(j$.time.temporal.q qVar) {
        if (qVar != j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH && qVar != j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR && qVar != j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH && qVar != j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            if (qVar instanceof j$.time.temporal.a) {
                return ((j$.time.temporal.a) qVar).isDateBased();
            }
            if (qVar != null && qVar.r(this)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        int I;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.E(this);
        }
        switch (x.a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 2:
                int i2 = this.c;
                LocalDate localDate = this.a;
                if (i2 != 1) {
                    I = localDate.I();
                    break;
                } else {
                    return (localDate.I() - this.b.b.I()) + 1;
                }
            case 3:
                I = this.c;
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
            case 8:
                I = this.b.a;
                break;
            default:
                return this.a.g(qVar);
        }
        return I;
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        w.c.getClass();
        return this.a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    /* renamed from: i */
    public final j$.time.temporal.m w(LocalDate localDate) {
        return (y) super.w(localDate);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        int K;
        long j;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.t(this);
        }
        if (!f(qVar)) {
            throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i2 = x.a[aVar.ordinal()];
        if (i2 == 1) {
            K = this.a.K();
        } else {
            if (i2 == 2) {
                z p = this.b.p();
                int I = (p == null || p.b.getYear() != this.a.getYear()) ? this.a.J() ? 366 : 365 : p.b.I() - 1;
                if (this.c == 1) {
                    I -= this.b.b.I() - 1;
                }
                j = I;
                return j$.time.temporal.u.e(1L, j);
            }
            if (i2 != 3) {
                return w.c.t(aVar);
            }
            int year = this.b.b.getYear();
            z p2 = this.b.p();
            K = p2 != null ? (p2.b.getYear() - year) + 1 : 999999999 - year;
        }
        j = K;
        return j$.time.temporal.u.e(1L, j);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.m
    public final b k(long j, j$.time.temporal.s sVar) {
        return (y) super.k(j, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m k(long j, j$.time.temporal.s sVar) {
        return (y) super.k(j, sVar);
    }

    @Override // j$.time.chrono.d
    public final b t(long j) {
        return J(this.a.N(j));
    }

    @Override // j$.time.chrono.d
    public final b z(long j) {
        return J(this.a.O(j));
    }
}
