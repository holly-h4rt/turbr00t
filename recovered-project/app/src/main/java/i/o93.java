package i;

import android.graphics.Bitmap;
import com.google.android.flexbox.FlexItem;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o93 implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public xj2 f10626;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public xj2 f10627;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public volatile byte[] f10628;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final Pattern f10625 = Pattern.compile("^\\s*timestamp\\s*:\\s*(\\d{2,}):(\\d{2}):(\\d{2}):(\\d{3})\\s*,\\s*filepos\\s*:\\s*([\\da-fA-F]+)\\s*$");

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final Pattern f10623 = Pattern.compile("^\\s*palette\\s*:\\s*(.+)$");

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final Pattern f10624 = Pattern.compile("^\\s*size\\s*:\\s*(\\d+)x(\\d+)\\s*$");

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static long m7638(int i2, byte[] bArr) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static ry m7639() {
        return new ry("[VobSub]", null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m7640(int i2, byte[] bArr) {
        return (bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x002a. Please report as an issue. */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m7641(byte[] bArr, int i2, int i3, n93 n93Var) {
        int i4;
        long m7638;
        int i5 = -1;
        while (i3 > 0) {
            int length = bArr.length;
            if (i3 < length - 3 && i3 < i2 && i3 != i5) {
                int m7640 = m7640(i3 + 2, bArr);
                int i6 = i3 + 4;
                while (i6 < length && i6 < i2) {
                    int i7 = i6 + 1;
                    int i8 = bArr[i6] & 255;
                    if (i8 != 133) {
                        if (i8 != 134) {
                            switch (i8) {
                                case 0:
                                case 1:
                                case 2:
                                    i6 = i7;
                                    break;
                                case 3:
                                    i4 = i6 + 3;
                                    if (i4 > length) {
                                        break;
                                    } else {
                                        int[] iArr = n93Var.f10133;
                                        byte b = bArr[i7];
                                        iArr[3] = (b >> 4) & 15;
                                        iArr[2] = b & 15;
                                        byte b2 = bArr[i6 + 2];
                                        iArr[1] = (b2 >> 4) & 15;
                                        iArr[0] = b2 & 15;
                                        i6 = i4;
                                        break;
                                    }
                                case 4:
                                    i4 = i6 + 3;
                                    if (i4 > length) {
                                        break;
                                    } else {
                                        int[] iArr2 = n93Var.f10132;
                                        byte b3 = bArr[i7];
                                        iArr2[3] = (b3 >> 4) & 15;
                                        iArr2[2] = b3 & 15;
                                        byte b4 = bArr[i6 + 2];
                                        iArr2[1] = (b4 >> 4) & 15;
                                        iArr2[0] = b4 & 15;
                                        i6 = i4;
                                        break;
                                    }
                                case 6:
                                    i4 = i6 + 5;
                                    if (i4 > length) {
                                        break;
                                    } else {
                                        n93Var.f10130 = m7640(i7, bArr);
                                        m7638 = m7640(i6 + 3, bArr);
                                        n93Var.f10131 = m7638;
                                        i6 = i4;
                                        break;
                                    }
                            }
                        } else {
                            i4 = i6 + 9;
                            if (i4 <= length) {
                                n93Var.f10130 = m7638(i7, bArr);
                                m7638 = m7638(i6 + 5, bArr);
                                n93Var.f10131 = m7638;
                                i6 = i4;
                            }
                        }
                    }
                    i4 = i6 + 7;
                    if (i4 <= length) {
                        int i9 = (bArr[i7] & 255) << 4;
                        byte b5 = bArr[i6 + 2];
                        n93Var.f10134 = i9 | ((b5 & 255) >> 4);
                        n93Var.f10128 = ((b5 & 15) << 8) | (bArr[i6 + 3] & 255);
                        int i10 = (bArr[i6 + 4] & 255) << 4;
                        byte b6 = bArr[i6 + 5];
                        n93Var.f10126 = i10 | ((b6 & 255) >> 4);
                        n93Var.f10127 = (bArr[i6 + 6] & 255) | ((b6 & 15) << 8);
                        n93Var.f10129 = true;
                        i6 = i4;
                    }
                }
                if (m7640 > i3) {
                    i5 = i3;
                    i3 = m7640;
                }
            }
            return n93Var.f10129;
        }
        return n93Var.f10129;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0067, code lost:
    
        if (r9[r8 + 1] != 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
    
        if (r9[r8 + 2] != 1) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006f, code lost:
    
        r4 = r9[r8 + 3] & 255;
        r5 = r8 + 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        if (r5 > r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        r3 = m7640(r3, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007d, code lost:
    
        if (r3 > 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007f, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0080, code lost:
    
        r3 = java.lang.Math.min(r5 + r3, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0087, code lost:
    
        if (r4 != 189) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0089, code lost:
    
        r4 = r8 + 9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008b, code lost:
    
        if (r4 > r0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
    
        r4 = r4 + (r9[r8 + 8] & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0094, code lost:
    
        if (r4 >= r3) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        if (r4 >= r0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0098, code lost:
    
        r8 = r9[r4] & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009e, code lost:
    
        if (r8 < 32) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a2, code lost:
    
        if (r8 > 63) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a4, code lost:
    
        r4 = r4 + 1;
        r8 = r3 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a8, code lost:
    
        if (r8 <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00aa, code lost:
    
        if (r4 >= r0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ac, code lost:
    
        r8 = java.lang.Math.min(r8, r0 - r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b6, code lost:
    
        if (r1.size() != 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b9, code lost:
    
        if (r8 < 2) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00bb, code lost:
    
        r2 = m7640(r4, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00bf, code lost:
    
        r1.write(r9, r4, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c2, code lost:
    
        if (r2 <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c8, code lost:
    
        if (r1.size() >= r2) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ca, code lost:
    
        r8 = r3;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m7642(int i2, byte[] bArr) {
        int length;
        int m7640;
        if (i2 < 0 || i2 >= (length = bArr.length)) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
        int i3 = -1;
        while (true) {
            int i4 = i2 + 4;
            if (i4 > length) {
                break;
            }
            zj2.m10392();
            byte b = bArr[i2];
            if (b != 0 || bArr[i2 + 1] != 0 || bArr[i2 + 2] != 1 || (bArr[i2 + 3] & 255) != 186) {
                if (b != 0 || bArr[i2 + 1] != 0 || bArr[i2 + 2] != 1 || (bArr[i2 + 3] & 255) != 187) {
                    break;
                }
                if (i2 + 6 > length) {
                    break;
                }
                m7640 = m7640(i4, bArr) + 6;
                i2 += m7640;
            } else {
                if (i2 + 14 > length) {
                    break;
                }
                m7640 = (bArr[i2 + 13] & 7) + 14;
                i2 += m7640;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m7643(nx0 nx0Var, int[] iArr, int i2, int i3, int i4, int i5, int[] iArr2) {
        int i6 = 0;
        int i7 = 0;
        while (i6 < i4) {
            int m7608 = nx0Var.m7608();
            if (m7608 < 4 && (m7608 = (m7608 << 4) | nx0Var.m7608()) < 16 && (m7608 = (m7608 << 4) | nx0Var.m7608()) < 64) {
                m7608 = (m7608 << 4) | nx0Var.m7608();
            }
            int i8 = m7608 & 3;
            int i9 = m7608 >> 2;
            if (i9 == 0) {
                i9 = i3 - i7;
            }
            int min = Math.min(i9, i3 - i7);
            int i10 = i8 < iArr2.length ? iArr2[i8] : 0;
            for (int i11 = 0; i11 < min; i11++) {
                int i12 = i2 + i7 + i11;
                if (i12 < iArr.length) {
                    iArr[i12] = i10;
                }
            }
            i7 += min;
            if (i7 >= i3) {
                if (nx0Var.f10426) {
                    nx0Var.f10426 = false;
                    nx0Var.f10424++;
                }
                i6++;
                i2 += i5;
                i7 = 0;
            }
        }
    }

    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    public final List mo3977(byte[] bArr) {
        xj2 xj2Var = this.f10626;
        boolean z = xj2Var == null;
        if (z) {
            xj2Var = new xj2();
        }
        this.f10627 = xj2Var;
        try {
            ArrayList m7644 = m7644(bArr);
            if (z) {
                this.f10627.m9923();
                this.f10627.close();
            }
            this.f10627 = null;
            return m7644;
        } catch (Throwable th) {
            if (z) {
                this.f10627.close();
            }
            this.f10627 = null;
            throw th;
        }
    }

    @Override // i.zj2
    /* renamed from: ۦۖۢ */
    public final void mo5943(xj2 xj2Var) {
        this.f10626 = xj2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0321 A[SYNTHETIC] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList m7644(byte[] bArr) {
        boolean z;
        int i2;
        byte[] bArr2;
        ArrayList arrayList;
        long j;
        ry m7639;
        byte[] m7642;
        int i3;
        int i4;
        long j2;
        int[] iArr;
        String str;
        int parseInt;
        ArrayList arrayList2 = new ArrayList();
        try {
            String[] split = qe3.m8530(new String(bArr, StandardCharsets.ISO_8859_1)).split("\r?\n");
            int[] iArr2 = new int[16];
            int length = split.length;
            int i5 = 720;
            int i6 = 0;
            int i7 = 480;
            while (true) {
                z = true;
                if (i6 >= length) {
                    break;
                }
                String str2 = split[i6];
                zj2.m10392();
                String trim = str2.trim();
                Matcher matcher = f10623.matcher(trim);
                if (matcher.matches()) {
                    String[] split2 = matcher.group(1).split("\\s*,\\s*");
                    for (int i8 = 0; i8 < Math.min(split2.length, 16); i8++) {
                        try {
                            str = split2[i8];
                        } catch (NumberFormatException unused) {
                        }
                        if (str != null) {
                            try {
                                parseInt = Integer.parseInt(str.trim(), 16);
                            } catch (NumberFormatException unused2) {
                            }
                            iArr2[i8] = parseInt | (-16777216);
                        }
                        parseInt = 0;
                        iArr2[i8] = parseInt | (-16777216);
                    }
                }
                Matcher matcher2 = f10624.matcher(trim);
                if (matcher2.matches()) {
                    try {
                        i5 = qe3.m8532(720, matcher2.group(1));
                        i7 = qe3.m8532(480, matcher2.group(2));
                        if (i5 <= 0 || i7 <= 0) {
                            i7 = 480;
                            i5 = 720;
                        }
                    } catch (NumberFormatException unused3) {
                    }
                }
                i6++;
            }
            int i9 = 0;
            ArrayList arrayList3 = new ArrayList();
            int i10 = 0;
            while (true) {
                i2 = 4;
                if (i10 >= length) {
                    break;
                }
                String str3 = split[i10];
                zj2.m10392();
                Matcher matcher3 = f10625.matcher(str3.trim());
                if (matcher3.matches()) {
                    iArr = iArr2;
                    long j3 = -1;
                    long m8526 = qe3.m8526(-1L, matcher3.group(1));
                    long m85262 = qe3.m8526(-1L, matcher3.group(2));
                    long m85263 = qe3.m8526(-1L, matcher3.group(3));
                    long m85264 = qe3.m8526(-1L, matcher3.group(4));
                    if (m8526 >= 0 && m85262 >= 0 && m85263 >= 0 && m85264 >= 0 && m85262 <= 59 && m85263 <= 59) {
                        long j4 = (m85263 * 1000) + (m85262 * 60000) + (m8526 * 3600000) + m85264;
                        String group = matcher3.group(5);
                        if (group != null) {
                            try {
                                j3 = Long.parseLong(group.trim(), 16);
                            } catch (NumberFormatException unused4) {
                            }
                        }
                        if (j3 >= 0) {
                            arrayList3.add(new long[]{j4, j3});
                        }
                    }
                } else {
                    iArr = iArr2;
                }
                i10++;
                iArr2 = iArr;
            }
            int[] iArr3 = iArr2;
            if (!arrayList3.isEmpty()) {
                byte[] bArr3 = this.f10628;
                int i11 = 0;
                while (i11 < arrayList3.size()) {
                    zj2.m10392();
                    long j5 = ((long[]) arrayList3.get(i11))[i9];
                    int i12 = i11 + 1;
                    long j6 = i12 < arrayList3.size() ? ((long[]) arrayList3.get(i12))[i9] - 1 : 2147483647L;
                    boolean z2 = z;
                    long j7 = ((long[]) arrayList3.get(i11))[z2 ? 1 : 0];
                    if (!qe3.m8503(j5, j6) || j7 < 0 || j7 > 2147483647L) {
                        bArr2 = bArr3;
                        arrayList = arrayList3;
                    } else {
                        int i13 = (int) j7;
                        if (bArr3 != null && i13 < bArr3.length) {
                            try {
                                try {
                                    m7642 = m7642(i13, bArr3);
                                } catch (wj2 | CancellationException e) {
                                    throw e;
                                }
                            } catch (Exception unused5) {
                            }
                            if (m7642.length >= i2) {
                                int m7640 = m7640(i9, m7642);
                                int m76402 = m7640(2, m7642);
                                if (m7640 == 0) {
                                    m7640 = m7642.length;
                                }
                                int min = Math.min(m7640, m7642.length);
                                if (m76402 >= i2 && m76402 < m7642.length) {
                                    n93 n93Var = new n93();
                                    if (m7641(m7642, min, m76402, n93Var) && n93Var.f10129 && n93Var.f10130 >= 0 && n93Var.f10131 >= 0) {
                                        int i14 = (n93Var.f10128 - n93Var.f10134) + 1;
                                        bArr2 = bArr3;
                                        try {
                                            i3 = n93Var.f10127 - n93Var.f10126;
                                            i4 = i3 + 1;
                                        } catch (Exception unused6) {
                                        }
                                        if (qe3.m8510(i14, i4)) {
                                            j = j5;
                                            if (i14 <= 1920 && i4 <= 1440 && i5 > 0 && i7 > 0) {
                                                try {
                                                    j2 = n93Var.f10130;
                                                } catch (Exception unused7) {
                                                }
                                                if (j2 >= 4) {
                                                    long j8 = min;
                                                    if (j2 < j8) {
                                                        long j9 = n93Var.f10131;
                                                        if (j9 >= 4 && j9 < j8) {
                                                            int[] iArr4 = new int[4];
                                                            int i15 = 0;
                                                            for (int i16 = 4; i15 < i16; i16 = 4) {
                                                                int i17 = n93Var.f10133[i15] & 15;
                                                                int[] iArr5 = iArr4;
                                                                iArr5[i15] = (((n93Var.f10132[i15] & 15) * 17) << 24) | (i17 < 16 ? iArr3[i17] & FlexItem.MAX_SIZE : 0);
                                                                i15++;
                                                                iArr4 = iArr5;
                                                            }
                                                            int[] iArr6 = iArr4;
                                                            int[] m9921 = this.f10627.m9921(i14, i4);
                                                            arrayList = arrayList3;
                                                            try {
                                                                int i18 = i14 << 1;
                                                                m7643(new nx0(m7642, (int) n93Var.f10130), m9921, 0, i14, (i3 + 2) / 2, i18, iArr6);
                                                                m7643(new nx0(m7642, (int) n93Var.f10131), m9921, i14, i14, i4 / 2, i18, iArr6);
                                                                int i19 = -1;
                                                                int i20 = i4;
                                                                int i21 = -1;
                                                                int i22 = i14;
                                                                int i23 = 0;
                                                                while (i23 < i4) {
                                                                    zj2.m10392();
                                                                    int i24 = i4;
                                                                    for (int i25 = 0; i25 < i14; i25++) {
                                                                        if ((m9921[(i23 * i14) + i25] >>> 24) != 0) {
                                                                            i22 = Math.min(i22, i25);
                                                                            i20 = Math.min(i20, i23);
                                                                            i19 = Math.max(i19, i25);
                                                                            i21 = Math.max(i21, i23);
                                                                        }
                                                                    }
                                                                    i23++;
                                                                    i4 = i24;
                                                                }
                                                                if (i19 < i22) {
                                                                    m7639 = null;
                                                                } else {
                                                                    int i26 = (i19 - i22) + 1;
                                                                    int i27 = (i21 - i20) + 1;
                                                                    xj2 xj2Var = this.f10627;
                                                                    int i28 = (i20 * i14) + i22;
                                                                    int i29 = i22;
                                                                    long m9924 = xj2Var.m9924(i26, i27);
                                                                    Bitmap createBitmap = Bitmap.createBitmap(m9921, i28, i14, i26, i27, Bitmap.Config.ARGB_8888);
                                                                    xj2Var.m9922(createBitmap, m9924);
                                                                    float f = i5;
                                                                    float f2 = i7;
                                                                    m7639 = new ry(null, null, createBitmap, (n93Var.f10126 + i20) / f2, 0, 0, (n93Var.f10134 + i29) / f, 0, Integer.MIN_VALUE, -3.4028235E38f, i26 / f, i27 / f2, -16777216, Integer.MIN_VALUE);
                                                                }
                                                            } catch (Exception unused8) {
                                                            }
                                                            if (m7639 != null) {
                                                                arrayList2.add(new cj0(j, j6, Collections.singletonList(m7639)));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            arrayList = arrayList3;
                                            m7639 = m7639();
                                            if (m7639 != null) {
                                            }
                                        }
                                        j = j5;
                                        arrayList = arrayList3;
                                        m7639 = m7639();
                                        if (m7639 != null) {
                                        }
                                    }
                                }
                            }
                            bArr2 = bArr3;
                            j = j5;
                            arrayList = arrayList3;
                            m7639 = m7639();
                            if (m7639 != null) {
                            }
                        }
                        bArr2 = bArr3;
                        j = j5;
                        arrayList = arrayList3;
                        m7639 = m7639();
                        if (m7639 != null) {
                        }
                    }
                    i11 = i12;
                    arrayList3 = arrayList;
                    z = z2 ? 1 : 0;
                    bArr3 = bArr2;
                    i9 = 0;
                    i2 = 4;
                }
            }
        } catch (Exception unused9) {
        }
        return arrayList2;
    }
}
