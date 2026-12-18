package i;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sx1 extends fr0 {
    private static final sx1 DEFAULT_INSTANCE;
    private static volatile bu1 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private hh1 preferences_ = hh1.f6649;

    static {
        sx1 sx1Var = new sx1();
        DEFAULT_INSTANCE = sx1Var;
        fr0.m5434(sx1.class, sx1Var);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static qx1 m9204() {
        return (qx1) ((dr0) DEFAULT_INSTANCE.mo5439(5));
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static hh1 m9205(sx1 sx1Var) {
        hh1 hh1Var = sx1Var.preferences_;
        if (hh1Var.f6650) {
            return hh1Var;
        }
        hh1 m5833 = hh1Var.m5833();
        sx1Var.preferences_ = m5833;
        return m5833;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static sx1 m9206(FileInputStream fileInputStream) {
        sx1 sx1Var = DEFAULT_INSTANCE;
        er erVar = new er(fileInputStream);
        zh0 m10363 = zh0.m10363();
        fr0 m5436 = sx1Var.m5436();
        try {
            oz1 oz1Var = oz1.f11418;
            oz1Var.getClass();
            xb2 m8018 = oz1Var.m8018(m5436.getClass());
            lq lqVar = erVar.f5718;
            if (lqVar == null) {
                lqVar = new lq(erVar);
            }
            m8018.mo8626(m5436, lqVar, m10363);
            m8018.mo8630(m5436);
            if (fr0.m5432(m5436, true)) {
                return (sx1) m5436;
            }
            throw new IOException(new yw2().getMessage());
        } catch (c31 e) {
            if (e.f3549) {
                throw new IOException(e.getMessage(), e);
            }
            throw e;
        } catch (yw2 e2) {
            throw new IOException(e2.getMessage());
        } catch (IOException e3) {
            e = e3;
            if (!(e.getCause() instanceof c31)) {
                throw new IOException(e.getMessage(), e);
            }
            throw ((c31) e.getCause());
        } catch (RuntimeException e4) {
            e = e4;
            if (!(e.getCause() instanceof c31)) {
                throw e;
            }
            throw ((c31) e.getCause());
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Map m9207() {
        return Collections.unmodifiableMap(this.preferences_);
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
                return new o12(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", rx1.f13133});
            case 3:
                return new sx1();
            case 4:
                return new dr0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                bu1 bu1Var2 = PARSER;
                if (bu1Var2 != null) {
                    return bu1Var2;
                }
                synchronized (sx1.class) {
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
}
