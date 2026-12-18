package kotlin.reflect.jvm.internal.types;

import i.a42;
import i.c53;
import i.jw0;
import i.lq0;
import i.vk0;
import i.y21;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.SystemPropertiesKt;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.types.FlexibleKType;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0007H\u0002\u001a\u0010\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¨\u0006\t"}, d2 = {"createPlatformKType", "Lkotlin/reflect/KType;", "lowerBound", "upperBound", "createMutableCollectionKType", "type", "readOnlyToMutable", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "createNothingType", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TypeOfImplKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final KType createMutableCollectionKType(KType kType) {
        String qualifiedName;
        kType.getClass();
        lq0 lq0Var = null;
        Object[] objArr = 0;
        if (!SystemPropertiesKt.getUseK1Implementation()) {
            SimpleKType simpleKType = (SimpleKType) kType;
            KClassifier classifier = simpleKType.getClassifier();
            KClass kClass = classifier instanceof KClass ? (KClass) classifier : null;
            if (kClass == null || (qualifiedName = kClass.getQualifiedName()) == null) {
                jw0.m6370(kType, "Non-class type cannot be a mutable collection type: ");
                return null;
            }
            FqName readOnlyToMutable = JavaToKotlinClassMap.INSTANCE.readOnlyToMutable(new FqNameUnsafe(qualifiedName));
            if (readOnlyToMutable != null) {
                return new SimpleKType(simpleKType.getClassifier(), simpleKType.getArguments(), simpleKType.getIsMarkedNullable(), simpleKType.getAnnotations(), simpleKType.getAbbreviation(), simpleKType.getIsDefinitelyNotNullType(), simpleKType.getIsNothingType(), simpleKType.getIsSuspendFunctionType(), MutableCollectionKClassKt.getMutableCollectionKClass(readOnlyToMutable, (KClass) classifier), null, 512, null);
            }
            vk0.m9707(kType, "Not a readonly collection: ");
            return null;
        }
        KotlinType type = ((DescriptorKType) kType).getType();
        if (!(type instanceof SimpleType)) {
            c53.m3926(kType, "Non-simple type cannot be a mutable collection type: ");
            return null;
        }
        ClassifierDescriptor mo11013getDeclarationDescriptor = type.getConstructor().mo11013getDeclarationDescriptor();
        ClassDescriptor classDescriptor = mo11013getDeclarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) mo11013getDeclarationDescriptor : null;
        if (classDescriptor == null) {
            vk0.m9707(kType, "Non-class type cannot be a mutable collection type: ");
            return null;
        }
        SimpleType simpleType = (SimpleType) type;
        TypeConstructor typeConstructor = readOnlyToMutable(classDescriptor).getTypeConstructor();
        typeConstructor.getClass();
        return new DescriptorKType(KotlinTypeFactory.simpleType$default(simpleType, (TypeAttributes) null, typeConstructor, (List) null, false, 26, (Object) null), lq0Var, 2, objArr == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final KType createNothingType(KType kType) {
        String str;
        kType.getClass();
        lq0 lq0Var = null;
        Object[] objArr = 0;
        if (SystemPropertiesKt.getUseK1Implementation()) {
            KotlinType type = ((DescriptorKType) kType).getType();
            if (type instanceof SimpleType) {
                SimpleType simpleType = (SimpleType) type;
                TypeConstructor typeConstructor = TypeUtilsKt.getBuiltIns(type).getNothing().getTypeConstructor();
                typeConstructor.getClass();
                return new DescriptorKType(KotlinTypeFactory.simpleType$default(simpleType, (TypeAttributes) null, typeConstructor, (List) null, false, 26, (Object) null), lq0Var, 2, objArr == true ? 1 : 0);
            }
            str = "Non-simple type cannot be a Nothing type: ";
        } else {
            SimpleKType simpleKType = (SimpleKType) kType;
            if (y21.m9980(simpleKType.getClassifier(), a42.f2510.getOrCreateKotlinClass(Void.class))) {
                return new SimpleKType(simpleKType.getClassifier(), simpleKType.getArguments(), simpleKType.getIsMarkedNullable(), simpleKType.getAnnotations(), simpleKType.getAbbreviation(), simpleKType.getIsDefinitelyNotNullType(), true, simpleKType.getIsSuspendFunctionType(), simpleKType.getMutableCollectionClass(), null, 512, null);
            }
            str = "Nothing type's classifier must be Void::class: ";
        }
        c53.m3926(kType, str);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final KType createPlatformKType(KType kType, KType kType2) {
        kType.getClass();
        kType2.getClass();
        if (!SystemPropertiesKt.getUseK1Implementation()) {
            return FlexibleKType.Companion.create$default(FlexibleKType.INSTANCE, (AbstractKType) kType, (AbstractKType) kType2, false, null, 8, null);
        }
        KotlinType type = ((DescriptorKType) kType).getType();
        type.getClass();
        KotlinType type2 = ((DescriptorKType) kType2).getType();
        type2.getClass();
        return new DescriptorKType(KotlinTypeFactory.flexibleType((SimpleType) type, (SimpleType) type2), null, 2, 0 == true ? 1 : 0);
    }

    private static final ClassDescriptor readOnlyToMutable(ClassDescriptor classDescriptor) {
        FqName readOnlyToMutable = JavaToKotlinClassMap.INSTANCE.readOnlyToMutable(DescriptorUtilsKt.getFqNameUnsafe(classDescriptor));
        if (readOnlyToMutable == null) {
            vk0.m9707(classDescriptor, "Not a readonly collection: ");
            return null;
        }
        ClassDescriptor builtInClassByFqName = DescriptorUtilsKt.getBuiltIns(classDescriptor).getBuiltInClassByFqName(readOnlyToMutable);
        builtInClassByFqName.getClass();
        return builtInClassByFqName;
    }
}
