package j$.time.chrono;

import j$.time.LocalDateTime;
import j$.time.LocalTime;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface m extends Comparable {
    static m m(j$.time.temporal.n nVar) {
        Objects.requireNonNull(nVar, "temporal");
        m mVar = (m) nVar.b(j$.time.temporal.r.b);
        t tVar = t.c;
        if (mVar != null) {
            return mVar;
        }
        Objects.requireNonNull(tVar, "defaultObj");
        return tVar;
    }

    static m of(String str) {
        m mVar;
        ConcurrentHashMap concurrentHashMap = a.a;
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = a.a;
            mVar = (m) concurrentHashMap2.get(str);
            if (mVar == null) {
                mVar = (m) a.b.get(str);
            }
            if (mVar != null) {
                break;
            }
            if (concurrentHashMap2.get("ISO") != null) {
                Iterator it = ServiceLoader.load(m.class).iterator();
                while (it.hasNext()) {
                    mVar = (m) it.next();
                    if (!str.equals(mVar.getId()) && !str.equals(mVar.p())) {
                    }
                }
                throw new RuntimeException("Unknown chronology: ".concat(str));
            }
            p pVar = p.l;
            pVar.getClass();
            a.r(pVar, "Hijrah-umalqura");
            w wVar = w.c;
            wVar.getClass();
            a.r(wVar, "Japanese");
            b0 b0Var = b0.c;
            b0Var.getClass();
            a.r(b0Var, "Minguo");
            h0 h0Var = h0.c;
            h0Var.getClass();
            a.r(h0Var, "ThaiBuddhist");
            try {
                for (a aVar : Arrays.asList(new a[0])) {
                    if (!aVar.getId().equals("ISO")) {
                        a.r(aVar, aVar.getId());
                    }
                }
                t tVar = t.c;
                tVar.getClass();
                a.r(tVar, "ISO");
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
        return mVar;
    }

    boolean equals(Object obj);

    String getId();

    int hashCode();

    String p();

    String toString();

    n u(int i2);

    b x(j$.time.temporal.n nVar);

    default e y(LocalDateTime localDateTime) {
        try {
            return x(localDateTime).B(LocalTime.z(localDateTime));
        } catch (j$.time.a e) {
            throw new RuntimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + LocalDateTime.class, e);
        }
    }
}
