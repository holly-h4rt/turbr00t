package kotlin.reflect.jvm.internal.impl.metadata.serialization;

import java.util.Arrays;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
final class TableElementWrapper<Element extends GeneratedMessageLite.Builder<?, Element>> {
    private final Element builder;
    private final byte[] bytes;
    private final int hashCode;

    public TableElementWrapper(Element element) {
        element.getClass();
        this.builder = element;
        byte[] byteArray = element.build().toByteArray();
        byteArray.getClass();
        this.bytes = byteArray;
        this.hashCode = Arrays.hashCode(byteArray);
    }

    public boolean equals(Object obj) {
        return (obj instanceof TableElementWrapper) && Arrays.equals(this.bytes, ((TableElementWrapper) obj).bytes);
    }

    public int hashCode() {
        return this.hashCode;
    }
}
