package i;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class m71 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Object f9456;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Object f9457;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Cloneable f9458;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f9459;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f9460 = 1;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Cloneable f9461;

    public /* synthetic */ m71() {
    }

    public m71(l71[] l71VarArr) {
        int length = l71VarArr.length;
        this.f9459 = length;
        ArrayList arrayList = new ArrayList();
        this.f9456 = arrayList;
        arrayList.addAll(Arrays.asList(l71VarArr));
        this.f9461 = (l71) arrayList.get(0);
        l71 l71Var = (l71) arrayList.get(length - 1);
        this.f9458 = l71Var;
        l71Var.getClass();
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return this.f9460 != 0 ? super.clone() : mo5855();
    }

    public final String toString() {
        if (this.f9460 != 0) {
            return "pos =" + Arrays.toString((double[]) this.f9458) + " period=" + Arrays.toString((float[]) this.f9461);
        }
        String str = " ";
        for (int i2 = 0; i2 < this.f9459; i2++) {
            StringBuilder m10436 = zw1.m10436(str);
            m10436.append(Float.valueOf(((l71) ((ArrayList) this.f9456).get(i2)).f8852));
            m10436.append("  ");
            str = m10436.toString();
        }
        return str;
    }

    /* renamed from: ۦۖ۠ */
    public Object mo5852(float f) {
        tv2 tv2Var;
        Float valueOf;
        float f2;
        float f3;
        ArrayList arrayList = (ArrayList) this.f9456;
        l71 l71Var = (l71) this.f9461;
        l71 l71Var2 = (l71) this.f9458;
        int i2 = this.f9459;
        if (i2 == 2) {
            tv2Var = (tv2) this.f9457;
            f3 = l71Var.f8852;
        } else {
            int i3 = 1;
            if (f <= 0.0f) {
                l71 l71Var3 = (l71) arrayList.get(1);
                l71Var3.getClass();
                float f4 = l71Var.f8850;
                return ((tv2) this.f9457).mo3847((f - f4) / (l71Var3.f8850 - f4), Float.valueOf(l71Var.f8852), Float.valueOf(l71Var3.f8852));
            }
            if (f < 1.0f) {
                while (i3 < i2) {
                    l71 l71Var4 = (l71) arrayList.get(i3);
                    float f5 = l71Var4.f8850;
                    if (f < f5) {
                        float f6 = l71Var.f8850;
                        f = (f - f6) / (f5 - f6);
                        tv2Var = (tv2) this.f9457;
                        valueOf = Float.valueOf(l71Var.f8852);
                        f2 = l71Var4.f8852;
                        return tv2Var.mo3847(f, valueOf, Float.valueOf(f2));
                    }
                    i3++;
                    l71Var = l71Var4;
                }
                return Float.valueOf(l71Var2.f8852);
            }
            l71 l71Var5 = (l71) arrayList.get(i2 - 2);
            l71Var2.getClass();
            float f7 = l71Var5.f8850;
            f = (f - f7) / (l71Var2.f8850 - f7);
            tv2Var = (tv2) this.f9457;
            f3 = l71Var5.f8852;
        }
        valueOf = Float.valueOf(f3);
        f2 = l71Var2.f8852;
        return tv2Var.mo3847(f, valueOf, Float.valueOf(f2));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public double m7191(double d, double d2) {
        double abs;
        double m7193 = m7193(d) + d2;
        switch (this.f9459) {
            case 1:
                return Math.signum(0.5d - (m7193 % 1.0d));
            case 2:
                abs = Math.abs((((m7193 * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((m7193 * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                return 1.0d - (((m7193 * 2.0d) + 1.0d) % 2.0d);
            case 5:
                return Math.cos((d2 + m7193) * 6.283185307179586d);
            case 6:
                double abs2 = 1.0d - Math.abs(((m7193 * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            case 7:
                return ((bm1) this.f9457).mo3805(m7193 % 1.0d);
            default:
                return Math.sin(m7193 * 6.283185307179586d);
        }
        return 1.0d - abs;
    }

    /* renamed from: ۦۖۨ */
    public m71 mo5855() {
        ArrayList arrayList = (ArrayList) this.f9456;
        int size = arrayList.size();
        l71[] l71VarArr = new l71[size];
        for (int i2 = 0; i2 < size; i2++) {
            l71VarArr[i2] = ((l71) arrayList.get(i2)).clone();
        }
        return new m71(l71VarArr);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [double[], java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Cloneable, float[]] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m7192(double d, float f) {
        int length = ((float[]) this.f9461).length + 1;
        int binarySearch = Arrays.binarySearch((double[]) this.f9458, d);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f9458 = Arrays.copyOf((double[]) this.f9458, length);
        this.f9461 = Arrays.copyOf((float[]) this.f9461, length);
        this.f9456 = new double[length];
        double[] dArr = (double[]) this.f9458;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        ((double[]) this.f9458)[binarySearch] = d;
        ((float[]) this.f9461)[binarySearch] = f;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public double m7193(double d) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        if (d >= 1.0d) {
            return 1.0d;
        }
        int binarySearch = Arrays.binarySearch((double[]) this.f9458, d);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        float[] fArr = (float[]) this.f9461;
        float f = fArr[binarySearch];
        int i2 = binarySearch - 1;
        float f2 = fArr[i2];
        double d2 = f - f2;
        double[] dArr = (double[]) this.f9458;
        double d3 = dArr[binarySearch];
        double d4 = dArr[i2];
        double d5 = d2 / (d3 - d4);
        return ((((d * d) - (d4 * d4)) * d5) / 2.0d) + ((d - d4) * (f2 - (d5 * d4))) + ((double[]) this.f9456)[i2];
    }
}
