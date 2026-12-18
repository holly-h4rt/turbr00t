package i;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class o81 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final HashMap f10608 = new HashMap();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final HashMap f10607 = new HashMap();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m7632(Class cls) {
        int i2;
        Constructor<?> constructor;
        boolean z;
        HashMap hashMap = f10608;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        if (cls.getCanonicalName() != null) {
            int i3 = 0;
            ArrayList arrayList = null;
            try {
                Package r5 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r5 != null ? r5.getName() : "";
                name.getClass();
                if (name.length() != 0) {
                    canonicalName.getClass();
                    canonicalName = canonicalName.substring(name.length() + 1);
                }
                canonicalName.getClass();
                String concat = jj2.m6308(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    concat = name + "." + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(cls);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e) {
                jw0.m6359(e);
                return 0;
            }
            HashMap hashMap2 = f10607;
            if (constructor != null) {
                hashMap2.put(cls, qe3.m8502(constructor));
            } else {
                vq vqVar = vq.f15394;
                HashMap hashMap3 = vqVar.f15395;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                hashMap3.put(cls, Boolean.FALSE);
                                z = false;
                                break;
                            }
                            if (((js1) declaredMethods[i4].getAnnotation(js1.class)) != null) {
                                vqVar.m9729(cls, declaredMethods);
                                z = true;
                                break;
                            }
                            i4++;
                        }
                    } catch (NoClassDefFoundError e2) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
                    }
                }
                if (!z) {
                    Class superclass = cls.getSuperclass();
                    if (superclass != null && j81.class.isAssignableFrom(superclass)) {
                        if (m7632(superclass) != 1) {
                            Object obj = hashMap2.get(superclass);
                            obj.getClass();
                            arrayList = new ArrayList((Collection) obj);
                        }
                    }
                    Class<?>[] interfaces = cls.getInterfaces();
                    interfaces.getClass();
                    int length2 = interfaces.length;
                    while (true) {
                        if (i3 < length2) {
                            Class<?> cls2 = interfaces[i3];
                            if (cls2 != null && j81.class.isAssignableFrom(cls2)) {
                                if (m7632(cls2) == 1) {
                                    break;
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj2 = hashMap2.get(cls2);
                                obj2.getClass();
                                arrayList.addAll((Collection) obj2);
                            }
                            i3++;
                        } else if (arrayList != null) {
                            hashMap2.put(cls, arrayList);
                        }
                    }
                }
            }
            i2 = 2;
            hashMap.put(cls, Integer.valueOf(i2));
            return i2;
        }
        i2 = 1;
        hashMap.put(cls, Integer.valueOf(i2));
        return i2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m7633(Constructor constructor, j81 j81Var) {
        try {
            constructor.newInstance(j81Var).getClass();
            throw new ClassCastException();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }
}
