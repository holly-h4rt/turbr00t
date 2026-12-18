package kotlin.reflect.jvm.internal.impl.descriptors;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ModalityUtilsKt {
    public static final boolean isFinalClass(ClassDescriptor classDescriptor) {
        classDescriptor.getClass();
        return classDescriptor.getModality() == Modality.FINAL && classDescriptor.getKind() != ClassKind.ENUM_CLASS;
    }
}
