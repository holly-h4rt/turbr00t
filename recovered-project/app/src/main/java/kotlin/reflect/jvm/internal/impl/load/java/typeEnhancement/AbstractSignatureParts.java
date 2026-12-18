package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import i.lq0;
import i.lr;
import i.mq0;
import i.nr;
import i.s71;
import i.u71;
import i.xf0;
import i.y21;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class AbstractSignatureParts<TAnnotation> {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class TypeAndDefaultQualifiers {
        private final JavaTypeQualifiersByElementType defaultQualifiers;
        private final KotlinTypeMarker type;
        private final TypeParameterMarker typeParameterForArgument;

        public TypeAndDefaultQualifiers(KotlinTypeMarker kotlinTypeMarker, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, TypeParameterMarker typeParameterMarker) {
            this.type = kotlinTypeMarker;
            this.defaultQualifiers = javaTypeQualifiersByElementType;
            this.typeParameterForArgument = typeParameterMarker;
        }

        public final JavaTypeQualifiersByElementType getDefaultQualifiers() {
            return this.defaultQualifiers;
        }

        public final KotlinTypeMarker getType() {
            return this.type;
        }

        public final TypeParameterMarker getTypeParameterForArgument() {
            return this.typeParameterForArgument;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _get_boundsNullability_$lambda$0$2(List list, AbstractSignatureParts abstractSignatureParts) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            KotlinTypeMarker enhancedForWarnings = abstractSignatureParts.getEnhancedForWarnings((KotlinTypeMarker) it.next());
            if (enhancedForWarnings != null) {
                arrayList.add(enhancedForWarnings);
            }
        }
        return arrayList;
    }

    private static final List<KotlinTypeMarker> _get_boundsNullability_$lambda$0$3(s71 s71Var) {
        return (List) s71Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JavaDefaultQualifiers computeIndexedQualifiers$lambda$2(AbstractSignatureParts abstractSignatureParts, List list, int i2) {
        return abstractSignatureParts.extractDefaultQualifier((TypeAndDefaultQualifiers) list.get(i2));
    }

    private static final JavaDefaultQualifiers computeIndexedQualifiers$lambda$3(s71 s71Var) {
        return (JavaDefaultQualifiers) s71Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JavaTypeQualifiers computeIndexedQualifiers$lambda$5(TypeEnhancementInfo typeEnhancementInfo, JavaTypeQualifiers[] javaTypeQualifiersArr, int i2) {
        Map<Integer, JavaTypeQualifiers> map;
        JavaTypeQualifiers javaTypeQualifiers;
        return (typeEnhancementInfo == null || (map = typeEnhancementInfo.getMap()) == null || (javaTypeQualifiers = map.get(Integer.valueOf(i2))) == null) ? (i2 < 0 || i2 >= javaTypeQualifiersArr.length) ? JavaTypeQualifiers.Companion.getNONE() : javaTypeQualifiersArr[i2] : javaTypeQualifiers;
    }

    private final JavaTypeQualifiersByElementType extractAndMergeDefaultQualifiers(KotlinTypeMarker kotlinTypeMarker, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType) {
        return AbstractAnnotationTypeQualifierResolver.extractAndMergeDefaultQualifiers$default(getAnnotationTypeQualifierResolver(), javaTypeQualifiersByElementType, getAnnotations(kotlinTypeMarker), false, 4, null);
    }

    private final JavaDefaultQualifiers extractDefaultQualifier(TypeAndDefaultQualifiers typeAndDefaultQualifiers) {
        AnnotationQualifierApplicabilityType containerApplicabilityType = ((typeAndDefaultQualifiers.getTypeParameterForArgument() == null) || (getContainerApplicabilityType() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS)) ? getContainerApplicabilityType() : AnnotationQualifierApplicabilityType.TYPE_USE;
        JavaTypeQualifiersByElementType defaultQualifiers = typeAndDefaultQualifiers.getDefaultQualifiers();
        if (defaultQualifiers != null) {
            return defaultQualifiers.get(containerApplicabilityType);
        }
        return null;
    }

    private final JavaTypeQualifiers extractQualifiers(KotlinTypeMarker kotlinTypeMarker) {
        NullabilityQualifier nullabilityQualifier;
        NullabilityQualifier nullabilityQualifier2 = getNullabilityQualifier(kotlinTypeMarker);
        MutabilityQualifier mutabilityQualifier = null;
        if (nullabilityQualifier2 == null) {
            KotlinTypeMarker enhancedForWarnings = getEnhancedForWarnings(kotlinTypeMarker);
            nullabilityQualifier = enhancedForWarnings != null ? getNullabilityQualifier(enhancedForWarnings) : null;
        } else {
            nullabilityQualifier = nullabilityQualifier2;
        }
        TypeSystemContext typeSystem = getTypeSystem();
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
        if (javaToKotlinClassMap.isReadOnly(getFqNameUnsafe(typeSystem.lowerBoundIfFlexible(kotlinTypeMarker)))) {
            mutabilityQualifier = MutabilityQualifier.READ_ONLY;
        } else if (javaToKotlinClassMap.isMutable(getFqNameUnsafe(typeSystem.upperBoundIfFlexible(kotlinTypeMarker)))) {
            mutabilityQualifier = MutabilityQualifier.MUTABLE;
        }
        return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, getTypeSystem().isDefinitelyNotNullType(kotlinTypeMarker) || isNotNullTypeParameterCompat(kotlinTypeMarker), nullabilityQualifier != nullabilityQualifier2);
    }

    private final JavaTypeQualifiers extractQualifiersFromAnnotations(final TypeAndDefaultQualifiers typeAndDefaultQualifiers, JavaDefaultQualifiers javaDefaultQualifiers) {
        Iterable<? extends TAnnotation> iterable;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus;
        KotlinTypeMarker type;
        TypeConstructorMarker typeConstructor;
        if (typeAndDefaultQualifiers.getType() == null) {
            TypeSystemContext typeSystem = getTypeSystem();
            TypeParameterMarker typeParameterForArgument = typeAndDefaultQualifiers.getTypeParameterForArgument();
            if ((typeParameterForArgument != null ? typeSystem.getVariance(typeParameterForArgument) : null) == TypeVariance.IN) {
                return JavaTypeQualifiers.Companion.getNONE();
            }
        }
        boolean z = false;
        boolean z2 = typeAndDefaultQualifiers.getTypeParameterForArgument() == null;
        KotlinTypeMarker type2 = typeAndDefaultQualifiers.getType();
        if (type2 == null || (iterable = getAnnotations(type2)) == null) {
            iterable = xf0.f16260;
        }
        TypeSystemContext typeSystem2 = getTypeSystem();
        KotlinTypeMarker type3 = typeAndDefaultQualifiers.getType();
        TypeParameterMarker typeParameterClassifier = (type3 == null || (typeConstructor = typeSystem2.typeConstructor(type3)) == null) ? null : typeSystem2.getTypeParameterClassifier(typeConstructor);
        boolean z3 = getContainerApplicabilityType() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
        if (z2) {
            if (z3 || !getEnableImprovementsInStrictMode() || (type = typeAndDefaultQualifiers.getType()) == null || !isArrayOrPrimitiveArray(type)) {
                iterable = lr.m6844(getContainerAnnotations(), iterable);
            } else {
                Iterable<TAnnotation> containerAnnotations = getContainerAnnotations();
                ArrayList arrayList = new ArrayList();
                for (TAnnotation tannotation : containerAnnotations) {
                    if (!getAnnotationTypeQualifierResolver().isTypeUseAnnotation(tannotation)) {
                        arrayList.add(tannotation);
                    }
                }
                iterable = lr.m6848(iterable, arrayList);
            }
        }
        MutabilityQualifier extractMutability = getAnnotationTypeQualifierResolver().extractMutability(iterable);
        NullabilityQualifierWithMigrationStatus extractNullability = getAnnotationTypeQualifierResolver().extractNullability((Iterable) iterable, new mq0(this, typeAndDefaultQualifiers) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$$Lambda$0
            private final AbstractSignatureParts arg$0;
            private final AbstractSignatureParts.TypeAndDefaultQualifiers arg$1;

            {
                this.arg$0 = this;
                this.arg$1 = typeAndDefaultQualifiers;
            }

            @Override // i.mq0
            public Object invoke(Object obj) {
                boolean extractQualifiersFromAnnotations$lambda$3;
                extractQualifiersFromAnnotations$lambda$3 = AbstractSignatureParts.extractQualifiersFromAnnotations$lambda$3(this.arg$0, this.arg$1, obj);
                return Boolean.valueOf(extractQualifiersFromAnnotations$lambda$3);
            }
        });
        if (extractNullability != null) {
            NullabilityQualifier qualifier = extractNullability.getQualifier();
            if (extractNullability.getQualifier() == NullabilityQualifier.NOT_NULL && typeParameterClassifier != null) {
                z = true;
            }
            return new JavaTypeQualifiers(qualifier, extractMutability, z, extractNullability.isForWarningOnly());
        }
        NullabilityQualifierWithMigrationStatus boundsNullability = typeParameterClassifier != null ? getBoundsNullability(typeParameterClassifier) : null;
        NullabilityQualifierWithMigrationStatus defaultNullability = getDefaultNullability(boundsNullability, javaDefaultQualifiers);
        boolean z4 = (boundsNullability != null ? boundsNullability.getQualifier() : null) == NullabilityQualifier.NOT_NULL || !(typeParameterClassifier == null || javaDefaultQualifiers == null || !javaDefaultQualifiers.getDefinitelyNotNull());
        TypeParameterMarker typeParameterForArgument2 = typeAndDefaultQualifiers.getTypeParameterForArgument();
        if (typeParameterForArgument2 == null || (nullabilityQualifierWithMigrationStatus = getBoundsNullability(typeParameterForArgument2)) == null) {
            nullabilityQualifierWithMigrationStatus = null;
        } else if (nullabilityQualifierWithMigrationStatus.getQualifier() == NullabilityQualifier.NULLABLE) {
            nullabilityQualifierWithMigrationStatus = NullabilityQualifierWithMigrationStatus.copy$default(nullabilityQualifierWithMigrationStatus, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null);
        }
        NullabilityQualifierWithMigrationStatus mostSpecific = mostSpecific(nullabilityQualifierWithMigrationStatus, defaultNullability);
        NullabilityQualifier qualifier2 = mostSpecific != null ? mostSpecific.getQualifier() : null;
        if (mostSpecific != null && mostSpecific.isForWarningOnly()) {
            z = true;
        }
        return new JavaTypeQualifiers(qualifier2, extractMutability, z4, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean extractQualifiersFromAnnotations$lambda$3(AbstractSignatureParts abstractSignatureParts, TypeAndDefaultQualifiers typeAndDefaultQualifiers, Object obj) {
        obj.getClass();
        return abstractSignatureParts.forceWarning(obj, typeAndDefaultQualifiers.getType());
    }

    private final <T> List<T> flattenTree(T t, mq0 mq0Var) {
        ArrayList arrayList = new ArrayList(1);
        flattenTree(t, arrayList, mq0Var);
        return arrayList;
    }

    private final <T> void flattenTree(T t, List<T> list, mq0 mq0Var) {
        list.add(t);
        Iterable iterable = (Iterable) mq0Var.invoke(t);
        if (iterable != null) {
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                flattenTree(it.next(), list, mq0Var);
            }
        }
    }

    private final NullabilityQualifierWithMigrationStatus getBoundsNullability(TypeParameterMarker typeParameterMarker) {
        List<KotlinTypeMarker> _get_boundsNullability_$lambda$0$3;
        NullabilityQualifier nullabilityQualifier;
        TypeSystemContext typeSystem = getTypeSystem();
        if (!isFromJava(typeParameterMarker)) {
            return null;
        }
        final List<KotlinTypeMarker> upperBounds = typeSystem.getUpperBounds(typeParameterMarker);
        if (upperBounds != null && upperBounds.isEmpty()) {
            return null;
        }
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            if (!typeSystem.isError((KotlinTypeMarker) it.next())) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : upperBounds) {
                    if (getNullabilityQualifier((KotlinTypeMarker) obj) != null) {
                        arrayList.add(obj);
                    }
                }
                s71 m9989 = y21.m9989(u71.f14477, new lq0(upperBounds, this) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$$Lambda$1
                    private final List arg$0;
                    private final AbstractSignatureParts arg$1;

                    {
                        this.arg$0 = upperBounds;
                        this.arg$1 = this;
                    }

                    @Override // i.lq0
                    public Object invoke() {
                        List _get_boundsNullability_$lambda$0$2;
                        _get_boundsNullability_$lambda$0$2 = AbstractSignatureParts._get_boundsNullability_$lambda$0$2(this.arg$0, this.arg$1);
                        return _get_boundsNullability_$lambda$0$2;
                    }
                });
                if (!arrayList.isEmpty()) {
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (getShouldPropagateBoundNullness((KotlinTypeMarker) it2.next())) {
                                _get_boundsNullability_$lambda$0$3 = upperBounds;
                            }
                        }
                    }
                    return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.FORCE_FLEXIBILITY, false);
                }
                if (_get_boundsNullability_$lambda$0$3(m9989).isEmpty()) {
                    return null;
                }
                List<KotlinTypeMarker> _get_boundsNullability_$lambda$0$32 = _get_boundsNullability_$lambda$0$3(m9989);
                if (_get_boundsNullability_$lambda$0$32 == null || !_get_boundsNullability_$lambda$0$32.isEmpty()) {
                    Iterator<T> it3 = _get_boundsNullability_$lambda$0$32.iterator();
                    while (it3.hasNext()) {
                        if (getShouldPropagateBoundNullness((KotlinTypeMarker) it3.next())) {
                            _get_boundsNullability_$lambda$0$3 = _get_boundsNullability_$lambda$0$3(m9989);
                        }
                    }
                }
                return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.FORCE_FLEXIBILITY, true);
                if (_get_boundsNullability_$lambda$0$3 == null || !_get_boundsNullability_$lambda$0$3.isEmpty()) {
                    Iterator<T> it4 = _get_boundsNullability_$lambda$0$3.iterator();
                    while (it4.hasNext()) {
                        if (!typeSystem.isNullableType((KotlinTypeMarker) it4.next())) {
                            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
                            break;
                        }
                    }
                }
                nullabilityQualifier = NullabilityQualifier.NULLABLE;
                return new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, _get_boundsNullability_$lambda$0$3 != upperBounds);
            }
        }
        return null;
    }

    private final NullabilityQualifier getNullabilityQualifier(KotlinTypeMarker kotlinTypeMarker) {
        TypeSystemContext typeSystem = getTypeSystem();
        if (typeSystem.isMarkedNullable(typeSystem.lowerBoundIfFlexible(kotlinTypeMarker))) {
            return NullabilityQualifier.NULLABLE;
        }
        if (typeSystem.isMarkedNullable(typeSystem.upperBoundIfFlexible(kotlinTypeMarker))) {
            return null;
        }
        return NullabilityQualifier.NOT_NULL;
    }

    private final NullabilityQualifierWithMigrationStatus mostSpecific(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2) {
        if (nullabilityQualifierWithMigrationStatus != null) {
            if (nullabilityQualifierWithMigrationStatus2 == null) {
                return nullabilityQualifierWithMigrationStatus;
            }
            if (!nullabilityQualifierWithMigrationStatus.isForWarningOnly() || nullabilityQualifierWithMigrationStatus2.isForWarningOnly()) {
                if (!nullabilityQualifierWithMigrationStatus.isForWarningOnly() && nullabilityQualifierWithMigrationStatus2.isForWarningOnly()) {
                    return nullabilityQualifierWithMigrationStatus;
                }
                if (nullabilityQualifierWithMigrationStatus.getQualifier().compareTo(nullabilityQualifierWithMigrationStatus2.getQualifier()) >= 0 && nullabilityQualifierWithMigrationStatus.getQualifier().compareTo(nullabilityQualifierWithMigrationStatus2.getQualifier()) > 0) {
                    return nullabilityQualifierWithMigrationStatus;
                }
            }
        }
        return nullabilityQualifierWithMigrationStatus2;
    }

    private final List<TypeAndDefaultQualifiers> toIndexed(KotlinTypeMarker kotlinTypeMarker) {
        final TypeSystemContext typeSystem = getTypeSystem();
        return flattenTree(new TypeAndDefaultQualifiers(kotlinTypeMarker, extractAndMergeDefaultQualifiers(kotlinTypeMarker, getContainerDefaultTypeQualifiers()), null), new mq0(this, typeSystem) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$$Lambda$4
            private final AbstractSignatureParts arg$0;
            private final TypeSystemContext arg$1;

            {
                this.arg$0 = this;
                this.arg$1 = typeSystem;
            }

            @Override // i.mq0
            public Object invoke(Object obj) {
                Iterable indexed$lambda$0$0;
                indexed$lambda$0$0 = AbstractSignatureParts.toIndexed$lambda$0$0(this.arg$0, this.arg$1, (AbstractSignatureParts.TypeAndDefaultQualifiers) obj);
                return indexed$lambda$0$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable toIndexed$lambda$0$0(AbstractSignatureParts abstractSignatureParts, TypeSystemContext typeSystemContext, TypeAndDefaultQualifiers typeAndDefaultQualifiers) {
        KotlinTypeMarker type;
        TypeConstructorMarker typeConstructor;
        List<TypeParameterMarker> parameters;
        KotlinTypeMarker type2;
        typeAndDefaultQualifiers.getClass();
        if ((abstractSignatureParts.getSkipRawTypeArguments() && (type2 = typeAndDefaultQualifiers.getType()) != null && typeSystemContext.isRawType(type2)) || (type = typeAndDefaultQualifiers.getType()) == null || (typeConstructor = typeSystemContext.typeConstructor(type)) == null || (parameters = typeSystemContext.getParameters(typeConstructor)) == null) {
            return null;
        }
        List<TypeArgumentMarker> arguments = typeSystemContext.getArguments(typeAndDefaultQualifiers.getType());
        Iterator<T> it = parameters.iterator();
        Iterator<T> it2 = arguments.iterator();
        ArrayList arrayList = new ArrayList(Math.min(nr.m7566(parameters, 10), nr.m7566(arguments, 10)));
        while (it.hasNext() && it2.hasNext()) {
            TypeParameterMarker typeParameterMarker = (TypeParameterMarker) it.next();
            KotlinTypeMarker type3 = typeSystemContext.getType((TypeArgumentMarker) it2.next());
            arrayList.add(type3 == null ? new TypeAndDefaultQualifiers(null, typeAndDefaultQualifiers.getDefaultQualifiers(), typeParameterMarker) : new TypeAndDefaultQualifiers(type3, abstractSignatureParts.extractAndMergeDefaultQualifiers(type3, typeAndDefaultQualifiers.getDefaultQualifiers()), typeParameterMarker));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mq0 computeIndexedQualifiers(KotlinTypeMarker kotlinTypeMarker, Iterable<? extends KotlinTypeMarker> iterable, final TypeEnhancementInfo typeEnhancementInfo, boolean z) {
        boolean z2;
        int size;
        final int i2;
        JavaTypeQualifiers computeQualifiersForOverride;
        KotlinTypeMarker type;
        JavaDefaultQualifiers computeIndexedQualifiers$lambda$3;
        kotlinTypeMarker.getClass();
        iterable.getClass();
        final List<TypeAndDefaultQualifiers> indexed = toIndexed(kotlinTypeMarker);
        ArrayList arrayList = new ArrayList(nr.m7566(iterable, 10));
        Iterator<? extends KotlinTypeMarker> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(toIndexed(it.next()));
        }
        if (!getForceOnlyHeadTypeConstructor()) {
            if (isCovariant() && (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty())) {
                Iterator<? extends KotlinTypeMarker> it2 = iterable.iterator();
                while (it2.hasNext()) {
                    if (isEqual(kotlinTypeMarker, it2.next())) {
                    }
                }
            }
            z2 = false;
            size = !getForceOnlyHeadTypeConstructor() ? 1 : indexed.size();
            final JavaTypeQualifiers[] javaTypeQualifiersArr = new JavaTypeQualifiers[size];
            i2 = 0;
            while (i2 < size) {
                s71 m9989 = y21.m9989(u71.f14477, new lq0(this, indexed, i2) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$$Lambda$2
                    private final AbstractSignatureParts arg$0;
                    private final List arg$1;
                    private final int arg$2;

                    {
                        this.arg$0 = this;
                        this.arg$1 = indexed;
                        this.arg$2 = i2;
                    }

                    @Override // i.lq0
                    public Object invoke() {
                        JavaDefaultQualifiers computeIndexedQualifiers$lambda$2;
                        computeIndexedQualifiers$lambda$2 = AbstractSignatureParts.computeIndexedQualifiers$lambda$2(this.arg$0, this.arg$1, this.arg$2);
                        return computeIndexedQualifiers$lambda$2;
                    }
                });
                if (isK2() && (computeIndexedQualifiers$lambda$3 = computeIndexedQualifiers$lambda$3(m9989)) != null && computeIndexedQualifiers$lambda$3.getPreferQualifierOverSupertype()) {
                    computeQualifiersForOverride = extractQualifiersFromAnnotations(indexed.get(i2), computeIndexedQualifiers$lambda$3(m9989));
                } else if (i2 <= 0 || !z2) {
                    JavaTypeQualifiers extractQualifiersFromAnnotations = extractQualifiersFromAnnotations(indexed.get(i2), computeIndexedQualifiers$lambda$3(m9989));
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        TypeAndDefaultQualifiers typeAndDefaultQualifiers = (TypeAndDefaultQualifiers) lr.m6816(i2, (List) it3.next());
                        JavaTypeQualifiers extractQualifiers = (typeAndDefaultQualifiers == null || (type = typeAndDefaultQualifiers.getType()) == null) ? null : extractQualifiers(type);
                        if (extractQualifiers != null) {
                            arrayList2.add(extractQualifiers);
                        }
                    }
                    computeQualifiersForOverride = TypeEnhancementUtilsKt.computeQualifiersForOverride(extractQualifiersFromAnnotations, arrayList2, i2 == 0 && isCovariant(), i2 == 0 && getContainerIsVarargParameter(), z);
                } else {
                    computeQualifiersForOverride = JavaTypeQualifiers.Companion.getNONE();
                }
                javaTypeQualifiersArr[i2] = computeQualifiersForOverride;
                i2++;
            }
            return new mq0(typeEnhancementInfo, javaTypeQualifiersArr) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$$Lambda$3
                private final TypeEnhancementInfo arg$0;
                private final JavaTypeQualifiers[] arg$1;

                {
                    this.arg$0 = typeEnhancementInfo;
                    this.arg$1 = javaTypeQualifiersArr;
                }

                @Override // i.mq0
                public Object invoke(Object obj) {
                    JavaTypeQualifiers computeIndexedQualifiers$lambda$5;
                    computeIndexedQualifiers$lambda$5 = AbstractSignatureParts.computeIndexedQualifiers$lambda$5(this.arg$0, this.arg$1, ((Number) obj).intValue());
                    return computeIndexedQualifiers$lambda$5;
                }
            };
        }
        z2 = true;
        if (!getForceOnlyHeadTypeConstructor()) {
        }
        final JavaTypeQualifiers[] javaTypeQualifiersArr2 = new JavaTypeQualifiers[size];
        i2 = 0;
        while (i2 < size) {
        }
        return new mq0(typeEnhancementInfo, javaTypeQualifiersArr2) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$$Lambda$3
            private final TypeEnhancementInfo arg$0;
            private final JavaTypeQualifiers[] arg$1;

            {
                this.arg$0 = typeEnhancementInfo;
                this.arg$1 = javaTypeQualifiersArr2;
            }

            @Override // i.mq0
            public Object invoke(Object obj) {
                JavaTypeQualifiers computeIndexedQualifiers$lambda$5;
                computeIndexedQualifiers$lambda$5 = AbstractSignatureParts.computeIndexedQualifiers$lambda$5(this.arg$0, this.arg$1, ((Number) obj).intValue());
                return computeIndexedQualifiers$lambda$5;
            }
        };
    }

    public abstract boolean forceWarning(TAnnotation tannotation, KotlinTypeMarker kotlinTypeMarker);

    public abstract AbstractAnnotationTypeQualifierResolver<TAnnotation> getAnnotationTypeQualifierResolver();

    public abstract Iterable<TAnnotation> getAnnotations(KotlinTypeMarker kotlinTypeMarker);

    public abstract Iterable<TAnnotation> getContainerAnnotations();

    public abstract AnnotationQualifierApplicabilityType getContainerApplicabilityType();

    public abstract JavaTypeQualifiersByElementType getContainerDefaultTypeQualifiers();

    public abstract boolean getContainerIsVarargParameter();

    public abstract NullabilityQualifierWithMigrationStatus getDefaultNullability(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, JavaDefaultQualifiers javaDefaultQualifiers);

    public abstract boolean getEnableImprovementsInStrictMode();

    public abstract KotlinTypeMarker getEnhancedForWarnings(KotlinTypeMarker kotlinTypeMarker);

    public boolean getForceOnlyHeadTypeConstructor() {
        return false;
    }

    public abstract FqNameUnsafe getFqNameUnsafe(KotlinTypeMarker kotlinTypeMarker);

    public boolean getShouldPropagateBoundNullness(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return true;
    }

    public abstract boolean getSkipRawTypeArguments();

    public abstract TypeSystemContext getTypeSystem();

    public abstract boolean isArrayOrPrimitiveArray(KotlinTypeMarker kotlinTypeMarker);

    public abstract boolean isCovariant();

    public abstract boolean isEqual(KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2);

    public abstract boolean isFromJava(TypeParameterMarker typeParameterMarker);

    public abstract boolean isK2();

    public boolean isNotNullTypeParameterCompat(KotlinTypeMarker kotlinTypeMarker) {
        kotlinTypeMarker.getClass();
        return false;
    }
}
