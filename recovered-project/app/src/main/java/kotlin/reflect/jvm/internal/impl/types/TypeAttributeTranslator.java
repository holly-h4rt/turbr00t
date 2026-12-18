package kotlin.reflect.jvm.internal.impl.types;

import i.jw0;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface TypeAttributeTranslator {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ TypeAttributes toAttributes$default(TypeAttributeTranslator typeAttributeTranslator, Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor, int i2, Object obj) {
            if (obj != null) {
                jw0.m6358("Super calls with default arguments not supported in this target, function: toAttributes");
                return null;
            }
            if ((i2 & 2) != 0) {
                typeConstructor = null;
            }
            if ((i2 & 4) != 0) {
                declarationDescriptor = null;
            }
            return typeAttributeTranslator.toAttributes(annotations, typeConstructor, declarationDescriptor);
        }
    }

    TypeAttributes toAttributes(Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor);
}
