package kotlin.reflect.jvm.internal.impl.types;

import i.jw0;
import i.l50;
import i.lq0;
import i.lr;
import i.mq0;
import i.nr;
import i.qe3;
import i.xf0;
import i.y21;
import i.zw2;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContextContextualKt;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class AbstractTypeChecker {
    public static final AbstractTypeChecker INSTANCE = new AbstractTypeChecker();
    public static boolean RUN_SLOW_ASSERTIONS;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeVariance.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeVariance.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private AbstractTypeChecker() {
    }

    private final Boolean checkSubtypeForIntegerLiteralType(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
        if (!TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarker) && !TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarker2)) {
            return null;
        }
        if (!checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeOrCapturedOne(typeSystemContext, rigidTypeMarker) || !checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeOrCapturedOne(typeSystemContext, rigidTypeMarker2)) {
            if (TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarker)) {
                if (!checkSubtypeForIntegerLiteralType$isTypeInIntegerLiteralType(typeSystemContext, typeCheckerState, rigidTypeMarker, rigidTypeMarker2, false)) {
                    return null;
                }
            } else {
                if (!TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarker2)) {
                    return null;
                }
                if (!checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeInIntersectionComponents(typeSystemContext, rigidTypeMarker) && !checkSubtypeForIntegerLiteralType$isTypeInIntegerLiteralType(typeSystemContext, typeCheckerState, rigidTypeMarker2, rigidTypeMarker, true)) {
                    return null;
                }
            }
        }
        return Boolean.TRUE;
    }

    private static final boolean checkSubtypeForIntegerLiteralType$isCapturedIntegerLiteralType(TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker) {
        KotlinTypeMarker type;
        RigidTypeMarker upperBoundIfFlexible;
        return (rigidTypeMarker instanceof CapturedTypeMarker) && (type = TypeSystemContextContextualKt.getType(typeSystemContext, TypeSystemContextContextualKt.projection(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, (CapturedTypeMarker) rigidTypeMarker)))) != null && (upperBoundIfFlexible = TypeSystemContextContextualKt.upperBoundIfFlexible(typeSystemContext, type)) != null && TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, upperBoundIfFlexible);
    }

    private static final boolean checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeInIntersectionComponents(TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker) {
        Collection<KotlinTypeMarker> supertypes;
        TypeConstructorMarker typeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker);
        if ((typeConstructor instanceof IntersectionTypeConstructorMarker) && ((supertypes = TypeSystemContextContextualKt.supertypes(typeSystemContext, typeConstructor)) == null || !supertypes.isEmpty())) {
            Iterator<T> it = supertypes.iterator();
            while (it.hasNext()) {
                RigidTypeMarker asRigidType = TypeSystemContextContextualKt.asRigidType(typeSystemContext, (KotlinTypeMarker) it.next());
                if (asRigidType != null && TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, asRigidType)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static final boolean checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeOrCapturedOne(TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker) {
        return TypeSystemContextContextualKt.isIntegerLiteralType(typeSystemContext, rigidTypeMarker) || checkSubtypeForIntegerLiteralType$isCapturedIntegerLiteralType(typeSystemContext, rigidTypeMarker);
    }

    private static final boolean checkSubtypeForIntegerLiteralType$isTypeInIntegerLiteralType(TypeSystemContext typeSystemContext, TypeCheckerState typeCheckerState, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2, boolean z) {
        TypeCheckerState typeCheckerState2;
        RigidTypeMarker rigidTypeMarker3;
        Collection<KotlinTypeMarker> possibleIntegerTypes = TypeSystemContextContextualKt.possibleIntegerTypes(typeSystemContext, rigidTypeMarker);
        if (possibleIntegerTypes != null && possibleIntegerTypes.isEmpty()) {
            return false;
        }
        for (KotlinTypeMarker kotlinTypeMarker : possibleIntegerTypes) {
            if (!y21.m9980(TypeSystemContextContextualKt.typeConstructor(typeSystemContext, kotlinTypeMarker), TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker2))) {
                if (z) {
                    typeCheckerState2 = typeCheckerState;
                    rigidTypeMarker3 = rigidTypeMarker2;
                    if (isSubtypeOf$default(INSTANCE, typeCheckerState2, rigidTypeMarker3, kotlinTypeMarker, false, 8, null)) {
                    }
                } else {
                    typeCheckerState2 = typeCheckerState;
                    rigidTypeMarker3 = rigidTypeMarker2;
                }
                typeCheckerState = typeCheckerState2;
                rigidTypeMarker2 = rigidTypeMarker3;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if (r12.isStubTypeEqualsToAnything() == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007e, code lost:
    
        if (isSubtypeOf$default(r4, r5, r6, r7, false, 8, null) != false) goto L182;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Boolean checkSubtypeForSpecialCases(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
        boolean strictEqualTypes;
        AbstractTypeChecker abstractTypeChecker;
        TypeCheckerState typeCheckerState2;
        RigidTypeMarker rigidTypeMarker3;
        boolean z = false;
        if (TypeSystemContextContextualKt.isError(typeSystemContext, rigidTypeMarker) || TypeSystemContextContextualKt.isError(typeSystemContext, rigidTypeMarker2)) {
            if (!typeCheckerState.isErrorTypeEqualsToAnything()) {
                if (TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker) && !TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker2)) {
                    return Boolean.FALSE;
                }
                strictEqualTypes = AbstractStrictEqualityTypeChecker.INSTANCE.strictEqualTypes(typeSystemContext, TypeSystemContextContextualKt.withNullability(typeSystemContext, rigidTypeMarker, false), TypeSystemContextContextualKt.withNullability(typeSystemContext, rigidTypeMarker2, false));
                return Boolean.valueOf(strictEqualTypes);
            }
            return Boolean.TRUE;
        }
        if (!TypeSystemContextContextualKt.isStubTypeForBuilderInference(typeSystemContext, rigidTypeMarker) || !TypeSystemContextContextualKt.isStubTypeForBuilderInference(typeSystemContext, rigidTypeMarker2)) {
            if (TypeSystemContextContextualKt.isStubType(typeSystemContext, rigidTypeMarker) || TypeSystemContextContextualKt.isStubType(typeSystemContext, rigidTypeMarker2)) {
                strictEqualTypes = typeCheckerState.isStubTypeEqualsToAnything();
            } else {
                CapturedTypeMarker asCapturedTypeUnwrappingDnn = TypeSystemContextContextualKt.asCapturedTypeUnwrappingDnn(typeSystemContext, rigidTypeMarker2);
                KotlinTypeMarker lowerType = asCapturedTypeUnwrappingDnn != null ? TypeSystemContextContextualKt.lowerType(typeSystemContext, asCapturedTypeUnwrappingDnn) : null;
                if (asCapturedTypeUnwrappingDnn != null && lowerType != null) {
                    if (TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker2)) {
                        lowerType = TypeSystemContextContextualKt.withNullability(typeSystemContext, lowerType, true);
                    } else if (TypeSystemContextContextualKt.isDefinitelyNotNullType(typeSystemContext, rigidTypeMarker2)) {
                        lowerType = TypeSystemContextContextualKt.makeDefinitelyNotNullOrNotNull(typeSystemContext, lowerType);
                    }
                    KotlinTypeMarker kotlinTypeMarker = lowerType;
                    int i2 = WhenMappings.$EnumSwitchMapping$1[typeCheckerState.getLowerCapturedTypePolicy(rigidTypeMarker, asCapturedTypeUnwrappingDnn).ordinal()];
                    if (i2 == 1) {
                        strictEqualTypes = isSubtypeOf$default(this, typeCheckerState, rigidTypeMarker, kotlinTypeMarker, false, 8, null);
                    } else if (i2 == 2) {
                        abstractTypeChecker = this;
                        typeCheckerState2 = typeCheckerState;
                        rigidTypeMarker3 = rigidTypeMarker;
                    } else if (i2 != 3) {
                        jw0.m6365();
                        return null;
                    }
                }
                abstractTypeChecker = this;
                typeCheckerState2 = typeCheckerState;
                rigidTypeMarker3 = rigidTypeMarker;
                TypeConstructorMarker typeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker2);
                if (!TypeSystemContextContextualKt.isIntersection(typeSystemContext, typeConstructor)) {
                    TypeConstructorMarker typeConstructor2 = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker3);
                    if (!(rigidTypeMarker3 instanceof CapturedTypeMarker)) {
                        if (!TypeSystemContextContextualKt.isIntersection(typeSystemContext, typeConstructor2)) {
                            return null;
                        }
                        Collection<KotlinTypeMarker> supertypes = TypeSystemContextContextualKt.supertypes(typeSystemContext, typeConstructor2);
                        if (supertypes == null || !supertypes.isEmpty()) {
                            Iterator<T> it = supertypes.iterator();
                            while (it.hasNext()) {
                                if (!(((KotlinTypeMarker) it.next()) instanceof CapturedTypeMarker)) {
                                    return null;
                                }
                            }
                        }
                    }
                    TypeParameterMarker typeParameterForArgumentInBaseIfItEqualToTarget = abstractTypeChecker.getTypeParameterForArgumentInBaseIfItEqualToTarget(typeSystemContext, rigidTypeMarker2, rigidTypeMarker3);
                    if (typeParameterForArgumentInBaseIfItEqualToTarget == null || !TypeSystemContextContextualKt.hasRecursiveBounds(typeSystemContext, typeParameterForArgumentInBaseIfItEqualToTarget, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker2))) {
                        return null;
                    }
                    return Boolean.TRUE;
                }
                TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker2);
                Collection<KotlinTypeMarker> supertypes2 = TypeSystemContextContextualKt.supertypes(typeSystemContext, typeConstructor);
                if (supertypes2 == null || !supertypes2.isEmpty()) {
                    Iterator<T> it2 = supertypes2.iterator();
                    while (it2.hasNext()) {
                        if (!isSubtypeOf$default(INSTANCE, typeCheckerState2, rigidTypeMarker3, (KotlinTypeMarker) it2.next(), false, 8, null)) {
                            break;
                        }
                    }
                }
                z = true;
            }
            return Boolean.valueOf(strictEqualTypes);
        }
        if (!isStubTypeSubtypeOfAnother(typeSystemContext, rigidTypeMarker, rigidTypeMarker2)) {
        }
        z = true;
        return Boolean.valueOf(z);
    }

    private final List<RigidTypeMarker> collectAllSupertypesWithGivenTypeConstructor(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        TypeCheckerState.SupertypesPolicy substitutionSupertypePolicy;
        List<RigidTypeMarker> fastCorrespondingSupertypes = TypeSystemContextContextualKt.fastCorrespondingSupertypes(typeSystemContext, rigidTypeMarker, typeConstructorMarker);
        if (fastCorrespondingSupertypes == null) {
            boolean isClassTypeConstructor = TypeSystemContextContextualKt.isClassTypeConstructor(typeSystemContext, typeConstructorMarker);
            xf0 xf0Var = xf0.f16260;
            if (isClassTypeConstructor || !TypeSystemContextContextualKt.isClassType(typeSystemContext, rigidTypeMarker)) {
                if (!TypeSystemContextContextualKt.isCommonFinalClassConstructor(typeSystemContext, typeConstructorMarker)) {
                    fastCorrespondingSupertypes = new SmartList<>();
                    typeCheckerState.initialize();
                    ArrayDeque<RigidTypeMarker> supertypesDeque = typeCheckerState.getSupertypesDeque();
                    supertypesDeque.getClass();
                    Set<RigidTypeMarker> supertypesSet = typeCheckerState.getSupertypesSet();
                    supertypesSet.getClass();
                    supertypesDeque.push(rigidTypeMarker);
                    while (!supertypesDeque.isEmpty()) {
                        RigidTypeMarker pop = supertypesDeque.pop();
                        pop.getClass();
                        if (supertypesSet.add(pop)) {
                            RigidTypeMarker captureFromArguments = typeSystemContext.captureFromArguments(pop, CaptureStatus.FOR_SUBTYPING);
                            if (captureFromArguments == null) {
                                captureFromArguments = pop;
                            }
                            if (typeSystemContext.areEqualTypeConstructors(TypeSystemContextContextualKt.typeConstructor(typeSystemContext, captureFromArguments), typeConstructorMarker)) {
                                fastCorrespondingSupertypes.add(captureFromArguments);
                                substitutionSupertypePolicy = TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                            } else {
                                substitutionSupertypePolicy = TypeSystemContextContextualKt.argumentsCount(typeSystemContext, captureFromArguments) == 0 ? TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE : typeCheckerState.getTypeSystemContext().substitutionSupertypePolicy(captureFromArguments);
                            }
                            if (y21.m9980(substitutionSupertypePolicy, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                                substitutionSupertypePolicy = null;
                            }
                            if (substitutionSupertypePolicy != null) {
                                TypeSystemContext typeSystemContext2 = typeCheckerState.getTypeSystemContext();
                                Iterator<KotlinTypeMarker> it = typeSystemContext2.supertypes(typeSystemContext2.typeConstructor(pop)).iterator();
                                while (it.hasNext()) {
                                    supertypesDeque.add(substitutionSupertypePolicy.mo11017transformType(typeCheckerState, it.next()));
                                }
                            }
                        }
                    }
                    typeCheckerState.clear();
                } else if (typeSystemContext.areEqualTypeConstructors(TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker), typeConstructorMarker)) {
                    RigidTypeMarker captureFromArguments2 = typeSystemContext.captureFromArguments(rigidTypeMarker, CaptureStatus.FOR_SUBTYPING);
                    if (captureFromArguments2 != null) {
                        rigidTypeMarker = captureFromArguments2;
                    }
                    return qe3.m8502(rigidTypeMarker);
                }
            }
            return xf0Var;
        }
        return fastCorrespondingSupertypes;
    }

    private final List<RigidTypeMarker> collectAndFilter(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        return selectOnlyPureKotlinSupertypes(typeSystemContext, collectAllSupertypesWithGivenTypeConstructor(typeCheckerState, typeSystemContext, rigidTypeMarker, typeConstructorMarker));
    }

    private final boolean completeIsSubTypeOf(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z) {
        KotlinTypeMarker prepareType = typeCheckerState.prepareType(typeCheckerState.refineType(kotlinTypeMarker));
        KotlinTypeMarker prepareType2 = typeCheckerState.prepareType(typeCheckerState.refineType(kotlinTypeMarker2));
        if (typeCheckerState.isDnnTypesEqualToFlexible() && TypeSystemContextContextualKt.isFlexible(typeSystemContext, prepareType) && TypeSystemContextContextualKt.isDefinitelyNotNullType(typeSystemContext, prepareType2)) {
            FlexibleTypeMarker asFlexibleType = TypeSystemContextContextualKt.asFlexibleType(typeSystemContext, prepareType);
            asFlexibleType.getClass();
            RigidTypeMarker lowerBound = TypeSystemContextContextualKt.lowerBound(typeSystemContext, asFlexibleType);
            RigidTypeMarker asRigidType = TypeSystemContextContextualKt.asRigidType(typeSystemContext, prepareType2);
            asRigidType.getClass();
            return completeIsSubTypeOf(typeCheckerState, typeSystemContext, lowerBound, TypeSystemContextContextualKt.originalIfDefinitelyNotNullable(typeSystemContext, asRigidType), z);
        }
        Boolean checkSubtypeForSpecialCases = checkSubtypeForSpecialCases(typeCheckerState, typeSystemContext, TypeSystemContextContextualKt.lowerBoundIfFlexible(typeSystemContext, prepareType), TypeSystemContextContextualKt.upperBoundIfFlexible(typeSystemContext, prepareType2));
        if (checkSubtypeForSpecialCases == null) {
            Boolean addSubtypeConstraint = typeCheckerState.addSubtypeConstraint(prepareType, prepareType2, z);
            return addSubtypeConstraint != null ? addSubtypeConstraint.booleanValue() : isSubtypeOfForSingleClassifierType(typeCheckerState, typeSystemContext, TypeSystemContextContextualKt.lowerBoundIfFlexible(typeSystemContext, prepareType), TypeSystemContextContextualKt.upperBoundIfFlexible(typeSystemContext, prepareType2));
        }
        boolean booleanValue = checkSubtypeForSpecialCases.booleanValue();
        typeCheckerState.addSubtypeConstraint(prepareType, prepareType2, z);
        return booleanValue;
    }

    private final TypeParameterMarker getTypeParameterForArgumentInBaseIfItEqualToTarget(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        KotlinTypeMarker type;
        int argumentsCount = TypeSystemContextContextualKt.argumentsCount(typeSystemContext, kotlinTypeMarker);
        int i2 = 0;
        while (true) {
            if (i2 >= argumentsCount) {
                return null;
            }
            TypeArgumentMarker argument = TypeSystemContextContextualKt.getArgument(typeSystemContext, kotlinTypeMarker, i2);
            TypeArgumentMarker typeArgumentMarker = TypeSystemContextContextualKt.isStarProjection(typeSystemContext, argument) ? null : argument;
            if (typeArgumentMarker != null && (type = TypeSystemContextContextualKt.getType(typeSystemContext, typeArgumentMarker)) != null) {
                boolean z = TypeSystemContextContextualKt.isCapturedType(typeSystemContext, TypeSystemContextContextualKt.lowerBoundIfFlexible(typeSystemContext, type)) && TypeSystemContextContextualKt.isCapturedType(typeSystemContext, TypeSystemContextContextualKt.lowerBoundIfFlexible(typeSystemContext, kotlinTypeMarker2));
                if (type.equals(kotlinTypeMarker2) || (z && y21.m9980(TypeSystemContextContextualKt.typeConstructor(typeSystemContext, type), TypeSystemContextContextualKt.typeConstructor(typeSystemContext, kotlinTypeMarker2)))) {
                    break;
                }
                TypeParameterMarker typeParameterForArgumentInBaseIfItEqualToTarget = getTypeParameterForArgumentInBaseIfItEqualToTarget(typeSystemContext, type, kotlinTypeMarker2);
                if (typeParameterForArgumentInBaseIfItEqualToTarget != null) {
                    return typeParameterForArgumentInBaseIfItEqualToTarget;
                }
            }
            i2++;
        }
        return TypeSystemContextContextualKt.getParameter(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, kotlinTypeMarker), i2);
    }

    private final boolean hasNothingSupertype(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker) {
        TypeConstructorMarker typeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker);
        if (TypeSystemContextContextualKt.isClassTypeConstructor(typeSystemContext, typeConstructor)) {
            return TypeSystemContextContextualKt.isNothingConstructor(typeSystemContext, typeConstructor);
        }
        if (!TypeSystemContextContextualKt.isNothingConstructor(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker))) {
            typeCheckerState.initialize();
            ArrayDeque<RigidTypeMarker> supertypesDeque = typeCheckerState.getSupertypesDeque();
            supertypesDeque.getClass();
            Set<RigidTypeMarker> supertypesSet = typeCheckerState.getSupertypesSet();
            supertypesSet.getClass();
            supertypesDeque.push(rigidTypeMarker);
            while (!supertypesDeque.isEmpty()) {
                RigidTypeMarker pop = supertypesDeque.pop();
                pop.getClass();
                if (supertypesSet.add(pop)) {
                    TypeCheckerState.SupertypesPolicy supertypesPolicy = TypeSystemContextContextualKt.isClassType(typeSystemContext, pop) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                    if (y21.m9980(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                        supertypesPolicy = null;
                    }
                    if (supertypesPolicy != null) {
                        TypeSystemContext typeSystemContext2 = typeCheckerState.getTypeSystemContext();
                        Iterator<KotlinTypeMarker> it = typeSystemContext2.supertypes(typeSystemContext2.typeConstructor(pop)).iterator();
                        while (it.hasNext()) {
                            RigidTypeMarker mo11017transformType = supertypesPolicy.mo11017transformType(typeCheckerState, it.next());
                            if (TypeSystemContextContextualKt.isNothingConstructor(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, mo11017transformType))) {
                                typeCheckerState.clear();
                            } else {
                                supertypesDeque.add(mo11017transformType);
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            typeCheckerState.clear();
            return false;
        }
        return true;
    }

    private final boolean isCommonDenotableType(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker) {
        return (!TypeSystemContextContextualKt.isDenotable(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, kotlinTypeMarker)) || TypeSystemContextContextualKt.isDynamic(typeSystemContext, kotlinTypeMarker) || TypeSystemContextContextualKt.isDefinitelyNotNullType(typeSystemContext, kotlinTypeMarker) || TypeSystemContextContextualKt.isNotNullTypeParameter(typeSystemContext, kotlinTypeMarker) || TypeSystemContextContextualKt.isFlexibleWithDifferentTypeConstructors(typeSystemContext, kotlinTypeMarker)) ? false : true;
    }

    private final boolean isStubTypeSubtypeOfAnother(TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
        if (TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker) != TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker2)) {
            return false;
        }
        if (TypeSystemContextContextualKt.isDefinitelyNotNullType(typeSystemContext, rigidTypeMarker) || !TypeSystemContextContextualKt.isDefinitelyNotNullType(typeSystemContext, rigidTypeMarker2)) {
            return !TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker) || TypeSystemContextContextualKt.isMarkedNullable(typeSystemContext, rigidTypeMarker2);
        }
        return false;
    }

    public static /* synthetic */ boolean isSubtypeOf$default(AbstractTypeChecker abstractTypeChecker, TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        return abstractTypeChecker.isSubtypeOf(typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a1  */
    /* JADX WARN: Type inference failed for: r18v0, types: [kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker] */
    /* JADX WARN: Type inference failed for: r20v0, types: [kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.Collection, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.Collection, java.util.LinkedHashSet] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean isSubtypeOfForSingleClassifierType(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
        ?? arrayList;
        int size;
        TypeConstructorMarker typeConstructorMarker;
        KotlinTypeMarker type;
        if (RUN_SLOW_ASSERTIONS) {
            if (!TypeSystemContextContextualKt.isSingleClassifierType(typeSystemContext, rigidTypeMarker) && !TypeSystemContextContextualKt.isIntersection(typeSystemContext, TypeSystemContextContextualKt.typeConstructor((TypeSystemContext) typeSystemContext, rigidTypeMarker))) {
                typeCheckerState.isAllowedTypeVariable(rigidTypeMarker);
            }
            if (!TypeSystemContextContextualKt.isSingleClassifierType(typeSystemContext, rigidTypeMarker2)) {
                typeCheckerState.isAllowedTypeVariable(rigidTypeMarker2);
            }
        }
        if (!AbstractNullabilityChecker.INSTANCE.isPossibleSubtype(typeCheckerState, rigidTypeMarker, rigidTypeMarker2)) {
            return false;
        }
        Boolean checkSubtypeForIntegerLiteralType = checkSubtypeForIntegerLiteralType(typeCheckerState, typeSystemContext, rigidTypeMarker, rigidTypeMarker2);
        if (checkSubtypeForIntegerLiteralType != null) {
            boolean booleanValue = checkSubtypeForIntegerLiteralType.booleanValue();
            TypeCheckerState.addSubtypeConstraint$default(typeCheckerState, rigidTypeMarker, rigidTypeMarker2, false, 4, null);
            return booleanValue;
        }
        TypeConstructorMarker typeConstructor = TypeSystemContextContextualKt.typeConstructor((TypeSystemContext) typeSystemContext, rigidTypeMarker2);
        boolean z = true;
        if ((typeSystemContext.areEqualTypeConstructors(TypeSystemContextContextualKt.typeConstructor((TypeSystemContext) typeSystemContext, rigidTypeMarker), typeConstructor) && TypeSystemContextContextualKt.parametersCount(typeSystemContext, typeConstructor) == 0) || TypeSystemContextContextualKt.isAnyConstructor(typeSystemContext, TypeSystemContextContextualKt.typeConstructor((TypeSystemContext) typeSystemContext, rigidTypeMarker2))) {
            return true;
        }
        List<RigidTypeMarker> findCorrespondingSupertypes = findCorrespondingSupertypes(typeCheckerState, rigidTypeMarker, typeConstructor);
        int i2 = 10;
        if (findCorrespondingSupertypes.size() > 1) {
            TypeSystemContext typeSystemContext2 = typeCheckerState.getTypeSystemContext();
            TypeSystemInferenceExtensionContext typeSystemInferenceExtensionContext = typeSystemContext2 instanceof TypeSystemInferenceExtensionContext ? (TypeSystemInferenceExtensionContext) typeSystemContext2 : null;
            if (typeSystemInferenceExtensionContext != null && typeSystemInferenceExtensionContext.isK2()) {
                arrayList = new LinkedHashSet();
                for (RigidTypeMarker rigidTypeMarker3 : findCorrespondingSupertypes) {
                    RigidTypeMarker asRigidType = TypeSystemContextContextualKt.asRigidType(typeSystemContext, typeCheckerState.prepareType(rigidTypeMarker3));
                    if (asRigidType != null) {
                        rigidTypeMarker3 = asRigidType;
                    }
                    arrayList.add(rigidTypeMarker3);
                }
                size = arrayList.size();
                if (size != 0) {
                    return hasNothingSupertype(typeCheckerState, typeSystemContext, rigidTypeMarker);
                }
                if (size == 1) {
                    return isSubtypeForSameConstructor(typeCheckerState, typeSystemContext, TypeSystemContextContextualKt.asArgumentList(typeSystemContext, (RigidTypeMarker) lr.m6825(arrayList)), rigidTypeMarker2);
                }
                ArgumentList argumentList = new ArgumentList(TypeSystemContextContextualKt.parametersCount(typeSystemContext, typeConstructor));
                int parametersCount = TypeSystemContextContextualKt.parametersCount(typeSystemContext, typeConstructor);
                int i3 = 0;
                boolean z2 = false;
                while (i3 < parametersCount) {
                    z2 = (z2 || TypeSystemContextContextualKt.getVariance((TypeSystemContext) typeSystemContext, TypeSystemContextContextualKt.getParameter(typeSystemContext, typeConstructor, i3)) != TypeVariance.OUT) ? z : false;
                    if (z2) {
                        typeConstructorMarker = typeConstructor;
                    } else {
                        ArrayList arrayList2 = new ArrayList(nr.m7566(arrayList, i2));
                        for (RigidTypeMarker rigidTypeMarker4 : arrayList) {
                            TypeArgumentMarker argumentOrNull = TypeSystemContextContextualKt.getArgumentOrNull(typeSystemContext, rigidTypeMarker4, i3);
                            if (argumentOrNull != null) {
                                TypeConstructorMarker typeConstructorMarker2 = typeConstructor;
                                if (TypeSystemContextContextualKt.getVariance((TypeSystemContext) typeSystemContext, argumentOrNull) != TypeVariance.INV) {
                                    argumentOrNull = null;
                                }
                                if (argumentOrNull != null && (type = TypeSystemContextContextualKt.getType(typeSystemContext, argumentOrNull)) != null) {
                                    arrayList2.add(type);
                                    typeConstructor = typeConstructorMarker2;
                                }
                            }
                            throw new IllegalStateException(("Incorrect type: " + rigidTypeMarker4 + ", subType: " + rigidTypeMarker + ", superType: " + rigidTypeMarker2).toString());
                        }
                        typeConstructorMarker = typeConstructor;
                        argumentList.add(TypeSystemContextContextualKt.asTypeArgument(typeSystemContext, typeSystemContext.intersectTypes(arrayList2)));
                    }
                    i3++;
                    typeConstructor = typeConstructorMarker;
                    z = true;
                    i2 = 10;
                }
                if (z2 || !isSubtypeForSameConstructor(typeCheckerState, typeSystemContext, argumentList, rigidTypeMarker2)) {
                    return typeCheckerState.runForkingPoint(new mq0(arrayList, typeCheckerState, typeSystemContext, rigidTypeMarker2) { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$$Lambda$0
                        private final Collection arg$0;
                        private final TypeCheckerState arg$1;
                        private final TypeSystemContext arg$2;
                        private final RigidTypeMarker arg$3;

                        {
                            this.arg$0 = arrayList;
                            this.arg$1 = typeCheckerState;
                            this.arg$2 = typeSystemContext;
                            this.arg$3 = rigidTypeMarker2;
                        }

                        @Override // i.mq0
                        public Object invoke(Object obj) {
                            zw2 isSubtypeOfForSingleClassifierType$lambda$5;
                            isSubtypeOfForSingleClassifierType$lambda$5 = AbstractTypeChecker.isSubtypeOfForSingleClassifierType$lambda$5(this.arg$0, this.arg$1, this.arg$2, this.arg$3, (TypeCheckerState.ForkPointContext) obj);
                            return isSubtypeOfForSingleClassifierType$lambda$5;
                        }
                    });
                }
                return true;
            }
        }
        arrayList = new ArrayList(nr.m7566(findCorrespondingSupertypes, 10));
        for (RigidTypeMarker rigidTypeMarker5 : findCorrespondingSupertypes) {
            RigidTypeMarker asRigidType2 = TypeSystemContextContextualKt.asRigidType(typeSystemContext, typeCheckerState.prepareType(rigidTypeMarker5));
            if (asRigidType2 != null) {
                rigidTypeMarker5 = asRigidType2;
            }
            arrayList.add(rigidTypeMarker5);
        }
        size = arrayList.size();
        if (size != 0) {
        }
    }

    public static final zw2 isSubtypeOfForSingleClassifierType$lambda$5(Collection collection, TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, TypeCheckerState.ForkPointContext forkPointContext) {
        forkPointContext.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            forkPointContext.fork(new lq0(typeCheckerState, typeSystemContext, (RigidTypeMarker) it.next(), rigidTypeMarker) { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker$$Lambda$1
                private final TypeCheckerState arg$0;
                private final TypeSystemContext arg$1;
                private final RigidTypeMarker arg$2;
                private final RigidTypeMarker arg$3;

                {
                    this.arg$0 = typeCheckerState;
                    this.arg$1 = typeSystemContext;
                    this.arg$2 = r3;
                    this.arg$3 = rigidTypeMarker;
                }

                @Override // i.lq0
                public Object invoke() {
                    boolean isSubtypeOfForSingleClassifierType$lambda$5$0;
                    isSubtypeOfForSingleClassifierType$lambda$5$0 = AbstractTypeChecker.isSubtypeOfForSingleClassifierType$lambda$5$0(this.arg$0, this.arg$1, this.arg$2, this.arg$3);
                    return Boolean.valueOf(isSubtypeOfForSingleClassifierType$lambda$5$0);
                }
            });
        }
        return zw2.f17509;
    }

    public static final boolean isSubtypeOfForSingleClassifierType$lambda$5$0(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, RigidTypeMarker rigidTypeMarker2) {
        return INSTANCE.isSubtypeForSameConstructor(typeCheckerState, typeSystemContext, TypeSystemContextContextualKt.asArgumentList(typeSystemContext, rigidTypeMarker), rigidTypeMarker2);
    }

    private final boolean isTypeVariableAgainstStarProjectionForSelfType(TypeSystemContext typeSystemContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, TypeConstructorMarker typeConstructorMarker) {
        TypeParameterMarker typeParameter;
        RigidTypeMarker asRigidType = TypeSystemContextContextualKt.asRigidType(typeSystemContext, kotlinTypeMarker);
        if (!(asRigidType instanceof CapturedTypeMarker)) {
            return false;
        }
        CapturedTypeMarker capturedTypeMarker = (CapturedTypeMarker) asRigidType;
        if (TypeSystemContextContextualKt.isOldCapturedType(typeSystemContext, capturedTypeMarker) || !TypeSystemContextContextualKt.isStarProjection(typeSystemContext, TypeSystemContextContextualKt.projection(typeSystemContext, TypeSystemContextContextualKt.typeConstructor(typeSystemContext, capturedTypeMarker))) || TypeSystemContextContextualKt.captureStatus(typeSystemContext, capturedTypeMarker) != CaptureStatus.FOR_SUBTYPING) {
            return false;
        }
        TypeConstructorMarker typeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, kotlinTypeMarker2);
        TypeVariableTypeConstructorMarker typeVariableTypeConstructorMarker = typeConstructor instanceof TypeVariableTypeConstructorMarker ? (TypeVariableTypeConstructorMarker) typeConstructor : null;
        return (typeVariableTypeConstructorMarker == null || (typeParameter = TypeSystemContextContextualKt.getTypeParameter(typeSystemContext, typeVariableTypeConstructorMarker)) == null || !TypeSystemContextContextualKt.hasRecursiveBounds(typeSystemContext, typeParameter, typeConstructorMarker)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<RigidTypeMarker> selectOnlyPureKotlinSupertypes(TypeSystemContext typeSystemContext, List<? extends RigidTypeMarker> list) {
        int i2;
        if (list.size() < 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TypeArgumentListMarker asArgumentList = TypeSystemContextContextualKt.asArgumentList(typeSystemContext, (RigidTypeMarker) obj);
            int size = typeSystemContext.size(asArgumentList);
            while (true) {
                if (i2 >= size) {
                    arrayList.add(obj);
                    break;
                }
                KotlinTypeMarker type = TypeSystemContextContextualKt.getType(typeSystemContext, typeSystemContext.get(asArgumentList, i2));
                i2 = (type != null ? TypeSystemContextContextualKt.asFlexibleType(typeSystemContext, type) : null) == null ? i2 + 1 : 0;
            }
        }
        return !arrayList.isEmpty() ? arrayList : list;
    }

    public final TypeVariance effectiveVariance(TypeVariance typeVariance, TypeVariance typeVariance2) {
        typeVariance.getClass();
        typeVariance2.getClass();
        TypeVariance typeVariance3 = TypeVariance.INV;
        if (typeVariance == typeVariance3) {
            return typeVariance2;
        }
        if (typeVariance2 == typeVariance3 || typeVariance == typeVariance2) {
            return typeVariance;
        }
        return null;
    }

    public final boolean equalTypes(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        typeCheckerState.getClass();
        kotlinTypeMarker.getClass();
        kotlinTypeMarker2.getClass();
        TypeSystemContext typeSystemContext = typeCheckerState.getTypeSystemContext();
        if (kotlinTypeMarker == kotlinTypeMarker2) {
            return true;
        }
        AbstractTypeChecker abstractTypeChecker = INSTANCE;
        if (abstractTypeChecker.isCommonDenotableType(typeSystemContext, kotlinTypeMarker) && abstractTypeChecker.isCommonDenotableType(typeSystemContext, kotlinTypeMarker2)) {
            KotlinTypeMarker prepareType = typeCheckerState.prepareType(typeCheckerState.refineType(kotlinTypeMarker));
            KotlinTypeMarker prepareType2 = typeCheckerState.prepareType(typeCheckerState.refineType(kotlinTypeMarker2));
            RigidTypeMarker lowerBoundIfFlexible = typeSystemContext.lowerBoundIfFlexible(prepareType);
            if (typeSystemContext.areEqualTypeConstructors(typeSystemContext.typeConstructor(prepareType), typeSystemContext.typeConstructor(prepareType2))) {
                if (typeSystemContext.argumentsCount(lowerBoundIfFlexible) == 0) {
                    if (typeSystemContext.hasFlexibleNullability(prepareType) || typeSystemContext.hasFlexibleNullability(prepareType2) || typeSystemContext.isMarkedNullable(lowerBoundIfFlexible) == typeSystemContext.isMarkedNullable(typeSystemContext.lowerBoundIfFlexible(prepareType2))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (isSubtypeOf$default(abstractTypeChecker, typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, false, 8, null) && isSubtypeOf$default(abstractTypeChecker, typeCheckerState, kotlinTypeMarker2, kotlinTypeMarker, false, 8, null)) {
            return true;
        }
        return false;
    }

    public final List<RigidTypeMarker> findCorrespondingSupertypes(TypeCheckerState typeCheckerState, RigidTypeMarker rigidTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        typeCheckerState.getClass();
        rigidTypeMarker.getClass();
        typeConstructorMarker.getClass();
        return INSTANCE.findCorrespondingSupertypes(typeCheckerState, typeCheckerState.getTypeSystemContext(), rigidTypeMarker, typeConstructorMarker);
    }

    public final List<RigidTypeMarker> findCorrespondingSupertypes(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, RigidTypeMarker rigidTypeMarker, TypeConstructorMarker typeConstructorMarker) {
        TypeCheckerState.SupertypesPolicy supertypesPolicy;
        typeCheckerState.getClass();
        typeSystemContext.getClass();
        rigidTypeMarker.getClass();
        typeConstructorMarker.getClass();
        if (TypeSystemContextContextualKt.isClassType(typeSystemContext, rigidTypeMarker)) {
            return collectAndFilter(typeCheckerState, typeSystemContext, rigidTypeMarker, typeConstructorMarker);
        }
        if (!TypeSystemContextContextualKt.isClassTypeConstructor(typeSystemContext, typeConstructorMarker) && !TypeSystemContextContextualKt.isIntegerLiteralTypeConstructor(typeSystemContext, typeConstructorMarker)) {
            return collectAllSupertypesWithGivenTypeConstructor(typeCheckerState, typeSystemContext, rigidTypeMarker, typeConstructorMarker);
        }
        SmartList<RigidTypeMarker> smartList = new SmartList();
        typeCheckerState.initialize();
        ArrayDeque<RigidTypeMarker> supertypesDeque = typeCheckerState.getSupertypesDeque();
        supertypesDeque.getClass();
        Set<RigidTypeMarker> supertypesSet = typeCheckerState.getSupertypesSet();
        supertypesSet.getClass();
        supertypesDeque.push(rigidTypeMarker);
        while (!supertypesDeque.isEmpty()) {
            RigidTypeMarker pop = supertypesDeque.pop();
            pop.getClass();
            if (supertypesSet.add(pop)) {
                if (TypeSystemContextContextualKt.isClassType(typeSystemContext, pop)) {
                    smartList.add(pop);
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                } else {
                    supertypesPolicy = TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                }
                if (y21.m9980(supertypesPolicy, TypeCheckerState.SupertypesPolicy.None.INSTANCE)) {
                    supertypesPolicy = null;
                }
                if (supertypesPolicy != null) {
                    TypeSystemContext typeSystemContext2 = typeCheckerState.getTypeSystemContext();
                    Iterator<KotlinTypeMarker> it = typeSystemContext2.supertypes(typeSystemContext2.typeConstructor(pop)).iterator();
                    while (it.hasNext()) {
                        supertypesDeque.add(supertypesPolicy.mo11017transformType(typeCheckerState, it.next()));
                    }
                }
            }
        }
        typeCheckerState.clear();
        ArrayList arrayList = new ArrayList();
        for (RigidTypeMarker rigidTypeMarker2 : smartList) {
            AbstractTypeChecker abstractTypeChecker = INSTANCE;
            rigidTypeMarker2.getClass();
            lr.m6826(abstractTypeChecker.collectAndFilter(typeCheckerState, typeSystemContext, rigidTypeMarker2, typeConstructorMarker), arrayList);
        }
        return arrayList;
    }

    public final boolean isSubtypeForSameConstructor(TypeCheckerState typeCheckerState, TypeSystemContext typeSystemContext, TypeArgumentListMarker typeArgumentListMarker, RigidTypeMarker rigidTypeMarker) {
        int i2;
        int i3;
        boolean equalTypes;
        int i4;
        TypeCheckerState typeCheckerState2 = typeCheckerState;
        typeCheckerState2.getClass();
        typeSystemContext.getClass();
        typeArgumentListMarker.getClass();
        rigidTypeMarker.getClass();
        TypeConstructorMarker typeConstructor = TypeSystemContextContextualKt.typeConstructor(typeSystemContext, rigidTypeMarker);
        int size = TypeSystemContextContextualKt.size(typeSystemContext, typeArgumentListMarker);
        int parametersCount = TypeSystemContextContextualKt.parametersCount(typeSystemContext, typeConstructor);
        if (size != parametersCount || size != TypeSystemContextContextualKt.argumentsCount(typeSystemContext, rigidTypeMarker)) {
            return false;
        }
        for (int i5 = 0; i5 < parametersCount; i5++) {
            TypeArgumentMarker argument = TypeSystemContextContextualKt.getArgument(typeSystemContext, rigidTypeMarker, i5);
            KotlinTypeMarker type = TypeSystemContextContextualKt.getType(typeSystemContext, argument);
            if (type != null) {
                TypeArgumentMarker typeArgumentMarker = TypeSystemContextContextualKt.get(typeSystemContext, typeArgumentListMarker, i5);
                TypeSystemContextContextualKt.getVariance(typeSystemContext, typeArgumentMarker);
                TypeVariance typeVariance = TypeVariance.INV;
                KotlinTypeMarker type2 = TypeSystemContextContextualKt.getType(typeSystemContext, typeArgumentMarker);
                type2.getClass();
                TypeVariance effectiveVariance = effectiveVariance(TypeSystemContextContextualKt.getVariance(typeSystemContext, TypeSystemContextContextualKt.getParameter(typeSystemContext, typeConstructor, i5)), TypeSystemContextContextualKt.getVariance(typeSystemContext, argument));
                if (effectiveVariance == null) {
                    return typeCheckerState2.isErrorTypeEqualsToAnything();
                }
                if (effectiveVariance != typeVariance || (!isTypeVariableAgainstStarProjectionForSelfType(typeSystemContext, type2, type, typeConstructor) && !isTypeVariableAgainstStarProjectionForSelfType(typeSystemContext, type, type2, typeConstructor))) {
                    i2 = typeCheckerState2.argumentsDepth;
                    if (i2 > 100) {
                        l50.m6675(type2, "Arguments depth is too high. Some related argument: ");
                        return false;
                    }
                    i3 = typeCheckerState2.argumentsDepth;
                    typeCheckerState2.argumentsDepth = i3 + 1;
                    int i6 = WhenMappings.$EnumSwitchMapping$0[effectiveVariance.ordinal()];
                    if (i6 == 1) {
                        equalTypes = INSTANCE.equalTypes(typeCheckerState2, type2, type);
                    } else if (i6 == 2) {
                        typeCheckerState2 = typeCheckerState;
                        equalTypes = isSubtypeOf$default(INSTANCE, typeCheckerState2, type2, type, false, 8, null);
                    } else {
                        if (i6 != 3) {
                            jw0.m6365();
                            return false;
                        }
                        equalTypes = isSubtypeOf$default(INSTANCE, typeCheckerState2, type, type2, false, 8, null);
                        typeCheckerState2 = typeCheckerState;
                    }
                    i4 = typeCheckerState2.argumentsDepth;
                    typeCheckerState2.argumentsDepth = i4 - 1;
                    if (!equalTypes) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean isSubtypeOf(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        typeCheckerState.getClass();
        kotlinTypeMarker.getClass();
        kotlinTypeMarker2.getClass();
        return isSubtypeOf$default(this, typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, false, 8, null);
    }

    public final boolean isSubtypeOf(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z) {
        typeCheckerState.getClass();
        kotlinTypeMarker.getClass();
        kotlinTypeMarker2.getClass();
        if (kotlinTypeMarker == kotlinTypeMarker2) {
            return true;
        }
        if (!typeCheckerState.customIsSubtypeOf(kotlinTypeMarker, kotlinTypeMarker2)) {
            return false;
        }
        return INSTANCE.completeIsSubTypeOf(typeCheckerState, typeCheckerState.getTypeSystemContext(), kotlinTypeMarker, kotlinTypeMarker2, z);
    }
}
