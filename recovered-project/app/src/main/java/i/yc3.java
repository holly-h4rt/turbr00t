package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yc3 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final yc3 f16699;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final yc3 f16700;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ yc3[] f16701;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final yc3 f16702;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final yc3 f16703;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final yc3 f16704;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final yc3 f16705;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.yc3] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.yc3] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.yc3] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i.yc3] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, i.yc3] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, i.yc3] */
    static {
        ?? r0 = new Enum("ENQUEUED", 0);
        f16702 = r0;
        ?? r1 = new Enum("RUNNING", 1);
        f16703 = r1;
        ?? r2 = new Enum("SUCCEEDED", 2);
        f16705 = r2;
        ?? r3 = new Enum("FAILED", 3);
        f16704 = r3;
        ?? r4 = new Enum("BLOCKED", 4);
        f16699 = r4;
        ?? r5 = new Enum("CANCELLED", 5);
        f16700 = r5;
        f16701 = new yc3[]{r0, r1, r2, r3, r4, r5};
    }

    public static yc3 valueOf(String str) {
        return (yc3) Enum.valueOf(yc3.class, str);
    }

    public static yc3[] values() {
        return (yc3[]) f16701.clone();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m10139() {
        return this == f16705 || this == f16704 || this == f16700;
    }
}
