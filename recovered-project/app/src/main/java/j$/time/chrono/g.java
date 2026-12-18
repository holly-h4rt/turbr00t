package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g implements e, j$.time.temporal.m, j$.time.temporal.o, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;
    public final transient b a;
    public final transient LocalTime b;

    public g(b bVar, LocalTime localTime) {
        Objects.requireNonNull(localTime, "time");
        this.a = bVar;
        this.b = localTime;
    }

    public static g r(m mVar, j$.time.temporal.m mVar2) {
        g gVar = (g) mVar2;
        if (mVar.equals(gVar.d())) {
            return gVar;
        }
        j$.time.f.d("Chronology mismatch, required: ", mVar.getId(), gVar.d().getId());
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new f0((byte) 2, this);
    }

    @Override // j$.time.temporal.m
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final g h(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return r(this.a.d(), qVar.G(this, j));
        }
        boolean J = ((j$.time.temporal.a) qVar).J();
        b bVar = this.a;
        return J ? G(bVar, this.b.h(j, qVar)) : G(bVar.h(j, qVar), this.b);
    }

    public final g G(j$.time.temporal.m mVar, LocalTime localTime) {
        b bVar = this.a;
        return (bVar == mVar && this.b == localTime) ? this : new g(d.r(bVar.d(), mVar), localTime);
    }

    @Override // j$.time.temporal.n
    public final int e(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).J() ? this.b.e(qVar) : this.a.e(qVar) : j(qVar).a(g(qVar), qVar);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof e) && compareTo((e) obj) == 0;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[RETURN, SYNTHETIC] */
    @Override // j$.time.temporal.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            return aVar.isDateBased() || aVar.J();
        }
        if (qVar == null || !qVar.r(this)) {
        }
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).J() ? this.b.g(qVar) : this.a.g(qVar) : qVar.E(this);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ this.a.hashCode();
    }

    @Override // j$.time.temporal.m
    /* renamed from: i */
    public final j$.time.temporal.m w(LocalDate localDate) {
        return G(localDate, this.b);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return (((j$.time.temporal.a) qVar).J() ? this.b : this.a).j(qVar);
        }
        return qVar.t(this);
    }

    @Override // j$.time.chrono.e
    public final b l() {
        return this.a;
    }

    @Override // j$.time.chrono.e
    public final j o(ZoneOffset zoneOffset) {
        return l.t(zoneOffset, null, this);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0011. Please report as an issue. */
    @Override // j$.time.temporal.m
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final g k(long j, j$.time.temporal.s sVar) {
        b bVar;
        long j2;
        long j3;
        long j4;
        g gVar;
        long j5;
        long j6;
        long j7;
        b bVar2;
        long j8;
        if (!(sVar instanceof j$.time.temporal.b)) {
            return r(this.a.d(), sVar.r(this, j));
        }
        switch (f.a[((j$.time.temporal.b) sVar).ordinal()]) {
            case 1:
                bVar = this.a;
                j2 = j;
                j = 0;
                gVar = this;
                j5 = j;
                j6 = j2;
                j7 = 0;
                bVar2 = bVar;
                j8 = 0;
                return gVar.z(bVar2, j8, j7, j5, j6);
            case 2:
                this = G(this.a.k(j / 86400000000L, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.b);
                j3 = j % 86400000000L;
                j4 = 1000;
                j = j3 * j4;
                bVar = this.a;
                j2 = j;
                j = 0;
                gVar = this;
                j5 = j;
                j6 = j2;
                j7 = 0;
                bVar2 = bVar;
                j8 = 0;
                return gVar.z(bVar2, j8, j7, j5, j6);
            case 3:
                this = G(this.a.k(j / 86400000, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.b);
                j3 = j % 86400000;
                j4 = 1000000;
                j = j3 * j4;
                bVar = this.a;
                j2 = j;
                j = 0;
                gVar = this;
                j5 = j;
                j6 = j2;
                j7 = 0;
                bVar2 = bVar;
                j8 = 0;
                return gVar.z(bVar2, j8, j7, j5, j6);
            case 4:
                bVar = this.a;
                j2 = 0;
                gVar = this;
                j5 = j;
                j6 = j2;
                j7 = 0;
                bVar2 = bVar;
                j8 = 0;
                return gVar.z(bVar2, j8, j7, j5, j6);
            case 5:
                gVar = this;
                j7 = j;
                j5 = 0;
                j6 = 0;
                bVar2 = this.a;
                j8 = 0;
                return gVar.z(bVar2, j8, j7, j5, j6);
            case 6:
                gVar = this;
                j7 = 0;
                j5 = 0;
                j6 = 0;
                j8 = j;
                bVar2 = this.a;
                return gVar.z(bVar2, j8, j7, j5, j6);
            case 7:
                g G = G(this.a.k(j / 256, (j$.time.temporal.s) j$.time.temporal.b.DAYS), this.b);
                return G.z(G.a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return G(this.a.k(j, sVar), this.b);
        }
    }

    @Override // j$.time.chrono.e
    public final LocalTime toLocalTime() {
        return this.b;
    }

    public final String toString() {
        return this.a.toString() + "T" + this.b.toString();
    }

    public final g z(b bVar, long j, long j2, long j3, long j4) {
        long j5 = j | j2 | j3 | j4;
        LocalTime localTime = this.b;
        if (j5 == 0) {
            return G(bVar, localTime);
        }
        long j6 = j / 24;
        long O = localTime.O();
        long j7 = ((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * 1000000000) + (j4 % 86400000000000L) + O;
        long floorDiv = Math.floorDiv(j7, 86400000000000L) + j6 + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L);
        long floorMod = Math.floorMod(j7, 86400000000000L);
        return G(bVar.k(floorDiv, (j$.time.temporal.s) j$.time.temporal.b.DAYS), floorMod == O ? this.b : LocalTime.G(floorMod));
    }
}
