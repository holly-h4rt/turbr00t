package j$.time.chrono;

import i.ab2;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l implements j, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;
    public final transient g a;
    public final transient ZoneOffset b;
    public final transient ZoneId c;

    public l(ZoneId zoneId, ZoneOffset zoneOffset, g gVar) {
        Objects.requireNonNull(gVar, "dateTime");
        this.a = gVar;
        Objects.requireNonNull(zoneOffset, "offset");
        this.b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.c = zoneId;
    }

    public static l r(m mVar, j$.time.temporal.m mVar2) {
        l lVar = (l) mVar2;
        if (mVar.equals(lVar.d())) {
            return lVar;
        }
        j$.time.f.d("Chronology mismatch, required: ", mVar.getId(), lVar.d().getId());
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static l t(ZoneId zoneId, ZoneOffset zoneOffset, g gVar) {
        Objects.requireNonNull(gVar, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new l(zoneId, (ZoneOffset) zoneId, gVar);
        }
        j$.time.zone.f r = zoneId.r();
        LocalDateTime t = LocalDateTime.t(gVar);
        List f = r.f(t);
        if (f.size() == 1) {
            zoneOffset = (ZoneOffset) f.get(0);
        } else if (f.size() == 0) {
            Object e = r.e(t);
            j$.time.zone.b bVar = e instanceof j$.time.zone.b ? (j$.time.zone.b) e : null;
            gVar = gVar.z(gVar.a, 0L, 0L, Duration.r(bVar.d.getTotalSeconds() - bVar.c.getTotalSeconds(), 0).getSeconds(), 0L);
            zoneOffset = bVar.d;
        } else {
            if (zoneOffset == null || !f.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) f.get(0);
            }
            gVar = gVar;
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new l(zoneId, zoneOffset, gVar);
    }

    private Object writeReplace() {
        return new f0((byte) 3, this);
    }

    public final boolean equals(Object obj) {
        return this == obj || ((obj instanceof j) && compareTo((j) obj) == 0);
    }

    @Override // j$.time.temporal.n
    public final boolean f(j$.time.temporal.q qVar) {
        return (qVar instanceof j$.time.temporal.a) || (qVar != null && qVar.r(this));
    }

    @Override // j$.time.chrono.j
    public final ZoneOffset getOffset() {
        return this.b;
    }

    @Override // j$.time.chrono.j
    public final ZoneId getZone() {
        return this.c;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m h(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return r(d(), qVar.G(this, j));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i2 = k.a[aVar.ordinal()];
        if (i2 == 1) {
            return k(j - H(), j$.time.temporal.b.SECONDS);
        }
        if (i2 != 2) {
            return t(this.c, this.b, this.a.h(j, qVar));
        }
        ZoneOffset ofTotalSeconds = ZoneOffset.ofTotalSeconds(aVar.b.a(j, aVar));
        Instant ofEpochSecond = Instant.ofEpochSecond(this.a.q(ofTotalSeconds), r5.b.getNano());
        ZoneId zoneId = this.c;
        m d = d();
        ZoneOffset d2 = zoneId.r().d(ofEpochSecond);
        Objects.requireNonNull(d2, "offset");
        return new l(zoneId, d2, (g) d.y(LocalDateTime.E(ofEpochSecond.getEpochSecond(), ofEpochSecond.getNano(), d2)));
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.c.hashCode(), 3) ^ (this.a.hashCode() ^ this.b.a);
    }

    @Override // j$.time.chrono.j
    public final e s() {
        return this.a;
    }

    public final String toString() {
        String str = this.a.toString() + this.b.b;
        ZoneOffset zoneOffset = this.b;
        ZoneId zoneId = this.c;
        return zoneOffset != zoneId ? ab2.AnonymousClass0.m(str, "[", zoneId.toString(), "]") : str;
    }

    @Override // j$.time.chrono.j
    public final j v(ZoneId zoneId) {
        return t(zoneId, this.b, this.a);
    }

    @Override // j$.time.temporal.m
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final l k(long j, j$.time.temporal.s sVar) {
        return sVar instanceof j$.time.temporal.b ? (l) w(this.a.k(j, sVar)) : r(d(), sVar.r(this, j));
    }
}
