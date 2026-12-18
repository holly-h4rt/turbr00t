package i;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nw2 extends x51 {
    public final int O;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final boolean f10414;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public char[] f10415;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final int f10416;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final OutputStream f10417;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f10418;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final int f10419;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final byte f10420;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public byte[] f10421;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static final byte[] f10411 = (byte[]) tp.f14221.clone();

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static final byte[] f10412 = (byte[]) tp.f14214.clone();

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final byte[] f10413 = {110, 117, 108, 108};

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final byte[] f10409 = {116, 114, 117, 101};

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static final byte[] f10410 = {102, 97, 108, 115, 101};

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw2(g01 g01Var, int i2, OutputStream outputStream, char c) {
        super(g01Var, i2);
        bl blVar = g01Var.f5847;
        this.f10417 = outputStream;
        this.f10420 = (byte) c;
        if (c != '\"') {
            this.f16091 = tp.m9371(c);
        }
        this.f10414 = true;
        g01.m5463(g01Var.f5853);
        int i3 = bl.f3314[1];
        i3 = i3 <= 0 ? 0 : i3;
        byte[] bArr = (byte[]) blVar.f3316.getAndSet(1, null);
        bArr = (bArr == null || bArr.length < i3) ? new byte[i3] : bArr;
        g01Var.f5853 = bArr;
        this.f10421 = bArr;
        int length = bArr.length;
        this.O = length;
        this.f10419 = length >> 3;
        g01.m5463(g01Var.f5851);
        char[] m3797 = blVar.m3797(1, 0);
        g01Var.f5851 = m3797;
        this.f10415 = m3797;
        this.f10416 = m3797.length;
        if (m5693(v51.ESCAPE_NON_ASCII)) {
            this.f16092 = 127;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            if (this.f10421 != null && m5693(v51.AUTO_CLOSE_JSON_CONTENT)) {
                while (true) {
                    p61 p61Var = this.f6285;
                    if (!p61Var.m6683()) {
                        if (!p61Var.m6684()) {
                            break;
                        } else {
                            mo5798();
                        }
                    } else {
                        mo5800();
                    }
                }
            }
            m7581();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        this.f10418 = 0;
        g01 g01Var = this.f16090;
        OutputStream outputStream = this.f10417;
        if (outputStream != null) {
            try {
                if (g01Var.f5849 || m5693(v51.AUTO_CLOSE_TARGET)) {
                    outputStream.close();
                } else if (m5693(v51.FLUSH_PASSED_TO_STREAM)) {
                    outputStream.flush();
                }
            } catch (IOException | RuntimeException e2) {
                if (e != null) {
                    e2.addSuppressed(e);
                }
                throw e2;
            }
        }
        byte[] bArr = this.f10421;
        if (bArr != null && this.f10414) {
            this.f10421 = null;
            byte[] bArr2 = g01Var.f5853;
            if (bArr == bArr2 || bArr.length >= bArr2.length) {
                g01Var.f5853 = null;
                g01Var.f5847.f3316.set(1, bArr);
            }
            jk.m6316("Trying to release buffer smaller than original");
            return;
        }
        char[] cArr = this.f10415;
        if (cArr != null) {
            this.f10415 = null;
            char[] cArr2 = g01Var.f5851;
            if (cArr == cArr2 || cArr.length >= cArr2.length) {
                g01Var.f5851 = null;
                g01Var.f5847.f3315.set(1, cArr);
            }
            jk.m6316("Trying to release buffer smaller than original");
            return;
        }
        if (e != null) {
            throw e;
        }
    }

    @Override // java.io.Flushable
    public final void flush() {
        m7581();
        OutputStream outputStream = this.f10417;
        if (outputStream == null || !m5693(v51.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        outputStream.flush();
    }

    @Override // i.w51
    /* renamed from: ۦۖۖ */
    public final void mo5798() {
        if (!this.f6285.m6684()) {
            w51.m9771("Current context not Object but ".concat(this.f6285.m6681()));
            throw null;
        }
        d20 d20Var = this.f15573;
        if (d20Var != null) {
            d20Var.m4193(this, this.f6285.f8819 + 1);
        } else {
            if (this.f10418 >= this.O) {
                m7581();
            }
            byte[] bArr = this.f10421;
            int i2 = this.f10418;
            this.f10418 = i2 + 1;
            bArr[i2] = 125;
        }
        this.f6285 = this.f6285.f11536;
    }

    @Override // i.w51
    /* renamed from: ۦۖۛ */
    public final void mo5799(boolean z) {
        mo5692("write a boolean value");
        if (this.f10418 + 5 >= this.O) {
            m7581();
        }
        byte[] bArr = z ? f10409 : f10410;
        int length = bArr.length;
        System.arraycopy(bArr, 0, this.f10421, this.f10418, length);
        this.f10418 += length;
    }

    @Override // i.w51
    /* renamed from: ۦۖ۟ */
    public final void mo5800() {
        if (!this.f6285.m6683()) {
            w51.m9771("Current context not Array but ".concat(this.f6285.m6681()));
            throw null;
        }
        if (this.f15573 != null) {
            int i2 = this.f6285.f8819;
            mo5817(' ');
            mo5817(']');
        } else {
            if (this.f10418 >= this.O) {
                m7581();
            }
            byte[] bArr = this.f10421;
            int i3 = this.f10418;
            this.f10418 = i3 + 1;
            bArr[i3] = 93;
        }
        this.f6285 = this.f6285.f11536;
    }

    @Override // i.w51
    /* renamed from: ۦۖ۠ */
    public final void mo5801(hg hgVar, byte[] bArr, int i2) {
        gr0.m5690(i2, bArr);
        mo5692("write a binary value");
        int i3 = this.f10418;
        int i4 = this.O;
        if (i3 >= i4) {
            m7581();
        }
        byte[] bArr2 = this.f10421;
        int i5 = this.f10418;
        this.f10418 = i5 + 1;
        byte b = this.f10420;
        bArr2[i5] = b;
        int i6 = i2 - 3;
        int i7 = i4 - 6;
        int i8 = hgVar.f6625;
        byte[] bArr3 = hgVar.f6630;
        int i9 = 2;
        int i10 = i8 >> 2;
        int i11 = 0;
        while (i11 <= i6) {
            if (this.f10418 > i7) {
                m7581();
            }
            int i12 = i11 + 2;
            int i13 = ((bArr[i11 + 1] & 255) | (bArr[i11] << 8)) << 8;
            i11 += 3;
            int i14 = i13 | (bArr[i12] & 255);
            byte[] bArr4 = this.f10421;
            int i15 = this.f10418;
            bArr4[i15] = bArr3[(i14 >> 18) & 63];
            bArr4[i15 + 1] = bArr3[(i14 >> 12) & 63];
            bArr4[i15 + 2] = bArr3[(i14 >> 6) & 63];
            int i16 = i9;
            int i17 = i15 + 4;
            bArr4[i15 + 3] = bArr3[i14 & 63];
            this.f10418 = i17;
            i10--;
            if (i10 <= 0) {
                int i18 = i15 + 5;
                this.f10418 = i18;
                bArr4[i17] = 92;
                this.f10418 = i15 + 6;
                bArr4[i18] = 110;
                i10 = hgVar.f6625 >> 2;
            }
            i9 = i16;
        }
        int i19 = i9;
        int i20 = i2 - i11;
        if (i20 > 0) {
            if (this.f10418 > i7) {
                m7581();
            }
            int i21 = i11 + 1;
            int i22 = bArr[i11] << 16;
            if (i20 == i19) {
                i22 |= (bArr[i21] & 255) << 8;
            }
            byte[] bArr5 = this.f10421;
            int i23 = this.f10418;
            bArr5[i23] = bArr3[(i22 >> 18) & 63];
            int i24 = i23 + 2;
            bArr5[i23 + 1] = bArr3[(i22 >> 12) & 63];
            if (hgVar.f6626) {
                byte b2 = (byte) hgVar.f6624;
                int i25 = i23 + 3;
                bArr5[i24] = i20 == 2 ? bArr3[(i22 >> 6) & 63] : b2;
                i24 = i23 + 4;
                bArr5[i25] = b2;
            } else if (i20 == 2) {
                bArr5[i24] = bArr3[(i22 >> 6) & 63];
                i24 = i23 + 3;
            }
            this.f10418 = i24;
        }
        if (this.f10418 >= i4) {
            m7581();
        }
        byte[] bArr6 = this.f10421;
        int i26 = this.f10418;
        this.f10418 = i26 + 1;
        bArr6[i26] = b;
    }

    @Override // i.w51
    /* renamed from: ۦۗۖ */
    public final void mo5802(float f) {
        if (!this.f6286) {
            String str = uq1.f14809;
            if (Float.isFinite(f) || !v51.QUOTE_NON_NUMERIC_NUMBERS.m9609(this.f6284)) {
                mo5692("write a number");
                mo5814(uq1.m9520(f, m5693(v51.USE_FAST_DOUBLE_WRITER)));
                return;
            }
        }
        mo5811(uq1.m9520(f, m5693(v51.USE_FAST_DOUBLE_WRITER)));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00e1  */
    @Override // i.w51
    /* renamed from: ۦۗۢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo5803(String str) {
        d20 d20Var = this.f15573;
        p61 p61Var = this.f6285;
        int i2 = this.f10416;
        boolean z = this.f16095;
        byte b = this.f10420;
        int i3 = this.f10419;
        int i4 = this.O;
        int i5 = 0;
        if (d20Var != null) {
            int m8072 = p61Var.m8072(str);
            if (m8072 != 4) {
                d20 d20Var2 = this.f15573;
                if (m8072 == 1) {
                    d20Var2.f4012.getClass();
                    mo5817(',');
                }
                d20Var2.f4014.m8757(this, d20Var2.f4016);
                if (!z) {
                    int length = str.length();
                    if (length <= i2) {
                        if (this.f10418 >= i4) {
                            m7581();
                        }
                        byte[] bArr = this.f10421;
                        int i6 = this.f10418;
                        this.f10418 = i6 + 1;
                        bArr[i6] = b;
                        str.getChars(0, length, this.f10415, 0);
                        if (length <= i3) {
                            if (this.f10418 + length > i4) {
                                m7581();
                            }
                            m7583(this.f10415, 0, length);
                        } else {
                            char[] cArr = this.f10415;
                            do {
                                int min = Math.min(i3, length);
                                if (this.f10418 + min > i4) {
                                    m7581();
                                }
                                m7583(cArr, i5, min);
                                i5 += min;
                                length -= min;
                            } while (length > 0);
                        }
                        if (this.f10418 >= i4) {
                            m7581();
                        }
                        byte[] bArr2 = this.f10421;
                        int i7 = this.f10418;
                        this.f10418 = i7 + 1;
                        bArr2[i7] = b;
                        return;
                    }
                    m7586(str, true);
                    return;
                }
                m7586(str, false);
                return;
            }
            w51.m9771("Can not write a field name, expecting a value");
            throw null;
        }
        int m80722 = p61Var.m8072(str);
        if (m80722 != 4) {
            if (m80722 == 1) {
                if (this.f10418 >= i4) {
                    m7581();
                }
                byte[] bArr3 = this.f10421;
                int i8 = this.f10418;
                this.f10418 = i8 + 1;
                bArr3[i8] = 44;
            }
            if (!z) {
                int length2 = str.length();
                if (length2 <= i2) {
                    if (this.f10418 >= i4) {
                        m7581();
                    }
                    byte[] bArr4 = this.f10421;
                    int i9 = this.f10418;
                    int i10 = i9 + 1;
                    this.f10418 = i10;
                    bArr4[i9] = b;
                    if (length2 <= i3) {
                        if (i10 + length2 > i4) {
                            m7581();
                        }
                        m7582(0, length2, str);
                        if (this.f10418 >= i4) {
                            m7581();
                        }
                        byte[] bArr5 = this.f10421;
                        int i11 = this.f10418;
                        this.f10418 = i11 + 1;
                        bArr5[i11] = b;
                        return;
                    }
                    do {
                        int min2 = Math.min(i3, length2);
                        if (this.f10418 + min2 > i4) {
                            m7581();
                        }
                        m7582(i5, min2, str);
                        i5 += min2;
                        length2 -= min2;
                    } while (length2 > 0);
                    if (this.f10418 >= i4) {
                    }
                    byte[] bArr52 = this.f10421;
                    int i112 = this.f10418;
                    this.f10418 = i112 + 1;
                    bArr52[i112] = b;
                    return;
                }
                m7586(str, true);
                return;
            }
            m7586(str, false);
            return;
        }
        w51.m9771("Can not write a field name, expecting a value");
        throw null;
    }

    @Override // i.w51
    /* renamed from: ۦۗۦ */
    public final void mo5804(double d) {
        if (!this.f6286) {
            String str = uq1.f14809;
            if (Double.isFinite(d) || !v51.QUOTE_NON_NUMERIC_NUMBERS.m9609(this.f6284)) {
                mo5692("write a number");
                mo5814(uq1.m9519(d, m5693(v51.USE_FAST_DOUBLE_WRITER)));
                return;
            }
        }
        mo5811(uq1.m9519(d, m5693(v51.USE_FAST_DOUBLE_WRITER)));
    }

    @Override // i.w51
    /* renamed from: ۦۗۧ */
    public final void mo5805() {
        mo5692("write a null");
        m7585();
    }

    @Override // i.w51
    /* renamed from: ۦۘۧ */
    public final void mo5806(long j) {
        mo5692("write a number");
        boolean z = this.f6286;
        int i2 = this.O;
        int i3 = this.f10418;
        if (!z) {
            if (i3 + 21 >= i2) {
                m7581();
            }
            this.f10418 = uq1.m9524(j, this.f10418, this.f10421);
            return;
        }
        if (i3 + 23 >= i2) {
            m7581();
        }
        byte[] bArr = this.f10421;
        int i4 = this.f10418;
        int i5 = i4 + 1;
        this.f10418 = i5;
        byte b = this.f10420;
        bArr[i4] = b;
        int m9524 = uq1.m9524(j, i5, bArr);
        byte[] bArr2 = this.f10421;
        this.f10418 = m9524 + 1;
        bArr2[m9524] = b;
    }

    @Override // i.w51
    /* renamed from: ۦۘ۬ */
    public final void mo5807(int i2) {
        mo5692("write a number");
        int i3 = this.f10418 + 11;
        int i4 = this.O;
        if (i3 >= i4) {
            m7581();
        }
        if (!this.f6286) {
            this.f10418 = uq1.m9526(this.f10421, i2, this.f10418);
            return;
        }
        if (this.f10418 + 13 >= i4) {
            m7581();
        }
        byte[] bArr = this.f10421;
        int i5 = this.f10418;
        int i6 = i5 + 1;
        this.f10418 = i6;
        byte b = this.f10420;
        bArr[i5] = b;
        int m9526 = uq1.m9526(bArr, i2, i6);
        byte[] bArr2 = this.f10421;
        this.f10418 = m9526 + 1;
        bArr2[m9526] = b;
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public final int m7579(int i2, int i3) {
        byte[] bArr = this.f16093 ? f10411 : f10412;
        byte[] bArr2 = this.f10421;
        if (i2 < 55296 || i2 > 57343) {
            bArr2[i3] = (byte) ((i2 >> 12) | 224);
            int i4 = i3 + 2;
            bArr2[i3 + 1] = (byte) (((i2 >> 6) & 63) | 128);
            int i5 = i3 + 3;
            bArr2[i4] = (byte) ((i2 & 63) | 128);
            return i5;
        }
        bArr2[i3] = 92;
        bArr2[i3 + 1] = 117;
        bArr2[i3 + 2] = bArr[(i2 >> 12) & 15];
        bArr2[i3 + 3] = bArr[(i2 >> 8) & 15];
        int i6 = i3 + 5;
        bArr2[i3 + 4] = bArr[(i2 >> 4) & 15];
        int i7 = i3 + 6;
        bArr2[i6] = bArr[i2 & 15];
        return i7;
    }

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public final int m7580(int i2, int i3, int i4, char[] cArr) {
        if (i2 < 55296 || i2 > 57343) {
            byte[] bArr = this.f10421;
            int i5 = this.f10418;
            int i6 = i5 + 1;
            this.f10418 = i6;
            bArr[i5] = (byte) ((i2 >> 12) | 224);
            int i7 = i5 + 2;
            this.f10418 = i7;
            bArr[i6] = (byte) (((i2 >> 6) & 63) | 128);
            this.f10418 = i5 + 3;
            bArr[i7] = (byte) ((i2 & 63) | 128);
            return i3;
        }
        if (i3 >= i4 || cArr == null) {
            w51.m9771(String.format("Split surrogate on writeRaw() input (last character): first character 0x%4x", Integer.valueOf(i2)));
            throw null;
        }
        char c = cArr[i3];
        if (c < 56320 || c > 57343) {
            w51.m9771(String.format("Incomplete surrogate pair: first char 0x%04X, second 0x%04X", Integer.valueOf(i2), Integer.valueOf(c)));
            throw null;
        }
        int i8 = (c - 56320) + ((i2 - 55296) << 10) + 65536;
        if (this.f10418 + 4 > this.O) {
            m7581();
        }
        byte[] bArr2 = this.f10421;
        int i9 = this.f10418;
        int i10 = i9 + 1;
        this.f10418 = i10;
        bArr2[i9] = (byte) ((i8 >> 18) | 240);
        int i11 = i9 + 2;
        this.f10418 = i11;
        bArr2[i10] = (byte) (((i8 >> 12) & 63) | 128);
        int i12 = i9 + 3;
        this.f10418 = i12;
        bArr2[i11] = (byte) (((i8 >> 6) & 63) | 128);
        this.f10418 = i9 + 4;
        bArr2[i12] = (byte) ((i8 & 63) | 128);
        return i3 + 1;
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public final void m7581() {
        int i2 = this.f10418;
        if (i2 > 0) {
            this.f10418 = 0;
            this.f10417.write(this.f10421, 0, i2);
        }
    }

    @Override // i.w51
    /* renamed from: ۦۙۛ */
    public final void mo5811(String str) {
        mo5692("write a string");
        if (str == null) {
            m7585();
            return;
        }
        int length = str.length();
        if (length > this.f10419) {
            m7586(str, true);
            return;
        }
        int i2 = this.f10418 + length;
        int i3 = this.O;
        if (i2 >= i3) {
            m7581();
        }
        byte[] bArr = this.f10421;
        int i4 = this.f10418;
        this.f10418 = i4 + 1;
        byte b = this.f10420;
        bArr[i4] = b;
        m7582(0, length, str);
        if (this.f10418 >= i3) {
            m7581();
        }
        byte[] bArr2 = this.f10421;
        int i5 = this.f10418;
        this.f10418 = i5 + 1;
        bArr2[i5] = b;
    }

    @Override // i.gr0
    /* renamed from: ۦۙ۟ */
    public final void mo5692(String str) {
        byte b;
        int m8073 = this.f6285.m8073();
        if (this.f15573 != null) {
            m9883(m8073, str);
            return;
        }
        if (m8073 == 1) {
            b = 44;
        } else {
            if (m8073 != 2) {
                if (m8073 != 3) {
                    if (m8073 == 5) {
                        m9882(str);
                        throw null;
                    }
                    return;
                }
                nd2 nd2Var = this.f16094;
                if (nd2Var != null) {
                    byte[] bArr = nd2Var.f10211;
                    if (bArr == null) {
                        m61 m61Var = nd2.f10209;
                        String str2 = nd2Var.f10210;
                        m61Var.getClass();
                        bArr = m61.m7173(str2);
                        nd2Var.f10211 = bArr;
                    }
                    if (bArr.length > 0) {
                        m7587(bArr);
                        return;
                    }
                    return;
                }
                return;
            }
            b = 58;
        }
        if (this.f10418 >= this.O) {
            m7581();
        }
        byte[] bArr2 = this.f10421;
        int i2 = this.f10418;
        this.f10418 = i2 + 1;
        bArr2[i2] = b;
    }

    @Override // i.w51
    /* renamed from: ۦۙۤ */
    public final void mo5812(char[] cArr, int i2) {
        gr0.m5691(cArr, i2);
        int i3 = (i2 << 1) + i2;
        int i4 = this.f10418 + i3;
        int i5 = this.O;
        int i6 = 0;
        if (i4 > i5) {
            if (i5 < i3) {
                byte[] bArr = this.f10421;
                while (i6 < i2) {
                    do {
                        char c = cArr[i6];
                        int i7 = this.f10418;
                        if (c >= 128) {
                            if (i7 + 3 >= i5) {
                                m7581();
                            }
                            int i8 = i6 + 1;
                            char c2 = cArr[i6];
                            if (c2 < 2048) {
                                int i9 = this.f10418;
                                int i10 = i9 + 1;
                                this.f10418 = i10;
                                bArr[i9] = (byte) ((c2 >> 6) | 192);
                                this.f10418 = i9 + 2;
                                bArr[i10] = (byte) ((c2 & '?') | 128);
                            } else {
                                i8 = m7580(c2, i8, i2, cArr);
                            }
                            i6 = i8;
                        } else {
                            if (i7 >= i5) {
                                m7581();
                            }
                            int i11 = this.f10418;
                            this.f10418 = i11 + 1;
                            bArr[i11] = (byte) c;
                            i6++;
                        }
                    } while (i6 < i2);
                    return;
                }
                return;
            }
            m7581();
        }
        while (i6 < i2) {
            do {
                char c3 = cArr[i6];
                if (c3 > 127) {
                    i6++;
                    if (c3 < 2048) {
                        byte[] bArr2 = this.f10421;
                        int i12 = this.f10418;
                        int i13 = i12 + 1;
                        this.f10418 = i13;
                        bArr2[i12] = (byte) ((c3 >> 6) | 192);
                        this.f10418 = i12 + 2;
                        bArr2[i13] = (byte) ((c3 & '?') | 128);
                    } else {
                        i6 = m7580(c3, i6, i2, cArr);
                    }
                } else {
                    byte[] bArr3 = this.f10421;
                    int i14 = this.f10418;
                    this.f10418 = i14 + 1;
                    bArr3[i14] = (byte) c3;
                    i6++;
                }
            } while (i6 < i2);
            return;
        }
    }

    @Override // i.w51
    /* renamed from: ۦۙۥ */
    public final void mo5813(nd2 nd2Var) {
        byte[] bArr = this.f10421;
        int i2 = this.f10418;
        byte[] bArr2 = nd2Var.f10211;
        String str = nd2Var.f10210;
        if (bArr2 == null) {
            nd2.f10209.getClass();
            bArr2 = m61.m7173(str);
            nd2Var.f10211 = bArr2;
        }
        int length = bArr2.length;
        if (i2 + length > bArr.length) {
            length = -1;
        } else {
            System.arraycopy(bArr2, 0, bArr, i2, length);
        }
        if (length >= 0) {
            this.f10418 += length;
            return;
        }
        byte[] bArr3 = nd2Var.f10211;
        if (bArr3 == null) {
            nd2.f10209.getClass();
            bArr3 = m61.m7173(str);
            nd2Var.f10211 = bArr3;
        }
        m7587(bArr3);
    }

    @Override // i.w51
    /* renamed from: ۦۙۦ */
    public final void mo5814(String str) {
        int i2;
        char c;
        int length = str.length();
        char[] cArr = this.f10415;
        if (length <= cArr.length) {
            str.getChars(0, length, cArr, 0);
            mo5812(cArr, length);
            return;
        }
        int length2 = str.length();
        if (((length2 - length) | length) < 0) {
            w51.m9771(String.format("Invalid 'offset' (%d) and/or 'len' (%d) arguments for `String` of length %d", 0, Integer.valueOf(length), Integer.valueOf(length2)));
            throw null;
        }
        char[] cArr2 = this.f10415;
        int length3 = cArr2.length;
        if (length <= length3) {
            str.getChars(0, length, cArr2, 0);
            mo5812(cArr2, length);
            return;
        }
        int i3 = this.O;
        int min = Math.min(length3, (i3 >> 2) + (i3 >> 4));
        int i4 = min * 3;
        int i5 = 0;
        while (length > 0) {
            int min2 = Math.min(min, length);
            str.getChars(i5, i5 + min2, cArr2, 0);
            if (this.f10418 + i4 > i3) {
                m7581();
            }
            if (min2 > 1 && (c = cArr2[min2 - 1]) >= 55296 && c <= 56319) {
                min2 = i2;
            }
            int i6 = 0;
            while (i6 < min2) {
                do {
                    char c2 = cArr2[i6];
                    if (c2 > 127) {
                        i6++;
                        if (c2 < 2048) {
                            byte[] bArr = this.f10421;
                            int i7 = this.f10418;
                            int i8 = i7 + 1;
                            this.f10418 = i8;
                            bArr[i7] = (byte) ((c2 >> 6) | 192);
                            this.f10418 = i7 + 2;
                            bArr[i8] = (byte) ((c2 & '?') | 128);
                        } else {
                            i6 = m7580(c2, i6, min2, cArr2);
                        }
                    } else {
                        byte[] bArr2 = this.f10421;
                        int i9 = this.f10418;
                        this.f10418 = i9 + 1;
                        bArr2[i9] = (byte) c2;
                        i6++;
                    }
                } while (i6 < min2);
                i5 += min2;
                length -= min2;
            }
            i5 += min2;
            length -= min2;
        }
    }

    @Override // i.w51
    /* renamed from: ۦۙۧ */
    public final void mo5815() {
        mo5692("start an array");
        p61 p61Var = this.f6285;
        p61 p61Var2 = p61Var.f11535;
        if (p61Var2 == null) {
            p7 p7Var = p61Var.f11534;
            p61Var2 = new p61(1, p61Var, p7Var != null ? new p7((Closeable) p7Var.f11547) : null);
            p61Var.f11535 = p61Var2;
        } else {
            p61Var2.f8820 = 1;
            p61Var2.f8819 = -1;
            p61Var2.f11537 = null;
            p61Var2.f11538 = false;
            p7 p7Var2 = p61Var2.f11534;
            if (p7Var2 != null) {
                p7Var2.f11549 = null;
                p7Var2.f11548 = null;
                p7Var2.f11545 = null;
            }
        }
        this.f6285 = p61Var2;
        if (this.f15573 != null) {
            mo5817('[');
            return;
        }
        if (this.f10418 >= this.O) {
            m7581();
        }
        byte[] bArr = this.f10421;
        int i2 = this.f10418;
        this.f10418 = i2 + 1;
        bArr[i2] = 91;
    }

    @Override // i.w51
    /* renamed from: ۦۙۨ */
    public final void mo5816() {
        mo5692("start an object");
        p61 p61Var = this.f6285;
        p61 p61Var2 = p61Var.f11535;
        if (p61Var2 == null) {
            p7 p7Var = p61Var.f11534;
            p61Var2 = new p61(2, p61Var, p7Var != null ? new p7((Closeable) p7Var.f11547) : null);
            p61Var.f11535 = p61Var2;
        } else {
            p61Var2.f8820 = 2;
            p61Var2.f8819 = -1;
            p61Var2.f11537 = null;
            p61Var2.f11538 = false;
            p7 p7Var2 = p61Var2.f11534;
            if (p7Var2 != null) {
                p7Var2.f11549 = null;
                p7Var2.f11548 = null;
                p7Var2.f11545 = null;
            }
        }
        this.f6285 = p61Var2;
        d20 d20Var = this.f15573;
        if (d20Var != null) {
            mo5817('{');
            d20Var.f4014.getClass();
            d20Var.f4016++;
        } else {
            if (this.f10418 >= this.O) {
                m7581();
            }
            byte[] bArr = this.f10421;
            int i2 = this.f10418;
            this.f10418 = i2 + 1;
            bArr[i2] = 123;
        }
    }

    @Override // i.w51
    /* renamed from: ۦۙ۬ */
    public final void mo5817(char c) {
        if (this.f10418 + 3 >= this.O) {
            m7581();
        }
        byte[] bArr = this.f10421;
        if (c <= 127) {
            int i2 = this.f10418;
            this.f10418 = i2 + 1;
            bArr[i2] = (byte) c;
        } else {
            if (c >= 2048) {
                m7580(c, 0, 0, null);
                return;
            }
            int i3 = this.f10418;
            int i4 = i3 + 1;
            this.f10418 = i4;
            bArr[i3] = (byte) ((c >> 6) | 192);
            this.f10418 = i3 + 2;
            bArr[i4] = (byte) ((c & '?') | 128);
        }
    }

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public final void m7582(int i2, int i3, String str) {
        int i4;
        int m7579;
        int m75792;
        char charAt;
        int i5 = i3 + i2;
        int i6 = this.f10418;
        byte[] bArr = this.f10421;
        int[] iArr = this.f16091;
        while (i2 < i5 && (charAt = str.charAt(i2)) <= 127 && iArr[charAt] == 0) {
            bArr[i6] = (byte) charAt;
            i2++;
            i6++;
        }
        this.f10418 = i6;
        if (i2 < i5) {
            int i7 = this.f16092;
            int i8 = this.O;
            if (i7 == 0) {
                if (((i5 - i2) * 6) + i6 > i8) {
                    m7581();
                }
                i4 = this.f10418;
                byte[] bArr2 = this.f10421;
                int[] iArr2 = this.f16091;
                while (i2 < i5) {
                    int i9 = i2 + 1;
                    char charAt2 = str.charAt(i2);
                    if (charAt2 <= 127) {
                        int i10 = iArr2[charAt2];
                        if (i10 == 0) {
                            bArr2[i4] = (byte) charAt2;
                            i4++;
                        } else if (i10 > 0) {
                            int i11 = i4 + 1;
                            bArr2[i4] = 92;
                            i4 += 2;
                            bArr2[i11] = (byte) i10;
                        } else {
                            m75792 = m7584(charAt2, i4);
                            i4 = m75792;
                        }
                    } else if (charAt2 <= 2047) {
                        int i12 = i4 + 1;
                        bArr2[i4] = (byte) ((charAt2 >> 6) | 192);
                        i4 += 2;
                        bArr2[i12] = (byte) ((charAt2 & '?') | 128);
                    } else {
                        m75792 = m7579(charAt2, i4);
                        i4 = m75792;
                    }
                    i2 = i9;
                }
            } else {
                if (((i5 - i2) * 6) + i6 > i8) {
                    m7581();
                }
                i4 = this.f10418;
                byte[] bArr3 = this.f10421;
                int[] iArr3 = this.f16091;
                int i13 = this.f16092;
                while (i2 < i5) {
                    int i14 = i2 + 1;
                    char charAt3 = str.charAt(i2);
                    if (charAt3 <= 127) {
                        int i15 = iArr3[charAt3];
                        if (i15 == 0) {
                            bArr3[i4] = (byte) charAt3;
                            i4++;
                        } else {
                            if (i15 > 0) {
                                int i16 = i4 + 1;
                                bArr3[i4] = 92;
                                i4 += 2;
                                bArr3[i16] = (byte) i15;
                            }
                            m7579 = m7584(charAt3, i4);
                        }
                        i2 = i14;
                    } else {
                        if (charAt3 <= i13) {
                            if (charAt3 <= 2047) {
                                int i17 = i4 + 1;
                                bArr3[i4] = (byte) ((charAt3 >> 6) | 192);
                                i4 += 2;
                                bArr3[i17] = (byte) ((charAt3 & '?') | 128);
                                i2 = i14;
                            } else {
                                m7579 = m7579(charAt3, i4);
                            }
                        }
                        m7579 = m7584(charAt3, i4);
                    }
                    i4 = m7579;
                    i2 = i14;
                }
            }
            this.f10418 = i4;
        }
    }

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public final void m7583(char[] cArr, int i2, int i3) {
        int i4;
        int m7579;
        int m75792;
        char c;
        int i5 = i3 + i2;
        int i6 = this.f10418;
        byte[] bArr = this.f10421;
        int[] iArr = this.f16091;
        while (i2 < i5 && (c = cArr[i2]) <= 127 && iArr[c] == 0) {
            bArr[i6] = (byte) c;
            i2++;
            i6++;
        }
        this.f10418 = i6;
        if (i2 < i5) {
            int i7 = this.f16092;
            int i8 = this.O;
            if (i7 == 0) {
                if (((i5 - i2) * 6) + i6 > i8) {
                    m7581();
                }
                i4 = this.f10418;
                byte[] bArr2 = this.f10421;
                int[] iArr2 = this.f16091;
                while (i2 < i5) {
                    int i9 = i2 + 1;
                    char c2 = cArr[i2];
                    if (c2 <= 127) {
                        int i10 = iArr2[c2];
                        if (i10 == 0) {
                            bArr2[i4] = (byte) c2;
                            i4++;
                        } else if (i10 > 0) {
                            int i11 = i4 + 1;
                            bArr2[i4] = 92;
                            i4 += 2;
                            bArr2[i11] = (byte) i10;
                        } else {
                            m75792 = m7584(c2, i4);
                            i4 = m75792;
                        }
                    } else if (c2 <= 2047) {
                        int i12 = i4 + 1;
                        bArr2[i4] = (byte) ((c2 >> 6) | 192);
                        i4 += 2;
                        bArr2[i12] = (byte) ((c2 & '?') | 128);
                    } else {
                        m75792 = m7579(c2, i4);
                        i4 = m75792;
                    }
                    i2 = i9;
                }
            } else {
                if (((i5 - i2) * 6) + i6 > i8) {
                    m7581();
                }
                i4 = this.f10418;
                byte[] bArr3 = this.f10421;
                int[] iArr3 = this.f16091;
                int i13 = this.f16092;
                while (i2 < i5) {
                    int i14 = i2 + 1;
                    char c3 = cArr[i2];
                    if (c3 <= 127) {
                        int i15 = iArr3[c3];
                        if (i15 == 0) {
                            bArr3[i4] = (byte) c3;
                            i4++;
                        } else {
                            if (i15 > 0) {
                                int i16 = i4 + 1;
                                bArr3[i4] = 92;
                                i4 += 2;
                                bArr3[i16] = (byte) i15;
                            }
                            m7579 = m7584(c3, i4);
                        }
                        i2 = i14;
                    } else {
                        if (c3 <= i13) {
                            if (c3 <= 2047) {
                                int i17 = i4 + 1;
                                bArr3[i4] = (byte) ((c3 >> 6) | 192);
                                i4 += 2;
                                bArr3[i17] = (byte) ((c3 & '?') | 128);
                                i2 = i14;
                            } else {
                                m7579 = m7579(c3, i4);
                            }
                        }
                        m7579 = m7584(c3, i4);
                    }
                    i4 = m7579;
                    i2 = i14;
                }
            }
            this.f10418 = i4;
        }
    }

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public final int m7584(int i2, int i3) {
        int i4;
        byte[] bArr = this.f10421;
        byte[] bArr2 = this.f16093 ? f10411 : f10412;
        bArr[i3] = 92;
        int i5 = i3 + 2;
        bArr[i3 + 1] = 117;
        if (i2 > 255) {
            int i6 = i2 >> 8;
            int i7 = i3 + 3;
            bArr[i5] = bArr2[(i6 & 255) >> 4];
            i4 = i3 + 4;
            bArr[i7] = bArr2[i6 & 15];
            i2 &= 255;
        } else {
            int i8 = i3 + 3;
            bArr[i5] = 48;
            i4 = i3 + 4;
            bArr[i8] = 48;
        }
        int i9 = i4 + 1;
        bArr[i4] = bArr2[i2 >> 4];
        int i10 = i4 + 2;
        bArr[i9] = bArr2[i2 & 15];
        return i10;
    }

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public final void m7585() {
        if (this.f10418 + 4 >= this.O) {
            m7581();
        }
        System.arraycopy(f10413, 0, this.f10421, this.f10418, 4);
        this.f10418 += 4;
    }

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public final void m7586(String str, boolean z) {
        byte b = this.f10420;
        int i2 = this.O;
        if (z) {
            if (this.f10418 >= i2) {
                m7581();
            }
            byte[] bArr = this.f10421;
            int i3 = this.f10418;
            this.f10418 = i3 + 1;
            bArr[i3] = b;
        }
        int length = str.length();
        int i4 = 0;
        while (length > 0) {
            int min = Math.min(this.f10419, length);
            if (this.f10418 + min > i2) {
                m7581();
            }
            m7582(i4, min, str);
            i4 += min;
            length -= min;
        }
        if (z) {
            if (this.f10418 >= i2) {
                m7581();
            }
            byte[] bArr2 = this.f10421;
            int i5 = this.f10418;
            this.f10418 = i5 + 1;
            bArr2[i5] = b;
        }
    }

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public final void m7587(byte[] bArr) {
        int length = bArr.length;
        if (this.f10418 + length > this.O) {
            m7581();
            if (length > 512) {
                this.f10417.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this.f10421, this.f10418, length);
        this.f10418 += length;
    }
}
