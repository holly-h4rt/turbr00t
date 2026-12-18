package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class x51 extends gr0 {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final int[] f16089 = tp.f14216;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final g01 f16090;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int[] f16091;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f16092;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final boolean f16093;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public nd2 f16094;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final boolean f16095;

    public x51(g01 g01Var, int i2) {
        this.f6284 = i2;
        this.f6285 = new p61(0, null, v51.STRICT_DUPLICATE_DETECTION.m9609(i2) ? new p7(this) : null);
        this.f6286 = v51.WRITE_NUMBERS_AS_STRINGS.m9609(i2);
        this.f16091 = f16089;
        this.f16094 = d20.f4011;
        this.f16090 = g01Var;
        if (v51.ESCAPE_NON_ASCII.m9609(i2)) {
            this.f16092 = 127;
        }
        this.f16093 = v51.WRITE_HEX_UPPER_CASE.m9609(i2);
        this.f16095 = !v51.QUOTE_FIELD_NAMES.m9609(i2);
    }

    /* renamed from: ۦۙۖ, reason: contains not printable characters */
    public final void m9882(String str) {
        w51.m9771("Can not " + str + ", expecting field name (context: " + this.f6285.m6681() + ")");
        throw null;
    }

    /* renamed from: ۦۙۙ, reason: contains not printable characters */
    public final void m9883(int i2, String str) {
        char c;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    d20 d20Var = this.f15573;
                    if (d20Var.f4017) {
                        mo5814(d20Var.f4013);
                        return;
                    }
                    d20Var.f4012.getClass();
                    c = ':';
                    mo5817(c);
                }
                if (i2 != 3) {
                    if (i2 != 5) {
                        x43.m9876();
                        throw null;
                    }
                    m9882(str);
                    throw null;
                }
                nd2 nd2Var = this.f15573.f4015;
                if (nd2Var != null) {
                    mo5813(nd2Var);
                    return;
                }
                return;
            }
            this.f15573.f4012.getClass();
            mo5817(',');
        } else {
            if (!this.f6285.m6683()) {
                if (this.f6285.m6684()) {
                    d20 d20Var2 = this.f15573;
                    d20Var2.f4014.m8757(this, d20Var2.f4016);
                    return;
                }
                return;
            }
            this.f15573.getClass();
        }
        c = ' ';
        mo5817(c);
    }
}
