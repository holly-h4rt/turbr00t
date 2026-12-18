package i;

import java.io.Closeable;
import java.io.IOException;
import java.io.Writer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class he3 extends x51 {
    public int O;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public char[] f6610;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final Writer f6611;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f6612;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final int f6613;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final char f6614;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public char[] f6615;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final char[] f6609 = (char[]) tp.f14220.clone();

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final char[] f6608 = (char[]) tp.f14219.clone();

    public he3(g01 g01Var, int i2, Writer writer, char c) {
        super(g01Var, i2);
        this.f6611 = writer;
        g01.m5463(g01Var.f5851);
        char[] m3797 = g01Var.f5847.m3797(1, 0);
        g01Var.f5851 = m3797;
        this.f6615 = m3797;
        this.f6613 = m3797.length;
        this.f6614 = c;
        if (c != '\"') {
            this.f16091 = tp.m9371(c);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            if (this.f6615 != null && m5693(v51.AUTO_CLOSE_JSON_CONTENT)) {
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
            m5808();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        this.f6612 = 0;
        this.O = 0;
        g01 g01Var = this.f16090;
        Writer writer = this.f6611;
        if (writer != null) {
            try {
                if (g01Var.f5849 || m5693(v51.AUTO_CLOSE_TARGET)) {
                    writer.close();
                } else if (m5693(v51.FLUSH_PASSED_TO_STREAM)) {
                    writer.flush();
                }
            } catch (IOException | RuntimeException e2) {
                if (e != null) {
                    e2.addSuppressed(e);
                }
                throw e2;
            }
        }
        char[] cArr = this.f6615;
        if (cArr != null) {
            this.f6615 = null;
            char[] cArr2 = g01Var.f5851;
            if (cArr != cArr2 && cArr.length < cArr2.length) {
                jk.m6316("Trying to release buffer smaller than original");
                return;
            } else {
                g01Var.f5851 = null;
                g01Var.f5847.f3315.set(1, cArr);
            }
        }
        if (e != null) {
            throw e;
        }
    }

    @Override // java.io.Flushable
    public final void flush() {
        m5808();
        Writer writer = this.f6611;
        if (writer == null || !m5693(v51.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        writer.flush();
    }

    @Override // i.w51
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void mo5798() {
        if (!this.f6285.m6684()) {
            w51.m9771("Current context not Object but ".concat(this.f6285.m6681()));
            throw null;
        }
        d20 d20Var = this.f15573;
        if (d20Var != null) {
            d20Var.m4193(this, this.f6285.f8819 + 1);
        } else {
            if (this.O >= this.f6613) {
                m5808();
            }
            char[] cArr = this.f6615;
            int i2 = this.O;
            this.O = i2 + 1;
            cArr[i2] = '}';
        }
        this.f6285 = this.f6285.f11536;
    }

    @Override // i.w51
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void mo5799(boolean z) {
        int i2;
        mo5692("write a boolean value");
        if (this.O + 5 >= this.f6613) {
            m5808();
        }
        int i3 = this.O;
        char[] cArr = this.f6615;
        if (z) {
            cArr[i3] = 't';
            cArr[i3 + 1] = 'r';
            cArr[i3 + 2] = 'u';
            i2 = i3 + 3;
            cArr[i2] = 'e';
        } else {
            cArr[i3] = 'f';
            cArr[i3 + 1] = 'a';
            cArr[i3 + 2] = 'l';
            cArr[i3 + 3] = 's';
            i2 = i3 + 4;
            cArr[i2] = 'e';
        }
        this.O = i2 + 1;
    }

    @Override // i.w51
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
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
            if (this.O >= this.f6613) {
                m5808();
            }
            char[] cArr = this.f6615;
            int i3 = this.O;
            this.O = i3 + 1;
            cArr[i3] = ']';
        }
        this.f6285 = this.f6285.f11536;
    }

    @Override // i.w51
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo5801(hg hgVar, byte[] bArr, int i2) {
        gr0.m5690(i2, bArr);
        mo5692("write a binary value");
        int i3 = this.O;
        int i4 = this.f6613;
        if (i3 >= i4) {
            m5808();
        }
        char[] cArr = this.f6615;
        int i5 = this.O;
        this.O = i5 + 1;
        char c = this.f6614;
        cArr[i5] = c;
        int i6 = i2 - 3;
        int i7 = i4 - 6;
        int i8 = hgVar.f6625;
        char[] cArr2 = hgVar.f6628;
        int i9 = 2;
        int i10 = i8 >> 2;
        int i11 = 0;
        while (i11 <= i6) {
            if (this.O > i7) {
                m5808();
            }
            int i12 = i11 + 2;
            int i13 = ((bArr[i11 + 1] & 255) | (bArr[i11] << 8)) << 8;
            i11 += 3;
            int i14 = i13 | (bArr[i12] & 255);
            char[] cArr3 = this.f6615;
            int i15 = this.O;
            cArr3[i15] = cArr2[(i14 >> 18) & 63];
            cArr3[i15 + 1] = cArr2[(i14 >> 12) & 63];
            cArr3[i15 + 2] = cArr2[(i14 >> 6) & 63];
            int i16 = i9;
            int i17 = i15 + 4;
            cArr3[i15 + 3] = cArr2[i14 & 63];
            this.O = i17;
            i10--;
            if (i10 <= 0) {
                int i18 = i15 + 5;
                this.O = i18;
                cArr3[i17] = '\\';
                this.O = i15 + 6;
                cArr3[i18] = 'n';
                i10 = hgVar.f6625 >> 2;
            }
            i9 = i16;
        }
        int i19 = i9;
        int i20 = i2 - i11;
        if (i20 > 0) {
            if (this.O > i7) {
                m5808();
            }
            int i21 = i11 + 1;
            int i22 = bArr[i11] << 16;
            if (i20 == i19) {
                i22 |= (bArr[i21] & 255) << 8;
            }
            char[] cArr4 = this.f6615;
            int i23 = this.O;
            char c2 = hgVar.f6624;
            cArr4[i23] = cArr2[(i22 >> 18) & 63];
            int i24 = i23 + 2;
            cArr4[i23 + 1] = cArr2[(i22 >> 12) & 63];
            if (hgVar.f6626) {
                int i25 = i23 + 3;
                cArr4[i24] = i20 == 2 ? cArr2[(i22 >> 6) & 63] : c2;
                i24 = i23 + 4;
                cArr4[i25] = c2;
            } else if (i20 == 2) {
                cArr4[i24] = cArr2[(i22 >> 6) & 63];
                i24 = i23 + 3;
            }
            this.O = i24;
        }
        if (this.O >= i4) {
            m5808();
        }
        char[] cArr5 = this.f6615;
        int i26 = this.O;
        this.O = i26 + 1;
        cArr5[i26] = c;
    }

    @Override // i.w51
    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final void mo5802(float f) {
        if (!this.f6286) {
            String str = uq1.f14809;
            if (Float.isFinite(f) || !m5693(v51.QUOTE_NON_NUMERIC_NUMBERS)) {
                mo5692("write a number");
                mo5814(uq1.m9520(f, m5693(v51.USE_FAST_DOUBLE_WRITER)));
                return;
            }
        }
        mo5811(uq1.m9520(f, m5693(v51.USE_FAST_DOUBLE_WRITER)));
    }

    @Override // i.w51
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final void mo5803(String str) {
        int m8072 = this.f6285.m8072(str);
        if (m8072 == 4) {
            w51.m9771("Can not write a field name, expecting a value");
            throw null;
        }
        boolean z = m8072 == 1;
        d20 d20Var = this.f15573;
        boolean z2 = this.f16095;
        int i2 = this.f6613;
        char c = this.f6614;
        if (d20Var != null) {
            r10 r10Var = d20Var.f4014;
            if (z) {
                d20Var.f4012.getClass();
                mo5817(',');
            }
            r10Var.m8757(this, d20Var.f4016);
            if (!z2) {
                if (this.O >= i2) {
                    m5808();
                }
                char[] cArr = this.f6615;
                int i3 = this.O;
                this.O = i3 + 1;
                cArr[i3] = c;
                m5819(str);
                if (this.O >= i2) {
                    m5808();
                }
                char[] cArr2 = this.f6615;
                int i4 = this.O;
                this.O = i4 + 1;
                cArr2[i4] = c;
                return;
            }
        } else {
            if (this.O + 1 >= i2) {
                m5808();
            }
            if (z) {
                char[] cArr3 = this.f6615;
                int i5 = this.O;
                this.O = i5 + 1;
                cArr3[i5] = ',';
            }
            if (!z2) {
                char[] cArr4 = this.f6615;
                int i6 = this.O;
                this.O = i6 + 1;
                cArr4[i6] = c;
                m5819(str);
                if (this.O >= i2) {
                    m5808();
                }
                char[] cArr5 = this.f6615;
                int i7 = this.O;
                this.O = i7 + 1;
                cArr5[i7] = c;
                return;
            }
        }
        m5819(str);
    }

    @Override // i.w51
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final void mo5804(double d) {
        if (!this.f6286) {
            String str = uq1.f14809;
            if (Double.isFinite(d) || !m5693(v51.QUOTE_NON_NUMERIC_NUMBERS)) {
                mo5692("write a number");
                mo5814(uq1.m9519(d, m5693(v51.USE_FAST_DOUBLE_WRITER)));
                return;
            }
        }
        mo5811(uq1.m9519(d, m5693(v51.USE_FAST_DOUBLE_WRITER)));
    }

    @Override // i.w51
    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final void mo5805() {
        mo5692("write a null");
        m5818();
    }

    @Override // i.w51
    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final void mo5806(long j) {
        mo5692("write a number");
        boolean z = this.f6286;
        int i2 = this.f6613;
        int i3 = this.O;
        if (!z) {
            if (i3 + 21 >= i2) {
                m5808();
            }
            this.O = uq1.m9525(j, this.f6615, this.O);
            return;
        }
        if (i3 + 23 >= i2) {
            m5808();
        }
        char[] cArr = this.f6615;
        int i4 = this.O;
        int i5 = i4 + 1;
        this.O = i5;
        char c = this.f6614;
        cArr[i4] = c;
        int m9525 = uq1.m9525(j, cArr, i5);
        char[] cArr2 = this.f6615;
        this.O = m9525 + 1;
        cArr2[m9525] = c;
    }

    @Override // i.w51
    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final void mo5807(int i2) {
        mo5692("write a number");
        boolean z = this.f6286;
        int i3 = this.f6613;
        int i4 = this.O;
        if (!z) {
            if (i4 + 11 >= i3) {
                m5808();
            }
            this.O = uq1.m9527(this.f6615, i2, this.O);
            return;
        }
        if (i4 + 13 >= i3) {
            m5808();
        }
        char[] cArr = this.f6615;
        int i5 = this.O;
        int i6 = i5 + 1;
        this.O = i6;
        char c = this.f6614;
        cArr[i5] = c;
        int m9527 = uq1.m9527(cArr, i2, i6);
        char[] cArr2 = this.f6615;
        this.O = m9527 + 1;
        cArr2[m9527] = c;
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public final void m5808() {
        int i2 = this.O;
        int i3 = this.f6612;
        int i4 = i2 - i3;
        if (i4 > 0) {
            this.f6612 = 0;
            this.O = 0;
            this.f6611.write(this.f6615, i3, i4);
        }
    }

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public final int m5809(char[] cArr, int i2, int i3, char c, int i4) {
        int i5;
        Writer writer = this.f6611;
        if (i4 >= 0) {
            if (i2 > 1 && i2 < i3) {
                int i6 = i2 - 2;
                cArr[i6] = '\\';
                cArr[i2 - 1] = (char) i4;
                return i6;
            }
            char[] cArr2 = this.f6610;
            if (cArr2 == null) {
                cArr2 = m5810();
            }
            cArr2[1] = (char) i4;
            writer.write(cArr2, 0, 2);
            return i2;
        }
        if (i4 == -2) {
            throw null;
        }
        char[] cArr3 = this.f16093 ? f6609 : f6608;
        if (i2 <= 5 || i2 >= i3) {
            char[] cArr4 = this.f6610;
            if (cArr4 == null) {
                cArr4 = m5810();
            }
            this.f6612 = this.O;
            if (c <= 255) {
                cArr4[6] = cArr3[c >> 4];
                cArr4[7] = cArr3[c & 15];
                writer.write(cArr4, 2, 6);
                return i2;
            }
            int i7 = c >> '\b';
            cArr4[10] = cArr3[(i7 & 255) >> 4];
            cArr4[11] = cArr3[i7 & 15];
            cArr4[12] = cArr3[(c & 255) >> 4];
            cArr4[13] = cArr3[c & 15];
            writer.write(cArr4, 8, 6);
            return i2;
        }
        cArr[i2 - 6] = '\\';
        int i8 = i2 - 4;
        cArr[i2 - 5] = 'u';
        if (c > 255) {
            int i9 = c >> '\b';
            int i10 = i2 - 3;
            cArr[i8] = cArr3[(i9 & 255) >> 4];
            i5 = i2 - 2;
            cArr[i10] = cArr3[i9 & 15];
            c = (char) (c & 255);
        } else {
            int i11 = i2 - 3;
            cArr[i8] = '0';
            i5 = i2 - 2;
            cArr[i11] = '0';
        }
        cArr[i5] = cArr3[c >> 4];
        cArr[i5 + 1] = cArr3[c & 15];
        return i5 - 4;
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public final char[] m5810() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u'};
        this.f6610 = cArr;
        return cArr;
    }

    @Override // i.w51
    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final void mo5811(String str) {
        mo5692("write a string");
        if (str == null) {
            m5818();
            return;
        }
        int i2 = this.O;
        int i3 = this.f6613;
        if (i2 >= i3) {
            m5808();
        }
        char[] cArr = this.f6615;
        int i4 = this.O;
        this.O = i4 + 1;
        char c = this.f6614;
        cArr[i4] = c;
        m5819(str);
        if (this.O >= i3) {
            m5808();
        }
        char[] cArr2 = this.f6615;
        int i5 = this.O;
        this.O = i5 + 1;
        cArr2[i5] = c;
    }

    @Override // i.gr0
    /* renamed from: ۦۙ۟ */
    public final void mo5692(String str) {
        char c;
        int m8073 = this.f6285.m8073();
        if (this.f15573 != null) {
            m9883(m8073, str);
            return;
        }
        if (m8073 == 1) {
            c = ',';
        } else {
            if (m8073 != 2) {
                if (m8073 != 3) {
                    if (m8073 == 5) {
                        m9882(str);
                        throw null;
                    }
                    return;
                } else {
                    nd2 nd2Var = this.f16094;
                    if (nd2Var != null) {
                        mo5814(nd2Var.f10210);
                        return;
                    }
                    return;
                }
            }
            c = ':';
        }
        if (this.O >= this.f6613) {
            m5808();
        }
        char[] cArr = this.f6615;
        int i2 = this.O;
        this.O = i2 + 1;
        cArr[i2] = c;
    }

    @Override // i.w51
    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final void mo5812(char[] cArr, int i2) {
        gr0.m5691(cArr, i2);
        if (i2 >= 32) {
            m5808();
            this.f6611.write(cArr, 0, i2);
        } else {
            if (i2 > this.f6613 - this.O) {
                m5808();
            }
            System.arraycopy(cArr, 0, this.f6615, this.O, i2);
            this.O += i2;
        }
    }

    @Override // i.w51
    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final void mo5813(nd2 nd2Var) {
        char[] cArr = this.f6615;
        int i2 = this.O;
        String str = nd2Var.f10210;
        int length = str.length();
        if (i2 + length > cArr.length) {
            length = -1;
        } else {
            str.getChars(0, length, cArr, i2);
        }
        if (length < 0) {
            mo5814(nd2Var.f10210);
        } else {
            this.O += length;
        }
    }

    @Override // i.w51
    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public final void mo5814(String str) {
        int length = str.length();
        int i2 = this.O;
        int i3 = this.f6613;
        int i4 = i3 - i2;
        if (i4 == 0) {
            m5808();
            i2 = this.O;
            i4 = i3 - i2;
        }
        char[] cArr = this.f6615;
        if (i4 >= length) {
            str.getChars(0, length, cArr, i2);
            this.O += length;
            return;
        }
        int i5 = i3 - i2;
        str.getChars(0, i5, cArr, i2);
        this.O += i5;
        m5808();
        int length2 = str.length() - i5;
        while (true) {
            char[] cArr2 = this.f6615;
            if (length2 <= i3) {
                str.getChars(i5, i5 + length2, cArr2, 0);
                this.f6612 = 0;
                this.O = length2;
                return;
            } else {
                int i6 = i5 + i3;
                str.getChars(i5, i6, cArr2, 0);
                this.f6612 = 0;
                this.O = i3;
                m5808();
                length2 -= i3;
                i5 = i6;
            }
        }
    }

    @Override // i.w51
    /* renamed from: ۦۙۧ, reason: contains not printable characters */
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
        if (this.O >= this.f6613) {
            m5808();
        }
        char[] cArr = this.f6615;
        int i2 = this.O;
        this.O = i2 + 1;
        cArr[i2] = '[';
    }

    @Override // i.w51
    /* renamed from: ۦۙۨ, reason: contains not printable characters */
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
            if (this.O >= this.f6613) {
                m5808();
            }
            char[] cArr = this.f6615;
            int i2 = this.O;
            this.O = i2 + 1;
            cArr[i2] = '{';
        }
    }

    @Override // i.w51
    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final void mo5817(char c) {
        if (this.O >= this.f6613) {
            m5808();
        }
        char[] cArr = this.f6615;
        int i2 = this.O;
        this.O = i2 + 1;
        cArr[i2] = c;
    }

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public final void m5818() {
        if (this.O + 4 >= this.f6613) {
            m5808();
        }
        int i2 = this.O;
        char[] cArr = this.f6615;
        cArr[i2] = 'n';
        cArr[i2 + 1] = 'u';
        cArr[i2 + 2] = 'l';
        cArr[i2 + 3] = 'l';
        this.O = i2 + 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c A[EDGE_INSN: B:17:0x004c->B:18:0x004c BREAK  A[LOOP:2: B:11:0x0039->B:31:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[LOOP:2: B:11:0x0039->B:31:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3 A[SYNTHETIC] */
    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5819(String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        char[] cArr;
        char c;
        char[] cArr2;
        char c2;
        int length = str.length();
        Writer writer = this.f6611;
        int i6 = this.f6613;
        int i7 = 0;
        if (length <= i6) {
            if (this.O + length > i6) {
                m5808();
            }
            str.getChars(0, length, this.f6615, this.O);
            int i8 = this.f16092;
            int i9 = this.O;
            int[] iArr = this.f16091;
            int i10 = i9 + length;
            int length2 = iArr.length;
            if (i8 == 0) {
                while (this.O < i10) {
                    do {
                        char[] cArr3 = this.f6615;
                        int i11 = this.O;
                        char c3 = cArr3[i11];
                        if (c3 >= length2 || iArr[c3] == 0) {
                            i2 = i11 + 1;
                            this.O = i2;
                        } else {
                            int i12 = this.f6612;
                            int i13 = i11 - i12;
                            if (i13 > 0) {
                                writer.write(cArr3, i12, i13);
                            }
                            char[] cArr4 = this.f6615;
                            int i14 = this.O;
                            this.O = i14 + 1;
                            char c4 = cArr4[i14];
                            m5820(c4, iArr[c4]);
                        }
                    } while (i2 < i10);
                    return;
                }
                return;
            }
            int min = Math.min(length2, i8 + 1);
            while (this.O < i10) {
                do {
                    char[] cArr5 = this.f6615;
                    int i15 = this.O;
                    char c5 = cArr5[i15];
                    if (c5 < min) {
                        i3 = iArr[c5];
                        if (i3 != 0) {
                            int i16 = this.f6612;
                            i4 = i15 - i16;
                            if (i4 <= 0) {
                                writer.write(cArr5, i16, i4);
                            }
                            this.O++;
                            m5820(c5, i3);
                        }
                        i5 = i15 + 1;
                        this.O = i5;
                    } else {
                        if (c5 > i8) {
                            i3 = -1;
                            int i162 = this.f6612;
                            i4 = i15 - i162;
                            if (i4 <= 0) {
                            }
                            this.O++;
                            m5820(c5, i3);
                        }
                        i5 = i15 + 1;
                        this.O = i5;
                    }
                } while (i5 < i10);
                return;
            }
            return;
        }
        m5808();
        int length3 = str.length();
        int i17 = 0;
        while (true) {
            int i18 = i17 + i6 > length3 ? length3 - i17 : i6;
            int i19 = i17 + i18;
            str.getChars(i17, i19, this.f6615, i7);
            int i20 = this.f16092;
            int[] iArr2 = this.f16091;
            if (i20 != 0) {
                int min2 = Math.min(iArr2.length, i20 + 1);
                int i21 = i7;
                int i22 = i21;
                int i23 = i22;
                while (i21 < i18) {
                    while (true) {
                        cArr2 = this.f6615;
                        c2 = cArr2[i21];
                        if (c2 < min2) {
                            i22 = iArr2[c2];
                            if (i22 != 0) {
                                break;
                            }
                            i21++;
                            if (i21 < i18) {
                                break;
                            }
                        } else {
                            if (c2 > i20) {
                                i22 = -1;
                                break;
                            }
                            i21++;
                            if (i21 < i18) {
                            }
                        }
                    }
                    int i24 = i21 - i23;
                    if (i24 > 0) {
                        writer.write(cArr2, i23, i24);
                        if (i21 >= i18) {
                            break;
                        }
                    }
                    int i25 = i21 + 1;
                    int i26 = i22;
                    i23 = m5809(this.f6615, i25, i18, c2, i26);
                    i21 = i25;
                    i22 = i26;
                }
            } else {
                int length4 = iArr2.length;
                int i27 = 0;
                int i28 = 0;
                while (i27 < i18) {
                    do {
                        cArr = this.f6615;
                        c = cArr[i27];
                        if (c < length4 && iArr2[c] != 0) {
                            break;
                        } else {
                            i27++;
                        }
                    } while (i27 < i18);
                    int i29 = i27 - i28;
                    if (i29 > 0) {
                        writer.write(cArr, i28, i29);
                        if (i27 >= i18) {
                            break;
                        }
                    }
                    int i30 = i27 + 1;
                    i28 = m5809(this.f6615, i30, i18, c, iArr2[c]);
                    i27 = i30;
                }
            }
            if (i19 >= length3) {
                return;
            }
            i17 = i19;
            i7 = 0;
        }
    }

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public final void m5820(char c, int i2) {
        int i3;
        Writer writer = this.f6611;
        if (i2 >= 0) {
            int i4 = this.O;
            if (i4 >= 2) {
                int i5 = i4 - 2;
                this.f6612 = i5;
                char[] cArr = this.f6615;
                cArr[i5] = '\\';
                cArr[i4 - 1] = (char) i2;
                return;
            }
            char[] cArr2 = this.f6610;
            if (cArr2 == null) {
                cArr2 = m5810();
            }
            this.f6612 = this.O;
            cArr2[1] = (char) i2;
            writer.write(cArr2, 0, 2);
            return;
        }
        if (i2 == -2) {
            throw null;
        }
        char[] cArr3 = this.f16093 ? f6609 : f6608;
        int i6 = this.O;
        if (i6 < 6) {
            char[] cArr4 = this.f6610;
            if (cArr4 == null) {
                cArr4 = m5810();
            }
            this.f6612 = this.O;
            if (c <= 255) {
                cArr4[6] = cArr3[c >> 4];
                cArr4[7] = cArr3[c & 15];
                writer.write(cArr4, 2, 6);
                return;
            } else {
                int i7 = c >> '\b';
                cArr4[10] = cArr3[(i7 & 255) >> 4];
                cArr4[11] = cArr3[i7 & 15];
                cArr4[12] = cArr3[(c & 255) >> 4];
                cArr4[13] = cArr3[c & 15];
                writer.write(cArr4, 8, 6);
                return;
            }
        }
        char[] cArr5 = this.f6615;
        int i8 = i6 - 6;
        this.f6612 = i8;
        cArr5[i8] = '\\';
        cArr5[i6 - 5] = 'u';
        if (c > 255) {
            int i9 = c >> '\b';
            cArr5[i6 - 4] = cArr3[(i9 & 255) >> 4];
            i3 = i6 - 3;
            cArr5[i3] = cArr3[i9 & 15];
            c = (char) (c & 255);
        } else {
            cArr5[i6 - 4] = '0';
            i3 = i6 - 3;
            cArr5[i3] = '0';
        }
        cArr5[i3 + 1] = cArr3[c >> 4];
        cArr5[i3 + 2] = cArr3[c & 15];
    }
}
