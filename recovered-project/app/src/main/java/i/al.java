package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class al {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final al f2770;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final al f2771;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ al[] f2772;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final al f2773;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.al, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i.al, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [i.al, java.lang.Enum] */
    static {
        ?? r0 = new Enum("SUSPEND", 0);
        f2770 = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        f2771 = r1;
        ?? r2 = new Enum("DROP_LATEST", 2);
        f2773 = r2;
        f2772 = new al[]{r0, r1, r2};
    }

    public static al valueOf(String str) {
        return (al) Enum.valueOf(al.class, str);
    }

    public static al[] values() {
        return (al[]) f2772.clone();
    }
}
