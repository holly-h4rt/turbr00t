package j$.time.temporal;

import j$.time.LocalDate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class h implements q {
    public static final h DAY_OF_QUARTER;
    public static final h QUARTER_OF_YEAR;
    public static final h WEEK_BASED_YEAR;
    public static final h WEEK_OF_WEEK_BASED_YEAR;
    public static final int[] a;
    public static final /* synthetic */ h[] b;

    static {
        h hVar = new h() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.q
            public final long E(n nVar) {
                if (!r(nVar)) {
                    throw new RuntimeException("Unsupported field: DayOfQuarter");
                }
                int e = nVar.e(a.DAY_OF_YEAR);
                int e2 = nVar.e(a.MONTH_OF_YEAR);
                long g = nVar.g(a.YEAR);
                int i2 = (e2 - 1) / 3;
                j$.time.chrono.t.c.getClass();
                return e - h.a[i2 + (j$.time.chrono.t.t(g) ? 4 : 0)];
            }

            @Override // j$.time.temporal.q
            public final m G(m mVar, long j) {
                long E = E(mVar);
                z().b(j, this);
                a aVar = a.DAY_OF_YEAR;
                return mVar.h((j - E) + mVar.g(aVar), aVar);
            }

            @Override // j$.time.temporal.q
            public final boolean r(n nVar) {
                if (nVar.f(a.DAY_OF_YEAR) && nVar.f(a.MONTH_OF_YEAR) && nVar.f(a.YEAR)) {
                    h hVar2 = j.a;
                    if (j$.time.chrono.m.m(nVar).equals(j$.time.chrono.t.c)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.q
            public final u t(n nVar) {
                long j;
                if (!r(nVar)) {
                    throw new RuntimeException("Unsupported field: DayOfQuarter");
                }
                long g = nVar.g(h.QUARTER_OF_YEAR);
                if (g == 1) {
                    long g2 = nVar.g(a.YEAR);
                    j$.time.chrono.t.c.getClass();
                    if (!j$.time.chrono.t.t(g2)) {
                        j = 90;
                    }
                    j = 91;
                } else {
                    if (g != 2) {
                        if (g != 3 && g != 4) {
                            return z();
                        }
                        j = 92;
                    }
                    j = 91;
                }
                return u.e(1L, j);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }

            @Override // j$.time.temporal.q
            public final u z() {
                return u.f(90L, 92L);
            }
        };
        DAY_OF_QUARTER = hVar;
        h hVar2 = new h() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.q
            public final long E(n nVar) {
                if (r(nVar)) {
                    return (nVar.g(a.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new RuntimeException("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.q
            public final m G(m mVar, long j) {
                long E = E(mVar);
                z().b(j, this);
                a aVar = a.MONTH_OF_YEAR;
                return mVar.h(((j - E) * 3) + mVar.g(aVar), aVar);
            }

            @Override // j$.time.temporal.q
            public final boolean r(n nVar) {
                if (nVar.f(a.MONTH_OF_YEAR)) {
                    h hVar3 = j.a;
                    if (j$.time.chrono.m.m(nVar).equals(j$.time.chrono.t.c)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.q
            public final u t(n nVar) {
                if (r(nVar)) {
                    return z();
                }
                throw new RuntimeException("Unsupported field: QuarterOfYear");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }

            @Override // j$.time.temporal.q
            public final u z() {
                return u.e(1L, 4L);
            }
        };
        QUARTER_OF_YEAR = hVar2;
        h hVar3 = new h() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.q
            public final long E(n nVar) {
                if (r(nVar)) {
                    return h.I(LocalDate.z(nVar));
                }
                throw new RuntimeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.q
            public final m G(m mVar, long j) {
                z().b(j, this);
                return mVar.k(Math.subtractExact(j, E(mVar)), b.WEEKS);
            }

            @Override // j$.time.temporal.q
            public final boolean r(n nVar) {
                if (nVar.f(a.EPOCH_DAY)) {
                    h hVar4 = j.a;
                    if (j$.time.chrono.m.m(nVar).equals(j$.time.chrono.t.c)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.q
            public final u t(n nVar) {
                if (r(nVar)) {
                    return u.e(1L, h.K(h.J(LocalDate.z(nVar))));
                }
                throw new RuntimeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }

            @Override // j$.time.temporal.q
            public final u z() {
                return u.f(52L, 53L);
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = hVar3;
        h hVar4 = new h() { // from class: j$.time.temporal.g
            @Override // j$.time.temporal.q
            public final long E(n nVar) {
                if (r(nVar)) {
                    return h.J(LocalDate.z(nVar));
                }
                throw new RuntimeException("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.q
            public final m G(m mVar, long j) {
                if (!r(mVar)) {
                    throw new RuntimeException("Unsupported field: WeekBasedYear");
                }
                int a2 = a.YEAR.b.a(j, h.WEEK_BASED_YEAR);
                LocalDate z = LocalDate.z(mVar);
                int e = z.e(a.DAY_OF_WEEK);
                int I = h.I(z);
                if (I == 53 && h.K(a2) == 52) {
                    I = 52;
                }
                return mVar.w(LocalDate.of(a2, 1, 4).N(((I - 1) * 7) + (e - r3.e(r6))));
            }

            @Override // j$.time.temporal.q
            public final boolean r(n nVar) {
                if (nVar.f(a.EPOCH_DAY)) {
                    h hVar5 = j.a;
                    if (j$.time.chrono.m.m(nVar).equals(j$.time.chrono.t.c)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.q
            public final u t(n nVar) {
                if (r(nVar)) {
                    return a.YEAR.b;
                }
                throw new RuntimeException("Unsupported field: WeekBasedYear");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }

            @Override // j$.time.temporal.q
            public final u z() {
                return a.YEAR.b;
            }
        };
        WEEK_BASED_YEAR = hVar4;
        b = new h[]{hVar, hVar2, hVar3, hVar4};
        a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static int I(LocalDate localDate) {
        int ordinal = localDate.G().ordinal();
        int I = localDate.I() - 1;
        int i2 = (3 - ordinal) + I;
        int i3 = i2 - ((i2 / 7) * 7);
        int i4 = i3 - 3;
        if (i4 < -3) {
            i4 = i3 + 4;
        }
        if (I < i4) {
            return (int) u.e(1L, K(J(localDate.T(180).P(-1L)))).d;
        }
        int i5 = ((I - i4) / 7) + 1;
        if (i5 != 53 || i4 == -3 || (i4 == -2 && localDate.J())) {
            return i5;
        }
        return 1;
    }

    public static int J(LocalDate localDate) {
        int year = localDate.getYear();
        int I = localDate.I();
        if (I <= 3) {
            return I - localDate.G().ordinal() < -2 ? year - 1 : year;
        }
        if (I >= 363) {
            return ((I - 363) - (localDate.J() ? 1 : 0)) - localDate.G().ordinal() >= 0 ? year + 1 : year;
        }
        return year;
    }

    public static int K(int i2) {
        LocalDate of = LocalDate.of(i2, 1, 1);
        return (of.G() == j$.time.c.THURSDAY || (of.G() == j$.time.c.WEDNESDAY && of.J())) ? 53 : 52;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) b.clone();
    }

    @Override // j$.time.temporal.q
    public final boolean isDateBased() {
        return true;
    }
}
