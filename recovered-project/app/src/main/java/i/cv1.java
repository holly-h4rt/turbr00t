package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cv1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final cv1 f3893;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final cv1 f3894;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ cv1[] f3895;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final cv1 f3896;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.cv1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.cv1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.cv1] */
    static {
        ?? r0 = new Enum("GRANTED", 0);
        f3893 = r0;
        ?? r1 = new Enum("DENIED", 1);
        f3894 = r1;
        ?? r2 = new Enum("NOT_FOUND", 2);
        f3896 = r2;
        f3895 = new cv1[]{r0, r1, r2};
    }

    public static cv1 valueOf(String str) {
        return (cv1) Enum.valueOf(cv1.class, str);
    }

    public static cv1[] values() {
        return (cv1[]) f3895.clone();
    }
}
