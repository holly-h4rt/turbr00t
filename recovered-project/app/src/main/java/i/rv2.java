package i;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import java.util.Currency;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class rv2 {
    public static final gv2 O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final gv2 f13091;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final gv2 f13092;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final gv2 f13093;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final pv2 f13094;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final hv2 f13095;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final pu2 f13096;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final pv2 f13097;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final gv2 f13098;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final gv2 f13099;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final hv2 f13100;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final hv2 f13101;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final hv2 f13102;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final gv2 f13103;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final gv2 f13104;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final hv2 f13105;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final gv2 f13106;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final kv2 f13109;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final gv2 f13110;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final gv2 f13111;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final gv2 f13112;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final gv2 f13113;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static final sg0 f13114;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final gv2 f13115;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final vq1 f13116;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final gv2 f13117;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final gv2 f13118;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final gv2 f13108 = new gv2(Class.class, new wu2().m6635(), 0);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final gv2 f13107 = new gv2(BitSet.class, new fv2().m6635(), 0);

    static {
        jv2 jv2Var = new jv2();
        f13109 = new kv2();
        f13102 = new hv2(Boolean.TYPE, Boolean.class, jv2Var);
        f13100 = new hv2(Byte.TYPE, Byte.class, new lv2());
        f13101 = new hv2(Short.TYPE, Short.class, new mv2());
        f13105 = new hv2(Integer.TYPE, Integer.class, new nv2());
        f13106 = new gv2(AtomicInteger.class, new ov2().m6635(), 0);
        f13103 = new gv2(AtomicBoolean.class, new mu2().m6635(), 0);
        f13104 = new gv2(AtomicIntegerArray.class, new nu2().m6635(), 0);
        f13096 = new pu2();
        new qu2();
        new pv2(false, 1);
        f13097 = new pv2(true, 1);
        new pv2(false, 0);
        f13094 = new pv2(true, 0);
        f13095 = new hv2(Character.TYPE, Character.class, new ru2());
        su2 su2Var = new su2();
        f13099 = new gv2(BigDecimal.class, new tu2(), 0);
        f13098 = new gv2(BigInteger.class, new uu2(), 0);
        f13091 = new gv2(r71.class, new vu2(), 0);
        f13092 = new gv2(String.class, su2Var, 0);
        f13093 = new gv2(StringBuilder.class, new xu2(), 0);
        f13117 = new gv2(StringBuffer.class, new yu2(), 0);
        f13118 = new gv2(URL.class, new zu2(), 0);
        f13112 = new gv2(URI.class, new av2(), 0);
        f13110 = new gv2(InetAddress.class, new bv2(), 1);
        f13111 = new gv2(UUID.class, new cv2(), 0);
        f13115 = new gv2(Currency.class, new dv2().m6635(), 0);
        f13116 = new vq1(new t41(new String[]{"year", "month", "dayOfMonth", "hourOfDay", "minute", "second"}, 8), 1);
        f13113 = new gv2(Locale.class, new ev2(), 0);
        O = new gv2(q51.class, s51.f13363, 1);
        f13114 = tg0.f14059;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m8922(long j) {
        int i2 = (int) j;
        if (i2 == j) {
            return i2;
        }
        jk.m6316(f30.m5270(j, "Too big for an int: "));
        return 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8923(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }
}
