package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class f43 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final long f5391 = gl0.m5679(0.0f, 0.0f);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final float f5390 = 3.1415927f;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final float f5392 = 6.2831855f;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static long m5302(float f, float f2) {
        double d = f2;
        return e10.m5039(e10.m5053(gl0.m5679((float) Math.cos(d), (float) Math.sin(d)), f), f5391);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final float m5303(float f, float f2) {
        return ((f % f2) + f2) % f2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final long m5304(float f, float f2) {
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        if (sqrt > 0.0f) {
            return gl0.m5679(f / sqrt, f2 / sqrt);
        }
        jk.m6316("Required distance greater than zero");
        return 0L;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final float m5305(float f, float f2) {
        float atan2 = (float) Math.atan2(f2, f);
        float f3 = f5392;
        return (atan2 + f3) % f3;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final float m5306(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }
}
