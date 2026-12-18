package kotlin.reflect.jvm.internal.types;

import i.a42;
import i.b42;
import i.dz1;
import i.f30;
import i.g10;
import i.gi;
import i.jw0;
import i.lq0;
import i.lr;
import i.mq0;
import i.mr;
import i.nr;
import i.xf0;
import i.y21;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.internal.ConvertFromMetadataKt;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.KTypeAliasImpl;
import kotlin.reflect.jvm.internal.KTypeParameterImpl;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.SystemPropertiesKt;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010 \u001a\u00020\u001f*\u00020\u001e2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u001d\u0010*\u001a\u0004\u0018\u00010\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R!\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001f0+8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010.R\u0016\u00108\u001a\u0004\u0018\u0001058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u00109\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u00101R\u0014\u0010:\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00101R\u001a\u0010>\u001a\b\u0012\u0002\b\u0003\u0018\u00010;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u00101R\u0014\u0010@\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u00101¨\u0006A"}, d2 = {"Lkotlin/reflect/jvm/internal/types/DescriptorKType;", "Lkotlin/reflect/jvm/internal/types/AbstractKType;", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "type", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "computeJavaType", "", "isAbbreviation", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;Li/lq0;Z)V", "(Lorg/jetbrains/kotlin/types/KotlinType;Li/lq0;)V", "nullable", "makeNullableAsSpecified", "(Z)Lkotlin/reflect/jvm/internal/types/AbstractKType;", "isDefinitelyNotNull", "makeDefinitelyNotNullAsSpecified", "lowerBoundIfFlexible", "()Lkotlin/reflect/jvm/internal/types/AbstractKType;", "upperBoundIfFlexible", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/reflect/KClassifier;", "convert", "(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/KClassifier;", "Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;", "Lkotlin/reflect/KTypeProjection;", "toKTypeProjection", "(Lkotlin/reflect/jvm/internal/impl/types/TypeProjection;Li/lq0;)Lkotlin/reflect/KTypeProjection;", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "Z", "classifier$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getClassifier", "()Lkotlin/reflect/KClassifier;", "classifier", "", "arguments$delegate", "getArguments", "()Ljava/util/List;", "arguments", "isMarkedNullable", "()Z", "", "getAnnotations", "annotations", "Lkotlin/reflect/KType;", "getAbbreviation", "()Lkotlin/reflect/KType;", "abbreviation", "isDefinitelyNotNullType", "isNothingType", "Lkotlin/reflect/KClass;", "getMutableCollectionClass", "()Lkotlin/reflect/KClass;", "mutableCollectionClass", "isSuspendFunctionType", "isRawType", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DescriptorKType extends AbstractKType {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;

    /* renamed from: arguments$delegate, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal arguments;

    /* renamed from: classifier$delegate, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal classifier;
    private final boolean isAbbreviation;
    private final KotlinType type;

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

    static {
        dz1 dz1Var = new dz1(DescriptorKType.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0);
        b42 b42Var = a42.f2510;
        $$delegatedProperties = new KProperty[]{b42Var.property1(dz1Var), f30.O(DescriptorKType.class, "arguments", "getArguments()Ljava/util/List;", 0, b42Var)};
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DescriptorKType(KotlinType kotlinType, lq0 lq0Var) {
        this(kotlinType, lq0Var, false);
        kotlinType.getClass();
    }

    public /* synthetic */ DescriptorKType(KotlinType kotlinType, lq0 lq0Var, int i2, g10 g10Var) {
        this(kotlinType, (i2 & 2) != 0 ? null : lq0Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DescriptorKType(KotlinType kotlinType, final lq0 lq0Var, boolean z) {
        super(lq0Var);
        kotlinType.getClass();
        this.type = kotlinType;
        this.isAbbreviation = z;
        this.classifier = ReflectProperties.lazySoft(new lq0(this) { // from class: kotlin.reflect.jvm.internal.types.DescriptorKType$$Lambda$0
            private final DescriptorKType arg$0;

            {
                this.arg$0 = this;
            }

            @Override // i.lq0
            public Object invoke() {
                KClassifier classifier_delegate$lambda$0;
                classifier_delegate$lambda$0 = DescriptorKType.classifier_delegate$lambda$0(this.arg$0);
                return classifier_delegate$lambda$0;
            }
        });
        this.arguments = ReflectProperties.lazySoft(new lq0(this, lq0Var) { // from class: kotlin.reflect.jvm.internal.types.DescriptorKType$$Lambda$1
            private final DescriptorKType arg$0;
            private final lq0 arg$1;

            {
                this.arg$0 = this;
                this.arg$1 = lq0Var;
            }

            @Override // i.lq0
            public Object invoke() {
                List arguments_delegate$lambda$0;
                arguments_delegate$lambda$0 = DescriptorKType.arguments_delegate$lambda$0(this.arg$0, this.arg$1);
                return arguments_delegate$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _get_mutableCollectionClass_$lambda$0(ClassDescriptor classDescriptor, MutableCollectionKClass mutableCollectionKClass) {
        mutableCollectionKClass.getClass();
        List<TypeParameterDescriptor> declaredTypeParameters = classDescriptor.getDeclaredTypeParameters();
        declaredTypeParameters.getClass();
        ArrayList arrayList = new ArrayList(nr.m7566(declaredTypeParameters, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : declaredTypeParameters) {
            typeParameterDescriptor.getClass();
            arrayList.add(new KTypeParameterImpl(mutableCollectionKClass, typeParameterDescriptor));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final List _get_mutableCollectionClass_$lambda$1(ClassDescriptor classDescriptor, MutableCollectionKClass mutableCollectionKClass) {
        mutableCollectionKClass.getClass();
        Collection<KotlinType> mo11014getSupertypes = classDescriptor.getTypeConstructor().mo11014getSupertypes();
        mo11014getSupertypes.getClass();
        ArrayList arrayList = new ArrayList(nr.m7566(mo11014getSupertypes, 10));
        Iterator<T> it = mo11014getSupertypes.iterator();
        while (it.hasNext()) {
            arrayList.add(new DescriptorKType((KotlinType) it.next(), null, 2, 0 == true ? 1 : 0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List arguments_delegate$lambda$0(final DescriptorKType descriptorKType, lq0 lq0Var) {
        List<TypeProjection> arguments = descriptorKType.type.getArguments();
        if (arguments.isEmpty()) {
            return xf0.f16260;
        }
        ArrayList arrayList = new ArrayList(nr.m7566(arguments, 10));
        int i2 = 0;
        for (Object obj : arguments) {
            int i3 = i2 + 1;
            lq0 lq0Var2 = null;
            if (i2 < 0) {
                mr.m7317();
                throw null;
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            if (lq0Var != null) {
                lq0Var2 = ConvertFromMetadataKt.convertTypeArgumentToJavaType(new lq0(descriptorKType) { // from class: kotlin.reflect.jvm.internal.types.DescriptorKType$$Lambda$4
                    private final DescriptorKType arg$0;

                    {
                        this.arg$0 = descriptorKType;
                    }

                    @Override // i.lq0
                    public Object invoke() {
                        AbstractKType arguments_delegate$lambda$0$0$0;
                        arguments_delegate$lambda$0$0$0 = DescriptorKType.arguments_delegate$lambda$0$0$0(this.arg$0);
                        return arguments_delegate$lambda$0$0$0;
                    }
                }, i2);
            }
            arrayList.add(descriptorKType.toKTypeProjection(typeProjection, lq0Var2));
            i2 = i3;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractKType arguments_delegate$lambda$0$0$0(DescriptorKType descriptorKType) {
        return descriptorKType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KClassifier classifier_delegate$lambda$0(DescriptorKType descriptorKType) {
        return descriptorKType.convert(descriptorKType.type);
    }

    private final KClassifier convert(KotlinType type) {
        Class<?> primitiveByWrapper;
        KotlinType type2;
        if (this.isAbbreviation) {
            ClassifierDescriptor mo11013getDeclarationDescriptor = type.getConstructor().mo11013getDeclarationDescriptor();
            NotFoundClasses.MockClassDescriptor mockClassDescriptor = mo11013getDeclarationDescriptor instanceof NotFoundClasses.MockClassDescriptor ? (NotFoundClasses.MockClassDescriptor) mo11013getDeclarationDescriptor : null;
            if (mockClassDescriptor != null) {
                return new KTypeAliasImpl(DescriptorUtilsKt.getFqNameSafe(mockClassDescriptor));
            }
        }
        ClassifierDescriptor mo11013getDeclarationDescriptor2 = type.getConstructor().mo11013getDeclarationDescriptor();
        if (!(mo11013getDeclarationDescriptor2 instanceof ClassDescriptor)) {
            if (mo11013getDeclarationDescriptor2 instanceof TypeParameterDescriptor) {
                return new KTypeParameterImpl(null, (TypeParameterDescriptor) mo11013getDeclarationDescriptor2);
            }
            return null;
        }
        Class<?> javaClass = UtilKt.toJavaClass((ClassDescriptor) mo11013getDeclarationDescriptor2);
        if (javaClass == null) {
            return null;
        }
        if (!KotlinBuiltIns.isArray(type)) {
            if (!TypeUtils.isNullableType(type) && (primitiveByWrapper = ReflectClassUtilKt.getPrimitiveByWrapper(javaClass)) != null) {
                javaClass = primitiveByWrapper;
            }
            return new KClassImpl(javaClass);
        }
        TypeProjection typeProjection = (TypeProjection) lr.m6833(type.getArguments());
        if (typeProjection == null || (type2 = typeProjection.getType()) == null) {
            return new KClassImpl(javaClass);
        }
        KClassifier convert = convert(TypeUtilsKt.makeNullable(type2));
        if (convert != null) {
            return new KClassImpl(UtilKt.createArrayType(gi.m5602(KTypesJvm.getJvmErasure(convert))));
        }
        jw0.m6370(this, "Cannot determine classifier for array element type: ");
        return null;
    }

    private final KTypeProjection toKTypeProjection(TypeProjection typeProjection, lq0 lq0Var) {
        if (typeProjection.isStarProjection()) {
            return KTypeProjection.INSTANCE.getSTAR();
        }
        KotlinType type = typeProjection.getType();
        type.getClass();
        DescriptorKType descriptorKType = new DescriptorKType(type, lq0Var);
        int i2 = WhenMappings.$EnumSwitchMapping$0[typeProjection.getProjectionKind().ordinal()];
        if (i2 == 1) {
            return KTypeProjection.INSTANCE.invariant(descriptorKType);
        }
        if (i2 == 2) {
            return KTypeProjection.INSTANCE.contravariant(descriptorKType);
        }
        if (i2 == 3) {
            return KTypeProjection.INSTANCE.covariant(descriptorKType);
        }
        jw0.m6365();
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public boolean equals(Object other) {
        if (!SystemPropertiesKt.getUseK1Implementation()) {
            return super.equals(other);
        }
        if (other instanceof DescriptorKType) {
            DescriptorKType descriptorKType = (DescriptorKType) other;
            if (y21.m9980(this.type, descriptorKType.type) && y21.m9980(getClassifier(), descriptorKType.getClassifier()) && y21.m9980(getArguments(), descriptorKType.getArguments())) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public KType getAbbreviation() {
        SimpleType abbreviation = SpecialTypesKt.getAbbreviation(this.type);
        if (abbreviation != null) {
            return new DescriptorKType(abbreviation, getComputeJavaType(), true);
        }
        return null;
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        return UtilKt.computeAnnotations(this.type);
    }

    @Override // kotlin.reflect.KType
    public List<KTypeProjection> getArguments() {
        T value = this.arguments.getValue(this, $$delegatedProperties[1]);
        value.getClass();
        return (List) value;
    }

    @Override // kotlin.reflect.KType
    public KClassifier getClassifier() {
        return (KClassifier) this.classifier.getValue(this, $$delegatedProperties[0]);
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public KClass<?> getMutableCollectionClass() {
        ClassifierDescriptor mo11013getDeclarationDescriptor = this.type.getConstructor().mo11013getDeclarationDescriptor();
        final ClassDescriptor classDescriptor = mo11013getDeclarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) mo11013getDeclarationDescriptor : null;
        if (classDescriptor == null || !JavaToKotlinClassMapper.INSTANCE.isMutable(classDescriptor)) {
            return null;
        }
        if (SystemPropertiesKt.getUseK1Implementation()) {
            KClassifier classifier = getClassifier();
            classifier.getClass();
            return new MutableCollectionKClass((KClass) classifier, DescriptorUtilsKt.getFqNameSafe(classDescriptor).asString(), new mq0(classDescriptor) { // from class: kotlin.reflect.jvm.internal.types.DescriptorKType$$Lambda$2
                private final ClassDescriptor arg$0;

                {
                    this.arg$0 = classDescriptor;
                }

                @Override // i.mq0
                public Object invoke(Object obj) {
                    List _get_mutableCollectionClass_$lambda$0;
                    _get_mutableCollectionClass_$lambda$0 = DescriptorKType._get_mutableCollectionClass_$lambda$0(this.arg$0, (MutableCollectionKClass) obj);
                    return _get_mutableCollectionClass_$lambda$0;
                }
            }, new mq0(classDescriptor) { // from class: kotlin.reflect.jvm.internal.types.DescriptorKType$$Lambda$3
                private final ClassDescriptor arg$0;

                {
                    this.arg$0 = classDescriptor;
                }

                @Override // i.mq0
                public Object invoke(Object obj) {
                    List _get_mutableCollectionClass_$lambda$1;
                    _get_mutableCollectionClass_$lambda$1 = DescriptorKType._get_mutableCollectionClass_$lambda$1(this.arg$0, (MutableCollectionKClass) obj);
                    return _get_mutableCollectionClass_$lambda$1;
                }
            });
        }
        FqName fqNameSafe = DescriptorUtilsKt.getFqNameSafe(classDescriptor);
        KClassifier classifier2 = getClassifier();
        classifier2.getClass();
        return MutableCollectionKClassKt.getMutableCollectionKClass(fqNameSafe, (KClass) classifier2);
    }

    public final KotlinType getType() {
        return this.type;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public int hashCode() {
        if (!SystemPropertiesKt.getUseK1Implementation()) {
            return super.hashCode();
        }
        int hashCode = this.type.hashCode() * 31;
        KClassifier classifier = getClassifier();
        return getArguments().hashCode() + ((hashCode + (classifier != null ? classifier.hashCode() : 0)) * 31);
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    /* renamed from: isDefinitelyNotNullType */
    public boolean getIsDefinitelyNotNullType() {
        return SpecialTypesKt.isDefinitelyNotNullType(this.type);
    }

    @Override // kotlin.reflect.KType
    /* renamed from: isMarkedNullable */
    public boolean getIsMarkedNullable() {
        return this.type.isMarkedNullable();
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    /* renamed from: isNothingType */
    public boolean getIsNothingType() {
        return KotlinBuiltIns.isNothingOrNullableNothing(this.type);
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    /* renamed from: isRawType */
    public boolean getIsRawType() {
        return this.type instanceof RawType;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    /* renamed from: isSuspendFunctionType */
    public boolean getIsSuspendFunctionType() {
        return FunctionTypesKt.isSuspendFunctionType(this.type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    /* renamed from: lowerBoundIfFlexible */
    public AbstractKType getLowerBound() {
        UnwrappedType unwrap = this.type.unwrap();
        lq0 lq0Var = null;
        Object[] objArr = 0;
        if (unwrap instanceof FlexibleType) {
            return new DescriptorKType(((FlexibleType) unwrap).getLowerBound(), lq0Var, 2, objArr == true ? 1 : 0);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r7 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0012, code lost:
    
        if (r7 != null) goto L14;
     */
    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractKType makeDefinitelyNotNullAsSpecified(boolean isDefinitelyNotNull) {
        KotlinType original;
        if (isDefinitelyNotNull) {
            original = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$default(DefinitelyNotNullType.Companion, this.type.unwrap(), true, false, 4, null);
        } else {
            KotlinType kotlinType = this.type;
            DefinitelyNotNullType definitelyNotNullType = kotlinType instanceof DefinitelyNotNullType ? (DefinitelyNotNullType) kotlinType : null;
            if (definitelyNotNullType != null) {
                original = definitelyNotNullType.getOriginal();
            }
            original = this.type;
        }
        return new DescriptorKType(original, getComputeJavaType());
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    public AbstractKType makeNullableAsSpecified(boolean nullable) {
        if (!FlexibleTypesKt.isFlexible(this.type) && getIsMarkedNullable() == nullable) {
            return this;
        }
        KotlinType makeNullableAsSpecified = TypeUtils.makeNullableAsSpecified(this.type, nullable);
        makeNullableAsSpecified.getClass();
        return new DescriptorKType(makeNullableAsSpecified, getComputeJavaType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.types.AbstractKType
    /* renamed from: upperBoundIfFlexible */
    public AbstractKType getUpperBound() {
        UnwrappedType unwrap = this.type.unwrap();
        lq0 lq0Var = null;
        Object[] objArr = 0;
        if (unwrap instanceof FlexibleType) {
            return new DescriptorKType(((FlexibleType) unwrap).getUpperBound(), lq0Var, 2, objArr == true ? 1 : 0);
        }
        return null;
    }
}
