package i;

import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class mv1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Method f9860;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        methods.getClass();
        int length = methods.length;
        int i2 = 0;
        while (true) {
            method = null;
            if (i2 >= length) {
                break;
            }
            Method method2 = methods[i2];
            if (y21.m9980(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                parameterTypes.getClass();
                if (y21.m9980(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i2++;
        }
        f9860 = method;
        for (int i3 = 0; i3 < length && !y21.m9980(methods[i3].getName(), "getSuppressed"); i3++) {
        }
    }
}
