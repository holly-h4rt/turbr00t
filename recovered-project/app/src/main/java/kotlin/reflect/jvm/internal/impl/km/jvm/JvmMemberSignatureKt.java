package kotlin.reflect.jvm.internal.impl.km.jvm;

import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JvmMemberSignatureKt {
    public static final JvmFieldSignature wrapAsPublic(JvmMemberSignature.Field field) {
        field.getClass();
        return new JvmFieldSignature(field.getName(), field.getDesc());
    }

    public static final JvmMethodSignature wrapAsPublic(JvmMemberSignature.Method method) {
        method.getClass();
        return new JvmMethodSignature(method.getName(), method.getDesc());
    }
}
