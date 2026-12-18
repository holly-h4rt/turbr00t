package i;

import acr.browser.lightning.view.Barcode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eh {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f5042;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f5043;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object f5044;

    public eh() {
        this.f5044 = new eh[Barcode.QR_CODE];
        this.f5043 = 0;
        this.f5042 = 0;
    }

    public eh(int i2) {
        this.f5044 = new double[i2 << 1];
        this.f5043 = i2;
        this.f5042 = 0;
    }

    public eh(int i2, int i3) {
        this.f5044 = null;
        this.f5043 = i2;
        int i4 = i3 & 7;
        this.f5042 = i4 == 0 ? 8 : i4;
    }

    public eh(long j) {
        if (j <= 0 || j >= 2147483647L) {
            jk.m6316(f30.m5270(j, "numBits="));
            throw null;
        }
        int i2 = (((int) ((j + 63) >>> 6)) + 1) << 1;
        this.f5043 = i2;
        this.f5044 = new int[i2];
        this.f5042 = i2;
    }

    public eh(eh ehVar, int i2, int i3) {
        this.f5043 = i3 - i2;
        this.f5044 = (double[]) ehVar.f5044;
        this.f5042 = i2 << 1;
    }

    public eh(byte[] bArr) {
        this.f5044 = bArr;
        this.f5042 = 424;
        this.f5043 = bArr.length << 3;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m5132(int i2, double d) {
        ((double[]) this.f5044)[(i2 << 1) + this.f5042] = d;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int m5133(int i2) {
        return (i2 << 1) + this.f5042;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int m5134(int i2) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = this.f5042;
            if (i5 >= this.f5043) {
                break;
            }
            i4 = (i4 << 1) | ((((byte[]) this.f5044)[i5 / 8] >> (7 - (i5 % 8))) & 1);
            i3++;
            this.f5042 = i5 + 1;
        }
        return i4;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public double m5135(int i2) {
        return ((double[]) this.f5044)[(i2 << 1) + this.f5042];
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public void m5136() {
        int i2 = this.f5042;
        int i3 = (this.f5043 + i2) << 1;
        while (i2 < i3) {
            double[] dArr = (double[]) this.f5044;
            double d = dArr[i2];
            int i4 = i2 + 1;
            double d2 = dArr[i4];
            dArr[i2] = (d * d) + ((-d2) * d2);
            dArr[i4] = d * 2.0d * d2;
            i2 += 2;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public void m5137(int i2, double d, double d2) {
        int m5133 = m5133(i2);
        double[] dArr = (double[]) this.f5044;
        dArr[m5133] = d;
        dArr[m5133 + 1] = d2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int m5138(int i2) {
        return (i2 << 1) + this.f5042 + 1;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m5139(int i2, gj0 gj0Var) {
        int m5133 = m5133(i2);
        int m5138 = m5138(i2);
        double[] dArr = (double[]) this.f5044;
        double d = dArr[m5133];
        double d2 = dArr[m5138];
        double d3 = gj0Var.f6204;
        double d4 = gj0Var.f6203;
        dArr[m5133] = (d * d3) + ((-d2) * d4);
        dArr[m5138] = (d * d4) + (d2 * d3);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void m5140(int i2, double d) {
        ((double[]) this.f5044)[(i2 << 1) + this.f5042 + 1] = d;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public void m5141(int i2, gj0 gj0Var) {
        int m5133 = m5133(i2);
        int m5138 = m5138(i2);
        double[] dArr = (double[]) this.f5044;
        double d = dArr[m5133];
        double d2 = dArr[m5138];
        double d3 = -d;
        double d4 = gj0Var.f6203;
        double d5 = gj0Var.f6204;
        dArr[m5133] = (d3 * d4) + (d2 * d5);
        dArr[m5138] = (d3 * d5) + ((-d2) * d4);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public void m5142(eh ehVar) {
        eh ehVar2 = this;
        int i2 = ehVar.f5042;
        double[] dArr = (double[]) ehVar.f5044;
        int i3 = ehVar2.f5042;
        int i4 = (ehVar2.f5043 + i3) << 1;
        while (i3 < i4) {
            double[] dArr2 = (double[]) ehVar2.f5044;
            double d = dArr2[i3];
            int i5 = i3 + 1;
            double d2 = dArr2[i5];
            double d3 = dArr[i2];
            double d4 = dArr[i2 + 1];
            dArr2[i3] = (d * d3) + ((-d2) * d4);
            dArr2[i5] = (d * d4) + (d2 * d3);
            i2 += 2;
            i3 += 2;
            ehVar2 = this;
            dArr = dArr;
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m5143(int i2, gj0 gj0Var) {
        int m5133 = m5133(i2);
        int m5138 = m5138(i2);
        double[] dArr = (double[]) this.f5044;
        double d = dArr[m5133];
        double d2 = dArr[m5138];
        double d3 = gj0Var.f6203;
        double d4 = -d2;
        double d5 = gj0Var.f6204;
        dArr[m5133] = ((-d) * d3) + (d4 * d5);
        dArr[m5138] = (d * d5) + (d4 * d3);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m5144(int i2, gj0 gj0Var) {
        int m5133 = m5133(i2);
        int m5138 = m5138(i2);
        double[] dArr = (double[]) this.f5044;
        double d = dArr[m5133];
        double d2 = dArr[m5138];
        double d3 = gj0Var.f6204;
        double d4 = gj0Var.f6203;
        dArr[m5133] = (d * d3) + (d2 * d4);
        dArr[m5138] = ((-d) * d4) + (d2 * d3);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m5145(eh ehVar) {
        int i2 = ehVar.f5042;
        double[] dArr = (double[]) ehVar.f5044;
        int i3 = this.f5042;
        int i4 = (this.f5043 + i3) << 1;
        while (i3 < i4) {
            double[] dArr2 = (double[]) this.f5044;
            double d = dArr2[i3];
            dArr2[i3] = dArr[i2] * d;
            dArr2[i3 + 1] = d * dArr[i2 + 1];
            i2 += 2;
            i3 += 2;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m5146(eh ehVar) {
        int i2 = this.f5042;
        int i3 = ehVar.f5042;
        double[] dArr = (double[]) ehVar.f5044;
        for (int i4 = 0; i4 < this.f5043; i4++) {
            double[] dArr2 = (double[]) this.f5044;
            double d = dArr2[i2];
            int i5 = i2 + 1;
            double d2 = dArr2[i5];
            int i6 = i3 + 1;
            dArr2[i2] = (dArr[i3] * d) + (dArr[i6] * d2);
            dArr2[i5] = ((-d) * dArr[i6]) + (d2 * dArr[i3]);
            i2 += 2;
            i3 += 2;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public double m5147(int i2) {
        return ((double[]) this.f5044)[(i2 << 1) + this.f5042 + 1];
    }
}
