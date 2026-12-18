package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class u5 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final boolean f14443;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Class f14444;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f14444 = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f14443 = cls2 != null;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m9447() {
        return (f14444 == null || f14443) ? false : true;
    }
}
