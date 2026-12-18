package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mk0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final /* synthetic */ mk0[] f9676;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final mk0 f9677;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final mk0 f9678;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final mk0 f9679;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final mk0 f9680;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.mk0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i.mk0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [i.mk0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [i.mk0, java.lang.Enum] */
    static {
        ?? r0 = new Enum("NONE", 0);
        f9677 = r0;
        ?? r1 = new Enum("FINGERPRINT", 1);
        f9678 = r1;
        ?? r2 = new Enum("FINGERPRINT_ERROR", 2);
        f9680 = r2;
        ?? r3 = new Enum("FINGERPRINT_AUTHENTICATED", 3);
        f9679 = r3;
        f9676 = new mk0[]{r0, r1, r2, r3};
    }

    public static mk0 valueOf(String str) {
        return (mk0) Enum.valueOf(mk0.class, str);
    }

    public static mk0[] values() {
        return (mk0[]) f9676.clone();
    }
}
