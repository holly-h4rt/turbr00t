package j$.time;

import j$.time.chrono.t;
import j$.time.temporal.r;
import j$.time.temporal.u;
import me.zhanghai.android.materialprogressbar.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j implements j$.time.temporal.n, j$.time.temporal.o {
    public static final j APRIL;
    public static final j AUGUST;
    public static final j DECEMBER;
    public static final j FEBRUARY;
    public static final j JANUARY;
    public static final j JULY;
    public static final j JUNE;
    public static final j MARCH;
    public static final j MAY;
    public static final j NOVEMBER;
    public static final j OCTOBER;
    public static final j SEPTEMBER;
    public static final j[] a;
    public static final /* synthetic */ j[] b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, j$.time.j] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, j$.time.j] */
    static {
        ?? r0 = new Enum("JANUARY", 0);
        JANUARY = r0;
        ?? r1 = new Enum("FEBRUARY", 1);
        FEBRUARY = r1;
        ?? r2 = new Enum("MARCH", 2);
        MARCH = r2;
        ?? r3 = new Enum("APRIL", 3);
        APRIL = r3;
        ?? r4 = new Enum("MAY", 4);
        MAY = r4;
        ?? r5 = new Enum("JUNE", 5);
        JUNE = r5;
        ?? r6 = new Enum("JULY", 6);
        JULY = r6;
        ?? r7 = new Enum("AUGUST", 7);
        AUGUST = r7;
        ?? r8 = new Enum("SEPTEMBER", 8);
        SEPTEMBER = r8;
        ?? r9 = new Enum("OCTOBER", 9);
        OCTOBER = r9;
        ?? r10 = new Enum("NOVEMBER", 10);
        NOVEMBER = r10;
        ?? r11 = new Enum("DECEMBER", 11);
        DECEMBER = r11;
        b = new j[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11};
        a = values();
    }

    public static j E(int i2) {
        if (i2 >= 1 && i2 <= 12) {
            return a[i2 - 1];
        }
        f.a("Invalid value for MonthOfYear: ", i2);
        return null;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) b.clone();
    }

    @Override // j$.time.temporal.n
    public final Object b(j$.time.format.a aVar) {
        return aVar == r.b ? t.c : aVar == r.c ? j$.time.temporal.b.MONTHS : super.b(aVar);
    }

    @Override // j$.time.temporal.o
    public final j$.time.temporal.m c(j$.time.temporal.m mVar) {
        if (!j$.time.chrono.m.m(mVar).equals(t.c)) {
            throw new RuntimeException("Adjustment only supported on ISO date-time");
        }
        return mVar.h(getValue(), j$.time.temporal.a.MONTH_OF_YEAR);
    }

    @Override // j$.time.temporal.n
    public final int e(j$.time.temporal.q qVar) {
        return qVar == j$.time.temporal.a.MONTH_OF_YEAR ? getValue() : super.e(qVar);
    }

    @Override // j$.time.temporal.n
    public final boolean f(j$.time.temporal.q qVar) {
        return !(qVar instanceof j$.time.temporal.a) ? qVar == null || !qVar.r(this) : qVar != j$.time.temporal.a.MONTH_OF_YEAR;
    }

    @Override // j$.time.temporal.n
    public final long g(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return getValue();
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new RuntimeException(b.a("Unsupported field: ", qVar));
        }
        return qVar.E(this);
    }

    public final int getValue() {
        return ordinal() + 1;
    }

    @Override // j$.time.temporal.n
    public final u j(j$.time.temporal.q qVar) {
        return qVar == j$.time.temporal.a.MONTH_OF_YEAR ? qVar.z() : super.j(qVar);
    }

    public final int r(boolean z) {
        switch (i.a[ordinal()]) {
            case 1:
                return 32;
            case 2:
                return (z ? 1 : 0) + 91;
            case 3:
                return (z ? 1 : 0) + 152;
            case 4:
                return (z ? 1 : 0) + 244;
            case 5:
                return (z ? 1 : 0) + 305;
            case 6:
                return 1;
            case 7:
                return (z ? 1 : 0) + 60;
            case 8:
                return (z ? 1 : 0) + R.styleable.AppCompatTheme_windowFixedHeightMinor;
            case 9:
                return (z ? 1 : 0) + 182;
            case 10:
                return (z ? 1 : 0) + 213;
            case 11:
                return (z ? 1 : 0) + 274;
            default:
                return (z ? 1 : 0) + 335;
        }
    }

    public final int t(boolean z) {
        int i2 = i.a[ordinal()];
        return i2 != 1 ? (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) ? 30 : 31 : z ? 29 : 28;
    }

    public final int z() {
        int i2 = i.a[ordinal()];
        if (i2 != 1) {
            return (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) ? 30 : 31;
        }
        return 29;
    }
}
