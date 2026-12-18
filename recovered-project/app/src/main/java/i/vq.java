package i;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vq {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final vq f15394 = new vq();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final HashMap f15396 = new HashMap();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final HashMap f15395 = new HashMap();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m9728(HashMap hashMap, uq uqVar, c81 c81Var, Class cls) {
        c81 c81Var2 = (c81) hashMap.get(uqVar);
        if (c81Var2 == null) {
            hashMap.put(uqVar, c81Var);
            return;
        }
        if (c81Var != c81Var2) {
            String name = uqVar.f14807.getName();
            String name2 = cls.getName();
            jk.m6316(zw1.m10438(zw1.m10437("Method ", name, " in ", name2, " already declared with different @OnLifecycleEvent value: previous value "), String.valueOf(c81Var2), ", new value ", String.valueOf(c81Var)));
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final tq m9729(Class cls, Method[] methodArr) {
        int i2;
        String str;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f15396;
        if (superclass != null) {
            tq tqVar = (tq) hashMap2.get(superclass);
            if (tqVar == null) {
                tqVar = m9729(superclass, null);
            }
            hashMap.putAll(tqVar.f14222);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            tq tqVar2 = (tq) hashMap2.get(cls2);
            if (tqVar2 == null) {
                tqVar2 = m9729(cls2, null);
            }
            for (Map.Entry entry : tqVar2.f14222.entrySet()) {
                m9728(hashMap, (uq) entry.getKey(), (c81) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            js1 js1Var = (js1) method.getAnnotation(js1.class);
            if (js1Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                int length = parameterTypes.length;
                if (length <= 0) {
                    i2 = 0;
                } else {
                    if (!k81.class.isAssignableFrom(parameterTypes[0])) {
                        str = "invalid parameter type. Must be one and instanceof LifecycleOwner";
                        jk.m6316(str);
                        return null;
                    }
                    i2 = 1;
                }
                c81 value = js1Var.value();
                if (length > 1) {
                    if (!c81.class.isAssignableFrom(parameterTypes[1])) {
                        str = "invalid parameter type. second arg must be an event";
                    } else if (value == c81.ON_ANY) {
                        i2 = 2;
                    } else {
                        str = "Second arg is supported only for ON_ANY value";
                    }
                    jk.m6316(str);
                    return null;
                }
                if (length > 2) {
                    str = "cannot have more than 2 params";
                    jk.m6316(str);
                    return null;
                }
                m9728(hashMap, new uq(i2, method), value, cls);
                z = true;
            }
        }
        tq tqVar3 = new tq(hashMap);
        hashMap2.put(cls, tqVar3);
        this.f15395.put(cls, Boolean.valueOf(z));
        return tqVar3;
    }
}
