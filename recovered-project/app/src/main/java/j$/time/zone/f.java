package j$.time.zone;

import i.ab2;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.ZoneOffset;
import j$.time.chrono.t;
import j$.time.j;
import j$.time.temporal.o;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f implements Serializable {

    /* renamed from: i, reason: collision with root package name */
    public static final long[] f18719i = new long[0];
    public static final e[] j = new e[0];
    public static final LocalDateTime[] k = new LocalDateTime[0];
    public static final b[] l = new b[0];
    private static final long serialVersionUID = 3044319355680032515L;
    public final long[] a;
    public final ZoneOffset[] b;
    public final long[] c;
    public final LocalDateTime[] d;
    public final ZoneOffset[] e;
    public final e[] f;
    public final TimeZone g;
    public final transient ConcurrentMap h = new ConcurrentHashMap();

    public f(ZoneOffset zoneOffset) {
        this.b = r0;
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        long[] jArr = f18719i;
        this.a = jArr;
        this.c = jArr;
        this.d = k;
        this.e = zoneOffsetArr;
        this.f = j;
        this.g = null;
    }

    public f(TimeZone timeZone) {
        this.b = r0;
        ZoneOffset[] zoneOffsetArr = {g(timeZone.getRawOffset())};
        long[] jArr = f18719i;
        this.a = jArr;
        this.c = jArr;
        this.d = k;
        this.e = zoneOffsetArr;
        this.f = j;
        this.g = timeZone;
    }

    public f(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, e[] eVarArr) {
        LocalDateTime localDateTime;
        this.a = jArr;
        this.b = zoneOffsetArr;
        this.c = jArr2;
        this.e = zoneOffsetArr2;
        this.f = eVarArr;
        int length = jArr2.length;
        if (length == 0) {
            this.d = k;
        } else {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (i2 < length) {
                int i3 = i2 + 1;
                b bVar = new b(jArr2[i2], zoneOffsetArr2[i2], zoneOffsetArr2[i3]);
                boolean r = bVar.r();
                LocalDateTime localDateTime2 = bVar.b;
                if (r) {
                    arrayList.add(localDateTime2);
                    localDateTime = bVar.b.I(bVar.d.getTotalSeconds() - bVar.c.getTotalSeconds());
                } else {
                    arrayList.add(localDateTime2.I(bVar.d.getTotalSeconds() - bVar.c.getTotalSeconds()));
                    localDateTime = bVar.b;
                }
                arrayList.add(localDateTime);
                i2 = i3;
            }
            this.d = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.g = null;
    }

    public static Object a(LocalDateTime localDateTime, b bVar) {
        LocalDateTime localDateTime2 = bVar.b;
        boolean r = bVar.r();
        boolean z = localDateTime.z(localDateTime2);
        if (r) {
            if (!z) {
                if (localDateTime.z(bVar.b.I(bVar.d.getTotalSeconds() - bVar.c.getTotalSeconds()))) {
                    return bVar;
                }
                return bVar.d;
            }
            return bVar.c;
        }
        if (z) {
            if (!localDateTime.z(bVar.b.I(bVar.d.getTotalSeconds() - bVar.c.getTotalSeconds()))) {
                return bVar;
            }
            return bVar.c;
        }
        return bVar.d;
    }

    public static int c(long j2, ZoneOffset zoneOffset) {
        return LocalDate.L(Math.floorDiv(j2 + zoneOffset.getTotalSeconds(), 86400L)).getYear();
    }

    public static ZoneOffset g(int i2) {
        return ZoneOffset.ofTotalSeconds(i2 / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a(this.g != null ? (byte) 100 : (byte) 1, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b[] b(int i2) {
        LocalDate t;
        o oVar;
        int i3;
        int totalSeconds;
        int totalSeconds2;
        TimeZone timeZone;
        b[] bVarArr = l;
        Integer valueOf = Integer.valueOf(i2);
        b[] bVarArr2 = (b[]) ((ConcurrentHashMap) this.h).get(valueOf);
        if (bVarArr2 != null) {
            return bVarArr2;
        }
        long j2 = 1;
        final int i4 = 0;
        final int i5 = 1;
        if (this.g != null) {
            if (i2 < 1800) {
                return bVarArr;
            }
            LocalDateTime localDateTime = LocalDateTime.c;
            LocalDate of = LocalDate.of(i2 - 1, 12, 31);
            j$.time.temporal.a.HOUR_OF_DAY.I(0L);
            long q = new LocalDateTime(of, LocalTime.h[0]).q(this.b[0]);
            long j3 = 1000;
            int offset = this.g.getOffset(q * 1000);
            long j4 = 31968000 + q;
            while (q < j4) {
                long j5 = q + 7776000;
                long j6 = j3;
                if (offset != this.g.getOffset(j5 * j6)) {
                    while (true) {
                        long j7 = j5 - q;
                        timeZone = this.g;
                        if (j7 <= j2) {
                            break;
                        }
                        long j8 = (j5 + q) >> 1;
                        if (timeZone.getOffset(j8 * j6) == offset) {
                            q = j8;
                        } else {
                            j5 = j8;
                        }
                        j2 = 1;
                    }
                    if (timeZone.getOffset(q * j6) == offset) {
                        q = j5;
                    }
                    ZoneOffset g = g(offset);
                    int offset2 = this.g.getOffset(q * j6);
                    ZoneOffset g2 = g(offset2);
                    if (c(q, g2) == i2) {
                        bVarArr = (b[]) Arrays.copyOf(bVarArr, bVarArr.length + 1);
                        bVarArr[bVarArr.length - 1] = new b(q, g, g2);
                    }
                    offset = offset2;
                } else {
                    q = j5;
                }
                j3 = j6;
                j2 = 1;
            }
            if (1916 <= i2 && i2 < 2100) {
                ((ConcurrentHashMap) this.h).putIfAbsent(valueOf, bVarArr);
            }
            return bVarArr;
        }
        e[] eVarArr = this.f;
        int length = eVarArr.length;
        b[] bVarArr3 = new b[length];
        int i6 = 0;
        while (i6 < length) {
            e eVar = eVarArr[i6];
            byte b = eVar.b;
            j jVar = eVar.a;
            if (b < 0) {
                long j9 = i2;
                t.c.getClass();
                int t2 = jVar.t(t.t(j9)) + i5 + eVar.b;
                LocalDate localDate = LocalDate.d;
                j$.time.temporal.a.YEAR.I(j9);
                j$.time.temporal.a.DAY_OF_MONTH.I(t2);
                t = LocalDate.t(i2, jVar.getValue(), t2);
                j$.time.c cVar = eVar.c;
                if (cVar != null) {
                    final int value = cVar.getValue();
                    oVar = new o() { // from class: j$.time.temporal.p
                        @Override // j$.time.temporal.o
                        public final m c(m mVar) {
                            int i7 = i5;
                            int i8 = value;
                            if (i7 != 0) {
                                int e = mVar.e(a.DAY_OF_WEEK);
                                if (e == i8) {
                                    return mVar;
                                }
                                return mVar.a(i8 - e >= 0 ? 7 - r2 : -r2, b.DAYS);
                            }
                            int e2 = mVar.e(a.DAY_OF_WEEK);
                            if (e2 == i8) {
                                return mVar;
                            }
                            return mVar.k(e2 - i8 >= 0 ? 7 - r0 : -r0, b.DAYS);
                        }
                    };
                    t = t.i(oVar);
                }
                if (eVar.e) {
                    t = t.N(1L);
                }
                LocalDateTime of2 = LocalDateTime.of(t, eVar.d);
                d dVar = eVar.f;
                ZoneOffset zoneOffset = eVar.g;
                ZoneOffset zoneOffset2 = eVar.h;
                i3 = c.a[dVar.ordinal()];
                if (i3 != i5) {
                    totalSeconds = zoneOffset2.getTotalSeconds();
                    totalSeconds2 = ZoneOffset.UTC.getTotalSeconds();
                } else if (i3 == 2) {
                    totalSeconds = zoneOffset2.getTotalSeconds();
                    totalSeconds2 = zoneOffset.getTotalSeconds();
                } else {
                    bVarArr3[i6] = new b(of2, eVar.h, eVar.f18718i);
                    i6++;
                    i4 = 0;
                    i5 = 1;
                }
                of2 = of2.I(totalSeconds - totalSeconds2);
                bVarArr3[i6] = new b(of2, eVar.h, eVar.f18718i);
                i6++;
                i4 = 0;
                i5 = 1;
            } else {
                LocalDate localDate2 = LocalDate.d;
                j$.time.temporal.a.YEAR.I(i2);
                j$.time.temporal.a.DAY_OF_MONTH.I(b);
                t = LocalDate.t(i2, jVar.getValue(), b);
                j$.time.c cVar2 = eVar.c;
                if (cVar2 != null) {
                    final int value2 = cVar2.getValue();
                    oVar = new o() { // from class: j$.time.temporal.p
                        @Override // j$.time.temporal.o
                        public final m c(m mVar) {
                            int i7 = i4;
                            int i8 = value2;
                            if (i7 != 0) {
                                int e = mVar.e(a.DAY_OF_WEEK);
                                if (e == i8) {
                                    return mVar;
                                }
                                return mVar.a(i8 - e >= 0 ? 7 - r2 : -r2, b.DAYS);
                            }
                            int e2 = mVar.e(a.DAY_OF_WEEK);
                            if (e2 == i8) {
                                return mVar;
                            }
                            return mVar.k(e2 - i8 >= 0 ? 7 - r0 : -r0, b.DAYS);
                        }
                    };
                    t = t.i(oVar);
                }
                if (eVar.e) {
                }
                LocalDateTime of22 = LocalDateTime.of(t, eVar.d);
                d dVar2 = eVar.f;
                ZoneOffset zoneOffset3 = eVar.g;
                ZoneOffset zoneOffset22 = eVar.h;
                i3 = c.a[dVar2.ordinal()];
                if (i3 != i5) {
                }
                of22 = of22.I(totalSeconds - totalSeconds2);
                bVarArr3[i6] = new b(of22, eVar.h, eVar.f18718i);
                i6++;
                i4 = 0;
                i5 = 1;
            }
        }
        if (i2 < 2100) {
            ((ConcurrentHashMap) this.h).putIfAbsent(valueOf, bVarArr3);
        }
        return bVarArr3;
    }

    public final ZoneOffset d(Instant instant) {
        long multiplyExact;
        int i2;
        TimeZone timeZone = this.g;
        if (timeZone != null) {
            long j2 = instant.a;
            if (j2 >= 0 || instant.b <= 0) {
                multiplyExact = Math.multiplyExact(j2, 1000L);
                i2 = instant.b / 1000000;
            } else {
                multiplyExact = Math.multiplyExact(j2 + 1, 1000L);
                i2 = (instant.b / 1000000) - 1000;
            }
            return g(timeZone.getOffset(Math.addExact(multiplyExact, i2)));
        }
        if (this.c.length == 0) {
            return this.b[0];
        }
        long epochSecond = instant.getEpochSecond();
        if (this.f.length > 0) {
            if (epochSecond > this.c[r9.length - 1]) {
                b[] b = b(c(epochSecond, this.e[r9.length - 1]));
                b bVar = null;
                for (int i3 = 0; i3 < b.length; i3++) {
                    bVar = b[i3];
                    if (epochSecond < bVar.a) {
                        return bVar.c;
                    }
                }
                return bVar.d;
            }
        }
        int binarySearch = Arrays.binarySearch(this.c, epochSecond);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        }
        return this.e[binarySearch + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if (r9.r(r0) > 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008a, code lost:
    
        if (r9.toLocalTime().O() <= r0.toLocalTime().O()) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(LocalDateTime localDateTime) {
        Object obj = null;
        int i2 = 0;
        if (this.g == null) {
            if (this.c.length == 0) {
                return this.b[0];
            }
            if (this.f.length > 0) {
                LocalDateTime localDateTime2 = this.d[r0.length - 1];
                if (localDateTime2 != null) {
                    localDateTime.getClass();
                } else {
                    long A = localDateTime.l().A();
                    long A2 = localDateTime2.l().A();
                    if (A <= A2) {
                        if (A == A2) {
                        }
                    }
                    b[] b = b(localDateTime.a.getYear());
                    int length = b.length;
                    while (i2 < length) {
                        b bVar = b[i2];
                        Object a = a(localDateTime, bVar);
                        if ((a instanceof b) || a.equals(bVar.c)) {
                            return a;
                        }
                        i2++;
                        obj = a;
                    }
                }
            }
            int binarySearch = Arrays.binarySearch(this.d, localDateTime);
            if (binarySearch == -1) {
                return this.e[0];
            }
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            } else {
                Object[] objArr = this.d;
                if (binarySearch < objArr.length - 1) {
                    int i3 = binarySearch + 1;
                    if (objArr[binarySearch].equals(objArr[i3])) {
                        binarySearch = i3;
                    }
                }
            }
            if ((binarySearch & 1) != 0) {
                return this.e[(binarySearch / 2) + 1];
            }
            LocalDateTime[] localDateTimeArr = this.d;
            LocalDateTime localDateTime3 = localDateTimeArr[binarySearch];
            LocalDateTime localDateTime4 = localDateTimeArr[binarySearch + 1];
            ZoneOffset[] zoneOffsetArr = this.e;
            int i4 = binarySearch / 2;
            ZoneOffset zoneOffset = zoneOffsetArr[i4];
            ZoneOffset zoneOffset2 = zoneOffsetArr[i4 + 1];
            return zoneOffset2.getTotalSeconds() > zoneOffset.getTotalSeconds() ? new b(localDateTime3, zoneOffset, zoneOffset2) : new b(localDateTime4, zoneOffset, zoneOffset2);
        }
        b[] b2 = b(localDateTime.a.getYear());
        int length2 = b2.length;
        if (length2 != 0) {
            while (i2 < length2) {
                b bVar2 = b2[i2];
                obj = a(localDateTime, bVar2);
                if ((obj instanceof b) || obj.equals(bVar2.c)) {
                    break;
                }
                i2++;
            }
        } else {
            return g(this.g.getOffset(localDateTime.q(this.b[0]) * 1000));
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.g, fVar.g) && Arrays.equals(this.a, fVar.a) && Arrays.equals(this.b, fVar.b) && Arrays.equals(this.c, fVar.c) && Arrays.equals(this.e, fVar.e) && Arrays.equals(this.f, fVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final List f(LocalDateTime localDateTime) {
        Object e = e(localDateTime);
        if (!(e instanceof b)) {
            return Collections.singletonList((ZoneOffset) e);
        }
        b bVar = (b) e;
        if (bVar.r()) {
            return Collections.EMPTY_LIST;
        }
        Object[] objArr = {bVar.c, bVar.d};
        ArrayList arrayList = new ArrayList(2);
        for (int i2 = 0; i2 < 2; i2++) {
            Object obj = objArr[i2];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) ^ ((((Objects.hashCode(this.g) ^ Arrays.hashCode(this.a)) ^ Arrays.hashCode(this.b)) ^ Arrays.hashCode(this.c)) ^ Arrays.hashCode(this.e));
    }

    public final String toString() {
        TimeZone timeZone = this.g;
        if (timeZone != null) {
            return ab2.AnonymousClass0.m("ZoneRules[timeZone=", timeZone.getID(), "]");
        }
        return "ZoneRules[currentStandardOffset=" + this.b[r3.length - 1] + "]";
    }
}
