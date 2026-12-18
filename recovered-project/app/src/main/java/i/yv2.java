package i;

import i.ab2;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class yv2<T> {
    private final int hashCode;
    private final Class<? super T> rawType;
    private final Type type;

    public yv2() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == yv2.class) {
                Type m6871 = lt2.m6871(parameterizedType.getActualTypeArguments()[0]);
                if (!Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true")) {
                    m10225(m6871);
                }
                this.type = m6871;
                this.rawType = lt2.m6883(m6871);
                this.hashCode = m6871.hashCode();
                return;
            }
        } else if (genericSuperclass == yv2.class) {
            jk.m6318("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#type-token-raw");
            throw null;
        }
        jk.m6318("Must only create direct subclasses of TypeToken");
        throw null;
    }

    public yv2(Type type) {
        Objects.requireNonNull(type);
        Type m6871 = lt2.m6871(type);
        this.type = m6871;
        this.rawType = lt2.m6883(m6871);
        this.hashCode = m6871.hashCode();
    }

    public static <T> yv2<T> get(Class<T> cls) {
        return new yv2<>(cls);
    }

    public static yv2<?> get(Type type) {
        return new yv2<>(type);
    }

    public static yv2<?> getArray(Type type) {
        return new yv2<>(new ms0(type));
    }

    public static yv2<?> getParameterized(Type type, Type... typeArr) {
        Objects.requireNonNull(type);
        Objects.requireNonNull(typeArr);
        if (!(type instanceof Class)) {
            vk0.m9707(type, "rawType must be of type Class, but was ");
            return null;
        }
        Class cls = (Class) type;
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        int length = typeParameters.length;
        int length2 = typeArr.length;
        if (length2 != length) {
            throw new IllegalArgumentException(cls.getName() + " requires " + length + " type arguments, but got " + length2);
        }
        if (length2 == 0) {
            return get(cls);
        }
        if (!Modifier.isStatic(cls.getModifiers()) && cls.getDeclaringClass() != null) {
            throw new IllegalArgumentException(ab2.AnonymousClass0.m("Raw type ", cls.getName(), " is not supported because it requires specifying an owner type"));
        }
        for (int i2 = 0; i2 < length; i2++) {
            Type type2 = typeArr[i2];
            Objects.requireNonNull(type2, "Type argument must not be null");
            Class<?> m6883 = lt2.m6883(type2);
            TypeVariable<Class<T>> typeVariable = typeParameters[i2];
            for (Type type3 : typeVariable.getBounds()) {
                if (!lt2.m6883(type3).isAssignableFrom(m6883)) {
                    throw new IllegalArgumentException("Type argument " + type2 + " does not satisfy bounds for type variable " + typeVariable + " declared by " + type);
                }
            }
        }
        return new yv2<>(new ns0(null, cls, typeArr));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m10225(Type type) {
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            throw new IllegalArgumentException("TypeToken type argument must not contain a type variable; captured type variable " + typeVariable.getName() + " declared by " + typeVariable.getGenericDeclaration() + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#typetoken-type-variable");
        }
        if (type instanceof GenericArrayType) {
            m10225(((GenericArrayType) type).getGenericComponentType());
            return;
        }
        int i2 = 0;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType != null) {
                m10225(ownerType);
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            while (i2 < length) {
                m10225(actualTypeArguments[i2]);
                i2++;
            }
            return;
        }
        if (!(type instanceof WildcardType)) {
            if (type == null) {
                jk.m6316("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
                return;
            }
            return;
        }
        WildcardType wildcardType = (WildcardType) type;
        for (Type type2 : wildcardType.getLowerBounds()) {
            m10225(type2);
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        int length2 = upperBounds.length;
        while (i2 < length2) {
            m10225(upperBounds[i2]);
            i2++;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m10226(Type type, ParameterizedType parameterizedType, HashMap hashMap) {
        int i2;
        if (type == null) {
            return false;
        }
        if (!parameterizedType.equals(type)) {
            Class m6883 = lt2.m6883(type);
            ParameterizedType parameterizedType2 = type instanceof ParameterizedType ? (ParameterizedType) type : null;
            if (parameterizedType2 != null) {
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                TypeVariable<Class<T>>[] typeParameters = m6883.getTypeParameters();
                for (int i3 = 0; i3 < actualTypeArguments.length; i3++) {
                    Type type2 = actualTypeArguments[i3];
                    TypeVariable<Class<T>> typeVariable = typeParameters[i3];
                    while (type2 instanceof TypeVariable) {
                        type2 = (Type) hashMap.get(((TypeVariable) type2).getName());
                    }
                    hashMap.put(typeVariable.getName(), type2);
                }
                if (parameterizedType2.getRawType().equals(parameterizedType.getRawType())) {
                    Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                    Type[] actualTypeArguments3 = parameterizedType.getActualTypeArguments();
                    for (0; i2 < actualTypeArguments2.length; i2 + 1) {
                        Type type3 = actualTypeArguments2[i2];
                        Type type4 = actualTypeArguments3[i2];
                        i2 = (type4.equals(type3) || ((type3 instanceof TypeVariable) && type4.equals(hashMap.get(((TypeVariable) type3).getName())))) ? i2 + 1 : 0;
                    }
                }
            }
            for (Type type5 : m6883.getGenericInterfaces()) {
                if (!m10226(type5, parameterizedType, new HashMap(hashMap))) {
                }
            }
            return m10226(m6883.getGenericSuperclass(), parameterizedType, new HashMap(hashMap));
        }
        return true;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof yv2) && lt2.m6894(this.type, ((yv2) obj).type);
    }

    public final Class<? super T> getRawType() {
        return this.rawType;
    }

    public final Type getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.hashCode;
    }

    public boolean isAssignableFrom(yv2<?> yv2Var) {
        return isAssignableFrom(yv2Var.getType());
    }

    public boolean isAssignableFrom(Class<?> cls) {
        return isAssignableFrom((Type) cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.reflect.Type, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.reflect.Type] */
    public boolean isAssignableFrom(Type type) {
        boolean z;
        if (type == 0) {
            return false;
        }
        if (!this.type.equals(type)) {
            Type type2 = this.type;
            if (type2 instanceof Class) {
                return this.rawType.isAssignableFrom(lt2.m6883(type));
            }
            if (type2 instanceof ParameterizedType) {
                return m10226(type, (ParameterizedType) type2, new HashMap());
            }
            if (!(type2 instanceof GenericArrayType)) {
                Class[] clsArr = {Class.class, ParameterizedType.class, GenericArrayType.class};
                StringBuilder sb = new StringBuilder("Unsupported type, expected one of: ");
                for (int i2 = 0; i2 < 3; i2++) {
                    sb.append(clsArr[i2].getName());
                    sb.append(", ");
                }
                String name = type2.getClass().getName();
                sb.append("but got: ");
                sb.append(name);
                sb.append(", for type token: ");
                sb.append(type2.toString());
                throw new IllegalArgumentException(sb.toString());
            }
            if (!this.rawType.isAssignableFrom(lt2.m6883(type))) {
                return false;
            }
            Type genericComponentType = ((GenericArrayType) this.type).getGenericComponentType();
            if (genericComponentType instanceof ParameterizedType) {
                if (type instanceof GenericArrayType) {
                    type = ((GenericArrayType) type).getGenericComponentType();
                } else if (type instanceof Class) {
                    type = (Class) type;
                    while (type.isArray()) {
                        type = type.getComponentType();
                    }
                }
                z = m10226(type, (ParameterizedType) genericComponentType, new HashMap());
            } else {
                z = true;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return lt2.m6896(this.type);
    }
}
