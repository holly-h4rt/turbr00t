package i;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hv1 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6864;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public xj2 f6865;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public xj2 f6866;

    public /* synthetic */ hv1(int i2) {
        this.f6864 = i2;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static int m5935(int i2, byte[] bArr) {
        return ((bArr[i2 + 1] & 255) << 8) | (bArr[i2] & 255);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static int[] m5936(byte[] bArr) {
        int[] iArr = new int[4];
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i2 * 3;
            int i4 = 255;
            int i5 = (bArr[i3 + 43] & 255) | ((bArr[i3 + 41] & 255) << 16) | ((bArr[i3 + 42] & 255) << 8);
            if (i2 == 0) {
                i4 = 0;
            }
            iArr[i2] = i5 | (i4 << 24);
        }
        return iArr;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static int m5937(int i2, byte[] bArr) {
        int i3 = bArr[i2] - 48;
        int i4 = bArr[i2 + 1] - 48;
        if (i3 < 0 || i3 > 9 || i4 < 0 || i4 > 9) {
            return -1;
        }
        return (i3 * 10) + i4;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static int m5938(int i2, byte[] bArr) {
        return (bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static long m5939(int i2, byte[] bArr) {
        int i3;
        if (i2 + 12 <= bArr.length && bArr[i2 + 2] == 58 && bArr[i2 + 5] == 58 && bArr[i2 + 8] == 46) {
            long m5937 = m5937(i2, bArr);
            long m59372 = m5937(i2 + 3, bArr);
            long m59373 = m5937(i2 + 6, bArr);
            int i4 = bArr[i2 + 9] - 48;
            int i5 = bArr[i2 + 10] - 48;
            int i6 = bArr[i2 + 11] - 48;
            if (i4 < 0 || i4 > 9 || i5 < 0 || i5 > 9 || i6 < 0 || i6 > 9) {
                i3 = -1;
            } else {
                i3 = (i5 * 10) + (i4 * 100) + i6;
            }
            long j = i3;
            if (m5937 >= 0 && m59372 >= 0 && m59373 >= 0 && j >= 0 && m59372 <= 59 && m59373 <= 59) {
                return (m59373 * 1000) + (m59372 * 60000) + (m5937 * 3600000) + j;
            }
        }
        return -1L;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static cj0 m5940(long j, long j2, Bitmap bitmap, int i2, int i3, int i4, int i5) {
        float f;
        float f2;
        int i6;
        int i7;
        float f3;
        float f4;
        if (i2 <= 0 || i3 <= 0 || i4 < 0 || i5 < 0) {
            f = 0.5f;
            f2 = -1.0f;
            i6 = 1;
            i7 = 2;
            f3 = 1.0f;
            f4 = -3.4028235E38f;
        } else {
            float f5 = i2;
            f = Math.min(1.0f, i4 / f5);
            float f6 = i3;
            f2 = Math.min(1.0f, i5 / f6);
            f3 = Math.min(1.0f, bitmap.getWidth() / f5);
            f4 = Math.min(1.0f, bitmap.getHeight() / f6);
            i6 = 0;
            i7 = 0;
        }
        return new cj0(j, j2, Collections.singletonList(new ry(null, null, bitmap, f2, i6, i7, f, i6, Integer.MIN_VALUE, -3.4028235E38f, f3, f4, -16777216, Integer.MIN_VALUE)));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[ADDED_TO_REGION] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m5941(byte[] bArr, int i2, int i3, int[] iArr, xj2 xj2Var) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (qe3.m8510(i2, i3)) {
            try {
                int[] m9921 = xj2Var.m9921(i2, i3);
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (i9 < bArr.length && i10 < i3) {
                    zj2.m10392();
                    int i12 = i9 + 1;
                    int i13 = bArr[i9] & 255;
                    if (i13 == 0) {
                        if (i12 >= bArr.length) {
                            break;
                        }
                        int i14 = i9 + 2;
                        byte b = bArr[i12];
                        if ((b & 255) == 0) {
                            i10++;
                            i11 = 0;
                            i9 = i14;
                        } else {
                            int i15 = b & 192;
                            if (i15 != 0) {
                                if (i15 != 64) {
                                    if (i15 != 128) {
                                        int i16 = i9 + 3;
                                        if (i16 >= bArr.length) {
                                            break;
                                        }
                                        i4 = i9 + 4;
                                        i5 = ((b & 63) << 8) | (bArr[i14] & 255);
                                        i6 = bArr[i16] & 255;
                                        i7 = iArr[i6];
                                        i8 = 0;
                                        while (i8 < i5) {
                                            m9921[(i10 * i2) + i11] = i7;
                                            i8++;
                                            i11++;
                                        }
                                        i12 = i4;
                                    } else {
                                        if (i14 >= bArr.length) {
                                            break;
                                        }
                                        i5 = b & 63;
                                        i4 = i9 + 3;
                                        i6 = bArr[i14] & 255;
                                        i7 = iArr[i6];
                                        i8 = 0;
                                        while (i8 < i5 && i11 < i2) {
                                            m9921[(i10 * i2) + i11] = i7;
                                            i8++;
                                            i11++;
                                        }
                                        i12 = i4;
                                    }
                                } else {
                                    if (i14 >= bArr.length) {
                                        break;
                                    }
                                    i5 = ((b & 63) << 8) | (bArr[i14] & 255);
                                    i14 = i9 + 3;
                                }
                            } else {
                                i5 = b & 63;
                            }
                            i4 = i14;
                            i6 = 0;
                            i7 = iArr[i6];
                            i8 = 0;
                            while (i8 < i5) {
                            }
                            i12 = i4;
                        }
                    } else {
                        if (i11 < i2) {
                            m9921[(i10 * i2) + i11] = iArr[i13];
                        }
                        i11++;
                    }
                    i9 = i12;
                }
                long m9924 = xj2Var.m9924(i2, i3);
                Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                xj2Var.m9922(createBitmap, m9924);
                createBitmap.setPixels(m9921, 0, i2, 0, 0, i2, i3);
                return createBitmap;
            } catch (wj2 | CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        if (r2 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        r5.f6866 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        r5.f6866.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0045, code lost:
    
        if (r2 == false) goto L30;
     */
    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List mo3977(byte[] bArr) {
        boolean z;
        ArrayList m5942;
        int i2 = this.f6864;
        xj2 xj2Var = this.f6865;
        if (i2 != 0) {
            z = xj2Var == null;
            if (z) {
                xj2Var = new xj2();
            }
            this.f6866 = xj2Var;
            try {
                m5942 = m5944(bArr);
                if (z) {
                    this.f6866.m9923();
                    this.f6866.close();
                }
                this.f6866 = null;
                return m5942;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            z = xj2Var == null;
            if (z) {
                xj2Var = new xj2();
            }
            this.f6866 = xj2Var;
            try {
                m5942 = m5942(bArr);
                if (z) {
                    this.f6866.m9923();
                    this.f6866.close();
                }
                this.f6866 = null;
                return m5942;
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public ArrayList m5942(byte[] bArr) {
        int length;
        xj2 xj2Var = this.f6866;
        ArrayList arrayList = new ArrayList();
        gv1 gv1Var = new gv1(arrayList, xj2Var);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 13;
            length = bArr.length;
            if (i4 > length) {
                break;
            }
            zj2.m10392();
            if ((bArr[i3] & 255) == 80 && (bArr[i3 + 1] & 255) == 71) {
                long j = (((((bArr[i3 + 2] & 255) << 24) | ((bArr[i3 + 3] & 255) << 16)) | ((bArr[i3 + 4] & 255) << 8)) | (bArr[i3 + 5] & 255)) / 90;
                int i5 = bArr[i3 + 10] & 255;
                int m5938 = m5938(i3 + 11, bArr);
                int i6 = i4 + m5938;
                if (i6 > length) {
                    break;
                }
                gv1.m5702(gv1Var, bArr, i5, i4, m5938, j);
                i3 = i6;
            } else {
                i3++;
            }
        }
        if (arrayList.isEmpty() && length >= 3) {
            int i7 = bArr[0] & 255;
            int m59382 = m5938(1, bArr);
            if ((i7 == 22 || i7 == 20 || i7 == 21 || i7 == 128 || i7 == 23) && m59382 + 3 <= length) {
                xj2 xj2Var2 = this.f6866;
                arrayList = new ArrayList();
                gv1 gv1Var2 = new gv1(arrayList, xj2Var2);
                while (true) {
                    int i8 = i2 + 3;
                    if (i8 > length) {
                        break;
                    }
                    zj2.m10392();
                    int i9 = bArr[i2] & 255;
                    int m59383 = m5938(i2 + 1, bArr);
                    i2 = i8 + m59383;
                    if (i2 > length) {
                        break;
                    }
                    gv1.m5702(gv1Var2, bArr, i9, i8, m59383, 0L);
                }
            }
        }
        return arrayList;
    }

    @Override // i.zj2
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo5943(xj2 xj2Var) {
        this.f6865 = xj2Var;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public ArrayList m5944(byte[] bArr) {
        Bitmap m5945;
        ArrayList arrayList = new ArrayList();
        if (bArr.length >= 53 && bArr[0] == 91 && bArr[13] == 45 && bArr[26] == 93) {
            long m5939 = m5939(1, bArr);
            long m59392 = m5939(14, bArr);
            int m5935 = m5935(27, bArr);
            int m59352 = m5935(29, bArr);
            int m59353 = m5935(31, bArr);
            int m59354 = m5935(33, bArr);
            if (qe3.m8503(m5939, m59392) && qe3.m8510(m5935, m59352)) {
                try {
                    if (bArr.length >= 53 && (m5945 = m5945(bArr, m5935, m59352, m5936(bArr))) != null) {
                        arrayList.add(new cj0(m5939, m59392, Collections.singletonList(new ry(null, null, m5945, m59354 <= 0 ? 0.85f : Math.min(1.0f, m59354 / Math.max(1, m59354 + m59352)), 0, 0, m59353 <= 0 ? 0.5f : Math.min(1.0f, m59353 / Math.max(1, m5935 + m59353)), m59353 <= 0 ? 1 : 0, Integer.MIN_VALUE, -3.4028235E38f, 1.0f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
                    }
                } catch (wj2 | CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Bitmap m5945(byte[] bArr, int i2, int i3, int[] iArr) {
        if (!qe3.m8510(i2, i3)) {
            return null;
        }
        int[] m9921 = this.f6866.m9921(i2, i3);
        eh ehVar = new eh(bArr);
        int i4 = (i3 + 1) / 2;
        int i5 = 0;
        while (i5 < i3) {
            zj2.m10392();
            int i6 = i5 < i4 ? i5 << 1 : ((i5 - i4) << 1) + 1;
            int i7 = 0;
            while (i7 < i2) {
                int i8 = ehVar.f5042;
                int i9 = i8 + 8;
                int i10 = ehVar.f5043;
                if (i9 > i10) {
                    break;
                }
                int m5134 = ehVar.m5134(8);
                ehVar.f5042 = i8;
                int numberOfLeadingZeros = ((m5134 == 0 ? 0 : 31 - Integer.numberOfLeadingZeros(m5134)) >> 1) << 2;
                int i11 = 14 - numberOfLeadingZeros;
                int i12 = 16 - numberOfLeadingZeros;
                if (i12 < 0 || ehVar.f5042 + i12 > i10) {
                    break;
                }
                int m51342 = ehVar.m5134(i11);
                int m51343 = ehVar.m5134(2) & 3;
                int min = m51342 == 0 ? i2 - i7 : Math.min(m51342, i2 - i7);
                int i13 = iArr[m51343];
                int i14 = i6 * i2;
                for (int i15 = 0; i15 < min; i15++) {
                    m9921[i14 + i7 + i15] = i13;
                }
                i7 += min;
            }
            int i16 = ehVar.f5042;
            int i17 = i16 & 7;
            if (i17 != 0) {
                ehVar.f5042 = (8 - i17) + i16;
            }
            i5++;
        }
        xj2 xj2Var = this.f6866;
        long m9924 = xj2Var.m9924(i2, i3);
        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        xj2Var.m9922(createBitmap, m9924);
        createBitmap.setPixels(m9921, 0, i2, 0, 0, i2, i3);
        return createBitmap;
    }
}
