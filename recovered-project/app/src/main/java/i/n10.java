package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class n10 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final r20 f9962;

    static {
        String str;
        r20 r20Var;
        int i2 = kl2.f8456;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            e20 e20Var = u70.f14475;
            ts0 ts0Var = vg1.f15251;
            ts0 ts0Var2 = ts0Var.f14236;
            r20Var = ts0Var;
        } else {
            r20Var = m10.f9322;
        }
        f9962 = r20Var;
    }
}
