package kotlin.reflect.jvm.internal;

import i.a42;
import i.cd2;
import i.cj2;
import i.ed2;
import i.el0;
import i.f30;
import i.gd2;
import i.gi;
import i.ja;
import i.jj2;
import i.jk;
import i.jw0;
import i.kh1;
import i.lq0;
import i.lr;
import i.mq0;
import i.mw;
import i.nr;
import i.oq0;
import i.s71;
import i.u71;
import i.v20;
import i.y21;
import i.z32;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.km.Attributes;
import kotlin.reflect.jvm.internal.impl.km.KmAnnotation;
import kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.km.KmClassifier;
import kotlin.reflect.jvm.internal.impl.km.KmType;
import kotlin.reflect.jvm.internal.impl.km.KmTypeProjection;
import kotlin.reflect.jvm.internal.impl.km.KmVariance;
import kotlin.reflect.jvm.internal.impl.km.jvm.JvmExtensionsKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.types.AbstractKType;
import kotlin.reflect.jvm.internal.types.MutableCollectionKClass;
import kotlin.reflect.jvm.internal.types.MutableCollectionKClassKt;
import kotlin.reflect.jvm.internal.types.SimpleKType;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u0000*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t*\u00020\u00072\n\u0010\b\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u0014\u001a\u00020\u0013*\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a1\u0010!\u001a\u00020 *\u00020\u001c2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b!\u0010\"\u001a3\u0010$\u001a\u00020\u001e*\u00020#2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010(\u001a\u00020'*\u00020&H\u0002¢\u0006\u0004\b(\u0010)\u001a!\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+*\u00020\u001c2\u0006\u0010*\u001a\u00020 H\u0002¢\u0006\u0004\b,\u0010-\u001a\u001b\u00100\u001a\u00020/*\u00020.2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u00101\u001a1\u00106\u001a\u000205*\u0002022\n\u00103\u001a\u00060\u0000j\u0002`\u00012\b\u00104\u001a\u0004\u0018\u00010\u00002\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u00107¨\u00069²\u0006\u0012\u00108\u001a\b\u0012\u0004\u0012\u00020\u00110\u001d8\nX\u008a\u0084\u0002"}, d2 = {"", "Lkotlin/reflect/jvm/internal/impl/km/ClassName;", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "toClassId", "(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "toNonLocalSimpleName", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/ClassLoader;", "name", "Lkotlin/reflect/KClass;", "loadKClass", "(Ljava/lang/ClassLoader;Ljava/lang/String;)Lkotlin/reflect/KClass;", "Lkotlin/reflect/jvm/internal/impl/km/KmType;", "classLoader", "Lkotlin/reflect/jvm/internal/TypeParameterTable;", "typeParameterTable", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "computeJavaType", "Lkotlin/reflect/KType;", "toKType", "(Lkotlin/reflect/jvm/internal/impl/km/KmType;Ljava/lang/ClassLoader;Lkotlin/reflect/jvm/internal/TypeParameterTable;Li/lq0;)Lkotlin/reflect/KType;", "Lkotlin/reflect/jvm/internal/types/AbstractKType;", "computeType", "", "index", "convertTypeArgumentToJavaType", "(Li/lq0;I)Li/lq0;", "Lkotlin/reflect/jvm/internal/impl/km/KmClassifier;", "", "Lkotlin/reflect/KTypeProjection;", "typeArguments", "Lkotlin/reflect/KClassifier;", "toClassifier", "(Lkotlin/reflect/jvm/internal/impl/km/KmClassifier;Ljava/lang/ClassLoader;Lkotlin/reflect/jvm/internal/TypeParameterTable;Ljava/util/List;)Lkotlin/reflect/KClassifier;", "Lkotlin/reflect/jvm/internal/impl/km/KmTypeProjection;", "toKTypeProjection", "(Lkotlin/reflect/jvm/internal/impl/km/KmTypeProjection;Ljava/lang/ClassLoader;Lkotlin/reflect/jvm/internal/TypeParameterTable;Li/lq0;)Lkotlin/reflect/KTypeProjection;", "Lkotlin/reflect/jvm/internal/impl/km/KmVariance;", "Lkotlin/reflect/KVariance;", "toKVariance", "(Lkotlin/reflect/jvm/internal/impl/km/KmVariance;)Lkotlin/reflect/KVariance;", "kClassifier", "Lkotlin/reflect/jvm/internal/types/MutableCollectionKClass;", "toMutableCollectionKClass", "(Lkotlin/reflect/jvm/internal/impl/km/KmClassifier;Lkotlin/reflect/KClassifier;)Lkotlin/reflect/jvm/internal/types/MutableCollectionKClass;", "Lkotlin/reflect/jvm/internal/impl/km/KmAnnotation;", "", "toAnnotation", "(Lkotlin/reflect/jvm/internal/impl/km/KmAnnotation;Ljava/lang/ClassLoader;)Ljava/lang/annotation/Annotation;", "Lkotlin/reflect/jvm/internal/impl/km/KmAnnotationArgument;", "annotationClassName", "argumentName", "", "toAnnotationArgument", "(Lkotlin/reflect/jvm/internal/impl/km/KmAnnotationArgument;Ljava/lang/String;Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/Object;", "javaParameterizedTypeArguments", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ConvertFromMetadataKt {

    /* compiled from: RBMods */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KmVariance.values().length];
            try {
                iArr[KmVariance.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KmVariance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KmVariance.INVARIANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final lq0 convertTypeArgumentToJavaType(final lq0 lq0Var, final int i2) {
        lq0Var.getClass();
        return new lq0(lq0Var, i2) { // from class: kotlin.reflect.jvm.internal.ConvertFromMetadataKt$$Lambda$3
            private final lq0 arg$0;
            private final int arg$1;

            {
                this.arg$0 = lq0Var;
                this.arg$1 = i2;
            }

            @Override // i.lq0
            public Object invoke() {
                Type convertTypeArgumentToJavaType$lambda$0;
                convertTypeArgumentToJavaType$lambda$0 = ConvertFromMetadataKt.convertTypeArgumentToJavaType$lambda$0(this.arg$0, this.arg$1);
                return convertTypeArgumentToJavaType$lambda$0;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type convertTypeArgumentToJavaType$lambda$0(lq0 lq0Var, int i2) {
        String str;
        Class cls;
        final AbstractKType abstractKType = (AbstractKType) lq0Var.invoke();
        s71 m9989 = y21.m9989(u71.f14476, new lq0(abstractKType) { // from class: kotlin.reflect.jvm.internal.ConvertFromMetadataKt$$Lambda$5
            private final AbstractKType arg$0;

            {
                this.arg$0 = abstractKType;
            }

            @Override // i.lq0
            public Object invoke() {
                List convertTypeArgumentToJavaType$lambda$0$0;
                convertTypeArgumentToJavaType$lambda$0$0 = ConvertFromMetadataKt.convertTypeArgumentToJavaType$lambda$0$0(this.arg$0);
                return convertTypeArgumentToJavaType$lambda$0$0;
            }
        });
        Type javaType = abstractKType.getJavaType();
        if (javaType instanceof Class) {
            Class cls2 = (Class) javaType;
            cls = cls2.isArray() ? cls2.getComponentType() : Object.class;
        } else if (javaType instanceof GenericArrayType) {
            if (i2 != 0) {
                str = "Array type has been queried for a non-0th argument: ";
                jw0.m6370(abstractKType, str);
                return null;
            }
            cls = ((GenericArrayType) javaType).getGenericComponentType();
        } else {
            if (!(javaType instanceof ParameterizedType)) {
                str = "Non-generic type has been queried for arguments: ";
                jw0.m6370(abstractKType, str);
                return null;
            }
            Type type = convertTypeArgumentToJavaType$lambda$0$1(m9989).get(i2);
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            lowerBounds.getClass();
            Type type2 = (Type) ja.m6225(lowerBounds);
            if (type2 == null) {
                Type[] upperBounds = wildcardType.getUpperBounds();
                upperBounds.getClass();
                cls = (Type) ja.m6228(upperBounds);
            } else {
                cls = type2;
            }
        }
        cls.getClass();
        return cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List convertTypeArgumentToJavaType$lambda$0$0(AbstractKType abstractKType) {
        Type javaType = abstractKType.getJavaType();
        javaType.getClass();
        return ReflectClassUtilKt.getParameterizedTypeArguments(javaType);
    }

    private static final List<Type> convertTypeArgumentToJavaType$lambda$0$1(s71 s71Var) {
        return (List) s71Var.getValue();
    }

    public static final KClass<?> loadKClass(ClassLoader classLoader, String str) {
        classLoader.getClass();
        str.getClass();
        Class loadClass$default = UtilKt.loadClass$default(classLoader, toClassId(str), 0, 2, null);
        if (loadClass$default != null) {
            return a42.f2510.getOrCreateKotlinClass(loadClass$default);
        }
        return null;
    }

    private static final Annotation toAnnotation(KmAnnotation kmAnnotation, ClassLoader classLoader) {
        Class loadClass$default = UtilKt.loadClass$default(classLoader, toClassId(kmAnnotation.getClassName()), 0, 2, null);
        if (loadClass$default == null) {
            mw.m7331(kmAnnotation.getClassName(), "Annotation class not found: ");
            return null;
        }
        Map<String, KmAnnotationArgument> arguments = kmAnnotation.getArguments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kh1.m6547(arguments.size()));
        Iterator<T> it = arguments.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), toAnnotationArgument((KmAnnotationArgument) entry.getValue(), kmAnnotation.getClassName(), (String) entry.getKey(), classLoader));
        }
        Object createAnnotationInstance$default = AnnotationConstructorCallerKt.createAnnotationInstance$default(loadClass$default, linkedHashMap, null, 4, null);
        createAnnotationInstance$default.getClass();
        return (Annotation) createAnnotationInstance$default;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0084, code lost:
    
        if (r4 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0142, code lost:
    
        if (r11 == false) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final Object toAnnotationArgument(KmAnnotationArgument kmAnnotationArgument, String str, String str2, ClassLoader classLoader) {
        Class<?> loadClass$default;
        String className;
        String str3;
        List<KParameter> parameters;
        KType type;
        if (kmAnnotationArgument instanceof KmAnnotationArgument.AnnotationValue) {
            return toAnnotation(((KmAnnotationArgument.AnnotationValue) kmAnnotationArgument).getAnnotation(), classLoader);
        }
        int i2 = 0;
        if (!(kmAnnotationArgument instanceof KmAnnotationArgument.ArrayKClassValue)) {
            if (kmAnnotationArgument instanceof KmAnnotationArgument.ArrayValue) {
                KClass<?> loadKClass = loadKClass(classLoader, str);
                if (loadKClass != null) {
                    if (!gi.m5602(loadKClass).isAnnotation()) {
                        loadKClass = null;
                    }
                    if (loadKClass != null) {
                        KFunction kFunction = (KFunction) lr.m6842(loadKClass.getConstructors());
                        if (kFunction != null && (parameters = kFunction.getParameters()) != null) {
                            Iterator<T> it = parameters.iterator();
                            boolean z = false;
                            Object obj = null;
                            while (true) {
                                if (it.hasNext()) {
                                    Object next = it.next();
                                    if (y21.m9980(((KParameter) next).getName(), str2)) {
                                        if (z) {
                                            break;
                                        }
                                        z = true;
                                        obj = next;
                                    }
                                }
                            }
                            obj = null;
                            KParameter kParameter = (KParameter) obj;
                            if (kParameter != null && (type = kParameter.getType()) != null) {
                                KClassifier classifier = type.getClassifier();
                                KClass kClass = classifier instanceof KClass ? (KClass) classifier : null;
                                if (kClass != null) {
                                    Class m5602 = gi.m5602(kClass);
                                    KmAnnotationArgument.ArrayValue arrayValue = (KmAnnotationArgument.ArrayValue) kmAnnotationArgument;
                                    Object newInstance = Array.newInstance(y21.m9980(m5602.getComponentType(), KClass.class) ? Class.class : m5602.getComponentType(), arrayValue.getElements().size());
                                    Iterator<T> it2 = arrayValue.getElements().iterator();
                                    while (it2.hasNext()) {
                                        Array.set(newInstance, i2, toAnnotationArgument((KmAnnotationArgument) it2.next(), str, null, classLoader));
                                        i2++;
                                    }
                                    newInstance.getClass();
                                    return newInstance;
                                }
                                jw0.m6370(type, "Array parameter type is not a class: ");
                            }
                        }
                        jw0.m6356("No parameter ", str2, " found in annotation constructor of ", str);
                    }
                }
                throw new KotlinReflectionInternalError(f30.m5292("Not an annotation class: ", str));
            }
            if (kmAnnotationArgument instanceof KmAnnotationArgument.EnumValue) {
                KmAnnotationArgument.EnumValue enumValue = (KmAnnotationArgument.EnumValue) kmAnnotationArgument;
                Class loadClass$default2 = UtilKt.loadClass$default(classLoader, toClassId(enumValue.getEnumClassName()), 0, 2, null);
                if (loadClass$default2 != null) {
                    Object[] enumConstants = loadClass$default2.getEnumConstants();
                    enumConstants.getClass();
                    int length = enumConstants.length;
                    boolean z2 = false;
                    Object obj2 = null;
                    while (true) {
                        if (i2 < length) {
                            Object obj3 = enumConstants[i2];
                            obj3.getClass();
                            if (y21.m9980(((Enum) obj3).name(), enumValue.getEnumEntryName())) {
                                if (z2) {
                                    break;
                                }
                                z2 = true;
                                obj2 = obj3;
                            }
                            i2++;
                        }
                    }
                    obj2 = null;
                    if (obj2 != null) {
                        return obj2;
                    }
                    throw new KotlinReflectionInternalError("Unresolved enum entry: " + enumValue.getEnumClassName() + '.' + enumValue.getEnumEntryName());
                }
                className = enumValue.getEnumClassName();
                str3 = "Unresolved enum class: ";
            } else {
                if (kmAnnotationArgument instanceof KmAnnotationArgument.KClassValue) {
                    KmAnnotationArgument.KClassValue kClassValue = (KmAnnotationArgument.KClassValue) kmAnnotationArgument;
                    loadClass$default = UtilKt.loadClass$default(classLoader, toClassId(kClassValue.getClassName()), 0, 2, null);
                    if (loadClass$default == null) {
                        className = kClassValue.getClassName();
                        str3 = "Unresolved class: ";
                    }
                    return loadClass$default;
                }
                if (kmAnnotationArgument instanceof KmAnnotationArgument.LiteralValue) {
                    return ((KmAnnotationArgument.LiteralValue) kmAnnotationArgument).getValue();
                }
                jw0.m6365();
            }
            return null;
        }
        KmAnnotationArgument.ArrayKClassValue arrayKClassValue = (KmAnnotationArgument.ArrayKClassValue) kmAnnotationArgument;
        KClass<?> loadKClass2 = loadKClass(classLoader, arrayKClassValue.getClassName());
        if (loadKClass2 != null) {
            loadClass$default = gi.m5602(loadKClass2);
            int arrayDimensionCount = arrayKClassValue.getArrayDimensionCount();
            while (i2 < arrayDimensionCount) {
                loadClass$default = UtilKt.createArrayType(loadClass$default);
                i2++;
            }
            return loadClass$default;
        }
        className = arrayKClassValue.getClassName();
        str3 = "Unresolved class: ";
        mw.m7331(className, str3);
        return null;
    }

    public static final ClassId toClassId(String str) {
        str.getClass();
        boolean m6307 = jj2.m6307(str, ".", false);
        if (m6307) {
            str = str.substring(1);
        }
        int m3984 = cj2.m3984(str, '/', 0, 6);
        String replace = (m3984 == -1 ? "" : str.substring(0, m3984)).replace('/', '.');
        replace.getClass();
        return new ClassId(new FqName(replace), new FqName(cj2.m3994('/', str)), m6307);
    }

    private static final KClassifier toClassifier(KmClassifier kmClassifier, ClassLoader classLoader, TypeParameterTable typeParameterTable, List<KTypeProjection> list) {
        if (kmClassifier instanceof KmClassifier.Class) {
            KmClassifier.Class r2 = (KmClassifier.Class) kmClassifier;
            if (y21.m9980(r2.getName(), "kotlin/Array")) {
                KType type = ((KTypeProjection) lr.m6841(list)).getType();
                if (type == null) {
                    type = StandardKTypes.INSTANCE.getANY();
                }
                return gi.m5601(UtilKt.createArrayType(gi.m5602(KTypesJvm.getJvmErasure(type))));
            }
            KClass<?> loadKClass = loadKClass(classLoader, r2.getName());
            if (loadKClass != null) {
                return loadKClass;
            }
            mw.m7331(r2.getName(), "Class not found: ");
            return null;
        }
        if (kmClassifier instanceof KmClassifier.TypeAlias) {
            return new KTypeAliasImpl(toClassId(((KmClassifier.TypeAlias) kmClassifier).getName()).asSingleFqName());
        }
        if (!(kmClassifier instanceof KmClassifier.TypeParameter)) {
            jw0.m6365();
            return null;
        }
        KmClassifier.TypeParameter typeParameter = (KmClassifier.TypeParameter) kmClassifier;
        KTypeParameter kTypeParameter = typeParameterTable.get(typeParameter.getId());
        if (kTypeParameter != null) {
            return kTypeParameter;
        }
        throw new KotlinReflectionInternalError("Type parameter not found: " + typeParameter.getId());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i.z32] */
    public static final KType toKType(KmType kmType, final ClassLoader classLoader, final TypeParameterTable typeParameterTable, final lq0 lq0Var) {
        kmType.getClass();
        classLoader.getClass();
        typeParameterTable.getClass();
        final ?? obj = new Object();
        cd2 m5114 = ed2.m5114(kmType, new mq0() { // from class: kotlin.reflect.jvm.internal.ConvertFromMetadataKt$$Lambda$0
            @Override // i.mq0
            public Object invoke(Object obj2) {
                KmType kType$lambda$0;
                kType$lambda$0 = ConvertFromMetadataKt.toKType$lambda$0((KmType) obj2);
                return kType$lambda$0;
            }
        });
        ConvertFromMetadataKt$$Lambda$1 convertFromMetadataKt$$Lambda$1 = new mq0() { // from class: kotlin.reflect.jvm.internal.ConvertFromMetadataKt$$Lambda$1
            @Override // i.mq0
            public Object invoke(Object obj2) {
                Iterable kType$lambda$1;
                kType$lambda$1 = ConvertFromMetadataKt.toKType$lambda$1((KmType) obj2);
                return kType$lambda$1;
            }
        };
        convertFromMetadataKt$$Lambda$1.getClass();
        List m5121 = ed2.m5121(new v20(new el0(m5114, convertFromMetadataKt$$Lambda$1, gd2.f6109), new oq0(classLoader, typeParameterTable, lq0Var, obj) { // from class: kotlin.reflect.jvm.internal.ConvertFromMetadataKt$$Lambda$2
            private final ClassLoader arg$0;
            private final TypeParameterTable arg$1;
            private final lq0 arg$2;
            private final z32 arg$3;

            {
                this.arg$0 = classLoader;
                this.arg$1 = typeParameterTable;
                this.arg$2 = lq0Var;
                this.arg$3 = obj;
            }

            @Override // i.oq0
            public Object invoke(Object obj2, Object obj3) {
                KTypeProjection kType$lambda$2;
                kType$lambda$2 = ConvertFromMetadataKt.toKType$lambda$2(this.arg$0, this.arg$1, this.arg$2, this.arg$3, ((Number) obj2).intValue(), (KmTypeProjection) obj3);
                return kType$lambda$2;
            }
        }));
        KClassifier classifier = toClassifier(kmType.getClassifier(), classLoader, typeParameterTable, m5121);
        boolean isNullable = Attributes.isNullable(kmType);
        List<KmAnnotation> annotations = JvmExtensionsKt.getAnnotations(kmType);
        ArrayList arrayList = new ArrayList(nr.m7566(annotations, 10));
        Iterator<T> it = annotations.iterator();
        while (it.hasNext()) {
            arrayList.add(toAnnotation((KmAnnotation) it.next(), classLoader));
        }
        KmType abbreviatedType = kmType.getAbbreviatedType();
        KType kType$default = abbreviatedType != null ? toKType$default(abbreviatedType, classLoader, typeParameterTable, null, 4, null) : null;
        boolean isDefinitelyNonNull = Attributes.isDefinitelyNonNull(kmType);
        KmClassifier classifier2 = kmType.getClassifier();
        KmClassifier.Class r13 = classifier2 instanceof KmClassifier.Class ? (KmClassifier.Class) classifier2 : null;
        SimpleKType simpleKType = new SimpleKType(classifier, m5121, isNullable, arrayList, kType$default, isDefinitelyNonNull, y21.m9980(r13 != null ? r13.getName() : null, "kotlin/Nothing"), Attributes.isSuspend(kmType), toMutableCollectionKClass(kmType.getClassifier(), classifier), lq0Var);
        obj.f17119 = simpleKType;
        return simpleKType;
    }

    public static /* synthetic */ KType toKType$default(KmType kmType, ClassLoader classLoader, TypeParameterTable typeParameterTable, lq0 lq0Var, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            lq0Var = null;
        }
        return toKType(kmType, classLoader, typeParameterTable, lq0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KmType toKType$lambda$0(KmType kmType) {
        kmType.getClass();
        return kmType.getOuterType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable toKType$lambda$1(KmType kmType) {
        kmType.getClass();
        return kmType.getArguments();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KTypeProjection toKType$lambda$2(ClassLoader classLoader, TypeParameterTable typeParameterTable, lq0 lq0Var, final z32 z32Var, int i2, KmTypeProjection kmTypeProjection) {
        kmTypeProjection.getClass();
        return toKTypeProjection(kmTypeProjection, classLoader, typeParameterTable, lq0Var == null ? null : convertTypeArgumentToJavaType(new lq0(z32Var) { // from class: kotlin.reflect.jvm.internal.ConvertFromMetadataKt$$Lambda$4
            private final z32 arg$0;

            {
                this.arg$0 = z32Var;
            }

            @Override // i.lq0
            public Object invoke() {
                AbstractKType kType$lambda$2$0;
                kType$lambda$2$0 = ConvertFromMetadataKt.toKType$lambda$2$0(this.arg$0);
                return kType$lambda$2$0;
            }
        }, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractKType toKType$lambda$2$0(z32 z32Var) {
        Object obj = z32Var.f17119;
        if (obj != null) {
            return (SimpleKType) obj;
        }
        y21.m10008("result");
        throw null;
    }

    private static final KTypeProjection toKTypeProjection(KmTypeProjection kmTypeProjection, ClassLoader classLoader, TypeParameterTable typeParameterTable, lq0 lq0Var) {
        if (y21.m9980(kmTypeProjection, KmTypeProjection.STAR)) {
            return KTypeProjection.INSTANCE.getSTAR();
        }
        KmVariance variance = kmTypeProjection.getVariance();
        KVariance kVariance = variance != null ? toKVariance(variance) : null;
        KmType type = kmTypeProjection.getType();
        return new KTypeProjection(kVariance, type != null ? toKType(type, classLoader, typeParameterTable, lq0Var) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KVariance toKVariance(KmVariance kmVariance) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[kmVariance.ordinal()];
        if (i2 == 1) {
            return KVariance.IN;
        }
        if (i2 == 2) {
            return KVariance.OUT;
        }
        if (i2 == 3) {
            return KVariance.INVARIANT;
        }
        jw0.m6365();
        return null;
    }

    private static final MutableCollectionKClass<?> toMutableCollectionKClass(KmClassifier kmClassifier, KClassifier kClassifier) {
        String name;
        ClassId classId;
        KmClassifier.Class r2 = kmClassifier instanceof KmClassifier.Class ? (KmClassifier.Class) kmClassifier : null;
        if (r2 == null || (name = r2.getName()) == null || (classId = toClassId(name)) == null || !JavaToKotlinClassMap.INSTANCE.isMutable(classId)) {
            return null;
        }
        FqName asSingleFqName = classId.asSingleFqName();
        kClassifier.getClass();
        return MutableCollectionKClassKt.getMutableCollectionKClass(asSingleFqName, (KClass) kClassifier);
    }

    public static final String toNonLocalSimpleName(String str) {
        str.getClass();
        if (!jj2.m6307(str, ".", false)) {
            return cj2.m3994('.', cj2.m3994('/', str));
        }
        jk.m6317("Local class is not supported: ".concat(str));
        return null;
    }
}
