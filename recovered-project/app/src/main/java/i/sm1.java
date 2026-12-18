package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sm1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ sm1[] f13537;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final sm1 f13538;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final sm1 f13539;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final sm1 f13540;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final sm1 f13541;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.sm1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.sm1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.sm1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i.sm1] */
    static {
        ?? r0 = new Enum("UNDEFINED", 0);
        f13538 = r0;
        ?? r1 = new Enum("SETUP", 1);
        f13539 = r1;
        ?? r2 = new Enum("MOVING", 2);
        f13541 = r2;
        ?? r3 = new Enum("FINISHED", 3);
        f13540 = r3;
        f13537 = new sm1[]{r0, r1, r2, r3};
    }

    public static sm1 valueOf(String str) {
        return (sm1) Enum.valueOf(sm1.class, str);
    }

    public static sm1[] values() {
        return (sm1[]) f13537.clone();
    }
}
