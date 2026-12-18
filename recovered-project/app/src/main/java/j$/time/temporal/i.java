package j$.time.temporal;

import j$.time.Duration;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum i implements s {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");

    public final String a;

    static {
        Duration.r(31556952L, 0);
        Duration.r(7889238L, 0);
    }

    i(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.s
    public final m r(m mVar, long j) {
        int i2 = c.a[ordinal()];
        if (i2 == 1) {
            return mVar.h(Math.addExact(mVar.e(r4), j), j.c);
        }
        if (i2 == 2) {
            return mVar.k(j / 4, b.YEARS).k((j % 4) * 3, b.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
