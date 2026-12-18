package kotlin.reflect.jvm.internal.impl.name;

import i.bd3;
import i.ja;
import i.kh1;
import i.nr;
import i.ut1;
import i.zw1;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class StandardClassIds {
    private static final ClassId AbstractMap;
    private static final ClassId Annotation;
    private static final ClassId AnnotationRetention;
    private static final ClassId AnnotationTarget;
    private static final ClassId Any;
    private static final ClassId Array;
    private static final ClassId AtomicArray;
    private static final ClassId AtomicBoolean;
    private static final ClassId AtomicInt;
    private static final ClassId AtomicIntArray;
    private static final ClassId AtomicLong;
    private static final ClassId AtomicLongArray;
    private static final ClassId AtomicReference;
    private static final FqName BASE_ANNOTATIONS_JVM_PACKAGE;
    private static final FqName BASE_ANNOTATION_PACKAGE;
    private static final FqName BASE_COLLECTIONS_PACKAGE;
    private static final FqName BASE_CONCURRENT_ATOMICS_PACKAGE;
    private static final FqName BASE_CONCURRENT_PACKAGE;
    private static final FqName BASE_CONTRACTS_PACKAGE;
    private static final FqName BASE_COROUTINES_INTRINSICS_PACKAGE;
    private static final FqName BASE_COROUTINES_PACKAGE;
    private static final FqName BASE_ENUMS_PACKAGE;
    private static final FqName BASE_EXPERIMENTAL_PACKAGE;
    private static final FqName BASE_INTERNAL_IR_PACKAGE;
    private static final FqName BASE_INTERNAL_PACKAGE;
    private static final FqName BASE_JS_PACKAGE;
    private static final FqName BASE_JVM_FUNCTIONS_PACKAGE;
    private static final FqName BASE_JVM_INTERNAL_PACKAGE;
    private static final FqName BASE_JVM_PACKAGE;
    private static final FqName BASE_KOTLIN_PACKAGE;
    private static final FqName BASE_RANGES_PACKAGE;
    private static final FqName BASE_REFLECT_PACKAGE;
    private static final FqName BASE_SEQUENCES_PACKAGE;
    private static final FqName BASE_TEST_PACKAGE;
    private static final FqName BASE_TEXT_PACKAGE;
    private static final ClassId Boolean;
    private static final ClassId Byte;
    private static final ClassId Char;
    private static final ClassId CharIterator;
    private static final ClassId CharRange;
    private static final ClassId CharSequence;
    private static final ClassId Cloneable;
    private static final ClassId Collection;
    private static final ClassId Comparable;
    private static final ClassId Continuation;
    private static final ClassId DeprecationLevel;
    private static final ClassId Double;
    private static final ClassId Enum;
    private static final ClassId EnumEntries;
    private static final ClassId Float;
    private static final ClassId Function;
    public static final StandardClassIds INSTANCE = new StandardClassIds();
    private static final ClassId Int;
    private static final ClassId IntRange;
    private static final ClassId Iterable;
    private static final ClassId Iterator;
    private static final ClassId KCallable;
    private static final ClassId KClass;
    private static final ClassId KFunction;
    private static final ClassId KMutableProperty;
    private static final ClassId KMutableProperty0;
    private static final ClassId KMutableProperty1;
    private static final ClassId KMutableProperty2;
    private static final ClassId KProperty;
    private static final ClassId KProperty0;
    private static final ClassId KProperty1;
    private static final ClassId KProperty2;
    private static final ClassId KType;
    private static final ClassId List;
    private static final ClassId ListIterator;
    private static final ClassId Long;
    private static final ClassId LongRange;
    private static final ClassId Map;
    private static final ClassId MapEntry;
    private static final ClassId MutableCollection;
    private static final ClassId MutableIterable;
    private static final ClassId MutableIterator;
    private static final ClassId MutableList;
    private static final ClassId MutableListIterator;
    private static final ClassId MutableMap;
    private static final ClassId MutableMapEntry;
    private static final ClassId MutableSet;
    private static final ClassId Nothing;
    private static final ClassId Number;
    private static final ClassId Result;
    private static final ClassId Set;
    private static final ClassId Short;
    private static final ClassId String;
    private static final ClassId Throwable;
    private static final ClassId UByte;
    private static final ClassId UInt;
    private static final ClassId ULong;
    private static final ClassId UShort;
    private static final ClassId Unit;
    private static final Set<ClassId> allBuiltinTypes;
    private static final Map<ClassId, ClassId> atomicArrayByPrimitive;
    private static final Map<ClassId, ClassId> atomicByPrimitive;
    private static final Set<FqName> builtInsPackages;
    private static final Set<FqName> builtInsPackagesWithDefaultNamedImport;
    private static final Set<ClassId> constantAllowedTypes;
    private static final Map<ClassId, ClassId> elementTypeByPrimitiveArrayType;
    private static final Map<ClassId, ClassId> elementTypeByUnsignedArrayType;
    private static final Map<ClassId, ClassId> primitiveArrayTypeByElementType;
    private static final Set<ClassId> primitiveTypes;
    private static final Set<ClassId> signedIntegerTypes;
    private static final Map<ClassId, ClassId> unsignedArrayTypeByElementType;
    private static final Set<ClassId> unsignedTypes;

    static {
        FqName fqName = new FqName("kotlin");
        BASE_KOTLIN_PACKAGE = fqName;
        FqName m10441 = zw1.m10441("reflect", fqName);
        BASE_REFLECT_PACKAGE = m10441;
        BASE_EXPERIMENTAL_PACKAGE = zw1.m10441("experimental", fqName);
        FqName m104412 = zw1.m10441("collections", fqName);
        BASE_COLLECTIONS_PACKAGE = m104412;
        BASE_SEQUENCES_PACKAGE = zw1.m10441("sequences", fqName);
        FqName m104413 = zw1.m10441("ranges", fqName);
        BASE_RANGES_PACKAGE = m104413;
        FqName m104414 = zw1.m10441("jvm", fqName);
        BASE_JVM_PACKAGE = m104414;
        BASE_JS_PACKAGE = zw1.m10441("js", fqName);
        BASE_ANNOTATIONS_JVM_PACKAGE = zw1.m10441("jvm", zw1.m10441("annotations", fqName));
        BASE_JVM_INTERNAL_PACKAGE = zw1.m10441("internal", m104414);
        BASE_JVM_FUNCTIONS_PACKAGE = zw1.m10441("functions", m104414);
        FqName m104415 = zw1.m10441("annotation", fqName);
        BASE_ANNOTATION_PACKAGE = m104415;
        FqName m104416 = zw1.m10441("internal", fqName);
        BASE_INTERNAL_PACKAGE = m104416;
        BASE_INTERNAL_IR_PACKAGE = zw1.m10441("ir", m104416);
        FqName m104417 = zw1.m10441("coroutines", fqName);
        BASE_COROUTINES_PACKAGE = m104417;
        BASE_COROUTINES_INTRINSICS_PACKAGE = zw1.m10441("intrinsics", m104417);
        BASE_ENUMS_PACKAGE = zw1.m10441("enums", fqName);
        BASE_CONTRACTS_PACKAGE = zw1.m10441("contracts", fqName);
        FqName m104418 = zw1.m10441("concurrent", fqName);
        BASE_CONCURRENT_PACKAGE = m104418;
        FqName m104419 = zw1.m10441("atomics", m104418);
        BASE_CONCURRENT_ATOMICS_PACKAGE = m104419;
        BASE_TEST_PACKAGE = zw1.m10441("test", fqName);
        BASE_TEXT_PACKAGE = zw1.m10441("text", fqName);
        builtInsPackagesWithDefaultNamedImport = ja.m6219(new FqName[]{fqName, m104412, m104413, m104415});
        builtInsPackages = ja.m6219(new FqName[]{fqName, m104412, m104413, m104415, m10441, m104416, m104417, m104419});
        Nothing = StandardClassIdsKt.access$baseId("Nothing");
        Unit = StandardClassIdsKt.access$baseId("Unit");
        Any = StandardClassIdsKt.access$baseId("Any");
        Enum = StandardClassIdsKt.access$baseId("Enum");
        Annotation = StandardClassIdsKt.access$baseId("Annotation");
        Array = StandardClassIdsKt.access$baseId("Array");
        ClassId access$baseId = StandardClassIdsKt.access$baseId("Boolean");
        Boolean = access$baseId;
        ClassId access$baseId2 = StandardClassIdsKt.access$baseId("Char");
        Char = access$baseId2;
        ClassId access$baseId3 = StandardClassIdsKt.access$baseId("Byte");
        Byte = access$baseId3;
        ClassId access$baseId4 = StandardClassIdsKt.access$baseId("Short");
        Short = access$baseId4;
        ClassId access$baseId5 = StandardClassIdsKt.access$baseId("Int");
        Int = access$baseId5;
        ClassId access$baseId6 = StandardClassIdsKt.access$baseId("Long");
        Long = access$baseId6;
        ClassId access$baseId7 = StandardClassIdsKt.access$baseId("Float");
        Float = access$baseId7;
        ClassId access$baseId8 = StandardClassIdsKt.access$baseId("Double");
        Double = access$baseId8;
        UByte = StandardClassIdsKt.access$unsignedId(access$baseId3);
        UShort = StandardClassIdsKt.access$unsignedId(access$baseId4);
        UInt = StandardClassIdsKt.access$unsignedId(access$baseId5);
        ULong = StandardClassIdsKt.access$unsignedId(access$baseId6);
        CharSequence = StandardClassIdsKt.access$baseId("CharSequence");
        String = StandardClassIdsKt.access$baseId("String");
        Throwable = StandardClassIdsKt.access$baseId("Throwable");
        Cloneable = StandardClassIdsKt.access$baseId("Cloneable");
        KProperty = StandardClassIdsKt.access$reflectId("KProperty");
        KMutableProperty = StandardClassIdsKt.access$reflectId("KMutableProperty");
        KProperty0 = StandardClassIdsKt.access$reflectId("KProperty0");
        KMutableProperty0 = StandardClassIdsKt.access$reflectId("KMutableProperty0");
        KProperty1 = StandardClassIdsKt.access$reflectId("KProperty1");
        KMutableProperty1 = StandardClassIdsKt.access$reflectId("KMutableProperty1");
        KProperty2 = StandardClassIdsKt.access$reflectId("KProperty2");
        KMutableProperty2 = StandardClassIdsKt.access$reflectId("KMutableProperty2");
        KFunction = StandardClassIdsKt.access$reflectId("KFunction");
        KClass = StandardClassIdsKt.access$reflectId("KClass");
        KCallable = StandardClassIdsKt.access$reflectId("KCallable");
        KType = StandardClassIdsKt.access$reflectId("KType");
        Comparable = StandardClassIdsKt.access$baseId("Comparable");
        Number = StandardClassIdsKt.access$baseId("Number");
        Function = StandardClassIdsKt.access$baseId("Function");
        Set<ClassId> m6219 = ja.m6219(new ClassId[]{access$baseId, access$baseId2, access$baseId3, access$baseId4, access$baseId5, access$baseId6, access$baseId7, access$baseId8});
        primitiveTypes = m6219;
        signedIntegerTypes = ja.m6219(new ClassId[]{access$baseId3, access$baseId4, access$baseId5, access$baseId6});
        int m6547 = kh1.m6547(nr.m7566(m6219, 10));
        if (m6547 < 16) {
            m6547 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m6547);
        for (Object obj : m6219) {
            linkedHashMap.put(obj, StandardClassIdsKt.access$primitiveArrayId(((ClassId) obj).getShortClassName()));
        }
        primitiveArrayTypeByElementType = linkedHashMap;
        elementTypeByPrimitiveArrayType = StandardClassIdsKt.access$inverseMap(linkedHashMap);
        Set<ClassId> m62192 = ja.m6219(new ClassId[]{UByte, UShort, UInt, ULong});
        unsignedTypes = m62192;
        int m65472 = kh1.m6547(nr.m7566(m62192, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m65472 >= 16 ? m65472 : 16);
        for (Object obj2 : m62192) {
            linkedHashMap2.put(obj2, StandardClassIdsKt.access$primitiveArrayId(((ClassId) obj2).getShortClassName()));
        }
        unsignedArrayTypeByElementType = linkedHashMap2;
        elementTypeByUnsignedArrayType = StandardClassIdsKt.access$inverseMap(linkedHashMap2);
        Set<ClassId> set = primitiveTypes;
        Set<ClassId> set2 = unsignedTypes;
        LinkedHashSet m3772 = bd3.m3772(set, set2);
        ClassId classId = String;
        constantAllowedTypes = bd3.m3774(m3772, classId);
        Continuation = StandardClassIdsKt.access$coroutinesId("Continuation");
        Iterator = StandardClassIdsKt.access$collectionsId("Iterator");
        Iterable = StandardClassIdsKt.access$collectionsId("Iterable");
        Collection = StandardClassIdsKt.access$collectionsId("Collection");
        List = StandardClassIdsKt.access$collectionsId("List");
        ListIterator = StandardClassIdsKt.access$collectionsId("ListIterator");
        Set = StandardClassIdsKt.access$collectionsId("Set");
        ClassId access$collectionsId = StandardClassIdsKt.access$collectionsId("Map");
        Map = access$collectionsId;
        AbstractMap = StandardClassIdsKt.access$collectionsId("AbstractMap");
        MutableIterator = StandardClassIdsKt.access$collectionsId("MutableIterator");
        CharIterator = StandardClassIdsKt.access$collectionsId("CharIterator");
        MutableIterable = StandardClassIdsKt.access$collectionsId("MutableIterable");
        MutableCollection = StandardClassIdsKt.access$collectionsId("MutableCollection");
        MutableList = StandardClassIdsKt.access$collectionsId("MutableList");
        MutableListIterator = StandardClassIdsKt.access$collectionsId("MutableListIterator");
        MutableSet = StandardClassIdsKt.access$collectionsId("MutableSet");
        ClassId access$collectionsId2 = StandardClassIdsKt.access$collectionsId("MutableMap");
        MutableMap = access$collectionsId2;
        Name identifier = Name.identifier("Entry");
        identifier.getClass();
        MapEntry = access$collectionsId.createNestedClassId(identifier);
        Name identifier2 = Name.identifier("MutableEntry");
        identifier2.getClass();
        MutableMapEntry = access$collectionsId2.createNestedClassId(identifier2);
        Result = StandardClassIdsKt.access$baseId("Result");
        IntRange = StandardClassIdsKt.access$rangesId("IntRange");
        LongRange = StandardClassIdsKt.access$rangesId("LongRange");
        CharRange = StandardClassIdsKt.access$rangesId("CharRange");
        AnnotationRetention = StandardClassIdsKt.access$annotationId("AnnotationRetention");
        AnnotationTarget = StandardClassIdsKt.access$annotationId("AnnotationTarget");
        DeprecationLevel = StandardClassIdsKt.access$baseId("DeprecationLevel");
        EnumEntries = StandardClassIdsKt.access$enumsId("EnumEntries");
        ClassId access$atomicsId = StandardClassIdsKt.access$atomicsId("AtomicBoolean");
        AtomicBoolean = access$atomicsId;
        ClassId access$atomicsId2 = StandardClassIdsKt.access$atomicsId("AtomicInt");
        AtomicInt = access$atomicsId2;
        ClassId access$atomicsId3 = StandardClassIdsKt.access$atomicsId("AtomicLong");
        AtomicLong = access$atomicsId3;
        AtomicReference = StandardClassIdsKt.access$atomicsId("AtomicReference");
        ut1 ut1Var = new ut1(Boolean, access$atomicsId);
        ClassId classId2 = Int;
        ut1 ut1Var2 = new ut1(classId2, access$atomicsId2);
        ClassId classId3 = Long;
        atomicByPrimitive = kh1.m6548(ut1Var, ut1Var2, new ut1(classId3, access$atomicsId3));
        AtomicArray = StandardClassIdsKt.access$atomicsId("AtomicArray");
        ClassId access$atomicsId4 = StandardClassIdsKt.access$atomicsId("AtomicIntArray");
        AtomicIntArray = access$atomicsId4;
        ClassId access$atomicsId5 = StandardClassIdsKt.access$atomicsId("AtomicLongArray");
        AtomicLongArray = access$atomicsId5;
        atomicArrayByPrimitive = kh1.m6548(new ut1(classId2, access$atomicsId4), new ut1(classId3, access$atomicsId5));
        allBuiltinTypes = bd3.m3774(bd3.m3774(bd3.m3774(bd3.m3774(bd3.m3772(set, set2), classId), Unit), Any), Enum);
    }

    private StandardClassIds() {
    }

    public final ClassId getArray() {
        return Array;
    }

    public final FqName getBASE_ANNOTATION_PACKAGE() {
        return BASE_ANNOTATION_PACKAGE;
    }

    public final FqName getBASE_COLLECTIONS_PACKAGE() {
        return BASE_COLLECTIONS_PACKAGE;
    }

    public final FqName getBASE_CONCURRENT_ATOMICS_PACKAGE() {
        return BASE_CONCURRENT_ATOMICS_PACKAGE;
    }

    public final FqName getBASE_COROUTINES_PACKAGE() {
        return BASE_COROUTINES_PACKAGE;
    }

    public final FqName getBASE_ENUMS_PACKAGE() {
        return BASE_ENUMS_PACKAGE;
    }

    public final FqName getBASE_KOTLIN_PACKAGE() {
        return BASE_KOTLIN_PACKAGE;
    }

    public final FqName getBASE_RANGES_PACKAGE() {
        return BASE_RANGES_PACKAGE;
    }

    public final FqName getBASE_REFLECT_PACKAGE() {
        return BASE_REFLECT_PACKAGE;
    }

    public final ClassId getEnumEntries() {
        return EnumEntries;
    }

    public final ClassId getKClass() {
        return KClass;
    }

    public final ClassId getKFunction() {
        return KFunction;
    }

    public final ClassId getMutableList() {
        return MutableList;
    }

    public final ClassId getMutableMap() {
        return MutableMap;
    }

    public final ClassId getMutableSet() {
        return MutableSet;
    }
}
