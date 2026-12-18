package kotlin.reflect.full;

import i.nr;
import i.xf0;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.SystemPropertiesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.types.CapturedKTypeKt;
import kotlin.reflect.jvm.internal.types.SimpleKType;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a=\u0010\t\u001a\u00020\b*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001aM\u0010\r\u001a\u00020\b*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u001e\u0010\u0019\u001a\u00020\b*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lkotlin/reflect/KClassifier;", "", "Lkotlin/reflect/KTypeProjection;", "arguments", "", "nullable", "", "annotations", "Lkotlin/reflect/KType;", "createType", "(Lkotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;)Lkotlin/reflect/KType;", "Lkotlin/reflect/KClass;", "mutableCollectionClass", "createTypeImpl", "(Lkotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;Lkotlin/reflect/KClass;)Lkotlin/reflect/KType;", "", "parametersSize", "argumentsSize", "Li/zw2;", "checkArgumentsSize", "(II)V", "getStarProjectedType", "(Lkotlin/reflect/KClassifier;)Lkotlin/reflect/KType;", "getStarProjectedType$annotations", "(Lkotlin/reflect/KClassifier;)V", "starProjectedType", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class KClassifiers {
    public static final void checkArgumentsSize(int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        throw new IllegalArgumentException("Class declares " + i2 + " type parameters, but " + i3 + " were provided.");
    }

    public static final KType createType(KClassifier kClassifier, List<KTypeProjection> list, boolean z, List<? extends Annotation> list2) {
        kClassifier.getClass();
        list.getClass();
        list2.getClass();
        return createTypeImpl$default(kClassifier, list, z, list2, null, 8, null);
    }

    public static /* synthetic */ KType createType$default(KClassifier kClassifier, List list, boolean z, List list2, int i2, Object obj) {
        int i3 = i2 & 1;
        xf0 xf0Var = xf0.f16260;
        if (i3 != 0) {
            list = xf0Var;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            list2 = xf0Var;
        }
        return createType(kClassifier, list, z, list2);
    }

    public static final KType createTypeImpl(KClassifier kClassifier, List<KTypeProjection> list, boolean z, List<? extends Annotation> list2, KClass<?> kClass) {
        kClassifier.getClass();
        list.getClass();
        list2.getClass();
        if (SystemPropertiesKt.getUseK1Implementation()) {
            return K1ImplementationKt.createK1KType(kClassifier, list, z);
        }
        KClass kClass2 = kClassifier instanceof KClass ? (KClass) kClassifier : null;
        List<KTypeParameter> allTypeParameters = kClass2 != null ? CapturedKTypeKt.allTypeParameters(kClass2) : null;
        if (allTypeParameters == null) {
            allTypeParameters = xf0.f16260;
        }
        checkArgumentsSize(allTypeParameters.size(), list.size());
        return new SimpleKType(kClassifier, list, z, list2, null, false, false, false, kClass, null, 512, null);
    }

    public static /* synthetic */ KType createTypeImpl$default(KClassifier kClassifier, List list, boolean z, List list2, KClass kClass, int i2, Object obj) {
        int i3 = i2 & 1;
        xf0 xf0Var = xf0.f16260;
        if (i3 != 0) {
            list = xf0Var;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            list2 = xf0Var;
        }
        if ((i2 & 8) != 0) {
            kClass = null;
        }
        return createTypeImpl(kClassifier, list, z, list2, kClass);
    }

    public static final KType getStarProjectedType(KClassifier kClassifier) {
        int i2;
        ClassDescriptor descriptor;
        kClassifier.getClass();
        ArrayList arrayList = null;
        KClassImpl kClassImpl = kClassifier instanceof KClassImpl ? (KClassImpl) kClassifier : null;
        if (kClassImpl == null || (descriptor = kClassImpl.getDescriptor()) == null) {
            i2 = 7;
        } else {
            List<TypeParameterDescriptor> parameters = descriptor.getTypeConstructor().getParameters();
            parameters.getClass();
            if (parameters.isEmpty()) {
                return createType$default(kClassifier, null, false, null, 7, null);
            }
            arrayList = new ArrayList(nr.m7566(parameters, 10));
            for (TypeParameterDescriptor typeParameterDescriptor : parameters) {
                arrayList.add(KTypeProjection.INSTANCE.getSTAR());
            }
            i2 = 6;
        }
        return createType$default(kClassifier, arrayList, false, null, i2, null);
    }

    public static /* synthetic */ void getStarProjectedType$annotations(KClassifier kClassifier) {
    }
}
