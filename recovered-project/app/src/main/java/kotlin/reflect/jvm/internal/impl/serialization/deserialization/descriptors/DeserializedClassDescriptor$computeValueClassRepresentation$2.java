package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import i.mq0;
import i.vq0;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class DeserializedClassDescriptor$computeValueClassRepresentation$2 extends vq0 implements mq0 {
    public DeserializedClassDescriptor$computeValueClassRepresentation$2(Object obj) {
        super(obj, "getValueClassPropertyType", 1, "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0, DeserializedClassDescriptor.class);
    }

    @Override // i.mq0
    public final SimpleType invoke(Name name) {
        SimpleType valueClassPropertyType;
        name.getClass();
        valueClassPropertyType = ((DeserializedClassDescriptor) this.receiver).getValueClassPropertyType(name);
        return valueClassPropertyType;
    }
}
