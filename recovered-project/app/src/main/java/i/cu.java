package i;

import java.lang.reflect.Method;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class cu {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Method f3851;

    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        } catch (Throwable unused) {
            method = null;
        }
        f3851 = method;
    }
}
