package kotlin.reflect.jvm.internal;

import i.a42;
import i.gi;
import i.jw0;
import i.mw;
import i.zw2;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmPackagePartSource;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0002\u001a\u0010\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007*\u00020\bH\u0002\u001a\u0010\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n*\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"toKVariance", "Lkotlin/reflect/KVariance;", "Lkotlin/reflect/jvm/internal/impl/types/Variance;", "toContainer", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;", "toKClassImpl", "Lkotlin/reflect/jvm/internal/KClassImpl;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getContainerClass", "Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class KTypeParameterImplKt {

    /* compiled from: RBMods */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ KTypeParameterOwnerImpl access$toContainer(TypeParameterDescriptor typeParameterDescriptor) {
        return toContainer(typeParameterDescriptor);
    }

    public static final /* synthetic */ KVariance access$toKVariance(Variance variance) {
        return toKVariance(variance);
    }

    private static final Class<?> getContainerClass(DeserializedMemberDescriptor deserializedMemberDescriptor) {
        Class<?> klass;
        DeserializedContainerSource containerSource = deserializedMemberDescriptor.getContainerSource();
        JvmPackagePartSource jvmPackagePartSource = containerSource instanceof JvmPackagePartSource ? (JvmPackagePartSource) containerSource : null;
        KotlinJvmBinaryClass knownJvmBinaryClass = jvmPackagePartSource != null ? jvmPackagePartSource.getKnownJvmBinaryClass() : null;
        ReflectKotlinClass reflectKotlinClass = knownJvmBinaryClass instanceof ReflectKotlinClass ? (ReflectKotlinClass) knownJvmBinaryClass : null;
        if (reflectKotlinClass != null && (klass = reflectKotlinClass.getKlass()) != null) {
            return klass;
        }
        jw0.m6370(deserializedMemberDescriptor, "Container of deserialized member is not resolved: ");
        return null;
    }

    public static final KTypeParameterOwnerImpl toContainer(TypeParameterDescriptor typeParameterDescriptor) {
        String str;
        KClassImpl<?> kClassImpl;
        DeclarationDescriptor containingDeclaration = typeParameterDescriptor.getContainingDeclaration();
        containingDeclaration.getClass();
        if (containingDeclaration instanceof ClassDescriptor) {
            return toKClassImpl((ClassDescriptor) containingDeclaration);
        }
        if (containingDeclaration instanceof CallableMemberDescriptor) {
            DeclarationDescriptor containingDeclaration2 = ((CallableMemberDescriptor) containingDeclaration).getContainingDeclaration();
            containingDeclaration2.getClass();
            if (containingDeclaration2 instanceof ClassDescriptor) {
                kClassImpl = toKClassImpl((ClassDescriptor) containingDeclaration2);
            } else {
                DeserializedMemberDescriptor deserializedMemberDescriptor = containingDeclaration instanceof DeserializedMemberDescriptor ? (DeserializedMemberDescriptor) containingDeclaration : null;
                if (deserializedMemberDescriptor != null) {
                    KClass m5601 = gi.m5601(getContainerClass(deserializedMemberDescriptor));
                    m5601.getClass();
                    kClassImpl = (KClassImpl) m5601;
                } else {
                    str = "Non-class callable descriptor must be deserialized: ";
                }
            }
            Object accept = containingDeclaration.accept(new CreateKCallableVisitor(kClassImpl), zw2.f17509);
            accept.getClass();
            return (KTypeParameterOwnerImpl) accept;
        }
        str = "Unknown type parameter container: ";
        jw0.m6370(containingDeclaration, str);
        return null;
    }

    private static final KClassImpl<?> toKClassImpl(ClassDescriptor classDescriptor) {
        Class<?> javaClass = UtilKt.toJavaClass(classDescriptor);
        KClassImpl<?> kClassImpl = (KClassImpl) (javaClass != null ? a42.f2510.getOrCreateKotlinClass(javaClass) : null);
        if (kClassImpl != null) {
            return kClassImpl;
        }
        mw.m7331(classDescriptor.getContainingDeclaration(), "Type parameter container is not resolved: ");
        return null;
    }

    public static final KVariance toKVariance(Variance variance) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[variance.ordinal()];
        if (i2 == 1) {
            return KVariance.INVARIANT;
        }
        if (i2 == 2) {
            return KVariance.IN;
        }
        if (i2 == 3) {
            return KVariance.OUT;
        }
        jw0.m6365();
        return null;
    }
}
