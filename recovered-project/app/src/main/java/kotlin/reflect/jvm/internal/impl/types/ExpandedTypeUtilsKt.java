package kotlin.reflect.jvm.internal.impl.types;

import i.kh1;
import i.lr;
import i.mr;
import i.nr;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSubstitutorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ExpandedTypeUtilsKt {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            try {
                iArr[TypeVariance.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final TypeParameterMarker asTypeParameter(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker) {
        return typeSystemCommonBackendContext.getTypeParameterClassifier(typeSystemCommonBackendContext.typeConstructor(kotlinTypeMarker));
    }

    private static final TypeParameterMarker asTypeParameterOrArrayThereof(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker) {
        KotlinTypeMarker type;
        TypeParameterMarker asTypeParameter = asTypeParameter(typeSystemCommonBackendContext, kotlinTypeMarker);
        if (asTypeParameter != null) {
            return asTypeParameter;
        }
        if (!typeSystemCommonBackendContext.isArrayOrNullableArray(kotlinTypeMarker) || (type = typeSystemCommonBackendContext.getType((TypeArgumentMarker) lr.m6841(typeSystemCommonBackendContext.getArguments(kotlinTypeMarker)))) == null) {
            return null;
        }
        return asTypeParameterOrArrayThereof(typeSystemCommonBackendContext, type);
    }

    public static final KotlinTypeMarker computeExpandedTypeForInlineClass(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker) {
        typeSystemCommonBackendContext.getClass();
        kotlinTypeMarker.getClass();
        return computeExpandedTypeInner(typeSystemCommonBackendContext, kotlinTypeMarker, new HashSet());
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
    
        if (r3.isMarkedNullable(r4) != false) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final KotlinTypeMarker computeExpandedTypeInner(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker, HashSet<TypeConstructorMarker> hashSet) {
        KotlinTypeMarker computeExpandedTypeInner;
        TypeConstructorMarker typeConstructor = typeSystemCommonBackendContext.typeConstructor(kotlinTypeMarker);
        if (hashSet.add(typeConstructor)) {
            TypeParameterMarker typeParameterClassifier = typeSystemCommonBackendContext.getTypeParameterClassifier(typeConstructor);
            if (typeParameterClassifier != null) {
                KotlinTypeMarker representativeUpperBound = typeSystemCommonBackendContext.getRepresentativeUpperBound(typeParameterClassifier);
                computeExpandedTypeInner = computeExpandedTypeInner(typeSystemCommonBackendContext, representativeUpperBound, hashSet);
                if (computeExpandedTypeInner != null) {
                    boolean z = typeSystemCommonBackendContext.isInlineClass(typeSystemCommonBackendContext.typeConstructor(representativeUpperBound)) || ((representativeUpperBound instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.isPrimitiveType((SimpleTypeMarker) representativeUpperBound));
                    if ((computeExpandedTypeInner instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.isPrimitiveType((SimpleTypeMarker) computeExpandedTypeInner) && typeSystemCommonBackendContext.isNullableType(kotlinTypeMarker) && z) {
                        return typeSystemCommonBackendContext.makeNullable(representativeUpperBound);
                    }
                    if (!typeSystemCommonBackendContext.isNullableType(computeExpandedTypeInner)) {
                    }
                    return computeExpandedTypeInner;
                }
            } else {
                if (!typeSystemCommonBackendContext.isInlineClass(typeConstructor)) {
                    return kotlinTypeMarker;
                }
                KotlinTypeMarker substitutedUnderlyingType = getSubstitutedUnderlyingType(typeSystemCommonBackendContext, kotlinTypeMarker);
                if (substitutedUnderlyingType != null && (computeExpandedTypeInner = computeExpandedTypeInner(typeSystemCommonBackendContext, substitutedUnderlyingType, hashSet)) != null) {
                    if (typeSystemCommonBackendContext.isNullableType(kotlinTypeMarker)) {
                        if (typeSystemCommonBackendContext.isNullableType(computeExpandedTypeInner)) {
                            return kotlinTypeMarker;
                        }
                        if ((computeExpandedTypeInner instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.isPrimitiveType((SimpleTypeMarker) computeExpandedTypeInner)) {
                            return kotlinTypeMarker;
                        }
                        return typeSystemCommonBackendContext.makeNullable(computeExpandedTypeInner);
                    }
                    return computeExpandedTypeInner;
                }
            }
        }
        return null;
    }

    private static final KotlinTypeMarker getSubstitutedUnderlyingType(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker) {
        List<TypeParameterMarker> parameters = typeSystemCommonBackendContext.getParameters(typeSystemCommonBackendContext.typeConstructor(kotlinTypeMarker));
        List<TypeArgumentMarker> arguments = typeSystemCommonBackendContext.getArguments(kotlinTypeMarker);
        ArrayList arrayList = new ArrayList(nr.m7566(arguments, 10));
        int i2 = 0;
        for (Object obj : arguments) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                mr.m7317();
                throw null;
            }
            KotlinTypeMarker type = typeSystemCommonBackendContext.getType((TypeArgumentMarker) obj);
            if (type == null) {
                type = typeSystemCommonBackendContext.getRepresentativeUpperBound(parameters.get(i2));
            }
            arrayList.add(type);
            i2 = i3;
        }
        ArrayList arrayList2 = new ArrayList(nr.m7566(parameters, 10));
        Iterator<T> it = parameters.iterator();
        while (it.hasNext()) {
            arrayList2.add(typeSystemCommonBackendContext.getTypeConstructor((TypeParameterMarker) it.next()));
        }
        TypeSubstitutorMarker typeSubstitutorForUnderlyingType = typeSystemCommonBackendContext.typeSubstitutorForUnderlyingType(kh1.m6543(lr.m6853(arrayList2, arrayList)));
        KotlinTypeMarker unsubstitutedUnderlyingType = typeSystemCommonBackendContext.getUnsubstitutedUnderlyingType(kotlinTypeMarker);
        if (unsubstitutedUnderlyingType == null) {
            return null;
        }
        TypeParameterMarker asTypeParameterOrArrayThereof = asTypeParameterOrArrayThereof(typeSystemCommonBackendContext, unsubstitutedUnderlyingType);
        return asTypeParameterOrArrayThereof == null ? typeSystemCommonBackendContext.safeSubstitute(typeSubstitutorForUnderlyingType, unsubstitutedUnderlyingType) : substituteUpperBound(typeSystemCommonBackendContext, unsubstitutedUnderlyingType, typeSystemCommonBackendContext.safeSubstitute(typeSubstitutorForUnderlyingType, typeSystemCommonBackendContext.getRepresentativeUpperBound(asTypeParameterOrArrayThereof)));
    }

    private static final KotlinTypeMarker substituteUpperBound(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2) {
        KotlinTypeMarker substituteUpperBound;
        if (asTypeParameter(typeSystemCommonBackendContext, kotlinTypeMarker) == null) {
            TypeArgumentMarker typeArgumentMarker = (TypeArgumentMarker) lr.m6841(typeSystemCommonBackendContext.getArguments(kotlinTypeMarker));
            if (WhenMappings.$EnumSwitchMapping$0[typeSystemCommonBackendContext.getVariance(typeArgumentMarker).ordinal()] == 1) {
                substituteUpperBound = typeSystemCommonBackendContext.nullableAnyType();
            } else {
                KotlinTypeMarker type = typeSystemCommonBackendContext.getType(typeArgumentMarker);
                type.getClass();
                substituteUpperBound = substituteUpperBound(typeSystemCommonBackendContext, type, kotlinTypeMarker2);
            }
            kotlinTypeMarker2 = typeSystemCommonBackendContext.arrayType(substituteUpperBound);
            if (!typeSystemCommonBackendContext.isNullableType(kotlinTypeMarker)) {
                return kotlinTypeMarker2;
            }
        } else if (!typeSystemCommonBackendContext.isNullableType(kotlinTypeMarker)) {
            return kotlinTypeMarker2;
        }
        return typeSystemCommonBackendContext.makeNullable(kotlinTypeMarker2);
    }
}
