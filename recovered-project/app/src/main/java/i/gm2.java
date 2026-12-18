package i;

import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class gm2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final long f6248;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final p12 f6249;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final int f6250;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final long f6251;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f6252;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final int f6253;

    static {
        String str;
        int i2 = kl2.f8456;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f6252 = str;
        f6251 = ji.m6288(100000L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.resolution.ns");
        int i3 = kl2.f8456;
        if (i3 < 2) {
            i3 = 2;
        }
        f6253 = ji.m6281(i3, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f6250 = ji.m6281(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f6248 = TimeUnit.SECONDS.toNanos(ji.m6288(60L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.keep.alive.sec"));
        f6249 = p12.f11455;
    }
}
