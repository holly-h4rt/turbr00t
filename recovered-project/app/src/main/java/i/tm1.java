package i;

import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tm1 implements Comparable {

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final String[] f14178 = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f14179;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f14180;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f14181;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ne0 f14182;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f14184;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public float f14185;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public float f14193;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f14183 = 0;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public float f14194 = Float.NaN;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f14188 = -1;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f14186 = -1;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public float f14187 = Float.NaN;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public jm1 f14191 = null;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public LinkedHashMap f14192 = new LinkedHashMap();

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f14189 = 0;
    public double[] O = new double[18];

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public double[] f14190 = new double[18];

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m9353(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f7 = (float) dArr[i2];
            double d = dArr2[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f4 = f7;
            } else if (i3 == 2) {
                f6 = f7;
            } else if (i3 == 3) {
                f3 = f7;
            } else if (i3 == 4) {
                f5 = f7;
            }
        }
        float f8 = f4 - ((0.0f * f3) / 2.0f);
        float f9 = f6 - ((0.0f * f5) / 2.0f);
        fArr[0] = (((f3 * 1.0f) + f8) * f) + ((1.0f - f) * f8) + 0.0f;
        fArr[1] = (((f5 * 1.0f) + f9) * f2) + ((1.0f - f2) * f9) + 0.0f;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m9354(float f, float f2) {
        return Float.isNaN(f) || Float.isNaN(f2) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f14184, ((tm1) obj).f14184);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m9355(jm1 jm1Var, tm1 tm1Var) {
        double d = (((this.f14181 / 2.0f) + this.f14179) - tm1Var.f14179) - (tm1Var.f14181 / 2.0f);
        double d2 = (((this.f14193 / 2.0f) + this.f14180) - tm1Var.f14180) - (tm1Var.f14193 / 2.0f);
        this.f14191 = jm1Var;
        this.f14179 = (float) Math.hypot(d2, d);
        this.f14180 = (float) (Float.isNaN(this.f14187) ? Math.atan2(d2, d) + 1.5707963267948966d : Math.toRadians(this.f14187));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9356(float f, float f2, float f3, float f4) {
        this.f14179 = f;
        this.f14180 = f2;
        this.f14181 = f3;
        this.f14193 = f4;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9357(androidx.constraintlayout.widget.d dVar) {
        int m9748;
        this.f14182 = ne0.m7539(dVar.f980.f9160);
        lv lvVar = dVar.f980;
        this.f14188 = lvVar.f9158;
        this.f14186 = lvVar.f9165;
        this.f14194 = lvVar.f9164;
        this.f14183 = lvVar.f9159;
        this.f14187 = dVar.f978.f8650;
        for (String str : dVar.f981.keySet()) {
            ev evVar = (ev) dVar.f981.get(str);
            if (evVar != null && (m9748 = vs1.m9748(evVar.f5222)) != 4 && m9748 != 5 && m9748 != 7) {
                this.f14192.put(str, evVar);
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9358(double d, int[] iArr, double[] dArr, float[] fArr, int i2) {
        float f = this.f14179;
        float f2 = this.f14180;
        float f3 = this.f14181;
        float f4 = this.f14193;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            float f5 = (float) dArr[i3];
            int i4 = iArr[i3];
            if (i4 == 1) {
                f = f5;
            } else if (i4 == 2) {
                f2 = f5;
            } else if (i4 == 3) {
                f3 = f5;
            } else if (i4 == 4) {
                f4 = f5;
            }
        }
        jm1 jm1Var = this.f14191;
        if (jm1Var != null) {
            float[] fArr2 = new float[2];
            jm1Var.m6342(d, fArr2, new float[2]);
            float f6 = fArr2[0];
            float f7 = fArr2[1];
            double d2 = f;
            double d3 = f2;
            double sin = Math.sin(d3) * d2;
            f2 = (float) ((f7 - (Math.cos(d3) * d2)) - (f4 / 2.0f));
            f = (float) ((sin + f6) - (f3 / 2.0f));
        }
        fArr[i2] = (f3 / 2.0f) + f + 0.0f;
        fArr[i2 + 1] = (f4 / 2.0f) + f2 + 0.0f;
    }
}
