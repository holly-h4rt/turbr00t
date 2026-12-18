package j$.time.format;

import j$.time.ZoneId;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o implements j$.time.temporal.n {
    public final /* synthetic */ j$.time.chrono.b a;
    public final /* synthetic */ j$.time.temporal.n b;
    public final /* synthetic */ j$.time.chrono.m c;
    public final /* synthetic */ ZoneId d;

    public o(j$.time.chrono.b bVar, j$.time.temporal.n nVar, j$.time.chrono.m mVar, ZoneId zoneId) {
        this.a = bVar;
        this.b = nVar;
        this.c = mVar;
        this.d = zoneId;
    }

    @Override // j$.time.temporal.n
    public final Object b(a aVar) {
        return aVar == j$.time.temporal.r.b ? this.c : aVar == j$.time.temporal.r.a ? this.d : aVar == j$.time.temporal.r.c ? this.b.b(aVar) : aVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final boolean f(j$.time.temporal.q qVar) {
        j$.time.chrono.b bVar = this.a;
        return (bVar == null || !qVar.isDateBased()) ? this.b.f(qVar) : bVar.f(qVar);
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        j$.time.chrono.b bVar = this.a;
        return (bVar == null || !qVar.isDateBased()) ? this.b.g(qVar) : bVar.g(qVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        j$.time.chrono.b bVar = this.a;
        return (bVar == null || !qVar.isDateBased()) ? this.b.j(qVar) : bVar.j(qVar);
    }

    public final String toString() {
        String str;
        j$.time.chrono.m mVar = this.c;
        String str2 = "";
        if (mVar != null) {
            str = " with chronology " + mVar;
        } else {
            str = "";
        }
        ZoneId zoneId = this.d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.b + str + str2;
    }
}
