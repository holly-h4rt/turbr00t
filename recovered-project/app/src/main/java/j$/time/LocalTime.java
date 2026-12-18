package j$.time;

import j$.time.temporal.r;
import j$.time.temporal.s;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class LocalTime implements j$.time.temporal.m, j$.time.temporal.o, Comparable<LocalTime>, Serializable {
    public static final LocalTime e;
    public static final LocalTime f;
    public static final LocalTime g;
    public static final LocalTime[] h = new LocalTime[24];
    private static final long serialVersionUID = 6414437269572265201L;
    public final byte a;
    public final byte b;
    public final byte c;
    public final int d;

    static {
        int i2 = 0;
        while (true) {
            LocalTime[] localTimeArr = h;
            if (i2 >= localTimeArr.length) {
                LocalTime localTime = localTimeArr[0];
                g = localTime;
                LocalTime localTime2 = localTimeArr[12];
                e = localTime;
                f = new LocalTime(23, 59, 59, 999999999);
                return;
            }
            localTimeArr[i2] = new LocalTime(i2, 0, 0, 0);
            i2++;
        }
    }

    public LocalTime(int i2, int i3, int i4, int i5) {
        this.a = (byte) i2;
        this.b = (byte) i3;
        this.c = (byte) i4;
        this.d = i5;
    }

    public static LocalTime G(long j) {
        j$.time.temporal.a.NANO_OF_DAY.I(j);
        int i2 = (int) (j / 3600000000000L);
        long j2 = j - (i2 * 3600000000000L);
        int i3 = (int) (j2 / 60000000000L);
        long j3 = j2 - (i3 * 60000000000L);
        int i4 = (int) (j3 / 1000000000);
        return t(i2, i3, i4, (int) (j3 - (i4 * 1000000000)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    public static LocalTime N(DataInput dataInput) {
        int readInt;
        int i2;
        int readByte = dataInput.readByte();
        byte b = 0;
        if (readByte < 0) {
            readByte = ~readByte;
            i2 = 0;
            readInt = 0;
        } else {
            byte readByte2 = dataInput.readByte();
            if (readByte2 < 0) {
                ?? r5 = ~readByte2;
                readInt = 0;
                b = r5;
                i2 = 0;
            } else {
                byte readByte3 = dataInput.readByte();
                if (readByte3 < 0) {
                    i2 = ~readByte3;
                    readInt = 0;
                    b = readByte2;
                } else {
                    readInt = dataInput.readInt();
                    b = readByte2;
                    i2 = readByte3;
                }
            }
        }
        return of(readByte, b, i2, readInt);
    }

    public static LocalTime of(int i2, int i3, int i4, int i5) {
        j$.time.temporal.a.HOUR_OF_DAY.I(i2);
        j$.time.temporal.a.MINUTE_OF_HOUR.I(i3);
        j$.time.temporal.a.SECOND_OF_MINUTE.I(i4);
        j$.time.temporal.a.NANO_OF_SECOND.I(i5);
        return t(i2, i3, i4, i5);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static LocalTime t(int i2, int i3, int i4, int i5) {
        return ((i3 | i4) | i5) == 0 ? h[i2] : new LocalTime(i2, i3, i4, i5);
    }

    private Object writeReplace() {
        return new m((byte) 4, this);
    }

    public static LocalTime z(j$.time.temporal.n nVar) {
        Objects.requireNonNull(nVar, "temporal");
        LocalTime localTime = (LocalTime) nVar.b(r.g);
        if (localTime != null) {
            return localTime;
        }
        throw new RuntimeException("Unable to obtain LocalTime from TemporalAccessor: " + nVar + " of type " + nVar.getClass().getName());
    }

    public final int E(j$.time.temporal.q qVar) {
        switch (h.a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.d;
            case 2:
                throw new RuntimeException("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.d / 1000;
            case 4:
                throw new RuntimeException("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.d / 1000000;
            case 6:
                return (int) (O() / 1000000);
            case 7:
                return this.c;
            case 8:
                return P();
            case 9:
                return this.b;
            case 10:
                return (this.a * 60) + this.b;
            case 11:
                return this.a % 12;
            case 12:
                int i2 = this.a % 12;
                if (i2 % 12 != 0) {
                    return i2;
                }
                return 12;
            case 13:
                return this.a;
            case 14:
                byte b = this.a;
                if (b == 0) {
                    return 24;
                }
                return b;
            case 15:
                return this.a / 12;
            default:
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000f. Please report as an issue. */
    @Override // j$.time.temporal.m
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public final LocalTime k(long j, s sVar) {
        long j2;
        long j3;
        if (!(sVar instanceof j$.time.temporal.b)) {
            return (LocalTime) sVar.r(this, j);
        }
        switch (h.b[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                return L(j);
            case 2:
                j2 = j % 86400000000L;
                j3 = 1000;
                j = j2 * j3;
                return L(j);
            case 3:
                j2 = j % 86400000;
                j3 = 1000000;
                j = j2 * j3;
                return L(j);
            case 4:
                return M(j);
            case 5:
                return K(j);
            case 7:
                j = (j % 2) * 12;
            case 6:
                return J(j);
            default:
                f.c("Unsupported unit: ", sVar);
                return null;
        }
    }

    public final LocalTime J(long j) {
        return j != 0 ? t(((((int) (j % 24)) + this.a) + 24) % 24, this.b, this.c, this.d) : this;
    }

    public final LocalTime K(long j) {
        if (j == 0) {
            return this;
        }
        int i2 = (this.a * 60) + this.b;
        int i3 = ((((int) (j % 1440)) + i2) + 1440) % 1440;
        return i2 != i3 ? t(i3 / 60, i3 % 60, this.c, this.d) : this;
    }

    public final LocalTime L(long j) {
        if (j == 0) {
            return this;
        }
        long O = O();
        long j2 = (((j % 86400000000000L) + O) + 86400000000000L) % 86400000000000L;
        return O != j2 ? t((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / 1000000000) % 60), (int) (j2 % 1000000000)) : this;
    }

    public final LocalTime M(long j) {
        if (j == 0) {
            return this;
        }
        int i2 = (this.b * 60) + (this.a * 3600) + this.c;
        int i3 = ((((int) (j % 86400)) + i2) + 86400) % 86400;
        return i2 != i3 ? t(i3 / 3600, (i3 / 60) % 60, i3 % 60, this.d) : this;
    }

    public final long O() {
        return (this.c * 1000000000) + (this.b * 60000000000L) + (this.a * 3600000000000L) + this.d;
    }

    public final int P() {
        return (this.b * 60) + (this.a * 3600) + this.c;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0016. Please report as an issue. */
    @Override // j$.time.temporal.m
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final LocalTime h(long j, j$.time.temporal.q qVar) {
        int i2;
        long j2;
        long j3;
        int i3;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (LocalTime) qVar.G(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.I(j);
        switch (h.a[aVar.ordinal()]) {
            case 1:
                i2 = (int) j;
                return R(i2);
            case 2:
                return G(j);
            case 3:
                i2 = ((int) j) * 1000;
                return R(i2);
            case 4:
                j2 = 1000;
                j *= j2;
                return G(j);
            case 5:
                i2 = ((int) j) * 1000000;
                return R(i2);
            case 6:
                j2 = 1000000;
                j *= j2;
                return G(j);
            case 7:
                int i4 = (int) j;
                if (this.c == i4) {
                    return this;
                }
                j$.time.temporal.a.SECOND_OF_MINUTE.I(i4);
                return t(this.a, this.b, i4, this.d);
            case 8:
                return M(j - P());
            case 9:
                int i5 = (int) j;
                if (this.b == i5) {
                    return this;
                }
                j$.time.temporal.a.MINUTE_OF_HOUR.I(i5);
                return t(this.a, i5, this.c, this.d);
            case 10:
                return K(j - ((this.a * 60) + this.b));
            case 12:
                if (j == 12) {
                    j = 0;
                }
            case 11:
                j3 = j - (this.a % 12);
                return J(j3);
            case 13:
                i3 = (int) j;
                if (this.a == i3) {
                    return this;
                }
                j$.time.temporal.a.HOUR_OF_DAY.I(i3);
                return t(i3, this.b, this.c, this.d);
            case 14:
                if (j == 24) {
                    j = 0;
                }
                i3 = (int) j;
                if (this.a == i3) {
                    return this;
                }
                j$.time.temporal.a.HOUR_OF_DAY.I(i3);
                return t(i3, this.b, this.c, this.d);
            case 15:
                j3 = (j - (this.a / 12)) * 12;
                return J(j3);
            default:
                throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
    }

    public final LocalTime R(int i2) {
        if (this.d == i2) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.I(i2);
        return t(this.a, this.b, this.c, i2);
    }

    public final void S(DataOutput dataOutput) {
        byte b;
        int i2;
        if (this.d != 0) {
            dataOutput.writeByte(this.a);
            dataOutput.writeByte(this.b);
            dataOutput.writeByte(this.c);
            dataOutput.writeInt(this.d);
            return;
        }
        if (this.c == 0) {
            byte b2 = this.b;
            byte b3 = this.a;
            if (b2 == 0) {
                i2 = ~b3;
                dataOutput.writeByte(i2);
            } else {
                dataOutput.writeByte(b3);
                b = this.b;
            }
        } else {
            dataOutput.writeByte(this.a);
            dataOutput.writeByte(this.b);
            b = this.c;
        }
        i2 = ~b;
        dataOutput.writeByte(i2);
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
        if (aVar != r.b && aVar != r.a && aVar != r.e && aVar != r.d) {
            if (aVar == r.g) {
                return this;
            }
            if (aVar != r.f) {
                return aVar == r.c ? j$.time.temporal.b.NANOS : aVar.a(this);
            }
        }
        return null;
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m c(j$.time.temporal.m mVar) {
        return mVar.h(O(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // j$.time.temporal.n
    public final int e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? E(qVar) : super.e(qVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.a == localTime.a && this.b == localTime.b && this.c == localTime.c && this.d == localTime.d) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.n
    public final boolean f(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).J() : qVar != null && qVar.r(this);
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.NANO_OF_DAY ? O() : qVar == j$.time.temporal.a.MICRO_OF_DAY ? O() / 1000 : E(qVar) : qVar.E(this);
    }

    public int getHour() {
        return this.a;
    }

    public int getMinute() {
        return this.b;
    }

    public int getNano() {
        return this.d;
    }

    public int getSecond() {
        return this.c;
    }

    public final int hashCode() {
        long O = O();
        return (int) (O ^ (O >>> 32));
    }

    @Override // j$.time.temporal.m
    /* renamed from: i */
    public final j$.time.temporal.m w(LocalDate localDate) {
        return (LocalTime) localDate.c(this);
    }

    @Override // java.lang.Comparable
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final int compareTo(LocalTime localTime) {
        int compare = Integer.compare(this.a, localTime.a);
        if (compare != 0) {
            return compare;
        }
        int compare2 = Integer.compare(this.b, localTime.b);
        if (compare2 != 0) {
            return compare2;
        }
        int compare3 = Integer.compare(this.c, localTime.c);
        return compare3 == 0 ? Integer.compare(this.d, localTime.d) : compare3;
    }

    public final String toString() {
        int i2;
        StringBuilder sb = new StringBuilder(18);
        byte b = this.a;
        byte b2 = this.b;
        byte b3 = this.c;
        int i3 = this.d;
        sb.append(b < 10 ? "0" : "");
        sb.append((int) b);
        sb.append(b2 < 10 ? ":0" : ":");
        sb.append((int) b2);
        if (b3 > 0 || i3 > 0) {
            sb.append(b3 < 10 ? ":0" : ":");
            sb.append((int) b3);
            if (i3 > 0) {
                sb.append('.');
                int i4 = 1000000;
                if (i3 % 1000000 == 0) {
                    i2 = (i3 / 1000000) + 1000;
                } else {
                    if (i3 % 1000 == 0) {
                        i3 /= 1000;
                    } else {
                        i4 = 1000000000;
                    }
                    i2 = i3 + i4;
                }
                sb.append(Integer.toString(i2).substring(1));
            }
        }
        return sb.toString();
    }
}
