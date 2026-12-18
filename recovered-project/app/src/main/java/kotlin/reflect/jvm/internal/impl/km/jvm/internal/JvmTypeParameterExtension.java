package kotlin.reflect.jvm.internal.impl.km.jvm.internal;

import i.a42;
import i.g10;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.km.KmAnnotation;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmExtensionType;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmTypeParameterExtension;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JvmTypeParameterExtension implements KmTypeParameterExtension {
    public static final Companion Companion = new Companion(null);
    public static final KmExtensionType TYPE = new KmExtensionType(a42.f2510.getOrCreateKotlinClass(JvmTypeParameterExtension.class));
    private final List<KmAnnotation> annotations = new ArrayList();

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    public final List<KmAnnotation> getAnnotations() {
        return this.annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmExtension
    public KmExtensionType getType() {
        return TYPE;
    }
}
