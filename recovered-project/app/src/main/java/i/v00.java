package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v00 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final v00 f14937;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final v00 f14938;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ v00[] f14939;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final v00 f14940;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.v00] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.v00] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.v00] */
    static {
        ?? r0 = new Enum("SESSION_SETTING", 0);
        f14937 = r0;
        ?? r1 = new Enum("SESSION_DATA", 1);
        f14938 = r1;
        ?? r2 = new Enum("BOTH", 2);
        f14940 = r2;
        f14939 = new v00[]{r0, r1, r2};
    }

    public static v00 valueOf(String str) {
        return (v00) Enum.valueOf(v00.class, str);
    }

    public static v00[] values() {
        return (v00[]) f14939.clone();
    }
}
