package kotlin.reflect.jvm.internal.impl.km.internal.extensions;

import i.gi;
import i.y21;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class KmExtensionType {
    private final KClass<? extends KmExtension> klass;

    public KmExtensionType(KClass<? extends KmExtension> kClass) {
        kClass.getClass();
        this.klass = kClass;
    }

    public boolean equals(Object obj) {
        return (obj instanceof KmExtensionType) && y21.m9980(this.klass, ((KmExtensionType) obj).klass);
    }

    public int hashCode() {
        return this.klass.hashCode();
    }

    public String toString() {
        return gi.m5602(this.klass).getName();
    }
}
