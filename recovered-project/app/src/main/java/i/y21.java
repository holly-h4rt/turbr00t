package i;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.card.MaterialCardViewHelper;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.MalformedJsonException;
import i.ab2;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class y21 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final ne0 f16516;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final float[] f16517 = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ne0 f16518;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final ne0 f16519;

    static {
        int i2 = 6;
        f16518 = new ne0("RESUME_TOKEN", i2);
        f16519 = new ne0("NO_OWNER", i2);
        f16516 = new ne0("NO_VALUE", i2);
    }

    public static final boolean O(char c, char c2, boolean z) {
        char upperCase;
        char upperCase2;
        if (c != c2) {
            return z && ((upperCase = Character.toUpperCase(c)) == (upperCase2 = Character.toUpperCase(c2)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2));
        }
        return true;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static void m9970(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static int m9971(int i2) {
        int i3 = (i2 & (~(i2 >> 31))) - 255;
        return (i3 & (i3 >> 31)) + 255;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final void m9972(p72 p72Var, Throwable th) {
        if (p72Var != null) {
            if (th == null) {
                p72Var.close();
                return;
            }
            try {
                vs1.m9755(p72Var);
            } catch (Throwable th2) {
                uv2.m9561(th, th2);
            }
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m9973(String str) {
        if (str.length() > 10000) {
            throw new NumberFormatException(ab2.AnonymousClass0.m("Number string too large: ", str.substring(0, 30), "..."));
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m9974(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            l50.m6673(m9984(i2, i3, "index"));
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m9975(boolean z) {
        if (z) {
            return;
        }
        ab2.m3402();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m9976(int i2, int i3) {
        String m6878;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                m6878 = lt2.m6878("%s (%s) must not be negative", "index", Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    jk.m6316(f30.m5276(i3, "negative size: "));
                    return;
                }
                m6878 = lt2.m6878("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(m6878);
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static void m9977(int i2) {
        if (2 > i2 || i2 >= 37) {
            StringBuilder m10439 = zw1.m10439(i2, "radix ", " was not in valid range ");
            m10439.append(new p21(2, 36, 1));
            throw new IllegalArgumentException(m10439.toString());
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m9978(int i2, int i3, int i4) {
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            throw new IndexOutOfBoundsException((i2 < 0 || i2 > i4) ? m9984(i2, i4, "start index") : (i3 < 0 || i3 > i4) ? m9984(i3, i4, "end index") : lt2.m6878("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2)));
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static ArrayList m9979(Object obj, ArrayList arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static boolean m9980(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final void m9981(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r18 >= r8) goto L8;
     */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m9982(boolean z, int i2, gc gcVar, long j, long j2, int i3, boolean z2, long j3, long j4, long j5, long j6) {
        long j7;
        gcVar.getClass();
        if (j6 != Long.MAX_VALUE && z2) {
            if (i3 != 0) {
                j7 = j2 + 900000;
            }
            return j6;
        }
        if (z) {
            long scalb = gcVar == gc.f6091 ? j * i2 : Math.scalb((float) j, i2 - 1);
            if (scalb > 18000000) {
                scalb = 18000000;
            }
            return j2 + scalb;
        }
        if (!z2) {
            if (j2 == -1) {
                return Long.MAX_VALUE;
            }
            return j2 + j3;
        }
        j7 = i3 == 0 ? j2 + j3 : j2 + j5;
        if (j4 != j5 && i3 == 0) {
            return (j5 - j4) + j7;
        }
        return j7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, i.z32] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m9983(tm0 tm0Var, wl0 wl0Var, cx cxVar) {
        fm0 fm0Var;
        int i2;
        Throwable th;
        z32 z32Var;
        Throwable th2;
        a51 a51Var;
        CancellationException mo3329;
        if (cxVar instanceof fm0) {
            fm0 fm0Var2 = (fm0) cxVar;
            int i3 = fm0Var2.f5671;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fm0Var2.f5671 = i3 - Integer.MIN_VALUE;
                fm0Var = fm0Var2;
                Object obj = fm0Var.f5670;
                i2 = fm0Var.f5671;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    ?? obj2 = new Object();
                    try {
                        wl0 a80Var = new a80(wl0Var, obj2);
                        fm0Var.f5669 = obj2;
                        fm0Var.f5671 = 1;
                        Object mo3458 = tm0Var.mo3458(a80Var, fm0Var);
                        ux uxVar = ux.f14912;
                        if (mo3458 == uxVar) {
                            return uxVar;
                        }
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        z32Var = obj2;
                    }
                } else {
                    if (i2 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z32Var = fm0Var.f5669;
                    try {
                        qk0.m8597(obj);
                        return null;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                th2 = (Throwable) z32Var.f17119;
                if (th2 == null && th2.equals(th)) {
                    throw th;
                }
                a51Var = (a51) fm0Var.getContext().mo5993(p12.f11460);
                if (a51Var == null && a51Var.isCancelled() && (mo3329 = a51Var.mo3329()) != null && mo3329.equals(th)) {
                    throw th;
                }
                if (th2 != null) {
                    return th;
                }
                if (th instanceof CancellationException) {
                    uv2.m9561(th2, th);
                    throw th2;
                }
                uv2.m9561(th, th2);
                throw th;
            }
        }
        fm0Var = new cx(cxVar);
        Object obj3 = fm0Var.f5670;
        i2 = fm0Var.f5671;
        if (i2 != 0) {
        }
        th2 = (Throwable) z32Var.f17119;
        if (th2 == null) {
        }
        a51Var = (a51) fm0Var.getContext().mo5993(p12.f11460);
        if (a51Var == null) {
        }
        if (th2 != null) {
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static String m9984(int i2, int i3, String str) {
        if (i2 < 0) {
            return lt2.m6878("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return lt2.m6878("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        jk.m6316(f30.m5276(i3, "negative size: "));
        return null;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m9985(int i2, int i3, float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float f2 = 1.0f - max;
        return Color.rgb(Math.round((Color.red(i3) * max) + (Color.red(i2) * f2)), Math.round((Color.green(i3) * max) + (Color.green(i2) * f2)), Math.round((Color.blue(i3) * max) + (Color.blue(i2) * f2)));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final e72 m9986(int i2, float f, hx hxVar, List list) {
        float[] fArr = new float[i2 << 1];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            long m5039 = e10.m5039(f43.m5302(f, (f43.f5390 / i2) * 2.0f * i4), gl0.m5679(0.0f, 0.0f));
            int i5 = i3 + 1;
            fArr[i3] = e10.m5023(m5039);
            i3 += 2;
            fArr[i5] = e10.m5017(m5039);
        }
        return m9988(fArr, hxVar, list, 0.0f, 0.0f);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ae2 m9987() {
        return new ae2(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final e72 m9988(float[] fArr, hx hxVar, List list, float f, float f2) {
        String str;
        float f3;
        long m5679;
        int i2;
        int i3;
        ArrayList arrayList;
        List m8502;
        float m5023;
        float m5017;
        float m50232;
        float m50172;
        hx hxVar2;
        float f4 = 1.0f;
        Float valueOf = Float.valueOf(1.0f);
        fArr.getClass();
        hxVar.getClass();
        int length = fArr.length;
        if (length >= 6) {
            int i4 = 1;
            if (length % 2 == 1) {
                str = "The vertices array should have even size";
            } else {
                if (list == null || (list.size() << 1) == length) {
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = length / 2;
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = 0;
                    int i7 = 0;
                    while (i7 < i5) {
                        hx hxVar3 = (list == null || (hxVar2 = (hx) list.get(i7)) == null) ? hxVar : hxVar2;
                        int i8 = (((i7 + i5) - 1) % i5) << 1;
                        int i9 = i7 + 1;
                        int i10 = (i9 % i5) << 1;
                        int i11 = i7 << 1;
                        arrayList3.add(new d72(gl0.m5679(fArr[i8], fArr[i8 + 1]), gl0.m5679(fArr[i11], fArr[i11 + 1]), gl0.m5679(fArr[i10], fArr[i10 + 1]), hxVar3));
                        i7 = i9;
                    }
                    r21 m3648 = b23.m3648(0, i5);
                    ArrayList arrayList4 = new ArrayList(nr.m7566(m3648, 10));
                    Iterator it = m3648.iterator();
                    while (true) {
                        q21 q21Var = (q21) it;
                        f3 = 0.0f;
                        if (!q21Var.f11955) {
                            break;
                        }
                        int nextInt = q21Var.nextInt();
                        int i12 = (nextInt + 1) % i5;
                        float f5 = ((d72) arrayList3.get(nextInt)).f4263 + ((d72) arrayList3.get(i12)).f4263;
                        float m4782 = ((d72) arrayList3.get(i12)).m4782() + ((d72) arrayList3.get(nextInt)).m4782();
                        int i13 = nextInt << 1;
                        float f6 = fArr[i13];
                        float f7 = fArr[i13 + 1];
                        int i14 = i12 << 1;
                        float f8 = f6 - fArr[i14];
                        float f9 = f7 - fArr[i14 + 1];
                        float f10 = f43.f5390;
                        float sqrt = (float) Math.sqrt((f9 * f9) + (f8 * f8));
                        arrayList4.add(f5 > sqrt ? new ut1(Float.valueOf(sqrt / f5), Float.valueOf(0.0f)) : m4782 > sqrt ? new ut1(valueOf, Float.valueOf((sqrt - f5) / (m4782 - f5))) : new ut1(valueOf, valueOf));
                    }
                    int i15 = 0;
                    while (i15 < i5) {
                        int i16 = 2;
                        float[] fArr2 = new float[2];
                        float f11 = f4;
                        int i17 = i6;
                        while (i17 < i16) {
                            float f12 = f3;
                            ut1 ut1Var = (ut1) arrayList4.get((((i15 + i5) - 1) + i17) % i5);
                            int i18 = i16;
                            float m5282 = f30.m5282(((d72) arrayList3.get(i15)).m4782(), ((d72) arrayList3.get(i15)).f4263, ((Number) ut1Var.f14852).floatValue(), ((d72) arrayList3.get(i15)).f4263 * ((Number) ut1Var.f14851).floatValue());
                            int i19 = i6 + 1;
                            int length2 = fArr2.length;
                            if (length2 < i19) {
                                fArr2 = Arrays.copyOf(fArr2, Math.max(i19, (length2 * 3) / 2));
                            }
                            fArr2[i6] = m5282;
                            i17++;
                            f3 = f12;
                            i16 = i18;
                            i6 = i19;
                        }
                        float f13 = f3;
                        int i20 = i16;
                        d72 d72Var = (d72) arrayList3.get(i15);
                        if (i6 > 0) {
                            float f14 = fArr2[i17];
                            if (i4 < i6) {
                                float f15 = fArr2[i4];
                                long j = d72Var.f4258;
                                int i21 = i4;
                                int i22 = i5;
                                long j2 = d72Var.f4260;
                                float f16 = d72Var.f4259;
                                long j3 = d72Var.f4264;
                                float min = Math.min(f14, f15);
                                float f17 = d72Var.f4263;
                                if (f17 < 1.0E-4f || min < 1.0E-4f || f16 < 1.0E-4f) {
                                    i2 = i15;
                                    i3 = length;
                                    arrayList = arrayList4;
                                    d72Var.f4261 = j3;
                                    float m50233 = e10.m5023(j3);
                                    float m50173 = e10.m5017(j3);
                                    float m50234 = e10.m5023(j3);
                                    float m50174 = e10.m5017(j3);
                                    m8502 = qe3.m8502(ji.m6274(m50233, m50173, f43.m5306(m50233, m50234, 0.33333334f), f43.m5306(m50173, m50174, 0.33333334f), f43.m5306(m50233, m50234, 0.6666667f), f43.m5306(m50173, m50174, 0.6666667f), m50234, m50174));
                                } else {
                                    float min2 = Math.min(min, f17);
                                    float m4781 = d72Var.m4781(f14);
                                    float m47812 = d72Var.m4781(f15);
                                    float f18 = (f16 * min2) / f17;
                                    float f19 = f43.f5390;
                                    int i23 = i15;
                                    i3 = length;
                                    arrayList = arrayList4;
                                    d72Var.f4261 = e10.m5039(j3, e10.m5053(e10.m5019(e10.m5030(e10.m5039(j2, j), 2.0f)), (float) Math.sqrt((min2 * min2) + (f18 * f18))));
                                    long m5039 = e10.m5039(j3, e10.m5053(j2, min2));
                                    long m50392 = e10.m5039(j3, e10.m5053(j, min2));
                                    py m4780 = d72.m4780(min2, m4781, d72Var.f4264, d72Var.f4265, m5039, m50392, d72Var.f4261, f18);
                                    py m47802 = d72.m4780(min2, m47812, d72Var.f4264, d72Var.f4266, m50392, m5039, d72Var.f4261, f18);
                                    float m8286 = m47802.m8286();
                                    float m8285 = m47802.m8285();
                                    float[] fArr3 = m47802.f11894;
                                    py m6274 = ji.m6274(m8286, m8285, fArr3[4], fArr3[5], fArr3[i20], fArr3[3], fArr3[i17], fArr3[i21]);
                                    float m50235 = e10.m5023(d72Var.f4261);
                                    float m50175 = e10.m5017(d72Var.f4261);
                                    float m82862 = m4780.m8286();
                                    float m82852 = m4780.m8285();
                                    float[] fArr4 = m6274.f11894;
                                    float f20 = fArr4[i17];
                                    float f21 = fArr4[i21];
                                    long m5304 = f43.m5304(m82862 - m50235, m82852 - m50175);
                                    float f22 = f20 - m50235;
                                    float f23 = f21 - m50175;
                                    i2 = i23;
                                    long m53042 = f43.m5304(f22, f23);
                                    long m56792 = gl0.m5679(-e10.m5017(m5304), e10.m5023(m5304));
                                    long m56793 = gl0.m5679(-e10.m5017(m53042), e10.m5023(m53042));
                                    float m50176 = (e10.m5017(m56792) * f23) + (e10.m5023(m56792) * f22);
                                    float m5031 = e10.m5031(m5304, m53042);
                                    if (m5031 > 0.999f) {
                                        m5023 = f43.m5306(m82862, f20, 0.33333334f);
                                        m5017 = f43.m5306(m82852, f21, 0.33333334f);
                                        m50232 = f43.m5306(m82862, f20, 0.6666667f);
                                        m50172 = f43.m5306(m82852, f21, 0.6666667f);
                                    } else {
                                        float sqrt2 = (((float) Math.sqrt((r12 * r12) + (r10 * r10))) * 4.0f) / 3.0f;
                                        float sqrt3 = (((((float) Math.sqrt(r12 * 2.0f)) - ((float) Math.sqrt(f11 - (m5031 * m5031)))) * sqrt2) / (f11 - m5031)) * (m50176 >= f13 ? f11 : -1.0f);
                                        m5023 = (e10.m5023(m56792) * sqrt3) + m82862;
                                        m5017 = (e10.m5017(m56792) * sqrt3) + m82852;
                                        m50232 = f20 - (e10.m5023(m56793) * sqrt3);
                                        m50172 = f21 - (e10.m5017(m56793) * sqrt3);
                                    }
                                    m8502 = mr.m7318(m4780, ji.m6274(m82862, m82852, m5023, m5017, m50232, m50172, f20, f21), m6274);
                                }
                                arrayList2.add(m8502);
                                i15 = i2 + 1;
                                f3 = f13;
                                i5 = i22;
                                f4 = f11;
                                i6 = i17;
                                i4 = i21;
                                length = i3;
                                arrayList4 = arrayList;
                            }
                        }
                        l50.m6673("Index must be between 0 and size");
                        return null;
                    }
                    int i24 = length;
                    int i25 = i4;
                    int i26 = i5;
                    int i27 = i6;
                    float f24 = f3;
                    ArrayList arrayList5 = new ArrayList();
                    int i28 = i27;
                    while (i28 < i26) {
                        int i29 = i28 + 1;
                        int i30 = i29 % i26;
                        int i31 = i28 << 1;
                        long m56794 = gl0.m5679(fArr[i31], fArr[i31 + 1]);
                        int i32 = (((i28 + i26) - 1) % i26) << 1;
                        long m56795 = gl0.m5679(fArr[i32], fArr[i32 + 1]);
                        int i33 = i30 << 1;
                        long m56796 = gl0.m5679(fArr[i33], fArr[i33 + 1]);
                        long m5047 = e10.m5047(m56794, m56795);
                        long m50472 = e10.m5047(m56796, m56794);
                        arrayList5.add(new wi0((List) arrayList2.get(i28), m56794, ((d72) arrayList3.get(i28)).f4261, (e10.m5017(m50472) * e10.m5023(m5047)) - (e10.m5023(m50472) * e10.m5017(m5047)) > f24 ? i25 : i27));
                        float m82863 = ((py) lr.m6846((List) arrayList2.get(i28))).m8286();
                        float m82853 = ((py) lr.m6846((List) arrayList2.get(i28))).m8285();
                        float f25 = ((py) lr.m6823((List) arrayList2.get(i30))).f11894[i27];
                        float f26 = ((py) lr.m6823((List) arrayList2.get(i30))).f11894[i25];
                        arrayList5.add(new yi0(qe3.m8502(ji.m6274(m82863, m82853, f43.m5306(m82863, f25, 0.33333334f), f43.m5306(m82853, f26, 0.33333334f), f43.m5306(m82863, f25, 0.6666667f), f43.m5306(m82853, f26, 0.6666667f), f25, f26))));
                        i28 = i29;
                    }
                    if (f == Float.MIN_VALUE || f2 == Float.MIN_VALUE) {
                        float f27 = f24;
                        float f28 = f27;
                        int i34 = i27;
                        while (i34 < i24) {
                            int i35 = i34 + 1;
                            f28 += fArr[i34];
                            i34 += 2;
                            f27 += fArr[i35];
                        }
                        float f29 = i24;
                        m5679 = gl0.m5679((f28 / f29) / 2.0f, (f27 / f29) / 2.0f);
                    } else {
                        m5679 = gl0.m5679(f, f2);
                    }
                    return new e72(arrayList5, Float.intBitsToFloat((int) (m5679 >> 32)), Float.intBitsToFloat((int) (m5679 & 4294967295L)));
                }
                str = "perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)";
            }
        } else {
            str = "Polygons must have at least 3 vertices";
        }
        jk.m6316(str);
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [i.s71, java.lang.Object, i.lx2] */
    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static s71 m9989(u71 u71Var, lq0 lq0Var) {
        lq0Var.getClass();
        int ordinal = u71Var.ordinal();
        if (ordinal == 0) {
            return new al2(lq0Var);
        }
        if (ordinal == 1) {
            return new ra2(lq0Var);
        }
        if (ordinal != 2) {
            jw0.m6365();
            return null;
        }
        ?? obj = new Object();
        obj.f9192 = lq0Var;
        obj.f9193 = p12.f11456;
        return obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004d, code lost:
    
        if (r2.m9612().f10798 == false) goto L40;
     */
    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m9990(v52 v52Var, ma maVar) {
        int i2 = v52Var.f15012;
        if (i2 != 200 && i2 != 410 && i2 != 414 && i2 != 501 && i2 != 203 && i2 != 204) {
            if (i2 != 307) {
                if (i2 != 308 && i2 != 404 && i2 != 405) {
                    switch (i2) {
                        case MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION /* 300 */:
                        case 301:
                            break;
                        case 302:
                            break;
                        default:
                            return false;
                    }
                }
            }
            if (v52.m9610(v52Var, "Expires") == null) {
                if (v52Var.m9612().f10807 == -1) {
                    if (!v52Var.m9612().f10799) {
                    }
                }
            }
        }
        if (!v52Var.m9612().f10805) {
            om omVar = (om) maVar.f9492;
            if (omVar == null) {
                int i3 = om.f10794;
                omVar = e10.m5040((it0) maVar.f9497);
                maVar.f9492 = omVar;
            }
            if (!omVar.f10805) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static boolean m9991(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static ix m9992(ix ixVar, jx jxVar) {
        jxVar.getClass();
        if (m9980(ixVar.getKey(), jxVar)) {
            return ixVar;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, i.z32] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [i.z32] */
    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m9993(ul0 ul0Var, cx cxVar) {
        pm0 pm0Var;
        int i2;
        ?? obj;
        f e;
        nm0 nm0Var;
        z32 z32Var;
        if (cxVar instanceof pm0) {
            pm0 pm0Var2 = (pm0) cxVar;
            int i3 = pm0Var2.f11749;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pm0Var2.f11749 = i3 - Integer.MIN_VALUE;
                pm0Var = pm0Var2;
                Object obj2 = pm0Var.f11750;
                i2 = pm0Var.f11749;
                int i4 = 1;
                if (i2 != 0) {
                    qk0.m8597(obj2);
                    obj = new Object();
                    nm0 nm0Var2 = new nm0(obj, i4);
                    try {
                        pm0Var.f11747 = obj;
                        pm0Var.f11748 = nm0Var2;
                        pm0Var.f11749 = 1;
                        Object mo3458 = ul0Var.mo3458(nm0Var2, pm0Var);
                        Object obj3 = ux.f14912;
                        z32Var = obj;
                        if (mo3458 == obj3) {
                            return obj3;
                        }
                    } catch (f e2) {
                        e = e2;
                        nm0Var = nm0Var2;
                        if (e.f5289 == nm0Var) {
                            throw e;
                        }
                        bd3.m3763(pm0Var.getContext());
                        z32Var = obj;
                        return z32Var.f17119;
                    }
                } else {
                    if (i2 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    nm0Var = pm0Var.f11748;
                    obj = pm0Var.f11747;
                    try {
                        qk0.m8597(obj2);
                        z32Var = obj;
                    } catch (f e3) {
                        e = e3;
                        if (e.f5289 == nm0Var) {
                        }
                    }
                }
                return z32Var.f17119;
            }
        }
        pm0Var = new cx(cxVar);
        Object obj22 = pm0Var.f11750;
        i2 = pm0Var.f11749;
        int i42 = 1;
        if (i2 != 0) {
        }
        return z32Var.f17119;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final ul0 m9994(xd2 xd2Var, kx kxVar, int i2, al alVar) {
        return ((i2 == 0 || i2 == -3) && alVar == al.f2770) ? xd2Var : new hp(xd2Var, kxVar, i2, alVar);
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static final jy m9995(z63 z63Var) {
        return z63Var instanceof zs0 ? ((zs0) z63Var).getDefaultViewModelCreationExtras() : iy.f7456;
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static bx m9996(bx bxVar) {
        bx intercepted;
        bxVar.getClass();
        cx cxVar = bxVar instanceof cx ? (cx) bxVar : null;
        return (cxVar == null || (intercepted = cxVar.intercepted()) == null) ? bxVar : intercepted;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static int m9997(r32 r32Var, ws1 ws1Var, View view, View view2, androidx.recyclerview.widget.r rVar, boolean z, boolean z2) {
        if (rVar.getChildCount() == 0 || r32Var.m8759() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z2 ? Math.max(0, (r32Var.m8759() - Math.max(rVar.getPosition(view), rVar.getPosition(view2))) - 1) : Math.max(0, Math.min(rVar.getPosition(view), rVar.getPosition(view2)));
        if (z) {
            return Math.round((max * (Math.abs(ws1Var.mo2515(view2) - ws1Var.mo2508(view)) / (Math.abs(rVar.getPosition(view) - rVar.getPosition(view2)) + 1))) + (ws1Var.mo2504() - ws1Var.mo2508(view)));
        }
        return max;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static int m9998(r32 r32Var, ws1 ws1Var, View view, View view2, androidx.recyclerview.widget.r rVar, boolean z) {
        if (rVar.getChildCount() == 0 || r32Var.m8759() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return r32Var.m8759();
        }
        return (int) (((ws1Var.mo2515(view2) - ws1Var.mo2508(view)) / (Math.abs(rVar.getPosition(view) - rVar.getPosition(view2)) + 1)) * r32Var.m8759());
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static int m9999(r32 r32Var, ws1 ws1Var, View view, View view2, androidx.recyclerview.widget.r rVar, boolean z) {
        if (rVar.getChildCount() == 0 || r32Var.m8759() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(rVar.getPosition(view) - rVar.getPosition(view2)) + 1;
        }
        return Math.min(ws1Var.mo2505(), ws1Var.mo2515(view2) - ws1Var.mo2508(view));
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final qg0 m10000(Enum[] enumArr) {
        enumArr.getClass();
        return new qg0(enumArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, i.z32] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [i.z32] */
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m10001(yv yvVar, cx cxVar) {
        om0 om0Var;
        int i2;
        ?? obj;
        f e;
        nm0 nm0Var;
        z32 z32Var;
        Object obj2;
        ne0 ne0Var = uv2.f14893;
        if (cxVar instanceof om0) {
            om0 om0Var2 = (om0) cxVar;
            int i3 = om0Var2.f10810;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                om0Var2.f10810 = i3 - Integer.MIN_VALUE;
                om0Var = om0Var2;
                Object obj3 = om0Var.f10811;
                i2 = om0Var.f10810;
                if (i2 != 0) {
                    qk0.m8597(obj3);
                    obj = new Object();
                    obj.f17119 = ne0Var;
                    nm0 nm0Var2 = new nm0(obj, 0);
                    try {
                        om0Var.f10808 = obj;
                        om0Var.f10809 = nm0Var2;
                        om0Var.f10810 = 1;
                        Object mo3458 = yvVar.mo3458(nm0Var2, om0Var);
                        Object obj4 = ux.f14912;
                        z32Var = obj;
                        if (mo3458 == obj4) {
                            return obj4;
                        }
                    } catch (f e2) {
                        e = e2;
                        nm0Var = nm0Var2;
                        if (e.f5289 == nm0Var) {
                            throw e;
                        }
                        bd3.m3763(om0Var.getContext());
                        z32Var = obj;
                        obj2 = z32Var.f17119;
                        if (obj2 != ne0Var) {
                        }
                    }
                } else {
                    if (i2 != 1) {
                        jk.m6318("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    nm0Var = om0Var.f10809;
                    obj = om0Var.f10808;
                    try {
                        qk0.m8597(obj3);
                        z32Var = obj;
                    } catch (f e3) {
                        e = e3;
                        if (e.f5289 == nm0Var) {
                        }
                    }
                }
                obj2 = z32Var.f17119;
                if (obj2 != ne0Var) {
                    return obj2;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        om0Var = new cx(cxVar);
        Object obj32 = om0Var.f10811;
        i2 = om0Var.f10810;
        if (i2 != 0) {
        }
        obj2 = z32Var.f17119;
        if (obj2 != ne0Var) {
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final ul0 m10002(ul0 ul0Var) {
        boolean z = ul0Var instanceof wq0;
        vf0 vf0Var = vf0.f15229;
        al alVar = al.f2771;
        return z ? ((wq0) ul0Var).mo3459(vf0Var, 0, alVar) : new hp(ul0Var, vf0Var, 0, alVar);
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final ul0 m10003(ul0 ul0Var) {
        return ((ul0Var instanceof xh2) || (ul0Var instanceof b80)) ? ul0Var : new b80(ul0Var);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static int m10004(int i2, int i3) {
        if (i2 < i3) {
            return -1;
        }
        return i2 == i3 ? 0 : 1;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static int m10005(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static String m10006(int i2) {
        Object[] objArr = {Integer.valueOf(Color.red(i2)), Integer.valueOf(Color.green(i2)), Integer.valueOf(Color.blue(i2)), Double.valueOf(Color.alpha(i2) / 255.0d)};
        int i3 = q23.f11970;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static float m10007(boolean z, long j, int i2) {
        if (-10 <= i2 && i2 <= 10 && Long.compare(Long.MIN_VALUE ^ j, -9223372036837998593L) <= 0) {
            float f = (float) j;
            float[] fArr = f16517;
            float f2 = i2 < 0 ? f / fArr[-i2] : f * fArr[i2];
            return z ? -f2 : f2;
        }
        long j2 = qk0.f12348[i2 + 325];
        long j3 = ((i2 * 217706) >> 16) + 191;
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(j);
        long j4 = mi0.m7272(j << numberOfLeadingZeros, j2).f8999;
        long j5 = j4 >>> 63;
        long j6 = j4 >>> ((int) (38 + j5));
        int i3 = numberOfLeadingZeros + ((int) (j5 ^ 1));
        long j7 = j4 & 274877906943L;
        if (j7 != 274877906943L) {
            if (j7 != 0 || (3 & j6) != 1) {
                long j8 = (j6 + 1) >>> 1;
                if (j8 >= 16777216) {
                    i3--;
                    j8 = 8388608;
                }
                long j9 = j8 & (-8388609);
                long j10 = j3 - i3;
                if (j10 >= 1 && j10 <= 254) {
                    return Float.intBitsToFloat((int) (j9 | (j10 << 23) | (z ? 2147483648L : 0L)));
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static void m10008(String str) {
        RuntimeException runtimeException = new RuntimeException(f30.m5288("lateinit property ", str, " has not been initialized"));
        m10011(runtimeException, y21.class.getName());
        throw runtimeException;
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static String m10009(int i2) {
        return d43.m4568(m10018(i2));
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static final void m10010(qn qnVar, bx bxVar, boolean z) {
        Object m8682 = qnVar.m8682();
        Throwable mo8671 = qnVar.mo8671(m8682);
        Object a62Var = mo8671 != null ? new a62(mo8671) : qnVar.mo8672(m8682);
        if (!z) {
            bxVar.resumeWith(a62Var);
            return;
        }
        bxVar.getClass();
        p70 p70Var = (p70) bxVar;
        cx cxVar = p70Var.f11552;
        Object obj = p70Var.f11554;
        kx context = cxVar.getContext();
        Object m8543 = qe3.m8543(context, obj);
        tw2 m6897 = m8543 != qe3.f12270 ? lt2.m6897(cxVar, context, m8543) : null;
        try {
            cxVar.resumeWith(a62Var);
        } finally {
            if (m6897 == null || m6897.m9404()) {
                qe3.m8522(context, m8543);
            }
        }
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static void m10011(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(stackTrace[i3].getClassName())) {
                i2 = i3;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2 + 1, length));
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static ArrayList m10012(Object obj, ArrayList arrayList) {
        if (arrayList == null) {
            return arrayList;
        }
        arrayList.remove(obj);
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static void m10013() {
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static final int m10014(sc2 sc2Var, int i2) {
        int i3;
        int[] iArr = sc2Var.f13429;
        int i4 = i2 + 1;
        int length = sc2Var.f13428.length;
        iArr.getClass();
        int i5 = length - 1;
        int i6 = 0;
        while (true) {
            if (i6 <= i5) {
                i3 = (i6 + i5) >>> 1;
                int i7 = iArr[i3];
                if (i7 >= i4) {
                    if (i7 <= i4) {
                        break;
                    }
                    i5 = i3 - 1;
                } else {
                    i6 = i3 + 1;
                }
            } else {
                i3 = (-i6) - 1;
                break;
            }
        }
        return i3 < 0 ? ~i3 : i3;
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static void m10015(ev evVar, View view, float[] fArr) {
        String str;
        Class<?> cls = view.getClass();
        String str2 = "set" + evVar.f5220;
        try {
            int m9748 = vs1.m9748(evVar.f5222);
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            switch (m9748) {
                case 0:
                    cls.getMethod(str2, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 1:
                    cls.getMethod(str2, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 2:
                    cls.getMethod(str2, cls2).invoke(view, Integer.valueOf((m9971((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m9971((int) (fArr[3] * 255.0f)) << 24) | (m9971((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m9971((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 3:
                    Method method = cls.getMethod(str2, Drawable.class);
                    int m9971 = (m9971((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m9971((int) (fArr[3] * 255.0f)) << 24) | (m9971((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m9971((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(m9971);
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    throw new RuntimeException("unable to interpolate strings " + evVar.f5220);
                case 5:
                    cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(fArr[0] > 0.5f));
                    return;
                case 6:
                    cls.getMethod(str2, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException unused) {
            str = "Cannot access method ";
            StringBuilder m9758 = vs1.m9758(str, str2, " on View \"");
            m9758.append(qe3.m8515(view));
            m9758.append("\"");
        } catch (NoSuchMethodException unused2) {
            str = "No method ";
            StringBuilder m97582 = vs1.m9758(str, str2, " on View \"");
            m97582.append(qe3.m8515(view));
            m97582.append("\"");
        } catch (InvocationTargetException unused3) {
            str = "Cannot invoke method ";
            StringBuilder m975822 = vs1.m9758(str, str2, " on View \"");
            m975822.append(qe3.m8515(view));
            m975822.append("\"");
        }
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static q51 m10016(JsonReader jsonReader) {
        boolean z;
        try {
            try {
                jsonReader.peek();
                try {
                    s51.f13363.getClass();
                    return s51.m9104(jsonReader);
                } catch (EOFException e) {
                    e = e;
                    z = false;
                    if (z) {
                        return a61.f2558;
                    }
                    throw new RuntimeException(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (MalformedJsonException e3) {
            throw new RuntimeException(e3);
        } catch (IOException e4) {
            throw new RuntimeException(e4);
        } catch (NumberFormatException e5) {
            throw new RuntimeException(e5);
        }
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static kx m10017(ix ixVar, jx jxVar) {
        jxVar.getClass();
        return m9980(ixVar.getKey(), jxVar) ? vf0.f15229 : ixVar;
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static int m10018(int i2) {
        return Color.rgb(Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static kx m10019(ix ixVar, kx kxVar) {
        kxVar.getClass();
        return kxVar != vf0.f15229 ? (kx) kxVar.mo6005(ixVar, new us(1)) : ixVar;
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static BigDecimal m10020(String str) {
        m9973(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: ".concat(str));
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static bj1 m10021(f6 f6Var, e72 e72Var) {
        List list;
        e72Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List list2 = e72Var.f4903;
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            yi0 yi0Var = (yi0) list2.get(i2);
            List list3 = yi0Var.f16769;
            int size2 = list3.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if ((yi0Var instanceof wi0) && i3 == list3.size() / 2) {
                    arrayList2.add(new ut1(yi0Var, Integer.valueOf(arrayList.size())));
                }
                arrayList.add(list3.get(i3));
            }
        }
        Float valueOf = Float.valueOf(0.0f);
        int m7566 = nr.m7566(arrayList, 9);
        if (m7566 == 0) {
            list = qe3.m8502(valueOf);
        } else {
            ArrayList arrayList3 = new ArrayList(m7566 + 1);
            arrayList3.add(valueOf);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                py pyVar = (py) it.next();
                float floatValue = valueOf.floatValue();
                float m5310 = f6Var.m5310(pyVar);
                if (m5310 < 0.0f) {
                    jk.m6316("Measured cubic is expected to be greater or equal to zero");
                    return null;
                }
                valueOf = Float.valueOf(floatValue + m5310);
                arrayList3.add(valueOf);
            }
            list = arrayList3;
        }
        float floatValue2 = ((Number) lr.m6846(list)).floatValue();
        qn1 qn1Var = new qn1(list.size());
        int size3 = list.size();
        for (int i4 = 0; i4 < size3; i4++) {
            qn1Var.m8686(((Number) list.get(i4)).floatValue() / floatValue2);
        }
        da1 m8490 = qe3.m8490();
        int size4 = arrayList2.size();
        for (int i5 = 0; i5 < size4; i5++) {
            int intValue = ((Number) ((ut1) arrayList2.get(i5)).f14852).intValue();
            m8490.add(new vy1((qn1Var.m8685(intValue + 1) + qn1Var.m8685(intValue)) / 2.0f, (yi0) ((ut1) arrayList2.get(i5)).f14851));
        }
        return new bj1(f6Var, qe3.m8497(m8490), arrayList, qn1Var);
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static al2 m10022(lq0 lq0Var) {
        lq0Var.getClass();
        return new al2(lq0Var);
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static Object m10023(oq0 oq0Var, Object obj, bx bxVar) {
        oq0Var.getClass();
        kx context = bxVar.getContext();
        Object z52Var = context == vf0.f15229 ? new z52(bxVar) : new cx(bxVar, context);
        uv2.m9564(2, oq0Var);
        return oq0Var.invoke(obj, z52Var);
    }

    /* renamed from: ۦۗۚ */
    public abstract Object mo3785(KClass kClass);

    /* renamed from: ۦۘۧ */
    public abstract y21 mo3786(KClass kClass, Object obj);
}
