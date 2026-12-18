package i;

import acr.browser.lightning.view.Barcode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class z extends h0 {
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m10276(CharSequence charSequence, int i2, int i3) {
        while (i2 < i3 && charSequence.charAt(i2) <= ' ') {
            i2++;
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public long m10277(int i2, CharSequence charSequence) {
        long j;
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        long j2;
        boolean z2;
        int i8;
        z zVar;
        int i9;
        boolean z3;
        int i10;
        int i11;
        int min;
        char c;
        int i12;
        int i13;
        int i14;
        boolean z4;
        int i15;
        boolean z5;
        int i16;
        int i17;
        if (i2 < 0 || i2 > charSequence.length() || i2 > 2147483643) {
            jk.m6316("offset < 0 or length > str.length");
            return 0L;
        }
        int m10276 = m10276(charSequence, 0, i2);
        if (m10276 == i2) {
            throw new NumberFormatException("illegal syntax");
        }
        char charAt = charSequence.charAt(m10276);
        boolean z6 = charAt == '-';
        if ((z6 || charAt == '+') && (charAt = h0.m5707(charSequence, (m10276 = m10276 + 1), i2)) == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        if (charAt >= 'I') {
            if (charSequence.charAt(m10276) == 'N') {
                int i18 = m10276 + 2;
                if (i18 < i2 && charSequence.charAt(m10276 + 1) == 'a' && charSequence.charAt(i18) == 'N' && m10276(charSequence, m10276 + 3, i2) == i2) {
                    return mo7156();
                }
            } else {
                int i19 = m10276 + 7;
                if (i19 < i2 && charSequence.charAt(m10276) == 'I' && charSequence.charAt(m10276 + 1) == 'n' && charSequence.charAt(m10276 + 2) == 'f' && charSequence.charAt(m10276 + 3) == 'i' && charSequence.charAt(m10276 + 4) == 'n' && charSequence.charAt(m10276 + 5) == 'i' && charSequence.charAt(m10276 + 6) == 't' && charSequence.charAt(i19) == 'y' && m10276(charSequence, m10276 + 8, i2) == i2) {
                    return z6 ? mo7153() : mo7152();
                }
            }
            throw new NumberFormatException("illegal syntax");
        }
        boolean z7 = charAt == '0';
        long j3 = 0;
        if (z7) {
            int i20 = m10276 + 1;
            char m5707 = h0.m5707(charSequence, i20, i2);
            if (m5707 == 'x' || m5707 == 'X') {
                int i21 = m10276 + 2;
                int i22 = i21;
                long j4 = 0;
                int i23 = -1;
                int i24 = 0;
                char c2 = 0;
                while (true) {
                    if (i22 >= i2) {
                        i10 = i22;
                        i11 = 16;
                        break;
                    }
                    c2 = charSequence.charAt(i22);
                    i11 = 16;
                    int m5706 = h0.m5706(c2);
                    if (m5706 < 0) {
                        i10 = i22;
                        if (m5706 != -4) {
                            break;
                        }
                        i24 |= (~i23) >>> 31;
                        int i25 = i10;
                        while (true) {
                            if (i25 >= i2 - 8) {
                                i16 = i21;
                                break;
                            }
                            i16 = i21;
                            int i26 = i25 + 8;
                            long m5605 = (gi.m5605((((charSequence.charAt(i25 + 2) << 32) | (charSequence.charAt(i25 + 1) << 48)) | (charSequence.charAt(i25 + 3) << 16)) | charSequence.charAt(i25 + 4)) << 16) | gi.m5605((charSequence.charAt(i25 + 5) << 48) | (charSequence.charAt(i25 + 6) << 32) | (charSequence.charAt(i25 + 7) << 16) | charSequence.charAt(i26));
                            if (m5605 < 0) {
                                break;
                            }
                            j4 = (j4 << 32) + m5605;
                            i25 = i26;
                            i21 = i16;
                        }
                        i17 = i25;
                        i23 = i10;
                    } else {
                        j4 = (j4 << 4) | m5706;
                        i16 = i21;
                        i17 = i22;
                    }
                    i22 = i17 + 1;
                    i21 = i16;
                }
                int i27 = i21;
                int i28 = i10 - i27;
                if (i23 < 0) {
                    i23 = i10;
                    min = 0;
                } else {
                    i28--;
                    min = Math.min((i23 - i10) + 1, Barcode.UPC_E) << 2;
                }
                boolean z8 = (c2 | ' ') == 112;
                if (z8) {
                    i12 = i10 + 1;
                    c = h0.m5707(charSequence, i12, i2);
                    boolean z9 = c == '-';
                    if (z9 || c == '+') {
                        i12 = i10 + 2;
                        c = h0.m5707(charSequence, i12, i2);
                    }
                    int i29 = i24 | (!gi.m5596(c) ? 1 : 0);
                    i13 = 0;
                    do {
                        if (i13 < 1024) {
                            i13 = ((i13 * 10) + c) - 48;
                        }
                        i12++;
                        c = h0.m5707(charSequence, i12, i2);
                    } while (gi.m5596(c));
                    if (z9) {
                        i13 = -i13;
                    }
                    min += i13;
                    i24 = i29;
                } else {
                    c = c2;
                    i12 = i10;
                    i13 = 0;
                }
                if ((c == 'd') | (c == 'D') | (c == 'f') | (c == 'F')) {
                    i12++;
                }
                int m102762 = m10276(charSequence, i12, i2);
                if (i24 != 0 || m102762 < i2 || i28 == 0 || !z8) {
                    throw new NumberFormatException("illegal syntax");
                }
                if (i28 > i11) {
                    int i30 = i10;
                    m102762 = i27;
                    int i31 = 0;
                    while (true) {
                        if (m102762 >= i30) {
                            z5 = false;
                            break;
                        }
                        int m57062 = h0.m5706(charSequence.charAt(m102762));
                        if (m57062 < 0) {
                            i31++;
                        } else {
                            if (Long.compare(j3 ^ Long.MIN_VALUE, -8223372036854775808L) >= 0) {
                                z5 = true;
                                break;
                            }
                            j3 = (j3 << 4) | m57062;
                        }
                        m102762++;
                    }
                    i14 = i23;
                    z4 = z5;
                    j4 = j3;
                    i15 = i31;
                } else {
                    i14 = i23;
                    z4 = false;
                    i15 = 0;
                }
                return mo7154(charSequence, i2, z6, j4, min, z4, (((i14 - m102762) + i15) << 2) + i13);
            }
            m10276 = i20;
        }
        int i32 = m10276;
        long j5 = 0;
        int i33 = -1;
        int i34 = 0;
        char c3 = 0;
        while (true) {
            if (i32 >= i2) {
                j = 48;
                break;
            }
            c3 = charSequence.charAt(i32);
            if (!gi.m5596(c3)) {
                j = 48;
                if (c3 != '.') {
                    break;
                }
                i34 |= (~i33) >>> 31;
                i33 = i32;
            } else {
                j5 = ((j5 * 10) + c3) - 48;
            }
            i32++;
        }
        if (i33 < 0) {
            i5 = i32 - m10276;
            i4 = i32;
            i3 = 0;
        } else {
            i3 = (i33 - i32) + 1;
            i4 = i33;
            i5 = (i32 - m10276) - 1;
        }
        if ((c3 | ' ') == 101) {
            i6 = i32 + 1;
            c3 = h0.m5707(charSequence, i6, i2);
            boolean z10 = c3 == '-';
            z = z6;
            if (z10 || c3 == '+') {
                i6 = i32 + 2;
                c3 = h0.m5707(charSequence, i6, i2);
            }
            int i35 = (!gi.m5596(c3) ? 1 : 0) | i34;
            int i36 = 0;
            do {
                if (i36 < 1024) {
                    i36 = ((i36 * 10) + c3) - 48;
                }
                i6++;
                c3 = h0.m5707(charSequence, i6, i2);
            } while (gi.m5596(c3));
            if (z10) {
                i36 = -i36;
            }
            i3 += i36;
            i7 = i36;
            i34 = i35;
        } else {
            z = z6;
            i6 = i32;
            i7 = 0;
        }
        int i37 = i7;
        if ((c3 == 'D') | (c3 == 'd') | (c3 == 'f') | (c3 == 'F')) {
            i6++;
        }
        int m102763 = m10276(charSequence, i6, i2);
        if (i34 != 0 || m102763 < i2 || (!z7 && i5 == 0)) {
            throw new NumberFormatException("illegal syntax");
        }
        if (i5 > 19) {
            long j6 = 0;
            int i38 = 0;
            while (true) {
                if (m10276 >= i32) {
                    z3 = false;
                    break;
                }
                char charAt2 = charSequence.charAt(m10276);
                if (charAt2 != '.') {
                    if (Long.compare(j6 ^ Long.MIN_VALUE, -8223372036854775808L) >= 0) {
                        z3 = true;
                        break;
                    }
                    j6 = ((j6 * 10) + charAt2) - j;
                } else {
                    i38++;
                }
                m10276++;
            }
            z2 = z3;
            i8 = (i4 - m10276) + i38 + i37;
            j2 = j6;
            i9 = i3;
            zVar = this;
        } else {
            j2 = j5;
            z2 = false;
            i8 = 0;
            zVar = this;
            i9 = i3;
        }
        return zVar.mo7155(charSequence, i2, z, j2, i9, z2, i8);
    }

    /* renamed from: ۦۖۡ */
    public abstract long mo7152();

    /* renamed from: ۦۖۢ */
    public abstract long mo7153();

    /* renamed from: ۦۖۤ */
    public abstract long mo7154(CharSequence charSequence, int i2, boolean z, long j, int i3, boolean z2, int i4);

    /* renamed from: ۦۖۧ */
    public abstract long mo7155(CharSequence charSequence, int i2, boolean z, long j, int i3, boolean z2, int i4);

    /* renamed from: ۦۖ۬ */
    public abstract long mo7156();
}
