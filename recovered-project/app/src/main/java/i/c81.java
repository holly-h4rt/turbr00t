package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c81 {
    private static final /* synthetic */ pg0 $ENTRIES;
    private static final /* synthetic */ c81[] $VALUES;
    public static final a81 Companion;
    public static final c81 ON_ANY;
    public static final c81 ON_CREATE;
    public static final c81 ON_DESTROY;
    public static final c81 ON_PAUSE;
    public static final c81 ON_RESUME;
    public static final c81 ON_START;
    public static final c81 ON_STOP;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, i.c81] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, i.a81] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, i.c81] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, i.c81] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, i.c81] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, i.c81] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, i.c81] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, i.c81] */
    static {
        ?? r0 = new Enum("ON_CREATE", 0);
        ON_CREATE = r0;
        ?? r1 = new Enum("ON_START", 1);
        ON_START = r1;
        ?? r2 = new Enum("ON_RESUME", 2);
        ON_RESUME = r2;
        ?? r3 = new Enum("ON_PAUSE", 3);
        ON_PAUSE = r3;
        ?? r4 = new Enum("ON_STOP", 4);
        ON_STOP = r4;
        ?? r5 = new Enum("ON_DESTROY", 5);
        ON_DESTROY = r5;
        ?? r6 = new Enum("ON_ANY", 6);
        ON_ANY = r6;
        c81[] c81VarArr = {r0, r1, r2, r3, r4, r5, r6};
        $VALUES = c81VarArr;
        $ENTRIES = new qg0(c81VarArr);
        Companion = new Object();
    }

    public static c81 valueOf(String str) {
        return (c81) Enum.valueOf(c81.class, str);
    }

    public static c81[] values() {
        return (c81[]) $VALUES.clone();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final d81 m3932() {
        switch (b81.f3064[ordinal()]) {
            case 1:
            case 2:
                return d81.f4276;
            case 3:
            case 4:
                return d81.f4275;
            case 5:
                return d81.f4271;
            case 6:
                return d81.f4273;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                jw0.m6365();
                return null;
        }
    }
}
