package j$.time.temporal;

import com.google.firebase.installations.Utils;
import j$.time.Duration;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum b implements s {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");

    public final String a;

    static {
        Duration.t(1L);
        Duration.t(1000L);
        Duration.t(1000000L);
        Duration.r(1L, 0);
        Duration.r(60L, 0);
        Duration.r(Utils.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS, 0);
        Duration.r(43200L, 0);
        Duration.r(86400L, 0);
        Duration.r(604800L, 0);
        Duration.r(2629746L, 0);
        Duration.r(31556952L, 0);
        Duration.r(315569520L, 0);
        Duration.r(3155695200L, 0);
        Duration.r(31556952000L, 0);
        Duration.r(31556952000000000L, 0);
        Duration.ofSeconds(Long.MAX_VALUE, 999999999L);
    }

    b(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.s
    public final m r(m mVar, long j) {
        return mVar.k(j, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
