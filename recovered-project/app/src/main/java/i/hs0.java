package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hs0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final hs0 f6834;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final hs0 f6835;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ hs0[] f6836;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final hs0 f6837;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.hs0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.hs0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.hs0] */
    static {
        ?? r0 = new Enum("START", 0);
        f6834 = r0;
        ?? r1 = new Enum("CENTER", 1);
        f6835 = r1;
        ?? r2 = new Enum("END", 2);
        f6837 = r2;
        f6836 = new hs0[]{r0, r1, r2};
    }

    public static hs0 valueOf(String str) {
        return (hs0) Enum.valueOf(hs0.class, str);
    }

    public static hs0[] values() {
        return (hs0[]) f6836.clone();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m5927() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return 8388611;
        }
        if (ordinal == 1) {
            return 1;
        }
        if (ordinal == 2) {
            return 8388613;
        }
        jk.m6318("Invalid gravity constant");
        return 0;
    }
}
