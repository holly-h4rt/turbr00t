package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r extends d {
    private static final long serialVersionUID = -5207853542612002020L;
    public final transient p a;
    public final transient int b;
    public final transient int c;
    public final transient int d;

    public r(p pVar, int i2, int i3, int i4) {
        pVar.E(i2, i3, i4);
        this.a = pVar;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public r(p pVar, long j) {
        int i2 = (int) j;
        pVar.t();
        if (i2 < pVar.e || i2 >= pVar.f) {
            throw new RuntimeException("Hijrah date out of range");
        }
        int binarySearch = Arrays.binarySearch(pVar.d, i2);
        binarySearch = binarySearch < 0 ? (-binarySearch) - 2 : binarySearch;
        int i3 = pVar.g + binarySearch;
        int[] iArr = {i3 / 12, (i3 % 12) + 1, (i2 - pVar.d[binarySearch]) + 1};
        this.a = pVar;
        this.b = iArr[0];
        this.c = iArr[1];
        this.d = iArr[2];
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 6, this);
    }

    @Override // j$.time.chrono.b
    public final long A() {
        return this.a.E(this.b, this.c, this.d);
    }

    @Override // j$.time.chrono.b
    public final e B(LocalTime localTime) {
        return new g(this, localTime);
    }

    @Override // j$.time.chrono.b
    public final n C() {
        return s.AH;
    }

    @Override // j$.time.chrono.d
    public final b E(long j) {
        return j != 0 ? L(Math.addExact(this.b, (int) j), this.c, this.d) : this;
    }

    @Override // j$.time.chrono.d
    /* renamed from: G */
    public final b w(j$.time.temporal.o oVar) {
        return (r) super.w(oVar);
    }

    public final int I() {
        return this.a.K(this.b, this.c - 1) + this.d;
    }

    @Override // j$.time.chrono.d
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final r t(long j) {
        return new r(this.a, A() + j);
    }

    @Override // j$.time.chrono.d
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public final r z(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.b * 12) + (this.c - 1) + j;
        p pVar = this.a;
        long floorDiv = Math.floorDiv(j2, 12L);
        int i2 = pVar.g;
        if (floorDiv >= i2 / 12 && floorDiv <= (((pVar.d.length - 1) + i2) / 12) - 1) {
            return L((int) floorDiv, ((int) Math.floorMod(j2, 12L)) + 1, this.d);
        }
        throw new RuntimeException("Invalid Hijrah year: " + floorDiv);
    }

    public final r L(int i2, int i3, int i4) {
        int G = this.a.G(i2, i3);
        if (i4 > G) {
            i4 = G;
        }
        return new r(this.a, i2, i3, i4);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001c. Please report as an issue. */
    @Override // j$.time.chrono.d, j$.time.temporal.m
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public final r h(long j, j$.time.temporal.q qVar) {
        long min;
        j$.time.temporal.a aVar;
        long floorMod;
        j$.time.temporal.a aVar2;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (r) super.h(j, qVar);
        }
        j$.time.temporal.a aVar3 = (j$.time.temporal.a) qVar;
        this.a.J(aVar3).b(j, aVar3);
        int i2 = (int) j;
        switch (q.a[aVar3.ordinal()]) {
            case 1:
                return L(this.b, this.c, i2);
            case 2:
                min = Math.min(i2, this.a.K(this.b, 12)) - I();
                return t(min);
            case 3:
                aVar = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
                min = (j - g(aVar)) * 7;
                return t(min);
            case 4:
                floorMod = ((int) Math.floorMod(A() + 3, 7L)) + 1;
                min = j - floorMod;
                return t(min);
            case 5:
                aVar2 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                floorMod = g(aVar2);
                min = j - floorMod;
                return t(min);
            case 6:
                aVar2 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
                floorMod = g(aVar2);
                min = j - floorMod;
                return t(min);
            case 7:
                return new r(this.a, j);
            case 8:
                aVar = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
                min = (j - g(aVar)) * 7;
                return t(min);
            case 9:
                return L(this.b, i2, this.d);
            case 10:
                return z(j - (((this.b * 12) + this.c) - 1));
            case 11:
                if (this.b < 1) {
                    i2 = 1 - i2;
                }
            case 12:
                return L(i2, this.c, this.d);
            case 13:
                return L(1 - this.b, this.c, this.d);
            default:
                throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final b a(long j, j$.time.temporal.s sVar) {
        return (r) super.a(j, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return (r) super.a(j, sVar);
    }

    @Override // j$.time.chrono.b
    public final m d() {
        return this.a;
    }

    @Override // j$.time.chrono.d
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.b == rVar.b && this.c == rVar.c && this.d == rVar.d && this.a.equals(rVar.a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0010. Please report as an issue. */
    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        int i2;
        int i3;
        int floorMod;
        int i4;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.E(this);
        }
        switch (q.a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                i2 = this.d;
                return i2;
            case 2:
                i2 = I();
                return i2;
            case 3:
                i3 = this.d;
                floorMod = (i3 - 1) / 7;
                i2 = floorMod + 1;
                return i2;
            case 4:
                floorMod = (int) Math.floorMod(A() + 3, 7L);
                i2 = floorMod + 1;
                return i2;
            case 5:
                i4 = this.d;
                floorMod = (i4 - 1) % 7;
                i2 = floorMod + 1;
                return i2;
            case 6:
                i4 = I();
                floorMod = (i4 - 1) % 7;
                i2 = floorMod + 1;
                return i2;
            case 7:
                return A();
            case 8:
                i3 = I();
                floorMod = (i3 - 1) / 7;
                i2 = floorMod + 1;
                return i2;
            case 9:
                i2 = this.c;
                return i2;
            case 10:
                return ((this.b * 12) + this.c) - 1;
            case 11:
            case 12:
                i2 = this.b;
                return i2;
            case 13:
                return this.b <= 1 ? 0 : 1;
            default:
                throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b
    public final int hashCode() {
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        this.a.getClass();
        return ((i2 & (-2048)) ^ 2100100019) ^ (((i2 << 11) + (i3 << 6)) + i4);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    /* renamed from: i */
    public final j$.time.temporal.m w(LocalDate localDate) {
        return (r) super.w(localDate);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        int G;
        long j;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.t(this);
        }
        if (!f(qVar)) {
            throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i2 = q.a[aVar.ordinal()];
        if (i2 == 1) {
            G = this.a.G(this.b, this.c);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    return this.a.J(aVar);
                }
                j = 5;
                return j$.time.temporal.u.e(1L, j);
            }
            G = this.a.K(this.b, 12);
        }
        j = G;
        return j$.time.temporal.u.e(1L, j);
    }

    @Override // j$.time.chrono.d, j$.time.chrono.b, j$.time.temporal.m
    public final b k(long j, j$.time.temporal.s sVar) {
        return (r) super.k(j, sVar);
    }

    @Override // j$.time.chrono.d, j$.time.temporal.m
    public final j$.time.temporal.m k(long j, j$.time.temporal.s sVar) {
        return (r) super.k(j, sVar);
    }
}
