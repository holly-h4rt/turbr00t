package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ls2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final ls2 f9138;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final ls2 f9139;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ ls2[] f9140;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.ls2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.ls2] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.ls2] */
    static {
        ?? r0 = new Enum("DEFERRED", 0);
        f9138 = r0;
        ?? r1 = new Enum("IMMEDIATE", 1);
        f9139 = r1;
        f9140 = new ls2[]{r0, r1, new Enum("EXCLUSIVE", 2)};
    }

    public static ls2 valueOf(String str) {
        return (ls2) Enum.valueOf(ls2.class, str);
    }

    public static ls2[] values() {
        return (ls2[]) f9140.clone();
    }
}
