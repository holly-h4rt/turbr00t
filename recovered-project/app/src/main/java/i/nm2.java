package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nm2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final nm2 f10307;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final nm2 f10308;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ nm2[] f10309;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.nm2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i.nm2, java.lang.Enum] */
    static {
        ?? r0 = new Enum("LIGHT", 0);
        f10307 = r0;
        ?? r1 = new Enum("DARK", 1);
        f10308 = r1;
        f10309 = new nm2[]{r0, r1};
    }

    public static nm2 valueOf(String str) {
        return (nm2) Enum.valueOf(nm2.class, str);
    }

    public static nm2[] values() {
        return (nm2[]) f10309.clone();
    }
}
