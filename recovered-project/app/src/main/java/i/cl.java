package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class cl {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final ThreadLocal f3773;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final fd1 f3774;

    static {
        boolean z;
        try {
            z = "true".equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers"));
        } catch (SecurityException unused) {
            z = false;
        }
        f3774 = z ? pm2.f11758 : null;
        f3773 = new ThreadLocal();
    }
}
