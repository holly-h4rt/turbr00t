package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cm {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final cm f3782;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final cm f3783;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ cm[] f3784;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.cm] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.cm] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.cm] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i.cm] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, i.cm] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, i.cm] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, i.cm] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, i.cm] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, i.cm] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, i.cm] */
    static {
        ?? r0 = new Enum("all", 0);
        f3782 = r0;
        ?? r1 = new Enum("aural", 1);
        ?? r2 = new Enum("braille", 2);
        ?? r3 = new Enum("embossed", 3);
        ?? r4 = new Enum("handheld", 4);
        ?? r5 = new Enum("print", 5);
        ?? r6 = new Enum("projection", 6);
        ?? r7 = new Enum("screen", 7);
        f3783 = r7;
        f3784 = new cm[]{r0, r1, r2, r3, r4, r5, r6, r7, new Enum("tty", 8), new Enum("tv", 9)};
    }

    public static cm valueOf(String str) {
        return (cm) Enum.valueOf(cm.class, str);
    }

    public static cm[] values() {
        return (cm[]) f3784.clone();
    }
}
