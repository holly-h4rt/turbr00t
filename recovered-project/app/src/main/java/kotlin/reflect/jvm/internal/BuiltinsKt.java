package kotlin.reflect.jvm.internal;

import i.f30;
import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.km.Attributes;
import kotlin.reflect.jvm.internal.impl.km.ClassKind;
import kotlin.reflect.jvm.internal.impl.km.KmClass;
import kotlin.reflect.jvm.internal.impl.km.KmClassifier;
import kotlin.reflect.jvm.internal.impl.km.KmType;
import kotlin.reflect.jvm.internal.impl.km.KmTypeParameter;
import kotlin.reflect.jvm.internal.impl.km.KmTypeProjection;
import kotlin.reflect.jvm.internal.impl.km.KmVariance;
import kotlin.reflect.jvm.internal.impl.km.Modality;
import kotlin.reflect.jvm.internal.impl.km.Visibility;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"createFunctionKmClass", "Lkotlin/reflect/jvm/internal/impl/km/KmClass;", "arity", "", "kotlin-reflection"}, k = 2, mv = {2, 3, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BuiltinsKt {
    public static final KmClass createFunctionKmClass(int i2) {
        KmClass kmClass = new KmClass();
        kmClass.setName("kotlin/Function" + i2);
        Attributes.setKind(kmClass, ClassKind.INTERFACE);
        Attributes.setModality(kmClass, Modality.ABSTRACT);
        Attributes.setVisibility(kmClass, Visibility.PUBLIC);
        if (1 <= i2) {
            int i3 = 1;
            while (true) {
                kmClass.getTypeParameters().add(new KmTypeParameter(f30.m5276(i3, "P"), i3, KmVariance.IN));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        int i4 = i2 + 1;
        kmClass.getTypeParameters().add(new KmTypeParameter("R", i4, KmVariance.OUT));
        List<KmType> supertypes = kmClass.getSupertypes();
        KmType kmType = new KmType();
        kmType.setClassifier(new KmClassifier.Class("kotlin/Function"));
        List<KmTypeProjection> arguments = kmType.getArguments();
        KmVariance kmVariance = KmVariance.INVARIANT;
        KmType kmType2 = new KmType();
        kmType2.setClassifier(new KmClassifier.TypeParameter(i4));
        arguments.add(new KmTypeProjection(kmVariance, kmType2));
        supertypes.add(kmType);
        return kmClass;
    }
}
