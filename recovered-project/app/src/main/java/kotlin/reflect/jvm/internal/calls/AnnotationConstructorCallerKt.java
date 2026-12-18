package kotlin.reflect.jvm.internal.calls;

import i.a42;
import i.al2;
import i.b42;
import i.gi;
import i.ja;
import i.lq0;
import i.lr;
import i.mq0;
import i.nr;
import i.s71;
import i.y21;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;

/* compiled from: RBMods */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001a$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001aI\u0010\u000b\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"transformKotlinToJvm", "", "expectedType", "Ljava/lang/Class;", "throwIllegalArgumentType", "", "index", "", "name", "", "expectedJvmType", "createAnnotationInstance", "T", "annotationClass", "values", "", "methods", "", "Ljava/lang/reflect/Method;", "(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;", "kotlin-reflection", "hashCode", "toString"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AnnotationConstructorCallerKt {
    public static final <T> T createAnnotationInstance(Class<T> cls, Map<String, ? extends Object> map, List<Method> list) {
        cls.getClass();
        map.getClass();
        list.getClass();
        al2 al2Var = new al2(new lq0(map) { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$$Lambda$0
            private final Map arg$0;

            {
                this.arg$0 = map;
            }

            @Override // i.lq0
            public Object invoke() {
                int createAnnotationInstance$lambda$2;
                createAnnotationInstance$lambda$2 = AnnotationConstructorCallerKt.createAnnotationInstance$lambda$2(this.arg$0);
                return Integer.valueOf(createAnnotationInstance$lambda$2);
            }
        });
        T t = (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler(cls, map, new al2(new lq0(cls, map) { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$$Lambda$1
            private final Class arg$0;
            private final Map arg$1;

            {
                this.arg$0 = cls;
                this.arg$1 = map;
            }

            @Override // i.lq0
            public Object invoke() {
                String createAnnotationInstance$lambda$4;
                createAnnotationInstance$lambda$4 = AnnotationConstructorCallerKt.createAnnotationInstance$lambda$4(this.arg$0, this.arg$1);
                return createAnnotationInstance$lambda$4;
            }
        }), al2Var, list) { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$$Lambda$2
            private final Class arg$0;
            private final Map arg$1;
            private final s71 arg$2;
            private final s71 arg$3;
            private final List arg$4;

            {
                this.arg$0 = cls;
                this.arg$1 = map;
                this.arg$2 = r3;
                this.arg$3 = al2Var;
                this.arg$4 = list;
            }

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                Object createAnnotationInstance$lambda$6;
                createAnnotationInstance$lambda$6 = AnnotationConstructorCallerKt.createAnnotationInstance$lambda$6(this.arg$0, this.arg$1, this.arg$2, this.arg$3, this.arg$4, obj, method, objArr);
                return createAnnotationInstance$lambda$6;
            }
        });
        t.getClass();
        return t;
    }

    public static /* synthetic */ Object createAnnotationInstance$default(Class cls, Map map, List list, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            Set keySet = map.keySet();
            ArrayList arrayList = new ArrayList(nr.m7566(keySet, 10));
            Iterator it = keySet.iterator();
            while (it.hasNext()) {
                arrayList.add(cls.getDeclaredMethod((String) it.next(), null));
            }
            list = arrayList;
        }
        return createAnnotationInstance(cls, map, list);
    }

    private static final <T> boolean createAnnotationInstance$equals(Class<T> cls, List<Method> list, Map<String, ? extends Object> map, Object obj) {
        boolean m9980;
        Annotation annotation = obj instanceof Annotation ? (Annotation) obj : null;
        if (y21.m9980(annotation != null ? gi.m5602(gi.m5604(annotation)) : null, cls)) {
            if (list == null || !list.isEmpty()) {
                for (Method method : list) {
                    Object obj2 = map.get(method.getName());
                    Object invoke = method.invoke(obj, null);
                    if (obj2 instanceof boolean[]) {
                        invoke.getClass();
                        m9980 = Arrays.equals((boolean[]) obj2, (boolean[]) invoke);
                    } else if (obj2 instanceof char[]) {
                        invoke.getClass();
                        m9980 = Arrays.equals((char[]) obj2, (char[]) invoke);
                    } else if (obj2 instanceof byte[]) {
                        invoke.getClass();
                        m9980 = Arrays.equals((byte[]) obj2, (byte[]) invoke);
                    } else if (obj2 instanceof short[]) {
                        invoke.getClass();
                        m9980 = Arrays.equals((short[]) obj2, (short[]) invoke);
                    } else if (obj2 instanceof int[]) {
                        invoke.getClass();
                        m9980 = Arrays.equals((int[]) obj2, (int[]) invoke);
                    } else if (obj2 instanceof float[]) {
                        invoke.getClass();
                        m9980 = Arrays.equals((float[]) obj2, (float[]) invoke);
                    } else if (obj2 instanceof long[]) {
                        invoke.getClass();
                        m9980 = Arrays.equals((long[]) obj2, (long[]) invoke);
                    } else if (obj2 instanceof double[]) {
                        invoke.getClass();
                        m9980 = Arrays.equals((double[]) obj2, (double[]) invoke);
                    } else if (obj2 instanceof Object[]) {
                        invoke.getClass();
                        m9980 = Arrays.equals((Object[]) obj2, (Object[]) invoke);
                    } else {
                        m9980 = y21.m9980(obj2, invoke);
                    }
                    if (m9980) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final int createAnnotationInstance$lambda$2(Map map) {
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            i2 += (value instanceof boolean[] ? Arrays.hashCode((boolean[]) value) : value instanceof char[] ? Arrays.hashCode((char[]) value) : value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value instanceof short[] ? Arrays.hashCode((short[]) value) : value instanceof int[] ? Arrays.hashCode((int[]) value) : value instanceof float[] ? Arrays.hashCode((float[]) value) : value instanceof long[] ? Arrays.hashCode((long[]) value) : value instanceof double[] ? Arrays.hashCode((double[]) value) : value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode()) ^ (str.hashCode() * 127);
        }
        return i2;
    }

    private static final int createAnnotationInstance$lambda$3(s71 s71Var) {
        return ((Number) s71Var.getValue()).intValue();
    }

    public static final String createAnnotationInstance$lambda$4(Class cls, Map map) {
        StringBuilder sb = new StringBuilder();
        sb.append('@');
        sb.append(cls.getCanonicalName());
        lr.m6820(map.entrySet(), sb, ", ", "(", ")", new mq0() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$$Lambda$3
            @Override // i.mq0
            public Object invoke(Object obj) {
                CharSequence createAnnotationInstance$lambda$4$0$0;
                createAnnotationInstance$lambda$4$0$0 = AnnotationConstructorCallerKt.createAnnotationInstance$lambda$4$0$0((Map.Entry) obj);
                return createAnnotationInstance$lambda$4$0$0;
            }
        }, 48);
        return sb.toString();
    }

    public static final CharSequence createAnnotationInstance$lambda$4$0$0(Map.Entry entry) {
        String obj;
        entry.getClass();
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof boolean[]) {
            obj = Arrays.toString((boolean[]) value);
        } else if (value instanceof char[]) {
            obj = Arrays.toString((char[]) value);
        } else if (value instanceof byte[]) {
            obj = Arrays.toString((byte[]) value);
        } else if (value instanceof short[]) {
            obj = Arrays.toString((short[]) value);
        } else if (value instanceof int[]) {
            obj = Arrays.toString((int[]) value);
        } else if (value instanceof float[]) {
            obj = Arrays.toString((float[]) value);
        } else if (value instanceof long[]) {
            obj = Arrays.toString((long[]) value);
        } else if (value instanceof double[]) {
            obj = Arrays.toString((double[]) value);
        } else {
            if (!(value instanceof Object[])) {
                obj = value.toString();
                return str + '=' + obj;
            }
            obj = Arrays.toString((Object[]) value);
        }
        obj.getClass();
        return str + '=' + obj;
    }

    private static final String createAnnotationInstance$lambda$5(s71 s71Var) {
        return (String) s71Var.getValue();
    }

    public static final Object createAnnotationInstance$lambda$6(Class cls, Map map, s71 s71Var, s71 s71Var2, List list, Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if (name != null) {
            int hashCode = name.hashCode();
            if (hashCode != -1776922004) {
                if (hashCode != 147696667) {
                    if (hashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(createAnnotationInstance$lambda$3(s71Var2));
                }
            } else if (name.equals("toString")) {
                return createAnnotationInstance$lambda$5(s71Var);
            }
        }
        if (y21.m9980(name, "equals") && objArr != null && objArr.length == 1) {
            return Boolean.valueOf(createAnnotationInstance$equals(cls, list, map, ja.m6223(objArr)));
        }
        if (map.containsKey(name)) {
            return map.get(name);
        }
        StringBuilder sb = new StringBuilder("Method is not supported: ");
        sb.append(method);
        sb.append(" (args: ");
        if (objArr == null) {
            objArr = new Object[0];
        }
        sb.append(ja.m6218(objArr));
        sb.append(')');
        throw new KotlinReflectionInternalError(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Void throwIllegalArgumentType(int i2, String str, Class<?> cls) {
        KClass orCreateKotlinClass;
        b42 b42Var;
        Class cls2;
        String qualifiedName;
        if (y21.m9980(cls, Class.class)) {
            b42Var = a42.f2510;
            cls2 = KClass.class;
        } else {
            if (!cls.isArray() || !y21.m9980(cls.getComponentType(), Class.class)) {
                b42 b42Var2 = a42.f2510;
                orCreateKotlinClass = b42Var2.getOrCreateKotlinClass(cls);
                b42Var = b42Var2;
                if (y21.m9980(orCreateKotlinClass.getQualifiedName(), b42Var.getOrCreateKotlinClass(Object[].class).getQualifiedName())) {
                    qualifiedName = orCreateKotlinClass.getQualifiedName();
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(orCreateKotlinClass.getQualifiedName());
                    sb.append('<');
                    Class<?> componentType = gi.m5602(orCreateKotlinClass).getComponentType();
                    componentType.getClass();
                    sb.append(b42Var.getOrCreateKotlinClass(componentType).getQualifiedName());
                    sb.append('>');
                    qualifiedName = sb.toString();
                }
                throw new IllegalArgumentException("Argument #" + i2 + ' ' + str + " is not of the required type " + qualifiedName);
            }
            b42Var = a42.f2510;
            cls2 = KClass[].class;
        }
        orCreateKotlinClass = b42Var.getOrCreateKotlinClass(cls2);
        if (y21.m9980(orCreateKotlinClass.getQualifiedName(), b42Var.getOrCreateKotlinClass(Object[].class).getQualifiedName())) {
        }
        throw new IllegalArgumentException("Argument #" + i2 + ' ' + str + " is not of the required type " + qualifiedName);
    }

    public static final Object transformKotlinToJvm(Object obj, Class<?> cls) {
        if (obj instanceof Class) {
            return null;
        }
        if (obj instanceof KClass) {
            obj = gi.m5602((KClass) obj);
        } else if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Class[]) {
                return null;
            }
            if (objArr instanceof KClass[]) {
                KClass[] kClassArr = (KClass[]) obj;
                ArrayList arrayList = new ArrayList(kClassArr.length);
                for (KClass kClass : kClassArr) {
                    arrayList.add(gi.m5602(kClass));
                }
                obj = arrayList.toArray(new Class[0]);
            } else {
                obj = objArr;
            }
        }
        if (cls.isInstance(obj)) {
            return obj;
        }
        return null;
    }
}
