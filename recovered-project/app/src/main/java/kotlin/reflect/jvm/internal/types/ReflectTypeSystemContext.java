package kotlin.reflect.jvm.internal.types;

import i.a42;
import i.ao1;
import i.gi;
import i.jw0;
import i.nr;
import i.vs1;
import i.y21;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.KTypeParameterImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.km.ClassKind;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSubstitutorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0006H\u0016J\u000e\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0016J\f\u0010\t\u001a\u00020\n*\u00020\u0006H\u0016J\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010\f\u001a\u00020\n*\u00020\u0006H\u0016J\u000e\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\bH\u0016J\f\u0010\u000f\u001a\u00020\n*\u00020\u0006H\u0016J\f\u0010\u0010\u001a\u00020\u0005*\u00020\bH\u0016J\f\u0010\u0011\u001a\u00020\u0005*\u00020\bH\u0016J\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u0014H\u0016J\u000e\u0010\u0015\u001a\u0004\u0018\u00010\u0016*\u00020\u0005H\u0016J\f\u0010\u0017\u001a\u00020\u0014*\u00020\u0016H\u0016J\u0014\u0010\u0018\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0019\u001a\u00020\nH\u0016J\f\u0010\u0018\u001a\u00020\u0005*\u00020\u0005H\u0016J\f\u0010\u001a\u001a\u00020\n*\u00020\u0006H\u0016J\u0014\u0010\u001b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001c\u001a\u00020\nH\u0016J\f\u0010\u001d\u001a\u00020\u000b*\u00020\u0005H\u0016J\u0014\u0010\u001b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u001c\u001a\u00020\nH\u0016J\f\u0010\u001e\u001a\u00020\n*\u00020\u0013H\u0016J\f\u0010\u001d\u001a\u00020\u001f*\u00020\u0013H\u0016J\f\u0010 \u001a\u00020!*\u00020\u0013H\u0016J\f\u0010\"\u001a\u00020\n*\u00020\u0013H\u0017J\f\u0010#\u001a\u00020$*\u00020\u001fH\u0016J\f\u0010%\u001a\u00020&*\u00020\u0006H\u0016J\u0014\u0010'\u001a\u00020$*\u00020\u00062\u0006\u0010(\u001a\u00020&H\u0016J\u0012\u0010)\u001a\b\u0012\u0004\u0012\u00020$0**\u00020\u0006H\u0016J\f\u0010+\u001a\u00020\n*\u00020\u0005H\u0016J\f\u0010,\u001a\u00020\n*\u00020\u0005H\u0016J\f\u0010-\u001a\u00020\n*\u00020\u0005H\u0016J\f\u0010.\u001a\u00020\u000b*\u00020\u000bH\u0016J\f\u0010/\u001a\u00020$*\u00020\u0006H\u0016J\u000e\u00100\u001a\u0004\u0018\u00010\u0006*\u00020\u0013H\u0016J\f\u00101\u001a\u00020\n*\u00020$H\u0016J\f\u00102\u001a\u000203*\u00020$H\u0016J\f\u00104\u001a\u000203*\u000205H\u0002J\u000e\u00106\u001a\u0004\u0018\u00010\u0006*\u00020$H\u0016J\u0014\u00107\u001a\u00020$*\u00020$2\u0006\u00108\u001a\u00020\u0006H\u0016J\f\u00109\u001a\u00020&*\u00020\u000bH\u0016J\u0014\u0010:\u001a\u00020;*\u00020\u000b2\u0006\u0010(\u001a\u00020&H\u0016J\u0012\u0010<\u001a\b\u0012\u0004\u0012\u00020;0**\u00020\u000bH\u0016J\u0012\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060>*\u00020\u000bH\u0016J\f\u0010?\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010@\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010A\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010B\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010C\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010D\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010E\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010F\u001a\u00020\n*\u00020\u000bH\u0016J\u000e\u0010G\u001a\u0004\u0018\u00010;*\u00020\u000bH\u0016J\f\u0010H\u001a\u00020\n*\u00020\u000bH\u0016J\f\u00102\u001a\u000203*\u00020;H\u0016J\f\u0010M\u001a\u00020&*\u00020;H\u0016J\u0014\u0010N\u001a\u00020\u0006*\u00020;2\u0006\u0010(\u001a\u00020&H\u0016J\u0012\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00060**\u00020;H\u0016J\f\u0010P\u001a\u00020\u000b*\u00020;H\u0016J\u0016\u0010Q\u001a\u00020\n*\u00020;2\b\u0010R\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u000bH\u0016J\f\u0010V\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010W\u001a\u00020\n*\u00020\u0006H\u0016J\u0012\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00060>*\u00020\u0005H\u0016J\f\u0010Y\u001a\u00020\n*\u00020\u000bH\u0016J\u001a\u0010Z\u001a\u0004\u0018\u00010\u00052\u0006\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020!H\u0016J\u0012\u0010]\u001a\u0004\u0018\u00010\u00062\u0006\u0010[\u001a\u00020\u0006H\u0016J\f\u0010^\u001a\u00020_*\u00020\u0005H\u0016J\f\u0010`\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010a\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010b\u001a\u00020\n*\u00020\u000bH\u0016J\f\u0010c\u001a\u00020\n*\u00020\u0005H\u0016J\u0016\u0010d\u001a\u00020\u00062\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00060>H\u0016J\u0016\u0010d\u001a\u00020\u00142\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00140>H\u0016J\f\u0010f\u001a\u00020\n*\u00020\u0014H\u0016J\u0012\u0010g\u001a\b\u0012\u0004\u0012\u00020h0**\u00020\u0006H\u0016J\u0010\u0010i\u001a\u00020j2\u0006\u0010[\u001a\u00020\u0005H\u0016J\f\u0010k\u001a\u00020\n*\u00020\u0006H\u0016J\u001c\u0010l\u001a\u00020m2\u0012\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060oH\u0016J\b\u0010p\u001a\u00020mH\u0016J\u0014\u0010q\u001a\u00020\u0006*\u00020m2\u0006\u0010[\u001a\u00020\u0006H\u0016J\f\u0010r\u001a\u00020\n*\u00020\u0006H\u0016J\f\u0010s\u001a\u00020t*\u00020uH\u0002R\u001a\u0010I\u001a\u0004\u0018\u00010;*\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006v"}, d2 = {"Lkotlin/reflect/jvm/internal/types/ReflectTypeSystemContext;", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;", "<init>", "()V", "asRigidType", "Lkotlin/reflect/jvm/internal/impl/types/model/RigidTypeMarker;", "Lkotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;", "asFlexibleType", "Lkotlin/reflect/jvm/internal/impl/types/model/FlexibleTypeMarker;", "isError", "", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;", "isUninferredParameter", "asDynamicType", "Lkotlin/reflect/jvm/internal/impl/types/model/DynamicTypeMarker;", "isRawType", "upperBound", "lowerBound", "asCapturedType", "Lkotlin/reflect/jvm/internal/impl/types/model/CapturedTypeMarker;", "Lkotlin/reflect/jvm/internal/impl/types/model/SimpleTypeMarker;", "asDefinitelyNotNullType", "Lkotlin/reflect/jvm/internal/impl/types/model/DefinitelyNotNullTypeMarker;", "original", "makeDefinitelyNotNullOrNotNull", "preserveAttributes", "isMarkedNullable", "withNullability", "nullable", "typeConstructor", "isOldCapturedType", "Lkotlin/reflect/jvm/internal/impl/types/model/CapturedTypeConstructorMarker;", "captureStatus", "Lkotlin/reflect/jvm/internal/impl/types/model/CaptureStatus;", "isProjectionNotNull", "projection", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;", "argumentsCount", "", "getArgument", "index", "getArguments", "", "isStubType", "isStubTypeForVariableInSubtyping", "isStubTypeForBuilderInference", "unwrapStubTypeVariableConstructor", "asTypeArgument", "lowerType", "isStarProjection", "getVariance", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariance;", "convertVariance", "Lkotlin/reflect/KVariance;", "getType", "replaceType", "newType", "parametersCount", "getParameter", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;", "getParameters", "supertypes", "", "isIntersection", "isClassTypeConstructor", "isInterface", "isIntegerLiteralTypeConstructor", "isIntegerLiteralConstantTypeConstructor", "isIntegerConstantOperatorTypeConstructor", "isLocalType", "isAnonymous", "getTypeParameterClassifier", "isTypeParameterTypeConstructor", "typeParameter", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeVariableTypeConstructorMarker;", "getTypeParameter", "(Lorg/jetbrains/kotlin/types/model/TypeVariableTypeConstructorMarker;)Lorg/jetbrains/kotlin/types/model/TypeParameterMarker;", "upperBoundCount", "getUpperBound", "getUpperBounds", "getTypeConstructor", "hasRecursiveBounds", "selfConstructor", "areEqualTypeConstructors", "c1", "c2", "isDenotable", "isNullableType", "possibleIntegerTypes", "isCommonFinalClassConstructor", "captureFromArguments", "type", "status", "captureFromExpression", "asArgumentList", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeArgumentListMarker;", "isAnyConstructor", "isNothingConstructor", "isArrayConstructor", "isSingleClassifierType", "intersectTypes", "types", "isPrimitiveType", "getAttributes", "Lkotlin/reflect/jvm/internal/impl/types/model/AnnotationMarker;", "substitutionSupertypePolicy", "Lkotlin/reflect/jvm/internal/impl/types/TypeCheckerState$SupertypesPolicy;", "isTypeVariableType", "typeSubstitutorByTypeConstructor", "Lkotlin/reflect/jvm/internal/impl/types/model/TypeSubstitutorMarker;", "map", "", "createEmptySubstitutor", "safeSubstitute", "isDynamic", "shouldNotBeCalled", "", "", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ReflectTypeSystemContext implements TypeSystemContext {
    public static final ReflectTypeSystemContext INSTANCE = new ReflectTypeSystemContext();

    /* compiled from: RBMods */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ReflectTypeSystemContext() {
    }

    private final TypeVariance convertVariance(KVariance kVariance) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[kVariance.ordinal()];
        if (i2 == 1) {
            return TypeVariance.INV;
        }
        if (i2 == 2) {
            return TypeVariance.IN;
        }
        if (i2 == 3) {
            return TypeVariance.OUT;
        }
        jw0.m6365();
        return null;
    }

    private final Void shouldNotBeCalled(Object obj) {
        throw new KotlinReflectionInternalError("This method should not be called on " + obj + " with a new kotlin-reflect implementation. Please file an issue at https://kotl.in/issue");
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean areEqualTypeConstructors(TypeConstructorMarker c1, TypeConstructorMarker c2) {
        c1.getClass();
        c2.getClass();
        return c1.equals(c2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public int argumentsCount(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return ((KType) kotlinTypeMarker).getArguments().size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeArgumentListMarker asArgumentList(RigidTypeMarker rigidTypeMarker) {
        rigidTypeMarker.getClass();
        return (TypeArgumentListMarker) rigidTypeMarker;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public CapturedTypeMarker asCapturedType(SimpleTypeMarker simpleTypeMarker) {
        simpleTypeMarker.getClass();
        if (simpleTypeMarker instanceof CapturedTypeMarker) {
            return (CapturedTypeMarker) simpleTypeMarker;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ CapturedTypeMarker asCapturedTypeUnwrappingDnn(RigidTypeMarker rigidTypeMarker) {
        return default$asCapturedTypeUnwrappingDnn(rigidTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public DefinitelyNotNullTypeMarker asDefinitelyNotNullType(RigidTypeMarker rigidTypeMarker) {
        rigidTypeMarker.getClass();
        if ((rigidTypeMarker instanceof AbstractKType) && ((AbstractKType) rigidTypeMarker).getIsDefinitelyNotNullType()) {
            return (DefinitelyNotNullTypeMarker) rigidTypeMarker;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public DynamicTypeMarker asDynamicType(FlexibleTypeMarker flexibleTypeMarker) {
        flexibleTypeMarker.getClass();
        shouldNotBeCalled(flexibleTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public FlexibleTypeMarker asFlexibleType(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        if (!(kotlinTypeMarker instanceof AbstractKType) || ((AbstractKType) kotlinTypeMarker).getLowerBound() == null) {
            return null;
        }
        return (FlexibleTypeMarker) kotlinTypeMarker;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public RigidTypeMarker asRigidType(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        if (asFlexibleType(kotlinTypeMarker) != null) {
            return null;
        }
        return (RigidTypeMarker) kotlinTypeMarker;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeArgumentMarker asTypeArgument(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        shouldNotBeCalled(kotlinTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public RigidTypeMarker captureFromArguments(RigidTypeMarker type, CaptureStatus status) {
        type.getClass();
        status.getClass();
        return (AbstractKType) CapturedKTypeKt.captureKTypeFromArguments((KType) type);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public CaptureStatus captureStatus(CapturedTypeMarker capturedTypeMarker) {
        capturedTypeMarker.getClass();
        return CaptureStatus.FOR_SUBTYPING;
    }

    public CapturedTypeMarker default$asCapturedTypeUnwrappingDnn(RigidTypeMarker rigidTypeMarker) {
        rigidTypeMarker.getClass();
        return asCapturedType(originalIfDefinitelyNotNullable(rigidTypeMarker));
    }

    public List<SimpleTypeMarker> default$fastCorrespondingSupertypes(RigidTypeMarker rigidTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        rigidTypeMarker.getClass();
        typeConstructorMarker.getClass();
        return null;
    }

    public TypeArgumentMarker default$get(TypeArgumentListMarker typeArgumentListMarker, int i2) {
        typeArgumentListMarker.getClass();
        if (typeArgumentListMarker instanceof SimpleTypeMarker) {
            return getArgument((KotlinTypeMarker) typeArgumentListMarker, i2);
        }
        if (typeArgumentListMarker instanceof ArgumentList) {
            TypeArgumentMarker typeArgumentMarker = ((ArgumentList) typeArgumentListMarker).get(i2);
            typeArgumentMarker.getClass();
            return typeArgumentMarker;
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(typeArgumentListMarker);
        ao1.m3532(a42.f2510.getOrCreateKotlinClass(typeArgumentListMarker.getClass()), sb);
        return null;
    }

    public TypeArgumentMarker default$getArgumentOrNull(RigidTypeMarker rigidTypeMarker, int i2) {
        rigidTypeMarker.getClass();
        if (i2 < 0 || i2 >= argumentsCount(rigidTypeMarker)) {
            return null;
        }
        return getArgument(rigidTypeMarker, i2);
    }

    public boolean default$hasFlexibleNullability(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return isMarkedNullable(lowerBoundIfFlexible(kotlinTypeMarker)) != isMarkedNullable(upperBoundIfFlexible(kotlinTypeMarker));
    }

    public boolean default$identicalArguments(RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
        rigidTypeMarker.getClass();
        rigidTypeMarker2.getClass();
        return false;
    }

    public boolean default$isCapturedType(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        RigidTypeMarker asRigidType = asRigidType(kotlinTypeMarker);
        return (asRigidType != null ? asCapturedTypeUnwrappingDnn(asRigidType) : null) != null;
    }

    public boolean default$isClassType(RigidTypeMarker rigidTypeMarker) {
        rigidTypeMarker.getClass();
        return isClassTypeConstructor(typeConstructor(rigidTypeMarker));
    }

    public boolean default$isDefinitelyNotNullType(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        RigidTypeMarker asRigidType = asRigidType(kotlinTypeMarker);
        return (asRigidType != null ? asDefinitelyNotNullType(asRigidType) : null) != null;
    }

    public boolean default$isDefinitelyNotNullType(RigidTypeMarker rigidTypeMarker) {
        rigidTypeMarker.getClass();
        return asDefinitelyNotNullType(rigidTypeMarker) != null;
    }

    public boolean default$isFlexible(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return asFlexibleType(kotlinTypeMarker) != null;
    }

    public boolean default$isFlexibleWithDifferentTypeConstructors(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return !y21.m9980(typeConstructor(lowerBoundIfFlexible(kotlinTypeMarker)), typeConstructor(upperBoundIfFlexible(kotlinTypeMarker)));
    }

    public boolean default$isIntegerLiteralType(RigidTypeMarker rigidTypeMarker) {
        rigidTypeMarker.getClass();
        return isIntegerLiteralTypeConstructor(typeConstructor(rigidTypeMarker));
    }

    public boolean default$isNotNullTypeParameter(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return false;
    }

    public boolean default$isNothing(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return isNothingConstructor(typeConstructor(kotlinTypeMarker)) && !isNullableType(kotlinTypeMarker);
    }

    public RigidTypeMarker default$lowerBoundIfFlexible(KotlinTypeMarker kotlinTypeMarker) {
        RigidTypeMarker lowerBound;
        kotlinTypeMarker.getClass();
        FlexibleTypeMarker asFlexibleType = asFlexibleType(kotlinTypeMarker);
        if (asFlexibleType != null && (lowerBound = lowerBound(asFlexibleType)) != null) {
            return lowerBound;
        }
        RigidTypeMarker asRigidType = asRigidType(kotlinTypeMarker);
        asRigidType.getClass();
        return asRigidType;
    }

    public KotlinTypeMarker default$makeDefinitelyNotNullOrNotNull(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return makeDefinitelyNotNullOrNotNull(kotlinTypeMarker, false);
    }

    public SimpleTypeMarker default$originalIfDefinitelyNotNullable(RigidTypeMarker rigidTypeMarker) {
        SimpleTypeMarker original;
        rigidTypeMarker.getClass();
        DefinitelyNotNullTypeMarker asDefinitelyNotNullType = asDefinitelyNotNullType(rigidTypeMarker);
        return (asDefinitelyNotNullType == null || (original = original(asDefinitelyNotNullType)) == null) ? (SimpleTypeMarker) rigidTypeMarker : original;
    }

    public int default$size(TypeArgumentListMarker typeArgumentListMarker) {
        typeArgumentListMarker.getClass();
        if (typeArgumentListMarker instanceof RigidTypeMarker) {
            return argumentsCount((KotlinTypeMarker) typeArgumentListMarker);
        }
        if (typeArgumentListMarker instanceof ArgumentList) {
            return ((ArgumentList) typeArgumentListMarker).size();
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(typeArgumentListMarker);
        ao1.m3532(a42.f2510.getOrCreateKotlinClass(typeArgumentListMarker.getClass()), sb);
        return 0;
    }

    public TypeConstructorMarker default$typeConstructor(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        RigidTypeMarker asRigidType = asRigidType(kotlinTypeMarker);
        if (asRigidType == null) {
            asRigidType = lowerBoundIfFlexible(kotlinTypeMarker);
        }
        return typeConstructor(asRigidType);
    }

    public RigidTypeMarker default$upperBoundIfFlexible(KotlinTypeMarker kotlinTypeMarker) {
        RigidTypeMarker upperBound;
        kotlinTypeMarker.getClass();
        FlexibleTypeMarker asFlexibleType = asFlexibleType(kotlinTypeMarker);
        if (asFlexibleType != null && (upperBound = upperBound(asFlexibleType)) != null) {
            return upperBound;
        }
        RigidTypeMarker asRigidType = asRigidType(kotlinTypeMarker);
        asRigidType.getClass();
        return asRigidType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ List<SimpleTypeMarker> fastCorrespondingSupertypes(RigidTypeMarker rigidTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        return default$fastCorrespondingSupertypes(rigidTypeMarker, typeConstructorMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ TypeArgumentMarker get(TypeArgumentListMarker typeArgumentListMarker, int i2) {
        return default$get(typeArgumentListMarker, i2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeArgumentMarker getArgument(KotlinTypeMarker kotlinTypeMarker, int i2) {
        kotlinTypeMarker.getClass();
        return new KTypeProjectionAsTypeArgumentMarker(((KType) kotlinTypeMarker).getArguments().get(i2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ TypeArgumentMarker getArgumentOrNull(RigidTypeMarker rigidTypeMarker, int i2) {
        return default$getArgumentOrNull(rigidTypeMarker, i2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public List<TypeArgumentMarker> getArguments(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        shouldNotBeCalled(kotlinTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeParameterMarker getParameter(TypeConstructorMarker typeConstructorMarker, int i2) {
        typeConstructorMarker.getClass();
        KTypeParameter kTypeParameter = CapturedKTypeKt.allTypeParameters((KClass) typeConstructorMarker).get(i2);
        kTypeParameter.getClass();
        return (KTypeParameterImpl) kTypeParameter;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public List<TypeParameterMarker> getParameters(TypeConstructorMarker typeConstructorMarker) {
        typeConstructorMarker.getClass();
        shouldNotBeCalled(typeConstructorMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public KotlinTypeMarker getType(TypeArgumentMarker typeArgumentMarker) {
        typeArgumentMarker.getClass();
        return (KotlinTypeMarker) ((KTypeProjectionAsTypeArgumentMarker) typeArgumentMarker).getValue().getType();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeConstructorMarker getTypeConstructor(TypeParameterMarker typeParameterMarker) {
        typeParameterMarker.getClass();
        shouldNotBeCalled(typeParameterMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeParameterMarker getTypeParameter(TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker) {
        typeVariableTypeConstructorMarker.getClass();
        shouldNotBeCalled(typeVariableTypeConstructorMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeParameterMarker getTypeParameterClassifier(TypeConstructorMarker typeConstructorMarker) {
        typeConstructorMarker.getClass();
        shouldNotBeCalled(typeConstructorMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public List<KotlinTypeMarker> getUpperBounds(TypeParameterMarker typeParameterMarker) {
        typeParameterMarker.getClass();
        shouldNotBeCalled(typeParameterMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeVariance getVariance(TypeArgumentMarker typeArgumentMarker) {
        TypeVariance convertVariance;
        typeArgumentMarker.getClass();
        KVariance variance = ((KTypeProjectionAsTypeArgumentMarker) typeArgumentMarker).getValue().getVariance();
        return (variance == null || (convertVariance = convertVariance(variance)) == null) ? TypeVariance.OUT : convertVariance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeVariance getVariance(TypeParameterMarker typeParameterMarker) {
        typeParameterMarker.getClass();
        return convertVariance(((KTypeParameter) typeParameterMarker).getVariance());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ boolean hasFlexibleNullability(KotlinTypeMarker kotlinTypeMarker) {
        return default$hasFlexibleNullability(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean hasRecursiveBounds(TypeParameterMarker typeParameterMarker, TypeConstructorMarker typeConstructorMarker) {
        typeParameterMarker.getClass();
        shouldNotBeCalled(typeParameterMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemOptimizationContext
    public /* bridge */ boolean identicalArguments(RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
        return default$identicalArguments(rigidTypeMarker, rigidTypeMarker2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public KotlinTypeMarker intersectTypes(Collection<? extends KotlinTypeMarker> types) {
        types.getClass();
        shouldNotBeCalled(this);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isAnyConstructor(TypeConstructorMarker typeConstructorMarker) {
        typeConstructorMarker.getClass();
        return typeConstructorMarker.equals(a42.f2510.getOrCreateKotlinClass(Object.class));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ boolean isCapturedType(KotlinTypeMarker kotlinTypeMarker) {
        return default$isCapturedType(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ boolean isClassType(RigidTypeMarker rigidTypeMarker) {
        return default$isClassType(rigidTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isClassTypeConstructor(TypeConstructorMarker typeConstructorMarker) {
        typeConstructorMarker.getClass();
        return typeConstructorMarker instanceof KClass;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isCommonFinalClassConstructor(TypeConstructorMarker typeConstructorMarker) {
        typeConstructorMarker.getClass();
        if (typeConstructorMarker instanceof KClassImpl) {
            KClassImpl kClassImpl = (KClassImpl) typeConstructorMarker;
            if (kClassImpl.isFinal() && kClassImpl.getClassKind$kotlin_reflection() != ClassKind.ENUM_CLASS && kClassImpl.getClassKind$kotlin_reflection() != ClassKind.ENUM_ENTRY && kClassImpl.getClassKind$kotlin_reflection() != ClassKind.ANNOTATION_CLASS) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ boolean isDefinitelyNotNullType(KotlinTypeMarker kotlinTypeMarker) {
        return default$isDefinitelyNotNullType(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ boolean isDefinitelyNotNullType(RigidTypeMarker rigidTypeMarker) {
        return default$isDefinitelyNotNullType(rigidTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isDenotable(TypeConstructorMarker typeConstructorMarker) {
        typeConstructorMarker.getClass();
        return !(typeConstructorMarker instanceof CapturedKTypeConstructor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isDynamic(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isError(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ boolean isFlexible(KotlinTypeMarker kotlinTypeMarker) {
        return default$isFlexible(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ boolean isFlexibleWithDifferentTypeConstructors(KotlinTypeMarker kotlinTypeMarker) {
        return default$isFlexibleWithDifferentTypeConstructors(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ boolean isIntegerLiteralType(RigidTypeMarker rigidTypeMarker) {
        return default$isIntegerLiteralType(rigidTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isIntegerLiteralTypeConstructor(TypeConstructorMarker typeConstructorMarker) {
        typeConstructorMarker.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isIntersection(TypeConstructorMarker typeConstructorMarker) {
        typeConstructorMarker.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isMarkedNullable(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return ((KType) kotlinTypeMarker).getIsMarkedNullable();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ boolean isNotNullTypeParameter(KotlinTypeMarker kotlinTypeMarker) {
        return default$isNotNullTypeParameter(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ boolean isNothing(KotlinTypeMarker kotlinTypeMarker) {
        return default$isNothing(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isNothingConstructor(TypeConstructorMarker typeConstructorMarker) {
        typeConstructorMarker.getClass();
        return typeConstructorMarker.equals(a42.f2510.getOrCreateKotlinClass(Void.class));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isNullableType(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        shouldNotBeCalled(kotlinTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isOldCapturedType(CapturedTypeMarker capturedTypeMarker) {
        capturedTypeMarker.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isPrimitiveType(SimpleTypeMarker simpleTypeMarker) {
        simpleTypeMarker.getClass();
        shouldNotBeCalled(simpleTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isProjectionNotNull(CapturedTypeMarker capturedTypeMarker) {
        capturedTypeMarker.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isRawType(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        shouldNotBeCalled(kotlinTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isSingleClassifierType(RigidTypeMarker rigidTypeMarker) {
        rigidTypeMarker.getClass();
        shouldNotBeCalled(rigidTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isStarProjection(TypeArgumentMarker typeArgumentMarker) {
        typeArgumentMarker.getClass();
        return y21.m9980(((KTypeProjectionAsTypeArgumentMarker) typeArgumentMarker).getValue(), KTypeProjection.INSTANCE.getSTAR());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isStubType(RigidTypeMarker rigidTypeMarker) {
        rigidTypeMarker.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isStubTypeForBuilderInference(RigidTypeMarker rigidTypeMarker) {
        rigidTypeMarker.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public boolean isTypeVariableType(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        shouldNotBeCalled(kotlinTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public RigidTypeMarker lowerBound(FlexibleTypeMarker flexibleTypeMarker) {
        flexibleTypeMarker.getClass();
        AbstractKType lowerBound = ((AbstractKType) flexibleTypeMarker).getLowerBound();
        lowerBound.getClass();
        return lowerBound;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ RigidTypeMarker lowerBoundIfFlexible(KotlinTypeMarker kotlinTypeMarker) {
        return default$lowerBoundIfFlexible(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public KotlinTypeMarker lowerType(CapturedTypeMarker capturedTypeMarker) {
        capturedTypeMarker.getClass();
        return (KotlinTypeMarker) ((CapturedKType) capturedTypeMarker).getLowerType();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ KotlinTypeMarker makeDefinitelyNotNullOrNotNull(KotlinTypeMarker kotlinTypeMarker) {
        return default$makeDefinitelyNotNullOrNotNull(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public KotlinTypeMarker makeDefinitelyNotNullOrNotNull(KotlinTypeMarker kotlinTypeMarker, boolean z) {
        kotlinTypeMarker.getClass();
        shouldNotBeCalled(kotlinTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public SimpleTypeMarker original(DefinitelyNotNullTypeMarker definitelyNotNullTypeMarker) {
        definitelyNotNullTypeMarker.getClass();
        shouldNotBeCalled(definitelyNotNullTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ SimpleTypeMarker originalIfDefinitelyNotNullable(RigidTypeMarker rigidTypeMarker) {
        return default$originalIfDefinitelyNotNullable(rigidTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public int parametersCount(TypeConstructorMarker typeConstructorMarker) {
        typeConstructorMarker.getClass();
        if (typeConstructorMarker instanceof KClass) {
            return CapturedKTypeKt.allTypeParameters((KClass) typeConstructorMarker).size();
        }
        return 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public Collection<KotlinTypeMarker> possibleIntegerTypes(RigidTypeMarker rigidTypeMarker) {
        rigidTypeMarker.getClass();
        shouldNotBeCalled(rigidTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeArgumentMarker projection(CapturedTypeConstructorMarker capturedTypeConstructorMarker) {
        capturedTypeConstructorMarker.getClass();
        return new KTypeProjectionAsTypeArgumentMarker(((CapturedKTypeConstructor) capturedTypeConstructorMarker).getProjection());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public KotlinTypeMarker safeSubstitute(TypeSubstitutorMarker typeSubstitutorMarker, KotlinTypeMarker kotlinTypeMarker) {
        typeSubstitutorMarker.getClass();
        kotlinTypeMarker.getClass();
        shouldNotBeCalled(typeSubstitutorMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ int size(TypeArgumentListMarker typeArgumentListMarker) {
        return default$size(typeArgumentListMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeCheckerState.SupertypesPolicy substitutionSupertypePolicy(RigidTypeMarker type) {
        type.getClass();
        final KTypeSubstitutor create = KTypeSubstitutor.INSTANCE.create((KType) type);
        return new TypeCheckerState.SupertypesPolicy.DoCustomTransform() { // from class: kotlin.reflect.jvm.internal.types.ReflectTypeSystemContext$substitutionSupertypePolicy$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
            /* renamed from: transformType */
            public RigidTypeMarker mo11017transformType(TypeCheckerState state, KotlinTypeMarker type2) {
                state.getClass();
                type2.getClass();
                KTypeSubstitutor kTypeSubstitutor = KTypeSubstitutor.this;
                RigidTypeMarker lowerBoundIfFlexible = ReflectTypeSystemContext.INSTANCE.lowerBoundIfFlexible(type2);
                lowerBoundIfFlexible.getClass();
                KType type3 = kTypeSubstitutor.substitute((KType) lowerBoundIfFlexible).getType();
                type3.getClass();
                return (AbstractKType) type3;
            }
        };
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public Collection<KotlinTypeMarker> supertypes(TypeConstructorMarker typeConstructorMarker) {
        ArrayList arrayList;
        typeConstructorMarker.getClass();
        if (typeConstructorMarker instanceof KClass) {
            List<KType> supertypes = ((KClass) typeConstructorMarker).getSupertypes();
            arrayList = new ArrayList(nr.m7566(supertypes, 10));
            for (KType kType : supertypes) {
                kType.getClass();
                arrayList.add((KotlinTypeMarker) kType);
            }
        } else if (typeConstructorMarker instanceof KTypeParameter) {
            List<KType> upperBounds = ((KTypeParameter) typeConstructorMarker).getUpperBounds();
            arrayList = new ArrayList(nr.m7566(upperBounds, 10));
            for (KType kType2 : upperBounds) {
                kType2.getClass();
                arrayList.add((KotlinTypeMarker) kType2);
            }
        } else {
            if (!(typeConstructorMarker instanceof CapturedKTypeConstructor)) {
                StringBuilder m9752 = vs1.m9752("Unsupported type constructor: ", typeConstructorMarker, " (");
                m9752.append(typeConstructorMarker.getClass().getName());
                m9752.append(')');
                throw new IllegalStateException(m9752.toString().toString());
            }
            List<KType> supertypes2 = ((CapturedKTypeConstructor) typeConstructorMarker).getSupertypes();
            arrayList = new ArrayList(nr.m7566(supertypes2, 10));
            for (KType kType3 : supertypes2) {
                kType3.getClass();
                arrayList.add((KotlinTypeMarker) kType3);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public CapturedTypeConstructorMarker typeConstructor(CapturedTypeMarker capturedTypeMarker) {
        capturedTypeMarker.getClass();
        return ((CapturedKType) capturedTypeMarker).getTypeConstructor();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ TypeConstructorMarker typeConstructor(KotlinTypeMarker kotlinTypeMarker) {
        return default$typeConstructor(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public TypeConstructorMarker typeConstructor(RigidTypeMarker rigidTypeMarker) {
        KClassifier mutableCollectionClass;
        Class<?> componentType;
        rigidTypeMarker.getClass();
        if (rigidTypeMarker instanceof CapturedKType) {
            return ((CapturedKType) rigidTypeMarker).getTypeConstructor();
        }
        AbstractKType abstractKType = (AbstractKType) rigidTypeMarker;
        if (abstractKType.getIsNothingType()) {
            return NothingKClass.INSTANCE;
        }
        KClassifier classifier = abstractKType.getClassifier();
        KClassImpl kClassImpl = classifier instanceof KClassImpl ? (KClassImpl) classifier : null;
        if (kClassImpl == null || (componentType = gi.m5602(kClassImpl).getComponentType()) == null || componentType.isPrimitive()) {
            mutableCollectionClass = abstractKType.getMutableCollectionClass();
            if (mutableCollectionClass == null) {
                mutableCollectionClass = abstractKType.getClassifier();
            }
            mutableCollectionClass.getClass();
        } else {
            mutableCollectionClass = a42.f2510.getOrCreateKotlinClass(Object[].class);
        }
        return (TypeConstructorMarker) mutableCollectionClass;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public RigidTypeMarker upperBound(FlexibleTypeMarker flexibleTypeMarker) {
        flexibleTypeMarker.getClass();
        AbstractKType upperBound = ((AbstractKType) flexibleTypeMarker).getUpperBound();
        upperBound.getClass();
        return upperBound;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public /* bridge */ RigidTypeMarker upperBoundIfFlexible(KotlinTypeMarker kotlinTypeMarker) {
        return default$upperBoundIfFlexible(kotlinTypeMarker);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public KotlinTypeMarker withNullability(KotlinTypeMarker kotlinTypeMarker, boolean z) {
        kotlinTypeMarker.getClass();
        shouldNotBeCalled(kotlinTypeMarker);
        throw new RuntimeException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext
    public RigidTypeMarker withNullability(RigidTypeMarker rigidTypeMarker, boolean z) {
        rigidTypeMarker.getClass();
        return ((AbstractKType) rigidTypeMarker).makeNullableAsSpecified(z);
    }
}
