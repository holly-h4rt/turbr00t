package j$.time.temporal;

import j$.time.LocalDate;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface m extends n {
    default m a(long j, s sVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = k(Long.MAX_VALUE, sVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.k(j2, sVar);
    }

    m h(long j, q qVar);

    m i(LocalDate localDate);

    m k(long j, s sVar);
}
