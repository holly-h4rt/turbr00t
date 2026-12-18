package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v {
    public static final v FULL;
    public static final v FULL_STANDALONE;
    public static final v NARROW;
    public static final v NARROW_STANDALONE;
    public static final v SHORT;
    public static final v SHORT_STANDALONE;
    public static final /* synthetic */ v[] a;

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [j$.time.format.v, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [j$.time.format.v, java.lang.Enum] */
    static {
        ?? r0 = new Enum("FULL", 0);
        FULL = r0;
        ?? r1 = new Enum("FULL_STANDALONE", 1);
        FULL_STANDALONE = r1;
        ?? r2 = new Enum("SHORT", 2);
        SHORT = r2;
        ?? r3 = new Enum("SHORT_STANDALONE", 3);
        SHORT_STANDALONE = r3;
        ?? r4 = new Enum("NARROW", 4);
        NARROW = r4;
        ?? r5 = new Enum("NARROW_STANDALONE", 5);
        NARROW_STANDALONE = r5;
        a = new v[]{r0, r1, r2, r3, r4, r5};
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) a.clone();
    }
}
