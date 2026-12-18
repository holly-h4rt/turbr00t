package i;

import java.util.Collections;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zh0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final zh0 f17315;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static volatile zh0 f17316;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.zh0, java.lang.Object] */
    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        f17315 = obj;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static zh0 m10363() {
        oz1 oz1Var = oz1.f11418;
        zh0 zh0Var = f17316;
        if (zh0Var == null) {
            synchronized (zh0.class) {
                zh0Var = f17316;
                if (zh0Var == null) {
                    Class cls = yh0.f16756;
                    zh0 zh0Var2 = null;
                    if (cls != null) {
                        try {
                            zh0Var2 = (zh0) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (zh0Var2 == null) {
                        zh0Var2 = f17315;
                    }
                    f17316 = zh0Var2;
                    zh0Var = zh0Var2;
                }
            }
        }
        return zh0Var;
    }
}
