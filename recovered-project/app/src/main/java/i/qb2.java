package i;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class qb2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final List f12170 = mr.m7318(Application.class, eb2.class);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final List f12169 = qe3.m8502(eb2.class);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final t63 m8395(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (t63) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            jk.m6319("Failed to access ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            jk.m6320("An exception happened in constructor of " + cls, e3.getCause());
            return null;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Constructor m8396(Class cls, List list) {
        list.getClass();
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List m6218 = ja.m6218(parameterTypes);
            if (list.equals(m6218)) {
                return constructor;
            }
            if (list.size() == m6218.size() && m6218.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }
}
