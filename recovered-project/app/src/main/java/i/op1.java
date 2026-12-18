package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class op1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final op1 f10835;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final op1 f10836;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ op1[] f10837;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final op1 f10838;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final op1 f10839;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final op1 f10840;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final op1 f10841;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.op1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.op1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.op1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i.op1] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, i.op1] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, i.op1] */
    static {
        ?? r0 = new Enum("NOT_REQUIRED", 0);
        f10838 = r0;
        ?? r1 = new Enum("CONNECTED", 1);
        f10839 = r1;
        ?? r2 = new Enum("UNMETERED", 2);
        f10841 = r2;
        ?? r3 = new Enum("NOT_ROAMING", 3);
        f10840 = r3;
        ?? r4 = new Enum("METERED", 4);
        f10835 = r4;
        ?? r5 = new Enum("TEMPORARILY_UNMETERED", 5);
        f10836 = r5;
        f10837 = new op1[]{r0, r1, r2, r3, r4, r5};
    }

    public static op1 valueOf(String str) {
        return (op1) Enum.valueOf(op1.class, str);
    }

    public static op1[] values() {
        return (op1[]) f10837.clone();
    }
}
