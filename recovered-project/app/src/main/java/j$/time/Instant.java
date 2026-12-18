package j$.time;

import com.google.firebase.installations.Utils;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.r;
import j$.time.temporal.s;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class Instant implements j$.time.temporal.m, j$.time.temporal.o, Comparable<Instant>, Serializable {
    public static final Instant c = new Instant(0, 0);
    private static final long serialVersionUID = -665713676816604388L;
    public final long a;
    public final int b;

    static {
        ofEpochSecond(-31557014167219200L, 0L);
        ofEpochSecond(31556889864403199L, 999999999L);
    }

    public Instant(long j, int i2) {
        this.a = j;
        this.b = i2;
    }

    public static Instant ofEpochSecond(long j, long j2) {
        return r(Math.addExact(j, Math.floorDiv(j2, 1000000000L)), (int) Math.floorMod(j2, 1000000000L));
    }

    public static Instant r(long j, int i2) {
        if ((i2 | j) == 0) {
            return c;
        }
        if (j < -31557014167219200L || j > 31556889864403199L) {
            throw new RuntimeException("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j, i2);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new m((byte) 2, this);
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

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.r(this, zoneOffset);
    }

    @Override // j$.time.temporal.n
    public final Object b(j$.time.format.a aVar) {
        if (aVar == r.c) {
            return j$.time.temporal.b.NANOS;
        }
        if (aVar == r.b || aVar == r.a || aVar == r.e || aVar == r.d || aVar == r.f || aVar == r.g) {
            return null;
        }
        return aVar.a(this);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m c(j$.time.temporal.m mVar) {
        return mVar.h(this.a, j$.time.temporal.a.INSTANT_SECONDS).h(this.b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int compare = Long.compare(this.a, instant2.a);
        return compare == 0 ? this.b - instant2.b : compare;
    }

    @Override // j$.time.temporal.n
    public final int e(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return super.j(qVar).a(qVar.E(this), qVar);
        }
        int i2 = d.a[((j$.time.temporal.a) qVar).ordinal()];
        if (i2 == 1) {
            return this.b;
        }
        if (i2 == 2) {
            return this.b / 1000;
        }
        if (i2 == 3) {
            return this.b / 1000000;
        }
        if (i2 == 4) {
            j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
            aVar.b.a(this.a, aVar);
        }
        throw new RuntimeException(b.a("Unsupported field: ", qVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.a == instant.a && this.b == instant.b) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.n
    public final boolean f(j$.time.temporal.q qVar) {
        return !(qVar instanceof j$.time.temporal.a) ? qVar == null || !qVar.r(this) : !(qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.NANO_OF_SECOND || qVar == j$.time.temporal.a.MICRO_OF_SECOND || qVar == j$.time.temporal.a.MILLI_OF_SECOND);
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        int i2;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.E(this);
        }
        int i3 = d.a[((j$.time.temporal.a) qVar).ordinal()];
        if (i3 == 1) {
            i2 = this.b;
        } else if (i3 == 2) {
            i2 = this.b / 1000;
        } else {
            if (i3 != 3) {
                if (i3 == 4) {
                    return this.a;
                }
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
            }
            i2 = this.b / 1000000;
        }
        return i2;
    }

    public long getEpochSecond() {
        return this.a;
    }

    public int getNano() {
        return this.b;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m h(long j, j$.time.temporal.q qVar) {
        int i2;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (Instant) qVar.G(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.I(j);
        int i3 = d.a[aVar.ordinal()];
        if (i3 == 1) {
            return j != ((long) this.b) ? r(this.a, (int) j) : this;
        }
        if (i3 == 2) {
            i2 = ((int) j) * 1000;
            if (i2 == this.b) {
                return this;
            }
        } else {
            if (i3 != 3) {
                if (i3 == 4) {
                    return j != this.a ? r(j, this.b) : this;
                }
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
            }
            i2 = ((int) j) * 1000000;
            if (i2 == this.b) {
                return this;
            }
        }
        return r(this.a, i2);
    }

    public final int hashCode() {
        long j = this.a;
        return (this.b * 51) + ((int) (j ^ (j >>> 32)));
    }

    @Override // j$.time.temporal.m
    /* renamed from: i */
    public final j$.time.temporal.m w(LocalDate localDate) {
        return (Instant) localDate.c(this);
    }

    public final Instant t(long j, long j2) {
        if ((j | j2) == 0) {
            return this;
        }
        return ofEpochSecond(Math.addExact(Math.addExact(this.a, j), j2 / 1000000000), this.b + (j2 % 1000000000));
    }

    public final String toString() {
        return DateTimeFormatter.e.a(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0016. Please report as an issue. */
    @Override // j$.time.temporal.m
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final Instant k(long j, s sVar) {
        long j2;
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (Instant) sVar.r(this, j);
        }
        long j3 = 0;
        switch (d.b[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return t(j3, j);
            case 2:
                j3 = j / 1000000;
                j = (j % 1000000) * 1000;
                return t(j3, j);
            case 3:
                j3 = j / 1000;
                j = (j % 1000) * 1000000;
                return t(j3, j);
            case 4:
                return t(j, 0L);
            case 5:
                j2 = 60;
                j = Math.multiplyExact(j, j2);
                return t(j, 0L);
            case 6:
                j2 = Utils.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS;
                j = Math.multiplyExact(j, j2);
                return t(j, 0L);
            case 7:
                j2 = 43200;
                j = Math.multiplyExact(j, j2);
                return t(j, 0L);
            case 8:
                j2 = 86400;
                j = Math.multiplyExact(j, j2);
                return t(j, 0L);
            default:
                f.c("Unsupported unit: ", sVar);
                return null;
        }
    }
}
