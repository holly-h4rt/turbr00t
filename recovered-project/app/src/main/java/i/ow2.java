package i;

import i.ab2;
import java.io.InputStream;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ow2 extends cu1 {

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public int f10915;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public int f10916;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public boolean f10917;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public int f10918;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public int[] f10919;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public final sl f10920;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public final boolean f10921;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public InputStream f10922;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public byte[] f10923;

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static final int f10912 = e61.ALLOW_TRAILING_COMMA.f4895;

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static final int f10911 = e61.ALLOW_NUMERIC_LEADING_ZEROS.f4895;

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static final int f10913 = e61.ALLOW_NON_NUMERIC_NUMBERS.f4895;

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static final int f10914 = e61.ALLOW_MISSING_VALUES.f4895;

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public static final int f10905 = e61.ALLOW_SINGLE_QUOTES.f4895;

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public static final int f10906 = e61.ALLOW_UNQUOTED_FIELD_NAMES.f4895;

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public static final int f10909 = e61.ALLOW_COMMENTS.f4895;

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public static final int f10910 = e61.ALLOW_YAML_COMMENTS.f4895;

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public static final int[] f10907 = tp.f14213;

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public static final int[] f10908 = tp.f14212;

    public ow2(g01 g01Var, int i2, InputStream inputStream, sl slVar, byte[] bArr, int i3, int i4, int i5, boolean z) {
        super(g01Var, i2);
        this.f10919 = new int[16];
        this.f10922 = inputStream;
        this.f10920 = slVar;
        this.f10923 = bArr;
        this.f3862 = i3;
        this.f3863 = i4;
        this.f3885 = i3 - i5;
        this.f3864 = (-i3) + i5;
        this.f10921 = z;
    }

    /* renamed from: ۦۜ۬, reason: contains not printable characters */
    public static final int m7774(int i2, int i3) {
        return i3 != 4 ? i2 | ((-1) << (i3 << 3)) : i2;
    }

    /* renamed from: ۥۡۤۗ, reason: contains not printable characters */
    public final int m7775() {
        int i2;
        while (true) {
            if (this.f3862 >= this.f3863 && !m7783()) {
                m4085();
                return -1;
            }
            byte[] bArr = this.f10923;
            int i3 = this.f3862;
            int i4 = i3 + 1;
            this.f3862 = i4;
            i2 = bArr[i3] & 255;
            if (i2 > 32) {
                if (i2 == 47) {
                    m7820();
                } else {
                    if (i2 != 35 || (this.f5415 & f10910) == 0) {
                        break;
                    }
                    m7794();
                }
            } else if (i2 == 32) {
                continue;
            } else if (i2 == 10) {
                this.f3884++;
                this.f3885 = i4;
            } else if (i2 == 13) {
                m7791();
            } else if (i2 != 9) {
                m4106(i2);
                throw null;
            }
        }
        return i2;
    }

    /* renamed from: ۥۡۧۗ, reason: contains not printable characters */
    public final String m7776(int[] iArr, int i2, int i3, int i4) {
        int length = iArr.length;
        if (i2 >= length) {
            iArr = cu1.m4076(length, iArr);
            this.f10919 = iArr;
        }
        int i5 = i2 + 1;
        iArr[i2] = m7774(i3, i4);
        String m9166 = this.f10920.m9166(i5, iArr);
        return m9166 == null ? m7815(i5, i4, iArr) : m9166;
    }

    @Override // i.f61
    /* renamed from: ۦۖۛ */
    public final z51 mo5311() {
        return new z51(m4097(), this.f3864 + this.f3862, -1L, this.f3884, (this.f3862 - this.f3885) + 1);
    }

    @Override // i.f61
    /* renamed from: ۦۖۢ */
    public final byte[] mo5313(hg hgVar) {
        o61 o61Var = this.f3865;
        if (o61Var != o61.f10576 && (o61Var != o61.f10579 || this.f3874 == null)) {
            m4109("Current token (" + this.f3865 + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
            throw null;
        }
        if (this.f10917) {
            try {
                byte[] m7789 = m7789(hgVar);
                this.f3874 = m7789;
                this.f10917 = false;
                return m7789;
            } catch (IllegalArgumentException e) {
                StringBuilder sb = new StringBuilder("Failed to decode VALUE_STRING as base64 (");
                sb.append(hgVar);
                String message = e.getMessage();
                sb.append("): ");
                sb.append(message);
                throw new ri2(sb.toString(), this);
            }
        }
        byte[] bArr = this.f3874;
        if (bArr != null) {
            return bArr;
        }
        pl m4092 = m4092();
        try {
            hgVar.m5824(mo5314(), m4092);
            byte[] m8217 = m4092.m8217();
            this.f3874 = m8217;
            return m8217;
        } catch (IllegalArgumentException e2) {
            m4109(e2.getMessage());
            throw null;
        }
    }

    @Override // i.f61
    /* renamed from: ۦۗۖ */
    public final String mo5314() {
        o61 o61Var = this.f3865;
        o61 o61Var2 = o61.f10576;
        q12 q12Var = this.f3880;
        if (o61Var == o61Var2) {
            if (this.f10917) {
                this.f10917 = false;
                int i2 = this.f3862;
                if (i2 >= this.f3863) {
                    m7780();
                    i2 = this.f3862;
                }
                char[] m8294 = q12Var.m8294();
                int min = Math.min(this.f3863, m8294.length + i2);
                byte[] bArr = this.f10923;
                int i3 = 0;
                while (true) {
                    if (i2 >= min) {
                        break;
                    }
                    int i4 = bArr[i2] & 255;
                    if (f10907[i4] == 0) {
                        i2++;
                        m8294[i3] = (char) i4;
                        i3++;
                    } else if (i4 == 34) {
                        this.f3862 = i2 + 1;
                        q12Var.f11941 = i3;
                        if (q12Var.f11943 <= 0) {
                            q12Var.m8291(i3);
                            String str = i3 == 0 ? "" : new String(q12Var.f11944, 0, i3);
                            q12Var.f11942 = str;
                            return str;
                        }
                    }
                }
                this.f3862 = i2;
                m7779(m8294, i3);
            }
        } else {
            if (o61Var == null) {
                return null;
            }
            int i5 = o61Var.f10587;
            if (i5 == 5) {
                return this.f3882.f7041;
            }
            if (i5 != 6 && i5 != 7 && i5 != 8) {
                return o61Var.f10585;
            }
        }
        return q12Var.m8296();
    }

    @Override // i.f61
    /* renamed from: ۦۘۧ */
    public final int mo5315() {
        o61 o61Var = this.f3865;
        if (o61Var == null) {
            return 0;
        }
        int i2 = o61Var.f10587;
        if (i2 == 5) {
            return this.f3882.f7041.length();
        }
        if (i2 != 6) {
            if (i2 != 7 && i2 != 8) {
                return o61Var.f10586.length;
            }
        } else if (this.f10917) {
            this.f10917 = false;
            m7778();
        }
        return this.f3880.m8292();
    }

    @Override // i.f61
    /* renamed from: ۦۘ۬ */
    public final char[] mo5316() {
        o61 o61Var = this.f3865;
        if (o61Var == null) {
            return null;
        }
        int i2 = o61Var.f10587;
        if (i2 != 5) {
            if (i2 != 6) {
                if (i2 != 7 && i2 != 8) {
                    return o61Var.f10586;
                }
            } else if (this.f10917) {
                this.f10917 = false;
                m7778();
            }
            return this.f3880.m8297();
        }
        if (!this.f3881) {
            String str = this.f3882.f7041;
            int length = str.length();
            char[] cArr = this.O;
            if (cArr == null) {
                g01 g01Var = this.f3867;
                g01.m5463(g01Var.f5846);
                char[] m3797 = g01Var.f5847.m3797(3, length);
                g01Var.f5846 = m3797;
                this.O = m3797;
                cArr = m3797;
            } else if (cArr.length < length) {
                cArr = new char[length];
                this.O = cArr;
            }
            str.getChars(0, length, cArr, 0);
            this.f3881 = true;
        }
        return this.O;
    }

    @Override // i.cu1
    /* renamed from: ۦۙۡ */
    public final char mo4093() {
        if (this.f3862 < this.f3863 || m7783()) {
            byte[] bArr = this.f10923;
            int i2 = this.f3862;
            this.f3862 = i2 + 1;
            byte b = bArr[i2];
            if (b == 34 || b == 47 || b == 92) {
                return (char) b;
            }
            if (b == 98) {
                return '\b';
            }
            if (b == 102) {
                return '\f';
            }
            if (b == 110) {
                return '\n';
            }
            if (b == 114) {
                return '\r';
            }
            if (b == 116) {
                return '\t';
            }
            if (b != 117) {
                char m7784 = (char) m7784(b);
                m4086(m7784);
                return m7784;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < 4; i4++) {
                if (this.f3862 < this.f3863 || m7783()) {
                    byte[] bArr2 = this.f10923;
                    int i5 = this.f3862;
                    this.f3862 = i5 + 1;
                    int i6 = bArr2[i5] & 255;
                    int i7 = tp.f14211[i6];
                    if (i7 < 0) {
                        m4107(i6, "expected a hex-digit for character escape sequence");
                        throw null;
                    }
                    i3 = (i3 << 4) | i7;
                }
            }
            return (char) i3;
        }
        o61 o61Var = o61.O;
        m4111(" in character escape sequence");
        throw null;
    }

    @Override // i.f61
    /* renamed from: ۦۙۥ */
    public final z51 mo5317() {
        if (this.f3865 != o61.f10578) {
            return new z51(m4097(), this.f3879 - 1, -1L, this.f3877, this.f3878);
        }
        return new z51(m4097(), (this.f10918 - 1) + this.f3864, -1L, this.f10915, this.f10916);
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x018b, code lost:
    
        if ((i.ow2.f10912 & r6) == 0) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x018d, code lost:
    
        if (r1 == 93) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x018f, code lost:
    
        if (r1 != 125) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0191, code lost:
    
        m7819();
        r2 = r22.f3882;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0196, code lost:
    
        if (r1 != 125) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x019c, code lost:
    
        if (r2.m6684() == false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01a8, code lost:
    
        m4103(']', me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMinor);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01ab, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01b0, code lost:
    
        if (r2.m6683() == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01bc, code lost:
    
        m4103('}', 93);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01bf, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0184, code lost:
    
        r1 = m7807();
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x068b, code lost:
    
        if (r4 != 35) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x06c3, code lost:
    
        r22.f3862 = r1 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x06a2, code lost:
    
        if (r3 != 35) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x06e0, code lost:
    
        r22.f3862 = r1 + 3;
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x06c1, code lost:
    
        if (r4 != 35) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x06de, code lost:
    
        if (r3 != 35) goto L408;
     */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x06fb  */
    @Override // i.f61
    /* renamed from: ۦۙۦ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o61 mo5318() {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        String m7810;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int m7796;
        o61 m7797;
        byte b;
        int i15 = this.f5415;
        o61 o61Var = null;
        if (this.f3865 == o61.f10578) {
            this.f3881 = false;
            o61 o61Var2 = this.f3883;
            this.f3883 = null;
            if (o61Var2 == o61.f10573) {
                m4102(this.f3877, this.f3878);
            } else if (o61Var2 == o61.f10581) {
                m4100(this.f3877, this.f3878);
            }
            this.f3865 = o61Var2;
            return o61Var2;
        }
        this.f3871 = 0;
        if (this.f10917) {
            this.f10917 = false;
            byte[] bArr = this.f10923;
            while (true) {
                int i16 = this.f3862;
                int i17 = this.f3863;
                if (i16 >= i17) {
                    m7780();
                    i16 = this.f3862;
                    i17 = this.f3863;
                }
                while (true) {
                    if (i16 >= i17) {
                        this.f3862 = i16;
                        break;
                    }
                    int i18 = i16 + 1;
                    int i19 = bArr[i16] & 255;
                    int i20 = f10907[i19];
                    if (i20 != 0) {
                        this.f3862 = i18;
                        if (i19 == 34) {
                            break;
                        }
                        if (i20 == 1) {
                            mo4093();
                        } else if (i20 == 2) {
                            m7795();
                        } else if (i20 == 3) {
                            m7808();
                        } else if (i20 == 4) {
                            m7809();
                        } else {
                            if (i19 >= 32) {
                                m7802(i19);
                                throw null;
                            }
                            m4098(i19, "string value");
                        }
                    } else {
                        i16 = i18;
                    }
                }
            }
        }
        if (this.f3862 < this.f3863 || m7783()) {
            byte[] bArr2 = this.f10923;
            int i21 = this.f3862;
            i2 = 2;
            int i22 = i21 + 1;
            this.f3862 = i22;
            i3 = bArr2[i21] & 255;
            if (i3 <= 32) {
                if (i3 != 32) {
                    if (i3 == 10) {
                        this.f3884++;
                        this.f3885 = i22;
                    } else if (i3 == 13) {
                        m7791();
                    } else if (i3 != 9) {
                        m4106(i3);
                        throw null;
                    }
                }
                while (true) {
                    int i23 = this.f3862;
                    if (i23 >= this.f3863) {
                        break;
                    }
                    byte[] bArr3 = this.f10923;
                    int i24 = i23 + 1;
                    this.f3862 = i24;
                    int i25 = bArr3[i23] & 255;
                    if (i25 > 32) {
                        if (i25 == 47 || i25 == 35) {
                            this.f3862 = i23;
                        } else {
                            i3 = i25;
                        }
                    } else if (i25 != 32) {
                        if (i25 == 10) {
                            this.f3884++;
                            this.f3885 = i24;
                        } else if (i25 == 13) {
                            m7791();
                        } else if (i25 != 9) {
                            m4106(i25);
                            throw null;
                        }
                    }
                }
                i3 = m7775();
            } else if (i3 == 47 || i3 == 35) {
                this.f3862 = i21;
                i3 = m7775();
            }
        } else {
            m4085();
            i3 = -1;
            i2 = 2;
        }
        if (i3 < 0) {
            close();
        } else {
            this.f3874 = null;
            if (i3 == 93) {
                m7819();
                if (!this.f3882.m6683()) {
                    m4103('}', 93);
                    throw null;
                }
            } else {
                if (i3 == 125) {
                    m7819();
                    if (!this.f3882.m6684()) {
                        m4103(']', R.styleable.AppCompatTheme_windowMinWidthMinor);
                        throw null;
                    }
                } else {
                    i61 i61Var = this.f3882;
                    int i26 = i61Var.f8819 + 1;
                    i61Var.f8819 = i26;
                    if (i61Var.f8820 != 0 && i26 > 0) {
                        if (i3 != 44) {
                            m4107(i3, "was expecting comma to separate " + this.f3882.m6681() + " entries");
                            throw null;
                        }
                        while (true) {
                            int i27 = this.f3862;
                            if (i27 >= this.f3863) {
                                break;
                            }
                            byte[] bArr4 = this.f10923;
                            int i28 = i27 + 1;
                            this.f3862 = i28;
                            int i29 = bArr4[i27] & 255;
                            if (i29 > 32) {
                                if (i29 == 47 || i29 == 35) {
                                    this.f3862 = i27;
                                } else {
                                    i3 = i29;
                                }
                            } else if (i29 != 32) {
                                if (i29 == 10) {
                                    this.f3884++;
                                    this.f3885 = i28;
                                } else if (i29 == 13) {
                                    m7791();
                                } else if (i29 != 9) {
                                    m4106(i29);
                                    throw null;
                                }
                            }
                        }
                    }
                    if (this.f3882.m6684()) {
                        this.f10915 = this.f3884;
                        int i30 = this.f3862;
                        this.f10918 = i30;
                        this.f10916 = i30 - this.f3885;
                        int[] iArr2 = f10908;
                        if (i3 != 34) {
                            sl slVar = this.f10920;
                            if (i3 != 39 || (i15 & f10905) == 0) {
                                z = false;
                                if ((f10906 & i15) == 0) {
                                    m4107((char) m7784(i3), "was expecting double-quote to start field name");
                                    throw null;
                                }
                                int[] iArr3 = tp.f14218;
                                if (iArr3[i3] != 0) {
                                    m4107(i3, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
                                    throw null;
                                }
                                int[] iArr4 = this.f10919;
                                int i31 = 0;
                                int i32 = 0;
                                int i33 = 0;
                                int i34 = 4;
                                while (true) {
                                    if (i31 >= i34) {
                                        int length = iArr4.length;
                                        if (i32 >= length) {
                                            iArr4 = cu1.m4076(length, iArr4);
                                            this.f10919 = iArr4;
                                        }
                                        iArr4[i32] = i33;
                                        i32++;
                                        i31 = 1;
                                    } else {
                                        i31++;
                                        i3 |= i33 << 8;
                                    }
                                    i33 = i3;
                                    if (this.f3862 >= this.f3863 && !m7783()) {
                                        break;
                                    }
                                    byte[] bArr5 = this.f10923;
                                    int i35 = this.f3862;
                                    i3 = bArr5[i35] & 255;
                                    if (iArr3[i3] != 0) {
                                        if (i31 > 0) {
                                            int length2 = iArr4.length;
                                            if (i32 >= length2) {
                                                int[] m4076 = cu1.m4076(length2, iArr4);
                                                this.f10919 = m4076;
                                                iArr4 = m4076;
                                            }
                                            iArr4[i32] = i33;
                                            i32++;
                                        }
                                        m7810 = slVar.m9166(i32, iArr4);
                                        if (m7810 == null) {
                                            m7810 = m7815(i32, i31, iArr4);
                                        }
                                    } else {
                                        this.f3862 = i35 + 1;
                                        i34 = 4;
                                    }
                                }
                                o61 o61Var3 = o61.O;
                                m4111(" in field name");
                                throw null;
                            }
                            if (i30 >= this.f3863 && !m7783()) {
                                o61 o61Var4 = o61.O;
                                m4111(": was expecting closing ''' for field name");
                                throw null;
                            }
                            byte[] bArr6 = this.f10923;
                            int i36 = this.f3862;
                            z = false;
                            this.f3862 = i36 + 1;
                            int i37 = bArr6[i36] & 255;
                            if (i37 != 39) {
                                int[] iArr5 = this.f10919;
                                int i38 = 0;
                                int i39 = 0;
                                int i40 = 0;
                                for (int i41 = 39; i37 != i41; i41 = 39) {
                                    if (iArr2[i37] != 0 && i37 != 34) {
                                        if (i37 != 92) {
                                            m4098(i37, "name");
                                        } else {
                                            i37 = mo4093();
                                        }
                                        if (i37 > 127) {
                                            if (i38 >= 4) {
                                                int length3 = iArr5.length;
                                                if (i40 >= length3) {
                                                    iArr5 = cu1.m4076(length3, iArr5);
                                                    this.f10919 = iArr5;
                                                }
                                                iArr5[i40] = i39;
                                                i40++;
                                                i38 = 0;
                                                i39 = 0;
                                            }
                                            int i42 = i39 << 8;
                                            if (i37 < 2048) {
                                                i39 = i42 | (i37 >> 6) | 192;
                                                i38++;
                                            } else {
                                                int i43 = i42 | (i37 >> 12) | 224;
                                                int i44 = i38 + 1;
                                                if (i44 >= 4) {
                                                    int length4 = iArr5.length;
                                                    if (i40 >= length4) {
                                                        iArr5 = cu1.m4076(length4, iArr5);
                                                        this.f10919 = iArr5;
                                                    }
                                                    iArr5[i40] = i43;
                                                    i40++;
                                                    i44 = 0;
                                                    i43 = 0;
                                                }
                                                i39 = (i43 << 8) | ((i37 >> 6) & 63) | 128;
                                                i38 = i44 + 1;
                                            }
                                            i37 = (i37 & 63) | 128;
                                        }
                                    }
                                    if (i38 < 4) {
                                        i38++;
                                        i37 |= i39 << 8;
                                    } else {
                                        int length5 = iArr5.length;
                                        if (i40 >= length5) {
                                            iArr5 = cu1.m4076(length5, iArr5);
                                            this.f10919 = iArr5;
                                        }
                                        iArr5[i40] = i39;
                                        i40++;
                                        i38 = 1;
                                    }
                                    i39 = i37;
                                    if (this.f3862 >= this.f3863 && !m7783()) {
                                        o61 o61Var32 = o61.O;
                                        m4111(" in field name");
                                        throw null;
                                    }
                                    byte[] bArr7 = this.f10923;
                                    int i45 = this.f3862;
                                    this.f3862 = i45 + 1;
                                    i37 = bArr7[i45] & 255;
                                }
                                if (i38 > 0) {
                                    int length6 = iArr5.length;
                                    if (i40 >= length6) {
                                        int[] m40762 = cu1.m4076(length6, iArr5);
                                        this.f10919 = m40762;
                                        iArr5 = m40762;
                                    }
                                    iArr5[i40] = m7774(i39, i38);
                                    i40++;
                                }
                                m7810 = slVar.m9166(i40, iArr5);
                                if (m7810 == null) {
                                    m7810 = m7815(i40, i38, iArr5);
                                }
                                z2 = z;
                            }
                            m7810 = "";
                            z2 = z;
                            this.f3882.m6022(m7810);
                            this.f3865 = o61.f10578;
                            i14 = this.f3862;
                            if (i14 + 4 < this.f3863) {
                                byte[] bArr8 = this.f10923;
                                byte b2 = bArr8[i14];
                                if (b2 == 58) {
                                    int i46 = i14 + 1;
                                    this.f3862 = i46;
                                    m7796 = bArr8[i46];
                                    if (m7796 > 32) {
                                        if (m7796 != 47) {
                                        }
                                    } else if (m7796 == 32 || m7796 == 9) {
                                        int i47 = i14 + 2;
                                        this.f3862 = i47;
                                        b = bArr8[i47];
                                        if (b > 32) {
                                            if (b != 47) {
                                            }
                                        }
                                    }
                                    m7796 = m7796(true);
                                } else {
                                    if (b2 == 32 || b2 == 9) {
                                        i14++;
                                        this.f3862 = i14;
                                        b2 = bArr8[i14];
                                    }
                                    if (b2 == 58) {
                                        int i48 = i14 + 1;
                                        this.f3862 = i48;
                                        m7796 = bArr8[i48];
                                        if (m7796 > 32) {
                                            if (m7796 != 47) {
                                            }
                                        } else if (m7796 == 32 || m7796 == 9) {
                                            int i49 = i14 + 2;
                                            this.f3862 = i49;
                                            b = bArr8[i49];
                                            if (b > 32) {
                                                if (b != 47) {
                                                }
                                            }
                                        }
                                        m7796 = m7796(true);
                                    }
                                }
                                m7819();
                                if (m7796 == 34) {
                                    this.f10917 = true;
                                    m7797 = o61.f10576;
                                } else if (m7796 == 43) {
                                    if (j61.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.f7617.m5080(i15)) {
                                        m7797 = m7797(z2);
                                    }
                                    m7797 = m7782(m7796);
                                } else if (m7796 == 91) {
                                    m7797 = o61.f10573;
                                } else if (m7796 == 102) {
                                    m7781();
                                    m7797 = o61.f10572;
                                } else if (m7796 == 110) {
                                    m7821();
                                    m7797 = o61.f10569;
                                } else if (m7796 == 116) {
                                    m7804();
                                    m7797 = o61.f10571;
                                } else if (m7796 == 123) {
                                    m7797 = o61.f10581;
                                } else if (m7796 == 45) {
                                    m7797 = m7797(true);
                                } else if (m7796 != 46) {
                                    switch (m7796) {
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                            m7797 = m7801(m7796);
                                            break;
                                        default:
                                            m7797 = m7782(m7796);
                                            break;
                                    }
                                } else {
                                    m7797 = m7798(z2);
                                }
                                this.f3883 = m7797;
                                return this.f3865;
                            }
                            m7796 = m7796(z2);
                            m7819();
                            if (m7796 == 34) {
                            }
                            this.f3883 = m7797;
                            return this.f3865;
                        }
                        z = false;
                        int i50 = i30 + 13;
                        int i51 = this.f3863;
                        if (i50 > i51) {
                            if (i30 >= i51 && !m7783()) {
                                o61 o61Var5 = o61.O;
                                m4111(": was expecting closing '\"' for name");
                                throw null;
                            }
                            byte[] bArr9 = this.f10923;
                            int i52 = this.f3862;
                            this.f3862 = i52 + 1;
                            int i53 = bArr9[i52] & 255;
                            if (i53 != 34) {
                                m7810 = m7810(0, 0, i53, 0, this.f10919);
                                z2 = z;
                                this.f3882.m6022(m7810);
                                this.f3865 = o61.f10578;
                                i14 = this.f3862;
                                if (i14 + 4 < this.f3863) {
                                }
                                m7796 = m7796(z2);
                                m7819();
                                if (m7796 == 34) {
                                }
                                this.f3883 = m7797;
                                return this.f3865;
                            }
                            m7810 = "";
                            z2 = z;
                            this.f3882.m6022(m7810);
                            this.f3865 = o61.f10578;
                            i14 = this.f3862;
                            if (i14 + 4 < this.f3863) {
                            }
                            m7796 = m7796(z2);
                            m7819();
                            if (m7796 == 34) {
                            }
                            this.f3883 = m7797;
                            return this.f3865;
                        }
                        byte[] bArr10 = this.f10923;
                        int i54 = i30 + 1;
                        this.f3862 = i54;
                        int i55 = bArr10[i30] & 255;
                        if (iArr2[i55] != 0) {
                            if (i55 != 34) {
                                z2 = false;
                                m7810 = m7810(0, 0, i55, 0, this.f10919);
                                this.f3882.m6022(m7810);
                                this.f3865 = o61.f10578;
                                i14 = this.f3862;
                                if (i14 + 4 < this.f3863) {
                                }
                                m7796 = m7796(z2);
                                m7819();
                                if (m7796 == 34) {
                                }
                                this.f3883 = m7797;
                                return this.f3865;
                            }
                            m7810 = "";
                            z2 = z;
                            this.f3882.m6022(m7810);
                            this.f3865 = o61.f10578;
                            i14 = this.f3862;
                            if (i14 + 4 < this.f3863) {
                            }
                            m7796 = m7796(z2);
                            m7819();
                            if (m7796 == 34) {
                            }
                            this.f3883 = m7797;
                            return this.f3865;
                        }
                        int i56 = i30 + 2;
                        this.f3862 = i56;
                        int i57 = bArr10[i54] & 255;
                        if (iArr2[i57] == 0) {
                            int i58 = i57 | (i55 << 8);
                            int i59 = i30 + 3;
                            this.f3862 = i59;
                            int i60 = bArr10[i56] & 255;
                            if (iArr2[i60] == 0) {
                                i58 = (i58 << 8) | i60;
                                int i61 = i30 + 4;
                                this.f3862 = i61;
                                int i62 = bArr10[i59] & 255;
                                if (iArr2[i62] == 0) {
                                    i58 = (i58 << 8) | i62;
                                    int i63 = i30 + 5;
                                    this.f3862 = i63;
                                    int i64 = bArr10[i61] & 255;
                                    if (iArr2[i64] == 0) {
                                        int i65 = i30 + 6;
                                        this.f3862 = i65;
                                        int i66 = bArr10[i63] & 255;
                                        if (iArr2[i66] == 0) {
                                            int i67 = (i64 << 8) | i66;
                                            int i68 = i30 + 7;
                                            this.f3862 = i68;
                                            int i69 = bArr10[i65] & 255;
                                            if (iArr2[i69] == 0) {
                                                i67 = (i67 << 8) | i69;
                                                int i70 = i30 + 8;
                                                this.f3862 = i70;
                                                int i71 = bArr10[i68] & 255;
                                                if (iArr2[i71] == 0) {
                                                    i67 = (i67 << 8) | i71;
                                                    int i72 = i30 + 9;
                                                    this.f3862 = i72;
                                                    int i73 = bArr10[i70] & 255;
                                                    if (iArr2[i73] == 0) {
                                                        int i74 = i30 + 10;
                                                        this.f3862 = i74;
                                                        int i75 = bArr10[i72] & 255;
                                                        if (iArr2[i75] == 0) {
                                                            int i76 = (i73 << 8) | i75;
                                                            int i77 = i30 + 11;
                                                            this.f3862 = i77;
                                                            int i78 = bArr10[i74] & 255;
                                                            if (iArr2[i78] == 0) {
                                                                i76 = (i76 << 8) | i78;
                                                                int i79 = i30 + 12;
                                                                this.f3862 = i79;
                                                                i78 = bArr10[i77] & 255;
                                                                if (iArr2[i78] == 0) {
                                                                    i76 = (i76 << 8) | i78;
                                                                    this.f3862 = i50;
                                                                    int i80 = bArr10[i79] & 255;
                                                                    if (iArr2[i80] == 0) {
                                                                        int[] iArr6 = this.f10919;
                                                                        iArr6[0] = i58;
                                                                        iArr6[1] = i67;
                                                                        iArr6[i2] = i76;
                                                                        int i81 = i80;
                                                                        int i82 = 3;
                                                                        while (true) {
                                                                            int i83 = this.f3862;
                                                                            int i84 = i83 + 4;
                                                                            if (i84 > this.f3863) {
                                                                                m7810 = m7810(i82, 0, i81, 0, this.f10919);
                                                                                break;
                                                                            }
                                                                            int i85 = i83 + 1;
                                                                            this.f3862 = i85;
                                                                            int i86 = bArr10[i83] & 255;
                                                                            if (iArr2[i86] != 0) {
                                                                                int[] iArr7 = this.f10919;
                                                                                m7810 = i86 == 34 ? m7776(iArr7, i82, i81, 1) : m7810(i82, i81, i86, 1, iArr7);
                                                                            } else {
                                                                                int i87 = (i81 << 8) | i86;
                                                                                int i88 = i83 + 2;
                                                                                this.f3862 = i88;
                                                                                int i89 = bArr10[i85] & 255;
                                                                                if (iArr2[i89] != 0) {
                                                                                    int[] iArr8 = this.f10919;
                                                                                    m7810 = i89 == 34 ? m7776(iArr8, i82, i87, i2) : m7810(i82, i87, i89, 2, iArr8);
                                                                                } else {
                                                                                    int i90 = (i87 << 8) | i89;
                                                                                    int i91 = i83 + 3;
                                                                                    this.f3862 = i91;
                                                                                    int i92 = bArr10[i88] & 255;
                                                                                    if (iArr2[i92] != 0) {
                                                                                        int[] iArr9 = this.f10919;
                                                                                        m7810 = i92 == 34 ? m7776(iArr9, i82, i90, 3) : m7810(i82, i90, i92, 3, iArr9);
                                                                                    } else {
                                                                                        int i93 = (i90 << 8) | i92;
                                                                                        this.f3862 = i84;
                                                                                        int i94 = bArr10[i91] & 255;
                                                                                        int i95 = iArr2[i94];
                                                                                        int[] iArr10 = this.f10919;
                                                                                        if (i95 != 0) {
                                                                                            m7810 = i94 == 34 ? m7776(iArr10, i82, i93, 4) : m7810(i82, i93, i94, 4, iArr10);
                                                                                        } else {
                                                                                            i81 = i94;
                                                                                            if (i82 >= iArr10.length) {
                                                                                                iArr = cu1.m4076(i82, iArr10);
                                                                                                this.f10919 = iArr;
                                                                                            } else {
                                                                                                iArr = iArr10;
                                                                                            }
                                                                                            iArr[i82] = i93;
                                                                                            i82++;
                                                                                            i2 = 2;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (i80 == 34) {
                                                                        m7810 = m7814(i58, i67, i76, 4);
                                                                    } else {
                                                                        i5 = i80;
                                                                        i6 = 4;
                                                                        i8 = i58;
                                                                        i9 = i6;
                                                                        i10 = i76;
                                                                        i11 = i5;
                                                                        i12 = i67;
                                                                        m7810 = m7811(i8, i12, i10, i11, i9);
                                                                    }
                                                                } else if (i78 == 34) {
                                                                    i7 = 3;
                                                                    m7810 = m7814(i58, i67, i76, i7);
                                                                } else {
                                                                    i6 = 3;
                                                                    i5 = i78;
                                                                    i8 = i58;
                                                                    i9 = i6;
                                                                    i10 = i76;
                                                                    i11 = i5;
                                                                    i12 = i67;
                                                                    m7810 = m7811(i8, i12, i10, i11, i9);
                                                                }
                                                            } else if (i78 == 34) {
                                                                i7 = i2;
                                                                m7810 = m7814(i58, i67, i76, i7);
                                                            } else {
                                                                i6 = i2;
                                                                i5 = i78;
                                                                i8 = i58;
                                                                i9 = i6;
                                                                i10 = i76;
                                                                i11 = i5;
                                                                i12 = i67;
                                                                m7810 = m7811(i8, i12, i10, i11, i9);
                                                            }
                                                        } else if (i75 == 34) {
                                                            m7810 = m7814(i58, i67, i73, 1);
                                                        } else {
                                                            i8 = i58;
                                                            i9 = 1;
                                                            i10 = i73;
                                                            i12 = i67;
                                                            i11 = i75;
                                                            m7810 = m7811(i8, i12, i10, i11, i9);
                                                        }
                                                    } else if (i73 == 34) {
                                                        i13 = 4;
                                                        m7810 = m7813(i58, i67, i13);
                                                    } else {
                                                        int[] iArr11 = this.f10919;
                                                        iArr11[0] = i58;
                                                        m7810 = m7810(1, i67, i73, 4, iArr11);
                                                    }
                                                } else if (i71 == 34) {
                                                    i13 = 3;
                                                    m7810 = m7813(i58, i67, i13);
                                                } else {
                                                    int[] iArr12 = this.f10919;
                                                    iArr12[0] = i58;
                                                    m7810 = m7810(1, i67, i71, 3, iArr12);
                                                }
                                            } else if (i69 == 34) {
                                                i13 = i2;
                                                m7810 = m7813(i58, i67, i13);
                                            } else {
                                                int[] iArr13 = this.f10919;
                                                iArr13[0] = i58;
                                                m7810 = m7810(1, i67, i69, 2, iArr13);
                                            }
                                        } else if (i66 == 34) {
                                            m7810 = m7813(i58, i64, 1);
                                        } else {
                                            int[] iArr14 = this.f10919;
                                            iArr14[0] = i58;
                                            m7810 = m7810(1, i64, i66, 1, iArr14);
                                        }
                                    } else {
                                        i4 = 4;
                                        if (i64 != 34) {
                                            m7810 = m7810(0, i58, i64, 4, this.f10919);
                                        }
                                        m7810 = m7816(i58, i4);
                                    }
                                } else {
                                    i4 = 3;
                                    if (i62 != 34) {
                                        m7810 = m7810(0, i58, i62, 3, this.f10919);
                                    }
                                    m7810 = m7816(i58, i4);
                                }
                            } else {
                                i4 = 2;
                                if (i60 != 34) {
                                    m7810 = m7810(0, i58, i60, 2, this.f10919);
                                }
                                m7810 = m7816(i58, i4);
                            }
                        } else {
                            m7810 = i57 == 34 ? m7816(i55, 1) : m7810(0, i55, i57, 1, this.f10919);
                        }
                        z2 = z;
                        this.f3882.m6022(m7810);
                        this.f3865 = o61.f10578;
                        i14 = this.f3862;
                        if (i14 + 4 < this.f3863) {
                        }
                        m7796 = m7796(z2);
                        m7819();
                        if (m7796 == 34) {
                        }
                        this.f3883 = m7797;
                        return this.f3865;
                    }
                    m7819();
                    if (i3 == 34) {
                        this.f10917 = true;
                        o61Var = o61.f10576;
                    } else if (i3 == 43) {
                        if (j61.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.f7617.m5080(i15)) {
                            o61Var = m7797(false);
                        }
                        o61Var = m7782(i3);
                    } else if (i3 == 91) {
                        m4102(this.f3877, this.f3878);
                        o61Var = o61.f10573;
                    } else if (i3 == 102) {
                        m7781();
                        o61Var = o61.f10572;
                    } else if (i3 == 110) {
                        m7821();
                        o61Var = o61.f10569;
                    } else if (i3 == 116) {
                        m7804();
                        o61Var = o61.f10571;
                    } else if (i3 == 123) {
                        m4100(this.f3877, this.f3878);
                        o61Var = o61.f10581;
                    } else if (i3 == 45) {
                        o61Var = m7797(true);
                    } else if (i3 != 46) {
                        switch (i3) {
                            case 48:
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case 56:
                            case 57:
                                o61Var = m7801(i3);
                                break;
                            default:
                                o61Var = m7782(i3);
                                break;
                        }
                    } else {
                        o61Var = m7798(false);
                    }
                }
                this.f3882 = this.f3882.f7039;
                o61Var = o61.f10575;
            }
            this.f3882 = this.f3882.f7039;
            o61Var = o61.f10574;
        }
        this.f3865 = o61Var;
        return o61Var;
    }

    @Override // i.cu1
    /* renamed from: ۦۙۧ */
    public final void mo4096() {
        if (this.f10922 != null) {
            if (this.f3867.f5849 || e61.AUTO_CLOSE_SOURCE.m5080(this.f5415)) {
                this.f10922.close();
            }
            this.f10922 = null;
        }
    }

    @Override // i.f61
    /* renamed from: ۦۙ۬ */
    public final int mo5319() {
        o61 o61Var = this.f3865;
        if (o61Var == null) {
            return 0;
        }
        int i2 = o61Var.f10587;
        if (i2 != 6) {
            if (i2 != 7 && i2 != 8) {
                return 0;
            }
        } else if (this.f10917) {
            this.f10917 = false;
            m7778();
        }
        int i3 = this.f3880.f11947;
        if (i3 >= 0) {
            return i3;
        }
        return 0;
    }

    @Override // i.cu1
    /* renamed from: ۦۚۤ */
    public final void mo4108() {
        byte[] bArr;
        byte[] bArr2;
        super.mo4108();
        sl slVar = this.f10920;
        sl slVar2 = slVar.f13527;
        if (slVar2 != null && !slVar.f13518) {
            rl rlVar = new rl(slVar);
            AtomicReference atomicReference = slVar2.f13526;
            rl rlVar2 = (rl) atomicReference.get();
            int i2 = rlVar2.f12955;
            int i3 = rlVar.f12955;
            if (i3 != i2) {
                if (i3 > 6000) {
                    rlVar = new rl(64, 4, new int[512], new String[128], 448, 512);
                }
                while (!atomicReference.compareAndSet(rlVar2, rlVar) && atomicReference.get() == rlVar2) {
                }
            }
            slVar.f13518 = true;
        }
        if (!this.f10921 || (bArr = this.f10923) == null || bArr == (bArr2 = cu1.f3858)) {
            return;
        }
        this.f10923 = bArr2;
        this.f3867.m5464(bArr);
    }

    /* renamed from: ۦۛۖ, reason: contains not printable characters */
    public final o61 m7777(int i2, boolean z, boolean z2) {
        String str;
        int i3 = this.f5415;
        if (i2 == 73) {
            if (this.f3862 >= this.f3863 && !m7783()) {
                m4104(o61.f10577);
                throw null;
            }
            byte[] bArr = this.f10923;
            int i4 = this.f3862;
            this.f3862 = i4 + 1;
            i2 = bArr[i4];
            if (i2 == 78) {
                str = z ? "-INF" : "+INF";
            } else if (i2 == 110) {
                str = z ? "-Infinity" : "+Infinity";
            }
            m7805(3, str);
            if ((i3 & f10913) != 0) {
                return m4113(str, z ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
            }
            hb1.m5791(f30.m5288("Non-standard token '", str, "': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow"), this);
            return null;
        }
        if (j61.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.f7617.m5080(i3) || z) {
            m4105(i2, z ? "expected digit (0-9) to follow minus sign, for valid numeric value" : "expected digit (0-9) for valid numeric value");
            throw null;
        }
        m4105(43, "JSON spec does not allow numbers to have plus signs: enable `JsonReadFeature.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS` to allow");
        throw null;
    }

    /* renamed from: ۦۛۗ, reason: contains not printable characters */
    public final void m7778() {
        int i2 = this.f3862;
        if (i2 >= this.f3863) {
            m7780();
            i2 = this.f3862;
        }
        q12 q12Var = this.f3880;
        char[] m8294 = q12Var.m8294();
        int min = Math.min(this.f3863, m8294.length + i2);
        byte[] bArr = this.f10923;
        int i3 = 0;
        while (true) {
            if (i2 >= min) {
                break;
            }
            int i4 = bArr[i2] & 255;
            if (f10907[i4] == 0) {
                i2++;
                m8294[i3] = (char) i4;
                i3++;
            } else if (i4 == 34) {
                this.f3862 = i2 + 1;
                q12Var.f11941 = i3;
                return;
            }
        }
        this.f3862 = i2;
        m7779(m8294, i3);
    }

    /* renamed from: ۦۛۘ, reason: contains not printable characters */
    public final void m7779(char[] cArr, int i2) {
        byte[] bArr = this.f10923;
        while (true) {
            int i3 = this.f3862;
            if (i3 >= this.f3863) {
                m7780();
                i3 = this.f3862;
            }
            int length = cArr.length;
            q12 q12Var = this.f3880;
            int i4 = 0;
            if (i2 >= length) {
                cArr = q12Var.m8299();
                i2 = 0;
            }
            int i5 = this.f3863;
            int length2 = cArr.length;
            int min = Math.min(i5, (length2 - i2) + i3);
            while (true) {
                if (i3 >= min) {
                    this.f3862 = i3;
                    break;
                }
                int i6 = i3 + 1;
                int i7 = bArr[i3] & 255;
                int i8 = f10907[i7];
                if (i8 != 0) {
                    this.f3862 = i6;
                    if (i7 == 34) {
                        q12Var.f11941 = i2;
                        return;
                    }
                    if (i8 == 1) {
                        i7 = mo4093();
                    } else if (i8 == 2) {
                        i7 = m7785(i7);
                    } else if (i8 == 3) {
                        i7 = this.f3863 - i6 >= 2 ? m7786(i7) : m7788(i7);
                    } else if (i8 == 4) {
                        int m7787 = m7787(i7);
                        int i9 = i2 + 1;
                        cArr[i2] = (char) ((m7787 >> 10) | 55296);
                        if (i9 >= length2) {
                            cArr = q12Var.m8299();
                            i2 = 0;
                        } else {
                            i2 = i9;
                        }
                        i7 = (m7787 & 1023) | 56320;
                    } else {
                        if (i7 >= 32) {
                            m7802(i7);
                            throw null;
                        }
                        m4098(i7, "string value");
                    }
                    if (i2 >= cArr.length) {
                        cArr = q12Var.m8299();
                    } else {
                        i4 = i2;
                    }
                    i2 = i4 + 1;
                    cArr[i4] = (char) i7;
                } else {
                    cArr[i2] = (char) i7;
                    i3 = i6;
                    i2++;
                }
            }
        }
    }

    /* renamed from: ۦۛۙ, reason: contains not printable characters */
    public final void m7780() {
        if (m7783()) {
            return;
        }
        m4112();
        throw null;
    }

    /* renamed from: ۦۛۚ, reason: contains not printable characters */
    public final void m7781() {
        int i2;
        int i3 = this.f3862;
        int i4 = i3 + 4;
        if (i4 < this.f3863) {
            byte[] bArr = this.f10923;
            int i5 = i3 + 1;
            if (bArr[i3] == 97) {
                int i6 = i3 + 2;
                if (bArr[i5] == 108) {
                    int i7 = i3 + 3;
                    if (bArr[i6] == 115 && bArr[i7] == 101 && ((i2 = bArr[i4] & 255) < 48 || i2 == 93 || i2 == 125)) {
                        this.f3862 = i4;
                        return;
                    }
                }
            }
        }
        m7803(1, "false");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
    
        if (r14 != 44) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        if (r13.f3882.m6682() != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if ((r0 & i.ow2.f10914) == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        r13.f3862--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return i.o61.f10569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x004e, code lost:
    
        if (r13.f3882.m6683() != false) goto L27;
     */
    /* renamed from: ۦۛۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o61 m7782(int i2) {
        int mo4093;
        String str;
        double d;
        int i3 = this.f5415;
        if (i2 != 39) {
            int i4 = f10913;
            if (i2 == 73) {
                str = "Infinity";
                m7805(1, "Infinity");
                if ((i3 & i4) == 0) {
                    m4109("Non-standard token 'Infinity': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
                    throw null;
                }
                d = Double.POSITIVE_INFINITY;
            } else {
                if (i2 != 78) {
                    if (i2 != 93) {
                        if (i2 != 125) {
                            if (i2 == 43) {
                                if (this.f3862 >= this.f3863 && !m7783()) {
                                    m4104(o61.O);
                                    throw null;
                                }
                                byte[] bArr = this.f10923;
                                int i5 = this.f3862;
                                this.f3862 = i5 + 1;
                                return m7777(bArr[i5] & 255, false, true);
                            }
                        }
                    }
                    m4107(i2, "expected a value");
                    throw null;
                }
                str = "NaN";
                m7805(1, "NaN");
                if ((i3 & i4) == 0) {
                    m4109("Non-standard token 'NaN': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
                    throw null;
                }
                d = Double.NaN;
            }
            return m4113(str, d);
        }
        if ((i3 & f10905) != 0) {
            q12 q12Var = this.f3880;
            char[] m8294 = q12Var.m8294();
            byte[] bArr2 = this.f10923;
            int i6 = 0;
            while (true) {
                if (this.f3862 >= this.f3863) {
                    m7780();
                }
                if (i6 >= m8294.length) {
                    m8294 = q12Var.m8299();
                    i6 = 0;
                }
                int i7 = this.f3863;
                int i8 = this.f3862;
                int length = m8294.length;
                int i9 = (length - i6) + i8;
                if (i9 < i7) {
                    i7 = i9;
                }
                while (true) {
                    int i10 = this.f3862;
                    if (i10 < i7) {
                        int i11 = i10 + 1;
                        this.f3862 = i11;
                        int i12 = bArr2[i10] & 255;
                        if (i12 == 39) {
                            q12Var.f11941 = i6;
                            return o61.f10576;
                        }
                        int i13 = f10907[i12];
                        if (i13 == 0 || i12 == 34) {
                            m8294[i6] = (char) i12;
                            i6++;
                        } else {
                            if (i13 == 1) {
                                mo4093 = mo4093();
                            } else if (i13 == 2) {
                                mo4093 = m7785(i12);
                            } else if (i13 == 3) {
                                mo4093 = this.f3863 - i11 >= 2 ? m7786(i12) : m7788(i12);
                            } else {
                                if (i13 != 4) {
                                    if (i12 < 32) {
                                        m4098(i12, "string value");
                                    }
                                    m7802(i12);
                                    throw null;
                                }
                                int m7787 = m7787(i12);
                                int i14 = i6 + 1;
                                m8294[i6] = (char) ((m7787 >> 10) | 55296);
                                if (i14 >= length) {
                                    m8294 = q12Var.m8299();
                                    i6 = 0;
                                } else {
                                    i6 = i14;
                                }
                                mo4093 = (m7787 & 1023) | 56320;
                            }
                            if (i6 >= m8294.length) {
                                m8294 = q12Var.m8299();
                                i6 = 0;
                            }
                            m8294[i6] = (char) mo4093;
                            i6++;
                        }
                    }
                }
            }
        }
        if (Character.isJavaIdentifierStart(i2)) {
            m7790(String.valueOf((char) i2), m4099());
            throw null;
        }
        m4107(i2, "expected a valid value ".concat(m4099()));
        throw null;
    }

    /* renamed from: ۦۛۜ, reason: contains not printable characters */
    public final boolean m7783() {
        byte[] bArr;
        int length;
        InputStream inputStream = this.f10922;
        if (inputStream == null || (length = (bArr = this.f10923).length) == 0) {
            return false;
        }
        int read = inputStream.read(bArr, 0, length);
        if (read <= 0) {
            mo4096();
            if (read != 0) {
                return false;
            }
            vk0.m9708(vs1.m9731(new StringBuilder("InputStream.read() returned 0 characters when trying to read "), this.f10923.length, " bytes"));
            return false;
        }
        int i2 = this.f3863;
        this.f3864 += i2;
        this.f3885 -= i2;
        this.f10918 -= i2;
        this.f3862 = 0;
        this.f3863 = read;
        return true;
    }

    /* renamed from: ۦۛ۟, reason: contains not printable characters */
    public final int m7784(int i2) {
        int i3;
        char c;
        int i4 = i2 & 255;
        if (i4 <= 127) {
            return i4;
        }
        if ((i2 & 224) == 192) {
            i3 = i2 & 31;
            c = 1;
        } else if ((i2 & 240) == 224) {
            i3 = i2 & 15;
            c = 2;
        } else {
            if ((i2 & 248) != 240) {
                m7800(i4);
                throw null;
            }
            i3 = i2 & 7;
            c = 3;
        }
        int m7812 = m7812();
        if ((m7812 & 192) == 128) {
            int i5 = (i3 << 6) | (m7812 & 63);
            if (c > 1) {
                m7812 = m7812();
                if ((m7812 & 192) == 128) {
                    i5 = (i5 << 6) | (m7812 & 63);
                    if (c > 2) {
                        int m78122 = m7812();
                        if ((m78122 & 192) == 128) {
                            return (m78122 & 63) | (i5 << 6);
                        }
                        m7792(m78122 & 255);
                        throw null;
                    }
                }
            }
            return i5;
        }
        m7792(m7812 & 255);
        throw null;
    }

    /* renamed from: ۦۛ۠, reason: contains not printable characters */
    public final int m7785(int i2) {
        if (this.f3862 >= this.f3863) {
            m7780();
        }
        byte[] bArr = this.f10923;
        int i3 = this.f3862;
        int i4 = i3 + 1;
        this.f3862 = i4;
        byte b = bArr[i3];
        if ((b & 192) == 128) {
            return ((i2 & 31) << 6) | (b & 63);
        }
        m7793(b & 255, i4);
        throw null;
    }

    /* renamed from: ۦۛۡ, reason: contains not printable characters */
    public final int m7786(int i2) {
        int i3 = i2 & 15;
        byte[] bArr = this.f10923;
        int i4 = this.f3862;
        int i5 = i4 + 1;
        this.f3862 = i5;
        byte b = bArr[i4];
        if ((b & 192) != 128) {
            m7793(b & 255, i5);
            throw null;
        }
        int i6 = (i3 << 6) | (b & 63);
        int i7 = i4 + 2;
        this.f3862 = i7;
        byte b2 = bArr[i5];
        if ((b2 & 192) == 128) {
            return (i6 << 6) | (b2 & 63);
        }
        m7793(b2 & 255, i7);
        throw null;
    }

    /* renamed from: ۦۛۢ, reason: contains not printable characters */
    public final int m7787(int i2) {
        if (this.f3862 >= this.f3863) {
            m7780();
        }
        byte[] bArr = this.f10923;
        int i3 = this.f3862;
        int i4 = i3 + 1;
        this.f3862 = i4;
        byte b = bArr[i3];
        if ((b & 192) == 128) {
            int i5 = ((i2 & 7) << 6) | (b & 63);
            if (i4 >= this.f3863) {
                m7780();
            }
            byte[] bArr2 = this.f10923;
            int i6 = this.f3862;
            i4 = i6 + 1;
            this.f3862 = i4;
            b = bArr2[i6];
            if ((b & 192) == 128) {
                int i7 = (i5 << 6) | (b & 63);
                if (i4 >= this.f3863) {
                    m7780();
                }
                byte[] bArr3 = this.f10923;
                int i8 = this.f3862;
                i4 = i8 + 1;
                this.f3862 = i4;
                b = bArr3[i8];
                if ((b & 192) == 128) {
                    return ((i7 << 6) | (b & 63)) - 65536;
                }
            }
        }
        m7793(b & 255, i4);
        throw null;
    }

    /* renamed from: ۦۛۤ, reason: contains not printable characters */
    public final int m7788(int i2) {
        if (this.f3862 >= this.f3863) {
            m7780();
        }
        int i3 = i2 & 15;
        byte[] bArr = this.f10923;
        int i4 = this.f3862;
        int i5 = i4 + 1;
        this.f3862 = i5;
        byte b = bArr[i4];
        if ((b & 192) == 128) {
            int i6 = (i3 << 6) | (b & 63);
            if (i5 >= this.f3863) {
                m7780();
            }
            byte[] bArr2 = this.f10923;
            int i7 = this.f3862;
            i5 = i7 + 1;
            this.f3862 = i5;
            b = bArr2[i7];
            if ((b & 192) == 128) {
                return (i6 << 6) | (b & 63);
            }
        }
        m7793(b & 255, i5);
        throw null;
    }

    /* renamed from: ۦۛ۬, reason: contains not printable characters */
    public final byte[] m7789(hg hgVar) {
        pl m4092 = m4092();
        while (true) {
            if (this.f3862 >= this.f3863) {
                m7780();
            }
            byte[] bArr = this.f10923;
            int i2 = this.f3862;
            this.f3862 = i2 + 1;
            int i3 = bArr[i2] & 255;
            if (i3 > 32) {
                int m5823 = hgVar.m5823(i3);
                char c = hgVar.f6624;
                if (m5823 < 0) {
                    if (i3 == 34) {
                        return m4092.m8217();
                    }
                    m5823 = m4090(hgVar, i3, 0);
                    if (m5823 < 0) {
                        continue;
                    }
                }
                if (this.f3862 >= this.f3863) {
                    m7780();
                }
                byte[] bArr2 = this.f10923;
                int i4 = this.f3862;
                this.f3862 = i4 + 1;
                int i5 = bArr2[i4] & 255;
                int m58232 = hgVar.m5823(i5);
                if (m58232 < 0) {
                    m58232 = m4090(hgVar, i5, 1);
                }
                int i6 = (m5823 << 6) | m58232;
                if (this.f3862 >= this.f3863) {
                    m7780();
                }
                byte[] bArr3 = this.f10923;
                int i7 = this.f3862;
                this.f3862 = i7 + 1;
                int i8 = bArr3[i7] & 255;
                int m58233 = hgVar.m5823(i8);
                if (m58233 < 0) {
                    if (m58233 != -2) {
                        if (i8 == 34) {
                            m4092.m8220(i6 >> 4);
                            if (!hgVar.m5822()) {
                                return m4092.m8217();
                            }
                        } else {
                            m58233 = m4090(hgVar, i8, 2);
                        }
                    }
                    if (m58233 == -2) {
                        if (this.f3862 >= this.f3863) {
                            m7780();
                        }
                        byte[] bArr4 = this.f10923;
                        int i9 = this.f3862;
                        this.f3862 = i9 + 1;
                        int i10 = bArr4[i9] & 255;
                        if (i10 != c && m4090(hgVar, i10, 3) != -2) {
                            throw cu1.m4079(hgVar, i10, 3, "expected padding character '" + c + "'");
                        }
                        m4092.m8220(i6 >> 4);
                    }
                }
                int i11 = (i6 << 6) | m58233;
                if (this.f3862 >= this.f3863) {
                    m7780();
                }
                byte[] bArr5 = this.f10923;
                int i12 = this.f3862;
                this.f3862 = i12 + 1;
                int i13 = bArr5[i12] & 255;
                int m58234 = hgVar.m5823(i13);
                if (m58234 < 0) {
                    if (m58234 != -2) {
                        if (i13 == 34) {
                            m4092.m8219(i11 >> 2);
                            if (!hgVar.m5822()) {
                                return m4092.m8217();
                            }
                        } else {
                            m58234 = m4090(hgVar, i13, 3);
                        }
                    }
                    if (m58234 == -2) {
                        m4092.m8219(i11 >> 2);
                    }
                }
                m4092.m8218((i11 << 6) | m58234);
            }
        }
        this.f3862--;
        m4109(hgVar.m5821());
        throw null;
    }

    /* renamed from: ۦۜۖ, reason: contains not printable characters */
    public final void m7790(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            if (this.f3862 >= this.f3863 && !m7783()) {
                break;
            }
            byte[] bArr = this.f10923;
            int i2 = this.f3862;
            this.f3862 = i2 + 1;
            char m7784 = (char) m7784(bArr[i2]);
            if (!Character.isJavaIdentifierPart(m7784)) {
                break;
            }
            sb.append(m7784);
            if (sb.length() >= 256) {
                sb.append("...");
                break;
            }
        }
        throw new ri2("Unrecognized token '" + ((Object) sb) + "': was expecting " + str2, this);
    }

    /* renamed from: ۦۜۗ, reason: contains not printable characters */
    public final void m7791() {
        if (this.f3862 < this.f3863 || m7783()) {
            byte[] bArr = this.f10923;
            int i2 = this.f3862;
            if (bArr[i2] == 10) {
                this.f3862 = i2 + 1;
            }
        }
        this.f3884++;
        this.f3885 = this.f3862;
    }

    /* renamed from: ۦۜۘ, reason: contains not printable characters */
    public final void m7792(int i2) {
        m4109("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i2));
        throw null;
    }

    /* renamed from: ۦۜۙ, reason: contains not printable characters */
    public final void m7793(int i2, int i3) {
        this.f3862 = i3;
        m7792(i2);
        throw null;
    }

    /* renamed from: ۦۜۚ, reason: contains not printable characters */
    public final void m7794() {
        int[] iArr = tp.f14215;
        while (true) {
            if (this.f3862 >= this.f3863 && !m7783()) {
                return;
            }
            byte[] bArr = this.f10923;
            int i2 = this.f3862;
            int i3 = i2 + 1;
            this.f3862 = i3;
            int i4 = bArr[i2] & 255;
            int i5 = iArr[i4];
            if (i5 != 0) {
                if (i5 == 2) {
                    m7795();
                } else if (i5 == 3) {
                    m7808();
                } else if (i5 == 4) {
                    m7809();
                } else if (i5 == 10) {
                    this.f3884++;
                    this.f3885 = i3;
                    return;
                } else if (i5 == 13) {
                    m7791();
                    return;
                } else if (i5 != 42 && i5 < 0) {
                    m7802(i4);
                    throw null;
                }
            }
        }
    }

    /* renamed from: ۦۜۛ, reason: contains not printable characters */
    public final void m7795() {
        if (this.f3862 >= this.f3863) {
            m7780();
        }
        byte[] bArr = this.f10923;
        int i2 = this.f3862;
        int i3 = i2 + 1;
        this.f3862 = i3;
        byte b = bArr[i2];
        if ((b & 192) == 128) {
            return;
        }
        m7793(b & 255, i3);
        throw null;
    }

    /* renamed from: ۦۜۜ, reason: contains not printable characters */
    public final int m7796(boolean z) {
        while (true) {
            if (this.f3862 >= this.f3863 && !m7783()) {
                m4111(" within/between " + this.f3882.m6681() + " entries");
                throw null;
            }
            byte[] bArr = this.f10923;
            int i2 = this.f3862;
            int i3 = i2 + 1;
            this.f3862 = i3;
            int i4 = bArr[i2] & 255;
            if (i4 > 32) {
                if (i4 == 47) {
                    m7820();
                } else if (i4 == 35 && (this.f5415 & f10910) != 0) {
                    m7794();
                } else {
                    if (z) {
                        return i4;
                    }
                    if (i4 != 58) {
                        m4107(i4, "was expecting a colon to separate field name and value");
                        throw null;
                    }
                    z = true;
                }
            } else if (i4 == 32) {
                continue;
            } else if (i4 == 10) {
                this.f3884++;
                this.f3885 = i3;
            } else if (i4 == 13) {
                m7791();
            } else if (i4 != 9) {
                m4106(i4);
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x003a, code lost:
    
        if (r4 > 57) goto L15;
     */
    /* renamed from: ۦۜ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o61 m7797(boolean z) {
        int i2;
        int i3;
        q12 q12Var = this.f3880;
        char[] m8294 = q12Var.m8294();
        int i4 = 1;
        int i5 = 0;
        if (z) {
            m8294[0] = '-';
            i5 = 1;
        }
        if (this.f3862 >= this.f3863) {
            m7780();
        }
        byte[] bArr = this.f10923;
        int i6 = this.f3862;
        this.f3862 = i6 + 1;
        int i7 = bArr[i6] & 255;
        if (i7 <= 48) {
            if (i7 != 48) {
                if (i7 == 46) {
                    return m7798(z);
                }
                return m7777(i7, z, true);
            }
            i7 = m7817();
            int i8 = i5 + 1;
            m8294[i5] = (char) i7;
            int min = Math.min(this.f3863, (this.f3862 + m8294.length) - i8);
            while (true) {
                i2 = this.f3862;
                if (i2 >= min) {
                    return m7799(m8294, i8, z, i4);
                }
                byte[] bArr2 = this.f10923;
                this.f3862 = i2 + 1;
                i3 = bArr2[i2] & 255;
                if (i3 < 48 || i3 > 57) {
                    break;
                }
                i4++;
                m8294[i8] = (char) i3;
                i8++;
            }
            if (i3 == 46 || i3 == 101 || i3 == 69) {
                return m7806(m8294, i8, i3, z, i4);
            }
            this.f3862 = i2;
            q12Var.f11941 = i8;
            if (this.f3882.m6682()) {
                m7818(i3);
            }
            return m4116(i4, z);
        }
    }

    /* renamed from: ۦۜ۠, reason: contains not printable characters */
    public final o61 m7798(boolean z) {
        if (!j61.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.f7617.m5080(this.f5415)) {
            return m7782(46);
        }
        char[] m8294 = this.f3880.m8294();
        int i2 = 0;
        if (z) {
            m8294[0] = '-';
            i2 = 1;
        }
        return m7806(m8294, i2, 46, z, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        if (r3 == 46) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
    
        if (r3 == 101) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0044, code lost:
    
        if (r3 == 69) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
    
        r6.f3862 = r8;
        r10.f11941 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        if (r6.f3882.m6682() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0052, code lost:
    
        m7818(r6.f10923[r6.f3862] & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
    
        return m7806(r1, r2, r3, r9, r5);
     */
    /* renamed from: ۦۜۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o61 m7799(char[] cArr, int i2, boolean z, int i3) {
        char[] cArr2 = cArr;
        int i4 = i2;
        int i5 = i3;
        while (true) {
            int i6 = this.f3862;
            int i7 = this.f3863;
            q12 q12Var = this.f3880;
            if (i6 >= i7 && !m7783()) {
                q12Var.f11941 = i4;
                break;
            }
            byte[] bArr = this.f10923;
            int i8 = this.f3862;
            this.f3862 = i8 + 1;
            int i9 = bArr[i8] & 255;
            if (i9 > 57 || i9 < 48) {
                break;
            }
            if (i4 >= cArr2.length) {
                i4 = 0;
                cArr2 = q12Var.m8299();
            }
            cArr2[i4] = (char) i9;
            i5++;
            i4++;
        }
        return m4116(i5, z);
    }

    /* renamed from: ۦۜۢ, reason: contains not printable characters */
    public final void m7800(int i2) {
        m4109("Invalid UTF-8 start byte 0x" + Integer.toHexString(i2));
        throw null;
    }

    /* renamed from: ۦۜۤ, reason: contains not printable characters */
    public final o61 m7801(int i2) {
        int i3;
        int i4;
        q12 q12Var = this.f3880;
        char[] m8294 = q12Var.m8294();
        if (i2 == 48) {
            i2 = m7817();
        }
        m8294[0] = (char) i2;
        int i5 = 1;
        int min = Math.min(this.f3863, (this.f3862 + m8294.length) - 1);
        int i6 = 1;
        while (true) {
            i3 = this.f3862;
            if (i3 >= min) {
                return m7799(m8294, i5, false, i6);
            }
            byte[] bArr = this.f10923;
            this.f3862 = i3 + 1;
            i4 = bArr[i3] & 255;
            if (i4 < 48 || i4 > 57) {
                break;
            }
            i6++;
            m8294[i5] = (char) i4;
            i5++;
        }
        if (i4 == 46 || i4 == 101 || i4 == 69) {
            return m7806(m8294, i5, i4, false, i6);
        }
        this.f3862 = i3;
        q12Var.f11941 = i5;
        if (this.f3882.m6682()) {
            m7818(i4);
        }
        return m4116(i6, false);
    }

    /* renamed from: ۦۜۥ, reason: contains not printable characters */
    public final void m7802(int i2) {
        if (i2 < 32) {
            m4106(i2);
            throw null;
        }
        m7800(i2);
        throw null;
    }

    /* renamed from: ۦۜۦ, reason: contains not printable characters */
    public final void m7803(int i2, String str) {
        int i3;
        int length = str.length();
        while (true) {
            if ((this.f3862 >= this.f3863 && !m7783()) || this.f10923[this.f3862] != str.charAt(i2)) {
                break;
            }
            int i4 = this.f3862 + 1;
            this.f3862 = i4;
            i2++;
            if (i2 >= length) {
                if ((i4 >= this.f3863 && !m7783()) || (i3 = this.f10923[this.f3862] & 255) < 48 || i3 == 93 || i3 == 125 || !Character.isJavaIdentifierPart((char) m7784(i3))) {
                    return;
                }
            }
        }
        m7790(str.substring(0, i2), m4099());
        throw null;
    }

    /* renamed from: ۦۜۧ, reason: contains not printable characters */
    public final void m7804() {
        int i2;
        int i3 = this.f3862;
        int i4 = i3 + 3;
        if (i4 < this.f3863) {
            byte[] bArr = this.f10923;
            int i5 = i3 + 1;
            if (bArr[i3] == 114) {
                int i6 = i3 + 2;
                if (bArr[i5] == 117 && bArr[i6] == 101 && ((i2 = bArr[i4] & 255) < 48 || i2 == 93 || i2 == 125)) {
                    this.f3862 = i4;
                    return;
                }
            }
        }
        m7803(1, "true");
    }

    /* renamed from: ۦۜۨ, reason: contains not printable characters */
    public final void m7805(int i2, String str) {
        int length = str.length();
        if (this.f3862 + length >= this.f3863) {
            m7803(i2, str);
            return;
        }
        while (true) {
            if (this.f10923[this.f3862] != str.charAt(i2)) {
                break;
            }
            int i3 = this.f3862 + 1;
            this.f3862 = i3;
            i2++;
            if (i2 >= length) {
                int i4 = this.f10923[i3] & 255;
                if (i4 < 48 || i4 == 93 || i4 == 125 || !Character.isJavaIdentifierPart((char) m7784(i4))) {
                    return;
                }
            }
        }
        m7790(str.substring(0, i2), m4099());
        throw null;
    }

    /* renamed from: ۦۜ۫, reason: contains not printable characters */
    public final o61 m7806(char[] cArr, int i2, int i3, boolean z, int i4) {
        char[] cArr2;
        int i5;
        int i6;
        boolean z2;
        int i7 = i3;
        q12 q12Var = this.f3880;
        int i8 = 0;
        if (i7 == 46) {
            cArr2 = cArr;
            int i9 = i2;
            if (i9 >= cArr2.length) {
                cArr2 = q12Var.m8299();
                i9 = 0;
            }
            int i10 = i9 + 1;
            cArr2[i9] = (char) i7;
            int i11 = 0;
            while (true) {
                if (this.f3862 >= this.f3863 && !m7783()) {
                    z2 = true;
                    break;
                }
                byte[] bArr = this.f10923;
                int i12 = this.f3862;
                this.f3862 = i12 + 1;
                i7 = bArr[i12] & 255;
                if (i7 < 48 || i7 > 57) {
                    break;
                }
                i11++;
                if (i10 >= cArr2.length) {
                    cArr2 = q12Var.m8299();
                    i10 = 0;
                }
                cArr2[i10] = (char) i7;
                i10++;
            }
            z2 = false;
            if (i11 == 0 && !j61.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS.f7617.m5080(this.f5415)) {
                m4105(i7, "Decimal point not followed by a digit");
                throw null;
            }
            int i13 = i11;
            i5 = i10;
            i6 = i13;
        } else {
            cArr2 = cArr;
            i5 = i2;
            i6 = 0;
            z2 = false;
        }
        if (i7 == 101 || i7 == 69) {
            if (i5 >= cArr2.length) {
                cArr2 = q12Var.m8299();
                i5 = 0;
            }
            int i14 = i5 + 1;
            cArr2[i5] = (char) i7;
            if (this.f3862 >= this.f3863) {
                m7780();
            }
            byte[] bArr2 = this.f10923;
            int i15 = this.f3862;
            this.f3862 = i15 + 1;
            i7 = bArr2[i15] & 255;
            if (i7 == 45 || i7 == 43) {
                if (i14 >= cArr2.length) {
                    cArr2 = q12Var.m8299();
                    i14 = 0;
                }
                int i16 = i14 + 1;
                cArr2[i14] = (char) i7;
                if (this.f3862 >= this.f3863) {
                    m7780();
                }
                byte[] bArr3 = this.f10923;
                int i17 = this.f3862;
                this.f3862 = i17 + 1;
                i7 = bArr3[i17] & 255;
                i14 = i16;
            }
            int i18 = 0;
            while (i7 >= 48 && i7 <= 57) {
                i18++;
                if (i14 >= cArr2.length) {
                    cArr2 = q12Var.m8299();
                    i14 = 0;
                }
                int i19 = i14 + 1;
                cArr2[i14] = (char) i7;
                if (this.f3862 >= this.f3863 && !m7783()) {
                    z2 = true;
                    i8 = i18;
                    i5 = i19;
                    break;
                }
                byte[] bArr4 = this.f10923;
                int i20 = this.f3862;
                this.f3862 = i20 + 1;
                i7 = bArr4[i20] & 255;
                i14 = i19;
            }
            i8 = i18;
            i5 = i14;
            if (i8 == 0) {
                m4105(i7, "Exponent indicator not followed by a digit");
                throw null;
            }
        }
        if (!z2) {
            this.f3862--;
            if (this.f3882.m6682()) {
                m7818(i7);
            }
        }
        q12Var.f11941 = i5;
        return m4114(i4, i6, i8, z);
    }

    /* renamed from: ۦ۟ۖ, reason: contains not printable characters */
    public final int m7807() {
        int i2;
        while (true) {
            if (this.f3862 >= this.f3863 && !m7783()) {
                throw new ri2(ab2.AnonymousClass0.m("Unexpected end-of-input within/between ", this.f3882.m6681(), " entries"), this);
            }
            byte[] bArr = this.f10923;
            int i3 = this.f3862;
            int i4 = i3 + 1;
            this.f3862 = i4;
            i2 = bArr[i3] & 255;
            if (i2 > 32) {
                if (i2 == 47) {
                    m7820();
                } else {
                    if (i2 != 35 || (this.f5415 & f10910) == 0) {
                        break;
                    }
                    m7794();
                }
            } else if (i2 == 32) {
                continue;
            } else if (i2 == 10) {
                this.f3884++;
                this.f3885 = i4;
            } else if (i2 == 13) {
                m7791();
            } else if (i2 != 9) {
                m4106(i2);
                throw null;
            }
        }
        return i2;
    }

    /* renamed from: ۦ۟ۗ, reason: contains not printable characters */
    public final void m7808() {
        if (this.f3862 >= this.f3863) {
            m7780();
        }
        byte[] bArr = this.f10923;
        int i2 = this.f3862;
        int i3 = i2 + 1;
        this.f3862 = i3;
        byte b = bArr[i2];
        if ((b & 192) == 128) {
            if (i3 >= this.f3863) {
                m7780();
            }
            byte[] bArr2 = this.f10923;
            int i4 = this.f3862;
            i3 = i4 + 1;
            this.f3862 = i3;
            b = bArr2[i4];
            if ((b & 192) == 128) {
                return;
            }
        }
        m7793(b & 255, i3);
        throw null;
    }

    /* renamed from: ۦ۟ۘ, reason: contains not printable characters */
    public final void m7809() {
        if (this.f3862 >= this.f3863) {
            m7780();
        }
        byte[] bArr = this.f10923;
        int i2 = this.f3862;
        int i3 = i2 + 1;
        this.f3862 = i3;
        byte b = bArr[i2];
        if ((b & 192) == 128) {
            if (i3 >= this.f3863) {
                m7780();
            }
            byte[] bArr2 = this.f10923;
            int i4 = this.f3862;
            i3 = i4 + 1;
            this.f3862 = i3;
            b = bArr2[i4];
            if ((b & 192) == 128) {
                if (i3 >= this.f3863) {
                    m7780();
                }
                byte[] bArr3 = this.f10923;
                int i5 = this.f3862;
                i3 = i5 + 1;
                this.f3862 = i3;
                b = bArr3[i5];
                if ((b & 192) == 128) {
                    return;
                }
            }
        }
        m7793(b & 255, i3);
        throw null;
    }

    /* renamed from: ۦ۟ۡ, reason: contains not printable characters */
    public final String m7810(int i2, int i3, int i4, int i5, int[] iArr) {
        while (true) {
            if (f10908[i4] != 0) {
                if (i4 == 34) {
                    if (i5 > 0) {
                        int length = iArr.length;
                        if (i2 >= length) {
                            int[] m4076 = cu1.m4076(length, iArr);
                            this.f10919 = m4076;
                            iArr = m4076;
                        }
                        iArr[i2] = m7774(i3, i5);
                        i2++;
                    }
                    String m9166 = this.f10920.m9166(i2, iArr);
                    return m9166 == null ? m7815(i2, i5, iArr) : m9166;
                }
                if (i4 != 92) {
                    m4098(i4, "name");
                } else {
                    i4 = mo4093();
                }
                if (i4 > 127) {
                    int i6 = 0;
                    if (i5 >= 4) {
                        int length2 = iArr.length;
                        if (i2 >= length2) {
                            int[] m40762 = cu1.m4076(length2, iArr);
                            this.f10919 = m40762;
                            iArr = m40762;
                        }
                        iArr[i2] = i3;
                        i2++;
                        i3 = 0;
                        i5 = 0;
                    }
                    int i7 = i3 << 8;
                    if (i4 < 2048) {
                        i3 = i7 | (i4 >> 6) | 192;
                        i5++;
                    } else {
                        int i8 = i7 | (i4 >> 12) | 224;
                        int i9 = i5 + 1;
                        if (i9 >= 4) {
                            int length3 = iArr.length;
                            if (i2 >= length3) {
                                int[] m40763 = cu1.m4076(length3, iArr);
                                this.f10919 = m40763;
                                iArr = m40763;
                            }
                            iArr[i2] = i8;
                            i2++;
                            i9 = 0;
                        } else {
                            i6 = i8;
                        }
                        i5 = i9 + 1;
                        i3 = (i6 << 8) | ((i4 >> 6) & 63) | 128;
                    }
                    i4 = (i4 & 63) | 128;
                }
            }
            if (i5 < 4) {
                i5++;
                i3 = (i3 << 8) | i4;
            } else {
                int length4 = iArr.length;
                if (i2 >= length4) {
                    iArr = cu1.m4076(length4, iArr);
                    this.f10919 = iArr;
                }
                iArr[i2] = i3;
                i3 = i4;
                i2++;
                i5 = 1;
            }
            if (this.f3862 >= this.f3863 && !m7783()) {
                o61 o61Var = o61.O;
                m4111(" in field name");
                throw null;
            }
            byte[] bArr = this.f10923;
            int i10 = this.f3862;
            this.f3862 = i10 + 1;
            i4 = bArr[i10] & 255;
        }
    }

    /* renamed from: ۦ۟ۢ, reason: contains not printable characters */
    public final String m7811(int i2, int i3, int i4, int i5, int i6) {
        int[] iArr = this.f10919;
        iArr[0] = i2;
        iArr[1] = i3;
        return m7810(2, i4, i5, i6, iArr);
    }

    /* renamed from: ۦ۟ۤ, reason: contains not printable characters */
    public final int m7812() {
        if (this.f3862 >= this.f3863) {
            m7780();
        }
        byte[] bArr = this.f10923;
        int i2 = this.f3862;
        this.f3862 = i2 + 1;
        return bArr[i2] & 255;
    }

    /* renamed from: ۦ۟۫, reason: contains not printable characters */
    public final String m7813(int i2, int i3, int i4) {
        int m7774 = m7774(i3, i4);
        String m9168 = this.f10920.m9168(i2, m7774);
        if (m9168 != null) {
            return m9168;
        }
        int[] iArr = this.f10919;
        iArr[0] = i2;
        iArr[1] = m7774;
        return m7815(2, i4, iArr);
    }

    /* renamed from: ۦ۟۬, reason: contains not printable characters */
    public final String m7814(int i2, int i3, int i4, int i5) {
        int m7774 = m7774(i4, i5);
        String m9169 = this.f10920.m9169(i2, i3, m7774);
        if (m9169 != null) {
            return m9169;
        }
        int[] iArr = this.f10919;
        iArr[0] = i2;
        iArr[1] = i3;
        iArr[2] = m7774(m7774, i5);
        return m7815(3, i5, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b9  */
    /* renamed from: ۦ۠ۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m7815(int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = ((i2 << 2) - 4) + i3;
        int i9 = 3;
        if (i3 < 4) {
            int i10 = i2 - 1;
            i4 = iArr[i10];
            iArr[i10] = i4 << ((4 - i3) << 3);
        } else {
            i4 = 0;
        }
        q12 q12Var = this.f3880;
        char[] m8294 = q12Var.m8294();
        int i11 = 0;
        int i12 = 0;
        while (i11 < i8) {
            int i13 = iArr[i11 >> 2] >> ((3 - (i11 & 3)) << i9);
            int i14 = i13 & 255;
            int i15 = i11 + 1;
            int i16 = i9;
            if (i14 > 127) {
                if ((i13 & 224) == 192) {
                    i5 = i13 & 31;
                    i6 = 1;
                } else if ((i13 & 240) == 224) {
                    i5 = i13 & 15;
                    i6 = 2;
                } else {
                    if ((i13 & 248) != 240) {
                        m7800(i14);
                        throw null;
                    }
                    i5 = i13 & 7;
                    i6 = i16;
                }
                if (i15 + i6 > i8) {
                    o61 o61Var = o61.O;
                    m4111(" in field name");
                    throw null;
                }
                int i17 = iArr[i15 >> 2] >> ((3 - (i15 & 3)) << 3);
                int i18 = i11 + 2;
                if ((i17 & 192) == 128) {
                    int i19 = (i5 << 6) | (i17 & 63);
                    if (i6 > 1) {
                        i17 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                        i18 = i11 + 3;
                        if ((i17 & 192) == 128) {
                            i19 = (i19 << 6) | (i17 & 63);
                            if (i6 > 2) {
                                int i20 = iArr[i18 >> 2] >> ((3 - (i18 & 3)) << 3);
                                i11 += 4;
                                if ((i20 & 192) != 128) {
                                    m7792(i20 & 255);
                                    throw null;
                                }
                                i14 = (i19 << 6) | (i20 & 63);
                                i7 = 2;
                                if (i6 > i7) {
                                    int i21 = i14 - 65536;
                                    if (i12 >= m8294.length) {
                                        char[] cArr = q12Var.f11944;
                                        int length = cArr.length;
                                        int i22 = (length >> 1) + length;
                                        if (i22 > 65536) {
                                            i22 = (length >> 2) + length;
                                        }
                                        char[] copyOf = Arrays.copyOf(cArr, i22);
                                        q12Var.f11944 = copyOf;
                                        m8294 = copyOf;
                                    }
                                    m8294[i12] = (char) ((i21 >> 10) + 55296);
                                    i14 = (i21 & 1023) | 56320;
                                    i12++;
                                }
                            }
                        }
                    }
                    i11 = i18;
                    i7 = 2;
                    i14 = i19;
                    if (i6 > i7) {
                    }
                }
                m7792(i17);
                throw null;
            }
            i11 = i15;
            if (i12 >= m8294.length) {
                char[] cArr2 = q12Var.f11944;
                int length2 = cArr2.length;
                int i23 = (length2 >> 1) + length2;
                if (i23 > 65536) {
                    i23 = (length2 >> 2) + length2;
                }
                char[] copyOf2 = Arrays.copyOf(cArr2, i23);
                q12Var.f11944 = copyOf2;
                m8294 = copyOf2;
            }
            m8294[i12] = (char) i14;
            i12++;
            i9 = i16;
        }
        String str = new String(m8294, 0, i12);
        if (i3 < 4) {
            iArr[i2 - 1] = i4;
        }
        return this.f10920.m9171(str, iArr, i2);
    }

    /* renamed from: ۦ۠ۗ, reason: contains not printable characters */
    public final String m7816(int i2, int i3) {
        int m7774 = m7774(i2, i3);
        String m9174 = this.f10920.m9174(m7774);
        if (m9174 != null) {
            return m9174;
        }
        int[] iArr = this.f10919;
        iArr[0] = m7774;
        return m7815(1, i3, iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        if (r0 == 48) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r6.f3862 < r6.f3863) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (m7783() == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        r0 = r6.f10923;
        r1 = r6.f3862;
        r0 = r0[r1] & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        if (r0 < 48) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        if (r0 > 57) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        r6.f3862 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        if (r0 != 48) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return 48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return 48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return r0;
     */
    /* renamed from: ۦ۠ۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m7817() {
        if (this.f3862 >= this.f3863 && !m7783()) {
            return 48;
        }
        byte[] bArr = this.f10923;
        int i2 = this.f3862;
        int i3 = bArr[i2] & 255;
        if (i3 < 48 || i3 > 57) {
            return 48;
        }
        if ((this.f5415 & f10911) == 0) {
            m4109("Invalid numeric value: Leading zeroes not allowed");
            throw null;
        }
        this.f3862 = i2 + 1;
    }

    /* renamed from: ۦ۠ۙ, reason: contains not printable characters */
    public final void m7818(int i2) {
        int i3 = this.f3862;
        int i4 = i3 + 1;
        this.f3862 = i4;
        if (i2 != 9) {
            if (i2 == 10) {
                this.f3884++;
                this.f3885 = i4;
            } else if (i2 == 13) {
                this.f3862 = i3;
            } else if (i2 != 32) {
                m4107(i2, "Expected space separating root-level values");
                throw null;
            }
        }
    }

    /* renamed from: ۦۤۧۗ, reason: contains not printable characters */
    public final void m7819() {
        this.f3877 = this.f3884;
        int i2 = this.f3862;
        this.f3879 = this.f3864 + i2;
        this.f3878 = i2 - this.f3885;
    }

    /* renamed from: ۦۥۖۗ, reason: contains not printable characters */
    public final void m7820() {
        if ((this.f5415 & f10909) == 0) {
            m4107(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
            throw null;
        }
        if (this.f3862 < this.f3863 || m7783()) {
            byte[] bArr = this.f10923;
            int i2 = this.f3862;
            this.f3862 = i2 + 1;
            int i3 = bArr[i2] & 255;
            if (i3 == 47) {
                m7794();
                return;
            }
            if (i3 != 42) {
                m4107(i3, "was expecting either '*' or '/' for a comment");
                throw null;
            }
            int[] iArr = tp.f14215;
            while (true) {
                if (this.f3862 >= this.f3863 && !m7783()) {
                    break;
                }
                byte[] bArr2 = this.f10923;
                int i4 = this.f3862;
                int i5 = i4 + 1;
                this.f3862 = i5;
                int i6 = bArr2[i4] & 255;
                int i7 = iArr[i6];
                if (i7 != 0) {
                    if (i7 == 2) {
                        m7795();
                    } else if (i7 == 3) {
                        m7808();
                    } else if (i7 == 4) {
                        m7809();
                    } else if (i7 == 10) {
                        this.f3884++;
                        this.f3885 = i5;
                    } else if (i7 == 13) {
                        m7791();
                    } else {
                        if (i7 != 42) {
                            m7802(i6);
                            throw null;
                        }
                        if (i5 >= this.f3863 && !m7783()) {
                            break;
                        }
                        byte[] bArr3 = this.f10923;
                        int i8 = this.f3862;
                        if (bArr3[i8] == 47) {
                            this.f3862 = i8 + 1;
                            return;
                        }
                    }
                }
            }
        }
        m4111(" in a comment");
        throw null;
    }

    /* renamed from: ۦۥۗۗ, reason: contains not printable characters */
    public final void m7821() {
        int i2;
        int i3 = this.f3862;
        int i4 = i3 + 3;
        if (i4 < this.f3863) {
            byte[] bArr = this.f10923;
            int i5 = i3 + 1;
            if (bArr[i3] == 117) {
                int i6 = i3 + 2;
                if (bArr[i5] == 108 && bArr[i6] == 108 && ((i2 = bArr[i4] & 255) < 48 || i2 == 93 || i2 == 125)) {
                    this.f3862 = i4;
                    return;
                }
            }
        }
        m7803(1, "null");
    }
}
