package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uh0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ uh0[] f14692;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final uh0 f14693;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final uh0 f14694;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final uh0 f14695;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final uh0 f14696;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.uh0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.uh0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.uh0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i.uh0] */
    static {
        ?? r0 = new Enum("REPLACE", 0);
        f14693 = r0;
        ?? r1 = new Enum("KEEP", 1);
        f14694 = r1;
        ?? r2 = new Enum("APPEND", 2);
        f14696 = r2;
        ?? r3 = new Enum("APPEND_OR_REPLACE", 3);
        f14695 = r3;
        f14692 = new uh0[]{r0, r1, r2, r3};
    }

    public static uh0 valueOf(String str) {
        return (uh0) Enum.valueOf(uh0.class, str);
    }

    public static uh0[] values() {
        return (uh0[]) f14692.clone();
    }
}
