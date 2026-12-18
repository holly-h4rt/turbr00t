package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lr1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final lr1 f9095;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final lr1 f9096;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ lr1[] f9097;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final lr1 f9098;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.lr1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.lr1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.lr1] */
    static {
        ?? r0 = new Enum("NO_OP", 0);
        f9095 = r0;
        ?? r1 = new Enum("ADD", 1);
        f9096 = r1;
        ?? r2 = new Enum("REMOVE", 2);
        f9098 = r2;
        f9097 = new lr1[]{r0, r1, r2};
    }

    public static lr1 valueOf(String str) {
        return (lr1) Enum.valueOf(lr1.class, str);
    }

    public static lr1[] values() {
        return (lr1[]) f9097.clone();
    }
}
