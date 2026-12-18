package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class d81 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final d81 f4271;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ d81[] f4272;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final d81 f4273;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final d81 f4274;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final d81 f4275;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final d81 f4276;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.d81] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.d81] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.d81] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i.d81] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, i.d81] */
    static {
        ?? r0 = new Enum("DESTROYED", 0);
        f4273 = r0;
        ?? r1 = new Enum("INITIALIZED", 1);
        f4274 = r1;
        ?? r2 = new Enum("CREATED", 2);
        f4276 = r2;
        ?? r3 = new Enum("STARTED", 3);
        f4275 = r3;
        ?? r4 = new Enum("RESUMED", 4);
        f4271 = r4;
        f4272 = new d81[]{r0, r1, r2, r3, r4};
    }

    public static d81 valueOf(String str) {
        return (d81) Enum.valueOf(d81.class, str);
    }

    public static d81[] values() {
        return (d81[]) f4272.clone();
    }
}
