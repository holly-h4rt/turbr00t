package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yi2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final yi2 f16770;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final yi2 f16771;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ yi2[] f16772;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final yi2 f16773;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.yi2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i.yi2, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [i.yi2, java.lang.Enum] */
    static {
        ?? r0 = new Enum("LENIENT", 0);
        f16770 = r0;
        ?? r1 = new Enum("LEGACY_STRICT", 1);
        f16771 = r1;
        ?? r2 = new Enum("STRICT", 2);
        f16773 = r2;
        f16772 = new yi2[]{r0, r1, r2};
    }

    public static yi2 valueOf(String str) {
        return (yi2) Enum.valueOf(yi2.class, str);
    }

    public static yi2[] values() {
        return (yi2[]) f16772.clone();
    }
}
