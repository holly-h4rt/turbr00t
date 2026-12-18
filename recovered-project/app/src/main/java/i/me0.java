package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class me0 extends ne0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final double f9568;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final double f9569;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final double f9570;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final double f9571;

    public me0(String str) {
        super(0);
        this.f10221 = str;
        int indexOf = str.indexOf(40);
        int indexOf2 = str.indexOf(44, indexOf);
        this.f9568 = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
        int i2 = indexOf2 + 1;
        int indexOf3 = str.indexOf(44, i2);
        this.f9569 = Double.parseDouble(str.substring(i2, indexOf3).trim());
        int i3 = indexOf3 + 1;
        int indexOf4 = str.indexOf(44, i3);
        this.f9570 = Double.parseDouble(str.substring(i3, indexOf4).trim());
        int i4 = indexOf4 + 1;
        this.f9571 = Double.parseDouble(str.substring(i4, str.indexOf(41, i4)).trim());
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final double m7212(double d) {
        double d2 = 1.0d - d;
        double d3 = 3.0d * d2;
        double d4 = d2 * d3 * d;
        double d5 = d3 * d * d;
        return (this.f9570 * d5) + (this.f9568 * d4) + (d * d * d);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final double m7213(double d) {
        double d2 = 1.0d - d;
        double d3 = 3.0d * d2;
        double d4 = d2 * d3 * d;
        double d5 = d3 * d * d;
        return (this.f9571 * d5) + (this.f9569 * d4) + (d * d * d);
    }

    @Override // i.ne0
    /* renamed from: ۦۖۨ */
    public final double mo5150(double d) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        if (d >= 1.0d) {
            return 1.0d;
        }
        double d2 = 0.5d;
        double d3 = 0.5d;
        while (d2 > 0.01d) {
            d2 *= 0.5d;
            d3 = m7212(d3) < d ? d3 + d2 : d3 - d2;
        }
        double d4 = d3 - d2;
        double m7212 = m7212(d4);
        double d5 = d3 + d2;
        double m72122 = m7212(d5);
        double m7213 = m7213(d4);
        return m7213 + (((d - m7212) * (m7213(d5) - m7213)) / (m72122 - m7212));
    }

    @Override // i.ne0
    /* renamed from: ۦۖ۬ */
    public final double mo5151(double d) {
        double d2 = 0.5d;
        double d3 = 0.5d;
        while (d2 > 1.0E-4d) {
            d2 *= 0.5d;
            d3 = m7212(d3) < d ? d3 + d2 : d3 - d2;
        }
        double d4 = d3 - d2;
        double d5 = d3 + d2;
        return (m7213(d5) - m7213(d4)) / (m7212(d5) - m7212(d4));
    }
}
