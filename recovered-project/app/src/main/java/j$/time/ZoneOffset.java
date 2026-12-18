package j$.time;

import j$.time.temporal.r;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ZoneOffset extends ZoneId implements j$.time.temporal.n, j$.time.temporal.o, Comparable<ZoneOffset>, Serializable {
    private static final long serialVersionUID = 2357656521762053153L;
    public final int a;
    public final transient String b;
    public static final ConcurrentMap c = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ConcurrentMap d = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = ofTotalSeconds(0);
    public static final ZoneOffset e = ofTotalSeconds(-64800);
    public static final ZoneOffset f = ofTotalSeconds(64800);

    public ZoneOffset(int i2) {
        String sb;
        this.a = i2;
        if (i2 == 0) {
            sb = "Z";
        } else {
            int abs = Math.abs(i2);
            int i3 = abs / 3600;
            int i4 = (abs / 60) % 60;
            StringBuilder sb2 = new StringBuilder(i2 < 0 ? "-" : "+");
            sb2.append(i3 < 10 ? "0" : "");
            sb2.append(i3);
            sb2.append(i4 < 10 ? ":0" : ":");
            sb2.append(i4);
            int i5 = abs % 60;
            if (i5 != 0) {
                sb2.append(i5 < 10 ? ":0" : ":");
                sb2.append(i5);
            }
            sb = sb2.toString();
        }
        this.b = sb;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0090 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ZoneOffset I(String str) {
        int K;
        int i2;
        int i3;
        char charAt;
        Objects.requireNonNull(str, "offsetId");
        ZoneOffset zoneOffset = (ZoneOffset) ((ConcurrentHashMap) d).get(str);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        int length = str.length();
        if (length == 2) {
            str = str.charAt(0) + "0" + str.charAt(1);
        } else if (length != 3) {
            if (length == 5) {
                K = K(str, 1, false);
                i2 = K(str, 3, false);
            } else {
                if (length != 6) {
                    if (length == 7) {
                        K = K(str, 1, false);
                        i2 = K(str, 3, false);
                        i3 = K(str, 5, false);
                    } else {
                        if (length != 9) {
                            throw new RuntimeException("Invalid ID for ZoneOffset, invalid format: ".concat(str));
                        }
                        K = K(str, 1, false);
                        i2 = K(str, 4, true);
                        i3 = K(str, 7, true);
                    }
                    charAt = str.charAt(0);
                    if (charAt != '+' || charAt == '-') {
                        return charAt == '-' ? J(-K, -i2, -i3) : J(K, i2, i3);
                    }
                    throw new RuntimeException("Invalid ID for ZoneOffset, plus/minus not found when expected: ".concat(str));
                }
                K = K(str, 1, false);
                i2 = K(str, 4, true);
            }
            i3 = 0;
            charAt = str.charAt(0);
            if (charAt != '+') {
            }
            if (charAt == '-') {
            }
        }
        K = K(str, 1, false);
        i2 = 0;
        i3 = 0;
        charAt = str.charAt(0);
        if (charAt != '+') {
        }
        if (charAt == '-') {
        }
    }

    public static ZoneOffset J(int i2, int i3, int i4) {
        if (i2 < -18 || i2 > 18) {
            f.b("Zone offset hours not in valid range: value ", i2, " is not in the range -18 to 18");
            return null;
        }
        if (i2 > 0) {
            if (i3 < 0 || i4 < 0) {
                throw new RuntimeException("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i2 < 0) {
            if (i3 > 0 || i4 > 0) {
                throw new RuntimeException("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i3 > 0 && i4 < 0) || (i3 < 0 && i4 > 0)) {
            throw new RuntimeException("Zone offset minutes and seconds must have the same sign");
        }
        if (i3 < -59 || i3 > 59) {
            f.b("Zone offset minutes not in valid range: value ", i3, " is not in the range -59 to 59");
            return null;
        }
        if (i4 < -59 || i4 > 59) {
            f.b("Zone offset seconds not in valid range: value ", i4, " is not in the range -59 to 59");
            return null;
        }
        if (Math.abs(i2) == 18 && (i3 | i4) != 0) {
            throw new RuntimeException("Zone offset not in valid range: -18:00 to +18:00");
        }
        return ofTotalSeconds((i3 * 60) + (i2 * 3600) + i4);
    }

    public static int K(CharSequence charSequence, int i2, boolean z) {
        if (z) {
            String str = (String) charSequence;
            if (str.charAt(i2 - 1) != ':') {
                throw new RuntimeException("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) str));
            }
        }
        String str2 = (String) charSequence;
        char charAt = str2.charAt(i2);
        char charAt2 = str2.charAt(i2 + 1);
        if (charAt >= '0' && charAt <= '9' && charAt2 >= '0' && charAt2 <= '9') {
            return (charAt2 - '0') + ((charAt - '0') * 10);
        }
        throw new RuntimeException("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) str2));
    }

    public static ZoneOffset L(DataInput dataInput) {
        byte readByte = dataInput.readByte();
        return readByte == Byte.MAX_VALUE ? ofTotalSeconds(dataInput.readInt()) : ofTotalSeconds(readByte * 900);
    }

    public static ZoneOffset ofTotalSeconds(int i2) {
        if (i2 < -64800 || i2 > 64800) {
            throw new RuntimeException("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (i2 % 900 != 0) {
            return new ZoneOffset(i2);
        }
        Integer valueOf = Integer.valueOf(i2);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c;
        ZoneOffset zoneOffset = (ZoneOffset) concurrentHashMap.get(valueOf);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        concurrentHashMap.putIfAbsent(valueOf, new ZoneOffset(i2));
        ZoneOffset zoneOffset2 = (ZoneOffset) concurrentHashMap.get(valueOf);
        ((ConcurrentHashMap) d).putIfAbsent(zoneOffset2.b, zoneOffset2);
        return zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new m((byte) 8, this);
    }

    @Override // j$.time.ZoneId
    public final void G(DataOutput dataOutput) {
        dataOutput.writeByte(8);
        M(dataOutput);
    }

    public final void M(DataOutput dataOutput) {
        int i2 = this.a;
        int i3 = i2 % 900 == 0 ? i2 / 900 : 127;
        dataOutput.writeByte(i3);
        if (i3 == 127) {
            dataOutput.writeInt(i2);
        }
    }

    @Override // j$.time.temporal.n
    public final Object b(j$.time.format.a aVar) {
        return (aVar == r.d || aVar == r.e) ? this : super.b(aVar);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m c(j$.time.temporal.m mVar) {
        return mVar.h(this.a, j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // java.lang.Comparable
    public final int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.a - this.a;
    }

    @Override // j$.time.temporal.n
    public final int e(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.a;
        }
        if (qVar == null) {
            return super.j(qVar).a(g(qVar), qVar);
        }
        throw new RuntimeException(b.a("Unsupported field: ", qVar));
    }

    @Override // j$.time.ZoneId
    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ZoneOffset) && this.a == ((ZoneOffset) obj).a;
        }
        return true;
    }

    @Override // j$.time.temporal.n
    public final boolean f(j$.time.temporal.q qVar) {
        return !(qVar instanceof j$.time.temporal.a) ? qVar == null || !qVar.r(this) : qVar != j$.time.temporal.a.OFFSET_SECONDS;
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.a;
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        return qVar.E(this);
    }

    @Override // j$.time.ZoneId
    public final String getId() {
        return this.b;
    }

    public int getTotalSeconds() {
        return this.a;
    }

    @Override // j$.time.ZoneId
    public final int hashCode() {
        return this.a;
    }

    @Override // j$.time.ZoneId
    public final j$.time.zone.f r() {
        return new j$.time.zone.f(this);
    }

    @Override // j$.time.ZoneId
    public final String toString() {
        return this.b;
    }
}
