package i;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ox {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final List f10924;

    static {
        try {
            Iterator it = Arrays.asList(new x5()).iterator();
            it.getClass();
            f10924 = ed2.m5121(new cv(new ia(it, 2)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
