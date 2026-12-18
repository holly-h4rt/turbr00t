package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import i.jk;
import i.l50;
import i.nr;
import i.xf0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class AbstractAnnotationLoader<A> implements AnnotationLoader<A> {
    private final SerializerExtensionProtocol protocol;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AbstractAnnotationLoader(SerializerExtensionProtocol serializerExtensionProtocol) {
        serializerExtensionProtocol.getClass();
        this.protocol = serializerExtensionProtocol;
    }

    public final SerializerExtensionProtocol getProtocol() {
        return this.protocol;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List<A> loadCallableAnnotations(ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        ArrayList arrayList;
        GeneratedMessageLite.ExtendableMessage extendableMessage;
        Object propertyAnnotation;
        protoContainer.getClass();
        messageLite.getClass();
        annotatedCallableKind.getClass();
        if (messageLite instanceof ProtoBuf.Constructor) {
            extendableMessage = (ProtoBuf.Constructor) messageLite;
            propertyAnnotation = this.protocol.getConstructorAnnotation();
        } else {
            if (!(messageLite instanceof ProtoBuf.Function)) {
                arrayList = null;
                if (messageLite instanceof ProtoBuf.Property) {
                    int i2 = WhenMappings.$EnumSwitchMapping$0[annotatedCallableKind.ordinal()];
                    if (i2 == 1) {
                        extendableMessage = (ProtoBuf.Property) messageLite;
                        propertyAnnotation = this.protocol.getPropertyAnnotation();
                    } else if (i2 == 2) {
                        extendableMessage = (ProtoBuf.Property) messageLite;
                        propertyAnnotation = this.protocol.getPropertyGetterAnnotation();
                    } else if (i2 == 3) {
                        extendableMessage = (ProtoBuf.Property) messageLite;
                        propertyAnnotation = this.protocol.getPropertySetterAnnotation();
                    } else {
                        jk.m6318("Unsupported callable kind with property proto");
                    }
                } else {
                    l50.m6675(messageLite, "Unknown message: ");
                }
                return arrayList;
            }
            extendableMessage = (ProtoBuf.Function) messageLite;
            propertyAnnotation = this.protocol.getFunctionAnnotation();
        }
        Iterable iterable = (List) extendableMessage.getExtension(propertyAnnotation);
        if (iterable == null) {
            iterable = xf0.f16260;
        }
        arrayList = new ArrayList(nr.m7566(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(loadAnnotation((ProtoBuf.Annotation) it.next(), protoContainer.getNameResolver()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List<A> loadClassAnnotations(ProtoContainer.Class r5) {
        r5.getClass();
        Iterable iterable = (List) r5.getClassProto().getExtension(this.protocol.getClassAnnotation());
        if (iterable == null) {
            iterable = xf0.f16260;
        }
        ArrayList arrayList = new ArrayList(nr.m7566(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(loadAnnotation((ProtoBuf.Annotation) it.next(), r5.getNameResolver()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List<A> loadContextParameterAnnotations(ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind, int i2, ProtoBuf.ValueParameter valueParameter) {
        protoContainer.getClass();
        messageLite.getClass();
        annotatedCallableKind.getClass();
        List<A> loadValueParameterAnnotations = valueParameter != null ? loadValueParameterAnnotations(protoContainer, messageLite, annotatedCallableKind, i2, valueParameter) : null;
        return loadValueParameterAnnotations == null ? xf0.f16260 : loadValueParameterAnnotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List<A> loadEnumEntryAnnotations(ProtoContainer protoContainer, ProtoBuf.EnumEntry enumEntry) {
        protoContainer.getClass();
        enumEntry.getClass();
        Iterable iterable = (List) enumEntry.getExtension(this.protocol.getEnumEntryAnnotation());
        if (iterable == null) {
            iterable = xf0.f16260;
        }
        ArrayList arrayList = new ArrayList(nr.m7566(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(loadAnnotation((ProtoBuf.Annotation) it.next(), protoContainer.getNameResolver()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005e A[LOOP:0: B:10:0x0058->B:12:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0047  */
    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<A> loadExtensionReceiverParameterAnnotations(ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        Object propertyExtensionReceiverAnnotation;
        GeneratedMessageLite.ExtendableMessage extendableMessage;
        Iterator it;
        protoContainer.getClass();
        messageLite.getClass();
        annotatedCallableKind.getClass();
        List list = null;
        if (messageLite instanceof ProtoBuf.Function) {
            propertyExtensionReceiverAnnotation = this.protocol.getFunctionExtensionReceiverAnnotation();
            if (propertyExtensionReceiverAnnotation != null) {
                extendableMessage = (ProtoBuf.Function) messageLite;
                list = (List) extendableMessage.getExtension(propertyExtensionReceiverAnnotation);
            }
            if (list == null) {
                list = xf0.f16260;
            }
            ArrayList arrayList = new ArrayList(nr.m7566(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(loadAnnotation((ProtoBuf.Annotation) it.next(), protoContainer.getNameResolver()));
            }
            return arrayList;
        }
        if (!(messageLite instanceof ProtoBuf.Property)) {
            l50.m6675(messageLite, "Unknown message: ");
            return null;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[annotatedCallableKind.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            l50.m6675(annotatedCallableKind, "Unsupported callable kind with property proto for receiver annotations: ");
            return null;
        }
        propertyExtensionReceiverAnnotation = this.protocol.getPropertyExtensionReceiverAnnotation();
        if (propertyExtensionReceiverAnnotation != null) {
            extendableMessage = (ProtoBuf.Property) messageLite;
            list = (List) extendableMessage.getExtension(propertyExtensionReceiverAnnotation);
        }
        if (list == null) {
        }
        ArrayList arrayList2 = new ArrayList(nr.m7566(list, 10));
        it = list.iterator();
        while (it.hasNext()) {
        }
        return arrayList2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List<A> loadPropertyBackingFieldAnnotations(ProtoContainer protoContainer, ProtoBuf.Property property) {
        protoContainer.getClass();
        property.getClass();
        GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertyBackingFieldAnnotation = this.protocol.getPropertyBackingFieldAnnotation();
        List list = propertyBackingFieldAnnotation != null ? (List) property.getExtension(propertyBackingFieldAnnotation) : null;
        if (list == null) {
            list = xf0.f16260;
        }
        ArrayList arrayList = new ArrayList(nr.m7566(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(loadAnnotation((ProtoBuf.Annotation) it.next(), protoContainer.getNameResolver()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List<A> loadPropertyDelegateFieldAnnotations(ProtoContainer protoContainer, ProtoBuf.Property property) {
        protoContainer.getClass();
        property.getClass();
        GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertyDelegatedFieldAnnotation = this.protocol.getPropertyDelegatedFieldAnnotation();
        List list = propertyDelegatedFieldAnnotation != null ? (List) property.getExtension(propertyDelegatedFieldAnnotation) : null;
        if (list == null) {
            list = xf0.f16260;
        }
        ArrayList arrayList = new ArrayList(nr.m7566(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(loadAnnotation((ProtoBuf.Annotation) it.next(), protoContainer.getNameResolver()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List<A> loadTypeAnnotations(ProtoBuf.Type type, NameResolver nameResolver) {
        type.getClass();
        nameResolver.getClass();
        Iterable iterable = (List) type.getExtension(this.protocol.getTypeAnnotation());
        if (iterable == null) {
            iterable = xf0.f16260;
        }
        ArrayList arrayList = new ArrayList(nr.m7566(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(loadAnnotation((ProtoBuf.Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List<A> loadTypeParameterAnnotations(ProtoBuf.TypeParameter typeParameter, NameResolver nameResolver) {
        typeParameter.getClass();
        nameResolver.getClass();
        Iterable iterable = (List) typeParameter.getExtension(this.protocol.getTypeParameterAnnotation());
        if (iterable == null) {
            iterable = xf0.f16260;
        }
        ArrayList arrayList = new ArrayList(nr.m7566(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(loadAnnotation((ProtoBuf.Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    public List<A> loadValueParameterAnnotations(ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind, int i2, ProtoBuf.ValueParameter valueParameter) {
        protoContainer.getClass();
        messageLite.getClass();
        annotatedCallableKind.getClass();
        valueParameter.getClass();
        Iterable iterable = (List) valueParameter.getExtension(this.protocol.getParameterAnnotation());
        if (iterable == null) {
            iterable = xf0.f16260;
        }
        ArrayList arrayList = new ArrayList(nr.m7566(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(loadAnnotation((ProtoBuf.Annotation) it.next(), protoContainer.getNameResolver()));
        }
        return arrayList;
    }
}
