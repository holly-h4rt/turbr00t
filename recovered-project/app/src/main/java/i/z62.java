package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z62 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final z62 f17162;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final z62 f17163;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ z62[] f17164;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final z62 f17165;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.z62] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.z62] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.z62] */
    static {
        ?? r0 = new Enum("AUTOMATIC", 0);
        f17162 = r0;
        ?? r1 = new Enum("TRUNCATE", 1);
        f17163 = r1;
        ?? r2 = new Enum("WRITE_AHEAD_LOGGING", 2);
        f17165 = r2;
        f17164 = new z62[]{r0, r1, r2};
    }

    public static z62 valueOf(String str) {
        return (z62) Enum.valueOf(z62.class, str);
    }

    public static z62[] values() {
        return (z62[]) f17164.clone();
    }
}
