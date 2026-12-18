package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gc {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final gc f6090;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final gc f6091;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ gc[] f6092;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.gc, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i.gc, java.lang.Enum] */
    static {
        ?? r0 = new Enum("EXPONENTIAL", 0);
        f6090 = r0;
        ?? r1 = new Enum("LINEAR", 1);
        f6091 = r1;
        f6092 = new gc[]{r0, r1};
    }

    public static gc valueOf(String str) {
        return (gc) Enum.valueOf(gc.class, str);
    }

    public static gc[] values() {
        return (gc[]) f6092.clone();
    }
}
