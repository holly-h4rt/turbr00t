package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ux {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final ux f14912;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final /* synthetic */ ux[] f14913;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.ux] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.ux] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.ux] */
    static {
        ?? r0 = new Enum("COROUTINE_SUSPENDED", 0);
        f14912 = r0;
        f14913 = new ux[]{r0, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
    }

    public static ux valueOf(String str) {
        return (ux) Enum.valueOf(ux.class, str);
    }

    public static ux[] values() {
        return (ux[]) f14913.clone();
    }
}
