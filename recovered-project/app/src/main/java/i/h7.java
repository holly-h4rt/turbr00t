package i;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class h7 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ConcurrentHashMap f6497 = new ConcurrentHashMap();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final ConcurrentHashMap f6496 = new ConcurrentHashMap();

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m5736(Class cls, HashMap hashMap, HashMap hashMap2) {
        String m9731;
        String str;
        Class<?> returnType;
        String str2;
        String str3;
        for (Method method : cls.getDeclaredMethods()) {
            if (!method.isBridge()) {
                if (method.isAnnotationPresent(tj2.class)) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    int length = parameterTypes.length;
                    if (length != 1) {
                        StringBuilder sb = new StringBuilder("Method ");
                        sb.append(method);
                        sb.append(" has @Subscribe annotation but requires ");
                        m9731 = vs1.m9731(sb, length, " arguments.  Methods must require a single argument.");
                        jk.m6316(m9731);
                        return;
                    }
                    returnType = parameterTypes[0];
                    str2 = " has @Subscribe annotation on ";
                    if (returnType.isInterface()) {
                        str3 = " which is an interface.  Subscription must be on a concrete class type.";
                        vk0.m9706(method, str2, returnType, str3, "Method ");
                        return;
                    } else if ((method.getModifiers() & 1) == 0) {
                        str3 = " but is not 'public'.";
                        vk0.m9706(method, str2, returnType, str3, "Method ");
                        return;
                    } else {
                        Set set = (Set) hashMap2.get(returnType);
                        if (set == null) {
                            set = new HashSet();
                            hashMap2.put(returnType, set);
                        }
                        set.add(method);
                    }
                } else {
                    if (method.isAnnotationPresent(ny1.class)) {
                        int length2 = method.getParameterTypes().length;
                        if (length2 != 0) {
                            StringBuilder sb2 = new StringBuilder("Method ");
                            sb2.append(method);
                            sb2.append("has @Produce annotation but requires ");
                            m9731 = vs1.m9731(sb2, length2, " arguments.  Methods must require zero arguments.");
                            jk.m6316(m9731);
                            return;
                        }
                        if (method.getReturnType() != Void.class) {
                            returnType = method.getReturnType();
                            str2 = " has @Produce annotation on ";
                            if (returnType.isInterface()) {
                                str3 = " which is an interface.  Producers must return a concrete class type.";
                                vk0.m9706(method, str2, returnType, str3, "Method ");
                                return;
                            } else if (returnType.equals(Void.TYPE)) {
                                str = " has @Produce annotation but has no return type.";
                            } else if ((method.getModifiers() & 1) == 0) {
                                str3 = " but is not 'public'.";
                                vk0.m9706(method, str2, returnType, str3, "Method ");
                                return;
                            } else {
                                if (hashMap.containsKey(returnType)) {
                                    jw0.m6366(returnType, "Producer for type ", " has already been registered.");
                                    return;
                                }
                                hashMap.put(returnType, method);
                            }
                        } else {
                            str = " has a return type of void.  Must declare a non-void type.";
                        }
                        jw0.m6366(method, "Method ", str);
                        return;
                    }
                    continue;
                }
            }
        }
        f6497.put(cls, hashMap);
        f6496.put(cls, hashMap2);
    }
}
