package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wx {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ wx[] f15925;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final wx f15926;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final wx f15927;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final wx f15928;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final wx f15929;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.wx] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.wx] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.wx] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i.wx] */
    static {
        ?? r0 = new Enum("DEFAULT", 0);
        f15926 = r0;
        ?? r1 = new Enum("LAZY", 1);
        f15927 = r1;
        ?? r2 = new Enum("ATOMIC", 2);
        f15929 = r2;
        ?? r3 = new Enum("UNDISPATCHED", 3);
        f15928 = r3;
        f15925 = new wx[]{r0, r1, r2, r3};
    }

    public static wx valueOf(String str) {
        return (wx) Enum.valueOf(wx.class, str);
    }

    public static wx[] values() {
        return (wx[]) f15925.clone();
    }
}
