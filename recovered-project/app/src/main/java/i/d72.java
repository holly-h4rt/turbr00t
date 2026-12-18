package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d72 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final long f4258;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final float f4259;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final long f4260;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public long f4261;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final float f4262;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final float f4263;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long f4264;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final long f4265;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final long f4266;

    public d72(long j, long j2, long j3, hx hxVar) {
        this.f4265 = j;
        this.f4264 = j2;
        this.f4266 = j3;
        long m5019 = e10.m5019(e10.m5047(j, j2));
        this.f4260 = m5019;
        long m50192 = e10.m5019(e10.m5047(j3, j2));
        this.f4258 = m50192;
        float f = hxVar.f6906;
        this.f4259 = f;
        this.f4262 = hxVar.f6905;
        float m5031 = e10.m5031(m5019, m50192);
        float f2 = f43.f5390;
        float sqrt = (float) Math.sqrt(1.0f - (m5031 * m5031));
        this.f4263 = ((double) sqrt) > 0.001d ? ((m5031 + 1.0f) * f) / sqrt : 0.0f;
        this.f4261 = gl0.m5679(0.0f, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00bb  */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static py m4780(float f, float f2, long j, long j2, long j3, long j4, long j5, float f3) {
        gl0 gl0Var;
        long m5019 = e10.m5019(e10.m5047(j2, j));
        long m5039 = e10.m5039(j, e10.m5053(e10.m5053(m5019, f), 1.0f + f2));
        long m5030 = e10.m5030(e10.m5039(j3, j4), 2.0f);
        long m5679 = gl0.m5679(f43.m5306(e10.m5023(j3), e10.m5023(m5030), f2), f43.m5306(e10.m5017(j3), e10.m5017(m5030), f2));
        long m50392 = e10.m5039(j5, e10.m5053(f43.m5304(e10.m5023(m5679) - e10.m5023(j5), e10.m5017(m5679) - e10.m5017(j5)), f3));
        long m5047 = e10.m5047(m50392, j5);
        long m56792 = gl0.m5679(-e10.m5017(m5047), e10.m5023(m5047));
        long m56793 = gl0.m5679(-e10.m5017(m56792), e10.m5023(m56792));
        float m5031 = e10.m5031(m5019, m56793);
        if (Math.abs(m5031) >= 1.0E-4f) {
            float m50312 = e10.m5031(e10.m5047(m50392, j2), m56793);
            if (Math.abs(m5031) >= Math.abs(m50312) * 1.0E-4f) {
                gl0Var = new gl0(e10.m5039(j2, e10.m5053(m5019, m50312 / m5031)));
                long j6 = gl0Var == null ? gl0Var.f6234 : j3;
                long m50302 = e10.m5030(e10.m5039(m5039, e10.m5053(j6, 2.0f)), 3.0f);
                return new py(new float[]{e10.m5023(m5039), e10.m5017(m5039), e10.m5023(m50302), e10.m5017(m50302), e10.m5023(j6), e10.m5017(j6), e10.m5023(m50392), e10.m5017(m50392)});
            }
        }
        gl0Var = null;
        if (gl0Var == null) {
        }
        long m503022 = e10.m5030(e10.m5039(m5039, e10.m5053(j6, 2.0f)), 3.0f);
        return new py(new float[]{e10.m5023(m5039), e10.m5017(m5039), e10.m5023(m503022), e10.m5017(m503022), e10.m5023(j6), e10.m5017(j6), e10.m5023(m50392), e10.m5017(m50392)});
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float m4781(float f) {
        float m4782 = m4782();
        float f2 = this.f4262;
        if (f > m4782) {
            return f2;
        }
        float f3 = this.f4263;
        if (f > f3) {
            return ((f - f3) * f2) / (m4782() - f3);
        }
        return 0.0f;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float m4782() {
        return (this.f4262 + 1.0f) * this.f4263;
    }
}
