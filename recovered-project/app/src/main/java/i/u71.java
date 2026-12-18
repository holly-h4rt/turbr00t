package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u71 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final u71 f14476;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final u71 f14477;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ u71[] f14478;

    /* JADX INFO: Fake field, exist only in values array */
    u71 EF0;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.u71] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.u71] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.u71] */
    static {
        ?? r0 = new Enum("SYNCHRONIZED", 0);
        ?? r1 = new Enum("PUBLICATION", 1);
        f14476 = r1;
        ?? r2 = new Enum("NONE", 2);
        f14477 = r2;
        f14478 = new u71[]{r0, r1, r2};
    }

    public static u71 valueOf(String str) {
        return (u71) Enum.valueOf(u71.class, str);
    }

    public static u71[] values() {
        return (u71[]) f14478.clone();
    }
}
