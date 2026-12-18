package i;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class e73 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f4908;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public b71 f4909;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f4910 = 0;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f4907 = null;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f4905 = 0;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ArrayList f4906 = new ArrayList();

    /* JADX WARN: Type inference failed for: r12v30, types: [i.e73, i.b73] */
    /* JADX WARN: Type inference failed for: r12v6, types: [i.e73, i.d73] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static e73 m5086(String str) {
        if (str.startsWith("CUSTOM")) {
            ?? e73Var = new e73();
            e73Var.f3052 = new float[1];
            return e73Var;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = 7;
                    break;
                }
                break;
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    c = '\b';
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = '\t';
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = '\n';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = 11;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = '\f';
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new a73(3);
            case 1:
                return new a73(4);
            case 2:
                return new a73(7);
            case 3:
                return new a73(8);
            case 4:
                return new a73(9);
            case 5:
                ?? e73Var2 = new e73();
                e73Var2.f4267 = false;
                return e73Var2;
            case 6:
                return new a73(5);
            case 7:
                return new a73(6);
            case '\b':
                return new a73(0);
            case '\t':
                return new a73(2);
            case '\n':
                return new a73(1);
            case 11:
                return new e73();
            case '\f':
                return new a73(0);
            case '\r':
                return new a73(0);
            default:
                return null;
        }
    }

    public final String toString() {
        String str = this.f4908;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator it = this.f4906.iterator();
        while (it.hasNext()) {
            c71 c71Var = (c71) it.next();
            StringBuilder m5294 = f30.m5294(str, "[");
            m5294.append(c71Var.f3593);
            m5294.append(" , ");
            m5294.append(decimalFormat.format(c71Var.f3592));
            m5294.append("] ");
            str = m5294.toString();
        }
        return str;
    }

    /* renamed from: ۦۖ۠ */
    public abstract void mo3370(float f, View view);

    /* JADX WARN: Type inference failed for: r10v0, types: [i.b71, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Cloneable, float[]] */
    /* JADX WARN: Type inference failed for: r14v1, types: [double[], java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [float[], java.io.Serializable] */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m5087() {
        int i2;
        int i3;
        int i4;
        int i5;
        double d;
        int i6;
        qk0 qk0Var;
        ArrayList arrayList = this.f4906;
        int size = arrayList.size();
        if (size != 0) {
            Collections.sort(arrayList, new i6(8));
            double[] dArr = new double[size];
            Class cls = Double.TYPE;
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 3);
            int i7 = this.f4910;
            String str = this.f4907;
            ?? obj = new Object();
            m71 m71Var = new m71();
            m71Var.f9461 = new float[0];
            m71Var.f9458 = new double[0];
            obj.f3039 = m71Var;
            m71Var.f9459 = i7;
            if (str != null) {
                double[] dArr3 = new double[str.length() / 2];
                i4 = 3;
                int indexOf = str.indexOf(40) + 1;
                i5 = 0;
                i3 = 1;
                int indexOf2 = str.indexOf(44, indexOf);
                int i8 = 0;
                d = 1.0d;
                while (indexOf2 != -1) {
                    dArr3[i8] = Double.parseDouble(str.substring(indexOf, indexOf2).trim());
                    indexOf = indexOf2 + 1;
                    indexOf2 = str.indexOf(44, indexOf);
                    i8++;
                }
                dArr3[i8] = Double.parseDouble(str.substring(indexOf, str.indexOf(41, indexOf)).trim());
                double[] copyOf = Arrays.copyOf(dArr3, i8 + 1);
                int length = copyOf.length;
                int i9 = (length * 3) - 2;
                int i10 = length - 1;
                double d2 = 1.0d / i10;
                double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, i9, 1);
                double[] dArr5 = new double[i9];
                i2 = 2;
                int i11 = 0;
                while (i11 < length) {
                    double d3 = copyOf[i11];
                    int i12 = i11 + i10;
                    dArr4[i12][0] = d3;
                    double[] dArr6 = copyOf;
                    int i13 = length;
                    double d4 = i11 * d2;
                    dArr5[i12] = d4;
                    if (i11 > 0) {
                        int i14 = (i10 << 1) + i11;
                        dArr4[i14][0] = d3 + 1.0d;
                        dArr5[i14] = d4 + 1.0d;
                        int i15 = i11 - 1;
                        dArr4[i15][0] = (d3 - 1.0d) - d2;
                        dArr5[i15] = (d4 - 1.0d) - d2;
                    }
                    i11++;
                    copyOf = dArr6;
                    length = i13;
                }
                m71Var.f9457 = new bm1(dArr5, dArr4);
            } else {
                i2 = 2;
                i3 = 1;
                i4 = 3;
                i5 = 0;
                d = 1.0d;
            }
            obj.f3038 = new float[size];
            obj.f3033 = new double[size];
            obj.f3040 = new float[size];
            obj.f3034 = new float[size];
            obj.f3032 = new float[size];
            float[] fArr = new float[size];
            this.f4909 = obj;
            Iterator it = arrayList.iterator();
            int i16 = i5;
            while (it.hasNext()) {
                c71 c71Var = (c71) it.next();
                float f = c71Var.f3591;
                dArr[i16] = f * 0.01d;
                double[] dArr7 = dArr2[i16];
                float f2 = c71Var.f3592;
                dArr7[i5] = f2;
                float f3 = c71Var.f3594;
                dArr7[i3] = f3;
                float f4 = c71Var.f3590;
                dArr7[i2] = f4;
                b71 b71Var = this.f4909;
                ((double[]) b71Var.f3033)[i16] = c71Var.f3593 / 100.0d;
                ((float[]) b71Var.f3040)[i16] = f;
                ((float[]) b71Var.f3034)[i16] = f3;
                ((float[]) b71Var.f3032)[i16] = f4;
                ((float[]) b71Var.f3038)[i16] = f2;
                i16++;
            }
            b71 b71Var2 = this.f4909;
            float[] fArr2 = (float[]) b71Var2.f3040;
            m71 m71Var2 = (m71) b71Var2.f3039;
            double[] dArr8 = (double[]) b71Var2.f3033;
            int length2 = dArr8.length;
            int i17 = i2;
            int[] iArr = new int[i17];
            iArr[i3] = i4;
            iArr[i5] = length2;
            double[][] dArr9 = (double[][]) Array.newInstance((Class<?>) cls, iArr);
            int length3 = ((float[]) b71Var2.f3038).length + i17;
            b71Var2.f3036 = new double[length3];
            b71Var2.f3037 = new double[length3];
            double d5 = 0.0d;
            if (dArr8[i5] > 0.0d) {
                m71Var2.m7192(0.0d, fArr2[i5]);
            }
            int i18 = length2 - 1;
            if (dArr8[i18] < d) {
                m71Var2.m7192(d, fArr2[i18]);
            }
            for (int i19 = i5; i19 < dArr9.length; i19++) {
                double[] dArr10 = dArr9[i19];
                dArr10[i5] = ((float[]) b71Var2.f3034)[i19];
                dArr10[i3] = ((float[]) b71Var2.f3032)[i19];
                dArr10[2] = r9[i19];
                m71Var2.m7192(dArr8[i19], fArr2[i19]);
            }
            double d6 = 0.0d;
            int i20 = i5;
            while (true) {
                if (i20 >= ((float[]) m71Var2.f9461).length) {
                    break;
                }
                d6 += r7[i20];
                i20++;
            }
            double d7 = 0.0d;
            int i21 = i3;
            while (true) {
                float[] fArr3 = (float[]) m71Var2.f9461;
                if (i21 >= fArr3.length) {
                    break;
                }
                int i22 = i21 - 1;
                float f5 = (fArr3[i22] + fArr3[i21]) / 2.0f;
                double d8 = d5;
                double[] dArr11 = (double[]) m71Var2.f9458;
                d7 = ((dArr11[i21] - dArr11[i22]) * f5) + d7;
                i21++;
                d5 = d8;
            }
            double d9 = d5;
            int i23 = i5;
            while (true) {
                float[] fArr4 = (float[]) m71Var2.f9461;
                if (i23 >= fArr4.length) {
                    break;
                }
                fArr4[i23] = fArr4[i23] * ((float) (d6 / d7));
                i23++;
            }
            ((double[]) m71Var2.f9456)[i5] = d9;
            int i24 = i3;
            while (true) {
                float[] fArr5 = (float[]) m71Var2.f9461;
                if (i24 >= fArr5.length) {
                    break;
                }
                int i25 = i24 - 1;
                float f6 = (fArr5[i25] + fArr5[i24]) / 2.0f;
                double[] dArr12 = (double[]) m71Var2.f9458;
                double d10 = dArr12[i24] - dArr12[i25];
                double[] dArr13 = (double[]) m71Var2.f9456;
                dArr13[i24] = (d10 * f6) + dArr13[i25];
                i24++;
            }
            if (length2 > i3) {
                i6 = i5;
                qk0Var = qk0.m8553(i6, dArr8, dArr9);
            } else {
                i6 = i5;
                qk0Var = null;
            }
            b71Var2.f3035 = qk0Var;
            qk0.m8553(i6, dArr, dArr2);
        }
    }

    /* renamed from: ۦۖۢ */
    public void mo3691(ev evVar) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float m5088(float f) {
        char c;
        char c2;
        double d;
        double d2;
        double d3;
        double signum;
        b71 b71Var = this.f4909;
        m71 m71Var = (m71) b71Var.f3039;
        qk0 qk0Var = (qk0) b71Var.f3035;
        double[] dArr = (double[]) b71Var.f3037;
        if (qk0Var != null) {
            double d4 = f;
            qk0Var.mo3801(d4, dArr);
            ((qk0) b71Var.f3035).mo3806(d4, (double[]) b71Var.f3036);
        } else {
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            dArr[2] = 0.0d;
        }
        double d5 = f;
        double m7191 = m71Var.m7191(d5, ((double[]) b71Var.f3036)[1]);
        double d6 = ((double[]) b71Var.f3036)[1];
        double d7 = ((double[]) b71Var.f3037)[1];
        double m7193 = m71Var.m7193(d5) + d6;
        if (d5 <= 0.0d) {
            c = 2;
            c2 = 0;
            d = 0.0d;
        } else if (d5 >= 1.0d) {
            c = 2;
            c2 = 0;
            d = 1.0d;
        } else {
            int binarySearch = Arrays.binarySearch((double[]) m71Var.f9458, d5);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 1;
            }
            float[] fArr = (float[]) m71Var.f9461;
            float f2 = fArr[binarySearch];
            int i2 = binarySearch - 1;
            float f3 = fArr[i2];
            c = 2;
            float f4 = f2 - f3;
            c2 = 0;
            double d8 = f4;
            double[] dArr2 = (double[]) m71Var.f9458;
            double d9 = dArr2[binarySearch];
            double d10 = dArr2[i2];
            double d11 = d8 / (d9 - d10);
            d = (f3 - (d11 * d10)) + (d5 * d11);
        }
        double d12 = d + d7;
        switch (m71Var.f9459) {
            case 1:
                d2 = 0.0d;
                break;
            case 2:
                d3 = d12 * 4.0d;
                signum = Math.signum((((m7193 * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                d2 = signum * d3;
                break;
            case 3:
                d2 = d12 * 2.0d;
                break;
            case 4:
                d2 = (-d12) * 2.0d;
                break;
            case 5:
                d3 = d12 * (-6.283185307179586d);
                signum = Math.sin(m7193 * 6.283185307179586d);
                d2 = signum * d3;
                break;
            case 6:
                d2 = ((((m7193 * 4.0d) + 2.0d) % 4.0d) - 2.0d) * d12 * 4.0d;
                break;
            case 7:
                d2 = ((bm1) m71Var.f9457).mo3804(m7193 % 1.0d);
                break;
            default:
                d3 = d12 * 6.283185307179586d;
                signum = Math.cos(m7193 * 6.283185307179586d);
                d2 = signum * d3;
                break;
        }
        double[] dArr3 = (double[]) b71Var.f3037;
        return (float) ((d2 * ((double[]) b71Var.f3036)[c]) + (m7191 * dArr3[c]) + dArr3[c2]);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float m5089(float f) {
        b71 b71Var = this.f4909;
        qk0 qk0Var = (qk0) b71Var.f3035;
        double[] dArr = (double[]) b71Var.f3036;
        if (qk0Var != null) {
            qk0Var.mo3806(f, dArr);
        } else {
            dArr[0] = ((float[]) b71Var.f3034)[0];
            dArr[1] = ((float[]) b71Var.f3032)[0];
            dArr[2] = ((float[]) b71Var.f3038)[0];
        }
        double[] dArr2 = (double[]) b71Var.f3036;
        return (float) ((((m71) b71Var.f3039).m7191(f, dArr2[1]) * ((double[]) b71Var.f3036)[2]) + dArr2[0]);
    }
}
