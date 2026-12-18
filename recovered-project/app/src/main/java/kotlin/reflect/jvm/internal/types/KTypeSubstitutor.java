package kotlin.reflect.jvm.internal.types;

import i.g10;
import i.kh1;
import i.lr;
import i.nr;
import i.yf0;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.full.KClassifiers;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J\f\u0010\r\u001a\u00020\u0005*\u00020\u0005H\u0002J\f\u0010\u000e\u001a\u00020\u0005*\u00020\u0005H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lkotlin/reflect/jvm/internal/types/KTypeSubstitutor;", "", "substitution", "", "Lkotlin/reflect/KTypeParameter;", "Lkotlin/reflect/KTypeProjection;", "<init>", "(Ljava/util/Map;)V", "substitute", "type", "Lkotlin/reflect/KType;", "withNullabilityOf", "other", "lowerBoundIfFlexible", "upperBoundIfFlexible", "Companion", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class KTypeSubstitutor {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KTypeSubstitutor EMPTY = new KTypeSubstitutor(yf0.f16742);
    private final Map<KTypeParameter, KTypeProjection> substitution;

    /* compiled from: RBMods */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ \u0010\b\u001a\u00020\u00052\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lkotlin/reflect/jvm/internal/types/KTypeSubstitutor$Companion;", "", "<init>", "()V", "EMPTY", "Lkotlin/reflect/jvm/internal/types/KTypeSubstitutor;", "getEMPTY", "()Lkotlin/reflect/jvm/internal/types/KTypeSubstitutor;", "create", "type", "Lkotlin/reflect/KType;", "klass", "Lkotlin/reflect/KClass;", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        public final KTypeSubstitutor create(KClass<?> klass, List<KTypeProjection> arguments) {
            klass.getClass();
            arguments.getClass();
            return new KTypeSubstitutor(kh1.m6543(lr.m6853(CapturedKTypeKt.allTypeParameters(klass), arguments)));
        }

        public final KTypeSubstitutor create(KType type) {
            type.getClass();
            ReflectTypeSystemContext reflectTypeSystemContext = ReflectTypeSystemContext.INSTANCE;
            TypeConstructorMarker typeConstructor = reflectTypeSystemContext.typeConstructor((RigidTypeMarker) type);
            int parametersCount = reflectTypeSystemContext.parametersCount(typeConstructor);
            ArrayList arrayList = new ArrayList(parametersCount);
            for (int i2 = 0; i2 < parametersCount; i2++) {
                TypeParameterMarker parameter = reflectTypeSystemContext.getParameter(typeConstructor, i2);
                parameter.getClass();
                arrayList.add((KTypeParameter) parameter);
            }
            return !arrayList.isEmpty() ? new KTypeSubstitutor(kh1.m6543(lr.m6853(arrayList, type.getArguments()))) : getEMPTY();
        }

        public final KTypeSubstitutor getEMPTY() {
            return KTypeSubstitutor.EMPTY;
        }
    }

    public KTypeSubstitutor(Map<KTypeParameter, KTypeProjection> map) {
        map.getClass();
        this.substitution = map;
    }

    private final KTypeProjection lowerBoundIfFlexible(KTypeProjection kTypeProjection) {
        AbstractKType lowerBound;
        KType type = kTypeProjection.getType();
        AbstractKType abstractKType = type instanceof AbstractKType ? (AbstractKType) type : null;
        return (abstractKType == null || (lowerBound = abstractKType.getLowerBound()) == null) ? kTypeProjection : new KTypeProjection(kTypeProjection.getVariance(), lowerBound);
    }

    private final KTypeProjection upperBoundIfFlexible(KTypeProjection kTypeProjection) {
        AbstractKType upperBound;
        KType type = kTypeProjection.getType();
        AbstractKType abstractKType = type instanceof AbstractKType ? (AbstractKType) type : null;
        return (abstractKType == null || (upperBound = abstractKType.getUpperBound()) == null) ? kTypeProjection : new KTypeProjection(kTypeProjection.getVariance(), upperBound);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (r6.getIsMarkedNullable() == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final KType withNullabilityOf(KType kType, KType kType2) {
        kType.getClass();
        RigidTypeMarker rigidTypeMarker = (RigidTypeMarker) kType;
        boolean z = false;
        RigidTypeMarker withNullability = ReflectTypeSystemContext.INSTANCE.withNullability(rigidTypeMarker, kType2.getIsMarkedNullable() || kType.getIsMarkedNullable());
        if (withNullability instanceof AbstractKType) {
            AbstractKType abstractKType = (AbstractKType) withNullability;
            AbstractKType abstractKType2 = kType2 instanceof AbstractKType ? (AbstractKType) kType2 : null;
            if (abstractKType2 == null || !abstractKType2.getIsDefinitelyNotNullType()) {
                AbstractKType abstractKType3 = rigidTypeMarker instanceof AbstractKType ? (AbstractKType) rigidTypeMarker : null;
                if (abstractKType3 != null) {
                    if (abstractKType3.getIsDefinitelyNotNullType()) {
                    }
                }
                withNullability = abstractKType.makeDefinitelyNotNullAsSpecified(z);
            }
            z = true;
            withNullability = abstractKType.makeDefinitelyNotNullAsSpecified(z);
        }
        withNullability.getClass();
        return (KType) withNullability;
    }

    public final KTypeProjection substitute(KType type) {
        KTypeProjection star;
        type.getClass();
        boolean z = type instanceof AbstractKType;
        AbstractKType abstractKType = z ? (AbstractKType) type : null;
        AbstractKType lowerBound = abstractKType != null ? abstractKType.getLowerBound() : null;
        AbstractKType abstractKType2 = z ? (AbstractKType) type : null;
        AbstractKType upperBound = abstractKType2 != null ? abstractKType2.getUpperBound() : null;
        if (lowerBound != null && upperBound != null) {
            KTypeProjection lowerBoundIfFlexible = lowerBoundIfFlexible(substitute(lowerBound));
            KTypeProjection upperBoundIfFlexible = upperBoundIfFlexible(substitute(upperBound));
            KVariance variance = lowerBoundIfFlexible.getVariance();
            KType type2 = lowerBoundIfFlexible.getType();
            type2.getClass();
            KType type3 = upperBoundIfFlexible.getType();
            type3.getClass();
            return new KTypeProjection(variance, TypeOfImplKt.createPlatformKType(type2, type3));
        }
        KClassifier classifier = type.getClassifier();
        if (classifier == null) {
            return KTypeProjection.INSTANCE.invariant(type);
        }
        KTypeProjection kTypeProjection = this.substitution.get(classifier);
        if (kTypeProjection != null) {
            KVariance variance2 = kTypeProjection.getVariance();
            KType type4 = kTypeProjection.getType();
            return type4 == null ? kTypeProjection : new KTypeProjection(variance2, withNullabilityOf(type4, type));
        }
        KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
        if (!type.getArguments().isEmpty()) {
            List<KTypeProjection> arguments = type.getArguments();
            ArrayList arrayList = new ArrayList(nr.m7566(arguments, 10));
            Iterator<T> it = arguments.iterator();
            while (it.hasNext()) {
                KType type5 = ((KTypeProjection) it.next()).getType();
                if (type5 == null || (star = substitute(type5)) == null) {
                    star = KTypeProjection.INSTANCE.getSTAR();
                }
                arrayList.add(star);
            }
            boolean isMarkedNullable = type.getIsMarkedNullable();
            List<Annotation> annotations = type.getAnnotations();
            AbstractKType abstractKType3 = z ? (AbstractKType) type : null;
            type = KClassifiers.createTypeImpl(classifier, arrayList, isMarkedNullable, annotations, abstractKType3 != null ? abstractKType3.getMutableCollectionClass() : null);
        }
        return companion.invariant(type);
    }
}
