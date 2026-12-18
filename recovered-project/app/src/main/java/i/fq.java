package i;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fq implements zj2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5707;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f5708;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f5709;

    public fq(int i2) {
        this.f5707 = i2;
        if (i2 != 3) {
            this.f5708 = 0L;
        } else {
            this.f5709 = new s31();
        }
    }

    public fq(long j, List list) {
        this.f5707 = 1;
        this.f5708 = j;
        this.f5709 = Collections.unmodifiableList(new ArrayList(list));
    }

    public fq(b22 b22Var) {
        this.f5707 = 2;
        b22Var.getClass();
        this.f5709 = b22Var;
        this.f5708 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static long m5416(int i2, byte[] bArr) {
        int i3;
        long j = 0;
        for (int i4 = 0; i4 < 8 && (i3 = i2 + i4) < bArr.length; i4++) {
            j |= (bArr[i3] & 255) << (i4 << 3);
        }
        return j;
    }

    public String toString() {
        if (this.f5707 != 0) {
            return super.toString();
        }
        if (((fq) this.f5709) == null) {
            return Long.toBinaryString(this.f5708);
        }
        return ((fq) this.f5709).toString() + "xx" + Long.toBinaryString(this.f5708);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean m5417(int i2) {
        if (i2 >= 64) {
            m5420();
            return ((fq) this.f5709).m5417(i2 - 64);
        }
        long j = 1 << i2;
        long j2 = this.f5708;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.f5708 = j3;
        long j4 = j - 1;
        this.f5708 = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        fq fqVar = (fq) this.f5709;
        if (fqVar != null) {
            if (fqVar.m5421(0)) {
                m5419(63);
            }
            ((fq) this.f5709).m5417(0);
        }
        return z;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public void m5418() {
        this.f5708 = 0L;
        fq fqVar = (fq) this.f5709;
        if (fqVar != null) {
            fqVar.m5418();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    @Override // i.zj2
    /* renamed from: ۦۖۚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List mo3977(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        s21 s21Var;
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        int i6;
        long j;
        la0 la0Var;
        int i7;
        int i8;
        int i9;
        boolean z;
        byte[] bArr2 = bArr;
        s31 s31Var = (s31) this.f5709;
        int length = bArr2.length;
        long j2 = -1;
        int i10 = 4;
        if (length >= 11 && bArr2[0] == 116 && bArr2[1] == 118 && bArr2[2] == 48) {
            i2 = 2;
            i3 = 1;
            s21Var = new s21(m5416(3, bArr2), 11);
        } else {
            i2 = 2;
            i3 = 1;
            if (length < 3 || bArr2[0] != 84 || bArr2[1] != 86 || bArr2[2] != 48) {
                i4 = 2;
                c = 3;
                i5 = 0;
                s21Var = (length < 12 || !(((b4 = bArr2[0]) == 105 || b4 == 73) && (((b5 = bArr2[1]) == 118 || b5 == 86) && (((b6 = bArr2[2]) == 116 || b6 == 84) && bArr2[3] == 48)))) ? (length < 12 || !(((b = bArr2[0]) == 105 || b == 73) && (((b2 = bArr2[1]) == 116 || b2 == 84) && (((b3 = bArr2[2]) == 118 || b3 == 86) && bArr2[3] == 48)))) ? null : b == 105 ? new s21(m5416(4, bArr2), 12) : new s21(-1L, 4) : b4 == 105 ? new s21(m5416(4, bArr2), 12) : new s21(-1L, 4);
                long j3 = 0;
                if (s21Var != null) {
                    la0Var = new la0((boolean) i5, 0L, "");
                    j = 0;
                    i6 = 127;
                } else {
                    int i11 = s21Var.f13283;
                    long j4 = this.f5708;
                    String str = "";
                    int i12 = i5;
                    int i13 = i12;
                    int i14 = i13;
                    i6 = 127;
                    while (i12 < 36 && (i7 = i11 + 43) <= length) {
                        long j5 = j3;
                        if (((s21Var.f13284 >>> i12) & 1) == j5) {
                            i8 = i10;
                        } else {
                            int i15 = (i12 < 18 ? i12 : i12 - 18) + 6;
                            int i16 = i12 < 18 ? 0 : i3;
                            int i17 = bArr2[i11] & 15;
                            i8 = i10;
                            if (i17 == i10 && i15 == 21) {
                                if (s31Var.m9099(i16, bArr[i11 + 1] & 255, bArr[i11 + 2] & 255)) {
                                    if (j2 < j5) {
                                        j2 = j4;
                                    }
                                    str = s31Var.m9101();
                                    i13 = i3;
                                }
                                j4 += 33367;
                            } else if (i17 == i3) {
                                int min = Math.min(length, i7);
                                StringBuilder sb = new StringBuilder();
                                for (int i18 = i11 + 1; i18 < min; i18++) {
                                    int i19 = bArr[i18] & Byte.MAX_VALUE;
                                    sb.append((i19 < 32 || i19 > 126) ? ' ' : (char) i19);
                                }
                                String trim = sb.toString().trim();
                                if (!trim.isEmpty()) {
                                    if (j2 < j5) {
                                        j2 = j4;
                                    }
                                    str = trim;
                                    i14 = 1;
                                }
                            }
                            i11 = i7;
                        }
                        i12++;
                        bArr2 = bArr;
                        j3 = j5;
                        i10 = i8;
                        i3 = 1;
                    }
                    j = j3;
                    this.f5708 = j4;
                    if (str.isEmpty()) {
                        la0Var = new la0((i13 == 0 && i14 == 0) ? false : true, j4, "");
                    } else {
                        boolean z2 = (i13 == 0 && i14 == 0) ? false : true;
                        if (j2 < j) {
                            j2 = j;
                        }
                        la0Var = new la0(z2, j2, str);
                    }
                }
                if (!la0Var.f8897) {
                    int i20 = 0;
                    while (true) {
                        i9 = i20 + 7;
                        if (i9 >= length) {
                            i9 = -1;
                            break;
                        }
                        if (bArr[i20] == 71 && bArr[i20 + 1] == 65 && bArr[i20 + 2] == 57 && bArr[i20 + 3] == 52 && (bArr[i20 + 4] & 255) == c) {
                            break;
                        }
                        i20++;
                        c = 3;
                    }
                    if (i9 < 0) {
                        i9 = 0;
                    }
                    boolean z3 = false;
                    while (true) {
                        int i21 = i9 + 2;
                        if (i21 >= length) {
                            break;
                        }
                        byte b7 = bArr[i9];
                        int i22 = bArr[i9 + 1] & 255;
                        int i23 = bArr[i21] & 255;
                        s31Var.getClass();
                        int i24 = b7 & 3;
                        int i25 = i4;
                        if ((b7 & 4) != 0 && i24 != i25 && i24 != 3) {
                            int i26 = s31Var.f13319;
                            if (i26 < 0) {
                                s31Var.f13319 = i24;
                                i26 = i24;
                            }
                            if (i24 == i26 && s31.m9097(i23)) {
                                if (!s31.m9097(i22)) {
                                    i22 = i6;
                                }
                                z = s31Var.m9099(i24, i22, i23);
                                if (!z) {
                                    z3 = true;
                                }
                                i9 += 3;
                                i4 = i25;
                            }
                        }
                        z = false;
                        if (!z) {
                        }
                        i9 += 3;
                        i4 = i25;
                    }
                    la0Var = new la0(z3, j, s31Var.m9101());
                }
                String m10391 = zj2.m10391(la0Var.f8898);
                return !m10391.isEmpty() ? Collections.EMPTY_LIST : Collections.singletonList(new cj0(Math.max(0L, la0Var.f8896 / 1000), 2147483647L, Collections.singletonList(new ry(m10391, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -16777216, Integer.MIN_VALUE))));
            }
            s21Var = new s21(-1L, 3);
        }
        i5 = 0;
        c = 3;
        i4 = i2;
        long j32 = 0;
        if (s21Var != null) {
        }
        if (!la0Var.f8897) {
        }
        String m103912 = zj2.m10391(la0Var.f8898);
        if (!m103912.isEmpty()) {
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public void m5419(int i2) {
        if (i2 < 64) {
            this.f5708 |= 1 << i2;
        } else {
            m5420();
            ((fq) this.f5709).m5419(i2 - 64);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m5420() {
        if (((fq) this.f5709) == null) {
            this.f5709 = new fq(0);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean m5421(int i2) {
        if (i2 < 64) {
            return ((1 << i2) & this.f5708) != 0;
        }
        m5420();
        return ((fq) this.f5709).m5421(i2 - 64);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m5422(int i2, boolean z) {
        if (i2 >= 64) {
            m5420();
            ((fq) this.f5709).m5422(i2 - 64, z);
            return;
        }
        long j = this.f5708;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i2) - 1;
        this.f5708 = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            m5419(i2);
        } else {
            m5423(i2);
        }
        if (z2 || ((fq) this.f5709) != null) {
            m5420();
            ((fq) this.f5709).m5422(0, z2);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m5423(int i2) {
        if (i2 < 64) {
            this.f5708 &= ~(1 << i2);
            return;
        }
        fq fqVar = (fq) this.f5709;
        if (fqVar != null) {
            fqVar.m5423(i2 - 64);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public qa0 m5424(long j, String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        for (qa0 qa0Var : (List) this.f5709) {
            if (qa0Var.f12147.equals(upperCase)) {
                long j2 = qa0Var.f12146;
                if (j2 == j || j2 == 0) {
                    return qa0Var;
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int m5425(int i2) {
        long j;
        fq fqVar = (fq) this.f5709;
        if (fqVar == null) {
            long j2 = this.f5708;
            if (i2 >= 64) {
                return Long.bitCount(j2);
            }
            j = ((1 << i2) - 1) & j2;
        } else {
            if (i2 >= 64) {
                return Long.bitCount(this.f5708) + fqVar.m5425(i2 - 64);
            }
            j = ((1 << i2) - 1) & this.f5708;
        }
        return Long.bitCount(j);
    }
}
