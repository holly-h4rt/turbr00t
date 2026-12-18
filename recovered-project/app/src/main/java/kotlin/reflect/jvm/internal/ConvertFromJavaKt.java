package kotlin.reflect.jvm.internal;

import i.a42;
import i.cd2;
import i.ed2;
import i.el0;
import i.gd2;
import i.gi;
import i.ja;
import i.jw0;
import i.kh1;
import i.lq0;
import i.lr;
import i.mq0;
import i.mw;
import i.nr;
import i.qe3;
import i.xf0;
import i.y21;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.types.AbstractKType;
import kotlin.reflect.jvm.internal.types.FlexibleKType;
import kotlin.reflect.jvm.internal.types.MutableCollectionKClassKt;
import kotlin.reflect.jvm.internal.types.SimpleKType;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0016\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0000\u001a>\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\n2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0015H\u0002\u001a,\u0010\u0016\u001a\u00020\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00182\u0016\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002\u001a\u001a\u0010\u0019\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0011*\u0006\u0012\u0002\b\u00030\u0018H\u0000\u001a\u0012\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011*\u00020\u001bH\u0002\u001a$\u0010\u001c\u001a\u00020\u0012*\u00020\u00022\u0016\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002\u001a(\u0010!\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00052\u0016\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002\u001a#\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011*\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050#H\u0000¢\u0006\u0002\u0010$\u001a\u0014\u0010%\u001a\u00020&*\u00020\f2\u0006\u0010'\u001a\u00020\u0002H\u0002\"\u001c\u0010\u001d\u001a\u00020\u001e*\u0006\u0012\u0002\b\u00030\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006("}, d2 = {"toKType", "Lkotlin/reflect/KType;", "Ljava/lang/reflect/Type;", "knownTypeParameters", "", "Ljava/lang/reflect/TypeVariable;", "Lkotlin/reflect/KTypeParameter;", "nullability", "Lkotlin/reflect/jvm/internal/TypeNullability;", "replaceNonArrayArgumentsWithStarProjections", "", "createJavaSimpleType", "Lkotlin/reflect/jvm/internal/types/SimpleKType;", "type", "classifier", "Lkotlin/reflect/KClassifier;", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "isMarkedNullable", "mutableCollectionClass", "Lkotlin/reflect/KClass;", "createRawJavaType", "klass", "Ljava/lang/Class;", "allTypeParameters", "collectAllArguments", "Ljava/lang/reflect/ParameterizedType;", "toKTypeProjection", "kotlinContainer", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "getKotlinContainer", "(Ljava/lang/reflect/TypeVariable;)Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "findKTypeParameterInContainer", "toKTypeParameters", "", "([Ljava/lang/reflect/TypeVariable;)Ljava/util/List;", "toFlexibleArrayElementVarianceType", "Lkotlin/reflect/jvm/internal/types/FlexibleKType;", "javaType", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ConvertFromJavaKt {

    /* compiled from: RBMods */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TypeNullability.values().length];
            try {
                iArr[TypeNullability.NOT_NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeNullability.NULLABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final List<TypeVariable<?>> allTypeParameters(Class<?> cls) {
        cls.getClass();
        return ed2.m5121(ed2.m5118(ed2.m5114(cls, new mq0() { // from class: kotlin.reflect.jvm.internal.ConvertFromJavaKt$$Lambda$5
            @Override // i.mq0
            public Object invoke(Object obj) {
                Class allTypeParameters$lambda$0;
                allTypeParameters$lambda$0 = ConvertFromJavaKt.allTypeParameters$lambda$0((Class) obj);
                return allTypeParameters$lambda$0;
            }
        }), new mq0() { // from class: kotlin.reflect.jvm.internal.ConvertFromJavaKt$$Lambda$6
            @Override // i.mq0
            public Object invoke(Object obj) {
                cd2 allTypeParameters$lambda$1;
                allTypeParameters$lambda$1 = ConvertFromJavaKt.allTypeParameters$lambda$1((Class) obj);
                return allTypeParameters$lambda$1;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class allTypeParameters$lambda$0(Class cls) {
        cls.getClass();
        if (Modifier.isStatic(cls.getModifiers())) {
            return null;
        }
        return cls.getDeclaringClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final cd2 allTypeParameters$lambda$1(Class cls) {
        cls.getClass();
        TypeVariable[] typeParameters = cls.getTypeParameters();
        typeParameters.getClass();
        return ja.m6215(typeParameters);
    }

    private static final List<Type> collectAllArguments(ParameterizedType parameterizedType) {
        cd2 m5114 = ed2.m5114(parameterizedType, new mq0() { // from class: kotlin.reflect.jvm.internal.ConvertFromJavaKt$$Lambda$7
            @Override // i.mq0
            public Object invoke(Object obj) {
                ParameterizedType collectAllArguments$lambda$0;
                collectAllArguments$lambda$0 = ConvertFromJavaKt.collectAllArguments$lambda$0((ParameterizedType) obj);
                return collectAllArguments$lambda$0;
            }
        });
        ConvertFromJavaKt$$Lambda$8 convertFromJavaKt$$Lambda$8 = new mq0() { // from class: kotlin.reflect.jvm.internal.ConvertFromJavaKt$$Lambda$8
            @Override // i.mq0
            public Object invoke(Object obj) {
                Iterable collectAllArguments$lambda$1;
                collectAllArguments$lambda$1 = ConvertFromJavaKt.collectAllArguments$lambda$1((ParameterizedType) obj);
                return collectAllArguments$lambda$1;
            }
        };
        convertFromJavaKt$$Lambda$8.getClass();
        return ed2.m5121(new el0(m5114, convertFromJavaKt$$Lambda$8, gd2.f6109));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParameterizedType collectAllArguments$lambda$0(ParameterizedType parameterizedType) {
        parameterizedType.getClass();
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable collectAllArguments$lambda$1(ParameterizedType parameterizedType) {
        parameterizedType.getClass();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        actualTypeArguments.getClass();
        return ja.m6218(actualTypeArguments);
    }

    private static final SimpleKType createJavaSimpleType(final Type type, KClassifier kClassifier, List<KTypeProjection> list, boolean z, KClass<?> kClass) {
        return new SimpleKType(kClassifier, list, z, xf0.f16260, null, false, false, false, kClass, new lq0(type) { // from class: kotlin.reflect.jvm.internal.ConvertFromJavaKt$$Lambda$2
            private final Type arg$0;

            {
                this.arg$0 = type;
            }

            @Override // i.lq0
            public Object invoke() {
                Type createJavaSimpleType$lambda$0;
                createJavaSimpleType$lambda$0 = ConvertFromJavaKt.createJavaSimpleType$lambda$0(this.arg$0);
                return createJavaSimpleType$lambda$0;
            }
        });
    }

    public static /* synthetic */ SimpleKType createJavaSimpleType$default(Type type, KClassifier kClassifier, List list, boolean z, KClass kClass, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            kClass = null;
        }
        return createJavaSimpleType(type, kClassifier, list, z, kClass);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type createJavaSimpleType$lambda$0(Type type) {
        return type;
    }

    private static final KType createRawJavaType(final Class<?> cls, Map<TypeVariable<?>, ? extends KTypeParameter> map) {
        FlexibleKType.Companion companion = FlexibleKType.INSTANCE;
        KClass m5601 = gi.m5601(cls);
        List<TypeVariable<?>> allTypeParameters = allTypeParameters(cls);
        ArrayList arrayList = new ArrayList(nr.m7566(allTypeParameters, 10));
        Iterator<T> it = allTypeParameters.iterator();
        while (it.hasNext()) {
            Type[] bounds = ((TypeVariable) ed2.m5120(ed2.m5114((TypeVariable) it.next(), new mq0() { // from class: kotlin.reflect.jvm.internal.ConvertFromJavaKt$$Lambda$3
                @Override // i.mq0
                public Object invoke(Object obj) {
                    TypeVariable createRawJavaType$lambda$0$0;
                    createRawJavaType$lambda$0$0 = ConvertFromJavaKt.createRawJavaType$lambda$0$0((TypeVariable) obj);
                    return createRawJavaType$lambda$0$0;
                }
            }))).getBounds();
            bounds.getClass();
            Type type = (Type) ja.m6228(bounds);
            KTypeProjection.Companion companion2 = KTypeProjection.INSTANCE;
            type.getClass();
            arrayList.add(companion2.invariant(toKType$default(type, map, null, true, 2, null)));
        }
        SimpleKType createJavaSimpleType$default = createJavaSimpleType$default(cls, m5601, arrayList, false, null, 16, null);
        KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(cls);
        List<TypeVariable<?>> allTypeParameters2 = allTypeParameters(cls);
        ArrayList arrayList2 = new ArrayList(nr.m7566(allTypeParameters2, 10));
        Iterator<T> it2 = allTypeParameters2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(KTypeProjection.INSTANCE.getSTAR());
        }
        return companion.create(createJavaSimpleType$default, createJavaSimpleType$default(cls, orCreateKotlinClass, arrayList2, true, null, 16, null), true, new lq0(cls) { // from class: kotlin.reflect.jvm.internal.ConvertFromJavaKt$$Lambda$4
            private final Class arg$0;

            {
                this.arg$0 = cls;
            }

            @Override // i.lq0
            public Object invoke() {
                Type createRawJavaType$lambda$2;
                createRawJavaType$lambda$2 = ConvertFromJavaKt.createRawJavaType$lambda$2(this.arg$0);
                return createRawJavaType$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TypeVariable createRawJavaType$lambda$0$0(TypeVariable typeVariable) {
        typeVariable.getClass();
        Type[] bounds = typeVariable.getBounds();
        bounds.getClass();
        Object m6228 = ja.m6228(bounds);
        if (m6228 instanceof TypeVariable) {
            return (TypeVariable) m6228;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type createRawJavaType$lambda$2(Class cls) {
        return cls;
    }

    private static final KTypeParameter findKTypeParameterInContainer(TypeVariable<?> typeVariable, Map<TypeVariable<?>, ? extends KTypeParameter> map) {
        KTypeParameter kTypeParameter = map.get(typeVariable);
        if (kTypeParameter == null) {
            Iterator<T> it = getKotlinContainer(typeVariable).getTypeParameters().iterator();
            Object obj = null;
            boolean z = false;
            Object obj2 = null;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (y21.m9980(((KTypeParameter) next).getName(), typeVariable.getName())) {
                        if (z) {
                            break;
                        }
                        z = true;
                        obj2 = next;
                    }
                } else if (z) {
                    obj = obj2;
                }
            }
            kTypeParameter = (KTypeParameter) obj;
            if (kTypeParameter == null) {
                throw new KotlinReflectionInternalError("Type parameter " + typeVariable.getName() + " is not found in " + getKotlinContainer(typeVariable));
            }
        }
        return kTypeParameter;
    }

    private static final KTypeParameterOwnerImpl getKotlinContainer(TypeVariable<?> typeVariable) {
        Object genericDeclaration = typeVariable.getGenericDeclaration();
        if (!(genericDeclaration instanceof Class)) {
            mw.m7330("Non-class container of a type parameter is not supported: ", genericDeclaration, " (", typeVariable);
            return null;
        }
        KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass((Class) genericDeclaration);
        orCreateKotlinClass.getClass();
        return (KClassImpl) orCreateKotlinClass;
    }

    private static final FlexibleKType toFlexibleArrayElementVarianceType(SimpleKType simpleKType, final Type type) {
        KTypeProjection covariant;
        FlexibleKType.Companion companion = FlexibleKType.INSTANCE;
        KClassifier classifier = simpleKType.getClassifier();
        List<KTypeProjection> arguments = simpleKType.getArguments();
        ArrayList arrayList = new ArrayList(nr.m7566(arguments, 10));
        for (KTypeProjection kTypeProjection : arguments) {
            KType type2 = kTypeProjection.getType();
            if (type2 != null && (covariant = KTypeProjection.INSTANCE.covariant(type2)) != null) {
                kTypeProjection = covariant;
            }
            arrayList.add(kTypeProjection);
        }
        AbstractKType create = companion.create(simpleKType, createJavaSimpleType$default(type, classifier, arrayList, true, null, 16, null), false, new lq0(type) { // from class: kotlin.reflect.jvm.internal.ConvertFromJavaKt$$Lambda$9
            private final Type arg$0;

            {
                this.arg$0 = type;
            }

            @Override // i.lq0
            public Object invoke() {
                Type flexibleArrayElementVarianceType$lambda$1;
                flexibleArrayElementVarianceType$lambda$1 = ConvertFromJavaKt.toFlexibleArrayElementVarianceType$lambda$1(this.arg$0);
                return flexibleArrayElementVarianceType$lambda$1;
            }
        });
        create.getClass();
        return (FlexibleKType) create;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type toFlexibleArrayElementVarianceType$lambda$1(Type type) {
        return type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [i.xf0] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.ArrayList] */
    public static final KType toKType(Type type, Map<TypeVariable<?>, ? extends KTypeParameter> map, TypeNullability typeNullability, boolean z) {
        final Type type2;
        KClassifier findKTypeParameterInContainer;
        ?? r10;
        ArrayList arrayList;
        AbstractKType createJavaSimpleType$default;
        String qualifiedName;
        type.getClass();
        map.getClass();
        typeNullability.getClass();
        FqNameUnsafe fqNameUnsafe = null;
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (!allTypeParameters(cls).isEmpty() && !z) {
                return createRawJavaType(cls, map);
            }
            if (cls.isArray()) {
                KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(cls);
                Class<?> componentType = cls.getComponentType();
                componentType.getClass();
                return toFlexibleArrayElementVarianceType(createJavaSimpleType$default(type, orCreateKotlinClass, qe3.m8502(toKTypeProjection(componentType, map)), false, null, 16, null), type);
            }
            KClass orCreateKotlinClass2 = a42.f2510.getOrCreateKotlinClass(cls);
            List<TypeVariable<?>> allTypeParameters = allTypeParameters(cls);
            ArrayList arrayList2 = new ArrayList(nr.m7566(allTypeParameters, 10));
            Iterator it = allTypeParameters.iterator();
            while (it.hasNext()) {
                arrayList2.add(KTypeProjection.INSTANCE.getSTAR());
            }
            createJavaSimpleType$default = createJavaSimpleType$default(type, orCreateKotlinClass2, arrayList2, false, null, 16, null);
            type2 = type;
        } else {
            type2 = type;
            if (type2 instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
                genericComponentType.getClass();
                KTypeProjection kTypeProjection = toKTypeProjection(genericComponentType, map);
                KType type3 = kTypeProjection.getType();
                type3.getClass();
                return toFlexibleArrayElementVarianceType(createJavaSimpleType$default(type2, gi.m5601(UtilKt.createArrayType(gi.m5602(KTypesJvm.getJvmErasure(type3)))), qe3.m8502(kTypeProjection), false, null, 16, null), type2);
            }
            if (type2 instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type2;
                Type rawType = parameterizedType.getRawType();
                rawType.getClass();
                findKTypeParameterInContainer = a42.f2510.getOrCreateKotlinClass((Class) rawType);
                List<Type> collectAllArguments = collectAllArguments(parameterizedType);
                if (z) {
                    r10 = new ArrayList(nr.m7566(collectAllArguments, 10));
                    for (Type type4 : collectAllArguments) {
                        r10.add(KTypeProjection.INSTANCE.getSTAR());
                    }
                } else {
                    ArrayList arrayList3 = new ArrayList(nr.m7566(collectAllArguments, 10));
                    Iterator it2 = collectAllArguments.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(toKTypeProjection((Type) it2.next(), map));
                    }
                    arrayList = arrayList3;
                    createJavaSimpleType$default = createJavaSimpleType$default(type2, findKTypeParameterInContainer, arrayList, false, null, 16, null);
                }
            } else {
                if (!(type2 instanceof TypeVariable)) {
                    if (type2 instanceof WildcardType) {
                        jw0.m6370(type2, "Wildcard type is not possible here: ");
                        return null;
                    }
                    StringBuilder sb = new StringBuilder("Type is not supported: ");
                    sb.append(type2);
                    jw0.m6362(sb, " (", type2.getClass());
                    return null;
                }
                findKTypeParameterInContainer = findKTypeParameterInContainer((TypeVariable) type2, map);
                r10 = xf0.f16260;
            }
            arrayList = r10;
            createJavaSimpleType$default = createJavaSimpleType$default(type2, findKTypeParameterInContainer, arrayList, false, null, 16, null);
        }
        KClassifier classifier = createJavaSimpleType$default.getClassifier();
        KClass kClass = classifier instanceof KClass ? (KClass) classifier : null;
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
        if (kClass != null && (qualifiedName = kClass.getQualifiedName()) != null) {
            fqNameUnsafe = new FqNameUnsafe(qualifiedName);
        }
        FqName readOnlyToMutable = javaToKotlinClassMap.readOnlyToMutable(fqNameUnsafe);
        if (readOnlyToMutable != null && kClass != null) {
            createJavaSimpleType$default = FlexibleKType.INSTANCE.create(createJavaSimpleType(type2, createJavaSimpleType$default.getClassifier(), createJavaSimpleType$default.getArguments(), createJavaSimpleType$default.getIsMarkedNullable(), MutableCollectionKClassKt.getMutableCollectionKClass(readOnlyToMutable, kClass)), createJavaSimpleType$default, false, new lq0(type2) { // from class: kotlin.reflect.jvm.internal.ConvertFromJavaKt$$Lambda$0
                private final Type arg$0;

                {
                    this.arg$0 = type2;
                }

                @Override // i.lq0
                public Object invoke() {
                    Type kType$lambda$3$0;
                    kType$lambda$3$0 = ConvertFromJavaKt.toKType$lambda$3$0(this.arg$0);
                    return kType$lambda$3$0;
                }
            });
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[typeNullability.ordinal()];
        if (i2 == 1) {
            return createJavaSimpleType$default;
        }
        if (i2 == 2) {
            return createJavaSimpleType$default.makeNullableAsSpecified(true);
        }
        FlexibleKType.Companion companion = FlexibleKType.INSTANCE;
        AbstractKType lowerBound = createJavaSimpleType$default.getLowerBound();
        if (lowerBound == null) {
            lowerBound = createJavaSimpleType$default;
        }
        AbstractKType upperBound = createJavaSimpleType$default.getUpperBound();
        if (upperBound != null) {
            createJavaSimpleType$default = upperBound;
        }
        return companion.create(lowerBound, createJavaSimpleType$default.makeNullableAsSpecified(true), false, new lq0(type2) { // from class: kotlin.reflect.jvm.internal.ConvertFromJavaKt$$Lambda$1
            private final Type arg$0;

            {
                this.arg$0 = type2;
            }

            @Override // i.lq0
            public Object invoke() {
                Type kType$lambda$4;
                kType$lambda$4 = ConvertFromJavaKt.toKType$lambda$4(this.arg$0);
                return kType$lambda$4;
            }
        });
    }

    public static /* synthetic */ KType toKType$default(Type type, Map map, TypeNullability typeNullability, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            typeNullability = TypeNullability.FLEXIBLE;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return toKType(type, map, typeNullability, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type toKType$lambda$3$0(Type type) {
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type toKType$lambda$4(Type type) {
        return type;
    }

    public static final List<KTypeParameter> toKTypeParameters(TypeVariable<?>[] typeVariableArr) {
        typeVariableArr.getClass();
        int m6547 = kh1.m6547(typeVariableArr.length);
        if (m6547 < 16) {
            m6547 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m6547);
        for (TypeVariable<?> typeVariable : typeVariableArr) {
            KTypeParameterOwnerImpl kotlinContainer = getKotlinContainer(typeVariable);
            String name = typeVariable.getName();
            name.getClass();
            linkedHashMap.put(typeVariable, new KTypeParameterImpl(kotlinContainer, name, KVariance.INVARIANT, false));
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            TypeVariable typeVariable2 = (TypeVariable) entry.getKey();
            KTypeParameterImpl kTypeParameterImpl = (KTypeParameterImpl) entry.getValue();
            Type[] bounds = typeVariable2.getBounds();
            bounds.getClass();
            ArrayList arrayList = new ArrayList(bounds.length);
            for (Type type : bounds) {
                type.getClass();
                arrayList.add(toKType$default(type, linkedHashMap, null, false, 6, null));
            }
            kTypeParameterImpl.setUpperBounds(arrayList);
        }
        return lr.m6836(linkedHashMap.values());
    }

    private static final KTypeProjection toKTypeProjection(Type type, Map<TypeVariable<?>, ? extends KTypeParameter> map) {
        int length;
        if (!(type instanceof WildcardType)) {
            return KTypeProjection.INSTANCE.invariant(toKType$default(type, map, null, false, 6, null));
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        int length2 = upperBounds.length;
        if (length2 > 1 || (length = lowerBounds.length) > 1) {
            jw0.m6370(type, "Wildcard types with many bounds are not supported: ");
            return null;
        }
        if (length == 1) {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            Object m6223 = ja.m6223(lowerBounds);
            m6223.getClass();
            return companion.contravariant(toKType$default((Type) m6223, map, null, false, 6, null));
        }
        KTypeProjection.Companion companion2 = KTypeProjection.INSTANCE;
        if (length2 != 1) {
            return companion2.getSTAR();
        }
        Object m62232 = ja.m6223(upperBounds);
        m62232.getClass();
        return companion2.covariant(toKType$default((Type) m62232, map, null, false, 6, null));
    }
}
