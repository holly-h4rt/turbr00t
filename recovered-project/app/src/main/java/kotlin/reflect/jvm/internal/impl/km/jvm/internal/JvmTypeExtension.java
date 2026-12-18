package kotlin.reflect.jvm.internal.impl.km.jvm.internal;

import i.a42;
import i.g10;
import i.y21;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.km.KmAnnotation;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmExtensionType;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmTypeExtension;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JvmTypeExtension implements KmTypeExtension {
    public static final Companion Companion = new Companion(null);
    public static final KmExtensionType TYPE = new KmExtensionType(a42.f2510.getOrCreateKotlinClass(JvmTypeExtension.class));
    private final List<KmAnnotation> annotations = new ArrayList();
    private boolean isRaw;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (JvmTypeExtension.class.equals(obj != null ? obj.getClass() : null)) {
            obj.getClass();
            JvmTypeExtension jvmTypeExtension = (JvmTypeExtension) obj;
            if (this.isRaw == jvmTypeExtension.isRaw && y21.m9980(this.annotations, jvmTypeExtension.annotations)) {
                return true;
            }
        }
        return false;
    }

    public final List<KmAnnotation> getAnnotations() {
        return this.annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmExtension
    public KmExtensionType getType() {
        return TYPE;
    }

    public int hashCode() {
        return this.annotations.hashCode() + (Boolean.hashCode(this.isRaw) * 31);
    }

    public final boolean isRaw() {
        return this.isRaw;
    }

    public final void setRaw(boolean z) {
        this.isRaw = z;
    }
}
