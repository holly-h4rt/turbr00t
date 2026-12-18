package i;

import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.LinkedList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class cu1 extends f61 {

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static final BigDecimal f3853;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static final BigDecimal f3854;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public static final BigDecimal f3855;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static final BigDecimal f3856;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static final BigInteger f3857;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static final byte[] f3858 = new byte[0];

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public static final BigInteger f3859;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static final BigInteger f3860;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static final BigInteger f3861;
    public char[] O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f3862;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f3863;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public long f3864;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public o61 f3865;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f3866;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final g01 f3867;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public BigDecimal f3868;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public double f3869;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public BigInteger f3870;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f3871;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f3872;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public pl f3873;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public byte[] f3874;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public long f3875;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public float f3876;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public int f3877;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public int f3878;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public long f3879;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final q12 f3880;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f3881;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public i61 f3882;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public o61 f3883;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f3884;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f3885;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public int f3886;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public boolean f3887;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public String f3888;

    static {
        BigInteger valueOf = BigInteger.valueOf(-2147483648L);
        f3857 = valueOf;
        BigInteger valueOf2 = BigInteger.valueOf(2147483647L);
        f3861 = valueOf2;
        BigInteger valueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        f3859 = valueOf3;
        BigInteger valueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        f3860 = valueOf4;
        f3855 = new BigDecimal(valueOf3);
        f3853 = new BigDecimal(valueOf4);
        f3854 = new BigDecimal(valueOf);
        f3856 = new BigDecimal(valueOf2);
    }

    public cu1(g01 g01Var, int i2) {
        this.f5415 = i2;
        this.f3884 = 1;
        this.f3877 = 1;
        this.f3871 = 0;
        this.f3867 = g01Var;
        this.f3880 = new q12(g01Var.f5848, g01Var.f5847);
        this.f3882 = new i61(null, 0, e61.STRICT_DUPLICATE_DETECTION.m5080(i2) ? new p7(this) : null, 0, 1, 0);
    }

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public static final String m4075(int i2) {
        StringBuilder sb;
        char c = (char) i2;
        if (Character.isISOControl(c)) {
            return f30.m5269(i2, "(CTRL-CHAR, code ", ")");
        }
        if (i2 > 255) {
            sb = new StringBuilder("'");
            sb.append(c);
            sb.append("' (code ");
            sb.append(i2);
            sb.append(" / 0x");
            sb.append(Integer.toHexString(i2));
        } else {
            sb = new StringBuilder("'");
            sb.append(c);
            sb.append("' (code ");
            sb.append(i2);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: ۦۚۙ, reason: contains not printable characters */
    public static int[] m4076(int i2, int[] iArr) {
        return iArr == null ? new int[i2] : Arrays.copyOf(iArr, iArr.length + i2);
    }

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public static String m4077(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[number with %d characters]", Integer.valueOf(length));
    }

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public static String m4078(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[Integer with %d digits]", Integer.valueOf(length));
    }

    /* renamed from: ۦۛۧ, reason: contains not printable characters */
    public static IllegalArgumentException m4079(hg hgVar, int i2, int i3, String str) {
        StringBuilder sb;
        String sb2;
        if (i2 <= 32) {
            sb2 = String.format("Illegal white space character (code 0x%s) as character #%d of 4-char base64 unit: can only used between units", Integer.toHexString(i2), Integer.valueOf(i3 + 1));
        } else if (i2 == hgVar.f6624) {
            sb2 = "Unexpected padding character ('" + hgVar.f6624 + "') as character #" + (i3 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else {
            if (!Character.isDefined(i2) || Character.isISOControl(i2)) {
                sb = new StringBuilder("Illegal character (code 0x");
            } else {
                sb = new StringBuilder("Illegal character '");
                sb.append((char) i2);
                sb.append("' (code 0x");
            }
            sb.append(Integer.toHexString(i2));
            sb.append(") in base64 content");
            sb2 = sb.toString();
        }
        if (str != null) {
            sb2 = f30.m5296(sb2, ": ", str);
        }
        return new IllegalArgumentException(sb2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3866) {
            return;
        }
        this.f3862 = Math.max(this.f3862, this.f3863);
        this.f3866 = true;
        try {
            mo4096();
        } finally {
            mo4108();
        }
    }

    @Override // i.f61
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final double mo4080() {
        double m4088;
        int i2 = this.f3871;
        if ((i2 & 8) == 0) {
            if (i2 == 0) {
                m4110(8);
            }
            int i3 = this.f3871;
            if ((i3 & 8) == 0) {
                if ((i3 & 16) != 0) {
                    if (this.f3888 == null) {
                        m4088 = m4094().doubleValue();
                        this.f3869 = m4088;
                        this.f3871 |= 8;
                    }
                    m4088 = m4087();
                    this.f3869 = m4088;
                    this.f3871 |= 8;
                } else if ((i3 & 4) != 0) {
                    if (this.f3888 == null) {
                        m4088 = m4091().doubleValue();
                        this.f3869 = m4088;
                        this.f3871 |= 8;
                    }
                    m4088 = m4087();
                    this.f3869 = m4088;
                    this.f3871 |= 8;
                } else {
                    if ((i3 & 2) != 0) {
                        m4088 = this.f3875;
                    } else if ((i3 & 1) != 0) {
                        m4088 = this.f3872;
                    } else {
                        if ((i3 & 32) == 0) {
                            x43.m9876();
                            throw null;
                        }
                        if (this.f3888 == null) {
                            m4088 = m4088();
                        }
                        m4088 = m4087();
                    }
                    this.f3869 = m4088;
                    this.f3871 |= 8;
                }
            }
        }
        return m4087();
    }

    @Override // i.f61
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String mo4081() {
        i61 i61Var;
        o61 o61Var = this.f3865;
        return ((o61Var == o61.f10581 || o61Var == o61.f10573) && (i61Var = this.f3882.f7039) != null) ? i61Var.f7041 : this.f3882.f7041;
    }

    @Override // i.f61
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final float mo4082() {
        float m4087;
        int i2 = this.f3871;
        if ((i2 & 32) == 0) {
            if (i2 == 0) {
                m4110(32);
            }
            int i3 = this.f3871;
            if ((i3 & 32) == 0) {
                if ((i3 & 16) != 0) {
                    if (this.f3888 == null) {
                        m4087 = m4094().floatValue();
                        this.f3876 = m4087;
                        this.f3871 |= 32;
                    }
                    m4087 = m4088();
                    this.f3876 = m4087;
                    this.f3871 |= 32;
                } else if ((i3 & 4) != 0) {
                    if (this.f3888 == null) {
                        m4087 = m4091().floatValue();
                        this.f3876 = m4087;
                        this.f3871 |= 32;
                    }
                    m4087 = m4088();
                    this.f3876 = m4087;
                    this.f3871 |= 32;
                } else {
                    if ((i3 & 2) != 0) {
                        m4087 = (float) this.f3875;
                    } else if ((i3 & 1) != 0) {
                        m4087 = this.f3872;
                    } else {
                        if ((i3 & 8) == 0) {
                            x43.m9876();
                            throw null;
                        }
                        if (this.f3888 == null) {
                            m4087 = (float) m4087();
                        }
                        m4087 = m4088();
                    }
                    this.f3876 = m4087;
                    this.f3871 |= 32;
                }
            }
        }
        return m4088();
    }

    @Override // i.f61
    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final long mo4083() {
        long longValue;
        int i2 = this.f3871;
        if ((i2 & 2) == 0) {
            if (i2 == 0) {
                m4110(2);
            }
            int i3 = this.f3871;
            if ((i3 & 2) == 0) {
                if ((i3 & 1) == 0) {
                    if ((i3 & 4) != 0) {
                        BigInteger m4091 = m4091();
                        if (f3859.compareTo(m4091) <= 0 && f3860.compareTo(m4091) >= 0) {
                            longValue = m4091.longValue();
                        }
                        m4115(mo5314());
                        throw null;
                    }
                    if ((i3 & 8) != 0) {
                        double m4087 = m4087();
                        if (m4087 >= -9.223372036854776E18d && m4087 <= 9.223372036854776E18d) {
                            longValue = (long) m4087;
                        }
                        m4115(mo5314());
                        throw null;
                    }
                    if ((i3 & 16) == 0) {
                        x43.m9876();
                        throw null;
                    }
                    BigDecimal m4094 = m4094();
                    if (f3855.compareTo(m4094) <= 0 && f3853.compareTo(m4094) >= 0) {
                        longValue = m4094.longValue();
                    }
                    m4115(mo5314());
                    throw null;
                }
                longValue = this.f3872;
                this.f3875 = longValue;
                this.f3871 |= 2;
            }
        }
        return this.f3875;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if ((r3.f3871 & 1) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        m4101();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r1 == 0) goto L18;
     */
    @Override // i.f61
    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo4084() {
        int i2 = this.f3871;
        int i3 = i2 & 1;
        if (i3 == 0) {
            if (i2 == 0) {
                if (this.f3866) {
                    m4109("Internal error: _parseNumericValue called when parser instance closed");
                    throw null;
                }
                if (this.f3865 == o61.O && this.f3886 <= 9) {
                    int m8303 = this.f3880.m8303(this.f3887);
                    this.f3872 = m8303;
                    this.f3871 = 1;
                    return m8303;
                }
                m4110(1);
            }
        }
        return this.f3872;
    }

    /* renamed from: ۦۙۗ, reason: contains not printable characters */
    public final void m4085() {
        if (this.f3882.m6682()) {
            return;
        }
        String str = this.f3882.m6683() ? "Array" : "Object";
        i61 i61Var = this.f3882;
        m4111(": expected close marker for " + str + " (start marker at " + new z51(m4097(), -1L, -1L, i61Var.f7042, i61Var.f7040) + ")");
        throw null;
    }

    /* renamed from: ۦۙۘ, reason: contains not printable characters */
    public final void m4086(char c) {
        e61 e61Var = e61.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER;
        int i2 = this.f5415;
        if (e61Var.m5080(i2)) {
            return;
        }
        if (c == '\'' && e61.ALLOW_SINGLE_QUOTES.m5080(i2)) {
            return;
        }
        m4109("Unrecognized character escape ".concat(m4075(c)));
        throw null;
    }

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public final double m4087() {
        double parseDouble;
        String str = this.f3888;
        if (str != null) {
            try {
                boolean m5080 = si2.USE_FAST_DOUBLE_PARSER.f13495.m5080(this.f5415);
                String str2 = tq1.f14224;
                if (m5080) {
                    m41 m41Var = n41.f9991;
                    parseDouble = Double.longBitsToDouble(n41.f9991.m10277(str.length(), str));
                } else {
                    parseDouble = Double.parseDouble(str);
                }
                this.f3869 = parseDouble;
                this.f3888 = null;
            } catch (NumberFormatException e) {
                ao1.m3534(m4077(this.f3888), this, e);
                return 0.0d;
            }
        }
        return this.f3869;
    }

    /* renamed from: ۦۙۚ, reason: contains not printable characters */
    public final float m4088() {
        float parseFloat;
        String str = this.f3888;
        if (str != null) {
            try {
                boolean m5080 = si2.USE_FAST_DOUBLE_PARSER.f13495.m5080(this.f5415);
                String str2 = tq1.f14224;
                if (m5080) {
                    m41 m41Var = o41.f10533;
                    parseFloat = Float.intBitsToFloat((int) o41.f10533.m10277(str.length(), str));
                } else {
                    parseFloat = Float.parseFloat(str);
                }
                this.f3876 = parseFloat;
                this.f3888 = null;
            } catch (NumberFormatException e) {
                ao1.m3534(m4077(this.f3888), this, e);
                return 0.0f;
            }
        }
        return this.f3876;
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public final int m4089(hg hgVar, char c, int i2) {
        if (c != '\\') {
            throw m4079(hgVar, c, i2, null);
        }
        char mo4093 = mo4093();
        if (mo4093 <= ' ' && i2 == 0) {
            return -1;
        }
        int m5826 = hgVar.m5826(mo4093);
        if (m5826 >= 0 || (m5826 == -2 && i2 >= 2)) {
            return m5826;
        }
        throw m4079(hgVar, mo4093, i2, null);
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final int m4090(hg hgVar, int i2, int i3) {
        if (i2 != 92) {
            throw m4079(hgVar, i2, i3, null);
        }
        char mo4093 = mo4093();
        if (mo4093 <= ' ' && i3 == 0) {
            return -1;
        }
        int m5823 = hgVar.m5823(mo4093);
        if (m5823 >= 0 || m5823 == -2) {
            return m5823;
        }
        throw m4079(hgVar, mo4093, i3, null);
    }

    /* renamed from: ۦۙ۟, reason: contains not printable characters */
    public final BigInteger m4091() {
        BigInteger bigInteger = this.f3870;
        if (bigInteger != null) {
            return bigInteger;
        }
        String str = this.f3888;
        if (str != null) {
            try {
                BigInteger m9378 = tq1.m9378(str, si2.USE_FAST_BIG_NUMBER_PARSER.f13495.m5080(this.f5415));
                this.f3870 = m9378;
                this.f3888 = null;
                return m9378;
            } catch (NumberFormatException e) {
                ao1.m3534(m4077(this.f3888), this, e);
            }
        } else {
            jk.m6318("cannot get BigInteger from current parser state");
        }
        return null;
    }

    /* renamed from: ۦۙ۠, reason: contains not printable characters */
    public final pl m4092() {
        pl plVar = this.f3873;
        if (plVar == null) {
            this.f3873 = new pl();
        } else {
            plVar.f11734 = 0;
            plVar.f11735 = 0;
            LinkedList linkedList = plVar.f11733;
            if (!linkedList.isEmpty()) {
                linkedList.clear();
            }
        }
        return this.f3873;
    }

    /* renamed from: ۦۙۡ, reason: contains not printable characters */
    public abstract char mo4093();

    /* renamed from: ۦۙۢ, reason: contains not printable characters */
    public final BigDecimal m4094() {
        BigDecimal bigDecimal = this.f3868;
        if (bigDecimal != null) {
            return bigDecimal;
        }
        String str = this.f3888;
        if (str != null) {
            try {
                BigDecimal m9379 = tq1.m9379(str, si2.USE_FAST_BIG_NUMBER_PARSER.f13495.m5080(this.f5415));
                this.f3868 = m9379;
                this.f3888 = null;
                return m9379;
            } catch (NumberFormatException e) {
                ao1.m3534(m4077(this.f3888), this, e);
            }
        } else {
            jk.m6318("cannot get BigDecimal from current parser state");
        }
        return null;
    }

    @Override // i.f61
    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public final cu1 mo4095() {
        o61 o61Var = this.f3865;
        if (o61Var != o61.f10581 && o61Var != o61.f10573) {
            return this;
        }
        int i2 = 1;
        while (true) {
            o61 mo5318 = mo5318();
            if (mo5318 == null) {
                m4085();
                return this;
            }
            if (mo5318.f10582) {
                i2++;
            } else if (mo5318.f10583) {
                i2--;
                if (i2 == 0) {
                    return this;
                }
            } else if (mo5318 == o61.f10580) {
                hb1.m5791(f30.m5288("Not enough content available for `skipChildren()`: non-blocking parser? (", getClass().getName(), ")"), this);
                return null;
            }
        }
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public abstract void mo4096();

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public final ww m4097() {
        return e61.INCLUDE_SOURCE_IN_LOCATION.m5080(this.f5415) ? this.f3867.f5855 : ww.f15919;
    }

    /* renamed from: ۦۚۖ, reason: contains not printable characters */
    public final void m4098(int i2, String str) {
        if (!e61.ALLOW_UNQUOTED_CONTROL_CHARS.m5080(this.f5415) || i2 > 32) {
            m4109("Illegal unquoted character (" + m4075((char) i2) + "): has to be escaped using backslash to be included in " + str);
            throw null;
        }
    }

    /* renamed from: ۦۚۗ, reason: contains not printable characters */
    public final String m4099() {
        return e61.ALLOW_NON_NUMERIC_NUMBERS.m5080(this.f5415) ? "(JSON String, Number (or 'NaN'/'INF'/'+INF'), Array, Object or token 'null', 'true' or 'false')" : "(JSON String, Number, Array, Object or token 'null', 'true' or 'false')";
    }

    /* renamed from: ۦۚۘ, reason: contains not printable characters */
    public final void m4100(int i2, int i3) {
        i61 i61Var = this.f3882;
        i61 i61Var2 = i61Var.f7038;
        if (i61Var2 == null) {
            int i4 = i61Var.f8821 + 1;
            p7 p7Var = i61Var.f7037;
            i61Var2 = new i61(i61Var, i4, p7Var != null ? new p7((Closeable) p7Var.f11547) : null, 2, i2, i3);
            i61Var.f7038 = i61Var2;
        } else {
            i61Var2.f8820 = 2;
            i61Var2.f8819 = -1;
            i61Var2.f7042 = i2;
            i61Var2.f7040 = i3;
            i61Var2.f7041 = null;
            p7 p7Var2 = i61Var2.f7037;
            if (p7Var2 != null) {
                p7Var2.f11549 = null;
                p7Var2.f11548 = null;
                p7Var2.f11545 = null;
            }
        }
        this.f3882 = i61Var2;
        int i5 = i61Var2.f8821;
        if (i5 > 1000) {
            throw new IOException(String.format("Depth (%d) exceeds the maximum allowed nesting depth (%d)", Integer.valueOf(i5), 1000));
        }
    }

    /* renamed from: ۦۚۚ, reason: contains not printable characters */
    public final void m4101() {
        int intValue;
        int i2 = this.f3871;
        if ((i2 & 2) != 0) {
            long j = this.f3875;
            int i3 = (int) j;
            if (i3 != j) {
                throw new ri2(String.format("Numeric value (%s) out of range of int (%d - %s)", m4078(mo5314()), Integer.MIN_VALUE, Integer.MAX_VALUE), this);
            }
            this.f3872 = i3;
        } else {
            if ((i2 & 4) != 0) {
                BigInteger m4091 = m4091();
                if (f3857.compareTo(m4091) > 0 || f3861.compareTo(m4091) < 0) {
                    throw new ri2(String.format("Numeric value (%s) out of range of int (%d - %s)", m4078(mo5314()), Integer.MIN_VALUE, Integer.MAX_VALUE), this);
                }
                intValue = m4091.intValue();
            } else if ((i2 & 8) != 0) {
                double m4087 = m4087();
                if (m4087 < -2.147483648E9d || m4087 > 2.147483647E9d) {
                    throw new ri2(String.format("Numeric value (%s) out of range of int (%d - %s)", m4078(mo5314()), Integer.MIN_VALUE, Integer.MAX_VALUE), this);
                }
                intValue = (int) m4087;
            } else {
                if ((i2 & 16) == 0) {
                    x43.m9876();
                    throw null;
                }
                BigDecimal m4094 = m4094();
                if (f3854.compareTo(m4094) > 0 || f3856.compareTo(m4094) < 0) {
                    throw new ri2(String.format("Numeric value (%s) out of range of int (%d - %s)", m4078(mo5314()), Integer.MIN_VALUE, Integer.MAX_VALUE), this);
                }
                intValue = m4094.intValue();
            }
            this.f3872 = intValue;
        }
        this.f3871 |= 1;
    }

    /* renamed from: ۦۚۛ, reason: contains not printable characters */
    public final void m4102(int i2, int i3) {
        i61 i61Var = this.f3882;
        i61 i61Var2 = i61Var.f7038;
        if (i61Var2 == null) {
            int i4 = i61Var.f8821 + 1;
            p7 p7Var = i61Var.f7037;
            i61Var2 = new i61(i61Var, i4, p7Var != null ? new p7((Closeable) p7Var.f11547) : null, 1, i2, i3);
            i61Var.f7038 = i61Var2;
        } else {
            i61Var2.f8820 = 1;
            i61Var2.f8819 = -1;
            i61Var2.f7042 = i2;
            i61Var2.f7040 = i3;
            i61Var2.f7041 = null;
            p7 p7Var2 = i61Var2.f7037;
            if (p7Var2 != null) {
                p7Var2.f11549 = null;
                p7Var2.f11548 = null;
                p7Var2.f11545 = null;
            }
        }
        this.f3882 = i61Var2;
        int i5 = i61Var2.f8821;
        if (i5 > 1000) {
            throw new IOException(String.format("Depth (%d) exceeds the maximum allowed nesting depth (%d)", Integer.valueOf(i5), 1000));
        }
    }

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public final void m4103(char c, int i2) {
        i61 i61Var = this.f3882;
        m4109(String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", Character.valueOf((char) i2), Character.valueOf(c), i61Var.m6681(), new z51(m4097(), -1L, -1L, i61Var.f7042, i61Var.f7040)));
        throw null;
    }

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public final void m4104(o61 o61Var) {
        m4111(o61Var != o61.f10576 ? (o61Var == o61.O || o61Var == o61.f10577) ? " in a Number value" : " in a value" : " in a String value");
        throw null;
    }

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public final void m4105(int i2, String str) {
        m4109(f30.m5288("Unexpected character (", m4075(i2), ") in numeric value") + ": " + str);
        throw null;
    }

    /* renamed from: ۦۚۡ, reason: contains not printable characters */
    public final void m4106(int i2) {
        m4109("Illegal character (" + m4075((char) i2) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
        throw null;
    }

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public final void m4107(int i2, String str) {
        if (i2 < 0) {
            m4112();
            throw null;
        }
        m4109(f30.m5288("Unexpected character (", m4075(i2), ")") + ": " + str);
        throw null;
    }

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public void mo4108() {
        q12 q12Var = this.f3880;
        q12Var.f11947 = -1;
        q12Var.f11941 = 0;
        q12Var.f11940 = 0;
        q12Var.f11945 = null;
        q12Var.f11937 = null;
        if (q12Var.f11939) {
            q12Var.m8301();
        }
        bl blVar = q12Var.f11946;
        char[] cArr = q12Var.f11944;
        if (cArr != null) {
            q12Var.f11944 = null;
            blVar.f3315.set(2, cArr);
        }
        char[] cArr2 = this.O;
        if (cArr2 != null) {
            this.O = null;
            g01 g01Var = this.f3867;
            char[] cArr3 = g01Var.f5846;
            if (cArr2 != cArr3 && cArr2.length < cArr3.length) {
                jk.m6316("Trying to release buffer smaller than original");
            } else {
                g01Var.f5846 = null;
                g01Var.f5847.f3315.set(3, cArr2);
            }
        }
    }

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public final void m4109(String str) {
        throw new ri2(str, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a3, code lost:
    
        if (r15 < 0) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4110(int i2) {
        String str;
        long m9377;
        long m93772;
        int i3;
        char[] cArr;
        if (this.f3866) {
            m4109("Internal error: _parseNumericValue called when parser instance closed");
            throw null;
        }
        o61 o61Var = this.f3865;
        o61 o61Var2 = o61.O;
        q12 q12Var = this.f3880;
        if (o61Var == o61Var2) {
            int i4 = this.f3886;
            if (i4 > 9) {
                if (i4 <= 18) {
                    boolean z = this.f3887;
                    int i5 = q12Var.f11947;
                    if (i5 < 0 || (cArr = q12Var.f11945) == null) {
                        char[] cArr2 = q12Var.f11944;
                        int i6 = q12Var.f11941;
                        if (z) {
                            m93772 = tq1.m9377(cArr2, 1, i6 - 1);
                            m9377 = -m93772;
                            if (i4 == 10 || (!this.f3887 ? m9377 > 2147483647L : m9377 < -2147483648L)) {
                                this.f3875 = m9377;
                            } else {
                                i3 = (int) m9377;
                            }
                        } else {
                            m9377 = tq1.m9377(cArr2, 0, i6);
                            if (i4 == 10) {
                            }
                            this.f3875 = m9377;
                        }
                    } else {
                        int i7 = q12Var.f11940;
                        if (z) {
                            m93772 = tq1.m9377(cArr, i5 + 1, i7 - 1);
                            m9377 = -m93772;
                            if (i4 == 10) {
                            }
                            this.f3875 = m9377;
                        } else {
                            m9377 = tq1.m9377(cArr, i5, i7);
                            if (i4 == 10) {
                            }
                            this.f3875 = m9377;
                        }
                    }
                } else {
                    if (i4 == 19) {
                        char[] m8297 = q12Var.m8297();
                        int i8 = q12Var.f11947;
                        if (i8 < 0) {
                            i8 = 0;
                        }
                        if (this.f3887) {
                            i8++;
                            str = tq1.f14225;
                        } else {
                            str = tq1.f14224;
                        }
                        int length = str.length();
                        if (i4 >= length) {
                            if (i4 <= length) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= length) {
                                        break;
                                    }
                                    int charAt = m8297[i8 + i9] - str.charAt(i9);
                                    if (charAt == 0) {
                                        i9++;
                                    }
                                }
                            }
                        }
                        boolean z2 = this.f3887;
                        String str2 = tq1.f14224;
                        long j = 0;
                        for (int i10 = 0; i10 < 19; i10++) {
                            j = (j * 10) + (m8297[i8 + i10] - '0');
                        }
                        if (z2) {
                            j = -j;
                        }
                        this.f3875 = j;
                    }
                    String m8296 = q12Var.m8296();
                    if (i2 == 1) {
                        throw new ri2(String.format("Numeric value (%s) out of range of int (%d - %s)", m4078(m8296), Integer.MIN_VALUE, Integer.MAX_VALUE), this);
                    }
                    if (i2 == 2) {
                        m4115(m8296);
                        throw null;
                    }
                    if (i2 != 8 && i2 != 32) {
                        this.f3870 = null;
                        this.f3888 = m8296;
                        this.f3871 = 4;
                        return;
                    }
                    this.f3888 = m8296;
                }
                this.f3871 = 2;
                return;
            }
            i3 = q12Var.m8303(this.f3887);
            this.f3872 = i3;
            this.f3871 = 1;
            return;
        }
        if (o61Var != o61.f10577) {
            throw new ri2("Current token (" + o61Var + ") not numeric, can not use numeric value accessors", this);
        }
        if (i2 == 16) {
            this.f3868 = null;
            this.f3888 = q12Var.m8296();
            this.f3871 = 16;
            return;
        } else {
            if (i2 == 32) {
                this.f3876 = 0.0f;
                this.f3888 = q12Var.m8296();
                this.f3871 = 32;
                return;
            }
            this.f3869 = 0.0d;
            this.f3888 = q12Var.m8296();
        }
        this.f3871 = 8;
    }

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public final void m4111(String str) {
        throw new ri2("Unexpected end-of-input".concat(str), this);
    }

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public final void m4112() {
        m4111(" in " + this.f3865);
        throw null;
    }

    /* renamed from: ۦۛۥ, reason: contains not printable characters */
    public final o61 m4113(String str, double d) {
        q12 q12Var = this.f3880;
        q12Var.f11945 = null;
        q12Var.f11947 = -1;
        q12Var.f11940 = 0;
        q12Var.m8291(str.length());
        q12Var.f11942 = str;
        q12Var.f11937 = null;
        if (q12Var.f11939) {
            q12Var.m8301();
        }
        q12Var.f11941 = 0;
        this.f3869 = d;
        this.f3871 = 8;
        return o61.f10577;
    }

    /* renamed from: ۦۛۦ, reason: contains not printable characters */
    public final o61 m4114(int i2, int i3, int i4, boolean z) {
        int i5 = i3 + i2 + i4;
        if (i5 > 1000) {
            throw new IOException(String.format("Number length (%d) exceeds the maximum length (%d)", Integer.valueOf(i5), 1000));
        }
        this.f3887 = z;
        this.f3886 = i2;
        this.f3871 = 0;
        return o61.f10577;
    }

    /* renamed from: ۦۛۨ, reason: contains not printable characters */
    public final void m4115(String str) {
        throw new ri2(String.format("Numeric value (%s) out of range of long (%d - %s)", m4078(str), Long.MIN_VALUE, Long.MAX_VALUE), this);
    }

    /* renamed from: ۦۛ۫, reason: contains not printable characters */
    public final o61 m4116(int i2, boolean z) {
        if (i2 > 1000) {
            throw new IOException(String.format("Number length (%d) exceeds the maximum length (%d)", Integer.valueOf(i2), 1000));
        }
        this.f3887 = z;
        this.f3886 = i2;
        this.f3871 = 0;
        return o61.O;
    }
}
