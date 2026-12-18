package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u {
    public static final u ALWAYS;
    public static final u EXCEEDS_PAD;
    public static final u NEVER;
    public static final u NORMAL;
    public static final u NOT_NEGATIVE;
    public static final /* synthetic */ u[] a;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, j$.time.format.u] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, j$.time.format.u] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, j$.time.format.u] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, j$.time.format.u] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, j$.time.format.u] */
    static {
        ?? r0 = new Enum("NORMAL", 0);
        NORMAL = r0;
        ?? r1 = new Enum("ALWAYS", 1);
        ALWAYS = r1;
        ?? r2 = new Enum("NEVER", 2);
        NEVER = r2;
        ?? r3 = new Enum("NOT_NEGATIVE", 3);
        NOT_NEGATIVE = r3;
        ?? r4 = new Enum("EXCEEDS_PAD", 4);
        EXCEEDS_PAD = r4;
        a = new u[]{r0, r1, r2, r3, r4};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) a.clone();
    }
}
