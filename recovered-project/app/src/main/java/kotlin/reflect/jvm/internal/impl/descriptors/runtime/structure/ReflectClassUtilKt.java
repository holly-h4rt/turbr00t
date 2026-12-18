package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import com.aspsine.multithreaddownload.core.DataUsageInfo;
import i.a42;
import i.b42;
import i.cd2;
import i.ed2;
import i.gi;
import i.ja;
import i.kh1;
import i.lq0;
import i.mq0;
import i.mr;
import i.nq0;
import i.nr;
import i.oq0;
import i.pq0;
import i.qq0;
import i.rq0;
import i.ut1;
import i.vk0;
import i.xf0;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.FunctionWithAllInvokes;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ReflectClassUtilKt {
    private static final Map<Class<? extends nq0>, Integer> FUNCTION_CLASSES;
    private static final List<KClass<? extends Object>> PRIMITIVE_CLASSES;
    private static final Map<Class<? extends Object>, Class<? extends Object>> PRIMITIVE_TO_WRAPPER;
    private static final Map<Class<? extends Object>, Class<? extends Object>> WRAPPER_TO_PRIMITIVE;

    static {
        b42 b42Var = a42.f2510;
        int i2 = 0;
        List<KClass<? extends Object>> m7318 = mr.m7318(b42Var.getOrCreateKotlinClass(Boolean.TYPE), b42Var.getOrCreateKotlinClass(Byte.TYPE), b42Var.getOrCreateKotlinClass(Character.TYPE), b42Var.getOrCreateKotlinClass(Double.TYPE), b42Var.getOrCreateKotlinClass(Float.TYPE), b42Var.getOrCreateKotlinClass(Integer.TYPE), b42Var.getOrCreateKotlinClass(Long.TYPE), b42Var.getOrCreateKotlinClass(Short.TYPE));
        PRIMITIVE_CLASSES = m7318;
        ArrayList arrayList = new ArrayList(nr.m7566(m7318, 10));
        Iterator<T> it = m7318.iterator();
        while (it.hasNext()) {
            KClass kClass = (KClass) it.next();
            arrayList.add(new ut1(gi.m5600(kClass), gi.O(kClass)));
        }
        WRAPPER_TO_PRIMITIVE = kh1.m6543(arrayList);
        List<KClass<? extends Object>> list = PRIMITIVE_CLASSES;
        ArrayList arrayList2 = new ArrayList(nr.m7566(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            KClass kClass2 = (KClass) it2.next();
            arrayList2.add(new ut1(gi.O(kClass2), gi.m5600(kClass2)));
        }
        PRIMITIVE_TO_WRAPPER = kh1.m6543(arrayList2);
        List m73182 = mr.m7318(lq0.class, mq0.class, oq0.class, pq0.class, qq0.class, FunctionWithAllInvokes.class, rq0.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class, FunctionWithAllInvokes.class);
        ArrayList arrayList3 = new ArrayList(nr.m7566(m73182, 10));
        for (Object obj : m73182) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                mr.m7317();
                throw null;
            }
            arrayList3.add(new ut1((Class) obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        FUNCTION_CLASSES = kh1.m6543(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterizedType _get_parameterizedTypeArguments_$lambda$0(ParameterizedType parameterizedType) {
        parameterizedType.getClass();
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final cd2 _get_parameterizedTypeArguments_$lambda$1(ParameterizedType parameterizedType) {
        parameterizedType.getClass();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        actualTypeArguments.getClass();
        return ja.m6215(actualTypeArguments);
    }

    public static final ClassId getClassId(Class<?> cls) {
        String str;
        ClassId classId;
        cls.getClass();
        if (cls.isPrimitive()) {
            str = "Can't compute ClassId for primitive type: ";
        } else {
            if (!cls.isArray()) {
                if (cls.getEnclosingMethod() != null || cls.getEnclosingConstructor() != null || cls.getSimpleName().length() == 0) {
                    FqName fqName = new FqName(cls.getName());
                    return new ClassId(fqName.parent(), FqName.Companion.topLevel(fqName.shortName()), true);
                }
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass != null && (classId = getClassId(declaringClass)) != null) {
                    Name identifier = Name.identifier(cls.getSimpleName());
                    identifier.getClass();
                    ClassId createNestedClassId = classId.createNestedClassId(identifier);
                    if (createNestedClassId != null) {
                        return createNestedClassId;
                    }
                }
                return ClassId.Companion.topLevel(new FqName(cls.getName()));
            }
            str = "Can't compute ClassId for array type: ";
        }
        vk0.m9707(cls, str);
        return null;
    }

    public static final String getDesc(Class<?> cls) {
        cls.getClass();
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String replace = cls.getName().replace('.', '/');
                replace.getClass();
                return replace;
            }
            StringBuilder sb = new StringBuilder("L");
            String replace2 = cls.getName().replace('.', '/');
            replace2.getClass();
            sb.append(replace2);
            sb.append(';');
            return sb.toString();
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return DataUsageInfo.DAY;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return DataUsageInfo.BOTH;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return "S";
                }
                break;
        }
        vk0.m9707(cls, "Unsupported primitive type: ");
        return null;
    }

    public static final Integer getFunctionClassArity(Class<?> cls) {
        cls.getClass();
        return FUNCTION_CLASSES.get(cls);
    }

    public static final List<Type> getParameterizedTypeArguments(Type type) {
        type.getClass();
        if (!(type instanceof ParameterizedType)) {
            return xf0.f16260;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return ed2.m5121(ed2.m5118(ed2.m5114(type, new mq0() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt$$Lambda$0
                @Override // i.mq0
                public Object invoke(Object obj) {
                    ParameterizedType _get_parameterizedTypeArguments_$lambda$0;
                    _get_parameterizedTypeArguments_$lambda$0 = ReflectClassUtilKt._get_parameterizedTypeArguments_$lambda$0((ParameterizedType) obj);
                    return _get_parameterizedTypeArguments_$lambda$0;
                }
            }), new mq0() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt$$Lambda$1
                @Override // i.mq0
                public Object invoke(Object obj) {
                    cd2 _get_parameterizedTypeArguments_$lambda$1;
                    _get_parameterizedTypeArguments_$lambda$1 = ReflectClassUtilKt._get_parameterizedTypeArguments_$lambda$1((ParameterizedType) obj);
                    return _get_parameterizedTypeArguments_$lambda$1;
                }
            }));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        actualTypeArguments.getClass();
        return ja.m6218(actualTypeArguments);
    }

    public static final Class<?> getPrimitiveByWrapper(Class<?> cls) {
        cls.getClass();
        return WRAPPER_TO_PRIMITIVE.get(cls);
    }

    public static final ClassLoader getSafeClassLoader(Class<?> cls) {
        cls.getClass();
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        systemClassLoader.getClass();
        return systemClassLoader;
    }

    public static final Class<?> getWrapperByPrimitive(Class<?> cls) {
        cls.getClass();
        return PRIMITIVE_TO_WRAPPER.get(cls);
    }

    public static final boolean isEnumClassOrSpecializedEnumEntryClass(Class<?> cls) {
        cls.getClass();
        return Enum.class.isAssignableFrom(cls);
    }
}
