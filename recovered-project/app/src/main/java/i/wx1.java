package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wx1 extends fr0 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final wx1 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile bu1 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        wx1 wx1Var = new wx1();
        DEFAULT_INSTANCE = wx1Var;
        fr0.m5434(wx1.class, wx1Var);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static void m9843(wx1 wx1Var, boolean z) {
        wx1Var.valueCase_ = 1;
        wx1Var.value_ = Boolean.valueOf(z);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static void m9844(wx1 wx1Var, float f) {
        wx1Var.valueCase_ = 2;
        wx1Var.value_ = Float.valueOf(f);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static void m9845(wx1 wx1Var, int i2) {
        wx1Var.valueCase_ = 3;
        wx1Var.value_ = Integer.valueOf(i2);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m9846(wx1 wx1Var, String str) {
        wx1Var.getClass();
        wx1Var.valueCase_ = 5;
        wx1Var.value_ = str;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m9847(wx1 wx1Var, ux1 ux1Var) {
        wx1Var.getClass();
        wx1Var.value_ = ux1Var;
        wx1Var.valueCase_ = 6;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m9848(wx1 wx1Var, long j) {
        wx1Var.valueCase_ = 4;
        wx1Var.value_ = Long.valueOf(j);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static void m9849(wx1 wx1Var, wl wlVar) {
        wx1Var.getClass();
        wx1Var.valueCase_ = 8;
        wx1Var.value_ = wlVar;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static void m9850(wx1 wx1Var, double d) {
        wx1Var.valueCase_ = 7;
        wx1Var.value_ = Double.valueOf(d);
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static vx1 m9851() {
        return (vx1) ((dr0) DEFAULT_INSTANCE.mo5439(5));
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static wx1 m9852() {
        return DEFAULT_INSTANCE;
    }

    public final ux1 O() {
        return this.valueCase_ == 6 ? (ux1) this.value_ : ux1.m9597();
    }

    /* JADX WARN: Type inference failed for: r2v15, types: [i.bu1, java.lang.Object] */
    @Override // i.fr0
    /* renamed from: ۦۖ۬ */
    public final Object mo5439(int i2) {
        bu1 bu1Var;
        switch (vs1.m9748(i2)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new o12(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", ux1.class});
            case 3:
                return new wx1();
            case 4:
                return new dr0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                bu1 bu1Var2 = PARSER;
                if (bu1Var2 != null) {
                    return bu1Var2;
                }
                synchronized (wx1.class) {
                    bu1 bu1Var3 = PARSER;
                    bu1Var = bu1Var3;
                    if (bu1Var3 == null) {
                        ?? obj = new Object();
                        PARSER = obj;
                        bu1Var = obj;
                    }
                }
                return bu1Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final double m9853() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final float m9854() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final String m9855() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final int m9856() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final int m9857() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final long m9858() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final boolean m9859() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final yl m9860() {
        return this.valueCase_ == 8 ? (yl) this.value_ : yl.f16823;
    }
}
