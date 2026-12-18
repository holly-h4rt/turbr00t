package kotlin.reflect.jvm.internal.impl.km.jvm;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.km.KmAnnotation;
import kotlin.reflect.jvm.internal.impl.km.KmType;
import kotlin.reflect.jvm.internal.impl.km.jvm.internal.JvmExtensionNodesKt;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JvmExtensionsKt {
    public static final List<KmAnnotation> getAnnotations(KmType kmType) {
        kmType.getClass();
        return JvmExtensionNodesKt.getJvm(kmType).getAnnotations();
    }
}
