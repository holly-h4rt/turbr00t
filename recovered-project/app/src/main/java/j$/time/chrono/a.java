package j$.time.chrono;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class a implements m {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        new Locale("ja", "JP", "JP");
    }

    public static m r(m mVar, String str) {
        String p;
        m mVar2 = (m) a.putIfAbsent(str, mVar);
        if (mVar2 == null && (p = mVar.p()) != null) {
            b.putIfAbsent(p, mVar);
        }
        return mVar2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return getId().compareTo(((m) obj).getId());
    }

    @Override // j$.time.chrono.m
    public final boolean equals(Object obj) {
        return this == obj || ((obj instanceof a) && getId().compareTo(((a) obj).getId()) == 0);
    }

    @Override // j$.time.chrono.m
    public final int hashCode() {
        return getId().hashCode() ^ getClass().hashCode();
    }

    @Override // j$.time.chrono.m
    public final String toString() {
        return getId();
    }
}
