package kotlin.reflect.jvm.internal.impl.km.internal.extensions;

import i.jw0;
import i.y21;
import java.util.Collection;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.km.KmClass;
import kotlin.reflect.jvm.internal.impl.km.KmConstructor;
import kotlin.reflect.jvm.internal.impl.km.KmFunction;
import kotlin.reflect.jvm.internal.impl.km.KmPackage;
import kotlin.reflect.jvm.internal.impl.km.KmProperty;
import kotlin.reflect.jvm.internal.impl.km.KmType;
import kotlin.reflect.jvm.internal.impl.km.KmTypeParameter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ExtensionNodesKt {
    public static final KmClassExtension getExtension(KmClass kmClass, KmExtensionType kmExtensionType) {
        kmClass.getClass();
        kmExtensionType.getClass();
        return (KmClassExtension) singleOfType(kmClass.getExtensions$kotlin_metadata(), kmExtensionType);
    }

    public static final KmConstructorExtension getExtension(KmConstructor kmConstructor, KmExtensionType kmExtensionType) {
        kmConstructor.getClass();
        kmExtensionType.getClass();
        return (KmConstructorExtension) singleOfType(kmConstructor.getExtensions$kotlin_metadata(), kmExtensionType);
    }

    public static final KmFunctionExtension getExtension(KmFunction kmFunction, KmExtensionType kmExtensionType) {
        kmFunction.getClass();
        kmExtensionType.getClass();
        return (KmFunctionExtension) singleOfType(kmFunction.getExtensions$kotlin_metadata(), kmExtensionType);
    }

    public static final KmPackageExtension getExtension(KmPackage kmPackage, KmExtensionType kmExtensionType) {
        kmPackage.getClass();
        kmExtensionType.getClass();
        return (KmPackageExtension) singleOfType(kmPackage.getExtensions$kotlin_metadata(), kmExtensionType);
    }

    public static final KmPropertyExtension getExtension(KmProperty kmProperty, KmExtensionType kmExtensionType) {
        kmProperty.getClass();
        kmExtensionType.getClass();
        return (KmPropertyExtension) singleOfType(kmProperty.getExtensions$kotlin_metadata(), kmExtensionType);
    }

    public static final KmTypeExtension getExtension(KmType kmType, KmExtensionType kmExtensionType) {
        kmType.getClass();
        kmExtensionType.getClass();
        return (KmTypeExtension) singleOfType(kmType.getExtensions$kotlin_metadata(), kmExtensionType);
    }

    public static final KmTypeParameterExtension getExtension(KmTypeParameter kmTypeParameter, KmExtensionType kmExtensionType) {
        kmTypeParameter.getClass();
        kmExtensionType.getClass();
        return (KmTypeParameterExtension) singleOfType(kmTypeParameter.getExtensions$kotlin_metadata(), kmExtensionType);
    }

    private static final <N extends KmExtension> N singleOfType(Collection<? extends N> collection, KmExtensionType kmExtensionType) {
        String str;
        Iterator<? extends N> it = collection.iterator();
        N n = null;
        while (true) {
            if (it.hasNext()) {
                N next = it.next();
                if (y21.m9980(next.getType(), kmExtensionType)) {
                    if (n != null) {
                        str = "Multiple extensions handle the same extension type: ";
                        break;
                    }
                    n = next;
                }
            } else {
                if (n != null) {
                    return n;
                }
                str = "No extensions handle the extension type: ";
            }
        }
        jw0.m6364(kmExtensionType, str);
        return null;
    }
}
