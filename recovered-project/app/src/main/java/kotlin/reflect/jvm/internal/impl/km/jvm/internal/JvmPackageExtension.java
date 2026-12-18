package kotlin.reflect.jvm.internal.impl.km.jvm.internal;

import i.a42;
import i.g10;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.km.KmProperty;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmExtensionType;
import kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmPackageExtension;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JvmPackageExtension implements KmPackageExtension {
    public static final Companion Companion = new Companion(null);
    public static final KmExtensionType TYPE = new KmExtensionType(a42.f2510.getOrCreateKotlinClass(JvmPackageExtension.class));
    private final List<KmProperty> localDelegatedProperties = new ArrayList(0);
    private String moduleName;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }
    }

    public final List<KmProperty> getLocalDelegatedProperties() {
        return this.localDelegatedProperties;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.internal.extensions.KmExtension
    public KmExtensionType getType() {
        return TYPE;
    }

    public final void setModuleName(String str) {
        this.moduleName = str;
    }
}
