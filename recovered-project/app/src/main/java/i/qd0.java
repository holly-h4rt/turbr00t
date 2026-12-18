package i;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qd0 implements zj2 {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public kd0 f12234;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public xj2 f12235;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public xj2 f12236;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f12240;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final HashMap f12238 = new HashMap();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final HashMap f12237 = new HashMap();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final HashMap f12232 = new HashMap();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final LinkedHashMap f12233 = new LinkedHashMap();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f12239 = -1;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static int m8471(od0 od0Var, int i2, int i3, int i4, int i5, int i6) {
        int max = Math.max(0, Math.min(i4, od0Var.f10665 - i3));
        if (i2 < 0 || i2 >= od0Var.f10667 || max <= 0) {
            return i3 + Math.max(0, i4);
        }
        if (i6 != 1 || i5 != 1) {
            int i7 = i2 * od0Var.f10665;
            for (int i8 = 0; i8 < max; i8++) {
                od0Var.f10663[i7 + i3 + i8] = (byte) i5;
            }
        }
        return i3 + max;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m8472(int i2, byte[] bArr) {
        return (bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m8473(int i2, int[] iArr) {
        return (iArr == null || i2 < 0 || i2 >= iArr.length) ? i2 : iArr[i2];
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int m8474(int i2) {
        return Math.min(255, Math.max(0, i2));
    }

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public final List mo3977(byte[] bArr) {
        xj2 xj2Var = this.f12235;
        boolean z = xj2Var == null;
        if (z) {
            xj2Var = new xj2();
        }
        this.f12236 = xj2Var;
        try {
            ArrayList m8476 = m8476(bArr);
            if (z) {
                this.f12236.m9923();
                this.f12236.close();
            }
            this.f12236 = null;
            return m8476;
        } catch (Throwable th) {
            if (z) {
                this.f12236.close();
            }
            this.f12236 = null;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x002c A[SYNTHETIC] */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList m8475(long j, long j2) {
        int i2;
        int i3;
        int i4;
        int i5;
        Bitmap bitmap;
        Bitmap bitmap2;
        byte[] bArr;
        ArrayList arrayList = new ArrayList();
        kd0 kd0Var = this.f12234;
        if (kd0Var != null) {
            i2 = kd0Var.f8345;
            i3 = kd0Var.f8347;
        } else {
            i2 = 0;
            i3 = 0;
        }
        if (kd0Var == null || (i4 = kd0Var.f8344) <= 0) {
            i4 = 720;
        }
        if (kd0Var == null || (i5 = kd0Var.f8343) <= 0) {
            i5 = 576;
        }
        Iterator it = this.f12233.values().iterator();
        while (it.hasNext()) {
            od0 od0Var = (od0) this.f12238.get(Integer.valueOf(((pd0) it.next()).f11649));
            if (od0Var != null && od0Var.f10664 && od0Var.f10663 != null) {
                if (qe3.m8510(od0Var.f10665, od0Var.f10667) && (bArr = od0Var.f10663) != null && bArr.length >= od0Var.f10665 * od0Var.f10667) {
                    try {
                        jd0 jd0Var = (jd0) this.f12237.get(Integer.valueOf(od0Var.f10660));
                        if (jd0Var == null) {
                            jd0Var = jd0.m6239();
                        }
                        int i6 = od0Var.f10662;
                        int[] iArr = i6 == 2 ? jd0Var.f7694 : i6 == 8 ? jd0Var.f7693 : jd0Var.f7696;
                        int[] m9921 = this.f12236.m9921(od0Var.f10665, od0Var.f10667);
                        for (int i7 = 0; i7 < m9921.length; i7++) {
                            m9921[i7] = iArr[(od0Var.f10663[i7] & 255) % iArr.length];
                        }
                        xj2 xj2Var = this.f12236;
                        int i8 = od0Var.f10665;
                        int i9 = od0Var.f10667;
                        long m9924 = xj2Var.m9924(i8, i9);
                        bitmap = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                        xj2Var.m9922(bitmap, m9924);
                        int i10 = od0Var.f10665;
                        bitmap.setPixels(m9921, 0, i10, 0, 0, i10, od0Var.f10667);
                    } catch (wj2 | CancellationException e) {
                        throw e;
                    } catch (RuntimeException unused) {
                    }
                    bitmap2 = bitmap;
                    if (bitmap2 == null) {
                        arrayList.add(new cj0(j, j2, Collections.singletonList(new ry(null, null, bitmap2, Math.min(1.0f, Math.max(0.0f, (r8.f11650 + i3) / Math.max(1, i5))), 0, 0, Math.min(1.0f, Math.max(0.0f, (r8.f11648 + i2) / Math.max(1, i4))), 0, Integer.MIN_VALUE, -3.4028235E38f, Math.min(1.0f, bitmap2.getWidth() / Math.max(1, i4)), Math.min(1.0f, bitmap2.getHeight() / Math.max(1, i5)), -16777216, Integer.MIN_VALUE))));
                    }
                }
                bitmap = null;
                bitmap2 = bitmap;
                if (bitmap2 == null) {
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x02b0, code lost:
    
        if (r9 > 8) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03d9, code lost:
    
        r24 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03e0, code lost:
    
        if (r10 != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x03e6, code lost:
    
        if (r24 != r16) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03e8, code lost:
    
        r7.addAll(r0.m8475(0, 2147483647L));
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03ef, code lost:
    
        return r7;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f9  */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Object, i.kd0] */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList m8476(byte[] bArr) {
        int i2;
        boolean z;
        int i3;
        int i4;
        byte[] bArr2;
        int i5;
        int i6;
        int i7;
        char c;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        ld0 ld0Var;
        int i14;
        int i15;
        qd0 qd0Var = this;
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        byte[] bArr3 = bArr;
        int i17 = 0;
        int i18 = 0;
        boolean z2 = false;
        while (true) {
            int i19 = i17 + 6;
            int length = bArr3.length;
            if (i19 <= length) {
                zj2.m10392();
                if ((bArr3[i17] & 255) != 15) {
                    i17++;
                } else {
                    int i20 = bArr3[i17 + 1] & 255;
                    i2 = 15;
                    int m8472 = m8472(i17 + 4, bArr3) + i19;
                    if (m8472 <= length) {
                        if (i20 != 128) {
                            HashMap hashMap = qd0Var.f12238;
                            HashMap hashMap2 = qd0Var.f12237;
                            HashMap hashMap3 = qd0Var.f12232;
                            int i21 = 1;
                            int i22 = 2;
                            char c2 = 4;
                            switch (i20) {
                                case 16:
                                    int i23 = i17;
                                    int i24 = i18;
                                    z = z2;
                                    int i25 = i23 + 8;
                                    if (i25 <= m8472) {
                                        int i26 = bArr3[i19] & 255;
                                        int i27 = bArr3[i23 + 7] & 255;
                                        int i28 = i27 >> 4;
                                        int i29 = (i27 >> 2) & 3;
                                        if (qd0Var.f12239 != i28) {
                                            qd0Var.f12240 = i26;
                                            qd0Var.f12239 = i28;
                                            if (i29 == 1 || i29 == 2) {
                                                hashMap.clear();
                                                hashMap2.clear();
                                                hashMap3.clear();
                                            }
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            while (true) {
                                                int i30 = i25 + 6;
                                                if (i30 <= m8472) {
                                                    int i31 = bArr3[i25] & 255;
                                                    linkedHashMap.put(Integer.valueOf(i31), new pd0(i31, m8472(i25 + 2, bArr3), m8472(i25 + 4, bArr3)));
                                                    i25 = i30;
                                                } else {
                                                    LinkedHashMap linkedHashMap2 = qd0Var.f12233;
                                                    linkedHashMap2.clear();
                                                    linkedHashMap2.putAll(linkedHashMap);
                                                }
                                            }
                                        }
                                    }
                                    i18 = i24 | 1;
                                    z2 = z;
                                case 17:
                                    int i32 = i17 + 16;
                                    if (i32 <= m8472) {
                                        int i33 = bArr3[i19] & 255;
                                        int i34 = bArr3[i17 + 7] & 255;
                                        int m84722 = m8472(i17 + 8, bArr3);
                                        int m84723 = m8472(i17 + 10, bArr3);
                                        int i35 = i17 + 12;
                                        if (qe3.m8510(m84722, m84723)) {
                                            od0 od0Var = (od0) hashMap.get(Integer.valueOf(i33));
                                            if (od0Var == null) {
                                                od0Var = new od0();
                                                i4 = i17;
                                                hashMap.put(Integer.valueOf(i33), od0Var);
                                            } else {
                                                i4 = i17;
                                            }
                                            ArrayList arrayList2 = od0Var.f10666;
                                            int i36 = (i34 >> 3) & 1;
                                            if (od0Var.f10665 == m84722 && od0Var.f10667 == m84723 && (bArr2 = od0Var.f10663) != null) {
                                                i3 = i18;
                                                z = z2;
                                            } else {
                                                xj2 xj2Var = qd0Var.f12236;
                                                xj2Var.getClass();
                                                if (!qe3.m8510(m84722, m84723)) {
                                                    jk.m6316("Invalid subtitle bitmap size");
                                                    return null;
                                                }
                                                int i37 = m84722 * m84723;
                                                i3 = i18;
                                                z = z2;
                                                xj2Var.m9920(i37);
                                                bArr2 = new byte[i37];
                                                od0Var.f10663 = bArr2;
                                                i36 = 1;
                                            }
                                            od0Var.f10665 = m84722;
                                            od0Var.f10667 = m84723;
                                            int i38 = i4 + 13;
                                            int i39 = 1 << ((bArr3[i35] >> 2) & 7);
                                            od0Var.f10662 = i39;
                                            if (i39 >= 2) {
                                                i5 = 8;
                                                break;
                                            } else {
                                                i5 = 8;
                                            }
                                            od0Var.f10662 = 4;
                                            i39 = 4;
                                            int i40 = i4 + 14;
                                            od0Var.f10660 = bArr3[i38] & 255;
                                            if (i39 == i5) {
                                                i6 = bArr3[i40] & 255;
                                            } else {
                                                int i41 = bArr3[i4 + 15] & 255;
                                                i6 = i39 == 4 ? i41 >> 4 : (i41 >> 2) & 3;
                                            }
                                            od0Var.f10661 = i6;
                                            if (i36 != 0) {
                                                byte b = (byte) i6;
                                                for (int i42 = 0; i42 < bArr2.length; i42++) {
                                                    bArr2[i42] = b;
                                                }
                                                i16 = 0;
                                                od0Var.f10664 = false;
                                            } else {
                                                i16 = 0;
                                            }
                                            qd0Var.m8477(i33);
                                            arrayList2.clear();
                                            while (true) {
                                                int i43 = i32 + 6;
                                                if (i43 <= m8472) {
                                                    int m84724 = m8472(i32, bArr3);
                                                    int i44 = i32 + 2;
                                                    ld0 ld0Var2 = (ld0) hashMap3.get(Integer.valueOf(m84724));
                                                    if (ld0Var2 == null) {
                                                        ld0Var2 = new ld0();
                                                        hashMap3.put(Integer.valueOf(m84724), ld0Var2);
                                                    }
                                                    int m84725 = m8472(i44, bArr3);
                                                    int i45 = (m84725 >> 14) & 3;
                                                    int i46 = m84725 & 4095;
                                                    int m84726 = m8472(i32 + 4, bArr3) & 4095;
                                                    if (i46 < od0Var.f10665 && m84726 < od0Var.f10667) {
                                                        if ((i45 == i21 || i45 == 2) && (i7 = i32 + 8) <= m8472) {
                                                            byte b2 = bArr3[i43];
                                                            byte b3 = bArr3[i32 + 7];
                                                            i43 = i7;
                                                        }
                                                        md0 md0Var = new md0(i33, i46, m84726);
                                                        arrayList2.add(md0Var);
                                                        ld0Var2.f8949.add(md0Var);
                                                    }
                                                    i32 = i43;
                                                    i21 = 1;
                                                } else {
                                                    i18 = i3 | 2;
                                                    z2 = z;
                                                }
                                            }
                                        } else {
                                            hashMap.remove(Integer.valueOf(i33));
                                            qd0Var.m8477(i33);
                                        }
                                    }
                                    i3 = i18;
                                    z = z2;
                                    i16 = 0;
                                    i18 = i3 | 2;
                                    z2 = z;
                                    break;
                                case 18:
                                    int i47 = i17 + 8;
                                    if (i47 <= m8472) {
                                        int i48 = bArr3[i19] & 255;
                                        int i49 = (bArr3[i17 + 7] >> 4) & 15;
                                        jd0 jd0Var = (jd0) hashMap2.get(Integer.valueOf(i48));
                                        if (jd0Var == null) {
                                            jd0Var = jd0.m6239();
                                            hashMap2.put(Integer.valueOf(i48), jd0Var);
                                        }
                                        if (jd0Var.f7695 != i49) {
                                            jd0Var.f7695 = i49;
                                            while (true) {
                                                int i50 = i47 + 4;
                                                if (i50 < m8472) {
                                                    int i51 = bArr3[i47] & 255;
                                                    int i52 = i47 + 2;
                                                    byte b4 = bArr3[i47 + 1];
                                                    if ((b4 & 1) != 0) {
                                                        i11 = i47 + 6;
                                                        if (i11 <= m8472) {
                                                            i8 = bArr3[i52] & 255;
                                                            c = c2;
                                                            i9 = bArr3[i47 + 3] & 255;
                                                            i12 = bArr3[i50] & 255;
                                                            i10 = bArr3[i47 + 5] & 255;
                                                            if (i8 == 0) {
                                                                i10 = 255;
                                                            }
                                                            int i53 = 255 - i10;
                                                            int i54 = i22;
                                                            double d = i8;
                                                            double d2 = i9 - 128;
                                                            int m8474 = m8474((int) ((1.402d * d2) + d));
                                                            double d3 = i12 - 128;
                                                            int m84742 = (m8474 << 16) | (i53 << 24) | (m8474((int) ((d - (0.344136d * d3)) - (d2 * 0.714136d))) << 8) | m8474((int) ((d3 * 1.772d) + d));
                                                            if ((b4 & 128) == 0) {
                                                                int[] iArr = jd0Var.f7694;
                                                                i13 = i51;
                                                                if (i13 < iArr.length) {
                                                                    iArr[i13] = m84742;
                                                                    i47 = i11;
                                                                    c2 = c;
                                                                    i22 = i54;
                                                                }
                                                            } else {
                                                                i13 = i51;
                                                            }
                                                            if ((b4 & 64) != 0) {
                                                                int[] iArr2 = jd0Var.f7696;
                                                                if (i13 < iArr2.length) {
                                                                    iArr2[i13] = m84742;
                                                                    i47 = i11;
                                                                    c2 = c;
                                                                    i22 = i54;
                                                                }
                                                            }
                                                            if ((b4 & 32) == 0) {
                                                                jd0Var.f7693[i13] = m84742;
                                                            }
                                                            i47 = i11;
                                                            c2 = c;
                                                            i22 = i54;
                                                        }
                                                    } else {
                                                        c = c2;
                                                        if (i50 <= m8472) {
                                                            byte b5 = bArr3[i52];
                                                            int i55 = bArr3[i47 + 3] & 255;
                                                            i8 = b5 & 252;
                                                            i9 = (((b5 & 3) << i22) | (i55 >> 6)) << 4;
                                                            int i56 = (i55 << 2) & 240;
                                                            i10 = (i55 << 6) & 192;
                                                            i11 = i50;
                                                            i12 = i56;
                                                            if (i8 == 0) {
                                                            }
                                                            int i532 = 255 - i10;
                                                            int i542 = i22;
                                                            double d4 = i8;
                                                            double d22 = i9 - 128;
                                                            int m84743 = m8474((int) ((1.402d * d22) + d4));
                                                            double d32 = i12 - 128;
                                                            int m847422 = (m84743 << 16) | (i532 << 24) | (m8474((int) ((d4 - (0.344136d * d32)) - (d22 * 0.714136d))) << 8) | m8474((int) ((d32 * 1.772d) + d4));
                                                            if ((b4 & 128) == 0) {
                                                            }
                                                            if ((b4 & 64) != 0) {
                                                            }
                                                            if ((b4 & 32) == 0) {
                                                            }
                                                            i47 = i11;
                                                            c2 = c;
                                                            i22 = i542;
                                                        }
                                                    }
                                                    i16 = 0;
                                                }
                                            }
                                        }
                                    }
                                    i18 |= 4;
                                    i16 = 0;
                                case 19:
                                    int i57 = i17 + 13;
                                    if (i57 <= m8472 && (ld0Var = (ld0) hashMap3.get(Integer.valueOf(m8472(i19, bArr3)))) != null) {
                                        ArrayList arrayList3 = ld0Var.f8949;
                                        if (!arrayList3.isEmpty()) {
                                            int i58 = bArr3[i17 + 8] & 255;
                                            int i59 = (i58 >> 2) & 3;
                                            int i60 = (i58 >> 1) & 1;
                                            if (i59 == 0) {
                                                int m84727 = m8472(i17 + 9, bArr3);
                                                int m84728 = m8472(i17 + 11, bArr3);
                                                if (m84727 >= 0 && m84728 >= 0) {
                                                    int i61 = i57 + m84727;
                                                    if (i61 + m84728 <= m8472) {
                                                        Iterator it = arrayList3.iterator();
                                                        while (it.hasNext()) {
                                                            md0 md0Var2 = (md0) it.next();
                                                            int i62 = i57;
                                                            int i63 = m84727;
                                                            int i64 = i60;
                                                            qd0Var.m8478(md0Var2, bArr3, i62, i63, 0, i64);
                                                            if (m84728 > 0) {
                                                                i15 = m84728;
                                                                i14 = i61;
                                                            } else {
                                                                i14 = i62;
                                                                i15 = i63;
                                                            }
                                                            qd0Var = this;
                                                            bArr3 = bArr;
                                                            qd0Var.m8478(md0Var2, bArr3, i14, i15, 1, i64);
                                                            i60 = i64;
                                                            i57 = i62;
                                                            m84727 = i63;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i18 |= 8;
                                    i16 = 0;
                                    break;
                                case 20:
                                    int i65 = i17 + 11;
                                    if (i65 <= m8472) {
                                        int i66 = i17 + 7;
                                        byte b6 = bArr3[i19];
                                        int i67 = (b6 & 255) >> 4;
                                        kd0 kd0Var = qd0Var.f12234;
                                        if (kd0Var == null || kd0Var.f8346 != i67) {
                                            ?? obj = new Object();
                                            obj.f8346 = i67;
                                            obj.f8345 = i16;
                                            obj.f8347 = i16;
                                            obj.f8344 = m8472(i66, bArr3) + 1;
                                            int m84729 = m8472(i17 + 9, bArr3) + 1;
                                            obj.f8343 = m84729;
                                            if ((b6 & 8) != 0 && i17 + 19 <= m8472) {
                                                obj.f8345 = m8472(i65, bArr3);
                                                int m847210 = m8472(i17 + 13, bArr3);
                                                obj.f8347 = m8472(i17 + 15, bArr3);
                                                int m847211 = m8472(i17 + 17, bArr3);
                                                obj.f8344 = (m847210 - obj.f8345) + 1;
                                                m84729 = (m847211 - obj.f8347) + 1;
                                                obj.f8343 = m84729;
                                            }
                                            if (obj.f8344 > 0 && m84729 > 0) {
                                                qd0Var.f12234 = obj;
                                            }
                                        }
                                    }
                                    break;
                                default:
                                    i17 = m8472;
                                    break;
                            }
                        } else {
                            arrayList.addAll(qd0Var.m8475(0L, 2147483647L));
                            i18 |= 16;
                            z2 = true;
                        }
                        i17 = m8472;
                    }
                }
            } else {
                i2 = 15;
            }
        }
    }

    @Override // i.zj2
    /* renamed from: ۦۖۢ */
    public final void mo5943(xj2 xj2Var) {
        this.f12235 = xj2Var;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m8477(int i2) {
        Iterator it = this.f12232.values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = ((ld0) it.next()).f8949;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((md0) arrayList.get(size)).f9560 == i2) {
                    arrayList.remove(size);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0107, code lost:
    
        r23 = r30;
        r0 = r7;
        r21 = r19;
        r7 = r6;
        r6 = r10;
        r10 = r26;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x00bb. Please report as an issue. */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8478(md0 md0Var, byte[] bArr, int i2, int i3, int i4, int i5) {
        int i6;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        int i10;
        nd0 nd0Var;
        int m6797;
        int i11;
        int m8473;
        int m67972;
        nd0 nd0Var2;
        int i12;
        int m67973;
        int m84732;
        int[] iArr2;
        int i13;
        lq lqVar;
        int i14;
        int m84733;
        int i15;
        int i16;
        int[] iArr3;
        int i17;
        int i18 = md0Var.f9560;
        int i19 = md0Var.f9559;
        od0 od0Var = (od0) this.f12238.get(Integer.valueOf(i18));
        if (od0Var == null || od0Var.f10663 == null || i3 <= 0) {
            return;
        }
        int min = Math.min(bArr.length, i2 + i3);
        int i20 = md0Var.f9561 + i4;
        int[] iArr4 = new int[4];
        iArr4[0] = 0;
        iArr4[1] = 7;
        iArr4[2] = 8;
        iArr4[3] = 15;
        int i21 = 0;
        byte b = 255;
        int[] iArr5 = {0, R.styleable.AppCompatTheme_windowActionModeOverlay, 136, 255};
        int i22 = 2;
        int i23 = 16;
        int i24 = 8;
        int[] iArr6 = new int[16];
        iArr6[0] = 0;
        iArr6[1] = 17;
        iArr6[2] = 34;
        iArr6[3] = 51;
        iArr6[4] = 68;
        iArr6[5] = 85;
        iArr6[6] = 102;
        iArr6[7] = 119;
        iArr6[8] = 136;
        iArr6[9] = 153;
        iArr6[10] = 170;
        iArr6[11] = 187;
        iArr6[12] = 204;
        iArr6[13] = 221;
        iArr6[14] = 238;
        iArr6[15] = 255;
        od0Var.f10664 = true;
        int i25 = i20;
        int i26 = 3;
        int i27 = i2;
        int i28 = i19;
        while (i27 < min) {
            int i29 = bArr[i27] & b;
            if ((i29 != 240 && i28 >= od0Var.f10665) || i25 >= od0Var.f10667) {
                return;
            }
            int i30 = i27 + 1;
            if (i29 != 240) {
                switch (i29) {
                    case 16:
                        iArr = iArr5;
                        int i31 = od0Var.f10662;
                        int[] iArr7 = i31 == 8 ? iArr : i31 == 4 ? iArr4 : null;
                        lq lqVar2 = new lq(bArr, i30, min);
                        while (true) {
                            while (lqVar2.m6794(2) && i28 < od0Var.f10665) {
                                m6797 = lqVar2.m6797(2);
                                if (m6797 != 0) {
                                    break;
                                }
                                if (lqVar2.m6794(1)) {
                                    if (lqVar2.m6797(1) == 1) {
                                        if (lqVar2.m6794(5)) {
                                            int m67974 = lqVar2.m6797(3) + 3;
                                            m8473 = m8473(lqVar2.m6797(2), iArr7);
                                            i11 = m67974;
                                            i28 = m8471(od0Var, i25, i28, i11, m8473, i5);
                                        }
                                    } else if (lqVar2.m6794(1)) {
                                        if (lqVar2.m6797(1) != 0) {
                                            i11 = 1;
                                        } else if (lqVar2.m6794(2)) {
                                            int m67975 = lqVar2.m6797(2);
                                            if (m67975 == 0) {
                                                nd0Var = new nd0(lqVar2.m6801(), i28);
                                                i9 = 0;
                                                i8 = 3;
                                                i6 = 8;
                                            } else if (m67975 == 1) {
                                                i11 = 2;
                                            } else if (m67975 == 2) {
                                                if (lqVar2.m6794(6)) {
                                                    m67972 = lqVar2.m6797(4) + 12;
                                                    m8473 = m8473(lqVar2.m6797(2), iArr7);
                                                    i11 = m67972;
                                                    i28 = m8471(od0Var, i25, i28, i11, m8473, i5);
                                                }
                                            } else if (lqVar2.m6794(10)) {
                                                m67972 = lqVar2.m6797(8) + 29;
                                                m8473 = m8473(lqVar2.m6797(2), iArr7);
                                                i11 = m67972;
                                                i28 = m8471(od0Var, i25, i28, i11, m8473, i5);
                                            }
                                        }
                                        m8473 = m8473(0, iArr7);
                                        i28 = m8471(od0Var, i25, i28, i11, m8473, i5);
                                    }
                                }
                            }
                            i28 = m8471(od0Var, i25, i28, 1, m8473(m6797, iArr7), i5);
                        }
                        i9 = 0;
                        i8 = 3;
                        i6 = 8;
                        if (lqVar2.m6794(6)) {
                            lqVar2.m6797(6);
                        }
                        nd0Var = new nd0(lqVar2.m6801(), i28);
                        i7 = nd0Var.f10206;
                        i10 = nd0Var.f10205;
                        break;
                    case 17:
                        iArr = iArr5;
                        int i32 = i26;
                        int i33 = od0Var.f10662;
                        int i34 = 4;
                        if (i33 < 4) {
                            return;
                        }
                        int[] iArr8 = i33 == 8 ? iArr6 : null;
                        lq lqVar3 = new lq(bArr, i30, min);
                        while (lqVar3.m6794(i34) && i28 < od0Var.f10665) {
                            int m67976 = lqVar3.m6797(i34);
                            if (m67976 != 0) {
                                m84732 = m8473(m67976, iArr8);
                                iArr2 = iArr8;
                                lqVar = lqVar3;
                                i13 = 1;
                            } else if (lqVar3.m6794(1)) {
                                if (lqVar3.m6797(1) == 0) {
                                    if (lqVar3.m6794(i32)) {
                                        int m67977 = lqVar3.m6797(i32);
                                        if (m67977 == 0) {
                                            nd0Var2 = new nd0(lqVar3.m6801(), i28);
                                            i7 = nd0Var2.f10206;
                                            i10 = nd0Var2.f10205;
                                            i9 = 0;
                                            i8 = 3;
                                            i6 = 8;
                                            break;
                                        } else {
                                            i14 = m67977 + 2;
                                            m84733 = m8473(i21, iArr8);
                                            int i35 = i14;
                                            iArr2 = iArr8;
                                            i13 = i35;
                                            lqVar = lqVar3;
                                            m84732 = m84733;
                                        }
                                    }
                                } else if (lqVar3.m6794(1)) {
                                    if (lqVar3.m6797(1) != 0) {
                                        int i36 = i22;
                                        if (lqVar3.m6794(i36)) {
                                            int m67978 = lqVar3.m6797(i36);
                                            if (m67978 == 0) {
                                                i14 = 1;
                                                m84733 = m8473(i21, iArr8);
                                                int i352 = i14;
                                                iArr2 = iArr8;
                                                i13 = i352;
                                                lqVar = lqVar3;
                                                m84732 = m84733;
                                            } else {
                                                int i37 = i21;
                                                if (m67978 == 1) {
                                                    m67973 = i36;
                                                    m84732 = m8473(i37, iArr8);
                                                } else if (m67978 != i36) {
                                                    i12 = 4;
                                                    if (lqVar3.m6794(12)) {
                                                        m67973 = lqVar3.m6797(8) + 25;
                                                        m84732 = m8473(lqVar3.m6797(i12), iArr8);
                                                    }
                                                } else if (lqVar3.m6794(8)) {
                                                    i12 = 4;
                                                    m67973 = lqVar3.m6797(4) + 9;
                                                    m84732 = m8473(lqVar3.m6797(i12), iArr8);
                                                }
                                                int i38 = m67973;
                                                iArr2 = iArr8;
                                                i13 = i38;
                                                lqVar = lqVar3;
                                            }
                                        }
                                    } else if (lqVar3.m6794(6)) {
                                        i14 = lqVar3.m6797(i22) + 4;
                                        m84733 = m8473(lqVar3.m6797(4), iArr8);
                                        int i3522 = i14;
                                        iArr2 = iArr8;
                                        i13 = i3522;
                                        lqVar = lqVar3;
                                        m84732 = m84733;
                                    }
                                }
                            }
                            i28 = m8471(od0Var, i25, i28, i13, m84732, i5);
                            iArr8 = iArr2;
                            lqVar3 = lqVar;
                            i21 = 0;
                            i22 = 2;
                            i34 = 4;
                            i32 = 3;
                        }
                        lq lqVar4 = lqVar3;
                        if (lqVar4.m6794(8)) {
                            lqVar4.m6797(8);
                        }
                        nd0Var2 = new nd0(lqVar4.m6801(), i28);
                        i7 = nd0Var2.f10206;
                        i10 = nd0Var2.f10205;
                        i9 = 0;
                        i8 = 3;
                        i6 = 8;
                    case 18:
                        if (od0Var.f10662 >= i24) {
                            while (true) {
                                if (i30 < min && i28 < od0Var.f10665) {
                                    int i39 = i30 + 1;
                                    int i40 = bArr[i30] & b;
                                    if (i40 != 0) {
                                        i30 = i39;
                                        iArr3 = iArr5;
                                        i17 = 1;
                                    } else if (i39 >= min) {
                                        i30 = i39;
                                    } else {
                                        i15 = i30 + 2;
                                        byte b2 = bArr[i39];
                                        int i41 = b2 & Byte.MAX_VALUE;
                                        if ((b2 & 128) == 0) {
                                            if (i41 == 0) {
                                                int[] iArr9 = iArr5;
                                                nd0Var2 = new nd0(i15, i28);
                                                iArr = iArr9;
                                            } else {
                                                i16 = i21;
                                            }
                                        } else if (i15 >= min) {
                                            iArr = iArr5;
                                        } else {
                                            i16 = bArr[i15] & b;
                                            i15 = i30 + 3;
                                        }
                                        i30 = i15;
                                        i40 = i16;
                                        iArr3 = iArr5;
                                        i17 = i41;
                                    }
                                    i28 = m8471(od0Var, i25, i28, i17, i40, i5);
                                    iArr5 = iArr3;
                                    b = 255;
                                }
                            }
                            iArr = iArr5;
                            i15 = i30;
                            if (i15 < min) {
                                i15++;
                            }
                            if (i15 < min && bArr[i15] == 0) {
                                i15++;
                            }
                            nd0Var2 = new nd0(i15, i28);
                            i7 = nd0Var2.f10206;
                            i10 = nd0Var2.f10205;
                            i9 = 0;
                            i8 = 3;
                            i6 = 8;
                            break;
                        } else {
                            return;
                        }
                        break;
                    default:
                        switch (i29) {
                            case 32:
                                int i42 = i27 + 3;
                                if (i42 <= min) {
                                    byte b3 = bArr[i30];
                                    iArr4[i21] = (b3 >> 4) & 15;
                                    iArr4[1] = b3 & 15;
                                    byte b4 = bArr[i27 + 2];
                                    iArr4[i22] = (b4 >> 4) & 15;
                                    iArr4[i26] = b4 & 15;
                                    i30 = i42;
                                    break;
                                } else {
                                    i30 = min;
                                    break;
                                }
                            case 33:
                                int i43 = i21;
                                for (int i44 = 4; i43 < i44 && i30 < min; i44 = 4) {
                                    iArr5[i43] = bArr[i30] & b;
                                    i43++;
                                    i30++;
                                }
                            case 34:
                                int i45 = i21;
                                while (i45 < i23 && i30 < min) {
                                    iArr6[i45] = bArr[i30] & b;
                                    i45++;
                                    i30++;
                                }
                        }
                        break;
                }
            } else {
                i6 = i24;
                iArr = iArr5;
                i7 = i30;
                i8 = i26;
                i9 = i21;
                i25 += 2;
                i10 = i19;
            }
            int i46 = i10;
            iArr5 = iArr;
            i27 = i7;
            i28 = i46;
            i21 = i9;
            i26 = i8;
            i24 = i6;
            i22 = 2;
            b = 255;
            i23 = 16;
        }
    }
}
