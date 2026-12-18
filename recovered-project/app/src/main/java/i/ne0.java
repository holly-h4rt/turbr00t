package i;

import android.text.TextUtils;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ne0 implements ar1, lf0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10220;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f10221;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final ne0 f10219 = new ne0(0);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final String[] f10218 = {"standard", "accelerate", "decelerate", "linear"};

    public ne0(int i2) {
        this.f10220 = i2;
        if (i2 != 3) {
            this.f10221 = "identity";
        }
    }

    public /* synthetic */ ne0(String str, int i2) {
        this.f10220 = i2;
        this.f10221 = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0170, code lost:
    
        if (r20.equals("accelerate") == false) goto L46;
     */
    /* JADX WARN: Type inference failed for: r1v21, types: [i.ne0, i.zb2] */
    /* JADX WARN: Type inference failed for: r1v22, types: [i.ei2, i.ne0] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ne0 m7539(String str) {
        me0 me0Var;
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            me0Var = new me0(str);
        } else {
            char c = 0;
            if (str.startsWith("spline")) {
                ?? ne0Var = new ne0(0);
                ne0Var.f10221 = str;
                double[] dArr = new double[str.length() / 2];
                int indexOf = str.indexOf(40) + 1;
                int indexOf2 = str.indexOf(44, indexOf);
                int i2 = 0;
                while (indexOf2 != -1) {
                    dArr[i2] = Double.parseDouble(str.substring(indexOf, indexOf2).trim());
                    indexOf = indexOf2 + 1;
                    indexOf2 = str.indexOf(44, indexOf);
                    i2++;
                }
                dArr[i2] = Double.parseDouble(str.substring(indexOf, str.indexOf(41, indexOf)).trim());
                double[] copyOf = Arrays.copyOf(dArr, i2 + 1);
                int length = copyOf.length;
                int i3 = (length * 3) - 2;
                int i4 = length - 1;
                double d = 1.0d;
                double d2 = 1.0d / i4;
                double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i3, 1);
                double[] dArr3 = new double[i3];
                int i5 = 0;
                while (i5 < length) {
                    double d3 = copyOf[i5];
                    int i6 = i5 + i4;
                    dArr2[i6][0] = d3;
                    double d4 = d;
                    double d5 = i5 * d2;
                    dArr3[i6] = d5;
                    if (i5 > 0) {
                        int i7 = (i4 << 1) + i5;
                        dArr2[i7][0] = d3 + d4;
                        dArr3[i7] = d5 + d4;
                        int i8 = i5 - 1;
                        dArr2[i8][0] = (d3 - d4) - d2;
                        dArr3[i8] = (d5 - 1.0d) - d2;
                    }
                    i5++;
                    d = d4;
                }
                bm1 bm1Var = new bm1(dArr3, dArr2);
                PrintStream printStream = System.out;
                printStream.println(" 0 " + bm1Var.mo3805(0.0d));
                printStream.println(" 1 " + bm1Var.mo3805(d));
                ne0Var.f5057 = bm1Var;
                me0Var = ne0Var;
            } else {
                if (!str.startsWith("Schlick")) {
                    switch (str.hashCode()) {
                        case -1354466595:
                            break;
                        case -1263948740:
                            if (str.equals("decelerate")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1197605014:
                            if (str.equals("anticipate")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1102672091:
                            if (str.equals("linear")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case -749065269:
                            if (str.equals("overshoot")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1312628413:
                            if (str.equals("standard")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            return new me0("cubic(0.4, 0.05, 0.8, 0.7)");
                        case 1:
                            return new me0("cubic(0.0, 0.0, 0.2, 0.95)");
                        case 2:
                            return new me0("cubic(0.36, 0, 0.66, -0.56)");
                        case 3:
                            return new me0("cubic(1, 1, 0, 0)");
                        case 4:
                            return new me0("cubic(0.34, 1.56, 0.64, 1)");
                        case 5:
                            return new me0("cubic(0.4, 0.0, 0.2, 1)");
                        default:
                            System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f10218));
                            return f10219;
                    }
                }
                ?? ne0Var2 = new ne0(0);
                ne0Var2.f10221 = str;
                int indexOf3 = str.indexOf(40);
                int indexOf4 = str.indexOf(44, indexOf3);
                ne0Var2.f17232 = Double.parseDouble(str.substring(indexOf3 + 1, indexOf4).trim());
                int i9 = indexOf4 + 1;
                ne0Var2.f17233 = Double.parseDouble(str.substring(i9, str.indexOf(44, i9)).trim());
                me0Var = ne0Var2;
            }
        }
        return me0Var;
    }

    public String toString() {
        int i2 = this.f10220;
        return i2 != 0 ? i2 != 6 ? super.toString() : zw1.m10446(new StringBuilder("<"), this.f10221, '>') : this.f10221;
    }

    @Override // i.ar1
    /* renamed from: ۦۖۢ */
    public Object mo3545() {
        throw new RuntimeException(this.f10221);
    }

    @Override // i.lf0
    /* renamed from: ۦۖۤ */
    public boolean mo6762(CharSequence charSequence, int i2, int i3, fw2 fw2Var) {
        if (!TextUtils.equals(charSequence.subSequence(i2, i3), this.f10221)) {
            return true;
        }
        fw2Var.f5792 = (fw2Var.f5792 & 3) | 4;
        return false;
    }

    @Override // i.lf0
    /* renamed from: ۦۖۥ */
    public Object mo6763() {
        return this;
    }

    /* renamed from: ۦۖۨ */
    public double mo5150(double d) {
        return d;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m7540(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f10221);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e) {
            jk.m6315(e);
        }
    }

    /* renamed from: ۦۖ۬ */
    public double mo5151(double d) {
        return 1.0d;
    }
}
