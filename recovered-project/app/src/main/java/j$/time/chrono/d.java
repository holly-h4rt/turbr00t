package j$.time.chrono;

import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class d implements b, j$.time.temporal.m, j$.time.temporal.o, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    public static b r(m mVar, j$.time.temporal.m mVar2) {
        b bVar = (b) mVar2;
        if (mVar.equals(bVar.d())) {
            return bVar;
        }
        j$.time.f.d("Chronology mismatch, expected: ", mVar.getId(), bVar.d().getId());
        return null;
    }

    public abstract b E(long j);

    @Override // j$.time.temporal.m
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public b w(j$.time.temporal.o oVar) {
        return r(d(), oVar.c(this));
    }

    @Override // j$.time.temporal.m
    public /* bridge */ /* synthetic */ j$.time.temporal.m a(long j, j$.time.temporal.s sVar) {
        return a(j, sVar);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof b) && compareTo((b) obj) == 0;
        }
        return true;
    }

    @Override // j$.time.temporal.m
    public b h(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(j$.time.b.a("Unsupported field: ", qVar));
        }
        return r(d(), qVar.G(this, j));
    }

    @Override // j$.time.chrono.b
    public int hashCode() {
        long A = A();
        return d().hashCode() ^ ((int) (A ^ (A >>> 32)));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000f. Please report as an issue. */
    @Override // j$.time.temporal.m
    public b k(long j, j$.time.temporal.s sVar) {
        long j2;
        boolean z = sVar instanceof j$.time.temporal.b;
        if (z) {
            switch (c.a[((j$.time.temporal.b) sVar).ordinal()]) {
                case 2:
                    j = Math.multiplyExact(j, 7L);
                case 1:
                    return t(j);
                case 3:
                    return z(j);
                case 4:
                    return E(j);
                case 5:
                    j2 = 10;
                    j = Math.multiplyExact(j, j2);
                    return E(j);
                case 6:
                    j2 = 100;
                    j = Math.multiplyExact(j, j2);
                    return E(j);
                case 7:
                    j2 = 1000;
                    j = Math.multiplyExact(j, j2);
                    return E(j);
                case 8:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return h(Math.addExact(g(aVar), j), (j$.time.temporal.q) aVar);
            }
        } else if (!z) {
            return r(d(), sVar.r(this, j));
        }
        j$.time.f.c("Unsupported unit: ", sVar);
        return null;
    }

    public abstract b t(long j);

    @Override // j$.time.chrono.b
    public final String toString() {
        long g = g(j$.time.temporal.a.YEAR_OF_ERA);
        long g2 = g(j$.time.temporal.a.MONTH_OF_YEAR);
        long g3 = g(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(d().toString());
        sb.append(" ");
        sb.append(C());
        sb.append(" ");
        sb.append(g);
        sb.append(g2 < 10 ? "-0" : "-");
        sb.append(g2);
        sb.append(g3 < 10 ? "-0" : "-");
        sb.append(g3);
        return sb.toString();
    }

    public abstract b z(long j);
}
