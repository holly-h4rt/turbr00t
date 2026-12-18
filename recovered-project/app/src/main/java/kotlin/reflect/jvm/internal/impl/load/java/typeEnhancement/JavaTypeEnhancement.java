package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import i.ja;
import i.jw0;
import i.mq0;
import i.nr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JavaTypeEnhancement {
    private final JavaResolverSettings javaResolverSettings;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Result {
        private final int subtreeSize;
        private final KotlinType type;

        public Result(KotlinType kotlinType, int i2) {
            this.type = kotlinType;
            this.subtreeSize = i2;
        }

        public final int getSubtreeSize() {
            return this.subtreeSize;
        }

        public final KotlinType getType() {
            return this.type;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class SimpleResult {
        private final boolean forWarnings;
        private final int subtreeSize;
        private final SimpleType type;

        public SimpleResult(SimpleType simpleType, int i2, boolean z) {
            this.type = simpleType;
            this.subtreeSize = i2;
            this.forWarnings = z;
        }

        public final boolean getForWarnings() {
            return this.forWarnings;
        }

        public final int getSubtreeSize() {
            return this.subtreeSize;
        }

        public final SimpleType getType() {
            return this.type;
        }
    }

    public JavaTypeEnhancement(JavaResolverSettings javaResolverSettings) {
        javaResolverSettings.getClass();
        this.javaResolverSettings = javaResolverSettings;
    }

    private final SimpleResult enhanceInflexible(SimpleType simpleType, mq0 mq0Var, int i2, TypeComponentPosition typeComponentPosition, boolean z, boolean z2) {
        ClassifierDescriptor mo11013getDeclarationDescriptor;
        ClassifierDescriptor enhanceMutability;
        Boolean enhancedNullability;
        TypeConstructor constructor;
        EnhancedTypeAnnotations enhancedTypeAnnotations;
        Annotations compositeAnnotationsOrSingle;
        Boolean bool;
        Result result;
        TypeProjection typeProjection;
        KotlinType type;
        mq0 mq0Var2 = mq0Var;
        boolean shouldEnhance = TypeComponentPositionKt.shouldEnhance(typeComponentPosition);
        boolean z3 = (z2 && z) ? false : true;
        KotlinType kotlinType = null;
        if ((shouldEnhance || !simpleType.getArguments().isEmpty()) && (mo11013getDeclarationDescriptor = simpleType.getConstructor().mo11013getDeclarationDescriptor()) != null) {
            JavaTypeQualifiers javaTypeQualifiers = (JavaTypeQualifiers) mq0Var2.invoke(Integer.valueOf(i2));
            enhanceMutability = TypeEnhancementKt.enhanceMutability(mo11013getDeclarationDescriptor, javaTypeQualifiers, typeComponentPosition);
            enhancedNullability = TypeEnhancementKt.getEnhancedNullability(javaTypeQualifiers, typeComponentPosition);
            if (enhanceMutability == null || (constructor = enhanceMutability.getTypeConstructor()) == null) {
                constructor = simpleType.getConstructor();
            }
            TypeConstructor typeConstructor = constructor;
            int i3 = i2 + 1;
            List<TypeProjection> arguments = simpleType.getArguments();
            List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
            parameters.getClass();
            Iterator<T> it = arguments.iterator();
            Iterator<T> it2 = parameters.iterator();
            ArrayList arrayList = new ArrayList(Math.min(nr.m7566(arguments, 10), nr.m7566(parameters, 10)));
            while (it.hasNext() && it2.hasNext()) {
                Object next = it.next();
                TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) it2.next();
                TypeProjection typeProjection2 = (TypeProjection) next;
                if (z3) {
                    bool = enhancedNullability;
                    if (!typeProjection2.isStarProjection()) {
                        result = enhancePossiblyFlexible(typeProjection2.getType().unwrap(), mq0Var2, i3, z2);
                    } else if (((JavaTypeQualifiers) mq0Var2.invoke(Integer.valueOf(i3))).getNullability() == NullabilityQualifier.FORCE_FLEXIBILITY) {
                        UnwrappedType unwrap = typeProjection2.getType().unwrap();
                        result = new Result(KotlinTypeFactory.flexibleType(FlexibleTypesKt.lowerIfFlexible(unwrap).makeNullableAsSpecified(false), FlexibleTypesKt.upperIfFlexible(unwrap).makeNullableAsSpecified(true)), 1);
                    } else {
                        result = new Result(null, 1);
                    }
                } else {
                    bool = enhancedNullability;
                    result = new Result(kotlinType, 0);
                }
                i3 += result.getSubtreeSize();
                if (result.getType() != null) {
                    type = result.getType();
                } else {
                    if (enhanceMutability == null) {
                        typeProjection = null;
                    } else if (typeProjection2.isStarProjection()) {
                        typeProjection = TypeUtils.makeStarProjection(typeParameterDescriptor);
                    } else {
                        type = typeProjection2.getType();
                        type.getClass();
                    }
                    arrayList.add(typeProjection);
                    mq0Var2 = mq0Var;
                    enhancedNullability = bool;
                    kotlinType = null;
                }
                Variance projectionKind = typeProjection2.getProjectionKind();
                projectionKind.getClass();
                typeProjection = TypeUtilsKt.createProjection(type, projectionKind, typeParameterDescriptor);
                arrayList.add(typeProjection);
                mq0Var2 = mq0Var;
                enhancedNullability = bool;
                kotlinType = null;
            }
            Boolean bool2 = enhancedNullability;
            int i4 = i3 - i2;
            if (enhanceMutability == null && bool2 == null) {
                if (!arrayList.isEmpty()) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((TypeProjection) it3.next()) == null) {
                        }
                    }
                }
                return new SimpleResult(null, i4, false);
            }
            Annotations annotations = simpleType.getAnnotations();
            enhancedTypeAnnotations = TypeEnhancementKt.ENHANCED_MUTABILITY_ANNOTATIONS;
            if (enhanceMutability == null) {
                enhancedTypeAnnotations = null;
            }
            compositeAnnotationsOrSingle = TypeEnhancementKt.compositeAnnotationsOrSingle(ja.m6227(new Annotations[]{annotations, enhancedTypeAnnotations, bool2 != null ? TypeEnhancementKt.getENHANCED_NULLABILITY_ANNOTATIONS() : null}));
            TypeAttributes defaultAttributes = TypeAttributesKt.toDefaultAttributes(compositeAnnotationsOrSingle);
            List<TypeProjection> arguments2 = simpleType.getArguments();
            Iterator it4 = arrayList.iterator();
            Iterator<T> it5 = arguments2.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(nr.m7566(arrayList, 10), nr.m7566(arguments2, 10)));
            while (it4.hasNext() && it5.hasNext()) {
                Object next2 = it4.next();
                TypeProjection typeProjection3 = (TypeProjection) it5.next();
                TypeProjection typeProjection4 = (TypeProjection) next2;
                if (typeProjection4 != null) {
                    typeProjection3 = typeProjection4;
                }
                arrayList2.add(typeProjection3);
            }
            SimpleType simpleType$default = KotlinTypeFactory.simpleType$default(defaultAttributes, typeConstructor, arrayList2, bool2 != null ? bool2.booleanValue() : simpleType.isMarkedNullable(), (KotlinTypeRefiner) null, 16, (Object) null);
            if (javaTypeQualifiers.getDefinitelyNotNull()) {
                simpleType$default = notNullTypeParameter(simpleType$default);
            }
            return new SimpleResult(simpleType$default, i4, bool2 != null && javaTypeQualifiers.isNullabilityQualifierForWarning());
        }
        return new SimpleResult(null, 1, false);
    }

    public static /* synthetic */ SimpleResult enhanceInflexible$default(JavaTypeEnhancement javaTypeEnhancement, SimpleType simpleType, mq0 mq0Var, int i2, TypeComponentPosition typeComponentPosition, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z = false;
        }
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return javaTypeEnhancement.enhanceInflexible(simpleType, mq0Var, i2, typeComponentPosition, z, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        if (r13 == null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Result enhancePossiblyFlexible(UnwrappedType unwrappedType, mq0 mq0Var, int i2, boolean z) {
        KotlinType type;
        KotlinType kotlinType = null;
        if (KotlinTypeKt.isError(unwrappedType)) {
            return new Result(null, 1);
        }
        if (!(unwrappedType instanceof FlexibleType)) {
            if (unwrappedType instanceof SimpleType) {
                SimpleResult enhanceInflexible$default = enhanceInflexible$default(this, (SimpleType) unwrappedType, mq0Var, i2, TypeComponentPosition.INFLEXIBLE, false, z, 8, null);
                return new Result(enhanceInflexible$default.getForWarnings() ? TypeWithEnhancementKt.wrapEnhancement(unwrappedType, enhanceInflexible$default.getType()) : enhanceInflexible$default.getType(), enhanceInflexible$default.getSubtreeSize());
            }
            jw0.m6365();
            return null;
        }
        boolean z2 = unwrappedType instanceof RawType;
        FlexibleType flexibleType = (FlexibleType) unwrappedType;
        SimpleResult enhanceInflexible = enhanceInflexible(flexibleType.getLowerBound(), mq0Var, i2, TypeComponentPosition.FLEXIBLE_LOWER, z2, z);
        SimpleResult enhanceInflexible2 = enhanceInflexible(flexibleType.getUpperBound(), mq0Var, i2, TypeComponentPosition.FLEXIBLE_UPPER, z2, z);
        enhanceInflexible.getSubtreeSize();
        enhanceInflexible2.getSubtreeSize();
        if (enhanceInflexible.getType() != null || enhanceInflexible2.getType() != null) {
            if (enhanceInflexible.getForWarnings() || enhanceInflexible2.getForWarnings()) {
                SimpleType type2 = enhanceInflexible2.getType();
                if (type2 != null) {
                    SimpleType type3 = enhanceInflexible.getType();
                    if (type3 == null) {
                        type3 = type2;
                    }
                    type = KotlinTypeFactory.flexibleType(type3, type2);
                }
                type = enhanceInflexible.getType();
                type.getClass();
                kotlinType = TypeWithEnhancementKt.wrapEnhancement(unwrappedType, type);
            } else if (z2) {
                SimpleType type4 = enhanceInflexible.getType();
                if (type4 == null) {
                    type4 = flexibleType.getLowerBound();
                }
                SimpleType type5 = enhanceInflexible2.getType();
                if (type5 == null) {
                    type5 = flexibleType.getUpperBound();
                }
                kotlinType = new RawTypeImpl(type4, type5);
            } else {
                SimpleType type6 = enhanceInflexible.getType();
                if (type6 == null) {
                    type6 = flexibleType.getLowerBound();
                }
                SimpleType type7 = enhanceInflexible2.getType();
                if (type7 == null) {
                    type7 = flexibleType.getUpperBound();
                }
                kotlinType = KotlinTypeFactory.flexibleType(type6, type7);
            }
        }
        return new Result(kotlinType, enhanceInflexible.getSubtreeSize());
    }

    private final SimpleType notNullTypeParameter(SimpleType simpleType) {
        return this.javaResolverSettings.getCorrectNullabilityForNotNullTypeParameter() ? SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull(simpleType, true) : new NotNullTypeParameterImpl(simpleType);
    }

    public final KotlinType enhance(KotlinType kotlinType, mq0 mq0Var, boolean z) {
        kotlinType.getClass();
        mq0Var.getClass();
        return enhancePossiblyFlexible(kotlinType.unwrap(), mq0Var, 0, z).getType();
    }
}
