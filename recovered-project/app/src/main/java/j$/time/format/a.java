package j$.time.format;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class a {
    public final /* synthetic */ int a;

    public final Object a(j$.time.temporal.n nVar) {
        Object b;
        int i2 = this.a;
        a aVar = j$.time.temporal.r.a;
        switch (i2) {
            case 0:
                ZoneId zoneId = (ZoneId) nVar.b(aVar);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 1:
                b = nVar.b(aVar);
                break;
            case 2:
                return (j$.time.chrono.m) nVar.b(j$.time.temporal.r.b);
            case 3:
                return (j$.time.temporal.s) nVar.b(j$.time.temporal.r.c);
            case 4:
                j$.time.temporal.a aVar2 = j$.time.temporal.a.OFFSET_SECONDS;
                if (nVar.f(aVar2)) {
                    return ZoneOffset.ofTotalSeconds(nVar.e(aVar2));
                }
                return null;
            case 5:
                ZoneId zoneId2 = (ZoneId) nVar.b(aVar);
                if (zoneId2 != null) {
                    return zoneId2;
                }
                b = nVar.b(j$.time.temporal.r.d);
                break;
            case 6:
                j$.time.temporal.a aVar3 = j$.time.temporal.a.EPOCH_DAY;
                if (nVar.f(aVar3)) {
                    return LocalDate.L(nVar.g(aVar3));
                }
                return null;
            default:
                j$.time.temporal.a aVar4 = j$.time.temporal.a.NANO_OF_DAY;
                if (nVar.f(aVar4)) {
                    return LocalTime.G(nVar.g(aVar4));
                }
                return null;
        }
        return (ZoneId) b;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "ZoneId";
            case 2:
                return "Chronology";
            case 3:
                return "Precision";
            case 4:
                return "ZoneOffset";
            case 5:
                return "Zone";
            case 6:
                return "LocalDate";
            case 7:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
