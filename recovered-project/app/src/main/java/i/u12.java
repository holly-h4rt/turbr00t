package i;

import i.ab2;
import java.io.Reader;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u12 extends cu1 {

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public final int f14378;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public boolean f14379;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public final boolean f14380;

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public final xp f14381;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public char[] f14382;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public Reader f14383;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public int f14384;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public long f14385;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public int f14386;

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static final int f14375 = e61.ALLOW_TRAILING_COMMA.f4895;

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public static final int f14374 = e61.ALLOW_NUMERIC_LEADING_ZEROS.f4895;

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static final int f14376 = e61.ALLOW_NON_NUMERIC_NUMBERS.f4895;

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static final int f14377 = e61.ALLOW_MISSING_VALUES.f4895;

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public static final int f14369 = e61.ALLOW_SINGLE_QUOTES.f4895;

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public static final int f14370 = e61.ALLOW_UNQUOTED_FIELD_NAMES.f4895;

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public static final int f14372 = e61.ALLOW_COMMENTS.f4895;

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public static final int f14373 = e61.ALLOW_YAML_COMMENTS.f4895;

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public static final int[] f14371 = tp.f14212;

    public u12(g01 g01Var, int i2, xp xpVar, char[] cArr, int i3) {
        super(g01Var, i2);
        this.f14383 = null;
        this.f14382 = cArr;
        this.f3862 = 0;
        this.f3863 = i3;
        this.f3885 = 0;
        this.f3864 = 0L;
        this.f14381 = xpVar;
        this.f14378 = xpVar.f16360;
        this.f14380 = true;
    }

    public u12(g01 g01Var, int i2, Reader reader, xp xpVar) {
        super(g01Var, i2);
        this.f14383 = reader;
        g01.m5463(g01Var.f5850);
        char[] m3797 = g01Var.f5847.m3797(0, 0);
        g01Var.f5850 = m3797;
        this.f14382 = m3797;
        this.f3862 = 0;
        this.f3863 = 0;
        this.f14381 = xpVar;
        this.f14378 = xpVar.f16360;
        this.f14380 = true;
    }

    @Override // i.f61
    /* renamed from: ۦۖۛ */
    public final z51 mo5311() {
        return new z51(m4097(), -1L, this.f3862 + this.f3864, this.f3884, (this.f3862 - this.f3885) + 1);
    }

    @Override // i.f61
    /* renamed from: ۦۖۢ */
    public final byte[] mo5313(hg hgVar) {
        byte[] bArr;
        o61 o61Var = this.f3865;
        if (o61Var == o61.f10579 && (bArr = this.f3874) != null) {
            return bArr;
        }
        if (o61Var != o61.f10576) {
            m4109("Current token (" + this.f3865 + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
            throw null;
        }
        if (this.f14379) {
            try {
                byte[] m9426 = m9426(hgVar);
                this.f3874 = m9426;
                this.f14379 = false;
                return m9426;
            } catch (IllegalArgumentException e) {
                StringBuilder sb = new StringBuilder("Failed to decode VALUE_STRING as base64 (");
                sb.append(hgVar);
                String message = e.getMessage();
                sb.append("): ");
                sb.append(message);
                throw new ri2(sb.toString(), this);
            }
        }
        byte[] bArr2 = this.f3874;
        if (bArr2 != null) {
            return bArr2;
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
            if (this.f14379) {
                this.f14379 = false;
                m9427();
            }
        } else {
            if (o61Var == null) {
                return null;
            }
            int i2 = o61Var.f10587;
            if (i2 == 5) {
                return this.f3882.f7041;
            }
            if (i2 != 6 && i2 != 7 && i2 != 8) {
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
        } else if (this.f14379) {
            this.f14379 = false;
            m9427();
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
            } else if (this.f14379) {
                this.f14379 = false;
                m9427();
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
        if (this.f3862 < this.f3863 || m9429()) {
            char[] cArr = this.f14382;
            int i2 = this.f3862;
            this.f3862 = i2 + 1;
            char c = cArr[i2];
            if (c == '\"' || c == '/' || c == '\\') {
                return c;
            }
            if (c == 'b') {
                return '\b';
            }
            if (c == 'f') {
                return '\f';
            }
            if (c == 'n') {
                return '\n';
            }
            if (c == 'r') {
                return '\r';
            }
            if (c == 't') {
                return '\t';
            }
            if (c != 'u') {
                m4086(c);
                return c;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < 4; i4++) {
                if (this.f3862 < this.f3863 || m9429()) {
                    char[] cArr2 = this.f14382;
                    int i5 = this.f3862;
                    this.f3862 = i5 + 1;
                    char c2 = cArr2[i5];
                    int i6 = tp.f14211[c2 & 255];
                    if (i6 < 0) {
                        m4107(c2, "expected a hex-digit for character escape sequence");
                        throw null;
                    }
                    i3 = (i3 << 4) | i6;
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
            return new z51(m4097(), -1L, this.f3879 - 1, this.f3877, this.f3878);
        }
        return new z51(m4097(), -1L, (this.f14385 - 1) + this.f3864, this.f14386, this.f14384);
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x02c6, code lost:
    
        if (r7 != '#') goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02fa, code lost:
    
        r19.f3862 = r2 + 2;
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02db, code lost:
    
        if (r3 == '#') goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0314, code lost:
    
        r19.f3862 = r2 + 3;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02f8, code lost:
    
        if (r7 != '#') goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0312, code lost:
    
        if (r3 != '#') goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0222, code lost:
    
        if (r2 < r10) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0224, code lost:
    
        r11 = r19.f14382;
        r12 = r11[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0228, code lost:
    
        if (r12 >= r8) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x022c, code lost:
    
        if (r3[r12] == 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x024f, code lost:
    
        r13 = (r13 * 33) + r12;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0254, code lost:
    
        if (r2 >= r10) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x022e, code lost:
    
        r3 = r19.f3862 - 1;
        r19.f3862 = r2;
        r2 = r7.m9936(r3, r2 - r3, r13, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x023f, code lost:
    
        if (java.lang.Character.isJavaIdentifierPart(r12) != false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0241, code lost:
    
        r3 = r19.f3862 - 1;
        r19.f3862 = r2;
        r2 = r7.m9936(r3, r2 - r3, r13, r19.f14382);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0257, code lost:
    
        r10 = r19.f3862 - 1;
        r19.f3862 = r2;
        r5.m8298(r19.f14382, r10, r2 - r10);
        r2 = r5.m8300();
        r10 = r5.f11941;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x026d, code lost:
    
        if (r19.f3862 < r19.f3863) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0273, code lost:
    
        if (m9429() == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0288, code lost:
    
        r5.f11941 = r10;
        r2 = r5.m8297();
        r3 = r5.f11947;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0290, code lost:
    
        if (r3 >= 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0292, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0293, code lost:
    
        r2 = r7.m9936(r3, r5.m8292(), r13, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0275, code lost:
    
        r11 = r19.f14382[r19.f3862];
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x027b, code lost:
    
        if (r11 >= r8) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x027f, code lost:
    
        if (r3[r11] == 0) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0325, code lost:
    
        r19.f3862++;
        r13 = (r13 * 33) + r11;
        r6 = r10 + 1;
        r2[r10] = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0335, code lost:
    
        if (r6 < r2.length) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0337, code lost:
    
        r2 = r5.m8299();
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x033e, code lost:
    
        r6 = ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x033d, code lost:
    
        r10 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0286, code lost:
    
        if (java.lang.Character.isJavaIdentifierPart(r11) != false) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x015c, code lost:
    
        if (r2 == 125) goto L340;
     */
    @Override // i.f61
    /* renamed from: ۦۙۦ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o61 mo5318() {
        int i2;
        o61 o61Var;
        char c;
        char c2;
        char c3;
        String m9936;
        char c4;
        char c5;
        int i3;
        int i4;
        int i5 = this.f5415;
        o61 o61Var2 = null;
        if (this.f3865 == o61.f10578) {
            this.f3881 = false;
            o61 o61Var3 = this.f3883;
            this.f3883 = null;
            if (o61Var3 == o61.f10573) {
                m4102(this.f3877, this.f3878);
            } else if (o61Var3 == o61.f10581) {
                m4100(this.f3877, this.f3878);
            }
            this.f3865 = o61Var3;
            return o61Var3;
        }
        this.f3871 = 0;
        char c6 = ' ';
        if (this.f14379) {
            this.f14379 = false;
            int i6 = this.f3862;
            int i7 = this.f3863;
            char[] cArr = this.f14382;
            while (true) {
                if (i6 >= i7) {
                    this.f3862 = i6;
                    if (!m9429()) {
                        o61 o61Var4 = o61.O;
                        m4111(": was expecting closing quote for a string value");
                        throw null;
                    }
                    i6 = this.f3862;
                    i7 = this.f3863;
                }
                int i8 = i6 + 1;
                char c7 = cArr[i6];
                if (c7 <= '\\') {
                    if (c7 == '\\') {
                        this.f3862 = i8;
                        mo4093();
                        i6 = this.f3862;
                        i7 = this.f3863;
                    } else if (c7 <= '\"') {
                        if (c7 == '\"') {
                            this.f3862 = i8;
                            break;
                        }
                        if (c7 < ' ') {
                            this.f3862 = i8;
                            m4098(c7, "string value");
                        }
                    }
                }
                i6 = i8;
            }
        }
        if (this.f3862 < this.f3863 || m9429()) {
            char[] cArr2 = this.f14382;
            int i9 = this.f3862;
            int i10 = i9 + 1;
            this.f3862 = i10;
            char c8 = cArr2[i9];
            i2 = c8;
            if (c8 <= ' ') {
                if (c8 != ' ') {
                    if (c8 == '\n') {
                        this.f3884++;
                        this.f3885 = i10;
                    } else if (c8 == '\r') {
                        m9436();
                    } else if (c8 != '\t') {
                        m4106(c8);
                        throw null;
                    }
                }
                while (true) {
                    int i11 = this.f3862;
                    if (i11 >= this.f3863) {
                        break;
                    }
                    char[] cArr3 = this.f14382;
                    int i12 = i11 + 1;
                    this.f3862 = i12;
                    char c9 = cArr3[i11];
                    if (c9 > ' ') {
                        if (c9 == '/' || c9 == '#') {
                            this.f3862 = i11;
                        } else {
                            i2 = c9;
                        }
                    } else if (c9 != ' ') {
                        if (c9 == '\n') {
                            this.f3884++;
                            this.f3885 = i12;
                        } else if (c9 == '\r') {
                            m9436();
                        } else if (c9 != '\t') {
                            m4106(c9);
                            throw null;
                        }
                    }
                }
                i2 = m9433();
            } else if (c8 == '/' || c8 == '#') {
                this.f3862 = i9;
                i2 = m9433();
            }
        } else {
            m4085();
            i2 = -1;
        }
        if (i2 >= 0) {
            this.f3874 = null;
            int i13 = i2;
            if (i2 != 93) {
                i13 = i2;
                if (i2 != 125) {
                    i61 i61Var = this.f3882;
                    int i14 = i61Var.f8819 + 1;
                    i61Var.f8819 = i14;
                    int i15 = i2;
                    i15 = i2;
                    if (i61Var.f8820 != 0 && i14 > 0) {
                        if (i2 != 44) {
                            m4107(i2, "was expecting comma to separate " + this.f3882.m6681() + " entries");
                            throw null;
                        }
                        while (true) {
                            int i16 = this.f3862;
                            if (i16 >= this.f3863) {
                                break;
                            }
                            char[] cArr4 = this.f14382;
                            int i17 = i16 + 1;
                            this.f3862 = i17;
                            char c10 = cArr4[i16];
                            if (c10 > ' ') {
                                if (c10 == '/' || c10 == '#') {
                                    this.f3862 = i16;
                                } else {
                                    i4 = c10;
                                }
                            } else if (c10 < ' ') {
                                if (c10 == '\n') {
                                    this.f3884++;
                                    this.f3885 = i17;
                                } else if (c10 == '\r') {
                                    m9436();
                                } else if (c10 != '\t') {
                                    m4106(c10);
                                    throw null;
                                }
                            }
                        }
                        i4 = m9438();
                        i15 = i4;
                        i15 = i4;
                        i13 = i4;
                        i13 = i4;
                        if ((f14375 & i5) != 0) {
                            if (i4 != 93) {
                            }
                        }
                    }
                    boolean m6684 = this.f3882.m6684();
                    q12 q12Var = this.f3880;
                    int i18 = i15;
                    if (m6684) {
                        int i19 = this.f3862;
                        this.f14385 = i19;
                        this.f14386 = this.f3884;
                        this.f14384 = i19 - this.f3885;
                        xp xpVar = this.f14381;
                        int[] iArr = f14371;
                        int i20 = this.f14378;
                        if (i15 == 34) {
                            while (true) {
                                if (i19 >= this.f3863) {
                                    break;
                                }
                                char[] cArr5 = this.f14382;
                                char c11 = cArr5[i19];
                                if (c11 >= iArr.length || iArr[c11] == 0) {
                                    i20 = (i20 * 33) + c11;
                                    i19++;
                                } else if (c11 == '\"') {
                                    int i21 = this.f3862;
                                    this.f3862 = i19 + 1;
                                    m9936 = xpVar.m9936(i21, i19 - i21, i20, cArr5);
                                }
                            }
                            int i22 = this.f3862;
                            this.f3862 = i19;
                            m9936 = m9425(i22, i20, 34);
                        } else if (i15 == 39 && (f14369 & i5) != 0) {
                            int i23 = this.f3863;
                            if (i19 < i23) {
                                int length = iArr.length;
                                do {
                                    char[] cArr6 = this.f14382;
                                    char c12 = cArr6[i19];
                                    if (c12 != '\'') {
                                        if (c12 < length && iArr[c12] != 0) {
                                            break;
                                        }
                                        i20 = (i20 * 33) + c12;
                                        i19++;
                                    } else {
                                        int i24 = this.f3862;
                                        this.f3862 = i19 + 1;
                                        m9936 = xpVar.m9936(i24, i19 - i24, i20, cArr6);
                                        break;
                                    }
                                } while (i19 < i23);
                            }
                            int i25 = this.f3862;
                            this.f3862 = i19;
                            m9936 = m9425(i25, i20, 39);
                        } else {
                            if ((f14370 & i5) == 0) {
                                m4107(i15, "was expecting double-quote to start field name");
                                throw null;
                            }
                            int[] iArr2 = tp.f14217;
                            int length2 = iArr2.length;
                            if (!(i15 < length2 ? iArr2[i15] == 0 : Character.isJavaIdentifierPart((char) i15))) {
                                m4107(i15, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
                                throw null;
                            }
                            int i26 = this.f3862;
                            int i27 = this.f3863;
                        }
                        this.f3882.m6022(m9936);
                        this.f3865 = o61.f10578;
                        int i28 = this.f3862;
                        if (i28 + 4 >= this.f3863) {
                            i18 = m9437(false);
                        } else {
                            char[] cArr7 = this.f14382;
                            char c13 = cArr7[i28];
                            if (c13 == ':') {
                                int i29 = i28 + 1;
                                this.f3862 = i29;
                                c4 = cArr7[i29];
                                if (c4 > c6) {
                                    if (c4 != '/') {
                                    }
                                } else if (c4 == c6 || c4 == '\t') {
                                    int i30 = i28 + 2;
                                    this.f3862 = i30;
                                    char c14 = cArr7[i30];
                                    if (c14 > c6 && c14 != '/') {
                                        c5 = c14;
                                    }
                                }
                                i3 = m9437(true);
                                i18 = i3;
                            } else {
                                if (c13 == c6 || c13 == '\t') {
                                    i28++;
                                    this.f3862 = i28;
                                    c13 = cArr7[i28];
                                }
                                if (c13 == ':') {
                                    int i31 = i28 + 1;
                                    this.f3862 = i31;
                                    c4 = cArr7[i31];
                                    if (c4 > c6) {
                                        if (c4 != '/') {
                                        }
                                    } else if (c4 == c6 || c4 == '\t') {
                                        int i32 = i28 + 2;
                                        this.f3862 = i32;
                                        char c15 = cArr7[i32];
                                        if (c15 > c6 && c15 != '/') {
                                            c5 = c15;
                                        }
                                    }
                                    i3 = m9437(true);
                                    i18 = i3;
                                } else {
                                    i3 = m9437(false);
                                    i18 = i3;
                                }
                            }
                        }
                    }
                    m9434();
                    if (i18 == 34) {
                        this.f14379 = true;
                        o61Var = o61.f10576;
                    } else if (i18 == 43) {
                        if (j61.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.f7617.m5080(i5)) {
                            o61Var = m9423(false);
                        }
                        o61Var = m9428(i18);
                    } else if (i18 == 91) {
                        if (!m6684) {
                            m4102(this.f3877, this.f3878);
                        }
                        o61Var = o61.f10573;
                    } else if (i18 == 102) {
                        int i33 = this.f3862;
                        int i34 = i33 + 4;
                        if (i34 < this.f3863) {
                            char[] cArr8 = this.f14382;
                            if (cArr8[i33] == 'a' && cArr8[i33 + 1] == 'l' && cArr8[i33 + 2] == 's' && cArr8[i33 + 3] == 'e' && ((c = cArr8[i34]) < '0' || c == ']' || c == '}')) {
                                this.f3862 = i34;
                                o61Var = o61.f10572;
                            }
                        }
                        m9421(1, "false");
                        o61Var = o61.f10572;
                    } else if (i18 == 110) {
                        int i35 = this.f3862;
                        int i36 = i35 + 3;
                        if (i36 < this.f3863) {
                            char[] cArr9 = this.f14382;
                            if (cArr9[i35] == 'u' && cArr9[i35 + 1] == 'l' && cArr9[i35 + 2] == 'l' && ((c2 = cArr9[i36]) < '0' || c2 == ']' || c2 == '}')) {
                                this.f3862 = i36;
                                o61Var = o61.f10569;
                            }
                        }
                        m9421(1, "null");
                        o61Var = o61.f10569;
                    } else if (i18 == 116) {
                        int i37 = this.f3862;
                        int i38 = i37 + 3;
                        if (i38 < this.f3863) {
                            char[] cArr10 = this.f14382;
                            if (cArr10[i37] == 'r' && cArr10[i37 + 1] == 'u' && cArr10[i37 + 2] == 'e' && ((c3 = cArr10[i38]) < '0' || c3 == ']' || c3 == '}')) {
                                this.f3862 = i38;
                                o61Var = o61.f10571;
                            }
                        }
                        m9421(1, "true");
                        o61Var = o61.f10571;
                    } else if (i18 == 123) {
                        if (!m6684) {
                            m4100(this.f3877, this.f3878);
                        }
                        o61Var = o61.f10581;
                    } else {
                        if (i18 == 125) {
                            m4107(i18, "expected a value");
                            throw null;
                        }
                        if (i18 == 45) {
                            o61Var = m9423(true);
                        } else if (i18 != 46) {
                            switch (i18) {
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
                                    int i39 = this.f3862;
                                    int i40 = i39 - 1;
                                    int i41 = this.f3863;
                                    if (i18 != 48) {
                                        int i42 = 1;
                                        while (i39 < i41) {
                                            int i43 = i39 + 1;
                                            char c16 = this.f14382[i39];
                                            if (c16 >= '0' && c16 <= '9') {
                                                i42++;
                                                i39 = i43;
                                            } else if (c16 != '.' && c16 != 'e' && c16 != 'E') {
                                                this.f3862 = i39;
                                                if (this.f3882.m6682()) {
                                                    m9432(c16);
                                                }
                                                q12Var.m8298(this.f14382, i40, i39 - i40);
                                                o61Var = m4116(i42, false);
                                                break;
                                            } else {
                                                this.f3862 = i43;
                                                o61Var = m9419(c16, i40, i43, i42, false);
                                                break;
                                            }
                                        }
                                        this.f3862 = i40;
                                    }
                                    o61Var = m9422(i40, false);
                                    break;
                                default:
                                    o61Var = m9428(i18);
                                    break;
                            }
                        } else {
                            o61Var = m9424(false);
                        }
                    }
                    o61Var2 = o61Var;
                    if (m6684) {
                        this.f3883 = o61Var2;
                        return this.f3865;
                    }
                }
            }
            m9431(i13);
            return this.f3865;
        }
        close();
        this.f3865 = o61Var2;
        return o61Var2;
    }

    @Override // i.cu1
    /* renamed from: ۦۙۧ */
    public final void mo4096() {
        if (this.f14383 != null) {
            if (this.f3867.f5849 || e61.AUTO_CLOSE_SOURCE.m5080(this.f5415)) {
                this.f14383.close();
            }
            this.f14383 = null;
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
        } else if (this.f14379) {
            this.f14379 = false;
            m9427();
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
        char[] cArr;
        xp xpVar;
        super.mo4108();
        xp xpVar2 = this.f14381;
        if (!xpVar2.f16350 && (xpVar = xpVar2.f16359) != null && xpVar2.f16351) {
            wp wpVar = new wp(xpVar2);
            AtomicReference atomicReference = xpVar.f16358;
            wp wpVar2 = (wp) atomicReference.get();
            int i2 = wpVar2.f15853;
            int i3 = wpVar.f15853;
            if (i3 != i2) {
                if (i3 > 12000) {
                    wpVar = new wp(new String[64], new vp[32]);
                }
                while (!atomicReference.compareAndSet(wpVar2, wpVar) && atomicReference.get() == wpVar2) {
                }
            }
            xpVar2.f16350 = true;
        }
        if (!this.f14380 || (cArr = this.f14382) == null) {
            return;
        }
        this.f14382 = null;
        g01 g01Var = this.f3867;
        char[] cArr2 = g01Var.f5850;
        if (cArr != cArr2 && cArr.length < cArr2.length) {
            jk.m6316("Trying to release buffer smaller than original");
        } else {
            g01Var.f5850 = null;
            g01Var.f5847.f3315.set(0, cArr);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r11v0 ??, r11v1 ??, r11v13 ??, r11v9 ??, r11v5 ??, r11v4 ??, r11v3 ??, r11v8 ??, r11v7 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* renamed from: ۦۛۖ, reason: contains not printable characters */
    public final i.o61 m9419(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r11v0 ??, r11v1 ??, r11v13 ??, r11v9 ??, r11v5 ??, r11v4 ??, r11v3 ??, r11v8 ??, r11v7 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    /* renamed from: ۦۛۗ, reason: contains not printable characters */
    public final void m9420() {
        if (m9429()) {
            return;
        }
        m4112();
        throw null;
    }

    /* renamed from: ۦۛۘ, reason: contains not printable characters */
    public final void m9421(int i2, String str) {
        char c;
        int length = str.length();
        if (this.f3862 + length >= this.f3863) {
            int length2 = str.length();
            while (true) {
                if ((this.f3862 >= this.f3863 && !m9429()) || this.f14382[this.f3862] != str.charAt(i2)) {
                    break;
                }
                int i3 = this.f3862 + 1;
                this.f3862 = i3;
                i2++;
                if (i2 >= length2) {
                    if ((i3 >= this.f3863 && !m9429()) || (c = this.f14382[this.f3862]) < '0' || c == ']' || c == '}' || !Character.isJavaIdentifierPart(c)) {
                        return;
                    }
                }
            }
            m9441(str.substring(0, i2), m4099());
            throw null;
        }
        while (true) {
            if (this.f14382[this.f3862] != str.charAt(i2)) {
                break;
            }
            int i4 = this.f3862 + 1;
            this.f3862 = i4;
            i2++;
            if (i2 >= length) {
                char c2 = this.f14382[i4];
                if (c2 < '0' || c2 == ']' || c2 == '}' || !Character.isJavaIdentifierPart(c2)) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        r9 = r17.f14382;
        r13 = r17.f3862;
        r9 = r9[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (r9 < '0') goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r9 > '9') goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        if ((i.u12.f14374 & r2) == 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        r17.f3862 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r9 != '0') goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (r17.f3862 < r17.f3863) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        if (m9429() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        r9 = r17.f14382;
        r13 = r17.f3862;
        r9 = r9[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
    
        if (r9 < '0') goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        if (r9 > '9') goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007d, code lost:
    
        r17.f3862 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        if (r9 != '0') goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0084, code lost:
    
        m4109("Invalid numeric value: Leading zeroes not allowed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0089, code lost:
    
        throw null;
     */
    /* renamed from: ۦۛۙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o61 m9422(int i2, boolean z) {
        int i3;
        char m9435;
        boolean z2;
        int i4;
        char m94352;
        char m94353;
        int i5;
        boolean z3;
        int i6 = this.f5415;
        this.f3862 = z ? i2 + 1 : i2;
        q12 q12Var = this.f3880;
        char[] m8294 = q12Var.m8294();
        if (z) {
            m8294[0] = '-';
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i7 = this.f3862;
        if (i7 < this.f3863) {
            char[] cArr = this.f14382;
            this.f3862 = i7 + 1;
            m9435 = cArr[i7];
        } else {
            o61 o61Var = o61.O;
            m9435 = m9435("No digit following minus sign");
        }
        if (m9435 == '0') {
            m9435 = (r9 = this.f3862) < this.f3863 ? '0' : '0';
        }
        int i8 = 0;
        while (m9435 >= '0' && m9435 <= '9') {
            i8++;
            if (i3 >= m8294.length) {
                m8294 = q12Var.m8299();
                i3 = 0;
            }
            int i9 = i3 + 1;
            m8294[i3] = m9435;
            if (this.f3862 >= this.f3863 && !m9429()) {
                m9435 = 0;
                i3 = i9;
                z2 = true;
                break;
            }
            char[] cArr2 = this.f14382;
            int i10 = this.f3862;
            this.f3862 = i10 + 1;
            m9435 = cArr2[i10];
            i3 = i9;
        }
        z2 = false;
        if (i8 == 0 && !j61.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.f7617.m5080(i6)) {
            return m9430(m9435, z, false);
        }
        if (m9435 == '.') {
            if (i3 >= m8294.length) {
                m8294 = q12Var.m8299();
                i3 = 0;
            }
            m8294[i3] = m9435;
            i3++;
            i4 = 0;
            while (true) {
                if (this.f3862 >= this.f3863 && !m9429()) {
                    z2 = true;
                    break;
                }
                char[] cArr3 = this.f14382;
                int i11 = this.f3862;
                this.f3862 = i11 + 1;
                m9435 = cArr3[i11];
                if (m9435 < '0' || m9435 > '9') {
                    break;
                }
                i4++;
                if (i3 >= m8294.length) {
                    m8294 = q12Var.m8299();
                    i3 = 0;
                }
                m8294[i3] = m9435;
                i3++;
            }
            if (i4 == 0 && !j61.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS.f7617.m5080(i6)) {
                m4105(m9435, "Decimal point not followed by a digit");
                throw null;
            }
        } else {
            i4 = -1;
        }
        if (m9435 == 'e' || m9435 == 'E') {
            if (i3 >= m8294.length) {
                m8294 = q12Var.m8299();
                i3 = 0;
            }
            int i12 = i3 + 1;
            m8294[i3] = m9435;
            int i13 = this.f3862;
            if (i13 < this.f3863) {
                char[] cArr4 = this.f14382;
                this.f3862 = i13 + 1;
                m94352 = cArr4[i13];
            } else {
                o61 o61Var2 = o61.O;
                m94352 = m9435("expected a digit for number exponent");
            }
            if (m94352 == '-' || m94352 == '+') {
                if (i12 >= m8294.length) {
                    m8294 = q12Var.m8299();
                    i12 = 0;
                }
                int i14 = i12 + 1;
                m8294[i12] = m94352;
                int i15 = this.f3862;
                if (i15 < this.f3863) {
                    char[] cArr5 = this.f14382;
                    this.f3862 = i15 + 1;
                    m94353 = cArr5[i15];
                } else {
                    o61 o61Var3 = o61.O;
                    m94353 = m9435("expected a digit for number exponent");
                }
                m94352 = m94353;
                i12 = i14;
            }
            m9435 = m94352;
            i5 = 0;
            while (m9435 <= '9' && m9435 >= '0') {
                i5++;
                if (i12 >= m8294.length) {
                    m8294 = q12Var.m8299();
                    i12 = 0;
                }
                int i16 = i12 + 1;
                m8294[i12] = m9435;
                if (this.f3862 >= this.f3863 && !m9429()) {
                    i3 = i16;
                    z3 = true;
                    break;
                }
                char[] cArr6 = this.f14382;
                int i17 = this.f3862;
                this.f3862 = i17 + 1;
                m9435 = cArr6[i17];
                i12 = i16;
            }
            i3 = i12;
            z3 = z2;
            if (i5 == 0) {
                m4105(m9435, "Exponent indicator not followed by a digit");
                throw null;
            }
            z2 = z3;
        } else {
            i5 = -1;
        }
        if (!z2) {
            this.f3862--;
            if (this.f3882.m6682()) {
                m9432(m9435);
            }
        }
        q12Var.f11941 = i3;
        return (i4 >= 0 || i5 >= 0) ? m4114(i8, i4, i5, z) : m4116(i8, z);
    }

    /* renamed from: ۦۛۚ, reason: contains not printable characters */
    public final o61 m9423(boolean z) {
        int i2 = this.f3862;
        int i3 = z ? i2 - 1 : i2;
        int i4 = this.f3863;
        if (i2 < i4) {
            int i5 = i2 + 1;
            char c = this.f14382[i2];
            int i6 = 1;
            if (c > '9' || c < '0') {
                this.f3862 = i5;
                return c == '.' ? m9424(z) : m9430(c, z, true);
            }
            if (c != '0') {
                while (i5 < i4) {
                    int i7 = i5;
                    i5 = i7 + 1;
                    char c2 = this.f14382[i7];
                    if (c2 < '0' || c2 > '9') {
                        if (c2 == '.' || c2 == 'e' || c2 == 'E') {
                            this.f3862 = i5;
                            return m9419(c2, i3, i5, i6, z);
                        }
                        this.f3862 = i7;
                        if (this.f3882.m6682()) {
                            m9432(c2);
                        }
                        this.f3880.m8298(this.f14382, i3, i7 - i3);
                        return m4116(i6, z);
                    }
                    i6++;
                }
            }
        }
        return m9422(i3, z);
    }

    /* renamed from: ۦۛۛ, reason: contains not printable characters */
    public final o61 m9424(boolean z) {
        if (!j61.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.f7617.m5080(this.f5415)) {
            return m9428(46);
        }
        int i2 = this.f3862;
        int i3 = i2 - 1;
        if (z) {
            i3 = i2 - 2;
        }
        return m9419(46, i3, i2, 0, z);
    }

    /* renamed from: ۦۛۜ, reason: contains not printable characters */
    public final String m9425(int i2, int i3, int i4) {
        char[] cArr = this.f14382;
        int i5 = this.f3862 - i2;
        q12 q12Var = this.f3880;
        q12Var.m8298(cArr, i2, i5);
        char[] m8300 = q12Var.m8300();
        int i6 = q12Var.f11941;
        while (true) {
            if (this.f3862 >= this.f3863 && !m9429()) {
                o61 o61Var = o61.O;
                m4111(" in field name");
                throw null;
            }
            char[] cArr2 = this.f14382;
            int i7 = this.f3862;
            this.f3862 = i7 + 1;
            char c = cArr2[i7];
            if (c <= '\\') {
                if (c == '\\') {
                    c = mo4093();
                } else if (c <= i4) {
                    if (c == i4) {
                        q12Var.f11941 = i6;
                        char[] m8297 = q12Var.m8297();
                        int i8 = q12Var.f11947;
                        return this.f14381.m9936(i8 >= 0 ? i8 : 0, q12Var.m8292(), i3, m8297);
                    }
                    if (c < ' ') {
                        m4098(c, "name");
                    }
                }
            }
            i3 = (i3 * 33) + c;
            int i9 = i6 + 1;
            m8300[i6] = c;
            if (i9 >= m8300.length) {
                m8300 = q12Var.m8299();
                i6 = 0;
            } else {
                i6 = i9;
            }
        }
    }

    /* renamed from: ۦۛ۟, reason: contains not printable characters */
    public final byte[] m9426(hg hgVar) {
        pl m4092 = m4092();
        while (true) {
            if (this.f3862 >= this.f3863) {
                m9420();
            }
            char[] cArr = this.f14382;
            int i2 = this.f3862;
            this.f3862 = i2 + 1;
            char c = cArr[i2];
            if (c > ' ') {
                int m5826 = hgVar.m5826(c);
                char c2 = hgVar.f6624;
                if (m5826 < 0) {
                    if (c == '\"') {
                        return m4092.m8217();
                    }
                    m5826 = m4089(hgVar, c, 0);
                    if (m5826 < 0) {
                        continue;
                    }
                }
                if (this.f3862 >= this.f3863) {
                    m9420();
                }
                char[] cArr2 = this.f14382;
                int i3 = this.f3862;
                this.f3862 = i3 + 1;
                char c3 = cArr2[i3];
                int m58262 = hgVar.m5826(c3);
                if (m58262 < 0) {
                    m58262 = m4089(hgVar, c3, 1);
                }
                int i4 = (m5826 << 6) | m58262;
                if (this.f3862 >= this.f3863) {
                    m9420();
                }
                char[] cArr3 = this.f14382;
                int i5 = this.f3862;
                this.f3862 = i5 + 1;
                char c4 = cArr3[i5];
                int m58263 = hgVar.m5826(c4);
                if (m58263 < 0) {
                    if (m58263 != -2) {
                        if (c4 == '\"') {
                            m4092.m8220(i4 >> 4);
                            if (!hgVar.m5822()) {
                                return m4092.m8217();
                            }
                        } else {
                            m58263 = m4089(hgVar, c4, 2);
                        }
                    }
                    if (m58263 == -2) {
                        if (this.f3862 >= this.f3863) {
                            m9420();
                        }
                        char[] cArr4 = this.f14382;
                        int i6 = this.f3862;
                        this.f3862 = i6 + 1;
                        char c5 = cArr4[i6];
                        if (c5 != c2 && m4089(hgVar, c5, 3) != -2) {
                            throw cu1.m4079(hgVar, c5, 3, "expected padding character '" + c2 + "'");
                        }
                        m4092.m8220(i4 >> 4);
                    }
                }
                int i7 = (i4 << 6) | m58263;
                if (this.f3862 >= this.f3863) {
                    m9420();
                }
                char[] cArr5 = this.f14382;
                int i8 = this.f3862;
                this.f3862 = i8 + 1;
                char c6 = cArr5[i8];
                int m58264 = hgVar.m5826(c6);
                if (m58264 < 0) {
                    if (m58264 != -2) {
                        if (c6 == '\"') {
                            m4092.m8219(i7 >> 2);
                            if (!hgVar.m5822()) {
                                return m4092.m8217();
                            }
                        } else {
                            m58264 = m4089(hgVar, c6, 3);
                        }
                    }
                    if (m58264 == -2) {
                        m4092.m8219(i7 >> 2);
                    }
                }
                m4092.m8218((i7 << 6) | m58264);
            }
        }
        this.f3862--;
        m4109(hgVar.m5821());
        throw null;
    }

    /* renamed from: ۦۛ۠, reason: contains not printable characters */
    public final void m9427() {
        int i2 = this.f3862;
        int i3 = this.f3863;
        int[] iArr = f14371;
        q12 q12Var = this.f3880;
        if (i2 < i3) {
            int length = iArr.length;
            while (true) {
                char[] cArr = this.f14382;
                char c = cArr[i2];
                if (c >= length || iArr[c] == 0) {
                    i2++;
                    if (i2 >= i3) {
                        break;
                    }
                } else if (c == '\"') {
                    int i4 = this.f3862;
                    q12Var.m8298(cArr, i4, i2 - i4);
                    this.f3862 = i2 + 1;
                    return;
                }
            }
        }
        char[] cArr2 = this.f14382;
        int i5 = this.f3862;
        int i6 = i2 - i5;
        q12Var.f11945 = null;
        q12Var.f11947 = -1;
        q12Var.f11940 = 0;
        q12Var.f11942 = null;
        q12Var.f11937 = null;
        if (q12Var.f11939) {
            q12Var.m8301();
        } else if (q12Var.f11944 == null) {
            q12Var.f11944 = q12Var.m8302(i6);
        }
        q12Var.f11943 = 0;
        q12Var.f11941 = 0;
        if (q12Var.f11947 >= 0) {
            q12Var.m8293(i6);
        }
        q12Var.f11942 = null;
        q12Var.f11937 = null;
        char[] cArr3 = q12Var.f11944;
        int length2 = cArr3.length;
        int i7 = q12Var.f11941;
        int i8 = length2 - i7;
        if (i8 >= i6) {
            System.arraycopy(cArr2, i5, cArr3, i7, i6);
            q12Var.f11941 += i6;
        } else {
            int i9 = q12Var.f11943 + i7 + i6;
            if (i9 < 0) {
                i9 = Integer.MAX_VALUE;
            }
            q12Var.m8291(i9);
            if (i8 > 0) {
                System.arraycopy(cArr2, i5, cArr3, q12Var.f11941, i8);
                i5 += i8;
                i6 -= i8;
            }
            do {
                q12Var.m8295();
                int min = Math.min(q12Var.f11944.length, i6);
                System.arraycopy(cArr2, i5, q12Var.f11944, 0, min);
                q12Var.f11941 += min;
                i5 += min;
                i6 -= min;
            } while (i6 > 0);
        }
        this.f3862 = i2;
        char[] m8300 = q12Var.m8300();
        int i10 = q12Var.f11941;
        int length3 = iArr.length;
        while (true) {
            if (this.f3862 >= this.f3863 && !m9429()) {
                o61 o61Var = o61.O;
                m4111(": was expecting closing quote for a string value");
                throw null;
            }
            char[] cArr4 = this.f14382;
            int i11 = this.f3862;
            this.f3862 = i11 + 1;
            char c2 = cArr4[i11];
            if (c2 < length3 && iArr[c2] != 0) {
                if (c2 == '\"') {
                    q12Var.f11941 = i10;
                    return;
                } else if (c2 == '\\') {
                    c2 = mo4093();
                } else if (c2 < ' ') {
                    m4098(c2, "string value");
                }
            }
            if (i10 >= m8300.length) {
                m8300 = q12Var.m8299();
                i10 = 0;
            }
            m8300[i10] = c2;
            i10++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        if (r9 != 44) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        if (r8.f3882.m6682() != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if ((r0 & i.u12.f14377) == 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        r8.f3862--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return i.o61.f10569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0048, code lost:
    
        if (r8.f3882.m6683() != false) goto L25;
     */
    /* renamed from: ۦۛۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o61 m9428(int i2) {
        String str;
        double d;
        int i3 = this.f5415;
        if (i2 != 39) {
            int i4 = f14376;
            if (i2 == 73) {
                str = "Infinity";
                m9421(1, "Infinity");
                if ((i3 & i4) == 0) {
                    m4109("Non-standard token 'Infinity': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
                    throw null;
                }
                d = Double.POSITIVE_INFINITY;
            } else if (i2 == 78) {
                str = "NaN";
                m9421(1, "NaN");
                if ((i3 & i4) == 0) {
                    m4109("Non-standard token 'NaN': enable `JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS` to allow");
                    throw null;
                }
                d = Double.NaN;
            } else if (i2 != 93) {
                if (i2 == 43) {
                    if (this.f3862 >= this.f3863 && !m9429()) {
                        m4104(o61.O);
                        throw null;
                    }
                    char[] cArr = this.f14382;
                    int i5 = this.f3862;
                    this.f3862 = i5 + 1;
                    return m9430(cArr[i5], false, true);
                }
            }
            return m4113(str, d);
        }
        if ((i3 & f14369) != 0) {
            q12 q12Var = this.f3880;
            char[] m8294 = q12Var.m8294();
            int i6 = q12Var.f11941;
            while (true) {
                if (this.f3862 >= this.f3863 && !m9429()) {
                    o61 o61Var = o61.O;
                    m4111(": was expecting closing quote for a string value");
                    throw null;
                }
                char[] cArr2 = this.f14382;
                int i7 = this.f3862;
                this.f3862 = i7 + 1;
                char c = cArr2[i7];
                if (c <= '\\') {
                    if (c == '\\') {
                        c = mo4093();
                    } else if (c <= '\'') {
                        if (c == '\'') {
                            q12Var.f11941 = i6;
                            return o61.f10576;
                        }
                        if (c < ' ') {
                            m4098(c, "string value");
                        }
                    }
                }
                if (i6 >= m8294.length) {
                    m8294 = q12Var.m8299();
                    i6 = 0;
                }
                m8294[i6] = c;
                i6++;
            }
        }
        if (Character.isJavaIdentifierStart(i2)) {
            m9441(String.valueOf((char) i2), m4099());
            throw null;
        }
        m4107(i2, "expected a valid value ".concat(m4099()));
        throw null;
    }

    /* renamed from: ۦۛۢ, reason: contains not printable characters */
    public final boolean m9429() {
        Reader reader = this.f14383;
        if (reader == null) {
            return false;
        }
        char[] cArr = this.f14382;
        int read = reader.read(cArr, 0, cArr.length);
        if (read <= 0) {
            mo4096();
            if (read != 0) {
                return false;
            }
            jw0.m6368(this.f3863, "Reader returned 0 characters when trying to read ");
            return false;
        }
        int i2 = this.f3863;
        long j = i2;
        this.f3864 += j;
        this.f3885 -= i2;
        this.f14385 -= j;
        this.f3862 = 0;
        this.f3863 = read;
        return true;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* renamed from: ۦۛۤ, reason: contains not printable characters */
    public final i.o61 m9430(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    /* renamed from: ۦۛ۬, reason: contains not printable characters */
    public final void m9431(int i2) {
        if (i2 == 93) {
            m9434();
            if (!this.f3882.m6683()) {
                m4103('}', i2);
                throw null;
            }
            this.f3882 = this.f3882.f7039;
            this.f3865 = o61.f10574;
        }
        if (i2 == 125) {
            m9434();
            if (!this.f3882.m6684()) {
                m4103(']', i2);
                throw null;
            }
            this.f3882 = this.f3882.f7039;
            this.f3865 = o61.f10575;
        }
    }

    /* renamed from: ۦۜ۟, reason: contains not printable characters */
    public final void m9432(int i2) {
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

    /* renamed from: ۦۜ۠, reason: contains not printable characters */
    public final int m9433() {
        char c;
        while (true) {
            if (this.f3862 >= this.f3863 && !m9429()) {
                m4085();
                return -1;
            }
            char[] cArr = this.f14382;
            int i2 = this.f3862;
            int i3 = i2 + 1;
            this.f3862 = i3;
            c = cArr[i2];
            if (c > ' ') {
                if (c == '/') {
                    m9440();
                } else {
                    if (c != '#' || (this.f5415 & f14373) == 0) {
                        break;
                    }
                    m9439();
                }
            } else if (c == ' ') {
                continue;
            } else if (c == '\n') {
                this.f3884++;
                this.f3885 = i3;
            } else if (c == '\r') {
                m9436();
            } else if (c != '\t') {
                m4106(c);
                throw null;
            }
        }
        return c;
    }

    /* renamed from: ۦۜۡ, reason: contains not printable characters */
    public final void m9434() {
        int i2 = this.f3862;
        this.f3879 = this.f3864 + i2;
        this.f3877 = this.f3884;
        this.f3878 = i2 - this.f3885;
    }

    /* renamed from: ۦۜۤ, reason: contains not printable characters */
    public final char m9435(String str) {
        if (this.f3862 >= this.f3863 && !m9429()) {
            m4111(str);
            throw null;
        }
        char[] cArr = this.f14382;
        int i2 = this.f3862;
        this.f3862 = i2 + 1;
        return cArr[i2];
    }

    /* renamed from: ۦۜۦ, reason: contains not printable characters */
    public final void m9436() {
        if (this.f3862 < this.f3863 || m9429()) {
            char[] cArr = this.f14382;
            int i2 = this.f3862;
            if (cArr[i2] == '\n') {
                this.f3862 = i2 + 1;
            }
        }
        this.f3884++;
        this.f3885 = this.f3862;
    }

    /* renamed from: ۦۜۧ, reason: contains not printable characters */
    public final int m9437(boolean z) {
        while (true) {
            if (this.f3862 >= this.f3863 && !m9429()) {
                m4111(" within/between " + this.f3882.m6681() + " entries");
                throw null;
            }
            char[] cArr = this.f14382;
            int i2 = this.f3862;
            int i3 = i2 + 1;
            this.f3862 = i3;
            char c = cArr[i2];
            if (c > ' ') {
                if (c == '/') {
                    m9440();
                } else if (c == '#' && (this.f5415 & f14373) != 0) {
                    m9439();
                } else {
                    if (z) {
                        return c;
                    }
                    if (c != ':') {
                        m4107(c, "was expecting a colon to separate field name and value");
                        throw null;
                    }
                    z = true;
                }
            } else if (c >= ' ') {
                continue;
            } else if (c == '\n') {
                this.f3884++;
                this.f3885 = i3;
            } else if (c == '\r') {
                m9436();
            } else if (c != '\t') {
                m4106(c);
                throw null;
            }
        }
    }

    /* renamed from: ۦۜۨ, reason: contains not printable characters */
    public final int m9438() {
        char c;
        while (true) {
            if (this.f3862 >= this.f3863 && !m9429()) {
                throw new ri2(ab2.AnonymousClass0.m("Unexpected end-of-input within/between ", this.f3882.m6681(), " entries"), this);
            }
            char[] cArr = this.f14382;
            int i2 = this.f3862;
            int i3 = i2 + 1;
            this.f3862 = i3;
            c = cArr[i2];
            if (c > ' ') {
                if (c == '/') {
                    m9440();
                } else {
                    if (c != '#' || (this.f5415 & f14373) == 0) {
                        break;
                    }
                    m9439();
                }
            } else if (c >= ' ') {
                continue;
            } else if (c == '\n') {
                this.f3884++;
                this.f3885 = i3;
            } else if (c == '\r') {
                m9436();
            } else if (c != '\t') {
                m4106(c);
                throw null;
            }
        }
        return c;
    }

    /* renamed from: ۦۜ۫, reason: contains not printable characters */
    public final void m9439() {
        while (true) {
            if (this.f3862 >= this.f3863 && !m9429()) {
                return;
            }
            char[] cArr = this.f14382;
            int i2 = this.f3862;
            int i3 = i2 + 1;
            this.f3862 = i3;
            char c = cArr[i2];
            if (c < ' ') {
                if (c == '\n') {
                    this.f3884++;
                    this.f3885 = i3;
                    return;
                } else if (c == '\r') {
                    m9436();
                    return;
                } else if (c != '\t') {
                    m4106(c);
                    throw null;
                }
            }
        }
    }

    /* renamed from: ۦۜ۬, reason: contains not printable characters */
    public final void m9440() {
        if ((this.f5415 & f14372) == 0) {
            m4107(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
            throw null;
        }
        if (this.f3862 < this.f3863 || m9429()) {
            char[] cArr = this.f14382;
            int i2 = this.f3862;
            this.f3862 = i2 + 1;
            char c = cArr[i2];
            if (c == '/') {
                m9439();
                return;
            }
            if (c != '*') {
                m4107(c, "was expecting either '*' or '/' for a comment");
                throw null;
            }
            while (true) {
                if (this.f3862 >= this.f3863 && !m9429()) {
                    break;
                }
                char[] cArr2 = this.f14382;
                int i3 = this.f3862;
                int i4 = i3 + 1;
                this.f3862 = i4;
                char c2 = cArr2[i3];
                if (c2 <= '*') {
                    if (c2 == '*') {
                        if (i4 >= this.f3863 && !m9429()) {
                            break;
                        }
                        char[] cArr3 = this.f14382;
                        int i5 = this.f3862;
                        if (cArr3[i5] == '/') {
                            this.f3862 = i5 + 1;
                            return;
                        }
                    } else if (c2 >= ' ') {
                        continue;
                    } else if (c2 == '\n') {
                        this.f3884++;
                        this.f3885 = i4;
                    } else if (c2 == '\r') {
                        m9436();
                    } else if (c2 != '\t') {
                        m4106(c2);
                        throw null;
                    }
                }
            }
        }
        m4111(" in a comment");
        throw null;
    }

    /* renamed from: ۦۥۗۗ, reason: contains not printable characters */
    public final void m9441(String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            if (this.f3862 >= this.f3863 && !m9429()) {
                break;
            }
            char c = this.f14382[this.f3862];
            if (!Character.isJavaIdentifierPart(c)) {
                break;
            }
            this.f3862++;
            sb.append(c);
            if (sb.length() >= 256) {
                sb.append("...");
                break;
            }
        }
        throw new ri2("Unrecognized token '" + ((Object) sb) + "': was expecting " + str2, this);
    }
}
