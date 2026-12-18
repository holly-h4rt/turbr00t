package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f6 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float f5407;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public float f5408;

    public f6(float f, float f2) {
        this.f5408 = f;
        this.f5407 = f2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public float m5310(py pyVar) {
        pyVar.getClass();
        float m8286 = pyVar.m8286();
        float f = this.f5408;
        float m8285 = pyVar.m8285();
        float f2 = this.f5407;
        float m5305 = f43.m5305(m8286 - f, m8285 - f2);
        float[] fArr = pyVar.f11894;
        float m53052 = m5305 - f43.m5305(fArr[0] - f, fArr[1] - f2);
        float f3 = f43.f5392;
        float m5303 = f43.m5303(m53052, f3);
        if (m5303 > f3 - 1.0E-4f) {
            return 0.0f;
        }
        return m5303;
    }
}
