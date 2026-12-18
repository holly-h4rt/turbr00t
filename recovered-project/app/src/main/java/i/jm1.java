package i;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.constraintlayout.utils.widget.MotionLabel;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jm1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public double[] f7886;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public String[] f7887;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int[] f7888;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public w8 f7891;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public double[] f7893;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int[] f7894;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public qk0[] f7899;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final View f7902;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int f7904;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public HashMap f7911;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public k71[] f7913;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public HashMap f7915;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public HashMap f7916;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Rect f7903 = new Rect();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f7897 = false;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f7895 = -1;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final tm1 f7896 = new tm1();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final tm1 f7900 = new tm1();

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final hm1 f7901 = new hm1();

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final hm1 f7898 = new hm1();

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public float f7892 = Float.NaN;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f7889 = 0.0f;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f7890 = 1.0f;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final float[] f7917 = new float[4];

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final ArrayList f7918 = new ArrayList();

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final float[] f7912 = new float[1];

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final ArrayList f7910 = new ArrayList();
    public int O = -1;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f7914 = -1;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public View f7907 = null;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f7908 = -1;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public float f7905 = Float.NaN;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public Interpolator f7906 = null;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public boolean f7909 = false;

    public jm1(View view) {
        this.f7902 = view;
        this.f7904 = view.getId();
        view.getLayoutParams();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m6334(Rect rect, Rect rect2, int i2, int i3, int i4) {
        int i5;
        int width;
        int i6;
        int i7;
        int i8;
        if (i2 != 1) {
            if (i2 == 2) {
                i6 = rect.left + rect.right;
                i7 = rect.top;
                i8 = rect.bottom;
            } else if (i2 == 3) {
                i5 = rect.left + rect.right;
                width = ((rect.height() / 2) + rect.top) - (i5 / 2);
            } else {
                if (i2 != 4) {
                    return;
                }
                i6 = rect.left + rect.right;
                i7 = rect.bottom;
                i8 = rect.top;
            }
            rect2.left = i3 - ((rect.width() + (i7 + i8)) / 2);
            rect2.top = (i6 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
        }
        i5 = rect.left + rect.right;
        width = ((rect.top + rect.bottom) - rect.width()) / 2;
        rect2.left = width;
        rect2.top = i4 - ((rect.height() + i5) / 2);
        rect2.right = rect.width() + rect2.left;
        rect2.bottom = rect.height() + rect2.top;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        tm1 tm1Var = this.f7896;
        sb.append(tm1Var.f14179);
        sb.append(" y: ");
        sb.append(tm1Var.f14180);
        sb.append(" end: x: ");
        tm1 tm1Var2 = this.f7900;
        sb.append(tm1Var2.f14179);
        sb.append(" y: ");
        sb.append(tm1Var2.f14180);
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final float m6335() {
        float[] fArr = new float[2];
        double d = 0.0d;
        double d2 = 0.0d;
        float f = 0.0f;
        for (int i2 = 0; i2 < 100; i2++) {
            float f2 = i2 * 0.01010101f;
            double d3 = f2;
            ne0 ne0Var = this.f7896.f14182;
            Iterator it = this.f7918.iterator();
            float f3 = Float.NaN;
            float f4 = 0.0f;
            while (it.hasNext()) {
                tm1 tm1Var = (tm1) it.next();
                ne0 ne0Var2 = tm1Var.f14182;
                float f5 = f2;
                if (ne0Var2 != null) {
                    float f6 = tm1Var.f14185;
                    if (f6 < f5) {
                        f4 = f6;
                        ne0Var = ne0Var2;
                    } else if (Float.isNaN(f3)) {
                        f3 = tm1Var.f14185;
                    }
                }
                f2 = f5;
            }
            float f7 = f2;
            if (ne0Var != null) {
                if (Float.isNaN(f3)) {
                    f3 = 1.0f;
                }
                d3 = (((float) ne0Var.mo5150((f7 - f4) / r7)) * (f3 - f4)) + f4;
            }
            this.f7899[0].mo3806(d3, this.f7893);
            this.f7896.m9358(d3, this.f7894, this.f7893, fArr, 0);
            if (i2 > 0) {
                f += (float) Math.hypot(d2 - fArr[1], d - fArr[0]);
            }
            d = fArr[0];
            d2 = fArr[1];
        }
        return f;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean m6336(float f, long j, View view, zf zfVar) {
        boolean z;
        View view2;
        boolean z2;
        float f2;
        s83 s83Var;
        float f3;
        boolean z3;
        float f4;
        int i2;
        float f5;
        float f6;
        float degrees;
        float f7;
        boolean z4;
        View view3 = view;
        s83 s83Var2 = null;
        float m6340 = m6340(f, null);
        int i3 = this.f7908;
        if (i3 != -1) {
            float f8 = 1.0f / i3;
            float floor = ((float) Math.floor(m6340 / f8)) * f8;
            float f9 = (m6340 % f8) / f8;
            if (!Float.isNaN(this.f7905)) {
                f9 = (f9 + this.f7905) % 1.0f;
            }
            Interpolator interpolator = this.f7906;
            m6340 = ((interpolator != null ? interpolator.getInterpolation(f9) : ((double) f9) > 0.5d ? 1.0f : 0.0f) * f8) + floor;
        }
        HashMap hashMap = this.f7915;
        if (hashMap != null) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((o83) it.next()).mo6485(m6340, view3);
            }
        }
        HashMap hashMap2 = this.f7911;
        if (hashMap2 != null) {
            s83 s83Var3 = null;
            z = false;
            for (u83 u83Var : hashMap2.values()) {
                if (u83Var instanceof s83) {
                    s83Var3 = (s83) u83Var;
                } else {
                    z |= u83Var.mo8373(m6340, j, view3, zfVar);
                }
                view3 = view;
            }
            s83Var2 = s83Var3;
        } else {
            z = false;
        }
        qk0[] qk0VarArr = this.f7899;
        tm1 tm1Var = this.f7896;
        if (qk0VarArr != null) {
            double d = m6340;
            qk0VarArr[0].mo3806(d, this.f7893);
            this.f7899[0].mo3801(d, this.f7886);
            w8 w8Var = this.f7891;
            if (w8Var != null) {
                double[] dArr = this.f7893;
                f2 = 0.0f;
                if (dArr.length > 0) {
                    w8Var.mo3806(d, dArr);
                    this.f7891.mo3801(d, this.f7886);
                }
            } else {
                f2 = 0.0f;
            }
            if (this.f7909) {
                view2 = view;
                s83Var = s83Var2;
                f3 = 1.0f;
                z3 = z;
                f4 = 2.0f;
            } else {
                int[] iArr = this.f7894;
                double[] dArr2 = this.f7893;
                f4 = 2.0f;
                double[] dArr3 = this.f7886;
                f3 = 1.0f;
                boolean z5 = this.f7897;
                float f10 = tm1Var.f14179;
                float f11 = tm1Var.f14180;
                float f12 = tm1Var.f14181;
                int i4 = 1;
                float f13 = tm1Var.f14193;
                s83Var = s83Var2;
                int length = iArr.length;
                if (length != 0) {
                    int length2 = tm1Var.O.length;
                    f5 = f12;
                    int i5 = iArr[length - 1];
                    if (length2 <= i5) {
                        int i6 = i5 + 1;
                        tm1Var.O = new double[i6];
                        tm1Var.f14190 = new double[i6];
                    }
                } else {
                    f5 = f12;
                }
                Arrays.fill(tm1Var.O, Double.NaN);
                for (int i7 = 0; i7 < length; i7++) {
                    double[] dArr4 = tm1Var.O;
                    int i8 = iArr[i7];
                    dArr4[i8] = dArr2[i7];
                    tm1Var.f14190[i8] = dArr3[i7];
                }
                float f14 = Float.NaN;
                float f15 = f2;
                float f16 = f15;
                float f17 = f16;
                int i9 = 0;
                float f18 = f5;
                float f19 = f17;
                while (true) {
                    double[] dArr5 = tm1Var.O;
                    f6 = f13;
                    if (i9 >= dArr5.length) {
                        break;
                    }
                    if (Double.isNaN(dArr5[i9])) {
                        z4 = z;
                    } else {
                        f7 = (float) (Double.isNaN(tm1Var.O[i9]) ? 0.0d : tm1Var.O[i9] + 0.0d);
                        z4 = z;
                        float f20 = (float) tm1Var.f14190[i9];
                        if (i9 == i4) {
                            f10 = f7;
                            f15 = f20;
                        } else if (i9 == 2) {
                            f11 = f7;
                            f16 = f20;
                        } else if (i9 == 3) {
                            f17 = f20;
                            f18 = f7;
                            f13 = f6;
                            i9++;
                            z = z4;
                            i4 = 1;
                        } else if (i9 == 4) {
                            f13 = f7;
                            f19 = f20;
                            i9++;
                            z = z4;
                            i4 = 1;
                        } else if (i9 == 5) {
                            f14 = f7;
                        }
                    }
                    f7 = f18;
                    f18 = f7;
                    f13 = f6;
                    i9++;
                    z = z4;
                    i4 = 1;
                }
                z3 = z;
                jm1 jm1Var = tm1Var.f14191;
                if (jm1Var != null) {
                    float[] fArr = new float[2];
                    float[] fArr2 = new float[2];
                    jm1Var.m6342(d, fArr, fArr2);
                    float f21 = fArr[0];
                    float f22 = fArr[1];
                    float f23 = fArr2[0];
                    float f24 = fArr2[1];
                    double d2 = f10;
                    double d3 = f11;
                    f10 = (float) (((Math.sin(d3) * d2) + f21) - (f18 / 2.0f));
                    f11 = (float) ((f22 - (Math.cos(d3) * d2)) - (f6 / 2.0f));
                    double d4 = f15;
                    double d5 = f16;
                    float cos = (float) ((Math.cos(d3) * d2 * d5) + (Math.sin(d3) * d4) + f23);
                    float sin = (float) ((Math.sin(d3) * d2 * d5) + (f24 - (Math.cos(d3) * d4)));
                    if (dArr3.length >= 2) {
                        dArr3[0] = cos;
                        dArr3[1] = sin;
                    }
                    if (!Float.isNaN(f14)) {
                        degrees = (float) (Math.toDegrees(Math.atan2(sin, cos)) + f14);
                        view2 = view;
                        view2.setRotation(degrees);
                    }
                    view2 = view;
                } else {
                    if (!Float.isNaN(f14)) {
                        degrees = f14 + ((float) Math.toDegrees(Math.atan2((f19 / 2.0f) + f16, (f17 / 2.0f) + f15))) + f2;
                        view2 = view;
                        view2.setRotation(degrees);
                    }
                    view2 = view;
                }
                if (view2 instanceof MotionLabel) {
                    ((MotionLabel) view2).m2188(f10, f11, f10 + f18, f11 + f6);
                } else {
                    float f25 = f10 + 0.5f;
                    int i10 = (int) f25;
                    float f26 = f11 + 0.5f;
                    int i11 = (int) f26;
                    int i12 = (int) (f25 + f18);
                    int i13 = (int) (f26 + f6);
                    int i14 = i12 - i10;
                    int i15 = i13 - i11;
                    if (i14 != view2.getMeasuredWidth() || i15 != view2.getMeasuredHeight() || z5) {
                        view2.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
                    }
                    view2.layout(i10, i11, i12, i13);
                }
                this.f7897 = false;
            }
            if (this.f7914 != -1) {
                View view4 = this.f7907;
                if (view4 == null) {
                    view4 = ((View) view2.getParent()).findViewById(this.f7914);
                    this.f7907 = view4;
                }
                if (view4 != null) {
                    float bottom = (this.f7907.getBottom() + view4.getTop()) / f4;
                    float right = (this.f7907.getRight() + this.f7907.getLeft()) / f4;
                    if (view2.getRight() - view2.getLeft() > 0 && view2.getBottom() - view2.getTop() > 0) {
                        view2.setPivotX(right - view2.getLeft());
                        view2.setPivotY(bottom - view2.getTop());
                    }
                }
            }
            HashMap hashMap3 = this.f7915;
            if (hashMap3 != null) {
                for (o83 o83Var : hashMap3.values()) {
                    if (o83Var instanceof m83) {
                        double[] dArr6 = this.f7886;
                        if (dArr6.length > 1) {
                            view2.setRotation(((m83) o83Var).m7635(m6340) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                        }
                    }
                }
            }
            if (s83Var != null) {
                double[] dArr7 = this.f7886;
                double d6 = dArr7[0];
                double d7 = dArr7[1];
                s83 s83Var4 = s83Var;
                view2.setRotation(s83Var4.m9452(m6340, j, view2, zfVar) + ((float) Math.toDegrees(Math.atan2(d7, d6))));
                z2 = z3 | s83Var4.f14496;
            } else {
                z2 = z3;
            }
            int i16 = 1;
            while (true) {
                qk0[] qk0VarArr2 = this.f7899;
                if (i16 >= qk0VarArr2.length) {
                    break;
                }
                qk0 qk0Var = qk0VarArr2[i16];
                float[] fArr3 = this.f7917;
                qk0Var.mo3803(d, fArr3);
                y21.m10015((ev) tm1Var.f14192.get(this.f7887[i16 - 1]), view2, fArr3);
                i16++;
            }
            hm1 hm1Var = this.f7901;
            if (hm1Var.f6737 == 0) {
                if (m6340 <= f2) {
                    i2 = hm1Var.f6739;
                } else {
                    hm1 hm1Var2 = this.f7898;
                    if (m6340 >= f3) {
                        i2 = hm1Var2.f6739;
                    } else if (hm1Var2.f6739 != hm1Var.f6739) {
                        i2 = 0;
                    }
                }
                view2.setVisibility(i2);
            }
            if (this.f7913 != null) {
                int i17 = 0;
                while (true) {
                    k71[] k71VarArr = this.f7913;
                    if (i17 >= k71VarArr.length) {
                        break;
                    }
                    k71VarArr[i17].m6481(m6340, view2);
                    i17++;
                }
            }
        } else {
            view2 = view;
            boolean z6 = z;
            float f27 = tm1Var.f14179;
            tm1 tm1Var2 = this.f7900;
            float m5282 = f30.m5282(tm1Var2.f14179, f27, m6340, f27);
            float f28 = tm1Var.f14180;
            float m52822 = f30.m5282(tm1Var2.f14180, f28, m6340, f28);
            float f29 = tm1Var.f14181;
            float f30 = tm1Var2.f14181;
            float m52823 = f30.m5282(f30, f29, m6340, f29);
            float f31 = tm1Var.f14193;
            float f32 = tm1Var2.f14193;
            float f33 = m5282 + 0.5f;
            int i18 = (int) f33;
            float f34 = m52822 + 0.5f;
            int i19 = (int) f34;
            int i20 = (int) (f33 + m52823);
            int m52824 = (int) (f34 + f30.m5282(f32, f31, m6340, f31));
            int i21 = i20 - i18;
            int i22 = m52824 - i19;
            if (f30 != f29 || f32 != f31 || this.f7897) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i21, 1073741824), View.MeasureSpec.makeMeasureSpec(i22, 1073741824));
                this.f7897 = false;
            }
            view2.layout(i18, i19, i20, m52824);
            z2 = z6;
        }
        HashMap hashMap4 = this.f7916;
        if (hashMap4 != null) {
            for (e73 e73Var : hashMap4.values()) {
                if (e73Var instanceof c73) {
                    double[] dArr8 = this.f7886;
                    view2.setRotation(((c73) e73Var).m5089(m6340) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    e73Var.mo3370(m6340, view2);
                }
            }
        }
        return z2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m6337(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.f7912;
        float m6340 = m6340(f, fArr2);
        qk0[] qk0VarArr = this.f7899;
        tm1 tm1Var = this.f7896;
        int i2 = 0;
        if (qk0VarArr == null) {
            tm1 tm1Var2 = this.f7900;
            float f4 = tm1Var2.f14179 - tm1Var.f14179;
            float f5 = tm1Var2.f14180 - tm1Var.f14180;
            float f6 = tm1Var2.f14181 - tm1Var.f14181;
            float f7 = (tm1Var2.f14193 - tm1Var.f14193) + f5;
            fArr[0] = ((f6 + f4) * f2) + ((1.0f - f2) * f4);
            fArr[1] = (f7 * f3) + ((1.0f - f3) * f5);
            return;
        }
        double d = m6340;
        qk0VarArr[0].mo3801(d, this.f7886);
        this.f7899[0].mo3806(d, this.f7893);
        float f8 = fArr2[0];
        while (true) {
            dArr = this.f7886;
            if (i2 >= dArr.length) {
                break;
            }
            dArr[i2] = dArr[i2] * f8;
            i2++;
        }
        w8 w8Var = this.f7891;
        if (w8Var == null) {
            int[] iArr = this.f7894;
            double[] dArr2 = this.f7893;
            tm1Var.getClass();
            tm1.m9353(f2, f3, fArr, iArr, dArr, dArr2);
            return;
        }
        double[] dArr3 = this.f7893;
        if (dArr3.length > 0) {
            w8Var.mo3806(d, dArr3);
            this.f7891.mo3801(d, this.f7886);
            int[] iArr2 = this.f7894;
            double[] dArr4 = this.f7886;
            double[] dArr5 = this.f7893;
            tm1Var.getClass();
            tm1.m9353(f2, f3, fArr, iArr2, dArr4, dArr5);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:227:0x0667. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:376:0x0b49. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:382:0x0c08. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0c72  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0c79 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x059e A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v103, types: [i.o83, i.l83] */
    /* JADX WARN: Type inference failed for: r1v52, types: [i.t83, i.u83] */
    /* JADX WARN: Type inference failed for: r1v58, types: [i.u83] */
    /* JADX WARN: Type inference failed for: r4v60, types: [i.u83, i.r83] */
    /* JADX WARN: Type inference failed for: r5v88, types: [i.n83, i.o83] */
    /* JADX WARN: Type inference failed for: r5v96, types: [i.o83] */
    /* JADX WARN: Type inference failed for: r7v99, types: [java.lang.Object, i.tm1] */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6338(int i2, int i3, long j) {
        String str;
        ArrayList arrayList;
        HashSet hashSet;
        Object obj;
        String str2;
        String str3;
        String str4;
        String str5;
        HashSet hashSet2;
        ArrayList arrayList2;
        Object obj2;
        Object obj3;
        Object obj4;
        HashSet hashSet3;
        tm1 tm1Var;
        Object obj5;
        tm1 tm1Var2;
        String str6;
        int i4;
        String str7;
        int i5;
        ev evVar;
        HashSet hashSet4;
        String str8;
        HashMap hashMap;
        Iterator it;
        String str9;
        Object obj6;
        Object obj7;
        Object obj8;
        char c;
        char c2;
        String str10;
        q83 q83Var;
        q83 q83Var2;
        Object obj9;
        ev evVar2;
        Integer num;
        HashSet hashSet5;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        HashSet hashSet6;
        Object obj10;
        Iterator it2;
        Object obj11;
        ArrayList arrayList3;
        Object obj12;
        HashSet hashSet7;
        Object obj13;
        tm1 tm1Var3;
        Object obj14;
        tm1 tm1Var4;
        Object obj15;
        char c3;
        Object obj16;
        char c4;
        char c5;
        Object obj17;
        k83 k83Var;
        ev evVar3;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        tm1 tm1Var5;
        float f;
        int i6;
        float min;
        float f2;
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        HashSet hashSet10 = new HashSet();
        HashMap hashMap2 = new HashMap();
        int i7 = this.O;
        tm1 tm1Var6 = this.f7896;
        if (i7 != -1) {
            tm1Var6.f14188 = i7;
        }
        hm1 hm1Var = this.f7901;
        float f3 = hm1Var.f6733;
        hm1 hm1Var2 = this.f7898;
        if (hm1.m5862(f3, hm1Var2.f6733)) {
            hashSet9.add("alpha");
        }
        String str21 = "elevation";
        if (hm1.m5862(hm1Var.f6734, hm1Var2.f6734)) {
            hashSet9.add("elevation");
        }
        int i8 = hm1Var.f6739;
        int i9 = hm1Var2.f6739;
        if (i8 != i9 && hm1Var.f6737 == 0 && (i8 == 0 || i9 == 0)) {
            hashSet9.add("alpha");
        }
        String str22 = "rotation";
        if (hm1.m5862(hm1Var.f6735, hm1Var2.f6735)) {
            hashSet9.add("rotation");
        }
        String str23 = "transitionPathRotate";
        if (!Float.isNaN(hm1Var.O) || !Float.isNaN(hm1Var2.O)) {
            hashSet9.add("transitionPathRotate");
        }
        if (!Float.isNaN(hm1Var.f6744) || !Float.isNaN(hm1Var2.f6744)) {
            hashSet9.add("progress");
        }
        if (hm1.m5862(hm1Var.f6747, hm1Var2.f6747)) {
            hashSet9.add("rotationX");
        }
        if (hm1.m5862(hm1Var.f6736, hm1Var2.f6736)) {
            hashSet9.add("rotationY");
        }
        Object obj18 = "rotationX";
        String str24 = "transformPivotX";
        if (hm1.m5862(hm1Var.f6740, hm1Var2.f6740)) {
            hashSet9.add("transformPivotX");
        }
        Object obj19 = "rotationY";
        String str25 = "transformPivotY";
        if (hm1.m5862(hm1Var.f6741, hm1Var2.f6741)) {
            hashSet9.add("transformPivotY");
        }
        Object obj20 = "progress";
        if (hm1.m5862(hm1Var.f6748, hm1Var2.f6748)) {
            hashSet9.add("scaleX");
        }
        Object obj21 = "scaleX";
        if (hm1.m5862(hm1Var.f6742, hm1Var2.f6742)) {
            hashSet9.add("scaleY");
        }
        Object obj22 = "scaleY";
        if (hm1.m5862(hm1Var.f6745, hm1Var2.f6745)) {
            hashSet9.add("translationX");
        }
        Object obj23 = "translationX";
        if (hm1.m5862(hm1Var.f6746, hm1Var2.f6746)) {
            hashSet9.add("translationY");
        }
        String str26 = "translationZ";
        if (hm1.m5862(hm1Var.f6743, hm1Var2.f6743)) {
            hashSet9.add("translationZ");
        }
        tm1 tm1Var7 = this.f7900;
        ArrayList arrayList4 = this.f7918;
        Object obj24 = "translationY";
        ArrayList arrayList5 = this.f7910;
        if (arrayList5 != null) {
            Iterator it3 = arrayList5.iterator();
            ArrayList arrayList6 = null;
            while (it3.hasNext()) {
                w61 w61Var = (w61) it3.next();
                String str27 = str26;
                if (w61Var instanceof g71) {
                    g71 g71Var = (g71) w61Var;
                    ?? obj25 = new Object();
                    str20 = str24;
                    obj25.f14183 = 0;
                    obj25.f14194 = Float.NaN;
                    obj25.f14188 = -1;
                    obj25.f14186 = -1;
                    obj25.f14187 = Float.NaN;
                    obj25.f14191 = null;
                    obj25.f14192 = new LinkedHashMap();
                    obj25.f14189 = 0;
                    str16 = str25;
                    obj25.O = new double[18];
                    obj25.f14190 = new double[18];
                    if (tm1Var6.f14186 != -1) {
                        float f4 = g71Var.f15584 / 100.0f;
                        obj25.f14185 = f4;
                        obj25.f14183 = g71Var.f5985;
                        obj25.f14189 = g71Var.f5977;
                        float f5 = Float.isNaN(g71Var.f5982) ? f4 : g71Var.f5982;
                        str18 = str22;
                        float f6 = Float.isNaN(g71Var.f5983) ? f4 : g71Var.f5983;
                        str17 = str21;
                        float f7 = tm1Var7.f14181 - tm1Var6.f14181;
                        float f8 = tm1Var7.f14193;
                        float f9 = tm1Var6.f14193;
                        obj25.f14184 = obj25.f14185;
                        obj25.f14181 = (int) ((f7 * f5) + r11);
                        obj25.f14193 = (int) (((f8 - f9) * f6) + f9);
                        int i10 = g71Var.f5977;
                        str19 = str23;
                        float f10 = g71Var.f5978;
                        if (i10 != 2) {
                            float f11 = Float.isNaN(f10) ? f4 : g71Var.f5978;
                            float f12 = tm1Var7.f14179;
                            float f13 = tm1Var6.f14179;
                            obj25.f14179 = f30.m5282(f12, f13, f11, f13);
                            if (!Float.isNaN(g71Var.f5979)) {
                                f4 = g71Var.f5979;
                            }
                        } else {
                            if (Float.isNaN(f10)) {
                                float f14 = tm1Var7.f14179;
                                float f15 = tm1Var6.f14179;
                                min = f30.m5282(f14, f15, f4, f15);
                            } else {
                                min = g71Var.f5978 * Math.min(f6, f5);
                            }
                            obj25.f14179 = min;
                            if (!Float.isNaN(g71Var.f5979)) {
                                f2 = g71Var.f5979;
                                obj25.f14180 = f2;
                                tm1Var5 = tm1Var6;
                            }
                        }
                        float f16 = tm1Var7.f14180;
                        float f17 = tm1Var6.f14180;
                        f2 = f30.m5282(f16, f17, f4, f17);
                        obj25.f14180 = f2;
                        tm1Var5 = tm1Var6;
                    } else {
                        str17 = str21;
                        str18 = str22;
                        str19 = str23;
                        int i11 = g71Var.f5977;
                        int i12 = g71Var.f15584;
                        if (i11 == 1) {
                            float f18 = i12 / 100.0f;
                            obj25.f14185 = f18;
                            obj25.f14183 = g71Var.f5985;
                            float f19 = Float.isNaN(g71Var.f5982) ? f18 : g71Var.f5982;
                            float f20 = Float.isNaN(g71Var.f5983) ? f18 : g71Var.f5983;
                            float f21 = tm1Var7.f14181 - tm1Var6.f14181;
                            float f22 = f18;
                            float f23 = tm1Var7.f14193 - tm1Var6.f14193;
                            obj25.f14184 = obj25.f14185;
                            if (!Float.isNaN(g71Var.f5978)) {
                                f22 = g71Var.f5978;
                            }
                            float f24 = (tm1Var6.f14181 / 2.0f) + tm1Var6.f14179;
                            float f25 = tm1Var6.f14180;
                            float f26 = tm1Var6.f14193;
                            float f27 = ((tm1Var7.f14181 / 2.0f) + tm1Var7.f14179) - f24;
                            float f28 = ((tm1Var7.f14193 / 2.0f) + tm1Var7.f14180) - ((f26 / 2.0f) + f25);
                            float f29 = f27 * f22;
                            float f30 = (f21 * f19) / 2.0f;
                            obj25.f14179 = (int) ((r8 + f29) - f30);
                            float f31 = f22 * f28;
                            float f32 = (f23 * f20) / 2.0f;
                            obj25.f14180 = (int) ((f25 + f31) - f32);
                            obj25.f14181 = (int) (r8 + r13);
                            obj25.f14193 = (int) (f26 + r15);
                            float f33 = !Float.isNaN(g71Var.f5979) ? g71Var.f5979 : 0.0f;
                            float f34 = (-f28) * f33;
                            float f35 = f27 * f33;
                            obj25.f14189 = 1;
                            float f36 = (int) ((tm1Var6.f14179 + f29) - f30);
                            float f37 = (int) ((tm1Var6.f14180 + f31) - f32);
                            obj25.f14179 = f36 + f34;
                            obj25.f14180 = f37 + f35;
                        } else if (i11 != 2) {
                            if (i11 != 3) {
                                float f38 = i12 / 100.0f;
                                obj25.f14185 = f38;
                                obj25.f14183 = g71Var.f5985;
                                float f39 = Float.isNaN(g71Var.f5982) ? f38 : g71Var.f5982;
                                float f40 = Float.isNaN(g71Var.f5983) ? f38 : g71Var.f5983;
                                float f41 = tm1Var7.f14181;
                                float f42 = tm1Var6.f14181;
                                float f43 = f41 - f42;
                                float f44 = tm1Var7.f14193;
                                float f45 = tm1Var6.f14193;
                                float f46 = f44 - f45;
                                obj25.f14184 = obj25.f14185;
                                float f47 = (f42 / 2.0f) + tm1Var6.f14179;
                                float f48 = tm1Var6.f14180;
                                float f49 = ((f41 / 2.0f) + tm1Var7.f14179) - f47;
                                float f50 = ((f44 / 2.0f) + tm1Var7.f14180) - ((f45 / 2.0f) + f48);
                                float f51 = (f43 * f39) / 2.0f;
                                obj25.f14179 = (int) (((f49 * f38) + r8) - f51);
                                float f52 = (f46 * f40) / 2.0f;
                                obj25.f14180 = (int) (((f50 * f38) + f48) - f52);
                                obj25.f14181 = (int) (f42 + r36);
                                obj25.f14193 = (int) (f45 + r44);
                                float f53 = Float.isNaN(g71Var.f5978) ? f38 : g71Var.f5978;
                                float f54 = !Float.isNaN(g71Var.f5979) ? g71Var.f5979 : f38;
                                obj25.f14189 = 0;
                                obj25.f14179 = (int) (((f50 * 0.0f) + ((f53 * f49) + tm1Var6.f14179)) - f51);
                                f = ((f50 * f54) + ((f49 * 0.0f) + tm1Var6.f14180)) - f52;
                            } else {
                                float f55 = i12 / 100.0f;
                                obj25.f14185 = f55;
                                obj25.f14183 = g71Var.f5985;
                                float f56 = Float.isNaN(g71Var.f5982) ? f55 : g71Var.f5982;
                                float f57 = Float.isNaN(g71Var.f5983) ? f55 : g71Var.f5983;
                                float f58 = tm1Var7.f14181;
                                float f59 = tm1Var6.f14181;
                                float f60 = f58 - f59;
                                float f61 = tm1Var7.f14193;
                                float f62 = tm1Var6.f14193;
                                float f63 = f61 - f62;
                                obj25.f14184 = obj25.f14185;
                                float f64 = (f59 / 2.0f) + tm1Var6.f14179;
                                float f65 = (f62 / 2.0f) + tm1Var6.f14180;
                                float f66 = (f58 / 2.0f) + tm1Var7.f14179;
                                float f67 = (f61 / 2.0f) + tm1Var7.f14180;
                                if (f64 <= f66) {
                                    f64 = f66;
                                    f66 = f64;
                                }
                                if (f65 <= f67) {
                                    f65 = f67;
                                    f67 = f65;
                                }
                                float f68 = f64 - f66;
                                float f69 = f65 - f67;
                                float f70 = (f60 * f56) / 2.0f;
                                obj25.f14179 = (int) (((f68 * f55) + r8) - f70);
                                float f71 = (f63 * f57) / 2.0f;
                                obj25.f14180 = (int) (((f69 * f55) + r8) - f71);
                                obj25.f14181 = (int) (f59 + r36);
                                obj25.f14193 = (int) (f62 + r44);
                                float f72 = Float.isNaN(g71Var.f5978) ? f55 : g71Var.f5978;
                                float f73 = !Float.isNaN(g71Var.f5979) ? g71Var.f5979 : f55;
                                obj25.f14189 = 0;
                                obj25.f14179 = (int) (((0.0f * f69) + ((f72 * f68) + tm1Var6.f14179)) - f70);
                                f = ((f69 * f73) + ((f68 * 0.0f) + tm1Var6.f14180)) - f71;
                            }
                            obj25.f14180 = (int) f;
                            obj25.f14182 = ne0.m7539(g71Var.f5981);
                            obj25.f14188 = g71Var.f5984;
                            if (Collections.binarySearch(arrayList4, obj25) == 0) {
                            }
                            arrayList4.add((-r8) - 1, obj25);
                            i6 = g71Var.f5980;
                            if (i6 == -1) {
                                this.f7895 = i6;
                            }
                        } else {
                            float f74 = i12 / 100.0f;
                            obj25.f14185 = f74;
                            obj25.f14183 = g71Var.f5985;
                            float f75 = Float.isNaN(g71Var.f5982) ? f74 : g71Var.f5982;
                            float f76 = Float.isNaN(g71Var.f5983) ? f74 : g71Var.f5983;
                            float f77 = tm1Var7.f14181;
                            float f78 = tm1Var6.f14181;
                            float f79 = f77 - f78;
                            float f80 = tm1Var7.f14193;
                            float f81 = tm1Var6.f14193;
                            float f82 = f80 - f81;
                            obj25.f14184 = obj25.f14185;
                            float f83 = (f78 / 2.0f) + tm1Var6.f14179;
                            float f84 = tm1Var6.f14180;
                            float f85 = (f77 / 2.0f) + tm1Var7.f14179;
                            float f86 = ((f80 / 2.0f) + tm1Var7.f14180) - ((f81 / 2.0f) + f84);
                            float f87 = f79 * f75;
                            obj25.f14179 = (int) ((((f85 - f83) * f74) + r8) - (f87 / 2.0f));
                            float f88 = f82 * f76;
                            obj25.f14180 = (int) (((f86 * f74) + f84) - (f88 / 2.0f));
                            obj25.f14181 = (int) (f78 + f87);
                            obj25.f14193 = (int) (f81 + f88);
                            obj25.f14189 = 2;
                            if (!Float.isNaN(g71Var.f5978)) {
                                obj25.f14179 = (int) (g71Var.f5978 * (i2 - ((int) obj25.f14181)));
                            }
                            if (!Float.isNaN(g71Var.f5979)) {
                                obj25.f14180 = (int) (g71Var.f5979 * (i3 - ((int) obj25.f14193)));
                            }
                        }
                        tm1Var5 = obj25;
                    }
                    obj25.f14186 = tm1Var5.f14186;
                    obj25.f14182 = ne0.m7539(g71Var.f5981);
                    obj25.f14188 = g71Var.f5984;
                    if (Collections.binarySearch(arrayList4, obj25) == 0) {
                    }
                    arrayList4.add((-r8) - 1, obj25);
                    i6 = g71Var.f5980;
                    if (i6 == -1) {
                    }
                } else {
                    str16 = str25;
                    str17 = str21;
                    str18 = str22;
                    str19 = str23;
                    str20 = str24;
                    if (w61Var instanceof a71) {
                        w61Var.mo3354(hashSet10);
                    } else if (w61Var instanceof i71) {
                        w61Var.mo3354(hashSet8);
                    } else if (w61Var instanceof k71) {
                        ArrayList arrayList7 = arrayList6 == null ? new ArrayList() : arrayList6;
                        arrayList7.add((k71) w61Var);
                        arrayList6 = arrayList7;
                    } else {
                        w61Var.mo6072(hashMap2);
                        w61Var.mo3354(hashSet9);
                    }
                }
                str26 = str27;
                str24 = str20;
                str25 = str16;
                str22 = str18;
                str21 = str17;
                str23 = str19;
            }
            str = str26;
            arrayList = arrayList6;
        } else {
            str = "translationZ";
            arrayList = null;
        }
        String str28 = str25;
        String str29 = str21;
        String str30 = str22;
        String str31 = str23;
        String str32 = str24;
        if (arrayList != null) {
            this.f7913 = (k71[]) arrayList.toArray(new k71[0]);
        }
        String str33 = "CUSTOM,";
        if (hashSet9.isEmpty()) {
            hashSet = hashSet8;
            obj = obj21;
            str2 = str;
            str3 = str30;
            str4 = str29;
            str5 = str31;
            hashSet2 = hashSet10;
            arrayList2 = arrayList4;
            obj2 = obj20;
            obj3 = obj22;
            obj4 = obj23;
            hashSet3 = hashSet9;
            tm1Var = tm1Var7;
            obj5 = obj24;
            tm1Var2 = tm1Var6;
        } else {
            this.f7915 = new HashMap();
            Iterator it4 = hashSet9.iterator();
            while (it4.hasNext()) {
                String str34 = (String) it4.next();
                if (!str34.startsWith("CUSTOM,")) {
                    hashSet5 = hashSet8;
                    str11 = str;
                    str12 = str30;
                    str13 = str29;
                    switch (str34.hashCode()) {
                        case -1249320806:
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj15 = obj18;
                            if (str34.equals(obj15)) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1249320805:
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            if (str34.equals(obj16)) {
                                obj19 = obj16;
                                obj15 = obj18;
                                c3 = 1;
                                break;
                            }
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        case -1225497657:
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            if (str34.equals(obj14)) {
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = 2;
                                break;
                            }
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        case -1225497656:
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            if (str34.equals(obj13)) {
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = 3;
                                break;
                            }
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        case -1225497655:
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            if (str34.equals(str11)) {
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = 4;
                                break;
                            }
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        case -1001078227:
                            str14 = str28;
                            str12 = str30;
                            str13 = str29;
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            if (str34.equals(obj12)) {
                                hashSet7 = hashSet9;
                                str28 = str14;
                                obj13 = obj24;
                                str11 = str;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = 5;
                                break;
                            }
                            str28 = str14;
                            str11 = str;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        case -908189618:
                            str14 = str28;
                            str12 = str30;
                            str13 = str29;
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            if (str34.equals(obj11)) {
                                arrayList3 = arrayList4;
                                str28 = str14;
                                obj12 = obj20;
                                str11 = str;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = 6;
                                break;
                            }
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            str28 = str14;
                            str11 = str;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        case -908189617:
                            str14 = str28;
                            str12 = str30;
                            str13 = str29;
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            if (str34.equals(obj10)) {
                                it2 = it4;
                                str28 = str14;
                                obj11 = obj21;
                                str11 = str;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = 7;
                                break;
                            }
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            str28 = str14;
                            str11 = str;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        case -797520672:
                            str14 = str28;
                            str12 = str30;
                            str13 = str29;
                            str15 = str31;
                            hashSet6 = hashSet10;
                            if (str34.equals("waveVariesBy")) {
                                str28 = str14;
                                obj10 = obj22;
                                str11 = str;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = '\b';
                                break;
                            }
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            str28 = str14;
                            str11 = str;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        case -760884510:
                            str14 = str28;
                            str12 = str30;
                            str13 = str29;
                            str15 = str31;
                            hashSet6 = hashSet10;
                            String str35 = str32;
                            if (str34.equals(str35)) {
                                str32 = str35;
                                str28 = str14;
                                obj10 = obj22;
                                str11 = str;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = '\t';
                                break;
                            } else {
                                str32 = str35;
                                obj10 = obj22;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                str28 = str14;
                                str11 = str;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj16 = obj19;
                                obj19 = obj16;
                                obj15 = obj18;
                                c3 = 65535;
                                break;
                            }
                        case -760884509:
                            str14 = str28;
                            str12 = str30;
                            str13 = str29;
                            str15 = str31;
                            if (str34.equals(str14)) {
                                c4 = '\n';
                                hashSet6 = hashSet10;
                                obj10 = obj22;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = c4;
                                str28 = str14;
                                str11 = str;
                                break;
                            }
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            str28 = str14;
                            str11 = str;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        case -40300674:
                            str15 = str31;
                            if (str34.equals(str12)) {
                                str14 = str28;
                                c4 = 11;
                                hashSet6 = hashSet10;
                                obj10 = obj22;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = c4;
                                str28 = str14;
                                str11 = str;
                                break;
                            } else {
                                hashSet6 = hashSet10;
                                str14 = str28;
                                obj10 = obj22;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                str28 = str14;
                                str11 = str;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj16 = obj19;
                                obj19 = obj16;
                                obj15 = obj18;
                                c3 = 65535;
                                break;
                            }
                        case -4379043:
                            str15 = str31;
                            if (str34.equals(str13)) {
                                str14 = str28;
                                c4 = '\f';
                                str12 = str30;
                                hashSet6 = hashSet10;
                                obj10 = obj22;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = c4;
                                str28 = str14;
                                str11 = str;
                                break;
                            } else {
                                str14 = str28;
                                str12 = str30;
                                hashSet6 = hashSet10;
                                obj10 = obj22;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                str28 = str14;
                                str11 = str;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj16 = obj19;
                                obj19 = obj16;
                                obj15 = obj18;
                                c3 = 65535;
                                break;
                            }
                        case 37232917:
                            str15 = str31;
                            if (str34.equals(str15)) {
                                str11 = str;
                                str12 = str30;
                                hashSet6 = hashSet10;
                                obj10 = obj22;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = '\r';
                                str13 = str29;
                                break;
                            } else {
                                str14 = str28;
                                str12 = str30;
                                str13 = str29;
                                hashSet6 = hashSet10;
                                obj10 = obj22;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                str28 = str14;
                                str11 = str;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj16 = obj19;
                                obj19 = obj16;
                                obj15 = obj18;
                                c3 = 65535;
                                break;
                            }
                        case 92909918:
                            if (str34.equals("alpha")) {
                                c5 = 14;
                                str11 = str;
                                str12 = str30;
                                str13 = str29;
                                hashSet6 = hashSet10;
                                obj10 = obj22;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = c5;
                                str15 = str31;
                                break;
                            }
                            str14 = str28;
                            str12 = str30;
                            str13 = str29;
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            str28 = str14;
                            str11 = str;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        case 156108012:
                            if (str34.equals("waveOffset")) {
                                c5 = 15;
                                str11 = str;
                                str12 = str30;
                                str13 = str29;
                                hashSet6 = hashSet10;
                                obj10 = obj22;
                                it2 = it4;
                                obj11 = obj21;
                                arrayList3 = arrayList4;
                                obj12 = obj20;
                                hashSet7 = hashSet9;
                                obj13 = obj24;
                                tm1Var3 = tm1Var6;
                                obj14 = obj23;
                                tm1Var4 = tm1Var7;
                                obj15 = obj18;
                                c3 = c5;
                                str15 = str31;
                                break;
                            }
                            str14 = str28;
                            str12 = str30;
                            str13 = str29;
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            str28 = str14;
                            str11 = str;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                        default:
                            str14 = str28;
                            str12 = str30;
                            str13 = str29;
                            str15 = str31;
                            hashSet6 = hashSet10;
                            obj10 = obj22;
                            it2 = it4;
                            obj11 = obj21;
                            arrayList3 = arrayList4;
                            obj12 = obj20;
                            str28 = str14;
                            str11 = str;
                            hashSet7 = hashSet9;
                            obj13 = obj24;
                            tm1Var3 = tm1Var6;
                            obj14 = obj23;
                            tm1Var4 = tm1Var7;
                            obj16 = obj19;
                            obj19 = obj16;
                            obj15 = obj18;
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case 0:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(5);
                            break;
                        case 1:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(6);
                            break;
                        case 2:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(9);
                            break;
                        case 3:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(10);
                            break;
                        case 4:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(11);
                            break;
                        case 5:
                            obj18 = obj15;
                            obj17 = obj14;
                            ?? o83Var = new o83();
                            o83Var.f10113 = false;
                            k83Var = o83Var;
                            break;
                        case 6:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(7);
                            break;
                        case 7:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(8);
                            break;
                        case '\b':
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(0);
                            break;
                        case '\t':
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(2);
                            break;
                        case '\n':
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(3);
                            break;
                        case 11:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(4);
                            break;
                        case '\f':
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(1);
                            break;
                        case '\r':
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new o83();
                            break;
                        case 14:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(0);
                            break;
                        case 15:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = new k83(0);
                            break;
                        default:
                            obj18 = obj15;
                            obj17 = obj14;
                            k83Var = null;
                            break;
                    }
                } else {
                    SparseArray sparseArray = new SparseArray();
                    String str36 = str34.split(",")[1];
                    Iterator it5 = arrayList5.iterator();
                    while (it5.hasNext()) {
                        w61 w61Var2 = (w61) it5.next();
                        HashSet hashSet11 = hashSet8;
                        HashMap hashMap3 = w61Var2.f15582;
                        if (hashMap3 != null && (evVar3 = (ev) hashMap3.get(str36)) != null) {
                            sparseArray.append(w61Var2.f15584, evVar3);
                        }
                        hashSet8 = hashSet11;
                    }
                    hashSet5 = hashSet8;
                    ?? o83Var2 = new o83();
                    String str37 = str34.split(",")[1];
                    o83Var2.f8869 = sparseArray;
                    str11 = str;
                    str12 = str30;
                    str13 = str29;
                    hashSet6 = hashSet10;
                    obj10 = obj22;
                    obj17 = obj23;
                    tm1Var4 = tm1Var7;
                    it2 = it4;
                    obj11 = obj21;
                    k83Var = o83Var2;
                    arrayList3 = arrayList4;
                    obj12 = obj20;
                    str15 = str31;
                    hashSet7 = hashSet9;
                    obj13 = obj24;
                    tm1Var3 = tm1Var6;
                }
                if (k83Var != null) {
                    k83Var.f10609 = str34;
                    this.f7915.put(str34, k83Var);
                }
                str31 = str15;
                str29 = str13;
                tm1Var7 = tm1Var4;
                tm1Var6 = tm1Var3;
                obj23 = obj17;
                hashSet8 = hashSet5;
                obj24 = obj13;
                str = str11;
                hashSet9 = hashSet7;
                obj20 = obj12;
                arrayList4 = arrayList3;
                obj21 = obj11;
                it4 = it2;
                obj22 = obj10;
                hashSet10 = hashSet6;
                str30 = str12;
            }
            hashSet = hashSet8;
            obj = obj21;
            str2 = str;
            str3 = str30;
            str4 = str29;
            str5 = str31;
            hashSet2 = hashSet10;
            arrayList2 = arrayList4;
            obj2 = obj20;
            obj3 = obj22;
            obj4 = obj23;
            hashSet3 = hashSet9;
            tm1Var = tm1Var7;
            obj5 = obj24;
            tm1Var2 = tm1Var6;
            if (arrayList5 != null) {
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    w61 w61Var3 = (w61) it6.next();
                    if (w61Var3 instanceof y61) {
                        w61Var3.mo3357(this.f7915);
                    }
                }
            }
            hm1Var.m5863(this.f7915, 0);
            hm1Var2.m5863(this.f7915, 100);
            Iterator it7 = this.f7915.keySet().iterator();
            while (it7.hasNext()) {
                String str38 = (String) it7.next();
                int intValue = (!hashMap2.containsKey(str38) || (num = (Integer) hashMap2.get(str38)) == null) ? 0 : num.intValue();
                Iterator it8 = it7;
                o83 o83Var3 = (o83) this.f7915.get(str38);
                if (o83Var3 != null) {
                    o83Var3.mo6721(intValue);
                }
                it7 = it8;
            }
        }
        if (hashSet.isEmpty()) {
            str6 = "CUSTOM,";
        } else {
            if (this.f7911 == null) {
                this.f7911 = new HashMap();
            }
            Iterator it9 = hashSet.iterator();
            while (it9.hasNext()) {
                String str39 = (String) it9.next();
                if (this.f7911.containsKey(str39)) {
                    str10 = str5;
                    hashMap = hashMap2;
                    it = it9;
                    str9 = str33;
                    obj7 = obj18;
                    obj8 = obj19;
                    obj6 = obj4;
                    obj9 = obj5;
                } else {
                    if (str39.startsWith(str33)) {
                        SparseArray sparseArray2 = new SparseArray();
                        it = it9;
                        String str40 = str39.split(",")[1];
                        Iterator it10 = arrayList5.iterator();
                        while (it10.hasNext()) {
                            String str41 = str33;
                            w61 w61Var4 = (w61) it10.next();
                            HashMap hashMap4 = hashMap2;
                            HashMap hashMap5 = w61Var4.f15582;
                            if (hashMap5 != null && (evVar2 = (ev) hashMap5.get(str40)) != null) {
                                sparseArray2.append(w61Var4.f15584, evVar2);
                            }
                            hashMap2 = hashMap4;
                            str33 = str41;
                        }
                        hashMap = hashMap2;
                        str9 = str33;
                        ?? u83Var = new u83();
                        u83Var.f12794 = new SparseArray();
                        u83Var.f12796 = str39.split(",")[1];
                        u83Var.f12797 = sparseArray2;
                        q83Var2 = u83Var;
                        obj7 = obj18;
                        obj8 = obj19;
                        obj6 = obj4;
                    } else {
                        hashMap = hashMap2;
                        it = it9;
                        str9 = str33;
                        switch (str39.hashCode()) {
                            case -1249320806:
                                obj7 = obj18;
                                obj8 = obj19;
                                obj6 = obj4;
                                if (str39.equals(obj7)) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1249320805:
                                obj8 = obj19;
                                obj6 = obj4;
                                if (str39.equals(obj8)) {
                                    obj7 = obj18;
                                    c = 1;
                                    break;
                                } else {
                                    obj7 = obj18;
                                    c = 65535;
                                    break;
                                }
                            case -1225497657:
                                obj6 = obj4;
                                if (str39.equals(obj6)) {
                                    obj7 = obj18;
                                    obj8 = obj19;
                                    c = 2;
                                    break;
                                }
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                            case -1225497656:
                                if (str39.equals(obj5)) {
                                    obj7 = obj18;
                                    obj8 = obj19;
                                    obj6 = obj4;
                                    c = 3;
                                    break;
                                }
                                obj6 = obj4;
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                            case -1225497655:
                                if (str39.equals(str2)) {
                                    obj7 = obj18;
                                    obj8 = obj19;
                                    obj6 = obj4;
                                    c = 4;
                                    break;
                                }
                                obj6 = obj4;
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                            case -1001078227:
                                if (str39.equals(obj2)) {
                                    obj7 = obj18;
                                    obj8 = obj19;
                                    obj6 = obj4;
                                    c = 5;
                                    break;
                                }
                                obj6 = obj4;
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                            case -908189618:
                                if (str39.equals(obj)) {
                                    obj7 = obj18;
                                    obj8 = obj19;
                                    obj6 = obj4;
                                    c = 6;
                                    break;
                                }
                                obj6 = obj4;
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                            case -908189617:
                                if (str39.equals(obj3)) {
                                    obj7 = obj18;
                                    obj8 = obj19;
                                    obj6 = obj4;
                                    c = 7;
                                    break;
                                }
                                obj6 = obj4;
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                            case -40300674:
                                if (str39.equals(str3)) {
                                    obj7 = obj18;
                                    obj8 = obj19;
                                    obj6 = obj4;
                                    c = '\b';
                                    break;
                                }
                                obj6 = obj4;
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                            case -4379043:
                                if (str39.equals(str4)) {
                                    obj7 = obj18;
                                    obj8 = obj19;
                                    obj6 = obj4;
                                    c = '\t';
                                    break;
                                }
                                obj6 = obj4;
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                            case 37232917:
                                if (str39.equals(str5)) {
                                    c2 = '\n';
                                    c = c2;
                                    obj7 = obj18;
                                    obj8 = obj19;
                                    obj6 = obj4;
                                    break;
                                }
                                obj6 = obj4;
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                            case 92909918:
                                if (str39.equals("alpha")) {
                                    c2 = 11;
                                    c = c2;
                                    obj7 = obj18;
                                    obj8 = obj19;
                                    obj6 = obj4;
                                    break;
                                }
                                obj6 = obj4;
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                            default:
                                obj6 = obj4;
                                obj7 = obj18;
                                obj8 = obj19;
                                c = 65535;
                                break;
                        }
                        str10 = str5;
                        switch (c) {
                            case 0:
                                q83Var = new q83(3);
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case 1:
                                q83Var = new q83(4);
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case 2:
                                q83Var = new q83(7);
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case 3:
                                q83Var = new q83(8);
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case 4:
                                q83Var = new q83(9);
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case 5:
                                ?? u83Var2 = new u83();
                                u83Var2.f13874 = false;
                                q83Var = u83Var2;
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case 6:
                                q83Var = new q83(5);
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case 7:
                                q83Var = new q83(6);
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case '\b':
                                q83Var = new q83(2);
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case '\t':
                                q83Var = new q83(1);
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case '\n':
                                q83Var = new u83();
                                q83Var2 = q83Var;
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            case 11:
                                str10 = str5;
                                q83Var2 = new q83(0);
                                obj9 = obj5;
                                q83Var2.f14493 = j;
                                break;
                            default:
                                q83Var2 = null;
                                break;
                        }
                        if (q83Var2 == null) {
                            q83Var2.f14491 = str39;
                            this.f7911.put(str39, q83Var2);
                        }
                    }
                    str10 = str5;
                    obj9 = obj5;
                    if (q83Var2 == null) {
                    }
                }
                obj4 = obj6;
                obj19 = obj8;
                obj5 = obj9;
                it9 = it;
                hashMap2 = hashMap;
                str33 = str9;
                str5 = str10;
                obj18 = obj7;
            }
            HashMap hashMap6 = hashMap2;
            str6 = str33;
            if (arrayList5 != null) {
                Iterator it11 = arrayList5.iterator();
                while (it11.hasNext()) {
                    w61 w61Var5 = (w61) it11.next();
                    if (w61Var5 instanceof i71) {
                        ((i71) w61Var5).m6073(this.f7911);
                    }
                }
            }
            for (String str42 : this.f7911.keySet()) {
                HashMap hashMap7 = hashMap6;
                ((u83) this.f7911.get(str42)).mo8769(hashMap7.containsKey(str42) ? ((Integer) hashMap7.get(str42)).intValue() : 0);
                hashMap6 = hashMap7;
            }
        }
        int size = arrayList2.size();
        int i13 = size + 2;
        tm1[] tm1VarArr = new tm1[i13];
        tm1VarArr[0] = tm1Var2;
        tm1VarArr[size + 1] = tm1Var;
        if (arrayList2.size() > 0 && this.f7895 == -1) {
            this.f7895 = 0;
        }
        Iterator it12 = arrayList2.iterator();
        int i14 = 1;
        while (it12.hasNext()) {
            tm1VarArr[i14] = (tm1) it12.next();
            i14++;
        }
        HashSet hashSet12 = new HashSet();
        for (String str43 : tm1Var.f14192.keySet()) {
            tm1 tm1Var8 = tm1Var2;
            if (tm1Var8.f14192.containsKey(str43)) {
                str8 = str6;
                hashSet4 = hashSet3;
                if (!hashSet4.contains(str8 + str43)) {
                    hashSet12.add(str43);
                }
            } else {
                hashSet4 = hashSet3;
                str8 = str6;
            }
            tm1Var2 = tm1Var8;
            str6 = str8;
            hashSet3 = hashSet4;
        }
        String[] strArr = (String[]) hashSet12.toArray(new String[0]);
        this.f7887 = strArr;
        this.f7888 = new int[strArr.length];
        int i15 = 0;
        while (true) {
            String[] strArr2 = this.f7887;
            int length = strArr2.length;
            if (i15 < length) {
                String str44 = strArr2[i15];
                this.f7888[i15] = 0;
                int i16 = 0;
                while (true) {
                    if (i16 >= i13) {
                        break;
                    }
                    if (!tm1VarArr[i16].f14192.containsKey(str44) || (evVar = (ev) tm1VarArr[i16].f14192.get(str44)) == null) {
                        i16++;
                    } else {
                        int[] iArr = this.f7888;
                        iArr[i15] = evVar.m5211() + iArr[i15];
                    }
                }
                i15++;
            } else {
                boolean z = tm1VarArr[0].f14188 != -1;
                int i17 = length + 18;
                boolean[] zArr = new boolean[i17];
                for (int i18 = 1; i18 < i13; i18++) {
                    tm1 tm1Var9 = tm1VarArr[i18];
                    tm1 tm1Var10 = tm1VarArr[i18 - 1];
                    boolean m9354 = tm1.m9354(tm1Var9.f14179, tm1Var10.f14179);
                    boolean m93542 = tm1.m9354(tm1Var9.f14180, tm1Var10.f14180);
                    zArr[0] = zArr[0] | tm1.m9354(tm1Var9.f14184, tm1Var10.f14184);
                    boolean z2 = m9354 | m93542 | z;
                    zArr[1] = zArr[1] | z2;
                    zArr[2] = z2 | zArr[2];
                    zArr[3] = zArr[3] | tm1.m9354(tm1Var9.f14181, tm1Var10.f14181);
                    zArr[4] = tm1.m9354(tm1Var9.f14193, tm1Var10.f14193) | zArr[4];
                }
                int i19 = 0;
                for (int i20 = 1; i20 < i17; i20++) {
                    if (zArr[i20]) {
                        i19++;
                    }
                }
                this.f7894 = new int[i19];
                int max = Math.max(2, i19);
                this.f7893 = new double[max];
                this.f7886 = new double[max];
                int i21 = 0;
                for (int i22 = 1; i22 < i17; i22++) {
                    if (zArr[i22]) {
                        this.f7894[i21] = i22;
                        i21++;
                    }
                }
                int[] iArr2 = {i13, this.f7894.length};
                Class cls = Double.TYPE;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
                double[] dArr2 = new double[i13];
                int i23 = 0;
                while (i23 < i13) {
                    tm1 tm1Var11 = tm1VarArr[i23];
                    double[] dArr3 = dArr[i23];
                    int[] iArr3 = this.f7894;
                    tm1[] tm1VarArr2 = tm1VarArr;
                    int i24 = 6;
                    float[] fArr = {tm1Var11.f14184, tm1Var11.f14179, tm1Var11.f14180, tm1Var11.f14181, tm1Var11.f14193, tm1Var11.f14194};
                    int i25 = 0;
                    int i26 = 0;
                    while (i25 < iArr3.length) {
                        if (iArr3[i25] < i24) {
                            dArr3[i26] = fArr[r12];
                            i26++;
                        }
                        i25++;
                        i24 = 6;
                    }
                    dArr2[i23] = tm1VarArr2[i23].f14185;
                    i23++;
                    tm1VarArr = tm1VarArr2;
                }
                tm1[] tm1VarArr3 = tm1VarArr;
                int i27 = 0;
                while (true) {
                    int[] iArr4 = this.f7894;
                    if (i27 < iArr4.length) {
                        if (iArr4[i27] < 6) {
                            String m9757 = vs1.m9757(new StringBuilder(), tm1.f14178[this.f7894[i27]], " [");
                            for (int i28 = 0; i28 < i13; i28++) {
                                StringBuilder m10436 = zw1.m10436(m9757);
                                m10436.append(dArr[i28][i27]);
                                m9757 = m10436.toString();
                            }
                        }
                        i27++;
                    } else {
                        this.f7899 = new qk0[this.f7887.length + 1];
                        int i29 = 0;
                        while (true) {
                            String[] strArr3 = this.f7887;
                            if (i29 >= strArr3.length) {
                                this.f7899[0] = qk0.m8553(this.f7895, dArr2, dArr);
                                if (tm1VarArr3[0].f14188 != -1) {
                                    int[] iArr5 = new int[i13];
                                    double[] dArr4 = new double[i13];
                                    double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i13, 2);
                                    for (int i30 = 0; i30 < i13; i30++) {
                                        iArr5[i30] = tm1VarArr3[i30].f14188;
                                        dArr4[i30] = r5.f14185;
                                        double[] dArr6 = dArr5[i30];
                                        dArr6[0] = r5.f14179;
                                        dArr6[1] = r5.f14180;
                                    }
                                    this.f7891 = new w8(iArr5, dArr4, dArr5);
                                }
                                this.f7916 = new HashMap();
                                if (arrayList5 != null) {
                                    Iterator it13 = hashSet2.iterator();
                                    float f89 = Float.NaN;
                                    while (it13.hasNext()) {
                                        String str45 = (String) it13.next();
                                        e73 m5086 = e73.m5086(str45);
                                        if (m5086 != null) {
                                            if (m5086.f4905 == 1 && Float.isNaN(f89)) {
                                                f89 = m6335();
                                            }
                                            m5086.f4908 = str45;
                                            this.f7916.put(str45, m5086);
                                        }
                                    }
                                    Iterator it14 = arrayList5.iterator();
                                    while (it14.hasNext()) {
                                        w61 w61Var6 = (w61) it14.next();
                                        if (w61Var6 instanceof a71) {
                                            ((a71) w61Var6).m3355(this.f7916);
                                        }
                                    }
                                    Iterator it15 = this.f7916.values().iterator();
                                    while (it15.hasNext()) {
                                        ((e73) it15.next()).m5087();
                                    }
                                    return;
                                }
                                return;
                            }
                            String str46 = strArr3[i29];
                            int i31 = 0;
                            int i32 = 0;
                            double[] dArr7 = null;
                            double[][] dArr8 = null;
                            while (i31 < i13) {
                                if (tm1VarArr3[i31].f14192.containsKey(str46)) {
                                    if (dArr8 == null) {
                                        dArr7 = new double[i13];
                                        ev evVar4 = (ev) tm1VarArr3[i31].f14192.get(str46);
                                        dArr8 = (double[][]) Array.newInstance((Class<?>) cls, i13, evVar4 == null ? 0 : evVar4.m5211());
                                    }
                                    tm1 tm1Var12 = tm1VarArr3[i31];
                                    dArr7[i32] = tm1Var12.f14185;
                                    double[] dArr9 = dArr8[i32];
                                    ev evVar5 = (ev) tm1Var12.f14192.get(str46);
                                    if (evVar5 != null) {
                                        if (evVar5.m5211() == 1) {
                                            dArr9[0] = evVar5.m5210();
                                        } else {
                                            int m5211 = evVar5.m5211();
                                            evVar5.m5209(new float[m5211]);
                                            int i33 = 0;
                                            int i34 = 0;
                                            while (i33 < m5211) {
                                                dArr9[i34] = r14[i33];
                                                i33++;
                                                str46 = str46;
                                                i34++;
                                                i29 = i29;
                                                i31 = i31;
                                            }
                                        }
                                    }
                                    i4 = i29;
                                    str7 = str46;
                                    i5 = i31;
                                    i32++;
                                } else {
                                    i4 = i29;
                                    str7 = str46;
                                    i5 = i31;
                                }
                                i31 = i5 + 1;
                                str46 = str7;
                                i29 = i4;
                            }
                            int i35 = i29;
                            double[] copyOf = Arrays.copyOf(dArr7, i32);
                            double[][] dArr10 = (double[][]) Arrays.copyOf(dArr8, i32);
                            int i36 = i35 + 1;
                            this.f7899[i36] = qk0.m8553(this.f7895, copyOf, dArr10);
                            i29 = i36;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m6339(tm1 tm1Var) {
        tm1Var.m9356((int) this.f7902.getX(), (int) this.f7902.getY(), this.f7902.getWidth(), this.f7902.getHeight());
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float m6340(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.f7890;
            if (f3 != 1.0d) {
                float f4 = this.f7889;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        ne0 ne0Var = this.f7896.f14182;
        Iterator it = this.f7918.iterator();
        float f5 = Float.NaN;
        while (it.hasNext()) {
            tm1 tm1Var = (tm1) it.next();
            ne0 ne0Var2 = tm1Var.f14182;
            if (ne0Var2 != null) {
                float f6 = tm1Var.f14185;
                if (f6 < f) {
                    ne0Var = ne0Var2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = tm1Var.f14185;
                }
            }
        }
        if (ne0Var == null) {
            return f;
        }
        float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
        double d = (f - f2) / f7;
        float mo5150 = f2 + (((float) ne0Var.mo5150(d)) * f7);
        if (fArr != null) {
            fArr[0] = (float) ne0Var.mo5151(d);
        }
        return mo5150;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6341(w61 w61Var) {
        this.f7910.add(w61Var);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m6342(double d, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f7899[0].mo3806(d, dArr);
        this.f7899[0].mo3801(d, dArr2);
        float f = 0.0f;
        Arrays.fill(fArr2, 0.0f);
        int[] iArr = this.f7894;
        tm1 tm1Var = this.f7896;
        float f2 = tm1Var.f14179;
        float f3 = tm1Var.f14180;
        float f4 = tm1Var.f14181;
        float f5 = tm1Var.f14193;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f9 = (float) dArr[i2];
            float f10 = (float) dArr2[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f2 = f9;
                f = f10;
            } else if (i3 == 2) {
                f3 = f9;
                f8 = f10;
            } else if (i3 == 3) {
                f4 = f9;
                f6 = f10;
            } else if (i3 == 4) {
                f5 = f9;
                f7 = f10;
            }
        }
        float f11 = (f6 / 2.0f) + f;
        float f12 = (f7 / 2.0f) + f8;
        jm1 jm1Var = tm1Var.f14191;
        if (jm1Var != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            jm1Var.m6342(d, fArr3, fArr4);
            float f13 = fArr3[0];
            float f14 = fArr3[1];
            float f15 = fArr4[0];
            float f16 = fArr4[1];
            double d2 = f2;
            double d3 = f3;
            float sin = (float) (((Math.sin(d3) * d2) + f13) - (f4 / 2.0f));
            f3 = (float) ((f14 - (Math.cos(d3) * d2)) - (f5 / 2.0f));
            double d4 = f;
            double d5 = f8;
            f2 = sin;
            f11 = (float) ((Math.cos(d3) * d5) + (Math.sin(d3) * d4) + f15);
            f12 = (float) ((Math.sin(d3) * d5) + (f16 - (Math.cos(d3) * d4)));
        }
        fArr[0] = (f4 / 2.0f) + f2 + 0.0f;
        fArr[1] = (f5 / 2.0f) + f3 + 0.0f;
        fArr2[0] = f11;
        fArr2[1] = f12;
    }
}
