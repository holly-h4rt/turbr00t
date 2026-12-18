package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m41 extends z {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ int f9353;

    @Override // i.z
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final long mo7152() {
        return this.f9353 != 0 ? 2139095040L : 9218868437227405312L;
    }

    @Override // i.z
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final long mo7153() {
        return this.f9353 != 0 ? -8388608L : -4503599627370496L;
    }

    @Override // i.z
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final long mo7154(CharSequence charSequence, int i2, boolean z, long j, int i3, boolean z2, int i4) {
        double d;
        float f;
        if (this.f9353 == 0) {
            int i5 = z2 ? i4 : i3;
            if (-1022 > i5 || i5 > 1023) {
                d = Double.NaN;
            } else {
                d = Math.scalb(1.0d, i5) * Math.abs(j);
                if (z) {
                    d = -d;
                }
            }
            if (Double.isNaN(d)) {
                d = Double.parseDouble(charSequence.subSequence(0, i2).toString());
            }
            return Double.doubleToRawLongBits(d);
        }
        if (z2) {
            i3 = i4;
        }
        if (-126 > i3 || i3 > 127) {
            f = Float.NaN;
        } else {
            f = Math.scalb(1.0f, i3) * Math.abs((float) j);
            if (z) {
                f = -f;
            }
        }
        if (Float.isNaN(f)) {
            f = Float.parseFloat(charSequence.subSequence(0, i2).toString());
        }
        return Float.floatToRawIntBits(f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002f, code lost:
    
        if (r8 == r5) goto L22;
     */
    @Override // i.z
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo7155(CharSequence charSequence, int i2, boolean z, long j, int i3, boolean z2, int i4) {
        double m8590;
        float m10007;
        if (this.f9353 != 0) {
            if (j == 0) {
                m10007 = z ? -0.0f : 0.0f;
            } else if (z2) {
                if (-45 <= i4 && i4 <= 38) {
                    m10007 = y21.m10007(z, j, i4);
                    float m100072 = y21.m10007(z, j + 1, i4);
                    if (!Float.isNaN(m10007)) {
                    }
                }
                m10007 = Float.NaN;
            } else {
                if (-45 <= i3 && i3 <= 38) {
                    m10007 = y21.m10007(z, j, i3);
                }
                m10007 = Float.NaN;
            }
            if (Float.isNaN(m10007)) {
                m10007 = Float.parseFloat(charSequence.subSequence(0, i2).toString());
            }
            return Float.floatToRawIntBits(m10007);
        }
        if (j == 0) {
            m8590 = z ? -0.0d : 0.0d;
        } else if (z2) {
            if (-325 <= i4 && i4 <= 308) {
                double m85902 = qk0.m8590(z, j, i4);
                double m85903 = qk0.m8590(z, j + 1, i4);
                if (!Double.isNaN(m85902) && m85903 == m85902) {
                    m8590 = m85902;
                }
            }
            m8590 = Double.NaN;
        } else {
            if (-325 <= i3 && i3 <= 308) {
                m8590 = qk0.m8590(z, j, i3);
            }
            m8590 = Double.NaN;
        }
        if (Double.isNaN(m8590)) {
            m8590 = Double.parseDouble(charSequence.subSequence(0, i2).toString());
        }
        return Double.doubleToRawLongBits(m8590);
    }

    @Override // i.z
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final long mo7156() {
        return this.f9353 != 0 ? 2143289344L : 9221120237041090560L;
    }
}
