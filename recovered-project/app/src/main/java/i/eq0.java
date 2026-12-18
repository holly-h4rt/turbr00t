package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final eq0 f5177;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ eq0[] f5178;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final eq0 f5179;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final eq0 f5180;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final eq0 f5181;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final eq0 f5182;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.eq0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i.eq0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [i.eq0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [i.eq0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [i.eq0, java.lang.Enum] */
    static {
        ?? r0 = new Enum("ON_CONFIGURE", 0);
        f5179 = r0;
        ?? r1 = new Enum("ON_CREATE", 1);
        f5180 = r1;
        ?? r2 = new Enum("ON_UPGRADE", 2);
        f5182 = r2;
        ?? r3 = new Enum("ON_DOWNGRADE", 3);
        f5181 = r3;
        ?? r4 = new Enum("ON_OPEN", 4);
        f5177 = r4;
        f5178 = new eq0[]{r0, r1, r2, r3, r4};
    }

    public static eq0 valueOf(String str) {
        return (eq0) Enum.valueOf(eq0.class, str);
    }

    public static eq0[] values() {
        return (eq0[]) f5178.clone();
    }
}
