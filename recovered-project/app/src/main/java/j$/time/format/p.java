package j$.time.format;

import j$.time.ZoneId;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p {
    public final j$.time.temporal.n a;
    public final DateTimeFormatter b;
    public int c;

    public p(j$.time.temporal.n nVar, DateTimeFormatter dateTimeFormatter) {
        j$.time.chrono.m mVar = dateTimeFormatter.d;
        if (mVar != null) {
            j$.time.chrono.m mVar2 = (j$.time.chrono.m) nVar.b(j$.time.temporal.r.b);
            ZoneId zoneId = (ZoneId) nVar.b(j$.time.temporal.r.a);
            j$.time.chrono.b bVar = null;
            mVar = mVar.equals(mVar2) ? null : mVar;
            if (mVar != null) {
                if (nVar.f(j$.time.temporal.a.EPOCH_DAY)) {
                    bVar = mVar.x(nVar);
                } else if (mVar != j$.time.chrono.t.c || mVar2 != null) {
                    for (j$.time.temporal.a aVar : j$.time.temporal.a.values()) {
                        if (aVar.isDateBased() && nVar.f(aVar)) {
                            throw new RuntimeException("Unable to apply override chronology '" + mVar + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + nVar);
                        }
                    }
                }
                nVar = new o(bVar, nVar, mVar, zoneId);
            }
        }
        this.a = nVar;
        this.b = dateTimeFormatter;
    }

    public final Long a(j$.time.temporal.q qVar) {
        int i2 = this.c;
        j$.time.temporal.n nVar = this.a;
        if (i2 <= 0 || nVar.f(qVar)) {
            return Long.valueOf(nVar.g(qVar));
        }
        return null;
    }

    public final String toString() {
        return this.a.toString();
    }
}
