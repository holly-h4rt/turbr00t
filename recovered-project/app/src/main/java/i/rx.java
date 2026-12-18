package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rx {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final rx f13122;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ rx[] f13123;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final rx f13124;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final rx f13125;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final rx f13126;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final rx f13127;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.rx] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.rx] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.rx] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i.rx] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, i.rx] */
    static {
        ?? r0 = new Enum("CPU_ACQUIRED", 0);
        f13124 = r0;
        ?? r1 = new Enum("BLOCKING", 1);
        f13125 = r1;
        ?? r2 = new Enum("PARKING", 2);
        f13127 = r2;
        ?? r3 = new Enum("DORMANT", 3);
        f13126 = r3;
        ?? r4 = new Enum("TERMINATED", 4);
        f13122 = r4;
        f13123 = new rx[]{r0, r1, r2, r3, r4};
    }

    public static rx valueOf(String str) {
        return (rx) Enum.valueOf(rx.class, str);
    }

    public static rx[] values() {
        return (rx[]) f13123.clone();
    }
}
