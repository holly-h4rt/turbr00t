package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class x22 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final x22 f16037;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final /* synthetic */ x22[] f16038;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.x22] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.x22] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.x22] */
    static {
        ?? r0 = new Enum("ALLOW", 0);
        f16037 = r0;
        f16038 = new x22[]{r0, new Enum("PREVENT_WHEN_EMPTY", 1), new Enum("PREVENT", 2)};
    }

    public static x22 valueOf(String str) {
        return (x22) Enum.valueOf(x22.class, str);
    }

    public static x22[] values() {
        return (x22[]) f16038.clone();
    }
}
