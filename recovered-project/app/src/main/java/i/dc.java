package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dc {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public long f4332;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public long f4333;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f4334;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f4335;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public long f4336;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f4337;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f4338;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f4339;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float f4340;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float m4807(long j) {
        long j2 = this.f4332;
        if (j < j2) {
            return 0.0f;
        }
        long j3 = this.f4336;
        if (j3 < 0 || j < j3) {
            return ka1.m6487(((float) (j - j2)) / this.f4339, 0.0f, 1.0f) * 0.5f;
        }
        float f = this.f4337;
        return (ka1.m6487(((float) (j - j3)) / this.f4335, 0.0f, 1.0f) * f) + (1.0f - f);
    }
}
