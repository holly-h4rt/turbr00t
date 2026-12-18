package i;

import java.math.BigInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class hj0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final double f6670 = 0.7071067811865475d;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final double f6671 = 0.7071067811865476d;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static volatile eh[] f6672 = new eh[20];

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static volatile eh[] f6669 = new eh[20];

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static BigInteger m5838(BigInteger bigInteger, BigInteger bigInteger2) {
        eh m5839;
        eh m58392;
        if (bigInteger2.signum() != 0 && bigInteger.signum() != 0) {
            if (bigInteger2 != bigInteger) {
                int bitLength = bigInteger.bitLength();
                int bitLength2 = bigInteger2.bitLength();
                if (bitLength + bitLength2 > 2147483648L) {
                    throw new ArithmeticException("BigInteger would overflow supported range");
                }
                if (bitLength <= 1920 || bitLength2 <= 1920 || (bitLength <= 33220 && bitLength2 <= 33220)) {
                    return bigInteger.multiply(bigInteger2);
                }
                int signum = bigInteger2.signum() * bigInteger.signum();
                if (bigInteger.signum() < 0) {
                    bigInteger = bigInteger.negate();
                }
                byte[] byteArray = bigInteger.toByteArray();
                if (bigInteger2.signum() < 0) {
                    bigInteger2 = bigInteger2.negate();
                }
                byte[] byteArray2 = bigInteger2.toByteArray();
                int max = Math.max(byteArray.length, byteArray2.length) << 3;
                int m5848 = m5848(max);
                int i2 = ((max + m5848) - 1) / m5848;
                int i3 = i2 + 1;
                int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i2);
                int i4 = 32 - numberOfLeadingZeros;
                int i5 = 1 << i4;
                int i6 = (i5 * 3) / 4;
                if (i3 >= i6 || i4 <= 3) {
                    eh[] m5845 = m5845(i4);
                    m5839 = m5839(byteArray, i5, m5848);
                    m5839.m5145(m5845[i4]);
                    m5849(m5839, m5845);
                    eh m58393 = m5839(byteArray2, i5, m5848);
                    m58393.m5145(m5845[i4]);
                    m5849(m58393, m5845);
                    m5839.m5142(m58393);
                    m5843(m5839, m5845);
                    m5839.m5146(m5845[i4]);
                } else {
                    int i7 = 30 - numberOfLeadingZeros;
                    eh[] m58452 = m5845(i7);
                    eh m5846 = m5846(i7);
                    eh m58462 = m5846(28 - numberOfLeadingZeros);
                    m5839 = m5839(byteArray, i6, m5848);
                    m5839.m5145(m5846);
                    m5840(m5839, m58452, m58462);
                    eh m58394 = m5839(byteArray2, i6, m5848);
                    m58394.m5145(m5846);
                    m5840(m58394, m58452, m58462);
                    m5839.m5142(m58394);
                    m5844(m5839, m58452, m58462);
                    m5839.m5146(m5846);
                }
                return m5841(m5839, signum, m5848);
            }
            if (bigInteger2.signum() != 0) {
                if (bigInteger2.bitLength() < 33220) {
                    return bigInteger2.multiply(bigInteger2);
                }
                byte[] byteArray3 = bigInteger2.toByteArray();
                int length = byteArray3.length << 3;
                int m58482 = m5848(length);
                int i8 = ((length + m58482) - 1) / m58482;
                int i9 = i8 + 1;
                int numberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i8);
                int i10 = 32 - numberOfLeadingZeros2;
                int i11 = 1 << i10;
                int i12 = (i11 * 3) / 4;
                if (i9 < i12) {
                    m58392 = m5839(byteArray3, i12, m58482);
                    int i13 = 30 - numberOfLeadingZeros2;
                    eh[] m58453 = m5845(i13);
                    eh m58463 = m5846(i13);
                    eh m58464 = m5846(28 - numberOfLeadingZeros2);
                    m58392.m5145(m58463);
                    m5840(m58392, m58453, m58464);
                    m58392.m5136();
                    m5844(m58392, m58453, m58464);
                    m58392.m5146(m58463);
                } else {
                    m58392 = m5839(byteArray3, i11, m58482);
                    eh[] m58454 = m5845(i10);
                    m58392.m5145(m58454[i10]);
                    m5849(m58392, m58454);
                    m58392.m5136();
                    m5843(m58392, m58454);
                    m58392.m5146(m58454[i10]);
                }
                return m5841(m58392, 1, m58482);
            }
        }
        return BigInteger.ZERO;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static eh m5839(byte[] bArr, int i2, int i3) {
        eh ehVar = new eh(i2);
        int length = bArr.length;
        if (length < 4) {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, 0, bArr2, 4 - length, length);
            bArr = bArr2;
        }
        int i4 = 1 << i3;
        int i5 = i4 / 2;
        int i6 = i4 - 1;
        int i7 = 32 - i3;
        int length2 = bArr.length;
        int i8 = (length2 << 3) - i3;
        int i9 = 0;
        int i10 = 0;
        while (i8 > (-i3)) {
            int min = Math.min(Math.max(0, i8 >> 3), length2 - 4);
            i9 = (i5 - (((((bArr[min + 3] & 255) | ((((bArr[min] & 255) << 24) | ((bArr[min + 1] & 255) << 16)) | ((bArr[min + 2] & 255) << 8))) >>> ((i7 - i8) + (min << 3))) & i6) + i9)) >>> 31;
            ehVar.m5132(i10, r9 - ((-i9) & i4));
            i10++;
            i8 -= i3;
        }
        if (i9 > 0) {
            ehVar.m5132(i10, i9);
        }
        return ehVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [i.gj0, java.lang.Object] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m5840(eh ehVar, eh[] ehVarArr, eh ehVar2) {
        int i2;
        int i3 = ehVar.f5043;
        int i4 = i3 / 3;
        int i5 = 0;
        eh ehVar3 = new eh(ehVar, 0, i4);
        int i6 = i4 << 1;
        eh ehVar4 = new eh(ehVar, i4, i6);
        eh ehVar5 = new eh(ehVar, i6, i3);
        m5842(ehVar3, ehVar4, ehVar5, 1, 1.0d);
        ?? obj = new Object();
        while (true) {
            i2 = i3 / 4;
            if (i5 >= i2) {
                break;
            }
            obj.f6204 = ehVar2.m5135(i5);
            obj.f6203 = ehVar2.m5147(i5);
            ehVar4.m5144(i5, obj);
            ehVar5.m5144(i5, obj);
            ehVar5.m5144(i5, obj);
            i5++;
        }
        for (int i7 = i2; i7 < i4; i7++) {
            int i8 = i7 - i2;
            obj.f6204 = ehVar2.m5135(i8);
            obj.f6203 = ehVar2.m5147(i8);
            ehVar4.m5141(i7, obj);
            ehVar5.m5141(i7, obj);
            ehVar5.m5141(i7, obj);
        }
        m5849(ehVar3, ehVarArr);
        m5849(ehVar4, ehVarArr);
        m5849(ehVar5, ehVarArr);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static BigInteger m5841(eh ehVar, int i2, int i3) {
        eh ehVar2 = ehVar;
        int i4 = i3;
        long j = i4;
        int min = (int) Math.min(ehVar2.f5043, (2147483648L / j) + 1);
        char c = 3;
        int i5 = (int) ((((min * j) + 31) << 3) / 32);
        byte[] bArr = new byte[i5];
        int i6 = 1;
        int i7 = (1 << i4) - 1;
        int i8 = 32 - i4;
        int i9 = (i5 << 3) - i4;
        int i10 = 0;
        int i11 = i5 - 4;
        int min2 = Math.min(Math.max(0, i9 >> 3), i11);
        long j2 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 <= i6) {
            char c2 = c;
            int i14 = i10;
            while (i14 < min) {
                long round = Math.round(((double[]) ehVar2.f5044)[(i14 << 1) + i12]) + j2;
                long j3 = round >> i4;
                int min3 = Math.min(Math.max(i10, i9 >> 3), i11);
                i13 = (int) (((round & i7) << ((i8 - i9) + (min3 << 3))) | (i13 >>> ((min2 - min3) << 3)));
                bArr[min3] = (byte) (i13 >>> 24);
                bArr[min3 + 1] = (byte) (i13 >>> 16);
                bArr[min3 + 2] = (byte) (i13 >>> 8);
                bArr[min3 + 3] = (byte) i13;
                i9 -= i3;
                i14++;
                ehVar2 = ehVar;
                i4 = i3;
                min2 = min3;
                j2 = j3;
                i10 = 0;
            }
            i12++;
            ehVar2 = ehVar;
            i4 = i3;
            c = c2;
            i6 = 1;
            i10 = 0;
        }
        return new BigInteger(i2, bArr);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m5842(eh ehVar, eh ehVar2, eh ehVar3, int i2, double d) {
        double d2 = i2 * (-0.5d) * 1.7320508075688772d;
        for (int i3 = 0; i3 < ehVar.f5043; i3++) {
            double m5135 = ehVar3.m5135(i3) + ehVar2.m5135(i3) + ehVar.m5135(i3);
            double m5147 = ehVar3.m5147(i3) + ehVar2.m5147(i3) + ehVar.m5147(i3);
            double m51472 = (ehVar3.m5147(i3) - ehVar2.m5147(i3)) * d2;
            double m51352 = (ehVar2.m5135(i3) - ehVar3.m5135(i3)) * d2;
            double m51353 = (ehVar3.m5135(i3) + ehVar2.m5135(i3)) * 0.5d;
            double m51473 = (ehVar3.m5147(i3) + ehVar2.m5147(i3)) * 0.5d;
            double m51354 = (ehVar.m5135(i3) - m51353) + m51472;
            double m51474 = (ehVar.m5147(i3) + m51352) - m51473;
            double m51355 = (ehVar.m5135(i3) - m51353) - m51472;
            double m51475 = (ehVar.m5147(i3) - m51352) - m51473;
            ehVar.m5132(i3, m5135 * d);
            ehVar.m5140(i3, m5147 * d);
            ehVar2.m5132(i3, m51354 * d);
            ehVar2.m5140(i3, m51474 * d);
            ehVar3.m5132(i3, m51355 * d);
            ehVar3.m5140(i3, m51475 * d);
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m5843(eh ehVar, eh[] ehVarArr) {
        int i2;
        int i3 = ehVar.f5043;
        double[] dArr = (double[]) ehVar.f5044;
        int numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i3);
        int i4 = 1;
        if (numberOfLeadingZeros % 2 != 0) {
            for (int i5 = 0; i5 < i3; i5 += 2) {
                int i6 = i5 + 1;
                double d = dArr[ehVar.m5133(i6)];
                double d2 = dArr[ehVar.m5138(i6)];
                double d3 = dArr[ehVar.m5133(i5)];
                double d4 = dArr[ehVar.m5138(i5)];
                int m5133 = ehVar.m5133(i5);
                dArr[m5133] = dArr[m5133] + d;
                int m5138 = ehVar.m5138(i5);
                dArr[m5138] = dArr[m5138] + d2;
                ehVar.m5132(i6, d3 - d);
                ehVar.m5140(i6, d4 - d2);
            }
            i2 = 2;
        } else {
            i2 = 1;
        }
        while (i2 <= numberOfLeadingZeros) {
            eh ehVar2 = ehVarArr[i2 - 1];
            int i7 = i4 << (i2 + 1);
            int i8 = 0;
            while (i8 < i3) {
                int i9 = 0;
                while (true) {
                    int i10 = i7 / 4;
                    if (i9 < i10) {
                        double m5135 = ehVar2.m5135(i9);
                        double m5147 = ehVar2.m5147(i9);
                        double d5 = (m5135 * m5135) + ((-m5147) * m5147);
                        double d6 = 2.0d * m5135 * m5147;
                        double[] dArr2 = dArr;
                        int i11 = i8 + i9;
                        int i12 = i10 + i11;
                        int i13 = i2;
                        int i14 = (i7 / 2) + i11;
                        int i15 = ((i7 * 3) / 4) + i11;
                        double d7 = dArr2[ehVar.m5133(i11)];
                        double d8 = dArr2[ehVar.m5138(i11)];
                        double d9 = dArr2[ehVar.m5133(i12)];
                        double d10 = dArr2[ehVar.m5138(i12)];
                        int i16 = i7;
                        double d11 = (d9 * m5135) + ((-d10) * m5147);
                        double d12 = (d9 * m5147) + (d10 * m5135);
                        double d13 = dArr2[ehVar.m5133(i14)];
                        double d14 = dArr2[ehVar.m5138(i14)];
                        double d15 = (d13 * d5) + ((-d14) * d6);
                        double d16 = (d13 * d6) + (d14 * d5);
                        double d17 = dArr2[ehVar.m5133(i15)];
                        double d18 = dArr2[ehVar.m5138(i15)];
                        double d19 = (d17 * m5135) + (d18 * m5147);
                        double d20 = ((-d17) * m5147) + (d18 * m5135);
                        double d21 = d8 + d12 + d16 + d20;
                        double d22 = (d8 + d11) - d16;
                        ehVar.m5132(i11, d7 + d11 + d15 + d19);
                        ehVar.m5140(i11, d21);
                        ehVar.m5132(i12, ((d7 - d12) - d15) + d20);
                        ehVar.m5140(i12, d22 - d19);
                        ehVar.m5132(i14, ((d7 - d11) + d15) - d19);
                        ehVar.m5140(i14, ((d8 - d12) + d16) - d20);
                        ehVar.m5132(i15, ((d7 + d12) - d15) - d20);
                        ehVar.m5140(i15, ((d8 - d11) - d16) + d19);
                        i9++;
                        dArr = dArr2;
                        ehVar2 = ehVar2;
                        i2 = i13;
                        i7 = i16;
                        i8 = i8;
                        numberOfLeadingZeros = numberOfLeadingZeros;
                    }
                }
                i8 += i7;
            }
            i2 += 2;
            i4 = 1;
        }
        double[] dArr3 = dArr;
        int i17 = numberOfLeadingZeros;
        for (int i18 = 0; i18 < i3; i18++) {
            int i19 = -i17;
            int m51332 = ehVar.m5133(i18);
            int m51382 = ehVar.m5138(i18);
            double d23 = dArr3[m51332];
            double d24 = dArr3[m51382];
            dArr3[m51332] = Math.scalb(d23, i19);
            dArr3[m51382] = Math.scalb(d24, i19);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [i.gj0, java.lang.Object] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m5844(eh ehVar, eh[] ehVarArr, eh ehVar2) {
        int i2;
        int i3 = ehVar.f5043;
        int i4 = i3 / 3;
        eh ehVar3 = new eh(ehVar, 0, i4);
        int i5 = i4 << 1;
        eh ehVar4 = new eh(ehVar, i4, i5);
        int i6 = 0;
        eh ehVar5 = new eh(ehVar, i5, i3);
        m5843(ehVar3, ehVarArr);
        m5843(ehVar4, ehVarArr);
        m5843(ehVar5, ehVarArr);
        ?? obj = new Object();
        while (true) {
            i2 = i3 / 4;
            if (i6 >= i2) {
                break;
            }
            obj.f6204 = ehVar2.m5135(i6);
            obj.f6203 = ehVar2.m5147(i6);
            ehVar4.m5139(i6, obj);
            ehVar5.m5139(i6, obj);
            ehVar5.m5139(i6, obj);
            i6++;
        }
        for (int i7 = i2; i7 < i4; i7++) {
            int i8 = i7 - i2;
            obj.f6204 = ehVar2.m5135(i8);
            obj.f6203 = ehVar2.m5147(i8);
            ehVar4.m5143(i7, obj);
            ehVar5.m5143(i7, obj);
            ehVar5.m5143(i7, obj);
        }
        m5842(ehVar3, ehVar4, ehVar5, -1, 0.3333333333333333d);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static eh[] m5845(int i2) {
        eh[] ehVarArr = new eh[i2 + 1];
        while (i2 >= 0) {
            if (i2 < 20) {
                if (f6672[i2] == null) {
                    f6672[i2] = m5847(1 << i2);
                }
                ehVarArr[i2] = f6672[i2];
            } else {
                ehVarArr[i2] = m5847(1 << i2);
            }
            i2 -= 2;
        }
        return ehVarArr;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static eh m5846(int i2) {
        if (i2 >= 20) {
            return m5847(3 << i2);
        }
        if (f6669[i2] == null) {
            f6669[i2] = m5847(3 << i2);
        }
        return f6669[i2];
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static eh m5847(int i2) {
        if (i2 == 1) {
            eh ehVar = new eh(1);
            ehVar.m5132(0, 1.0d);
            ehVar.m5140(0, 0.0d);
            return ehVar;
        }
        eh ehVar2 = new eh(i2);
        ehVar2.m5137(0, 1.0d, 0.0d);
        int i3 = i2 / 2;
        ehVar2.m5137(i3, f6671, f6670);
        double d = 1.5707963267948966d / i2;
        int i4 = 1;
        while (i4 < i3) {
            double d2 = i4 * d;
            double cos = Math.cos(d2);
            double sin = Math.sin(d2);
            ehVar2.m5137(i4, cos, sin);
            int i5 = i4;
            ehVar2.m5137(i2 - i5, sin, cos);
            i4 = i5 + 1;
        }
        return ehVar2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m5848(int i2) {
        if (i2 <= 9728) {
            return 19;
        }
        if (i2 <= 18432) {
            return 18;
        }
        if (i2 <= 69632) {
            return 17;
        }
        if (i2 <= 262144) {
            return 16;
        }
        if (i2 <= 983040) {
            return 15;
        }
        if (i2 <= 3670016) {
            return 14;
        }
        if (i2 <= 13631488) {
            return 13;
        }
        if (i2 <= 25165824) {
            return 12;
        }
        if (i2 <= 92274688) {
            return 11;
        }
        if (i2 <= 335544320) {
            return 10;
        }
        return i2 <= 1207959552 ? 9 : 8;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m5849(eh ehVar, eh[] ehVarArr) {
        int i2 = ehVar.f5043;
        double[] dArr = (double[]) ehVar.f5044;
        int numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i2);
        while (numberOfLeadingZeros >= 2) {
            int i3 = numberOfLeadingZeros - 2;
            eh ehVar2 = ehVarArr[i3];
            int i4 = 1 << numberOfLeadingZeros;
            int i5 = 0;
            while (i5 < i2) {
                int i6 = 0;
                while (true) {
                    int i7 = i4 / 4;
                    if (i6 < i7) {
                        double m5135 = ehVar2.m5135(i6);
                        double m5147 = ehVar2.m5147(i6);
                        double d = (m5135 * m5135) + ((-m5147) * m5147);
                        double d2 = 2.0d * m5135 * m5147;
                        int i8 = i5 + i6;
                        int i9 = i7 + i8;
                        double[] dArr2 = dArr;
                        int i10 = (i4 / 2) + i8;
                        int i11 = i5;
                        int i12 = ((i4 * 3) / 4) + i8;
                        double m51352 = ehVar.m5135(i9) + dArr2[ehVar.m5133(i8)];
                        double m51472 = ehVar.m5147(i9) + dArr2[ehVar.m5138(i8)];
                        double m51353 = ehVar.m5135(i10) + m51352;
                        double m51473 = ehVar.m5147(i10) + m51472;
                        int i13 = i3;
                        double m51354 = ehVar.m5135(i12) + m51353;
                        int i14 = i4;
                        double m51474 = ehVar.m5147(i12) + m51473;
                        double m51475 = ehVar.m5147(i9) + dArr2[ehVar.m5133(i8)];
                        double m51355 = dArr2[ehVar.m5138(i8)] - ehVar.m5135(i9);
                        double m51356 = m51475 - ehVar.m5135(i10);
                        double m51476 = m51355 - ehVar.m5147(i10);
                        double m51477 = m51356 - ehVar.m5147(i12);
                        double m51357 = ehVar.m5135(i12) + m51476;
                        double d3 = (m51477 * m5135) + (m51357 * m5147);
                        double d4 = ((-m51477) * m5147) + (m51357 * m5135);
                        double m51358 = dArr2[ehVar.m5133(i8)] - ehVar.m5135(i9);
                        double m51478 = dArr2[ehVar.m5138(i8)] - ehVar.m5147(i9);
                        double m51359 = ehVar.m5135(i10) + m51358;
                        double m51479 = ehVar.m5147(i10) + m51478;
                        double m513510 = m51359 - ehVar.m5135(i12);
                        double m514710 = m51479 - ehVar.m5147(i12);
                        double d5 = (m513510 * d) + (m514710 * d2);
                        double d6 = ((-m513510) * d2) + (m514710 * d);
                        double m514711 = dArr2[ehVar.m5133(i8)] - ehVar.m5147(i9);
                        double m513511 = ehVar.m5135(i9) + dArr2[ehVar.m5138(i8)];
                        double m513512 = m514711 - ehVar.m5135(i10);
                        double m514712 = m513511 - ehVar.m5147(i10);
                        double m514713 = ehVar.m5147(i12) + m513512;
                        double m513513 = m514712 - ehVar.m5135(i12);
                        int i15 = i2;
                        ehVar.m5132(i8, m51354);
                        ehVar.m5140(i8, m51474);
                        ehVar.m5132(i9, d3);
                        ehVar.m5140(i9, d4);
                        ehVar.m5132(i10, d5);
                        ehVar.m5140(i10, d6);
                        ehVar.m5132(i12, (m514713 * m5135) + ((-m513513) * m5147));
                        ehVar.m5140(i12, (m514713 * m5147) + (m513513 * m5135));
                        i6++;
                        i2 = i15;
                        i3 = i13;
                        dArr = dArr2;
                        i5 = i11;
                        i4 = i14;
                        ehVar2 = ehVar2;
                    }
                }
                i5 += i4;
            }
            numberOfLeadingZeros = i3;
        }
        int i16 = i2;
        double[] dArr3 = dArr;
        if (numberOfLeadingZeros > 0) {
            for (int i17 = 0; i17 < i16; i17 += 2) {
                double d7 = dArr3[ehVar.m5133(i17)];
                double d8 = dArr3[ehVar.m5138(i17)];
                int i18 = i17 + 1;
                double d9 = dArr3[ehVar.m5133(i18)];
                double d10 = dArr3[ehVar.m5138(i18)];
                int m5133 = ehVar.m5133(i17);
                dArr3[m5133] = dArr3[m5133] + d9;
                int m5138 = ehVar.m5138(i17);
                dArr3[m5138] = dArr3[m5138] + d10;
                ehVar.m5132(i18, d7 - d9);
                ehVar.m5140(i18, d8 - d10);
            }
        }
    }
}
