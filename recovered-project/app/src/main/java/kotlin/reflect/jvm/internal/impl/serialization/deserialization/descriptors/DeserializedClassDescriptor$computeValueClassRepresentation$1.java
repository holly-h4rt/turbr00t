package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import i.mq0;
import i.o3;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class DeserializedClassDescriptor$computeValueClassRepresentation$1 extends o3 implements mq0 {
    public DeserializedClassDescriptor$computeValueClassRepresentation$1(Object obj) {
        super(obj);
    }

    @Override // i.mq0
    public final SimpleType invoke(ProtoBuf.Type type) {
        type.getClass();
        return TypeDeserializer.simpleType$default((TypeDeserializer) this.receiver, type, false, 2, null);
    }
}
