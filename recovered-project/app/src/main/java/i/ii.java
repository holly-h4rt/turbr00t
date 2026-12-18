package i;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ii implements InvocationHandler {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f7270;

    public ii(Object obj) {
        this.f7270 = obj;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        boolean z = obj instanceof ii;
        Object obj2 = this.f7270;
        if (z) {
            obj = ((ii) obj).f7270;
        }
        return obj2.equals(obj);
    }

    public final int hashCode() {
        return this.f7270.hashCode();
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Object obj2 = this.f7270;
        try {
            return Class.forName(method.getDeclaringClass().getName(), true, obj2.getClass().getClassLoader()).getDeclaredMethod(method.getName(), method.getParameterTypes()).invoke(obj2, objArr);
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        } catch (ReflectiveOperationException e2) {
            jk.m6319("Reflection failed for method ", method, e2);
            return null;
        }
    }
}
