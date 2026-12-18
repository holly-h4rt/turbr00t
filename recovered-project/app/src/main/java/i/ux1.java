package i;

import java.util.ArrayList;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ux1 extends fr0 {
    private static final ux1 DEFAULT_INSTANCE;
    private static volatile bu1 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private v21 strings_ = pz1.f11914;

    static {
        ux1 ux1Var = new ux1();
        DEFAULT_INSTANCE = ux1Var;
        fr0.m5434(ux1.class, ux1Var);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static ux1 m9597() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m9598(ux1 ux1Var, Set set) {
        v21 v21Var = ux1Var.strings_;
        pz1 pz1Var = (pz1) v21Var;
        v21 v21Var2 = v21Var;
        if (!pz1Var.f11915) {
            int i2 = pz1Var.f11917;
            pz1 m8290 = pz1Var.m8290(i2 == 0 ? 10 : i2 << 1);
            ux1Var.strings_ = m8290;
            v21Var2 = m8290;
        }
        byte[] bArr = w21.f15530;
        if (v21Var2 instanceof ArrayList) {
            ((ArrayList) v21Var2).ensureCapacity(set.size() + ((pz1) v21Var2).f11917);
        }
        pz1 pz1Var2 = (pz1) v21Var2;
        int i3 = pz1Var2.f11917;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (pz1Var2.f11917 - i3) + " is null.";
                for (int i4 = pz1Var2.f11917 - 1; i4 >= i3; i4--) {
                    pz1Var2.remove(i4);
                }
                jk.m6313(str);
                return;
            }
            pz1Var2.add(obj);
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static tx1 m9599() {
        return (tx1) ((dr0) DEFAULT_INSTANCE.mo5439(5));
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final v21 m9600() {
        return this.strings_;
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
                return new o12(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new ux1();
            case 4:
                return new dr0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                bu1 bu1Var2 = PARSER;
                if (bu1Var2 != null) {
                    return bu1Var2;
                }
                synchronized (ux1.class) {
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
