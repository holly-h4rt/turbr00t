package i;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d42 extends ji {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Method f4056 = Class.class.getMethod("isRecord", null);

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final Method f4057 = Class.class.getMethod("getRecordComponents", null);

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final Method f4058;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final Method f4059;

    public d42() {
        Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
        this.f4058 = cls.getMethod("getName", null);
        this.f4059 = cls.getMethod("getType", null);
    }

    @Override // i.ji
    /* renamed from: ۦۖۖ */
    public final String[] mo3908(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f4057.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i2 = 0; i2 < objArr.length; i2++) {
                strArr[i2] = (String) this.f4058.invoke(objArr[i2], null);
            }
            return strArr;
        } catch (ReflectiveOperationException e) {
            jk.m6320("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
            return null;
        }
    }

    @Override // i.ji
    /* renamed from: ۦۖۘ */
    public final Method mo3909(Class cls, Field field) {
        try {
            return cls.getMethod(field.getName(), null);
        } catch (ReflectiveOperationException e) {
            jk.m6320("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
            return null;
        }
    }

    @Override // i.ji
    /* renamed from: ۦۖ۟ */
    public final Constructor mo3910(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f4057.invoke(cls, null);
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i2 = 0; i2 < objArr.length; i2++) {
                clsArr[i2] = (Class) this.f4059.invoke(objArr[i2], null);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e) {
            jk.m6320("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
            return null;
        }
    }

    @Override // i.ji
    /* renamed from: ۦۗۢ */
    public final boolean mo3911(Class cls) {
        try {
            return ((Boolean) this.f4056.invoke(cls, null)).booleanValue();
        } catch (ReflectiveOperationException e) {
            jk.m6320("Unexpected ReflectiveOperationException occurred (Gson 2.14.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
            return false;
        }
    }
}
