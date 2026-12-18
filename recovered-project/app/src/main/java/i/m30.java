package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class m30 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final m30 f9336;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final m30 f9337;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ m30[] f9338;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final m30 f9339;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.m30] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.m30] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.m30] */
    static {
        ?? r0 = new Enum("POSITIVE", 0);
        f9336 = r0;
        ?? r1 = new Enum("NEUTRAL", 1);
        f9337 = r1;
        ?? r2 = new Enum("NEGATIVE", 2);
        f9339 = r2;
        f9338 = new m30[]{r0, r1, r2};
    }

    public static m30 valueOf(String str) {
        return (m30) Enum.valueOf(m30.class, str);
    }

    public static m30[] values() {
        return (m30[]) f9338.clone();
    }
}
