package kotlin.reflect.jvm.internal.types;

import i.a42;
import i.cd2;
import i.ed2;
import i.el0;
import i.gd2;
import i.gi;
import i.mq0;
import i.nr;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u0006\u0012\u0002\b\u00030\u0006H\u0000\u001a\b\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\t"}, d2 = {"captureKTypeFromArguments", "Lkotlin/reflect/KType;", "type", "allTypeParameters", "", "Lkotlin/reflect/KTypeParameter;", "Lkotlin/reflect/KClass;", "javaTypeNotSupported", "", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CapturedKTypeKt {
    public static final List<KTypeParameter> allTypeParameters(KClass<?> kClass) {
        kClass.getClass();
        cd2 m5114 = ed2.m5114(kClass, new mq0() { // from class: kotlin.reflect.jvm.internal.types.CapturedKTypeKt$$Lambda$0
            @Override // i.mq0
            public Object invoke(Object obj) {
                KClass allTypeParameters$lambda$0;
                allTypeParameters$lambda$0 = CapturedKTypeKt.allTypeParameters$lambda$0((KClass) obj);
                return allTypeParameters$lambda$0;
            }
        });
        CapturedKTypeKt$$Lambda$1 capturedKTypeKt$$Lambda$1 = new mq0() { // from class: kotlin.reflect.jvm.internal.types.CapturedKTypeKt$$Lambda$1
            @Override // i.mq0
            public Object invoke(Object obj) {
                Iterable allTypeParameters$lambda$1;
                allTypeParameters$lambda$1 = CapturedKTypeKt.allTypeParameters$lambda$1((KClass) obj);
                return allTypeParameters$lambda$1;
            }
        };
        capturedKTypeKt$$Lambda$1.getClass();
        return ed2.m5121(new el0(m5114, capturedKTypeKt$$Lambda$1, gd2.f6109));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KClass allTypeParameters$lambda$0(KClass kClass) {
        Class<?> declaringClass;
        kClass.getClass();
        if (!kClass.isInner() || (declaringClass = gi.m5602(kClass).getDeclaringClass()) == null) {
            return null;
        }
        return a42.f2510.getOrCreateKotlinClass(declaringClass);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable allTypeParameters$lambda$1(KClass kClass) {
        kClass.getClass();
        return kClass.getTypeParameters();
    }

    public static final KType captureKTypeFromArguments(KType kType) {
        int i2;
        kType.getClass();
        KClassifier classifier = kType.getClassifier();
        KClass<?> kClass = classifier instanceof KClass ? (KClass) classifier : null;
        if (kClass == null) {
            return null;
        }
        List<KTypeProjection> arguments = kType.getArguments();
        if (arguments != null && arguments.isEmpty()) {
            return null;
        }
        Iterator<T> it = arguments.iterator();
        while (it.hasNext()) {
            if (((KTypeProjection) it.next()).getVariance() != KVariance.INVARIANT) {
                List<KTypeParameter> allTypeParameters = allTypeParameters(kClass);
                if (allTypeParameters.size() != arguments.size()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(nr.m7566(arguments, 10));
                Iterator<T> it2 = arguments.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    KTypeProjection kTypeProjection = (KTypeProjection) it2.next();
                    if (kTypeProjection.getVariance() != KVariance.INVARIANT) {
                        KType type = kTypeProjection.getType();
                        if (kTypeProjection.getVariance() != KVariance.IN) {
                            type = null;
                        }
                        kTypeProjection = KTypeProjection.INSTANCE.invariant(new CapturedKType(type, new CapturedKTypeConstructor(kTypeProjection), false));
                    }
                    arrayList.add(kTypeProjection);
                }
                KTypeSubstitutor create = KTypeSubstitutor.INSTANCE.create(kClass, arrayList);
                int size = arguments.size();
                for (i2 = 0; i2 < size; i2++) {
                    KTypeProjection kTypeProjection2 = arguments.get(i2);
                    if (kTypeProjection2.getVariance() != KVariance.INVARIANT) {
                        List<KType> upperBounds = allTypeParameters.get(i2).getUpperBounds();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<T> it3 = upperBounds.iterator();
                        while (it3.hasNext()) {
                            KType type2 = create.substitute((KType) it3.next()).getType();
                            type2.getClass();
                            arrayList2.add(type2);
                        }
                        if (kTypeProjection2.getVariance() == KVariance.OUT) {
                            KType type3 = kTypeProjection2.getType();
                            type3.getClass();
                            arrayList2.add(type3);
                        }
                        KType type4 = ((KTypeProjection) arrayList.get(i2)).getType();
                        type4.getClass();
                        ((CapturedKType) type4).getTypeConstructor().setSupertypes(arrayList2);
                    }
                }
                boolean isMarkedNullable = kType.getIsMarkedNullable();
                List<Annotation> annotations = kType.getAnnotations();
                boolean z = kType instanceof AbstractKType;
                AbstractKType abstractKType = z ? (AbstractKType) kType : null;
                KType abbreviation = abstractKType != null ? abstractKType.getAbbreviation() : null;
                AbstractKType abstractKType2 = z ? (AbstractKType) kType : null;
                return new SimpleKType(kClass, arrayList, isMarkedNullable, annotations, abbreviation, false, false, false, abstractKType2 != null ? abstractKType2.getMutableCollectionClass() : null, null, 512, null);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void javaTypeNotSupported() {
        throw new KotlinReflectionInternalError("javaType for captured types is not supported");
    }
}
