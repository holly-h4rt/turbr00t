package j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s implements n {
    public static final s AH;
    public static final /* synthetic */ s[] a;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.time.chrono.s] */
    static {
        ?? r0 = new Enum("AH", 0);
        AH = r0;
        a = new s[]{r0};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) a.clone();
    }

    @Override // j$.time.chrono.n
    public final int getValue() {
        return 1;
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        return qVar == j$.time.temporal.a.ERA ? j$.time.temporal.u.e(1L, 1L) : super.j(qVar);
    }
}
