package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dt0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final dt0 f4602;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final dt0 f4603;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ dt0[] f4604;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final dt0 f4605;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.dt0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.dt0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.dt0] */
    static {
        ?? r0 = new Enum("HEADER_FOOTER", 0);
        f4602 = r0;
        ?? r1 = new Enum("HEADER", 1);
        f4603 = r1;
        ?? r2 = new Enum("FOOTER", 2);
        f4605 = r2;
        f4604 = new dt0[]{r0, r1, r2};
    }

    public static dt0 valueOf(String str) {
        return (dt0) Enum.valueOf(dt0.class, str);
    }

    public static dt0[] values() {
        return (dt0[]) f4604.clone();
    }
}
