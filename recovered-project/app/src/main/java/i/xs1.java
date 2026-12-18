package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xs1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final xs1 f16376;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final xs1 f16377;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ xs1[] f16378;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.xs1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.xs1] */
    static {
        ?? r0 = new Enum("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        f16376 = r0;
        ?? r1 = new Enum("DROP_WORK_REQUEST", 1);
        f16377 = r1;
        f16378 = new xs1[]{r0, r1};
    }

    public static xs1 valueOf(String str) {
        return (xs1) Enum.valueOf(xs1.class, str);
    }

    public static xs1[] values() {
        return (xs1[]) f16378.clone();
    }
}
