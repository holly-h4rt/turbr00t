package kotlin.reflect.jvm.internal.impl.km.internal;

import i.jw0;
import java.util.Iterator;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.km.ClassNameKt;
import kotlin.reflect.jvm.internal.impl.km.KmAnnotation;
import kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.serialization.StringTable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class WriteUtilsKt {
    public static final int getClassNameIndex(StringTable stringTable, String str) {
        boolean z;
        stringTable.getClass();
        str.getClass();
        if (ClassNameKt.isLocalClassName(str)) {
            z = true;
            str = str.substring(1);
        } else {
            z = false;
        }
        return stringTable.getQualifiedClassNameIndex(str, z);
    }

    public static final ProtoBuf.Annotation.Builder writeAnnotation(KmAnnotation kmAnnotation, StringTable stringTable) {
        kmAnnotation.getClass();
        stringTable.getClass();
        ProtoBuf.Annotation.Builder newBuilder = ProtoBuf.Annotation.newBuilder();
        newBuilder.setId(getClassNameIndex(stringTable, kmAnnotation.getClassName()));
        for (Map.Entry<String, KmAnnotationArgument> entry : kmAnnotation.getArguments().entrySet()) {
            String key = entry.getKey();
            KmAnnotationArgument value = entry.getValue();
            ProtoBuf.Annotation.Argument.Builder newBuilder2 = ProtoBuf.Annotation.Argument.newBuilder();
            newBuilder2.setNameId(stringTable.getStringIndex(key));
            newBuilder2.setValue(writeAnnotationArgument(value, stringTable).build());
            newBuilder.addArgument(newBuilder2);
        }
        return newBuilder;
    }

    public static final ProtoBuf.Annotation.Argument.Value.Builder writeAnnotationArgument(KmAnnotationArgument kmAnnotationArgument, StringTable stringTable) {
        long m11008getValuesVKNKU;
        long m11007getValuepVg5ArA;
        long j;
        long j2;
        int intValue;
        kmAnnotationArgument.getClass();
        stringTable.getClass();
        ProtoBuf.Annotation.Argument.Value.Builder newBuilder = ProtoBuf.Annotation.Argument.Value.newBuilder();
        if (kmAnnotationArgument instanceof KmAnnotationArgument.ByteValue) {
            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.BYTE);
            intValue = ((KmAnnotationArgument.ByteValue) kmAnnotationArgument).getValue().byteValue();
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.CharValue) {
            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.CHAR);
            intValue = ((KmAnnotationArgument.CharValue) kmAnnotationArgument).getValue().charValue();
        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.ShortValue) {
            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.SHORT);
            intValue = ((KmAnnotationArgument.ShortValue) kmAnnotationArgument).getValue().shortValue();
        } else {
            if (!(kmAnnotationArgument instanceof KmAnnotationArgument.IntValue)) {
                if (!(kmAnnotationArgument instanceof KmAnnotationArgument.LongValue)) {
                    if (kmAnnotationArgument instanceof KmAnnotationArgument.FloatValue) {
                        newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.FLOAT);
                        newBuilder.setFloatValue(((KmAnnotationArgument.FloatValue) kmAnnotationArgument).getValue().floatValue());
                    } else if (kmAnnotationArgument instanceof KmAnnotationArgument.DoubleValue) {
                        newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.DOUBLE);
                        newBuilder.setDoubleValue(((KmAnnotationArgument.DoubleValue) kmAnnotationArgument).getValue().doubleValue());
                    } else if (kmAnnotationArgument instanceof KmAnnotationArgument.BooleanValue) {
                        newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.BOOLEAN);
                        j2 = ((KmAnnotationArgument.BooleanValue) kmAnnotationArgument).getValue().booleanValue() ? 1L : 0L;
                    } else {
                        if (kmAnnotationArgument instanceof KmAnnotationArgument.UByteValue) {
                            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.BYTE);
                            m11007getValuepVg5ArA = ((KmAnnotationArgument.UByteValue) kmAnnotationArgument).m11006getValuew2LRezQ();
                            j = 255;
                        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.UShortValue) {
                            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.SHORT);
                            m11007getValuepVg5ArA = ((KmAnnotationArgument.UShortValue) kmAnnotationArgument).m11009getValueMh2AYeg();
                            j = 65535;
                        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.UIntValue) {
                            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.INT);
                            m11007getValuepVg5ArA = ((KmAnnotationArgument.UIntValue) kmAnnotationArgument).m11007getValuepVg5ArA();
                            j = 4294967295L;
                        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.ULongValue) {
                            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.LONG);
                            m11008getValuesVKNKU = ((KmAnnotationArgument.ULongValue) kmAnnotationArgument).m11008getValuesVKNKU();
                            newBuilder.setIntValue(m11008getValuesVKNKU);
                            newBuilder.setFlags(Flags.IS_UNSIGNED.toFlags(Boolean.TRUE));
                        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.StringValue) {
                            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.STRING);
                            newBuilder.setStringValue(stringTable.getStringIndex(((KmAnnotationArgument.StringValue) kmAnnotationArgument).getValue()));
                        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.KClassValue) {
                            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.CLASS);
                            newBuilder.setClassId(getClassNameIndex(stringTable, ((KmAnnotationArgument.KClassValue) kmAnnotationArgument).getClassName()));
                        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.ArrayKClassValue) {
                            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.CLASS);
                            KmAnnotationArgument.ArrayKClassValue arrayKClassValue = (KmAnnotationArgument.ArrayKClassValue) kmAnnotationArgument;
                            newBuilder.setClassId(getClassNameIndex(stringTable, arrayKClassValue.getClassName()));
                            newBuilder.setArrayDimensionCount(arrayKClassValue.getArrayDimensionCount());
                        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.EnumValue) {
                            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.ENUM);
                            KmAnnotationArgument.EnumValue enumValue = (KmAnnotationArgument.EnumValue) kmAnnotationArgument;
                            newBuilder.setClassId(getClassNameIndex(stringTable, enumValue.getEnumClassName()));
                            newBuilder.setEnumValueId(stringTable.getStringIndex(enumValue.getEnumEntryName()));
                        } else if (kmAnnotationArgument instanceof KmAnnotationArgument.AnnotationValue) {
                            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.ANNOTATION);
                            newBuilder.setAnnotation(writeAnnotation(((KmAnnotationArgument.AnnotationValue) kmAnnotationArgument).getAnnotation(), stringTable).build());
                        } else {
                            if (!(kmAnnotationArgument instanceof KmAnnotationArgument.ArrayValue)) {
                                jw0.m6365();
                                return null;
                            }
                            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.ARRAY);
                            Iterator<KmAnnotationArgument> it = ((KmAnnotationArgument.ArrayValue) kmAnnotationArgument).getElements().iterator();
                            while (it.hasNext()) {
                                newBuilder.addArrayElement(writeAnnotationArgument(it.next(), stringTable));
                            }
                        }
                        m11008getValuesVKNKU = m11007getValuepVg5ArA & j;
                        newBuilder.setIntValue(m11008getValuesVKNKU);
                        newBuilder.setFlags(Flags.IS_UNSIGNED.toFlags(Boolean.TRUE));
                    }
                    newBuilder.getClass();
                    return newBuilder;
                }
                newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.LONG);
                j2 = ((KmAnnotationArgument.LongValue) kmAnnotationArgument).getValue().longValue();
                newBuilder.setIntValue(j2);
                newBuilder.getClass();
                return newBuilder;
            }
            newBuilder.setType(ProtoBuf.Annotation.Argument.Value.Type.INT);
            intValue = ((KmAnnotationArgument.IntValue) kmAnnotationArgument).getValue().intValue();
        }
        j2 = intValue;
        newBuilder.setIntValue(j2);
        newBuilder.getClass();
        return newBuilder;
    }
}
