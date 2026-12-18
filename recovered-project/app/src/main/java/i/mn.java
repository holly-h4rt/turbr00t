package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mn {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final mn f9706;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final mn f9707;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ mn[] f9708;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.mn] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.mn] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.mn] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i.mn] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, i.mn] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, i.mn] */
    static {
        ?? r0 = new Enum("INTERNAL", 0);
        f9706 = r0;
        ?? r1 = new Enum("USER", 1);
        f9707 = r1;
        f9708 = new mn[]{r0, r1, new Enum("CLIENT", 2), new Enum("NEGATIVE_BUTTON", 3), new Enum("FALLBACK_OPTION", 4), new Enum("MORE_OPTIONS_BUTTON", 5)};
    }

    public static mn valueOf(String str) {
        return (mn) Enum.valueOf(mn.class, str);
    }

    public static mn[] values() {
        return (mn[]) f9708.clone();
    }
}
