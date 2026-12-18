package j$.time.format;

import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h implements f {
    public final /* synthetic */ int a;

    public /* synthetic */ h(int i2) {
        this.a = i2;
    }

    @Override // j$.time.format.f
    public final boolean r(p pVar, StringBuilder sb) {
        int i2 = 0;
        if (this.a != 0) {
            a aVar = n.f;
            j$.time.temporal.n nVar = pVar.a;
            Object b = nVar.b(aVar);
            if (b == null && pVar.c == 0) {
                throw new RuntimeException("Unable to extract " + aVar + " from temporal " + nVar);
            }
            ZoneId zoneId = (ZoneId) b;
            if (zoneId != null) {
                sb.append(zoneId.getId());
                return true;
            }
        } else {
            Long a = pVar.a(j$.time.temporal.a.INSTANT_SECONDS);
            j$.time.temporal.n nVar2 = pVar.a;
            j$.time.temporal.a aVar2 = j$.time.temporal.a.NANO_OF_SECOND;
            Long valueOf = nVar2.f(aVar2) ? Long.valueOf(nVar2.g(aVar2)) : null;
            if (a != null) {
                long longValue = a.longValue();
                int a2 = aVar2.b.a(valueOf != null ? valueOf.longValue() : 0L, aVar2);
                if (longValue >= -62167219200L) {
                    long j = longValue - 253402300800L;
                    long floorDiv = Math.floorDiv(j, 315569520000L) + 1;
                    LocalDateTime E = LocalDateTime.E(Math.floorMod(j, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
                    if (floorDiv > 0) {
                        sb.append('+');
                        sb.append(floorDiv);
                    }
                    sb.append(E);
                    if (E.b.getSecond() == 0) {
                        sb.append(":00");
                    }
                } else {
                    long j2 = longValue + 62167219200L;
                    long j3 = j2 / 315569520000L;
                    long j4 = j2 % 315569520000L;
                    LocalDateTime E2 = LocalDateTime.E(j4 - 62167219200L, 0, ZoneOffset.UTC);
                    int length = sb.length();
                    sb.append(E2);
                    if (E2.b.getSecond() == 0) {
                        sb.append(":00");
                    }
                    if (j3 < 0) {
                        if (E2.a.getYear() == -10000) {
                            sb.replace(length, length + 2, Long.toString(j3 - 1));
                        } else if (j4 == 0) {
                            sb.insert(length, j3);
                        } else {
                            sb.insert(length + 1, Math.abs(j3));
                        }
                    }
                }
                if (a2 > 0) {
                    sb.append('.');
                    int i3 = 100000000;
                    while (true) {
                        if (a2 <= 0 && i2 % 3 == 0 && i2 >= -2) {
                            break;
                        }
                        int i4 = a2 / i3;
                        sb.append((char) (i4 + 48));
                        a2 -= i4 * i3;
                        i3 /= 10;
                        i2++;
                    }
                }
                sb.append('Z');
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.a != 0 ? "ZoneRegionId()" : "Instant()";
    }
}
