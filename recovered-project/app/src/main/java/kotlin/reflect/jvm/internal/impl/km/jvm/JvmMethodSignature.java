package kotlin.reflect.jvm.internal.impl.km.jvm;

import i.y21;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JvmMethodSignature extends JvmMemberSignature {
    private final String descriptor;
    private final String name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmMethodSignature(String str, String str2) {
        super(null);
        str.getClass();
        str2.getClass();
        this.name = str;
        this.descriptor = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JvmMethodSignature) {
            JvmMethodSignature jvmMethodSignature = (JvmMethodSignature) obj;
            if (y21.m9980(this.name, jvmMethodSignature.name) && y21.m9980(this.descriptor, jvmMethodSignature.descriptor)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.jvm.JvmMemberSignature
    public String getDescriptor() {
        return this.descriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.jvm.JvmMemberSignature
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.descriptor.hashCode() + (this.name.hashCode() * 31);
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.jvm.JvmMemberSignature
    public String toString() {
        return getName() + getDescriptor();
    }
}
