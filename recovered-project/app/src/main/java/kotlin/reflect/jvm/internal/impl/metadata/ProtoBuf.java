package kotlin.reflect.jvm.internal.impl.metadata;

import acr.browser.lightning.view.Barcode;
import com.dropbox.core.util.IOUtil;
import i.m31;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ProtocolStringList;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ProtoBuf {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Annotation extends GeneratedMessageLite implements AnnotationOrBuilder {
        public static Parser<Annotation> PARSER = new AbstractParser<Annotation>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public Annotation parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Annotation(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Annotation defaultInstance;
        private List<Argument> argument_;
        private int bitField0_;
        private int id_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {
            public static Parser<Argument> PARSER = new AbstractParser<Argument>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                public Argument parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new Argument(codedInputStream, extensionRegistryLite);
                }
            };
            private static final Argument defaultInstance;
            private int bitField0_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private int nameId_;
            private final ByteString unknownFields;
            private Value value_;

            /* compiled from: RBMods */
            /* loaded from: classes3.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {
                private int bitField0_;
                private int nameId_;
                private Value value_ = Value.getDefaultInstance();

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public static /* synthetic */ Builder access$3600() {
                    return create();
                }

                private static Builder create() {
                    return new Builder();
                }

                private void maybeForceBuilderInitialization() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                public Argument build() {
                    Argument buildPartial = buildPartial();
                    if (buildPartial.isInitialized()) {
                        return buildPartial;
                    }
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                }

                public Argument buildPartial() {
                    Argument argument = new Argument(this);
                    int i2 = this.bitField0_;
                    int i3 = (i2 & 1) != 1 ? 0 : 1;
                    argument.nameId_ = this.nameId_;
                    if ((i2 & 2) == 2) {
                        i3 |= 2;
                    }
                    argument.value_ = this.value_;
                    argument.bitField0_ = i3;
                    return argument;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                /* renamed from: clone, reason: merged with bridge method [inline-methods] */
                public Builder mo11011clone() {
                    return create().mergeFrom(buildPartial());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public Argument getDefaultInstanceForType() {
                    return Argument.getDefaultInstance();
                }

                public Value getValue() {
                    return this.value_;
                }

                public boolean hasNameId() {
                    return (this.bitField0_ & 1) == 1;
                }

                public boolean hasValue() {
                    return (this.bitField0_ & 2) == 2;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    return hasNameId() && hasValue() && getValue().isInitialized();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                public Builder mergeFrom(Argument argument) {
                    if (argument != Argument.getDefaultInstance()) {
                        if (argument.hasNameId()) {
                            setNameId(argument.getNameId());
                        }
                        if (argument.hasValue()) {
                            mergeValue(argument.getValue());
                        }
                        setUnknownFields(getUnknownFields().concat(argument.unknownFields));
                    }
                    return this;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    Argument argument;
                    try {
                        try {
                            Argument parsePartialFrom = Argument.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (parsePartialFrom != null) {
                                mergeFrom(parsePartialFrom);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e) {
                            argument = (Argument) e.getUnfinishedMessage();
                            try {
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                if (argument != null) {
                                    mergeFrom(argument);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        argument = null;
                        if (argument != null) {
                        }
                        throw th;
                    }
                }

                public Builder mergeValue(Value value) {
                    if ((this.bitField0_ & 2) == 2 && this.value_ != Value.getDefaultInstance()) {
                        value = Value.newBuilder(this.value_).mergeFrom(value).buildPartial();
                    }
                    this.value_ = value;
                    this.bitField0_ |= 2;
                    return this;
                }

                public Builder setNameId(int i2) {
                    this.bitField0_ |= 1;
                    this.nameId_ = i2;
                    return this;
                }

                public Builder setValue(Value value) {
                    value.getClass();
                    this.value_ = value;
                    this.bitField0_ |= 2;
                    return this;
                }
            }

            /* compiled from: RBMods */
            /* loaded from: classes3.dex */
            public static final class Value extends GeneratedMessageLite implements ValueOrBuilder {
                public static Parser<Value> PARSER = new AbstractParser<Value>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.1
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                    public Value parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                        return new Value(codedInputStream, extensionRegistryLite);
                    }
                };
                private static final Value defaultInstance;
                private Annotation annotation_;
                private int arrayDimensionCount_;
                private List<Value> arrayElement_;
                private int bitField0_;
                private int classId_;
                private double doubleValue_;
                private int enumValueId_;
                private int flags_;
                private float floatValue_;
                private long intValue_;
                private byte memoizedIsInitialized;
                private int memoizedSerializedSize;
                private int stringValue_;
                private Type type_;
                private final ByteString unknownFields;

                /* compiled from: RBMods */
                /* loaded from: classes3.dex */
                public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ValueOrBuilder {
                    private int arrayDimensionCount_;
                    private int bitField0_;
                    private int classId_;
                    private double doubleValue_;
                    private int enumValueId_;
                    private int flags_;
                    private float floatValue_;
                    private long intValue_;
                    private int stringValue_;
                    private Type type_ = Type.BYTE;
                    private Annotation annotation_ = Annotation.getDefaultInstance();
                    private List<Value> arrayElement_ = Collections.EMPTY_LIST;

                    private Builder() {
                        maybeForceBuilderInitialization();
                    }

                    public static /* synthetic */ Builder access$2100() {
                        return create();
                    }

                    private static Builder create() {
                        return new Builder();
                    }

                    private void ensureArrayElementIsMutable() {
                        if ((this.bitField0_ & Barcode.QR_CODE) != 256) {
                            this.arrayElement_ = new ArrayList(this.arrayElement_);
                            this.bitField0_ |= Barcode.QR_CODE;
                        }
                    }

                    private void maybeForceBuilderInitialization() {
                    }

                    public Builder addArrayElement(Builder builder) {
                        ensureArrayElementIsMutable();
                        this.arrayElement_.add(builder.build());
                        return this;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                    public Value build() {
                        Value buildPartial = buildPartial();
                        if (buildPartial.isInitialized()) {
                            return buildPartial;
                        }
                        throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                    }

                    public Value buildPartial() {
                        Value value = new Value(this);
                        int i2 = this.bitField0_;
                        int i3 = (i2 & 1) != 1 ? 0 : 1;
                        value.type_ = this.type_;
                        if ((i2 & 2) == 2) {
                            i3 |= 2;
                        }
                        value.intValue_ = this.intValue_;
                        if ((i2 & 4) == 4) {
                            i3 |= 4;
                        }
                        value.floatValue_ = this.floatValue_;
                        if ((i2 & 8) == 8) {
                            i3 |= 8;
                        }
                        value.doubleValue_ = this.doubleValue_;
                        if ((i2 & 16) == 16) {
                            i3 |= 16;
                        }
                        value.stringValue_ = this.stringValue_;
                        if ((i2 & 32) == 32) {
                            i3 |= 32;
                        }
                        value.classId_ = this.classId_;
                        if ((i2 & 64) == 64) {
                            i3 |= 64;
                        }
                        value.enumValueId_ = this.enumValueId_;
                        if ((i2 & 128) == 128) {
                            i3 |= 128;
                        }
                        value.annotation_ = this.annotation_;
                        if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                            this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                            this.bitField0_ &= -257;
                        }
                        value.arrayElement_ = this.arrayElement_;
                        if ((i2 & 512) == 512) {
                            i3 |= Barcode.QR_CODE;
                        }
                        value.arrayDimensionCount_ = this.arrayDimensionCount_;
                        if ((i2 & Barcode.UPC_E) == 1024) {
                            i3 |= 512;
                        }
                        value.flags_ = this.flags_;
                        value.bitField0_ = i3;
                        return value;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                    /* renamed from: clone */
                    public Builder mo11011clone() {
                        return create().mergeFrom(buildPartial());
                    }

                    public Annotation getAnnotation() {
                        return this.annotation_;
                    }

                    public Value getArrayElement(int i2) {
                        return this.arrayElement_.get(i2);
                    }

                    public int getArrayElementCount() {
                        return this.arrayElement_.size();
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                    public Value getDefaultInstanceForType() {
                        return Value.getDefaultInstance();
                    }

                    public boolean hasAnnotation() {
                        return (this.bitField0_ & 128) == 128;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                    public final boolean isInitialized() {
                        if (hasAnnotation() && !getAnnotation().isInitialized()) {
                            return false;
                        }
                        for (int i2 = 0; i2 < getArrayElementCount(); i2++) {
                            if (!getArrayElement(i2).isInitialized()) {
                                return false;
                            }
                        }
                        return true;
                    }

                    public Builder mergeAnnotation(Annotation annotation) {
                        if ((this.bitField0_ & 128) == 128 && this.annotation_ != Annotation.getDefaultInstance()) {
                            annotation = Annotation.newBuilder(this.annotation_).mergeFrom(annotation).buildPartial();
                        }
                        this.annotation_ = annotation;
                        this.bitField0_ |= 128;
                        return this;
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                    public Builder mergeFrom(Value value) {
                        if (value != Value.getDefaultInstance()) {
                            if (value.hasType()) {
                                setType(value.getType());
                            }
                            if (value.hasIntValue()) {
                                setIntValue(value.getIntValue());
                            }
                            if (value.hasFloatValue()) {
                                setFloatValue(value.getFloatValue());
                            }
                            if (value.hasDoubleValue()) {
                                setDoubleValue(value.getDoubleValue());
                            }
                            if (value.hasStringValue()) {
                                setStringValue(value.getStringValue());
                            }
                            if (value.hasClassId()) {
                                setClassId(value.getClassId());
                            }
                            if (value.hasEnumValueId()) {
                                setEnumValueId(value.getEnumValueId());
                            }
                            if (value.hasAnnotation()) {
                                mergeAnnotation(value.getAnnotation());
                            }
                            if (!value.arrayElement_.isEmpty()) {
                                if (this.arrayElement_.isEmpty()) {
                                    this.arrayElement_ = value.arrayElement_;
                                    this.bitField0_ &= -257;
                                } else {
                                    ensureArrayElementIsMutable();
                                    this.arrayElement_.addAll(value.arrayElement_);
                                }
                            }
                            if (value.hasArrayDimensionCount()) {
                                setArrayDimensionCount(value.getArrayDimensionCount());
                            }
                            if (value.hasFlags()) {
                                setFlags(value.getFlags());
                            }
                            setUnknownFields(getUnknownFields().concat(value.unknownFields));
                        }
                        return this;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                        Value value;
                        try {
                            try {
                                Value parsePartialFrom = Value.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                                if (parsePartialFrom != null) {
                                    mergeFrom(parsePartialFrom);
                                }
                                return this;
                            } catch (InvalidProtocolBufferException e) {
                                value = (Value) e.getUnfinishedMessage();
                                try {
                                    throw e;
                                } catch (Throwable th) {
                                    th = th;
                                    if (value != null) {
                                        mergeFrom(value);
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            value = null;
                            if (value != null) {
                            }
                            throw th;
                        }
                    }

                    public Builder setAnnotation(Annotation annotation) {
                        annotation.getClass();
                        this.annotation_ = annotation;
                        this.bitField0_ |= 128;
                        return this;
                    }

                    public Builder setArrayDimensionCount(int i2) {
                        this.bitField0_ |= 512;
                        this.arrayDimensionCount_ = i2;
                        return this;
                    }

                    public Builder setClassId(int i2) {
                        this.bitField0_ |= 32;
                        this.classId_ = i2;
                        return this;
                    }

                    public Builder setDoubleValue(double d) {
                        this.bitField0_ |= 8;
                        this.doubleValue_ = d;
                        return this;
                    }

                    public Builder setEnumValueId(int i2) {
                        this.bitField0_ |= 64;
                        this.enumValueId_ = i2;
                        return this;
                    }

                    public Builder setFlags(int i2) {
                        this.bitField0_ |= Barcode.UPC_E;
                        this.flags_ = i2;
                        return this;
                    }

                    public Builder setFloatValue(float f) {
                        this.bitField0_ |= 4;
                        this.floatValue_ = f;
                        return this;
                    }

                    public Builder setIntValue(long j) {
                        this.bitField0_ |= 2;
                        this.intValue_ = j;
                        return this;
                    }

                    public Builder setStringValue(int i2) {
                        this.bitField0_ |= 16;
                        this.stringValue_ = i2;
                        return this;
                    }

                    public Builder setType(Type type) {
                        type.getClass();
                        this.bitField0_ |= 1;
                        this.type_ = type;
                        return this;
                    }
                }

                /* compiled from: RBMods */
                /* loaded from: classes3.dex */
                public enum Type implements Internal.EnumLite {
                    BYTE(0, 0),
                    CHAR(1, 1),
                    SHORT(2, 2),
                    INT(3, 3),
                    LONG(4, 4),
                    FLOAT(5, 5),
                    DOUBLE(6, 6),
                    BOOLEAN(7, 7),
                    STRING(8, 8),
                    CLASS(9, 9),
                    ENUM(10, 10),
                    ANNOTATION(11, 11),
                    ARRAY(12, 12);

                    private static Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.Type.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                        public Type findValueByNumber(int i2) {
                            return Type.valueOf(i2);
                        }
                    };
                    private final int value;

                    Type(int i2, int i3) {
                        this.value = i3;
                    }

                    public static Type valueOf(int i2) {
                        switch (i2) {
                            case 0:
                                return BYTE;
                            case 1:
                                return CHAR;
                            case 2:
                                return SHORT;
                            case 3:
                                return INT;
                            case 4:
                                return LONG;
                            case 5:
                                return FLOAT;
                            case 6:
                                return DOUBLE;
                            case 7:
                                return BOOLEAN;
                            case 8:
                                return STRING;
                            case 9:
                                return CLASS;
                            case 10:
                                return ENUM;
                            case 11:
                                return ANNOTATION;
                            case 12:
                                return ARRAY;
                            default:
                                return null;
                        }
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                    public final int getNumber() {
                        return this.value;
                    }
                }

                static {
                    Value value = new Value(true);
                    defaultInstance = value;
                    value.initFields();
                }

                /* JADX WARN: Failed to find 'out' block for switch in B:7:0x001e. Please report as an issue. */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v0 */
                /* JADX WARN: Type inference failed for: r5v1 */
                /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
                private Value(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    this.memoizedIsInitialized = (byte) -1;
                    this.memoizedSerializedSize = -1;
                    initFields();
                    ByteString.Output newOutput = ByteString.newOutput();
                    CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
                    boolean z = false;
                    char c = 0;
                    while (true) {
                        ?? r5 = 256;
                        try {
                            if (z) {
                                if (c == 256) {
                                    this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                                }
                                try {
                                    newInstance.flush();
                                } catch (IOException unused) {
                                    this.unknownFields = newOutput.toByteString();
                                    makeExtensionsImmutable();
                                    return;
                                }
                            } else {
                                try {
                                    try {
                                        try {
                                            int readTag = codedInputStream.readTag();
                                            switch (readTag) {
                                                case 0:
                                                    z = true;
                                                case 8:
                                                    int readEnum = codedInputStream.readEnum();
                                                    Type valueOf = Type.valueOf(readEnum);
                                                    if (valueOf == null) {
                                                        newInstance.writeRawVarint32(readTag);
                                                        newInstance.writeRawVarint32(readEnum);
                                                    } else {
                                                        this.bitField0_ |= 1;
                                                        this.type_ = valueOf;
                                                    }
                                                case 16:
                                                    this.bitField0_ |= 2;
                                                    this.intValue_ = codedInputStream.readSInt64();
                                                case 29:
                                                    this.bitField0_ |= 4;
                                                    this.floatValue_ = codedInputStream.readFloat();
                                                case 33:
                                                    this.bitField0_ |= 8;
                                                    this.doubleValue_ = codedInputStream.readDouble();
                                                case 40:
                                                    this.bitField0_ |= 16;
                                                    this.stringValue_ = codedInputStream.readInt32();
                                                case 48:
                                                    this.bitField0_ |= 32;
                                                    this.classId_ = codedInputStream.readInt32();
                                                case 56:
                                                    this.bitField0_ |= 64;
                                                    this.enumValueId_ = codedInputStream.readInt32();
                                                case 66:
                                                    Builder builder = (this.bitField0_ & 128) == 128 ? this.annotation_.toBuilder() : null;
                                                    Annotation annotation = (Annotation) codedInputStream.readMessage(Annotation.PARSER, extensionRegistryLite);
                                                    this.annotation_ = annotation;
                                                    if (builder != null) {
                                                        builder.mergeFrom(annotation);
                                                        this.annotation_ = builder.buildPartial();
                                                    }
                                                    this.bitField0_ |= 128;
                                                case 74:
                                                    if (c != 256) {
                                                        this.arrayElement_ = new ArrayList();
                                                        c = 256;
                                                    }
                                                    this.arrayElement_.add(codedInputStream.readMessage(PARSER, extensionRegistryLite));
                                                case 80:
                                                    this.bitField0_ |= 512;
                                                    this.flags_ = codedInputStream.readInt32();
                                                case 88:
                                                    this.bitField0_ |= Barcode.QR_CODE;
                                                    this.arrayDimensionCount_ = codedInputStream.readInt32();
                                                default:
                                                    r5 = parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag);
                                                    if (r5 == 0) {
                                                        z = true;
                                                    }
                                            }
                                        } catch (Throwable th) {
                                            if (c == r5) {
                                                this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                                            }
                                            try {
                                                newInstance.flush();
                                            } catch (IOException unused2) {
                                            }
                                            this.unknownFields = newOutput.toByteString();
                                            makeExtensionsImmutable();
                                            throw th;
                                        }
                                    } catch (IOException e) {
                                        throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                                    }
                                } catch (InvalidProtocolBufferException e2) {
                                    throw e2.setUnfinishedMessage(this);
                                }
                            }
                        } catch (Throwable th2) {
                            this.unknownFields = newOutput.toByteString();
                            throw th2;
                        }
                    }
                }

                private Value(GeneratedMessageLite.Builder builder) {
                    super(builder);
                    this.memoizedIsInitialized = (byte) -1;
                    this.memoizedSerializedSize = -1;
                    this.unknownFields = builder.getUnknownFields();
                }

                private Value(boolean z) {
                    this.memoizedIsInitialized = (byte) -1;
                    this.memoizedSerializedSize = -1;
                    this.unknownFields = ByteString.EMPTY;
                }

                public static Value getDefaultInstance() {
                    return defaultInstance;
                }

                private void initFields() {
                    this.type_ = Type.BYTE;
                    this.intValue_ = 0L;
                    this.floatValue_ = 0.0f;
                    this.doubleValue_ = 0.0d;
                    this.stringValue_ = 0;
                    this.classId_ = 0;
                    this.enumValueId_ = 0;
                    this.annotation_ = Annotation.getDefaultInstance();
                    this.arrayElement_ = Collections.EMPTY_LIST;
                    this.arrayDimensionCount_ = 0;
                    this.flags_ = 0;
                }

                public static Builder newBuilder() {
                    return Builder.access$2100();
                }

                public static Builder newBuilder(Value value) {
                    return newBuilder().mergeFrom(value);
                }

                public Annotation getAnnotation() {
                    return this.annotation_;
                }

                public int getArrayDimensionCount() {
                    return this.arrayDimensionCount_;
                }

                public Value getArrayElement(int i2) {
                    return this.arrayElement_.get(i2);
                }

                public int getArrayElementCount() {
                    return this.arrayElement_.size();
                }

                public List<Value> getArrayElementList() {
                    return this.arrayElement_;
                }

                public int getClassId() {
                    return this.classId_;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public Value getDefaultInstanceForType() {
                    return defaultInstance;
                }

                public double getDoubleValue() {
                    return this.doubleValue_;
                }

                public int getEnumValueId() {
                    return this.enumValueId_;
                }

                public int getFlags() {
                    return this.flags_;
                }

                public float getFloatValue() {
                    return this.floatValue_;
                }

                public long getIntValue() {
                    return this.intValue_;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public Parser<Value> getParserForType() {
                    return PARSER;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public int getSerializedSize() {
                    int i2 = this.memoizedSerializedSize;
                    if (i2 != -1) {
                        return i2;
                    }
                    int computeEnumSize = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeEnumSize(1, this.type_.getNumber()) : 0;
                    if ((this.bitField0_ & 2) == 2) {
                        computeEnumSize += CodedOutputStream.computeSInt64Size(2, this.intValue_);
                    }
                    if ((this.bitField0_ & 4) == 4) {
                        computeEnumSize += CodedOutputStream.computeFloatSize(3, this.floatValue_);
                    }
                    if ((this.bitField0_ & 8) == 8) {
                        computeEnumSize += CodedOutputStream.computeDoubleSize(4, this.doubleValue_);
                    }
                    if ((this.bitField0_ & 16) == 16) {
                        computeEnumSize += CodedOutputStream.computeInt32Size(5, this.stringValue_);
                    }
                    if ((this.bitField0_ & 32) == 32) {
                        computeEnumSize += CodedOutputStream.computeInt32Size(6, this.classId_);
                    }
                    if ((this.bitField0_ & 64) == 64) {
                        computeEnumSize += CodedOutputStream.computeInt32Size(7, this.enumValueId_);
                    }
                    if ((this.bitField0_ & 128) == 128) {
                        computeEnumSize += CodedOutputStream.computeMessageSize(8, this.annotation_);
                    }
                    for (int i3 = 0; i3 < this.arrayElement_.size(); i3++) {
                        computeEnumSize += CodedOutputStream.computeMessageSize(9, this.arrayElement_.get(i3));
                    }
                    if ((this.bitField0_ & 512) == 512) {
                        computeEnumSize += CodedOutputStream.computeInt32Size(10, this.flags_);
                    }
                    if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                        computeEnumSize += CodedOutputStream.computeInt32Size(11, this.arrayDimensionCount_);
                    }
                    int size = computeEnumSize + this.unknownFields.size();
                    this.memoizedSerializedSize = size;
                    return size;
                }

                public int getStringValue() {
                    return this.stringValue_;
                }

                public Type getType() {
                    return this.type_;
                }

                public boolean hasAnnotation() {
                    return (this.bitField0_ & 128) == 128;
                }

                public boolean hasArrayDimensionCount() {
                    return (this.bitField0_ & Barcode.QR_CODE) == 256;
                }

                public boolean hasClassId() {
                    return (this.bitField0_ & 32) == 32;
                }

                public boolean hasDoubleValue() {
                    return (this.bitField0_ & 8) == 8;
                }

                public boolean hasEnumValueId() {
                    return (this.bitField0_ & 64) == 64;
                }

                public boolean hasFlags() {
                    return (this.bitField0_ & 512) == 512;
                }

                public boolean hasFloatValue() {
                    return (this.bitField0_ & 4) == 4;
                }

                public boolean hasIntValue() {
                    return (this.bitField0_ & 2) == 2;
                }

                public boolean hasStringValue() {
                    return (this.bitField0_ & 16) == 16;
                }

                public boolean hasType() {
                    return (this.bitField0_ & 1) == 1;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    byte b = this.memoizedIsInitialized;
                    if (b == 1) {
                        return true;
                    }
                    if (b != 0) {
                        if (!hasAnnotation() || getAnnotation().isInitialized()) {
                            for (int i2 = 0; i2 < getArrayElementCount(); i2++) {
                                if (getArrayElement(i2).isInitialized()) {
                                }
                            }
                            this.memoizedIsInitialized = (byte) 1;
                            return true;
                        }
                        this.memoizedIsInitialized = (byte) 0;
                    }
                    return false;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public Builder newBuilderForType() {
                    return newBuilder();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public Builder toBuilder() {
                    return newBuilder(this);
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
                public void writeTo(CodedOutputStream codedOutputStream) {
                    getSerializedSize();
                    if ((this.bitField0_ & 1) == 1) {
                        codedOutputStream.writeEnum(1, this.type_.getNumber());
                    }
                    if ((this.bitField0_ & 2) == 2) {
                        codedOutputStream.writeSInt64(2, this.intValue_);
                    }
                    if ((this.bitField0_ & 4) == 4) {
                        codedOutputStream.writeFloat(3, this.floatValue_);
                    }
                    if ((this.bitField0_ & 8) == 8) {
                        codedOutputStream.writeDouble(4, this.doubleValue_);
                    }
                    if ((this.bitField0_ & 16) == 16) {
                        codedOutputStream.writeInt32(5, this.stringValue_);
                    }
                    if ((this.bitField0_ & 32) == 32) {
                        codedOutputStream.writeInt32(6, this.classId_);
                    }
                    if ((this.bitField0_ & 64) == 64) {
                        codedOutputStream.writeInt32(7, this.enumValueId_);
                    }
                    if ((this.bitField0_ & 128) == 128) {
                        codedOutputStream.writeMessage(8, this.annotation_);
                    }
                    for (int i2 = 0; i2 < this.arrayElement_.size(); i2++) {
                        codedOutputStream.writeMessage(9, this.arrayElement_.get(i2));
                    }
                    if ((this.bitField0_ & 512) == 512) {
                        codedOutputStream.writeInt32(10, this.flags_);
                    }
                    if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                        codedOutputStream.writeInt32(11, this.arrayDimensionCount_);
                    }
                    codedOutputStream.writeRawBytes(this.unknownFields);
                }
            }

            /* compiled from: RBMods */
            /* loaded from: classes3.dex */
            public interface ValueOrBuilder extends MessageLiteOrBuilder {
            }

            static {
                Argument argument = new Argument(true);
                defaultInstance = argument;
                argument.initFields();
            }

            private Argument(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                initFields();
                ByteString.Output newOutput = ByteString.newOutput();
                CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            try {
                                int readTag = codedInputStream.readTag();
                                if (readTag != 0) {
                                    if (readTag == 8) {
                                        this.bitField0_ |= 1;
                                        this.nameId_ = codedInputStream.readInt32();
                                    } else if (readTag == 18) {
                                        Value.Builder builder = (this.bitField0_ & 2) == 2 ? this.value_.toBuilder() : null;
                                        Value value = (Value) codedInputStream.readMessage(Value.PARSER, extensionRegistryLite);
                                        this.value_ = value;
                                        if (builder != null) {
                                            builder.mergeFrom(value);
                                            this.value_ = builder.buildPartial();
                                        }
                                        this.bitField0_ |= 2;
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                }
                                z = true;
                            } catch (Throwable th) {
                                try {
                                    newInstance.flush();
                                } catch (IOException unused) {
                                }
                                this.unknownFields = newOutput.toByteString();
                                makeExtensionsImmutable();
                                throw th;
                            }
                        } catch (InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th2) {
                        this.unknownFields = newOutput.toByteString();
                        throw th2;
                    }
                }
                try {
                    newInstance.flush();
                } catch (IOException unused2) {
                }
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }

            private Argument(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }

            private Argument(boolean z) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }

            public static Argument getDefaultInstance() {
                return defaultInstance;
            }

            private void initFields() {
                this.nameId_ = 0;
                this.value_ = Value.getDefaultInstance();
            }

            public static Builder newBuilder() {
                return Builder.access$3600();
            }

            public static Builder newBuilder(Argument argument) {
                return newBuilder().mergeFrom(argument);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Argument getDefaultInstanceForType() {
                return defaultInstance;
            }

            public int getNameId() {
                return this.nameId_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser<Argument> getParserForType() {
                return PARSER;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSerializedSize;
                if (i2 != -1) {
                    return i2;
                }
                int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.nameId_) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    computeInt32Size += CodedOutputStream.computeMessageSize(2, this.value_);
                }
                int size = computeInt32Size + this.unknownFields.size();
                this.memoizedSerializedSize = size;
                return size;
            }

            public Value getValue() {
                return this.value_;
            }

            public boolean hasNameId() {
                return (this.bitField0_ & 1) == 1;
            }

            public boolean hasValue() {
                return (this.bitField0_ & 2) == 2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b = this.memoizedIsInitialized;
                if (b == 1) {
                    return true;
                }
                if (b != 0) {
                    if (hasNameId() && hasValue() && getValue().isInitialized()) {
                        this.memoizedIsInitialized = (byte) 1;
                        return true;
                    }
                    this.memoizedIsInitialized = (byte) 0;
                }
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Builder toBuilder() {
                return newBuilder(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) {
                getSerializedSize();
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.writeInt32(1, this.nameId_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.writeMessage(2, this.value_);
                }
                codedOutputStream.writeRawBytes(this.unknownFields);
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Annotation, Builder> implements AnnotationOrBuilder {
            private List<Argument> argument_ = Collections.EMPTY_LIST;
            private int bitField0_;
            private int id_;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$4200() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureArgumentIsMutable() {
                if ((this.bitField0_ & 2) != 2) {
                    this.argument_ = new ArrayList(this.argument_);
                    this.bitField0_ |= 2;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            public Builder addArgument(Argument.Builder builder) {
                ensureArgumentIsMutable();
                this.argument_.add(builder.build());
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public Annotation build() {
                Annotation buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Annotation buildPartial() {
                Annotation annotation = new Annotation(this);
                int i2 = (this.bitField0_ & 1) != 1 ? 0 : 1;
                annotation.id_ = this.id_;
                if ((this.bitField0_ & 2) == 2) {
                    this.argument_ = Collections.unmodifiableList(this.argument_);
                    this.bitField0_ &= -3;
                }
                annotation.argument_ = this.argument_;
                annotation.bitField0_ = i2;
                return annotation;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Argument getArgument(int i2) {
                return this.argument_.get(i2);
            }

            public int getArgumentCount() {
                return this.argument_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Annotation getDefaultInstanceForType() {
                return Annotation.getDefaultInstance();
            }

            public boolean hasId() {
                return (this.bitField0_ & 1) == 1;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                if (!hasId()) {
                    return false;
                }
                for (int i2 = 0; i2 < getArgumentCount(); i2++) {
                    if (!getArgument(i2).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(Annotation annotation) {
                if (annotation != Annotation.getDefaultInstance()) {
                    if (annotation.hasId()) {
                        setId(annotation.getId());
                    }
                    if (!annotation.argument_.isEmpty()) {
                        if (this.argument_.isEmpty()) {
                            this.argument_ = annotation.argument_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureArgumentIsMutable();
                            this.argument_.addAll(annotation.argument_);
                        }
                    }
                    setUnknownFields(getUnknownFields().concat(annotation.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Annotation annotation;
                try {
                    try {
                        Annotation parsePartialFrom = Annotation.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        annotation = (Annotation) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (annotation != null) {
                                mergeFrom(annotation);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    annotation = null;
                    if (annotation != null) {
                    }
                    throw th;
                }
            }

            public Builder setId(int i2) {
                this.bitField0_ |= 1;
                this.id_ = i2;
                return this;
            }
        }

        static {
            Annotation annotation = new Annotation(true);
            defaultInstance = annotation;
            annotation.initFields();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Annotation(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            char c = 0;
            while (!z) {
                try {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag == 8) {
                                    this.bitField0_ |= 1;
                                    this.id_ = codedInputStream.readInt32();
                                } else if (readTag == 18) {
                                    if (c != 2) {
                                        this.argument_ = new ArrayList();
                                        c = 2;
                                    }
                                    this.argument_.add(codedInputStream.readMessage(Argument.PARSER, extensionRegistryLite));
                                } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                }
                            }
                            z = true;
                        } catch (Throwable th) {
                            if (c == 2) {
                                this.argument_ = Collections.unmodifiableList(this.argument_);
                            }
                            try {
                                newInstance.flush();
                            } catch (IOException unused) {
                            }
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            throw th;
                        }
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (c == 2) {
                this.argument_ = Collections.unmodifiableList(this.argument_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private Annotation(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private Annotation(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Annotation getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.id_ = 0;
            this.argument_ = Collections.EMPTY_LIST;
        }

        public static Builder newBuilder() {
            return Builder.access$4200();
        }

        public static Builder newBuilder(Annotation annotation) {
            return newBuilder().mergeFrom(annotation);
        }

        public Argument getArgument(int i2) {
            return this.argument_.get(i2);
        }

        public int getArgumentCount() {
            return this.argument_.size();
        }

        public List<Argument> getArgumentList() {
            return this.argument_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public Annotation getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getId() {
            return this.id_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Annotation> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.id_) : 0;
            for (int i3 = 0; i3 < this.argument_.size(); i3++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(2, this.argument_.get(i3));
            }
            int size = computeInt32Size + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public boolean hasId() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                if (hasId()) {
                    for (int i2 = 0; i2 < getArgumentCount(); i2++) {
                        if (getArgument(i2).isInitialized()) {
                        }
                    }
                    this.memoizedIsInitialized = (byte) 1;
                    return true;
                }
                this.memoizedIsInitialized = (byte) 0;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.id_);
            }
            for (int i2 = 0; i2 < this.argument_.size(); i2++) {
                codedOutputStream.writeMessage(2, this.argument_.get(i2));
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface AnnotationOrBuilder extends MessageLiteOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Class extends GeneratedMessageLite.ExtendableMessage<Class> implements ClassOrBuilder {
        public static Parser<Class> PARSER = new AbstractParser<Class>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public Class parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Class(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Class defaultInstance;
        private List<Annotation> annotation_;
        private int bitField0_;
        private int companionObjectName_;
        private List<CompilerPluginData> compilerPluginData_;
        private List<Constructor> constructor_;
        private int contextReceiverTypeIdMemoizedSerializedSize;
        private List<Integer> contextReceiverTypeId_;
        private List<Type> contextReceiverType_;
        private List<EnumEntry> enumEntry_;
        private int flags_;
        private int fqName_;
        private List<Function> function_;
        private int inlineClassUnderlyingPropertyName_;
        private int inlineClassUnderlyingTypeId_;
        private Type inlineClassUnderlyingType_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int nestedClassNameMemoizedSerializedSize;
        private List<Integer> nestedClassName_;
        private List<Property> property_;
        private int sealedSubclassFqNameMemoizedSerializedSize;
        private List<Integer> sealedSubclassFqName_;
        private int supertypeIdMemoizedSerializedSize;
        private List<Integer> supertypeId_;
        private List<Type> supertype_;
        private List<TypeAlias> typeAlias_;
        private List<TypeParameter> typeParameter_;
        private TypeTable typeTable_;
        private final ByteString unknownFields;
        private VersionRequirementTable versionRequirementTable_;
        private List<Integer> versionRequirement_;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Class, Builder> implements ClassOrBuilder {
            private List<Annotation> annotation_;
            private int bitField0_;
            private int companionObjectName_;
            private List<CompilerPluginData> compilerPluginData_;
            private List<Constructor> constructor_;
            private List<Integer> contextReceiverTypeId_;
            private List<Type> contextReceiverType_;
            private List<EnumEntry> enumEntry_;
            private int flags_ = 6;
            private int fqName_;
            private List<Function> function_;
            private int inlineClassUnderlyingPropertyName_;
            private int inlineClassUnderlyingTypeId_;
            private Type inlineClassUnderlyingType_;
            private List<Integer> nestedClassName_;
            private List<Property> property_;
            private List<Integer> sealedSubclassFqName_;
            private List<Integer> supertypeId_;
            private List<Type> supertype_;
            private List<TypeAlias> typeAlias_;
            private List<TypeParameter> typeParameter_;
            private TypeTable typeTable_;
            private VersionRequirementTable versionRequirementTable_;
            private List<Integer> versionRequirement_;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.typeParameter_ = list;
                this.supertype_ = list;
                this.supertypeId_ = list;
                this.nestedClassName_ = list;
                this.contextReceiverType_ = list;
                this.contextReceiverTypeId_ = list;
                this.constructor_ = list;
                this.function_ = list;
                this.property_ = list;
                this.typeAlias_ = list;
                this.enumEntry_ = list;
                this.sealedSubclassFqName_ = list;
                this.inlineClassUnderlyingType_ = Type.getDefaultInstance();
                this.annotation_ = list;
                this.typeTable_ = TypeTable.getDefaultInstance();
                this.versionRequirement_ = list;
                this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
                this.compilerPluginData_ = list;
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$8900() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & 262144) != 262144) {
                    this.annotation_ = new ArrayList(this.annotation_);
                    this.bitField0_ |= 262144;
                }
            }

            private void ensureCompilerPluginDataIsMutable() {
                if ((this.bitField0_ & 4194304) != 4194304) {
                    this.compilerPluginData_ = new ArrayList(this.compilerPluginData_);
                    this.bitField0_ |= 4194304;
                }
            }

            private void ensureConstructorIsMutable() {
                if ((this.bitField0_ & 512) != 512) {
                    this.constructor_ = new ArrayList(this.constructor_);
                    this.bitField0_ |= 512;
                }
            }

            private void ensureContextReceiverTypeIdIsMutable() {
                if ((this.bitField0_ & Barcode.QR_CODE) != 256) {
                    this.contextReceiverTypeId_ = new ArrayList(this.contextReceiverTypeId_);
                    this.bitField0_ |= Barcode.QR_CODE;
                }
            }

            private void ensureContextReceiverTypeIsMutable() {
                if ((this.bitField0_ & 128) != 128) {
                    this.contextReceiverType_ = new ArrayList(this.contextReceiverType_);
                    this.bitField0_ |= 128;
                }
            }

            private void ensureEnumEntryIsMutable() {
                if ((this.bitField0_ & 8192) != 8192) {
                    this.enumEntry_ = new ArrayList(this.enumEntry_);
                    this.bitField0_ |= 8192;
                }
            }

            private void ensureFunctionIsMutable() {
                if ((this.bitField0_ & Barcode.UPC_E) != 1024) {
                    this.function_ = new ArrayList(this.function_);
                    this.bitField0_ |= Barcode.UPC_E;
                }
            }

            private void ensureNestedClassNameIsMutable() {
                if ((this.bitField0_ & 64) != 64) {
                    this.nestedClassName_ = new ArrayList(this.nestedClassName_);
                    this.bitField0_ |= 64;
                }
            }

            private void ensurePropertyIsMutable() {
                if ((this.bitField0_ & 2048) != 2048) {
                    this.property_ = new ArrayList(this.property_);
                    this.bitField0_ |= 2048;
                }
            }

            private void ensureSealedSubclassFqNameIsMutable() {
                if ((this.bitField0_ & IOUtil.DEFAULT_COPY_BUFFER_SIZE) != 16384) {
                    this.sealedSubclassFqName_ = new ArrayList(this.sealedSubclassFqName_);
                    this.bitField0_ |= IOUtil.DEFAULT_COPY_BUFFER_SIZE;
                }
            }

            private void ensureSupertypeIdIsMutable() {
                if ((this.bitField0_ & 32) != 32) {
                    this.supertypeId_ = new ArrayList(this.supertypeId_);
                    this.bitField0_ |= 32;
                }
            }

            private void ensureSupertypeIsMutable() {
                if ((this.bitField0_ & 16) != 16) {
                    this.supertype_ = new ArrayList(this.supertype_);
                    this.bitField0_ |= 16;
                }
            }

            private void ensureTypeAliasIsMutable() {
                if ((this.bitField0_ & 4096) != 4096) {
                    this.typeAlias_ = new ArrayList(this.typeAlias_);
                    this.bitField0_ |= 4096;
                }
            }

            private void ensureTypeParameterIsMutable() {
                if ((this.bitField0_ & 8) != 8) {
                    this.typeParameter_ = new ArrayList(this.typeParameter_);
                    this.bitField0_ |= 8;
                }
            }

            private void ensureVersionRequirementIsMutable() {
                if ((this.bitField0_ & 1048576) != 1048576) {
                    this.versionRequirement_ = new ArrayList(this.versionRequirement_);
                    this.bitField0_ |= 1048576;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            public Builder addAllAnnotation(Iterable<? extends Annotation> iterable) {
                ensureAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.annotation_);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public Class build() {
                Class buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Class buildPartial() {
                Class r0 = new Class(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                r0.flags_ = this.flags_;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                r0.fqName_ = this.fqName_;
                if ((i2 & 4) == 4) {
                    i3 |= 4;
                }
                r0.companionObjectName_ = this.companionObjectName_;
                if ((this.bitField0_ & 8) == 8) {
                    this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                    this.bitField0_ &= -9;
                }
                r0.typeParameter_ = this.typeParameter_;
                if ((this.bitField0_ & 16) == 16) {
                    this.supertype_ = Collections.unmodifiableList(this.supertype_);
                    this.bitField0_ &= -17;
                }
                r0.supertype_ = this.supertype_;
                if ((this.bitField0_ & 32) == 32) {
                    this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
                    this.bitField0_ &= -33;
                }
                r0.supertypeId_ = this.supertypeId_;
                if ((this.bitField0_ & 64) == 64) {
                    this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
                    this.bitField0_ &= -65;
                }
                r0.nestedClassName_ = this.nestedClassName_;
                if ((this.bitField0_ & 128) == 128) {
                    this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                    this.bitField0_ &= -129;
                }
                r0.contextReceiverType_ = this.contextReceiverType_;
                if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                    this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                    this.bitField0_ &= -257;
                }
                r0.contextReceiverTypeId_ = this.contextReceiverTypeId_;
                if ((this.bitField0_ & 512) == 512) {
                    this.constructor_ = Collections.unmodifiableList(this.constructor_);
                    this.bitField0_ &= -513;
                }
                r0.constructor_ = this.constructor_;
                if ((this.bitField0_ & Barcode.UPC_E) == 1024) {
                    this.function_ = Collections.unmodifiableList(this.function_);
                    this.bitField0_ &= -1025;
                }
                r0.function_ = this.function_;
                if ((this.bitField0_ & 2048) == 2048) {
                    this.property_ = Collections.unmodifiableList(this.property_);
                    this.bitField0_ &= -2049;
                }
                r0.property_ = this.property_;
                if ((this.bitField0_ & 4096) == 4096) {
                    this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                    this.bitField0_ &= -4097;
                }
                r0.typeAlias_ = this.typeAlias_;
                if ((this.bitField0_ & 8192) == 8192) {
                    this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
                    this.bitField0_ &= -8193;
                }
                r0.enumEntry_ = this.enumEntry_;
                if ((this.bitField0_ & IOUtil.DEFAULT_COPY_BUFFER_SIZE) == 16384) {
                    this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
                    this.bitField0_ &= -16385;
                }
                r0.sealedSubclassFqName_ = this.sealedSubclassFqName_;
                if ((i2 & 32768) == 32768) {
                    i3 |= 8;
                }
                r0.inlineClassUnderlyingPropertyName_ = this.inlineClassUnderlyingPropertyName_;
                if ((i2 & 65536) == 65536) {
                    i3 |= 16;
                }
                r0.inlineClassUnderlyingType_ = this.inlineClassUnderlyingType_;
                if ((i2 & 131072) == 131072) {
                    i3 |= 32;
                }
                r0.inlineClassUnderlyingTypeId_ = this.inlineClassUnderlyingTypeId_;
                if ((this.bitField0_ & 262144) == 262144) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    this.bitField0_ &= -262145;
                }
                r0.annotation_ = this.annotation_;
                if ((i2 & 524288) == 524288) {
                    i3 |= 64;
                }
                r0.typeTable_ = this.typeTable_;
                if ((this.bitField0_ & 1048576) == 1048576) {
                    this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                    this.bitField0_ &= -1048577;
                }
                r0.versionRequirement_ = this.versionRequirement_;
                if ((i2 & 2097152) == 2097152) {
                    i3 |= 128;
                }
                r0.versionRequirementTable_ = this.versionRequirementTable_;
                if ((this.bitField0_ & 4194304) == 4194304) {
                    this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                    this.bitField0_ &= -4194305;
                }
                r0.compilerPluginData_ = this.compilerPluginData_;
                r0.bitField0_ = i3;
                return r0;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Annotation getAnnotation(int i2) {
                return this.annotation_.get(i2);
            }

            public int getAnnotationCount() {
                return this.annotation_.size();
            }

            public CompilerPluginData getCompilerPluginData(int i2) {
                return this.compilerPluginData_.get(i2);
            }

            public int getCompilerPluginDataCount() {
                return this.compilerPluginData_.size();
            }

            public Constructor getConstructor(int i2) {
                return this.constructor_.get(i2);
            }

            public int getConstructorCount() {
                return this.constructor_.size();
            }

            public Type getContextReceiverType(int i2) {
                return this.contextReceiverType_.get(i2);
            }

            public int getContextReceiverTypeCount() {
                return this.contextReceiverType_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Class getDefaultInstanceForType() {
                return Class.getDefaultInstance();
            }

            public EnumEntry getEnumEntry(int i2) {
                return this.enumEntry_.get(i2);
            }

            public int getEnumEntryCount() {
                return this.enumEntry_.size();
            }

            public Function getFunction(int i2) {
                return this.function_.get(i2);
            }

            public int getFunctionCount() {
                return this.function_.size();
            }

            public Type getInlineClassUnderlyingType() {
                return this.inlineClassUnderlyingType_;
            }

            public Property getProperty(int i2) {
                return this.property_.get(i2);
            }

            public int getPropertyCount() {
                return this.property_.size();
            }

            public Type getSupertype(int i2) {
                return this.supertype_.get(i2);
            }

            public int getSupertypeCount() {
                return this.supertype_.size();
            }

            public TypeAlias getTypeAlias(int i2) {
                return this.typeAlias_.get(i2);
            }

            public int getTypeAliasCount() {
                return this.typeAlias_.size();
            }

            public TypeParameter getTypeParameter(int i2) {
                return this.typeParameter_.get(i2);
            }

            public int getTypeParameterCount() {
                return this.typeParameter_.size();
            }

            public TypeTable getTypeTable() {
                return this.typeTable_;
            }

            public boolean hasFqName() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasInlineClassUnderlyingType() {
                return (this.bitField0_ & 65536) == 65536;
            }

            public boolean hasTypeTable() {
                return (this.bitField0_ & 524288) == 524288;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                if (!hasFqName()) {
                    return false;
                }
                for (int i2 = 0; i2 < getTypeParameterCount(); i2++) {
                    if (!getTypeParameter(i2).isInitialized()) {
                        return false;
                    }
                }
                for (int i3 = 0; i3 < getSupertypeCount(); i3++) {
                    if (!getSupertype(i3).isInitialized()) {
                        return false;
                    }
                }
                for (int i4 = 0; i4 < getContextReceiverTypeCount(); i4++) {
                    if (!getContextReceiverType(i4).isInitialized()) {
                        return false;
                    }
                }
                for (int i5 = 0; i5 < getConstructorCount(); i5++) {
                    if (!getConstructor(i5).isInitialized()) {
                        return false;
                    }
                }
                for (int i6 = 0; i6 < getFunctionCount(); i6++) {
                    if (!getFunction(i6).isInitialized()) {
                        return false;
                    }
                }
                for (int i7 = 0; i7 < getPropertyCount(); i7++) {
                    if (!getProperty(i7).isInitialized()) {
                        return false;
                    }
                }
                for (int i8 = 0; i8 < getTypeAliasCount(); i8++) {
                    if (!getTypeAlias(i8).isInitialized()) {
                        return false;
                    }
                }
                for (int i9 = 0; i9 < getEnumEntryCount(); i9++) {
                    if (!getEnumEntry(i9).isInitialized()) {
                        return false;
                    }
                }
                if (hasInlineClassUnderlyingType() && !getInlineClassUnderlyingType().isInitialized()) {
                    return false;
                }
                for (int i10 = 0; i10 < getAnnotationCount(); i10++) {
                    if (!getAnnotation(i10).isInitialized()) {
                        return false;
                    }
                }
                if (hasTypeTable() && !getTypeTable().isInitialized()) {
                    return false;
                }
                for (int i11 = 0; i11 < getCompilerPluginDataCount(); i11++) {
                    if (!getCompilerPluginData(i11).isInitialized()) {
                        return false;
                    }
                }
                return extensionsAreInitialized();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(Class r3) {
                if (r3 != Class.getDefaultInstance()) {
                    if (r3.hasFlags()) {
                        setFlags(r3.getFlags());
                    }
                    if (r3.hasFqName()) {
                        setFqName(r3.getFqName());
                    }
                    if (r3.hasCompanionObjectName()) {
                        setCompanionObjectName(r3.getCompanionObjectName());
                    }
                    if (!r3.typeParameter_.isEmpty()) {
                        if (this.typeParameter_.isEmpty()) {
                            this.typeParameter_ = r3.typeParameter_;
                            this.bitField0_ &= -9;
                        } else {
                            ensureTypeParameterIsMutable();
                            this.typeParameter_.addAll(r3.typeParameter_);
                        }
                    }
                    if (!r3.supertype_.isEmpty()) {
                        if (this.supertype_.isEmpty()) {
                            this.supertype_ = r3.supertype_;
                            this.bitField0_ &= -17;
                        } else {
                            ensureSupertypeIsMutable();
                            this.supertype_.addAll(r3.supertype_);
                        }
                    }
                    if (!r3.supertypeId_.isEmpty()) {
                        if (this.supertypeId_.isEmpty()) {
                            this.supertypeId_ = r3.supertypeId_;
                            this.bitField0_ &= -33;
                        } else {
                            ensureSupertypeIdIsMutable();
                            this.supertypeId_.addAll(r3.supertypeId_);
                        }
                    }
                    if (!r3.nestedClassName_.isEmpty()) {
                        if (this.nestedClassName_.isEmpty()) {
                            this.nestedClassName_ = r3.nestedClassName_;
                            this.bitField0_ &= -65;
                        } else {
                            ensureNestedClassNameIsMutable();
                            this.nestedClassName_.addAll(r3.nestedClassName_);
                        }
                    }
                    if (!r3.contextReceiverType_.isEmpty()) {
                        if (this.contextReceiverType_.isEmpty()) {
                            this.contextReceiverType_ = r3.contextReceiverType_;
                            this.bitField0_ &= -129;
                        } else {
                            ensureContextReceiverTypeIsMutable();
                            this.contextReceiverType_.addAll(r3.contextReceiverType_);
                        }
                    }
                    if (!r3.contextReceiverTypeId_.isEmpty()) {
                        if (this.contextReceiverTypeId_.isEmpty()) {
                            this.contextReceiverTypeId_ = r3.contextReceiverTypeId_;
                            this.bitField0_ &= -257;
                        } else {
                            ensureContextReceiverTypeIdIsMutable();
                            this.contextReceiverTypeId_.addAll(r3.contextReceiverTypeId_);
                        }
                    }
                    if (!r3.constructor_.isEmpty()) {
                        if (this.constructor_.isEmpty()) {
                            this.constructor_ = r3.constructor_;
                            this.bitField0_ &= -513;
                        } else {
                            ensureConstructorIsMutable();
                            this.constructor_.addAll(r3.constructor_);
                        }
                    }
                    if (!r3.function_.isEmpty()) {
                        if (this.function_.isEmpty()) {
                            this.function_ = r3.function_;
                            this.bitField0_ &= -1025;
                        } else {
                            ensureFunctionIsMutable();
                            this.function_.addAll(r3.function_);
                        }
                    }
                    if (!r3.property_.isEmpty()) {
                        if (this.property_.isEmpty()) {
                            this.property_ = r3.property_;
                            this.bitField0_ &= -2049;
                        } else {
                            ensurePropertyIsMutable();
                            this.property_.addAll(r3.property_);
                        }
                    }
                    if (!r3.typeAlias_.isEmpty()) {
                        if (this.typeAlias_.isEmpty()) {
                            this.typeAlias_ = r3.typeAlias_;
                            this.bitField0_ &= -4097;
                        } else {
                            ensureTypeAliasIsMutable();
                            this.typeAlias_.addAll(r3.typeAlias_);
                        }
                    }
                    if (!r3.enumEntry_.isEmpty()) {
                        if (this.enumEntry_.isEmpty()) {
                            this.enumEntry_ = r3.enumEntry_;
                            this.bitField0_ &= -8193;
                        } else {
                            ensureEnumEntryIsMutable();
                            this.enumEntry_.addAll(r3.enumEntry_);
                        }
                    }
                    if (!r3.sealedSubclassFqName_.isEmpty()) {
                        if (this.sealedSubclassFqName_.isEmpty()) {
                            this.sealedSubclassFqName_ = r3.sealedSubclassFqName_;
                            this.bitField0_ &= -16385;
                        } else {
                            ensureSealedSubclassFqNameIsMutable();
                            this.sealedSubclassFqName_.addAll(r3.sealedSubclassFqName_);
                        }
                    }
                    if (r3.hasInlineClassUnderlyingPropertyName()) {
                        setInlineClassUnderlyingPropertyName(r3.getInlineClassUnderlyingPropertyName());
                    }
                    if (r3.hasInlineClassUnderlyingType()) {
                        mergeInlineClassUnderlyingType(r3.getInlineClassUnderlyingType());
                    }
                    if (r3.hasInlineClassUnderlyingTypeId()) {
                        setInlineClassUnderlyingTypeId(r3.getInlineClassUnderlyingTypeId());
                    }
                    if (!r3.annotation_.isEmpty()) {
                        if (this.annotation_.isEmpty()) {
                            this.annotation_ = r3.annotation_;
                            this.bitField0_ &= -262145;
                        } else {
                            ensureAnnotationIsMutable();
                            this.annotation_.addAll(r3.annotation_);
                        }
                    }
                    if (r3.hasTypeTable()) {
                        mergeTypeTable(r3.getTypeTable());
                    }
                    if (!r3.versionRequirement_.isEmpty()) {
                        if (this.versionRequirement_.isEmpty()) {
                            this.versionRequirement_ = r3.versionRequirement_;
                            this.bitField0_ &= -1048577;
                        } else {
                            ensureVersionRequirementIsMutable();
                            this.versionRequirement_.addAll(r3.versionRequirement_);
                        }
                    }
                    if (r3.hasVersionRequirementTable()) {
                        mergeVersionRequirementTable(r3.getVersionRequirementTable());
                    }
                    if (!r3.compilerPluginData_.isEmpty()) {
                        if (this.compilerPluginData_.isEmpty()) {
                            this.compilerPluginData_ = r3.compilerPluginData_;
                            this.bitField0_ &= -4194305;
                        } else {
                            ensureCompilerPluginDataIsMutable();
                            this.compilerPluginData_.addAll(r3.compilerPluginData_);
                        }
                    }
                    mergeExtensionFields(r3);
                    setUnknownFields(getUnknownFields().concat(r3.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Class r3;
                try {
                    try {
                        Class parsePartialFrom = Class.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        r3 = (Class) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (r3 != null) {
                                mergeFrom(r3);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r3 = null;
                    if (r3 != null) {
                    }
                    throw th;
                }
            }

            public Builder mergeInlineClassUnderlyingType(Type type) {
                if ((this.bitField0_ & 65536) == 65536 && this.inlineClassUnderlyingType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.inlineClassUnderlyingType_).mergeFrom(type).buildPartial();
                }
                this.inlineClassUnderlyingType_ = type;
                this.bitField0_ |= 65536;
                return this;
            }

            public Builder mergeTypeTable(TypeTable typeTable) {
                if ((this.bitField0_ & 524288) == 524288 && this.typeTable_ != TypeTable.getDefaultInstance()) {
                    typeTable = TypeTable.newBuilder(this.typeTable_).mergeFrom(typeTable).buildPartial();
                }
                this.typeTable_ = typeTable;
                this.bitField0_ |= 524288;
                return this;
            }

            public Builder mergeVersionRequirementTable(VersionRequirementTable versionRequirementTable) {
                if ((this.bitField0_ & 2097152) == 2097152 && this.versionRequirementTable_ != VersionRequirementTable.getDefaultInstance()) {
                    versionRequirementTable = VersionRequirementTable.newBuilder(this.versionRequirementTable_).mergeFrom(versionRequirementTable).buildPartial();
                }
                this.versionRequirementTable_ = versionRequirementTable;
                this.bitField0_ |= 2097152;
                return this;
            }

            public Builder setCompanionObjectName(int i2) {
                this.bitField0_ |= 4;
                this.companionObjectName_ = i2;
                return this;
            }

            public Builder setFlags(int i2) {
                this.bitField0_ |= 1;
                this.flags_ = i2;
                return this;
            }

            public Builder setFqName(int i2) {
                this.bitField0_ |= 2;
                this.fqName_ = i2;
                return this;
            }

            public Builder setInlineClassUnderlyingPropertyName(int i2) {
                this.bitField0_ |= 32768;
                this.inlineClassUnderlyingPropertyName_ = i2;
                return this;
            }

            public Builder setInlineClassUnderlyingTypeId(int i2) {
                this.bitField0_ |= 131072;
                this.inlineClassUnderlyingTypeId_ = i2;
                return this;
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public enum Kind implements Internal.EnumLite {
            CLASS(0, 0),
            INTERFACE(1, 1),
            ENUM_CLASS(2, 2),
            ENUM_ENTRY(3, 3),
            ANNOTATION_CLASS(4, 4),
            OBJECT(5, 5),
            COMPANION_OBJECT(6, 6);

            private static Internal.EnumLiteMap<Kind> internalValueMap = new Internal.EnumLiteMap<Kind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class.Kind.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                public Kind findValueByNumber(int i2) {
                    return Kind.valueOf(i2);
                }
            };
            private final int value;

            Kind(int i2, int i3) {
                this.value = i3;
            }

            public static Kind valueOf(int i2) {
                switch (i2) {
                    case 0:
                        return CLASS;
                    case 1:
                        return INTERFACE;
                    case 2:
                        return ENUM_CLASS;
                    case 3:
                        return ENUM_ENTRY;
                    case 4:
                        return ANNOTATION_CLASS;
                    case 5:
                        return OBJECT;
                    case 6:
                        return COMPANION_OBJECT;
                    default:
                        return null;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            Class r0 = new Class(true);
            defaultInstance = r0;
            r0.initFields();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0040. Please report as an issue. */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v56, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        /* JADX WARN: Type inference failed for: r4v6, types: [boolean] */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v12 */
        /* JADX WARN: Type inference failed for: r7v14 */
        /* JADX WARN: Type inference failed for: r7v16 */
        /* JADX WARN: Type inference failed for: r7v18 */
        /* JADX WARN: Type inference failed for: r7v20 */
        /* JADX WARN: Type inference failed for: r7v22 */
        /* JADX WARN: Type inference failed for: r7v24 */
        /* JADX WARN: Type inference failed for: r7v26 */
        /* JADX WARN: Type inference failed for: r7v28 */
        /* JADX WARN: Type inference failed for: r7v30 */
        /* JADX WARN: Type inference failed for: r7v33 */
        /* JADX WARN: Type inference failed for: r7v35 */
        /* JADX WARN: Type inference failed for: r7v37 */
        /* JADX WARN: Type inference failed for: r7v40 */
        /* JADX WARN: Type inference failed for: r7v44 */
        /* JADX WARN: Type inference failed for: r7v47 */
        /* JADX WARN: Type inference failed for: r7v49 */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v8 */
        private Class(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            char c;
            List list;
            int pushLimit;
            char c2;
            Parser parser;
            char c3;
            MessageLite messageLite;
            char c4;
            this.supertypeIdMemoizedSerializedSize = -1;
            this.nestedClassNameMemoizedSerializedSize = -1;
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.sealedSubclassFqNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            boolean z = true;
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z2 = false;
            char c5 = 0;
            while (true) {
                boolean z3 = z;
                ?? r4 = 64;
                r4 = 64;
                try {
                    if (z2) {
                        if (((c5 == true ? 1 : 0) & 32) == 32) {
                            this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
                        }
                        if (((c5 == true ? 1 : 0) & 8) == 8) {
                            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                        }
                        if (((c5 == true ? 1 : 0) & 16) == 16) {
                            this.supertype_ = Collections.unmodifiableList(this.supertype_);
                        }
                        if (((c5 == true ? 1 : 0) & 64) == 64) {
                            this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
                        }
                        if (((c5 == true ? 1 : 0) & 512) == 512) {
                            this.constructor_ = Collections.unmodifiableList(this.constructor_);
                        }
                        if (((c5 == true ? 1 : 0) & Barcode.UPC_E) == 1024) {
                            this.function_ = Collections.unmodifiableList(this.function_);
                        }
                        if (((c5 == true ? 1 : 0) & 2048) == 2048) {
                            this.property_ = Collections.unmodifiableList(this.property_);
                        }
                        if (((c5 == true ? 1 : 0) & 4096) == 4096) {
                            this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                        }
                        if (((c5 == true ? 1 : 0) & 8192) == 8192) {
                            this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
                        }
                        if (((c5 == true ? 1 : 0) & IOUtil.DEFAULT_COPY_BUFFER_SIZE) == 16384) {
                            this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
                        }
                        if (((c5 == true ? 1 : 0) & 128) == 128) {
                            this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                        }
                        if (((c5 == true ? 1 : 0) & Barcode.QR_CODE) == 256) {
                            this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                        }
                        if (((c5 == true ? 1 : 0) & 262144) == 262144) {
                            this.annotation_ = Collections.unmodifiableList(this.annotation_);
                        }
                        if (((c5 == true ? 1 : 0) & 1048576) == 1048576) {
                            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                        }
                        if (((c5 == true ? 1 : 0) & 4194304) == 4194304) {
                            this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                        }
                        try {
                            newInstance.flush();
                        } catch (IOException unused) {
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            return;
                        }
                    } else {
                        try {
                            int readTag = codedInputStream.readTag();
                            switch (readTag) {
                                case 0:
                                    z2 = z3;
                                    z = z3;
                                    c5 = c5;
                                case 8:
                                    this.bitField0_ |= 1;
                                    this.flags_ = codedInputStream.readInt32();
                                    z = z3;
                                    c5 = c5;
                                case 16:
                                    int i2 = (c5 == true ? 1 : 0) & 32;
                                    char c6 = c5;
                                    if (i2 != 32) {
                                        this.supertypeId_ = new ArrayList();
                                        c6 = (c5 == true ? 1 : 0) | ' ';
                                    }
                                    list = this.supertypeId_;
                                    c4 = c6;
                                    c5 = c4;
                                    messageLite = Integer.valueOf(codedInputStream.readInt32());
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 18:
                                    pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    int i3 = (c5 == true ? 1 : 0) & 32;
                                    c5 = c5;
                                    if (i3 != 32) {
                                        c5 = c5;
                                        if (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.supertypeId_ = new ArrayList();
                                            c5 = (c5 == true ? 1 : 0) | ' ';
                                        }
                                    }
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        this.supertypeId_.add(Integer.valueOf(codedInputStream.readInt32()));
                                    }
                                    codedInputStream.popLimit(pushLimit);
                                    z = z3;
                                    c5 = c5;
                                case 24:
                                    this.bitField0_ |= 2;
                                    this.fqName_ = codedInputStream.readInt32();
                                    z = z3;
                                    c5 = c5;
                                case 32:
                                    this.bitField0_ |= 4;
                                    this.companionObjectName_ = codedInputStream.readInt32();
                                    z = z3;
                                    c5 = c5;
                                case 42:
                                    int i4 = (c5 == true ? 1 : 0) & 8;
                                    char c7 = c5;
                                    if (i4 != 8) {
                                        this.typeParameter_ = new ArrayList();
                                        c7 = (c5 == true ? 1 : 0) | '\b';
                                    }
                                    list = this.typeParameter_;
                                    c3 = c7;
                                    parser = TypeParameter.PARSER;
                                    c5 = c3;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 50:
                                    int i5 = (c5 == true ? 1 : 0) & 16;
                                    char c8 = c5;
                                    if (i5 != 16) {
                                        this.supertype_ = new ArrayList();
                                        c8 = (c5 == true ? 1 : 0) | 16;
                                    }
                                    list = this.supertype_;
                                    c2 = c8;
                                    c3 = c2;
                                    parser = Type.PARSER;
                                    c5 = c3;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 56:
                                    int i6 = (c5 == true ? 1 : 0) & 64;
                                    char c9 = c5;
                                    if (i6 != 64) {
                                        this.nestedClassName_ = new ArrayList();
                                        c9 = (c5 == true ? 1 : 0) | '@';
                                    }
                                    list = this.nestedClassName_;
                                    c4 = c9;
                                    c5 = c4;
                                    messageLite = Integer.valueOf(codedInputStream.readInt32());
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 58:
                                    pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    int i7 = (c5 == true ? 1 : 0) & 64;
                                    c5 = c5;
                                    if (i7 != 64) {
                                        c5 = c5;
                                        if (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.nestedClassName_ = new ArrayList();
                                            c5 = (c5 == true ? 1 : 0) | '@';
                                        }
                                    }
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        this.nestedClassName_.add(Integer.valueOf(codedInputStream.readInt32()));
                                    }
                                    codedInputStream.popLimit(pushLimit);
                                    z = z3;
                                    c5 = c5;
                                case 66:
                                    int i8 = (c5 == true ? 1 : 0) & 512;
                                    char c10 = c5;
                                    if (i8 != 512) {
                                        this.constructor_ = new ArrayList();
                                        c10 = (c5 == true ? 1 : 0) | 512;
                                    }
                                    list = this.constructor_;
                                    c3 = c10;
                                    parser = Constructor.PARSER;
                                    c5 = c3;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 74:
                                    int i9 = (c5 == true ? 1 : 0) & Barcode.UPC_E;
                                    char c11 = c5;
                                    if (i9 != 1024) {
                                        this.function_ = new ArrayList();
                                        c11 = (c5 == true ? 1 : 0) | 1024;
                                    }
                                    list = this.function_;
                                    c3 = c11;
                                    parser = Function.PARSER;
                                    c5 = c3;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 82:
                                    int i10 = (c5 == true ? 1 : 0) & 2048;
                                    char c12 = c5;
                                    if (i10 != 2048) {
                                        this.property_ = new ArrayList();
                                        c12 = (c5 == true ? 1 : 0) | 2048;
                                    }
                                    list = this.property_;
                                    c3 = c12;
                                    parser = Property.PARSER;
                                    c5 = c3;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 90:
                                    int i11 = (c5 == true ? 1 : 0) & 4096;
                                    char c13 = c5;
                                    if (i11 != 4096) {
                                        this.typeAlias_ = new ArrayList();
                                        c13 = (c5 == true ? 1 : 0) | 4096;
                                    }
                                    list = this.typeAlias_;
                                    c3 = c13;
                                    parser = TypeAlias.PARSER;
                                    c5 = c3;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 106:
                                    int i12 = (c5 == true ? 1 : 0) & 8192;
                                    char c14 = c5;
                                    if (i12 != 8192) {
                                        this.enumEntry_ = new ArrayList();
                                        c14 = (c5 == true ? 1 : 0) | 8192;
                                    }
                                    list = this.enumEntry_;
                                    c3 = c14;
                                    parser = EnumEntry.PARSER;
                                    c5 = c3;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 128:
                                    int i13 = (c5 == true ? 1 : 0) & IOUtil.DEFAULT_COPY_BUFFER_SIZE;
                                    char c15 = c5;
                                    if (i13 != 16384) {
                                        this.sealedSubclassFqName_ = new ArrayList();
                                        c15 = (c5 == true ? 1 : 0) | 16384;
                                    }
                                    list = this.sealedSubclassFqName_;
                                    c4 = c15;
                                    c5 = c4;
                                    messageLite = Integer.valueOf(codedInputStream.readInt32());
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 130:
                                    pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    int i14 = (c5 == true ? 1 : 0) & IOUtil.DEFAULT_COPY_BUFFER_SIZE;
                                    c5 = c5;
                                    if (i14 != 16384) {
                                        c5 = c5;
                                        if (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.sealedSubclassFqName_ = new ArrayList();
                                            c5 = (c5 == true ? 1 : 0) | 16384;
                                        }
                                    }
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        this.sealedSubclassFqName_.add(Integer.valueOf(codedInputStream.readInt32()));
                                    }
                                    codedInputStream.popLimit(pushLimit);
                                    z = z3;
                                    c5 = c5;
                                case 136:
                                    this.bitField0_ |= 8;
                                    this.inlineClassUnderlyingPropertyName_ = codedInputStream.readInt32();
                                    z = z3;
                                    c5 = c5;
                                case 146:
                                    Type.Builder builder = (this.bitField0_ & 16) == 16 ? this.inlineClassUnderlyingType_.toBuilder() : null;
                                    Type type = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                    this.inlineClassUnderlyingType_ = type;
                                    if (builder != null) {
                                        builder.mergeFrom(type);
                                        this.inlineClassUnderlyingType_ = builder.buildPartial();
                                    }
                                    this.bitField0_ |= 16;
                                    z = z3;
                                    c5 = c5;
                                case 152:
                                    this.bitField0_ |= 32;
                                    this.inlineClassUnderlyingTypeId_ = codedInputStream.readInt32();
                                    z = z3;
                                    c5 = c5;
                                case 162:
                                    int i15 = (c5 == true ? 1 : 0) & 128;
                                    char c16 = c5;
                                    if (i15 != 128) {
                                        this.contextReceiverType_ = new ArrayList();
                                        c16 = (c5 == true ? 1 : 0) | 128;
                                    }
                                    list = this.contextReceiverType_;
                                    c2 = c16;
                                    c3 = c2;
                                    parser = Type.PARSER;
                                    c5 = c3;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 168:
                                    int i16 = (c5 == true ? 1 : 0) & Barcode.QR_CODE;
                                    char c17 = c5;
                                    if (i16 != 256) {
                                        this.contextReceiverTypeId_ = new ArrayList();
                                        c17 = (c5 == true ? 1 : 0) | 256;
                                    }
                                    list = this.contextReceiverTypeId_;
                                    c4 = c17;
                                    c5 = c4;
                                    messageLite = Integer.valueOf(codedInputStream.readInt32());
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 170:
                                    pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    int i17 = (c5 == true ? 1 : 0) & Barcode.QR_CODE;
                                    c5 = c5;
                                    if (i17 != 256) {
                                        c5 = c5;
                                        if (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.contextReceiverTypeId_ = new ArrayList();
                                            c5 = (c5 == true ? 1 : 0) | 256;
                                        }
                                    }
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        this.contextReceiverTypeId_.add(Integer.valueOf(codedInputStream.readInt32()));
                                    }
                                    codedInputStream.popLimit(pushLimit);
                                    z = z3;
                                    c5 = c5;
                                case 202:
                                    int i18 = (c5 == true ? 1 : 0) & 262144;
                                    char c18 = c5;
                                    if (i18 != 262144) {
                                        this.annotation_ = new ArrayList();
                                        c18 = (c5 == true ? 1 : 0) | 0;
                                    }
                                    list = this.annotation_;
                                    c3 = c18;
                                    parser = Annotation.PARSER;
                                    c5 = c3;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case 242:
                                    TypeTable.Builder builder2 = (this.bitField0_ & 64) == 64 ? this.typeTable_.toBuilder() : null;
                                    TypeTable typeTable = (TypeTable) codedInputStream.readMessage(TypeTable.PARSER, extensionRegistryLite);
                                    this.typeTable_ = typeTable;
                                    if (builder2 != null) {
                                        builder2.mergeFrom(typeTable);
                                        this.typeTable_ = builder2.buildPartial();
                                    }
                                    this.bitField0_ |= 64;
                                    z = z3;
                                    c5 = c5;
                                case 248:
                                    int i19 = (c5 == true ? 1 : 0) & 1048576;
                                    char c19 = c5;
                                    if (i19 != 1048576) {
                                        this.versionRequirement_ = new ArrayList();
                                        c19 = (c5 == true ? 1 : 0) | 0;
                                    }
                                    list = this.versionRequirement_;
                                    c4 = c19;
                                    c5 = c4;
                                    messageLite = Integer.valueOf(codedInputStream.readInt32());
                                    list.add(messageLite);
                                    z = z3;
                                    c5 = c5;
                                case m31.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                    pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    int i20 = (c5 == true ? 1 : 0) & 1048576;
                                    c5 = c5;
                                    if (i20 != 1048576) {
                                        c5 = c5;
                                        if (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.versionRequirement_ = new ArrayList();
                                            c5 = (c5 == true ? 1 : 0) | 0;
                                        }
                                    }
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        this.versionRequirement_.add(Integer.valueOf(codedInputStream.readInt32()));
                                    }
                                    codedInputStream.popLimit(pushLimit);
                                    z = z3;
                                    c5 = c5;
                                case 258:
                                    VersionRequirementTable.Builder builder3 = (this.bitField0_ & 128) == 128 ? this.versionRequirementTable_.toBuilder() : null;
                                    VersionRequirementTable versionRequirementTable = (VersionRequirementTable) codedInputStream.readMessage(VersionRequirementTable.PARSER, extensionRegistryLite);
                                    this.versionRequirementTable_ = versionRequirementTable;
                                    if (builder3 != null) {
                                        builder3.mergeFrom(versionRequirementTable);
                                        this.versionRequirementTable_ = builder3.buildPartial();
                                    }
                                    this.bitField0_ |= 128;
                                    z = z3;
                                    c5 = c5;
                                case 266:
                                    int i21 = (c5 == true ? 1 : 0) & 4194304;
                                    c5 = c5;
                                    if (i21 != 4194304) {
                                        this.compilerPluginData_ = new ArrayList();
                                        c5 = (c5 == true ? 1 : 0) | 0;
                                    }
                                    c = 0;
                                    try {
                                        try {
                                            this.compilerPluginData_.add(codedInputStream.readMessage(CompilerPluginData.PARSER, extensionRegistryLite));
                                            z = z3;
                                            c5 = c5;
                                        } catch (Throwable th) {
                                            th = th;
                                            if ((c5 & ' ') == 32) {
                                                this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
                                            }
                                            if ((c5 & '\b') == 8) {
                                                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                                            }
                                            if ((c5 & 16) == 16) {
                                                this.supertype_ = Collections.unmodifiableList(this.supertype_);
                                            }
                                            if ((c5 & '@') == r4) {
                                                this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
                                            }
                                            if ((c5 & 512) == 512) {
                                                this.constructor_ = Collections.unmodifiableList(this.constructor_);
                                            }
                                            if ((c5 & 1024) == 1024) {
                                                this.function_ = Collections.unmodifiableList(this.function_);
                                            }
                                            if ((c5 & 2048) == 2048) {
                                                this.property_ = Collections.unmodifiableList(this.property_);
                                            }
                                            if ((c5 & 4096) == 4096) {
                                                this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                                            }
                                            if ((c5 & 8192) == 8192) {
                                                this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
                                            }
                                            if ((c5 & 16384) == 16384) {
                                                this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
                                            }
                                            if ((c5 & 128) == 128) {
                                                this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                                            }
                                            if ((c5 & 256) == 256) {
                                                this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                                            }
                                            if ((c5 & 0) == 262144) {
                                                this.annotation_ = Collections.unmodifiableList(this.annotation_);
                                            }
                                            if ((c5 & 0) == 1048576) {
                                                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                                            }
                                            if ((c5 & c) == c) {
                                                this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                                            }
                                            try {
                                                newInstance.flush();
                                            } catch (IOException unused2) {
                                            }
                                            this.unknownFields = newOutput.toByteString();
                                            makeExtensionsImmutable();
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException e) {
                                        e = e;
                                        throw e.setUnfinishedMessage(this);
                                    } catch (IOException e2) {
                                        e = e2;
                                        throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                                    }
                                default:
                                    r4 = parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag);
                                    if (r4 == 0) {
                                        z2 = z3;
                                        z = z3;
                                        c5 = c5;
                                    } else {
                                        z = z3;
                                        c5 = c5;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e3) {
                            e = e3;
                        } catch (IOException e4) {
                            e = e4;
                        } catch (Throwable th2) {
                            th = th2;
                            c = 0;
                        }
                    }
                } catch (Throwable th3) {
                    this.unknownFields = newOutput.toByteString();
                    throw th3;
                }
            }
        }

        private Class(GeneratedMessageLite.ExtendableBuilder<Class, ?> extendableBuilder) {
            super(extendableBuilder);
            this.supertypeIdMemoizedSerializedSize = -1;
            this.nestedClassNameMemoizedSerializedSize = -1;
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.sealedSubclassFqNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private Class(boolean z) {
            this.supertypeIdMemoizedSerializedSize = -1;
            this.nestedClassNameMemoizedSerializedSize = -1;
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.sealedSubclassFqNameMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Class getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.flags_ = 6;
            this.fqName_ = 0;
            this.companionObjectName_ = 0;
            List list = Collections.EMPTY_LIST;
            this.typeParameter_ = list;
            this.supertype_ = list;
            this.supertypeId_ = list;
            this.nestedClassName_ = list;
            this.contextReceiverType_ = list;
            this.contextReceiverTypeId_ = list;
            this.constructor_ = list;
            this.function_ = list;
            this.property_ = list;
            this.typeAlias_ = list;
            this.enumEntry_ = list;
            this.sealedSubclassFqName_ = list;
            this.inlineClassUnderlyingPropertyName_ = 0;
            this.inlineClassUnderlyingType_ = Type.getDefaultInstance();
            this.inlineClassUnderlyingTypeId_ = 0;
            this.annotation_ = list;
            this.typeTable_ = TypeTable.getDefaultInstance();
            this.versionRequirement_ = list;
            this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
            this.compilerPluginData_ = list;
        }

        public static Builder newBuilder() {
            return Builder.access$8900();
        }

        public static Builder newBuilder(Class r1) {
            return newBuilder().mergeFrom(r1);
        }

        public static Class parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(inputStream, extensionRegistryLite);
        }

        public Annotation getAnnotation(int i2) {
            return this.annotation_.get(i2);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        public int getCompanionObjectName() {
            return this.companionObjectName_;
        }

        public CompilerPluginData getCompilerPluginData(int i2) {
            return this.compilerPluginData_.get(i2);
        }

        public int getCompilerPluginDataCount() {
            return this.compilerPluginData_.size();
        }

        public Constructor getConstructor(int i2) {
            return this.constructor_.get(i2);
        }

        public int getConstructorCount() {
            return this.constructor_.size();
        }

        public List<Constructor> getConstructorList() {
            return this.constructor_;
        }

        public Type getContextReceiverType(int i2) {
            return this.contextReceiverType_.get(i2);
        }

        public int getContextReceiverTypeCount() {
            return this.contextReceiverType_.size();
        }

        public List<Integer> getContextReceiverTypeIdList() {
            return this.contextReceiverTypeId_;
        }

        public List<Type> getContextReceiverTypeList() {
            return this.contextReceiverType_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public Class getDefaultInstanceForType() {
            return defaultInstance;
        }

        public EnumEntry getEnumEntry(int i2) {
            return this.enumEntry_.get(i2);
        }

        public int getEnumEntryCount() {
            return this.enumEntry_.size();
        }

        public List<EnumEntry> getEnumEntryList() {
            return this.enumEntry_;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getFqName() {
            return this.fqName_;
        }

        public Function getFunction(int i2) {
            return this.function_.get(i2);
        }

        public int getFunctionCount() {
            return this.function_.size();
        }

        public List<Function> getFunctionList() {
            return this.function_;
        }

        public int getInlineClassUnderlyingPropertyName() {
            return this.inlineClassUnderlyingPropertyName_;
        }

        public Type getInlineClassUnderlyingType() {
            return this.inlineClassUnderlyingType_;
        }

        public int getInlineClassUnderlyingTypeId() {
            return this.inlineClassUnderlyingTypeId_;
        }

        public List<Integer> getNestedClassNameList() {
            return this.nestedClassName_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Class> getParserForType() {
            return PARSER;
        }

        public Property getProperty(int i2) {
            return this.property_.get(i2);
        }

        public int getPropertyCount() {
            return this.property_.size();
        }

        public List<Property> getPropertyList() {
            return this.property_;
        }

        public List<Integer> getSealedSubclassFqNameList() {
            return this.sealedSubclassFqName_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.flags_) : 0;
            int i3 = 0;
            for (int i4 = 0; i4 < this.supertypeId_.size(); i4++) {
                i3 += CodedOutputStream.computeInt32SizeNoTag(this.supertypeId_.get(i4).intValue());
            }
            int i5 = computeInt32Size + i3;
            if (!getSupertypeIdList().isEmpty()) {
                i5 = i5 + 1 + CodedOutputStream.computeInt32SizeNoTag(i3);
            }
            this.supertypeIdMemoizedSerializedSize = i3;
            if ((this.bitField0_ & 2) == 2) {
                i5 += CodedOutputStream.computeInt32Size(3, this.fqName_);
            }
            if ((this.bitField0_ & 4) == 4) {
                i5 += CodedOutputStream.computeInt32Size(4, this.companionObjectName_);
            }
            for (int i6 = 0; i6 < this.typeParameter_.size(); i6++) {
                i5 += CodedOutputStream.computeMessageSize(5, this.typeParameter_.get(i6));
            }
            for (int i7 = 0; i7 < this.supertype_.size(); i7++) {
                i5 += CodedOutputStream.computeMessageSize(6, this.supertype_.get(i7));
            }
            int i8 = 0;
            for (int i9 = 0; i9 < this.nestedClassName_.size(); i9++) {
                i8 += CodedOutputStream.computeInt32SizeNoTag(this.nestedClassName_.get(i9).intValue());
            }
            int i10 = i5 + i8;
            if (!getNestedClassNameList().isEmpty()) {
                i10 = i10 + 1 + CodedOutputStream.computeInt32SizeNoTag(i8);
            }
            this.nestedClassNameMemoizedSerializedSize = i8;
            for (int i11 = 0; i11 < this.constructor_.size(); i11++) {
                i10 += CodedOutputStream.computeMessageSize(8, this.constructor_.get(i11));
            }
            for (int i12 = 0; i12 < this.function_.size(); i12++) {
                i10 += CodedOutputStream.computeMessageSize(9, this.function_.get(i12));
            }
            for (int i13 = 0; i13 < this.property_.size(); i13++) {
                i10 += CodedOutputStream.computeMessageSize(10, this.property_.get(i13));
            }
            for (int i14 = 0; i14 < this.typeAlias_.size(); i14++) {
                i10 += CodedOutputStream.computeMessageSize(11, this.typeAlias_.get(i14));
            }
            for (int i15 = 0; i15 < this.enumEntry_.size(); i15++) {
                i10 += CodedOutputStream.computeMessageSize(13, this.enumEntry_.get(i15));
            }
            int i16 = 0;
            for (int i17 = 0; i17 < this.sealedSubclassFqName_.size(); i17++) {
                i16 += CodedOutputStream.computeInt32SizeNoTag(this.sealedSubclassFqName_.get(i17).intValue());
            }
            int i18 = i10 + i16;
            if (!getSealedSubclassFqNameList().isEmpty()) {
                i18 = i18 + 2 + CodedOutputStream.computeInt32SizeNoTag(i16);
            }
            this.sealedSubclassFqNameMemoizedSerializedSize = i16;
            if ((this.bitField0_ & 8) == 8) {
                i18 += CodedOutputStream.computeInt32Size(17, this.inlineClassUnderlyingPropertyName_);
            }
            if ((this.bitField0_ & 16) == 16) {
                i18 += CodedOutputStream.computeMessageSize(18, this.inlineClassUnderlyingType_);
            }
            if ((this.bitField0_ & 32) == 32) {
                i18 += CodedOutputStream.computeInt32Size(19, this.inlineClassUnderlyingTypeId_);
            }
            for (int i19 = 0; i19 < this.contextReceiverType_.size(); i19++) {
                i18 += CodedOutputStream.computeMessageSize(20, this.contextReceiverType_.get(i19));
            }
            int i20 = 0;
            for (int i21 = 0; i21 < this.contextReceiverTypeId_.size(); i21++) {
                i20 += CodedOutputStream.computeInt32SizeNoTag(this.contextReceiverTypeId_.get(i21).intValue());
            }
            int i22 = i18 + i20;
            if (!getContextReceiverTypeIdList().isEmpty()) {
                i22 = i22 + 2 + CodedOutputStream.computeInt32SizeNoTag(i20);
            }
            this.contextReceiverTypeIdMemoizedSerializedSize = i20;
            for (int i23 = 0; i23 < this.annotation_.size(); i23++) {
                i22 += CodedOutputStream.computeMessageSize(25, this.annotation_.get(i23));
            }
            if ((this.bitField0_ & 64) == 64) {
                i22 += CodedOutputStream.computeMessageSize(30, this.typeTable_);
            }
            int i24 = 0;
            for (int i25 = 0; i25 < this.versionRequirement_.size(); i25++) {
                i24 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(i25).intValue());
            }
            int size = (getVersionRequirementList().size() << 1) + i22 + i24;
            if ((this.bitField0_ & 128) == 128) {
                size += CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
            }
            for (int i26 = 0; i26 < this.compilerPluginData_.size(); i26++) {
                size += CodedOutputStream.computeMessageSize(33, this.compilerPluginData_.get(i26));
            }
            int extensionsSerializedSize = extensionsSerializedSize() + size + this.unknownFields.size();
            this.memoizedSerializedSize = extensionsSerializedSize;
            return extensionsSerializedSize;
        }

        public Type getSupertype(int i2) {
            return this.supertype_.get(i2);
        }

        public int getSupertypeCount() {
            return this.supertype_.size();
        }

        public List<Integer> getSupertypeIdList() {
            return this.supertypeId_;
        }

        public List<Type> getSupertypeList() {
            return this.supertype_;
        }

        public TypeAlias getTypeAlias(int i2) {
            return this.typeAlias_.get(i2);
        }

        public int getTypeAliasCount() {
            return this.typeAlias_.size();
        }

        public List<TypeAlias> getTypeAliasList() {
            return this.typeAlias_;
        }

        public TypeParameter getTypeParameter(int i2) {
            return this.typeParameter_.get(i2);
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }

        public TypeTable getTypeTable() {
            return this.typeTable_;
        }

        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }

        public VersionRequirementTable getVersionRequirementTable() {
            return this.versionRequirementTable_;
        }

        public boolean hasCompanionObjectName() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasFqName() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasInlineClassUnderlyingPropertyName() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasInlineClassUnderlyingType() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasInlineClassUnderlyingTypeId() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasTypeTable() {
            return (this.bitField0_ & 64) == 64;
        }

        public boolean hasVersionRequirementTable() {
            return (this.bitField0_ & 128) == 128;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                if (hasFqName()) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= getTypeParameterCount()) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= getSupertypeCount()) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= getContextReceiverTypeCount()) {
                                            int i5 = 0;
                                            while (true) {
                                                if (i5 >= getConstructorCount()) {
                                                    int i6 = 0;
                                                    while (true) {
                                                        if (i6 >= getFunctionCount()) {
                                                            int i7 = 0;
                                                            while (true) {
                                                                if (i7 >= getPropertyCount()) {
                                                                    int i8 = 0;
                                                                    while (true) {
                                                                        if (i8 >= getTypeAliasCount()) {
                                                                            int i9 = 0;
                                                                            while (true) {
                                                                                if (i9 < getEnumEntryCount()) {
                                                                                    if (!getEnumEntry(i9).isInitialized()) {
                                                                                        break;
                                                                                    }
                                                                                    i9++;
                                                                                } else if (!hasInlineClassUnderlyingType() || getInlineClassUnderlyingType().isInitialized()) {
                                                                                    int i10 = 0;
                                                                                    while (true) {
                                                                                        if (i10 < getAnnotationCount()) {
                                                                                            if (!getAnnotation(i10).isInitialized()) {
                                                                                                break;
                                                                                            }
                                                                                            i10++;
                                                                                        } else if (!hasTypeTable() || getTypeTable().isInitialized()) {
                                                                                            int i11 = 0;
                                                                                            while (true) {
                                                                                                if (i11 < getCompilerPluginDataCount()) {
                                                                                                    if (!getCompilerPluginData(i11).isInitialized()) {
                                                                                                        break;
                                                                                                    }
                                                                                                    i11++;
                                                                                                } else if (extensionsAreInitialized()) {
                                                                                                    this.memoizedIsInitialized = (byte) 1;
                                                                                                    return true;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (!getTypeAlias(i8).isInitialized()) {
                                                                                break;
                                                                            }
                                                                            i8++;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (!getProperty(i7).isInitialized()) {
                                                                        break;
                                                                    }
                                                                    i7++;
                                                                }
                                                            }
                                                        } else {
                                                            if (!getFunction(i6).isInitialized()) {
                                                                break;
                                                            }
                                                            i6++;
                                                        }
                                                    }
                                                } else {
                                                    if (!getConstructor(i5).isInitialized()) {
                                                        break;
                                                    }
                                                    i5++;
                                                }
                                            }
                                        } else {
                                            if (!getContextReceiverType(i4).isInitialized()) {
                                                break;
                                            }
                                            i4++;
                                        }
                                    }
                                } else {
                                    if (!getSupertype(i3).isInitialized()) {
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        } else {
                            if (!getTypeParameter(i2).isInitialized()) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
                this.memoizedIsInitialized = (byte) 0;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.flags_);
            }
            if (getSupertypeIdList().size() > 0) {
                codedOutputStream.writeRawVarint32(18);
                codedOutputStream.writeRawVarint32(this.supertypeIdMemoizedSerializedSize);
            }
            for (int i2 = 0; i2 < this.supertypeId_.size(); i2++) {
                codedOutputStream.writeInt32NoTag(this.supertypeId_.get(i2).intValue());
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeInt32(3, this.fqName_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeInt32(4, this.companionObjectName_);
            }
            for (int i3 = 0; i3 < this.typeParameter_.size(); i3++) {
                codedOutputStream.writeMessage(5, this.typeParameter_.get(i3));
            }
            for (int i4 = 0; i4 < this.supertype_.size(); i4++) {
                codedOutputStream.writeMessage(6, this.supertype_.get(i4));
            }
            if (getNestedClassNameList().size() > 0) {
                codedOutputStream.writeRawVarint32(58);
                codedOutputStream.writeRawVarint32(this.nestedClassNameMemoizedSerializedSize);
            }
            for (int i5 = 0; i5 < this.nestedClassName_.size(); i5++) {
                codedOutputStream.writeInt32NoTag(this.nestedClassName_.get(i5).intValue());
            }
            for (int i6 = 0; i6 < this.constructor_.size(); i6++) {
                codedOutputStream.writeMessage(8, this.constructor_.get(i6));
            }
            for (int i7 = 0; i7 < this.function_.size(); i7++) {
                codedOutputStream.writeMessage(9, this.function_.get(i7));
            }
            for (int i8 = 0; i8 < this.property_.size(); i8++) {
                codedOutputStream.writeMessage(10, this.property_.get(i8));
            }
            for (int i9 = 0; i9 < this.typeAlias_.size(); i9++) {
                codedOutputStream.writeMessage(11, this.typeAlias_.get(i9));
            }
            for (int i10 = 0; i10 < this.enumEntry_.size(); i10++) {
                codedOutputStream.writeMessage(13, this.enumEntry_.get(i10));
            }
            if (getSealedSubclassFqNameList().size() > 0) {
                codedOutputStream.writeRawVarint32(130);
                codedOutputStream.writeRawVarint32(this.sealedSubclassFqNameMemoizedSerializedSize);
            }
            for (int i11 = 0; i11 < this.sealedSubclassFqName_.size(); i11++) {
                codedOutputStream.writeInt32NoTag(this.sealedSubclassFqName_.get(i11).intValue());
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeInt32(17, this.inlineClassUnderlyingPropertyName_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.writeMessage(18, this.inlineClassUnderlyingType_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.writeInt32(19, this.inlineClassUnderlyingTypeId_);
            }
            for (int i12 = 0; i12 < this.contextReceiverType_.size(); i12++) {
                codedOutputStream.writeMessage(20, this.contextReceiverType_.get(i12));
            }
            if (getContextReceiverTypeIdList().size() > 0) {
                codedOutputStream.writeRawVarint32(170);
                codedOutputStream.writeRawVarint32(this.contextReceiverTypeIdMemoizedSerializedSize);
            }
            for (int i13 = 0; i13 < this.contextReceiverTypeId_.size(); i13++) {
                codedOutputStream.writeInt32NoTag(this.contextReceiverTypeId_.get(i13).intValue());
            }
            for (int i14 = 0; i14 < this.annotation_.size(); i14++) {
                codedOutputStream.writeMessage(25, this.annotation_.get(i14));
            }
            if ((this.bitField0_ & 64) == 64) {
                codedOutputStream.writeMessage(30, this.typeTable_);
            }
            for (int i15 = 0; i15 < this.versionRequirement_.size(); i15++) {
                codedOutputStream.writeInt32(31, this.versionRequirement_.get(i15).intValue());
            }
            if ((this.bitField0_ & 128) == 128) {
                codedOutputStream.writeMessage(32, this.versionRequirementTable_);
            }
            for (int i16 = 0; i16 < this.compilerPluginData_.size(); i16++) {
                codedOutputStream.writeMessage(33, this.compilerPluginData_.get(i16));
            }
            newExtensionWriter.writeUntil(19000, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface ClassOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class CompilerPluginData extends GeneratedMessageLite implements CompilerPluginDataOrBuilder {
        public static Parser<CompilerPluginData> PARSER = new AbstractParser<CompilerPluginData>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.CompilerPluginData.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public CompilerPluginData parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new CompilerPluginData(codedInputStream, extensionRegistryLite);
            }
        };
        private static final CompilerPluginData defaultInstance;
        private int bitField0_;
        private ByteString data_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int pluginId_;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CompilerPluginData, Builder> implements CompilerPluginDataOrBuilder {
            private int bitField0_;
            private ByteString data_ = ByteString.EMPTY;
            private int pluginId_;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$28300() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public CompilerPluginData build() {
                CompilerPluginData buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public CompilerPluginData buildPartial() {
                CompilerPluginData compilerPluginData = new CompilerPluginData(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                compilerPluginData.pluginId_ = this.pluginId_;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                compilerPluginData.data_ = this.data_;
                compilerPluginData.bitField0_ = i3;
                return compilerPluginData;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public CompilerPluginData getDefaultInstanceForType() {
                return CompilerPluginData.getDefaultInstance();
            }

            public boolean hasData() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasPluginId() {
                return (this.bitField0_ & 1) == 1;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return hasPluginId() && hasData();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(CompilerPluginData compilerPluginData) {
                if (compilerPluginData != CompilerPluginData.getDefaultInstance()) {
                    if (compilerPluginData.hasPluginId()) {
                        setPluginId(compilerPluginData.getPluginId());
                    }
                    if (compilerPluginData.hasData()) {
                        setData(compilerPluginData.getData());
                    }
                    setUnknownFields(getUnknownFields().concat(compilerPluginData.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                CompilerPluginData compilerPluginData;
                try {
                    try {
                        CompilerPluginData parsePartialFrom = CompilerPluginData.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        compilerPluginData = (CompilerPluginData) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (compilerPluginData != null) {
                                mergeFrom(compilerPluginData);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    compilerPluginData = null;
                    if (compilerPluginData != null) {
                    }
                    throw th;
                }
            }

            public Builder setData(ByteString byteString) {
                byteString.getClass();
                this.bitField0_ |= 2;
                this.data_ = byteString;
                return this;
            }

            public Builder setPluginId(int i2) {
                this.bitField0_ |= 1;
                this.pluginId_ = i2;
                return this;
            }
        }

        static {
            CompilerPluginData compilerPluginData = new CompilerPluginData(true);
            defaultInstance = compilerPluginData;
            compilerPluginData.initFields();
        }

        private CompilerPluginData(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            while (!z) {
                try {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag == 8) {
                                    this.bitField0_ |= 1;
                                    this.pluginId_ = codedInputStream.readInt32();
                                } else if (readTag == 18) {
                                    this.bitField0_ |= 2;
                                    this.data_ = codedInputStream.readBytes();
                                } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                }
                            }
                            z = true;
                        } catch (Throwable th) {
                            try {
                                newInstance.flush();
                            } catch (IOException unused) {
                            }
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            throw th;
                        }
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
            }
            this.unknownFields = newOutput.toByteString();
            makeExtensionsImmutable();
        }

        private CompilerPluginData(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private CompilerPluginData(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static CompilerPluginData getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.pluginId_ = 0;
            this.data_ = ByteString.EMPTY;
        }

        public static Builder newBuilder() {
            return Builder.access$28300();
        }

        public static Builder newBuilder(CompilerPluginData compilerPluginData) {
            return newBuilder().mergeFrom(compilerPluginData);
        }

        public ByteString getData() {
            return this.data_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public CompilerPluginData getDefaultInstanceForType() {
            return defaultInstance;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<CompilerPluginData> getParserForType() {
            return PARSER;
        }

        public int getPluginId() {
            return this.pluginId_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.pluginId_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                computeInt32Size += CodedOutputStream.computeBytesSize(2, this.data_);
            }
            int size = computeInt32Size + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public boolean hasData() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasPluginId() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                if (hasPluginId() && hasData()) {
                    this.memoizedIsInitialized = (byte) 1;
                    return true;
                }
                this.memoizedIsInitialized = (byte) 0;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.pluginId_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeBytes(2, this.data_);
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface CompilerPluginDataOrBuilder extends MessageLiteOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Constructor extends GeneratedMessageLite.ExtendableMessage<Constructor> implements ConstructorOrBuilder {
        public static Parser<Constructor> PARSER = new AbstractParser<Constructor>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public Constructor parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Constructor(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Constructor defaultInstance;
        private List<Annotation> annotation_;
        private int bitField0_;
        private List<CompilerPluginData> compilerPluginData_;
        private int flags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final ByteString unknownFields;
        private List<ValueParameter> valueParameter_;
        private List<Integer> versionRequirement_;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Constructor, Builder> implements ConstructorOrBuilder {
            private List<Annotation> annotation_;
            private int bitField0_;
            private List<CompilerPluginData> compilerPluginData_;
            private int flags_ = 6;
            private List<ValueParameter> valueParameter_;
            private List<Integer> versionRequirement_;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.valueParameter_ = list;
                this.versionRequirement_ = list;
                this.compilerPluginData_ = list;
                this.annotation_ = list;
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$13400() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & 16) != 16) {
                    this.annotation_ = new ArrayList(this.annotation_);
                    this.bitField0_ |= 16;
                }
            }

            private void ensureCompilerPluginDataIsMutable() {
                if ((this.bitField0_ & 8) != 8) {
                    this.compilerPluginData_ = new ArrayList(this.compilerPluginData_);
                    this.bitField0_ |= 8;
                }
            }

            private void ensureValueParameterIsMutable() {
                if ((this.bitField0_ & 2) != 2) {
                    this.valueParameter_ = new ArrayList(this.valueParameter_);
                    this.bitField0_ |= 2;
                }
            }

            private void ensureVersionRequirementIsMutable() {
                if ((this.bitField0_ & 4) != 4) {
                    this.versionRequirement_ = new ArrayList(this.versionRequirement_);
                    this.bitField0_ |= 4;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            public Builder addAllAnnotation(Iterable<? extends Annotation> iterable) {
                ensureAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.annotation_);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public Constructor build() {
                Constructor buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Constructor buildPartial() {
                Constructor constructor = new Constructor(this);
                int i2 = (this.bitField0_ & 1) != 1 ? 0 : 1;
                constructor.flags_ = this.flags_;
                if ((this.bitField0_ & 2) == 2) {
                    this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                    this.bitField0_ &= -3;
                }
                constructor.valueParameter_ = this.valueParameter_;
                if ((this.bitField0_ & 4) == 4) {
                    this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                    this.bitField0_ &= -5;
                }
                constructor.versionRequirement_ = this.versionRequirement_;
                if ((this.bitField0_ & 8) == 8) {
                    this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                    this.bitField0_ &= -9;
                }
                constructor.compilerPluginData_ = this.compilerPluginData_;
                if ((this.bitField0_ & 16) == 16) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    this.bitField0_ &= -17;
                }
                constructor.annotation_ = this.annotation_;
                constructor.bitField0_ = i2;
                return constructor;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Annotation getAnnotation(int i2) {
                return this.annotation_.get(i2);
            }

            public int getAnnotationCount() {
                return this.annotation_.size();
            }

            public CompilerPluginData getCompilerPluginData(int i2) {
                return this.compilerPluginData_.get(i2);
            }

            public int getCompilerPluginDataCount() {
                return this.compilerPluginData_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Constructor getDefaultInstanceForType() {
                return Constructor.getDefaultInstance();
            }

            public ValueParameter getValueParameter(int i2) {
                return this.valueParameter_.get(i2);
            }

            public int getValueParameterCount() {
                return this.valueParameter_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                for (int i2 = 0; i2 < getValueParameterCount(); i2++) {
                    if (!getValueParameter(i2).isInitialized()) {
                        return false;
                    }
                }
                for (int i3 = 0; i3 < getCompilerPluginDataCount(); i3++) {
                    if (!getCompilerPluginData(i3).isInitialized()) {
                        return false;
                    }
                }
                for (int i4 = 0; i4 < getAnnotationCount(); i4++) {
                    if (!getAnnotation(i4).isInitialized()) {
                        return false;
                    }
                }
                return extensionsAreInitialized();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(Constructor constructor) {
                if (constructor != Constructor.getDefaultInstance()) {
                    if (constructor.hasFlags()) {
                        setFlags(constructor.getFlags());
                    }
                    if (!constructor.valueParameter_.isEmpty()) {
                        if (this.valueParameter_.isEmpty()) {
                            this.valueParameter_ = constructor.valueParameter_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureValueParameterIsMutable();
                            this.valueParameter_.addAll(constructor.valueParameter_);
                        }
                    }
                    if (!constructor.versionRequirement_.isEmpty()) {
                        if (this.versionRequirement_.isEmpty()) {
                            this.versionRequirement_ = constructor.versionRequirement_;
                            this.bitField0_ &= -5;
                        } else {
                            ensureVersionRequirementIsMutable();
                            this.versionRequirement_.addAll(constructor.versionRequirement_);
                        }
                    }
                    if (!constructor.compilerPluginData_.isEmpty()) {
                        if (this.compilerPluginData_.isEmpty()) {
                            this.compilerPluginData_ = constructor.compilerPluginData_;
                            this.bitField0_ &= -9;
                        } else {
                            ensureCompilerPluginDataIsMutable();
                            this.compilerPluginData_.addAll(constructor.compilerPluginData_);
                        }
                    }
                    if (!constructor.annotation_.isEmpty()) {
                        if (this.annotation_.isEmpty()) {
                            this.annotation_ = constructor.annotation_;
                            this.bitField0_ &= -17;
                        } else {
                            ensureAnnotationIsMutable();
                            this.annotation_.addAll(constructor.annotation_);
                        }
                    }
                    mergeExtensionFields(constructor);
                    setUnknownFields(getUnknownFields().concat(constructor.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Constructor constructor;
                try {
                    try {
                        Constructor parsePartialFrom = Constructor.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        constructor = (Constructor) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (constructor != null) {
                                mergeFrom(constructor);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    constructor = null;
                    if (constructor != null) {
                    }
                    throw th;
                }
            }

            public Builder setFlags(int i2) {
                this.bitField0_ |= 1;
                this.flags_ = i2;
                return this;
            }
        }

        static {
            Constructor constructor = new Constructor(true);
            defaultInstance = constructor;
            constructor.initFields();
        }

        private Constructor(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            List list;
            Object obj;
            Object obj2;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            int i2 = 0;
            while (!z) {
                try {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag != 8) {
                                    if (readTag == 18) {
                                        if ((i2 & 2) != 2) {
                                            this.valueParameter_ = new ArrayList();
                                            i2 |= 2;
                                        }
                                        list = this.valueParameter_;
                                        obj = ValueParameter.PARSER;
                                    } else if (readTag == 26) {
                                        if ((i2 & 16) != 16) {
                                            this.annotation_ = new ArrayList();
                                            i2 |= 16;
                                        }
                                        list = this.annotation_;
                                        obj = Annotation.PARSER;
                                    } else if (readTag == 248) {
                                        if ((i2 & 4) != 4) {
                                            this.versionRequirement_ = new ArrayList();
                                            i2 |= 4;
                                        }
                                        list = this.versionRequirement_;
                                        obj2 = Integer.valueOf(codedInputStream.readInt32());
                                        list.add(obj2);
                                    } else if (readTag == 250) {
                                        int pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                        if ((i2 & 4) != 4 && codedInputStream.getBytesUntilLimit() > 0) {
                                            this.versionRequirement_ = new ArrayList();
                                            i2 |= 4;
                                        }
                                        while (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.versionRequirement_.add(Integer.valueOf(codedInputStream.readInt32()));
                                        }
                                        codedInputStream.popLimit(pushLimit);
                                    } else if (readTag == 258) {
                                        if ((i2 & 8) != 8) {
                                            this.compilerPluginData_ = new ArrayList();
                                            i2 |= 8;
                                        }
                                        list = this.compilerPluginData_;
                                        obj = CompilerPluginData.PARSER;
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                    obj2 = codedInputStream.readMessage((Parser<Object>) obj, extensionRegistryLite);
                                    list.add(obj2);
                                } else {
                                    this.bitField0_ |= 1;
                                    this.flags_ = codedInputStream.readInt32();
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th) {
                        if ((i2 & 2) == 2) {
                            this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                        }
                        if ((i2 & 16) == 16) {
                            this.annotation_ = Collections.unmodifiableList(this.annotation_);
                        }
                        if ((i2 & 4) == 4) {
                            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                        }
                        if ((i2 & 8) == 8) {
                            this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                        }
                        try {
                            newInstance.flush();
                        } catch (IOException unused) {
                        }
                        this.unknownFields = newOutput.toByteString();
                        makeExtensionsImmutable();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if ((i2 & 2) == 2) {
                this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
            }
            if ((i2 & 16) == 16) {
                this.annotation_ = Collections.unmodifiableList(this.annotation_);
            }
            if ((i2 & 4) == 4) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
            }
            if ((i2 & 8) == 8) {
                this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private Constructor(GeneratedMessageLite.ExtendableBuilder<Constructor, ?> extendableBuilder) {
            super(extendableBuilder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private Constructor(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Constructor getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.flags_ = 6;
            List list = Collections.EMPTY_LIST;
            this.valueParameter_ = list;
            this.versionRequirement_ = list;
            this.compilerPluginData_ = list;
            this.annotation_ = list;
        }

        public static Builder newBuilder() {
            return Builder.access$13400();
        }

        public static Builder newBuilder(Constructor constructor) {
            return newBuilder().mergeFrom(constructor);
        }

        public Annotation getAnnotation(int i2) {
            return this.annotation_.get(i2);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        public CompilerPluginData getCompilerPluginData(int i2) {
            return this.compilerPluginData_.get(i2);
        }

        public int getCompilerPluginDataCount() {
            return this.compilerPluginData_.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public Constructor getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFlags() {
            return this.flags_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Constructor> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.flags_) : 0;
            for (int i3 = 0; i3 < this.valueParameter_.size(); i3++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(2, this.valueParameter_.get(i3));
            }
            for (int i4 = 0; i4 < this.annotation_.size(); i4++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(3, this.annotation_.get(i4));
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.versionRequirement_.size(); i6++) {
                i5 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(i6).intValue());
            }
            int size = (getVersionRequirementList().size() << 1) + computeInt32Size + i5;
            for (int i7 = 0; i7 < this.compilerPluginData_.size(); i7++) {
                size += CodedOutputStream.computeMessageSize(32, this.compilerPluginData_.get(i7));
            }
            int extensionsSerializedSize = extensionsSerializedSize() + size + this.unknownFields.size();
            this.memoizedSerializedSize = extensionsSerializedSize;
            return extensionsSerializedSize;
        }

        public ValueParameter getValueParameter(int i2) {
            return this.valueParameter_.get(i2);
        }

        public int getValueParameterCount() {
            return this.valueParameter_.size();
        }

        public List<ValueParameter> getValueParameterList() {
            return this.valueParameter_;
        }

        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
        
            r4.memoizedIsInitialized = 0;
         */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                int i2 = 0;
                while (true) {
                    if (i2 >= getValueParameterCount()) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= getCompilerPluginDataCount()) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < getAnnotationCount()) {
                                        if (!getAnnotation(i4).isInitialized()) {
                                            break;
                                        }
                                        i4++;
                                    } else if (extensionsAreInitialized()) {
                                        this.memoizedIsInitialized = (byte) 1;
                                        return true;
                                    }
                                }
                            } else {
                                if (!getCompilerPluginData(i3).isInitialized()) {
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        if (!getValueParameter(i2).isInitialized()) {
                            break;
                        }
                        i2++;
                    }
                }
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.flags_);
            }
            for (int i2 = 0; i2 < this.valueParameter_.size(); i2++) {
                codedOutputStream.writeMessage(2, this.valueParameter_.get(i2));
            }
            for (int i3 = 0; i3 < this.annotation_.size(); i3++) {
                codedOutputStream.writeMessage(3, this.annotation_.get(i3));
            }
            for (int i4 = 0; i4 < this.versionRequirement_.size(); i4++) {
                codedOutputStream.writeInt32(31, this.versionRequirement_.get(i4).intValue());
            }
            for (int i5 = 0; i5 < this.compilerPluginData_.size(); i5++) {
                codedOutputStream.writeMessage(32, this.compilerPluginData_.get(i5));
            }
            newExtensionWriter.writeUntil(19000, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface ConstructorOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Contract extends GeneratedMessageLite implements ContractOrBuilder {
        public static Parser<Contract> PARSER = new AbstractParser<Contract>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public Contract parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Contract(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Contract defaultInstance;
        private List<Effect> effect_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Contract, Builder> implements ContractOrBuilder {
            private int bitField0_;
            private List<Effect> effect_ = Collections.EMPTY_LIST;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$25600() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureEffectIsMutable() {
                if ((this.bitField0_ & 1) != 1) {
                    this.effect_ = new ArrayList(this.effect_);
                    this.bitField0_ |= 1;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public Contract build() {
                Contract buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Contract buildPartial() {
                Contract contract = new Contract(this);
                if ((this.bitField0_ & 1) == 1) {
                    this.effect_ = Collections.unmodifiableList(this.effect_);
                    this.bitField0_ &= -2;
                }
                contract.effect_ = this.effect_;
                return contract;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Contract getDefaultInstanceForType() {
                return Contract.getDefaultInstance();
            }

            public Effect getEffect(int i2) {
                return this.effect_.get(i2);
            }

            public int getEffectCount() {
                return this.effect_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                for (int i2 = 0; i2 < getEffectCount(); i2++) {
                    if (!getEffect(i2).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(Contract contract) {
                if (contract != Contract.getDefaultInstance()) {
                    if (!contract.effect_.isEmpty()) {
                        if (this.effect_.isEmpty()) {
                            this.effect_ = contract.effect_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureEffectIsMutable();
                            this.effect_.addAll(contract.effect_);
                        }
                    }
                    setUnknownFields(getUnknownFields().concat(contract.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Contract contract;
                try {
                    try {
                        Contract parsePartialFrom = Contract.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        contract = (Contract) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (contract != null) {
                                mergeFrom(contract);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    contract = null;
                    if (contract != null) {
                    }
                    throw th;
                }
            }
        }

        static {
            Contract contract = new Contract(true);
            defaultInstance = contract;
            contract.initFields();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Contract(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            boolean z2 = false;
            while (!z) {
                try {
                    try {
                        try {
                            try {
                                int readTag = codedInputStream.readTag();
                                if (readTag != 0) {
                                    if (readTag == 10) {
                                        if (!z2) {
                                            this.effect_ = new ArrayList();
                                            z2 = true;
                                        }
                                        this.effect_.add(codedInputStream.readMessage(Effect.PARSER, extensionRegistryLite));
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                }
                                z = true;
                            } catch (Throwable th) {
                                if (z2) {
                                    this.effect_ = Collections.unmodifiableList(this.effect_);
                                }
                                try {
                                    newInstance.flush();
                                } catch (IOException unused) {
                                }
                                this.unknownFields = newOutput.toByteString();
                                makeExtensionsImmutable();
                                throw th;
                            }
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (InvalidProtocolBufferException e2) {
                        throw e2.setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (z2) {
                this.effect_ = Collections.unmodifiableList(this.effect_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private Contract(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private Contract(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Contract getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.effect_ = Collections.EMPTY_LIST;
        }

        public static Builder newBuilder() {
            return Builder.access$25600();
        }

        public static Builder newBuilder(Contract contract) {
            return newBuilder().mergeFrom(contract);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public Contract getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Effect getEffect(int i2) {
            return this.effect_.get(i2);
        }

        public int getEffectCount() {
            return this.effect_.size();
        }

        public List<Effect> getEffectList() {
            return this.effect_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Contract> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.effect_.size(); i4++) {
                i3 += CodedOutputStream.computeMessageSize(1, this.effect_.get(i4));
            }
            int size = this.unknownFields.size() + i3;
            this.memoizedSerializedSize = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                for (int i2 = 0; i2 < getEffectCount(); i2++) {
                    if (!getEffect(i2).isInitialized()) {
                        this.memoizedIsInitialized = (byte) 0;
                    }
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i2 = 0; i2 < this.effect_.size(); i2++) {
                codedOutputStream.writeMessage(1, this.effect_.get(i2));
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface ContractOrBuilder extends MessageLiteOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Effect extends GeneratedMessageLite implements EffectOrBuilder {
        public static Parser<Effect> PARSER = new AbstractParser<Effect>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public Effect parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Effect(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Effect defaultInstance;
        private int bitField0_;
        private Expression conclusionOfConditionalEffect_;
        private EffectConditionKind conditionKind_;
        private List<Expression> effectConstructorArgument_;
        private EffectType effectType_;
        private InvocationKind kind_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Effect, Builder> implements EffectOrBuilder {
            private int bitField0_;
            private EffectType effectType_ = EffectType.RETURNS_CONSTANT;
            private List<Expression> effectConstructorArgument_ = Collections.EMPTY_LIST;
            private Expression conclusionOfConditionalEffect_ = Expression.getDefaultInstance();
            private InvocationKind kind_ = InvocationKind.AT_MOST_ONCE;
            private EffectConditionKind conditionKind_ = EffectConditionKind.CONCLUSION_CONDITION;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$26100() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureEffectConstructorArgumentIsMutable() {
                if ((this.bitField0_ & 2) != 2) {
                    this.effectConstructorArgument_ = new ArrayList(this.effectConstructorArgument_);
                    this.bitField0_ |= 2;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public Effect build() {
                Effect buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Effect buildPartial() {
                Effect effect = new Effect(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                effect.effectType_ = this.effectType_;
                if ((this.bitField0_ & 2) == 2) {
                    this.effectConstructorArgument_ = Collections.unmodifiableList(this.effectConstructorArgument_);
                    this.bitField0_ &= -3;
                }
                effect.effectConstructorArgument_ = this.effectConstructorArgument_;
                if ((i2 & 4) == 4) {
                    i3 |= 2;
                }
                effect.conclusionOfConditionalEffect_ = this.conclusionOfConditionalEffect_;
                if ((i2 & 8) == 8) {
                    i3 |= 4;
                }
                effect.kind_ = this.kind_;
                if ((i2 & 16) == 16) {
                    i3 |= 8;
                }
                effect.conditionKind_ = this.conditionKind_;
                effect.bitField0_ = i3;
                return effect;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Expression getConclusionOfConditionalEffect() {
                return this.conclusionOfConditionalEffect_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Effect getDefaultInstanceForType() {
                return Effect.getDefaultInstance();
            }

            public Expression getEffectConstructorArgument(int i2) {
                return this.effectConstructorArgument_.get(i2);
            }

            public int getEffectConstructorArgumentCount() {
                return this.effectConstructorArgument_.size();
            }

            public boolean hasConclusionOfConditionalEffect() {
                return (this.bitField0_ & 4) == 4;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                for (int i2 = 0; i2 < getEffectConstructorArgumentCount(); i2++) {
                    if (!getEffectConstructorArgument(i2).isInitialized()) {
                        return false;
                    }
                }
                return !hasConclusionOfConditionalEffect() || getConclusionOfConditionalEffect().isInitialized();
            }

            public Builder mergeConclusionOfConditionalEffect(Expression expression) {
                if ((this.bitField0_ & 4) == 4 && this.conclusionOfConditionalEffect_ != Expression.getDefaultInstance()) {
                    expression = Expression.newBuilder(this.conclusionOfConditionalEffect_).mergeFrom(expression).buildPartial();
                }
                this.conclusionOfConditionalEffect_ = expression;
                this.bitField0_ |= 4;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(Effect effect) {
                if (effect != Effect.getDefaultInstance()) {
                    if (effect.hasEffectType()) {
                        setEffectType(effect.getEffectType());
                    }
                    if (!effect.effectConstructorArgument_.isEmpty()) {
                        if (this.effectConstructorArgument_.isEmpty()) {
                            this.effectConstructorArgument_ = effect.effectConstructorArgument_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureEffectConstructorArgumentIsMutable();
                            this.effectConstructorArgument_.addAll(effect.effectConstructorArgument_);
                        }
                    }
                    if (effect.hasConclusionOfConditionalEffect()) {
                        mergeConclusionOfConditionalEffect(effect.getConclusionOfConditionalEffect());
                    }
                    if (effect.hasKind()) {
                        setKind(effect.getKind());
                    }
                    if (effect.hasConditionKind()) {
                        setConditionKind(effect.getConditionKind());
                    }
                    setUnknownFields(getUnknownFields().concat(effect.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Effect effect;
                try {
                    try {
                        Effect parsePartialFrom = Effect.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        effect = (Effect) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (effect != null) {
                                mergeFrom(effect);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    effect = null;
                    if (effect != null) {
                    }
                    throw th;
                }
            }

            public Builder setConditionKind(EffectConditionKind effectConditionKind) {
                effectConditionKind.getClass();
                this.bitField0_ |= 16;
                this.conditionKind_ = effectConditionKind;
                return this;
            }

            public Builder setEffectType(EffectType effectType) {
                effectType.getClass();
                this.bitField0_ |= 1;
                this.effectType_ = effectType;
                return this;
            }

            public Builder setKind(InvocationKind invocationKind) {
                invocationKind.getClass();
                this.bitField0_ |= 8;
                this.kind_ = invocationKind;
                return this;
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public enum EffectConditionKind implements Internal.EnumLite {
            CONCLUSION_CONDITION(0, 0),
            RETURNS_CONDITION(1, 1),
            HOLDSIN_CONDITION(2, 2);

            private static Internal.EnumLiteMap<EffectConditionKind> internalValueMap = new Internal.EnumLiteMap<EffectConditionKind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.EffectConditionKind.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                public EffectConditionKind findValueByNumber(int i2) {
                    return EffectConditionKind.valueOf(i2);
                }
            };
            private final int value;

            EffectConditionKind(int i2, int i3) {
                this.value = i3;
            }

            public static EffectConditionKind valueOf(int i2) {
                if (i2 == 0) {
                    return CONCLUSION_CONDITION;
                }
                if (i2 == 1) {
                    return RETURNS_CONDITION;
                }
                if (i2 != 2) {
                    return null;
                }
                return HOLDSIN_CONDITION;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public enum EffectType implements Internal.EnumLite {
            RETURNS_CONSTANT(0, 0),
            CALLS(1, 1),
            RETURNS_NOT_NULL(2, 2);

            private static Internal.EnumLiteMap<EffectType> internalValueMap = new Internal.EnumLiteMap<EffectType>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.EffectType.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                public EffectType findValueByNumber(int i2) {
                    return EffectType.valueOf(i2);
                }
            };
            private final int value;

            EffectType(int i2, int i3) {
                this.value = i3;
            }

            public static EffectType valueOf(int i2) {
                if (i2 == 0) {
                    return RETURNS_CONSTANT;
                }
                if (i2 == 1) {
                    return CALLS;
                }
                if (i2 != 2) {
                    return null;
                }
                return RETURNS_NOT_NULL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public enum InvocationKind implements Internal.EnumLite {
            AT_MOST_ONCE(0, 0),
            EXACTLY_ONCE(1, 1),
            AT_LEAST_ONCE(2, 2);

            private static Internal.EnumLiteMap<InvocationKind> internalValueMap = new Internal.EnumLiteMap<InvocationKind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.InvocationKind.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                public InvocationKind findValueByNumber(int i2) {
                    return InvocationKind.valueOf(i2);
                }
            };
            private final int value;

            InvocationKind(int i2, int i3) {
                this.value = i3;
            }

            public static InvocationKind valueOf(int i2) {
                if (i2 == 0) {
                    return AT_MOST_ONCE;
                }
                if (i2 == 1) {
                    return EXACTLY_ONCE;
                }
                if (i2 != 2) {
                    return null;
                }
                return AT_LEAST_ONCE;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            Effect effect = new Effect(true);
            defaultInstance = effect;
            effect.initFields();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Effect(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            int readEnum;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            char c = 0;
            while (!z) {
                try {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag == 8) {
                                    readEnum = codedInputStream.readEnum();
                                    EffectType valueOf = EffectType.valueOf(readEnum);
                                    if (valueOf == null) {
                                        newInstance.writeRawVarint32(readTag);
                                        newInstance.writeRawVarint32(readEnum);
                                    } else {
                                        this.bitField0_ |= 1;
                                        this.effectType_ = valueOf;
                                    }
                                } else if (readTag == 18) {
                                    if (c != 2) {
                                        this.effectConstructorArgument_ = new ArrayList();
                                        c = 2;
                                    }
                                    this.effectConstructorArgument_.add(codedInputStream.readMessage(Expression.PARSER, extensionRegistryLite));
                                } else if (readTag == 26) {
                                    Expression.Builder builder = (this.bitField0_ & 2) == 2 ? this.conclusionOfConditionalEffect_.toBuilder() : null;
                                    Expression expression = (Expression) codedInputStream.readMessage(Expression.PARSER, extensionRegistryLite);
                                    this.conclusionOfConditionalEffect_ = expression;
                                    if (builder != null) {
                                        builder.mergeFrom(expression);
                                        this.conclusionOfConditionalEffect_ = builder.buildPartial();
                                    }
                                    this.bitField0_ |= 2;
                                } else if (readTag == 32) {
                                    readEnum = codedInputStream.readEnum();
                                    InvocationKind valueOf2 = InvocationKind.valueOf(readEnum);
                                    if (valueOf2 != null) {
                                        this.bitField0_ |= 4;
                                        this.kind_ = valueOf2;
                                    } else {
                                        newInstance.writeRawVarint32(readTag);
                                        newInstance.writeRawVarint32(readEnum);
                                    }
                                } else if (readTag == 40) {
                                    int readEnum2 = codedInputStream.readEnum();
                                    EffectConditionKind valueOf3 = EffectConditionKind.valueOf(readEnum2);
                                    if (valueOf3 == null) {
                                        newInstance.writeRawVarint32(readTag);
                                        newInstance.writeRawVarint32(readEnum2);
                                    } else {
                                        this.bitField0_ |= 8;
                                        this.conditionKind_ = valueOf3;
                                    }
                                } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                }
                            }
                            z = true;
                        } catch (Throwable th) {
                            if (c == 2) {
                                this.effectConstructorArgument_ = Collections.unmodifiableList(this.effectConstructorArgument_);
                            }
                            try {
                                newInstance.flush();
                            } catch (IOException unused) {
                            }
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            throw th;
                        }
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (c == 2) {
                this.effectConstructorArgument_ = Collections.unmodifiableList(this.effectConstructorArgument_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private Effect(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private Effect(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Effect getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.effectType_ = EffectType.RETURNS_CONSTANT;
            this.effectConstructorArgument_ = Collections.EMPTY_LIST;
            this.conclusionOfConditionalEffect_ = Expression.getDefaultInstance();
            this.kind_ = InvocationKind.AT_MOST_ONCE;
            this.conditionKind_ = EffectConditionKind.CONCLUSION_CONDITION;
        }

        public static Builder newBuilder() {
            return Builder.access$26100();
        }

        public static Builder newBuilder(Effect effect) {
            return newBuilder().mergeFrom(effect);
        }

        public Expression getConclusionOfConditionalEffect() {
            return this.conclusionOfConditionalEffect_;
        }

        public EffectConditionKind getConditionKind() {
            return this.conditionKind_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public Effect getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Expression getEffectConstructorArgument(int i2) {
            return this.effectConstructorArgument_.get(i2);
        }

        public int getEffectConstructorArgumentCount() {
            return this.effectConstructorArgument_.size();
        }

        public List<Expression> getEffectConstructorArgumentList() {
            return this.effectConstructorArgument_;
        }

        public EffectType getEffectType() {
            return this.effectType_;
        }

        public InvocationKind getKind() {
            return this.kind_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Effect> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeEnumSize = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeEnumSize(1, this.effectType_.getNumber()) : 0;
            for (int i3 = 0; i3 < this.effectConstructorArgument_.size(); i3++) {
                computeEnumSize += CodedOutputStream.computeMessageSize(2, this.effectConstructorArgument_.get(i3));
            }
            if ((this.bitField0_ & 2) == 2) {
                computeEnumSize += CodedOutputStream.computeMessageSize(3, this.conclusionOfConditionalEffect_);
            }
            if ((this.bitField0_ & 4) == 4) {
                computeEnumSize += CodedOutputStream.computeEnumSize(4, this.kind_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                computeEnumSize += CodedOutputStream.computeEnumSize(5, this.conditionKind_.getNumber());
            }
            int size = computeEnumSize + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public boolean hasConclusionOfConditionalEffect() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasConditionKind() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasEffectType() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasKind() {
            return (this.bitField0_ & 4) == 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
        
            r4.memoizedIsInitialized = 0;
         */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                int i2 = 0;
                while (true) {
                    if (i2 < getEffectConstructorArgumentCount()) {
                        if (!getEffectConstructorArgument(i2).isInitialized()) {
                            break;
                        }
                        i2++;
                    } else if (!hasConclusionOfConditionalEffect() || getConclusionOfConditionalEffect().isInitialized()) {
                        this.memoizedIsInitialized = (byte) 1;
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeEnum(1, this.effectType_.getNumber());
            }
            for (int i2 = 0; i2 < this.effectConstructorArgument_.size(); i2++) {
                codedOutputStream.writeMessage(2, this.effectConstructorArgument_.get(i2));
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeMessage(3, this.conclusionOfConditionalEffect_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeEnum(4, this.kind_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeEnum(5, this.conditionKind_.getNumber());
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface EffectOrBuilder extends MessageLiteOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class EnumEntry extends GeneratedMessageLite.ExtendableMessage<EnumEntry> implements EnumEntryOrBuilder {
        public static Parser<EnumEntry> PARSER = new AbstractParser<EnumEntry>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntry.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public EnumEntry parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new EnumEntry(codedInputStream, extensionRegistryLite);
            }
        };
        private static final EnumEntry defaultInstance;
        private List<Annotation> annotation_;
        private int bitField0_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<EnumEntry, Builder> implements EnumEntryOrBuilder {
            private List<Annotation> annotation_ = Collections.EMPTY_LIST;
            private int bitField0_;
            private int name_;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$22400() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & 2) != 2) {
                    this.annotation_ = new ArrayList(this.annotation_);
                    this.bitField0_ |= 2;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            public Builder addAnnotation(Annotation annotation) {
                annotation.getClass();
                ensureAnnotationIsMutable();
                this.annotation_.add(annotation);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public EnumEntry build() {
                EnumEntry buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public EnumEntry buildPartial() {
                EnumEntry enumEntry = new EnumEntry(this);
                int i2 = (this.bitField0_ & 1) != 1 ? 0 : 1;
                enumEntry.name_ = this.name_;
                if ((this.bitField0_ & 2) == 2) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    this.bitField0_ &= -3;
                }
                enumEntry.annotation_ = this.annotation_;
                enumEntry.bitField0_ = i2;
                return enumEntry;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Annotation getAnnotation(int i2) {
                return this.annotation_.get(i2);
            }

            public int getAnnotationCount() {
                return this.annotation_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public EnumEntry getDefaultInstanceForType() {
                return EnumEntry.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                for (int i2 = 0; i2 < getAnnotationCount(); i2++) {
                    if (!getAnnotation(i2).isInitialized()) {
                        return false;
                    }
                }
                return extensionsAreInitialized();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(EnumEntry enumEntry) {
                if (enumEntry != EnumEntry.getDefaultInstance()) {
                    if (enumEntry.hasName()) {
                        setName(enumEntry.getName());
                    }
                    if (!enumEntry.annotation_.isEmpty()) {
                        if (this.annotation_.isEmpty()) {
                            this.annotation_ = enumEntry.annotation_;
                            this.bitField0_ &= -3;
                        } else {
                            ensureAnnotationIsMutable();
                            this.annotation_.addAll(enumEntry.annotation_);
                        }
                    }
                    mergeExtensionFields(enumEntry);
                    setUnknownFields(getUnknownFields().concat(enumEntry.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                EnumEntry enumEntry;
                try {
                    try {
                        EnumEntry parsePartialFrom = EnumEntry.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        enumEntry = (EnumEntry) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (enumEntry != null) {
                                mergeFrom(enumEntry);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    enumEntry = null;
                    if (enumEntry != null) {
                    }
                    throw th;
                }
            }

            public Builder setName(int i2) {
                this.bitField0_ |= 1;
                this.name_ = i2;
                return this;
            }
        }

        static {
            EnumEntry enumEntry = new EnumEntry(true);
            defaultInstance = enumEntry;
            enumEntry.initFields();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private EnumEntry(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            char c = 0;
            while (!z) {
                try {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag == 8) {
                                    this.bitField0_ |= 1;
                                    this.name_ = codedInputStream.readInt32();
                                } else if (readTag == 18) {
                                    if (c != 2) {
                                        this.annotation_ = new ArrayList();
                                        c = 2;
                                    }
                                    this.annotation_.add(codedInputStream.readMessage(Annotation.PARSER, extensionRegistryLite));
                                } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                }
                            }
                            z = true;
                        } catch (Throwable th) {
                            if (c == 2) {
                                this.annotation_ = Collections.unmodifiableList(this.annotation_);
                            }
                            try {
                                newInstance.flush();
                            } catch (IOException unused) {
                            }
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            throw th;
                        }
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (c == 2) {
                this.annotation_ = Collections.unmodifiableList(this.annotation_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private EnumEntry(GeneratedMessageLite.ExtendableBuilder<EnumEntry, ?> extendableBuilder) {
            super(extendableBuilder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private EnumEntry(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static EnumEntry getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.name_ = 0;
            this.annotation_ = Collections.EMPTY_LIST;
        }

        public static Builder newBuilder() {
            return Builder.access$22400();
        }

        public static Builder newBuilder(EnumEntry enumEntry) {
            return newBuilder().mergeFrom(enumEntry);
        }

        public Annotation getAnnotation(int i2) {
            return this.annotation_.get(i2);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public EnumEntry getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getName() {
            return this.name_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<EnumEntry> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.name_) : 0;
            for (int i3 = 0; i3 < this.annotation_.size(); i3++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(2, this.annotation_.get(i3));
            }
            int size = this.unknownFields.size() + extensionsSerializedSize() + computeInt32Size;
            this.memoizedSerializedSize = size;
            return size;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) == 1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
        
            r4.memoizedIsInitialized = 0;
         */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                int i2 = 0;
                while (true) {
                    if (i2 < getAnnotationCount()) {
                        if (!getAnnotation(i2).isInitialized()) {
                            break;
                        }
                        i2++;
                    } else if (extensionsAreInitialized()) {
                        this.memoizedIsInitialized = (byte) 1;
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.name_);
            }
            for (int i2 = 0; i2 < this.annotation_.size(); i2++) {
                codedOutputStream.writeMessage(2, this.annotation_.get(i2));
            }
            newExtensionWriter.writeUntil(m31.DEFAULT_DRAG_ANIMATION_DURATION, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface EnumEntryOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Expression extends GeneratedMessageLite implements ExpressionOrBuilder {
        public static Parser<Expression> PARSER = new AbstractParser<Expression>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public Expression parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Expression(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Expression defaultInstance;
        private List<Expression> andArgument_;
        private int bitField0_;
        private ConstantValue constantValue_;
        private int flags_;
        private int isInstanceTypeId_;
        private Type isInstanceType_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<Expression> orArgument_;
        private final ByteString unknownFields;
        private int valueParameterReference_;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Expression, Builder> implements ExpressionOrBuilder {
            private List<Expression> andArgument_;
            private int bitField0_;
            private int flags_;
            private int isInstanceTypeId_;
            private List<Expression> orArgument_;
            private int valueParameterReference_;
            private ConstantValue constantValue_ = ConstantValue.TRUE;
            private Type isInstanceType_ = Type.getDefaultInstance();

            private Builder() {
                List<Expression> list = Collections.EMPTY_LIST;
                this.andArgument_ = list;
                this.orArgument_ = list;
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$27100() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureAndArgumentIsMutable() {
                if ((this.bitField0_ & 32) != 32) {
                    this.andArgument_ = new ArrayList(this.andArgument_);
                    this.bitField0_ |= 32;
                }
            }

            private void ensureOrArgumentIsMutable() {
                if ((this.bitField0_ & 64) != 64) {
                    this.orArgument_ = new ArrayList(this.orArgument_);
                    this.bitField0_ |= 64;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public Expression build() {
                Expression buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Expression buildPartial() {
                Expression expression = new Expression(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                expression.flags_ = this.flags_;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                expression.valueParameterReference_ = this.valueParameterReference_;
                if ((i2 & 4) == 4) {
                    i3 |= 4;
                }
                expression.constantValue_ = this.constantValue_;
                if ((i2 & 8) == 8) {
                    i3 |= 8;
                }
                expression.isInstanceType_ = this.isInstanceType_;
                if ((i2 & 16) == 16) {
                    i3 |= 16;
                }
                expression.isInstanceTypeId_ = this.isInstanceTypeId_;
                if ((this.bitField0_ & 32) == 32) {
                    this.andArgument_ = Collections.unmodifiableList(this.andArgument_);
                    this.bitField0_ &= -33;
                }
                expression.andArgument_ = this.andArgument_;
                if ((this.bitField0_ & 64) == 64) {
                    this.orArgument_ = Collections.unmodifiableList(this.orArgument_);
                    this.bitField0_ &= -65;
                }
                expression.orArgument_ = this.orArgument_;
                expression.bitField0_ = i3;
                return expression;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Expression getAndArgument(int i2) {
                return this.andArgument_.get(i2);
            }

            public int getAndArgumentCount() {
                return this.andArgument_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Expression getDefaultInstanceForType() {
                return Expression.getDefaultInstance();
            }

            public Type getIsInstanceType() {
                return this.isInstanceType_;
            }

            public Expression getOrArgument(int i2) {
                return this.orArgument_.get(i2);
            }

            public int getOrArgumentCount() {
                return this.orArgument_.size();
            }

            public boolean hasIsInstanceType() {
                return (this.bitField0_ & 8) == 8;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                if (hasIsInstanceType() && !getIsInstanceType().isInitialized()) {
                    return false;
                }
                for (int i2 = 0; i2 < getAndArgumentCount(); i2++) {
                    if (!getAndArgument(i2).isInitialized()) {
                        return false;
                    }
                }
                for (int i3 = 0; i3 < getOrArgumentCount(); i3++) {
                    if (!getOrArgument(i3).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(Expression expression) {
                if (expression != Expression.getDefaultInstance()) {
                    if (expression.hasFlags()) {
                        setFlags(expression.getFlags());
                    }
                    if (expression.hasValueParameterReference()) {
                        setValueParameterReference(expression.getValueParameterReference());
                    }
                    if (expression.hasConstantValue()) {
                        setConstantValue(expression.getConstantValue());
                    }
                    if (expression.hasIsInstanceType()) {
                        mergeIsInstanceType(expression.getIsInstanceType());
                    }
                    if (expression.hasIsInstanceTypeId()) {
                        setIsInstanceTypeId(expression.getIsInstanceTypeId());
                    }
                    if (!expression.andArgument_.isEmpty()) {
                        if (this.andArgument_.isEmpty()) {
                            this.andArgument_ = expression.andArgument_;
                            this.bitField0_ &= -33;
                        } else {
                            ensureAndArgumentIsMutable();
                            this.andArgument_.addAll(expression.andArgument_);
                        }
                    }
                    if (!expression.orArgument_.isEmpty()) {
                        if (this.orArgument_.isEmpty()) {
                            this.orArgument_ = expression.orArgument_;
                            this.bitField0_ &= -65;
                        } else {
                            ensureOrArgumentIsMutable();
                            this.orArgument_.addAll(expression.orArgument_);
                        }
                    }
                    setUnknownFields(getUnknownFields().concat(expression.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Expression expression;
                try {
                    try {
                        Expression parsePartialFrom = Expression.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        expression = (Expression) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (expression != null) {
                                mergeFrom(expression);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    expression = null;
                    if (expression != null) {
                    }
                    throw th;
                }
            }

            public Builder mergeIsInstanceType(Type type) {
                if ((this.bitField0_ & 8) == 8 && this.isInstanceType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.isInstanceType_).mergeFrom(type).buildPartial();
                }
                this.isInstanceType_ = type;
                this.bitField0_ |= 8;
                return this;
            }

            public Builder setConstantValue(ConstantValue constantValue) {
                constantValue.getClass();
                this.bitField0_ |= 4;
                this.constantValue_ = constantValue;
                return this;
            }

            public Builder setFlags(int i2) {
                this.bitField0_ |= 1;
                this.flags_ = i2;
                return this;
            }

            public Builder setIsInstanceTypeId(int i2) {
                this.bitField0_ |= 16;
                this.isInstanceTypeId_ = i2;
                return this;
            }

            public Builder setValueParameterReference(int i2) {
                this.bitField0_ |= 2;
                this.valueParameterReference_ = i2;
                return this;
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public enum ConstantValue implements Internal.EnumLite {
            TRUE(0, 0),
            FALSE(1, 1),
            NULL(2, 2);

            private static Internal.EnumLiteMap<ConstantValue> internalValueMap = new Internal.EnumLiteMap<ConstantValue>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.ConstantValue.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                public ConstantValue findValueByNumber(int i2) {
                    return ConstantValue.valueOf(i2);
                }
            };
            private final int value;

            ConstantValue(int i2, int i3) {
                this.value = i3;
            }

            public static ConstantValue valueOf(int i2) {
                if (i2 == 0) {
                    return TRUE;
                }
                if (i2 == 1) {
                    return FALSE;
                }
                if (i2 != 2) {
                    return null;
                }
                return NULL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            Expression expression = new Expression(true);
            defaultInstance = expression;
            expression.initFields();
        }

        private Expression(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            List list;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            int i2 = 0;
            while (!z) {
                try {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag == 8) {
                                    this.bitField0_ |= 1;
                                    this.flags_ = codedInputStream.readInt32();
                                } else if (readTag == 16) {
                                    this.bitField0_ |= 2;
                                    this.valueParameterReference_ = codedInputStream.readInt32();
                                } else if (readTag == 24) {
                                    int readEnum = codedInputStream.readEnum();
                                    ConstantValue valueOf = ConstantValue.valueOf(readEnum);
                                    if (valueOf == null) {
                                        newInstance.writeRawVarint32(readTag);
                                        newInstance.writeRawVarint32(readEnum);
                                    } else {
                                        this.bitField0_ |= 4;
                                        this.constantValue_ = valueOf;
                                    }
                                } else if (readTag == 34) {
                                    Type.Builder builder = (this.bitField0_ & 8) == 8 ? this.isInstanceType_.toBuilder() : null;
                                    Type type = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                    this.isInstanceType_ = type;
                                    if (builder != null) {
                                        builder.mergeFrom(type);
                                        this.isInstanceType_ = builder.buildPartial();
                                    }
                                    this.bitField0_ |= 8;
                                } else if (readTag != 40) {
                                    if (readTag == 50) {
                                        if ((i2 & 32) != 32) {
                                            this.andArgument_ = new ArrayList();
                                            i2 |= 32;
                                        }
                                        list = this.andArgument_;
                                    } else if (readTag == 58) {
                                        if ((i2 & 64) != 64) {
                                            this.orArgument_ = new ArrayList();
                                            i2 |= 64;
                                        }
                                        list = this.orArgument_;
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                    list.add(codedInputStream.readMessage(PARSER, extensionRegistryLite));
                                } else {
                                    this.bitField0_ |= 16;
                                    this.isInstanceTypeId_ = codedInputStream.readInt32();
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th) {
                        if ((i2 & 32) == 32) {
                            this.andArgument_ = Collections.unmodifiableList(this.andArgument_);
                        }
                        if ((i2 & 64) == 64) {
                            this.orArgument_ = Collections.unmodifiableList(this.orArgument_);
                        }
                        try {
                            newInstance.flush();
                        } catch (IOException unused) {
                        }
                        this.unknownFields = newOutput.toByteString();
                        makeExtensionsImmutable();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if ((i2 & 32) == 32) {
                this.andArgument_ = Collections.unmodifiableList(this.andArgument_);
            }
            if ((i2 & 64) == 64) {
                this.orArgument_ = Collections.unmodifiableList(this.orArgument_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private Expression(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private Expression(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Expression getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.flags_ = 0;
            this.valueParameterReference_ = 0;
            this.constantValue_ = ConstantValue.TRUE;
            this.isInstanceType_ = Type.getDefaultInstance();
            this.isInstanceTypeId_ = 0;
            List<Expression> list = Collections.EMPTY_LIST;
            this.andArgument_ = list;
            this.orArgument_ = list;
        }

        public static Builder newBuilder() {
            return Builder.access$27100();
        }

        public static Builder newBuilder(Expression expression) {
            return newBuilder().mergeFrom(expression);
        }

        public Expression getAndArgument(int i2) {
            return this.andArgument_.get(i2);
        }

        public int getAndArgumentCount() {
            return this.andArgument_.size();
        }

        public List<Expression> getAndArgumentList() {
            return this.andArgument_;
        }

        public ConstantValue getConstantValue() {
            return this.constantValue_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public Expression getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFlags() {
            return this.flags_;
        }

        public Type getIsInstanceType() {
            return this.isInstanceType_;
        }

        public int getIsInstanceTypeId() {
            return this.isInstanceTypeId_;
        }

        public Expression getOrArgument(int i2) {
            return this.orArgument_.get(i2);
        }

        public int getOrArgumentCount() {
            return this.orArgument_.size();
        }

        public List<Expression> getOrArgumentList() {
            return this.orArgument_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Expression> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.flags_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                computeInt32Size += CodedOutputStream.computeInt32Size(2, this.valueParameterReference_);
            }
            if ((this.bitField0_ & 4) == 4) {
                computeInt32Size += CodedOutputStream.computeEnumSize(3, this.constantValue_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                computeInt32Size += CodedOutputStream.computeMessageSize(4, this.isInstanceType_);
            }
            if ((this.bitField0_ & 16) == 16) {
                computeInt32Size += CodedOutputStream.computeInt32Size(5, this.isInstanceTypeId_);
            }
            for (int i3 = 0; i3 < this.andArgument_.size(); i3++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(6, this.andArgument_.get(i3));
            }
            for (int i4 = 0; i4 < this.orArgument_.size(); i4++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(7, this.orArgument_.get(i4));
            }
            int size = computeInt32Size + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public int getValueParameterReference() {
            return this.valueParameterReference_;
        }

        public boolean hasConstantValue() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasIsInstanceType() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasIsInstanceTypeId() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasValueParameterReference() {
            return (this.bitField0_ & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                if (!hasIsInstanceType() || getIsInstanceType().isInitialized()) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= getAndArgumentCount()) {
                            for (int i3 = 0; i3 < getOrArgumentCount(); i3++) {
                                if (getOrArgument(i3).isInitialized()) {
                                }
                            }
                            this.memoizedIsInitialized = (byte) 1;
                            return true;
                        }
                        if (!getAndArgument(i2).isInitialized()) {
                            break;
                        }
                        i2++;
                    }
                }
                this.memoizedIsInitialized = (byte) 0;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.flags_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeInt32(2, this.valueParameterReference_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeEnum(3, this.constantValue_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeMessage(4, this.isInstanceType_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.writeInt32(5, this.isInstanceTypeId_);
            }
            for (int i2 = 0; i2 < this.andArgument_.size(); i2++) {
                codedOutputStream.writeMessage(6, this.andArgument_.get(i2));
            }
            for (int i3 = 0; i3 < this.orArgument_.size(); i3++) {
                codedOutputStream.writeMessage(7, this.orArgument_.get(i3));
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface ExpressionOrBuilder extends MessageLiteOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Function extends GeneratedMessageLite.ExtendableMessage<Function> implements FunctionOrBuilder {
        public static Parser<Function> PARSER = new AbstractParser<Function>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public Function parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Function(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Function defaultInstance;
        private List<Annotation> annotation_;
        private int bitField0_;
        private List<CompilerPluginData> compilerPluginData_;
        private List<ValueParameter> contextParameter_;
        private int contextReceiverTypeIdMemoizedSerializedSize;
        private List<Integer> contextReceiverTypeId_;
        private List<Type> contextReceiverType_;
        private Contract contract_;
        private List<Annotation> extensionReceiverAnnotation_;
        private int flags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private int oldFlags_;
        private int receiverTypeId_;
        private Type receiverType_;
        private int returnTypeId_;
        private Type returnType_;
        private List<TypeParameter> typeParameter_;
        private TypeTable typeTable_;
        private final ByteString unknownFields;
        private List<ValueParameter> valueParameter_;
        private List<Integer> versionRequirement_;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Function, Builder> implements FunctionOrBuilder {
            private List<Annotation> annotation_;
            private int bitField0_;
            private List<CompilerPluginData> compilerPluginData_;
            private List<ValueParameter> contextParameter_;
            private List<Integer> contextReceiverTypeId_;
            private List<Type> contextReceiverType_;
            private Contract contract_;
            private List<Annotation> extensionReceiverAnnotation_;
            private int name_;
            private int receiverTypeId_;
            private Type receiverType_;
            private int returnTypeId_;
            private List<TypeParameter> typeParameter_;
            private TypeTable typeTable_;
            private List<ValueParameter> valueParameter_;
            private List<Integer> versionRequirement_;
            private int flags_ = 6;
            private int oldFlags_ = 6;
            private Type returnType_ = Type.getDefaultInstance();

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.typeParameter_ = list;
                this.receiverType_ = Type.getDefaultInstance();
                this.contextReceiverType_ = list;
                this.contextReceiverTypeId_ = list;
                this.contextParameter_ = list;
                this.valueParameter_ = list;
                this.typeTable_ = TypeTable.getDefaultInstance();
                this.versionRequirement_ = list;
                this.contract_ = Contract.getDefaultInstance();
                this.compilerPluginData_ = list;
                this.annotation_ = list;
                this.extensionReceiverAnnotation_ = list;
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$14400() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & 65536) != 65536) {
                    this.annotation_ = new ArrayList(this.annotation_);
                    this.bitField0_ |= 65536;
                }
            }

            private void ensureCompilerPluginDataIsMutable() {
                if ((this.bitField0_ & 32768) != 32768) {
                    this.compilerPluginData_ = new ArrayList(this.compilerPluginData_);
                    this.bitField0_ |= 32768;
                }
            }

            private void ensureContextParameterIsMutable() {
                if ((this.bitField0_ & Barcode.UPC_E) != 1024) {
                    this.contextParameter_ = new ArrayList(this.contextParameter_);
                    this.bitField0_ |= Barcode.UPC_E;
                }
            }

            private void ensureContextReceiverTypeIdIsMutable() {
                if ((this.bitField0_ & 512) != 512) {
                    this.contextReceiverTypeId_ = new ArrayList(this.contextReceiverTypeId_);
                    this.bitField0_ |= 512;
                }
            }

            private void ensureContextReceiverTypeIsMutable() {
                if ((this.bitField0_ & Barcode.QR_CODE) != 256) {
                    this.contextReceiverType_ = new ArrayList(this.contextReceiverType_);
                    this.bitField0_ |= Barcode.QR_CODE;
                }
            }

            private void ensureExtensionReceiverAnnotationIsMutable() {
                if ((this.bitField0_ & 131072) != 131072) {
                    this.extensionReceiverAnnotation_ = new ArrayList(this.extensionReceiverAnnotation_);
                    this.bitField0_ |= 131072;
                }
            }

            private void ensureTypeParameterIsMutable() {
                if ((this.bitField0_ & 32) != 32) {
                    this.typeParameter_ = new ArrayList(this.typeParameter_);
                    this.bitField0_ |= 32;
                }
            }

            private void ensureValueParameterIsMutable() {
                if ((this.bitField0_ & 2048) != 2048) {
                    this.valueParameter_ = new ArrayList(this.valueParameter_);
                    this.bitField0_ |= 2048;
                }
            }

            private void ensureVersionRequirementIsMutable() {
                if ((this.bitField0_ & 8192) != 8192) {
                    this.versionRequirement_ = new ArrayList(this.versionRequirement_);
                    this.bitField0_ |= 8192;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            public Builder addAllAnnotation(Iterable<? extends Annotation> iterable) {
                ensureAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.annotation_);
                return this;
            }

            public Builder addAllExtensionReceiverAnnotation(Iterable<? extends Annotation> iterable) {
                ensureExtensionReceiverAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.extensionReceiverAnnotation_);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public Function build() {
                Function buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Function buildPartial() {
                Function function = new Function(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                function.flags_ = this.flags_;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                function.oldFlags_ = this.oldFlags_;
                if ((i2 & 4) == 4) {
                    i3 |= 4;
                }
                function.name_ = this.name_;
                if ((i2 & 8) == 8) {
                    i3 |= 8;
                }
                function.returnType_ = this.returnType_;
                if ((i2 & 16) == 16) {
                    i3 |= 16;
                }
                function.returnTypeId_ = this.returnTypeId_;
                if ((this.bitField0_ & 32) == 32) {
                    this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                    this.bitField0_ &= -33;
                }
                function.typeParameter_ = this.typeParameter_;
                if ((i2 & 64) == 64) {
                    i3 |= 32;
                }
                function.receiverType_ = this.receiverType_;
                if ((i2 & 128) == 128) {
                    i3 |= 64;
                }
                function.receiverTypeId_ = this.receiverTypeId_;
                if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                    this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                    this.bitField0_ &= -257;
                }
                function.contextReceiverType_ = this.contextReceiverType_;
                if ((this.bitField0_ & 512) == 512) {
                    this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                    this.bitField0_ &= -513;
                }
                function.contextReceiverTypeId_ = this.contextReceiverTypeId_;
                if ((this.bitField0_ & Barcode.UPC_E) == 1024) {
                    this.contextParameter_ = Collections.unmodifiableList(this.contextParameter_);
                    this.bitField0_ &= -1025;
                }
                function.contextParameter_ = this.contextParameter_;
                if ((this.bitField0_ & 2048) == 2048) {
                    this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                    this.bitField0_ &= -2049;
                }
                function.valueParameter_ = this.valueParameter_;
                if ((i2 & 4096) == 4096) {
                    i3 |= 128;
                }
                function.typeTable_ = this.typeTable_;
                if ((this.bitField0_ & 8192) == 8192) {
                    this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                    this.bitField0_ &= -8193;
                }
                function.versionRequirement_ = this.versionRequirement_;
                if ((i2 & IOUtil.DEFAULT_COPY_BUFFER_SIZE) == 16384) {
                    i3 |= Barcode.QR_CODE;
                }
                function.contract_ = this.contract_;
                if ((this.bitField0_ & 32768) == 32768) {
                    this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                    this.bitField0_ &= -32769;
                }
                function.compilerPluginData_ = this.compilerPluginData_;
                if ((this.bitField0_ & 65536) == 65536) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    this.bitField0_ &= -65537;
                }
                function.annotation_ = this.annotation_;
                if ((this.bitField0_ & 131072) == 131072) {
                    this.extensionReceiverAnnotation_ = Collections.unmodifiableList(this.extensionReceiverAnnotation_);
                    this.bitField0_ &= -131073;
                }
                function.extensionReceiverAnnotation_ = this.extensionReceiverAnnotation_;
                function.bitField0_ = i3;
                return function;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Annotation getAnnotation(int i2) {
                return this.annotation_.get(i2);
            }

            public int getAnnotationCount() {
                return this.annotation_.size();
            }

            public CompilerPluginData getCompilerPluginData(int i2) {
                return this.compilerPluginData_.get(i2);
            }

            public int getCompilerPluginDataCount() {
                return this.compilerPluginData_.size();
            }

            public ValueParameter getContextParameter(int i2) {
                return this.contextParameter_.get(i2);
            }

            public int getContextParameterCount() {
                return this.contextParameter_.size();
            }

            public Type getContextReceiverType(int i2) {
                return this.contextReceiverType_.get(i2);
            }

            public int getContextReceiverTypeCount() {
                return this.contextReceiverType_.size();
            }

            public Contract getContract() {
                return this.contract_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Function getDefaultInstanceForType() {
                return Function.getDefaultInstance();
            }

            public Annotation getExtensionReceiverAnnotation(int i2) {
                return this.extensionReceiverAnnotation_.get(i2);
            }

            public int getExtensionReceiverAnnotationCount() {
                return this.extensionReceiverAnnotation_.size();
            }

            public Type getReceiverType() {
                return this.receiverType_;
            }

            public Type getReturnType() {
                return this.returnType_;
            }

            public TypeParameter getTypeParameter(int i2) {
                return this.typeParameter_.get(i2);
            }

            public int getTypeParameterCount() {
                return this.typeParameter_.size();
            }

            public TypeTable getTypeTable() {
                return this.typeTable_;
            }

            public ValueParameter getValueParameter(int i2) {
                return this.valueParameter_.get(i2);
            }

            public int getValueParameterCount() {
                return this.valueParameter_.size();
            }

            public boolean hasContract() {
                return (this.bitField0_ & IOUtil.DEFAULT_COPY_BUFFER_SIZE) == 16384;
            }

            public boolean hasName() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasReceiverType() {
                return (this.bitField0_ & 64) == 64;
            }

            public boolean hasReturnType() {
                return (this.bitField0_ & 8) == 8;
            }

            public boolean hasTypeTable() {
                return (this.bitField0_ & 4096) == 4096;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                if (!hasName()) {
                    return false;
                }
                if (hasReturnType() && !getReturnType().isInitialized()) {
                    return false;
                }
                for (int i2 = 0; i2 < getTypeParameterCount(); i2++) {
                    if (!getTypeParameter(i2).isInitialized()) {
                        return false;
                    }
                }
                if (hasReceiverType() && !getReceiverType().isInitialized()) {
                    return false;
                }
                for (int i3 = 0; i3 < getContextReceiverTypeCount(); i3++) {
                    if (!getContextReceiverType(i3).isInitialized()) {
                        return false;
                    }
                }
                for (int i4 = 0; i4 < getContextParameterCount(); i4++) {
                    if (!getContextParameter(i4).isInitialized()) {
                        return false;
                    }
                }
                for (int i5 = 0; i5 < getValueParameterCount(); i5++) {
                    if (!getValueParameter(i5).isInitialized()) {
                        return false;
                    }
                }
                if (hasTypeTable() && !getTypeTable().isInitialized()) {
                    return false;
                }
                if (hasContract() && !getContract().isInitialized()) {
                    return false;
                }
                for (int i6 = 0; i6 < getCompilerPluginDataCount(); i6++) {
                    if (!getCompilerPluginData(i6).isInitialized()) {
                        return false;
                    }
                }
                for (int i7 = 0; i7 < getAnnotationCount(); i7++) {
                    if (!getAnnotation(i7).isInitialized()) {
                        return false;
                    }
                }
                for (int i8 = 0; i8 < getExtensionReceiverAnnotationCount(); i8++) {
                    if (!getExtensionReceiverAnnotation(i8).isInitialized()) {
                        return false;
                    }
                }
                return extensionsAreInitialized();
            }

            public Builder mergeContract(Contract contract) {
                if ((this.bitField0_ & IOUtil.DEFAULT_COPY_BUFFER_SIZE) == 16384 && this.contract_ != Contract.getDefaultInstance()) {
                    contract = Contract.newBuilder(this.contract_).mergeFrom(contract).buildPartial();
                }
                this.contract_ = contract;
                this.bitField0_ |= IOUtil.DEFAULT_COPY_BUFFER_SIZE;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(Function function) {
                if (function != Function.getDefaultInstance()) {
                    if (function.hasFlags()) {
                        setFlags(function.getFlags());
                    }
                    if (function.hasOldFlags()) {
                        setOldFlags(function.getOldFlags());
                    }
                    if (function.hasName()) {
                        setName(function.getName());
                    }
                    if (function.hasReturnType()) {
                        mergeReturnType(function.getReturnType());
                    }
                    if (function.hasReturnTypeId()) {
                        setReturnTypeId(function.getReturnTypeId());
                    }
                    if (!function.typeParameter_.isEmpty()) {
                        if (this.typeParameter_.isEmpty()) {
                            this.typeParameter_ = function.typeParameter_;
                            this.bitField0_ &= -33;
                        } else {
                            ensureTypeParameterIsMutable();
                            this.typeParameter_.addAll(function.typeParameter_);
                        }
                    }
                    if (function.hasReceiverType()) {
                        mergeReceiverType(function.getReceiverType());
                    }
                    if (function.hasReceiverTypeId()) {
                        setReceiverTypeId(function.getReceiverTypeId());
                    }
                    if (!function.contextReceiverType_.isEmpty()) {
                        if (this.contextReceiverType_.isEmpty()) {
                            this.contextReceiverType_ = function.contextReceiverType_;
                            this.bitField0_ &= -257;
                        } else {
                            ensureContextReceiverTypeIsMutable();
                            this.contextReceiverType_.addAll(function.contextReceiverType_);
                        }
                    }
                    if (!function.contextReceiverTypeId_.isEmpty()) {
                        if (this.contextReceiverTypeId_.isEmpty()) {
                            this.contextReceiverTypeId_ = function.contextReceiverTypeId_;
                            this.bitField0_ &= -513;
                        } else {
                            ensureContextReceiverTypeIdIsMutable();
                            this.contextReceiverTypeId_.addAll(function.contextReceiverTypeId_);
                        }
                    }
                    if (!function.contextParameter_.isEmpty()) {
                        if (this.contextParameter_.isEmpty()) {
                            this.contextParameter_ = function.contextParameter_;
                            this.bitField0_ &= -1025;
                        } else {
                            ensureContextParameterIsMutable();
                            this.contextParameter_.addAll(function.contextParameter_);
                        }
                    }
                    if (!function.valueParameter_.isEmpty()) {
                        if (this.valueParameter_.isEmpty()) {
                            this.valueParameter_ = function.valueParameter_;
                            this.bitField0_ &= -2049;
                        } else {
                            ensureValueParameterIsMutable();
                            this.valueParameter_.addAll(function.valueParameter_);
                        }
                    }
                    if (function.hasTypeTable()) {
                        mergeTypeTable(function.getTypeTable());
                    }
                    if (!function.versionRequirement_.isEmpty()) {
                        if (this.versionRequirement_.isEmpty()) {
                            this.versionRequirement_ = function.versionRequirement_;
                            this.bitField0_ &= -8193;
                        } else {
                            ensureVersionRequirementIsMutable();
                            this.versionRequirement_.addAll(function.versionRequirement_);
                        }
                    }
                    if (function.hasContract()) {
                        mergeContract(function.getContract());
                    }
                    if (!function.compilerPluginData_.isEmpty()) {
                        if (this.compilerPluginData_.isEmpty()) {
                            this.compilerPluginData_ = function.compilerPluginData_;
                            this.bitField0_ &= -32769;
                        } else {
                            ensureCompilerPluginDataIsMutable();
                            this.compilerPluginData_.addAll(function.compilerPluginData_);
                        }
                    }
                    if (!function.annotation_.isEmpty()) {
                        if (this.annotation_.isEmpty()) {
                            this.annotation_ = function.annotation_;
                            this.bitField0_ &= -65537;
                        } else {
                            ensureAnnotationIsMutable();
                            this.annotation_.addAll(function.annotation_);
                        }
                    }
                    if (!function.extensionReceiverAnnotation_.isEmpty()) {
                        if (this.extensionReceiverAnnotation_.isEmpty()) {
                            this.extensionReceiverAnnotation_ = function.extensionReceiverAnnotation_;
                            this.bitField0_ &= -131073;
                        } else {
                            ensureExtensionReceiverAnnotationIsMutable();
                            this.extensionReceiverAnnotation_.addAll(function.extensionReceiverAnnotation_);
                        }
                    }
                    mergeExtensionFields(function);
                    setUnknownFields(getUnknownFields().concat(function.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Function function;
                try {
                    try {
                        Function parsePartialFrom = Function.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        function = (Function) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (function != null) {
                                mergeFrom(function);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    function = null;
                    if (function != null) {
                    }
                    throw th;
                }
            }

            public Builder mergeReceiverType(Type type) {
                if ((this.bitField0_ & 64) == 64 && this.receiverType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.receiverType_).mergeFrom(type).buildPartial();
                }
                this.receiverType_ = type;
                this.bitField0_ |= 64;
                return this;
            }

            public Builder mergeReturnType(Type type) {
                if ((this.bitField0_ & 8) == 8 && this.returnType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.returnType_).mergeFrom(type).buildPartial();
                }
                this.returnType_ = type;
                this.bitField0_ |= 8;
                return this;
            }

            public Builder mergeTypeTable(TypeTable typeTable) {
                if ((this.bitField0_ & 4096) == 4096 && this.typeTable_ != TypeTable.getDefaultInstance()) {
                    typeTable = TypeTable.newBuilder(this.typeTable_).mergeFrom(typeTable).buildPartial();
                }
                this.typeTable_ = typeTable;
                this.bitField0_ |= 4096;
                return this;
            }

            public Builder setFlags(int i2) {
                this.bitField0_ |= 1;
                this.flags_ = i2;
                return this;
            }

            public Builder setName(int i2) {
                this.bitField0_ |= 4;
                this.name_ = i2;
                return this;
            }

            public Builder setOldFlags(int i2) {
                this.bitField0_ |= 2;
                this.oldFlags_ = i2;
                return this;
            }

            public Builder setReceiverTypeId(int i2) {
                this.bitField0_ |= 128;
                this.receiverTypeId_ = i2;
                return this;
            }

            public Builder setReturnTypeId(int i2) {
                this.bitField0_ |= 16;
                this.returnTypeId_ = i2;
                return this;
            }
        }

        static {
            Function function = new Function(true);
            defaultInstance = function;
            function.initFields();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to find 'out' block for switch in B:8:0x003b. Please report as an issue. */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:40:0x02e4  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x02f0  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x02fc  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0308  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0314  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0320  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x032c  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x033a  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0348  */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v7, types: [boolean] */
        /* JADX WARN: Type inference failed for: r9v26, types: [java.lang.Integer] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private Function(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            int i2;
            int i3;
            int i4;
            List list;
            Parser parser;
            MessageLite messageLite;
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            boolean z = true;
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z2 = false;
            int i5 = 0;
            while (true) {
                int i6 = 32768;
                boolean z3 = z;
                ?? r4 = 65536;
                r4 = 65536;
                int i7 = 65536;
                try {
                    if (z2) {
                        if ((i5 & 32) == 32) {
                            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                        }
                        if ((i5 & 2048) == 2048) {
                            this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                        }
                        if ((i5 & Barcode.QR_CODE) == 256) {
                            this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                        }
                        if ((i5 & 512) == 512) {
                            this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                        }
                        if ((i5 & 65536) == 65536) {
                            this.annotation_ = Collections.unmodifiableList(this.annotation_);
                        }
                        if ((i5 & Barcode.UPC_E) == 1024) {
                            this.contextParameter_ = Collections.unmodifiableList(this.contextParameter_);
                        }
                        if ((i5 & 8192) == 8192) {
                            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                        }
                        if ((i5 & 32768) == 32768) {
                            this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                        }
                        if ((i5 & 131072) == 131072) {
                            this.extensionReceiverAnnotation_ = Collections.unmodifiableList(this.extensionReceiverAnnotation_);
                        }
                        try {
                            newInstance.flush();
                        } catch (IOException unused) {
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            return;
                        }
                    } else {
                        try {
                            int readTag = codedInputStream.readTag();
                            switch (readTag) {
                                case 0:
                                    z2 = z3;
                                    z = z3;
                                case 8:
                                    this.bitField0_ |= 2;
                                    this.oldFlags_ = codedInputStream.readInt32();
                                    z = z3;
                                case 16:
                                    this.bitField0_ |= 4;
                                    this.name_ = codedInputStream.readInt32();
                                    z = z3;
                                case 26:
                                    i4 = 8;
                                    Type.Builder builder = (this.bitField0_ & 8) == 8 ? this.returnType_.toBuilder() : null;
                                    Type type = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                    this.returnType_ = type;
                                    if (builder != null) {
                                        builder.mergeFrom(type);
                                        this.returnType_ = builder.buildPartial();
                                    }
                                    this.bitField0_ |= i4;
                                    z = z3;
                                case 34:
                                    if ((i5 & 32) != 32) {
                                        this.typeParameter_ = new ArrayList();
                                        i5 |= 32;
                                    }
                                    list = this.typeParameter_;
                                    parser = TypeParameter.PARSER;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                case 42:
                                    Type.Builder builder2 = (this.bitField0_ & 32) == 32 ? this.receiverType_.toBuilder() : null;
                                    Type type2 = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                    this.receiverType_ = type2;
                                    if (builder2 != null) {
                                        builder2.mergeFrom(type2);
                                        this.receiverType_ = builder2.buildPartial();
                                    }
                                    this.bitField0_ |= 32;
                                    z = z3;
                                case 50:
                                    if ((i5 & 2048) != 2048) {
                                        this.valueParameter_ = new ArrayList();
                                        i5 |= 2048;
                                    }
                                    list = this.valueParameter_;
                                    parser = ValueParameter.PARSER;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                case 56:
                                    this.bitField0_ |= 16;
                                    this.returnTypeId_ = codedInputStream.readInt32();
                                    z = z3;
                                case 64:
                                    this.bitField0_ |= 64;
                                    this.receiverTypeId_ = codedInputStream.readInt32();
                                    z = z3;
                                case 72:
                                    this.bitField0_ |= 1;
                                    this.flags_ = codedInputStream.readInt32();
                                    z = z3;
                                case 82:
                                    if ((i5 & Barcode.QR_CODE) != 256) {
                                        this.contextReceiverType_ = new ArrayList();
                                        i5 |= Barcode.QR_CODE;
                                    }
                                    list = this.contextReceiverType_;
                                    parser = Type.PARSER;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                case 88:
                                    if ((i5 & 512) != 512) {
                                        this.contextReceiverTypeId_ = new ArrayList();
                                        i5 |= 512;
                                    }
                                    list = this.contextReceiverTypeId_;
                                    messageLite = Integer.valueOf(codedInputStream.readInt32());
                                    list.add(messageLite);
                                    z = z3;
                                case 90:
                                    int pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    if ((i5 & 512) != 512 && codedInputStream.getBytesUntilLimit() > 0) {
                                        this.contextReceiverTypeId_ = new ArrayList();
                                        i5 |= 512;
                                    }
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        this.contextReceiverTypeId_.add(Integer.valueOf(codedInputStream.readInt32()));
                                    }
                                    codedInputStream.popLimit(pushLimit);
                                    z = z3;
                                    break;
                                case 98:
                                    if ((i5 & 65536) != 65536) {
                                        this.annotation_ = new ArrayList();
                                        i5 |= 65536;
                                    }
                                    list = this.annotation_;
                                    parser = Annotation.PARSER;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                case 106:
                                    if ((i5 & Barcode.UPC_E) != 1024) {
                                        this.contextParameter_ = new ArrayList();
                                        i5 |= Barcode.UPC_E;
                                    }
                                    list = this.contextParameter_;
                                    parser = ValueParameter.PARSER;
                                    messageLite = codedInputStream.readMessage((Parser<MessageLite>) parser, extensionRegistryLite);
                                    list.add(messageLite);
                                    z = z3;
                                case 242:
                                    i4 = 128;
                                    TypeTable.Builder builder3 = (this.bitField0_ & 128) == 128 ? this.typeTable_.toBuilder() : null;
                                    TypeTable typeTable = (TypeTable) codedInputStream.readMessage(TypeTable.PARSER, extensionRegistryLite);
                                    this.typeTable_ = typeTable;
                                    if (builder3 != null) {
                                        builder3.mergeFrom(typeTable);
                                        this.typeTable_ = builder3.buildPartial();
                                    }
                                    this.bitField0_ |= i4;
                                    z = z3;
                                case 248:
                                    if ((i5 & 8192) != 8192) {
                                        this.versionRequirement_ = new ArrayList();
                                        i5 |= 8192;
                                    }
                                    list = this.versionRequirement_;
                                    messageLite = Integer.valueOf(codedInputStream.readInt32());
                                    list.add(messageLite);
                                    z = z3;
                                case m31.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                    i2 = 131072;
                                    int pushLimit2 = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    if ((i5 & 8192) != 8192 && codedInputStream.getBytesUntilLimit() > 0) {
                                        this.versionRequirement_ = new ArrayList();
                                        i5 |= 8192;
                                    }
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        i3 = i6;
                                        try {
                                            try {
                                                this.versionRequirement_.add(Integer.valueOf(codedInputStream.readInt32()));
                                                i6 = i3;
                                            } catch (Throwable th) {
                                                th = th;
                                                if ((i5 & 32) == 32) {
                                                    this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                                                }
                                                if ((i5 & 2048) == 2048) {
                                                    this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                                                }
                                                if ((i5 & Barcode.QR_CODE) == 256) {
                                                    this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                                                }
                                                if ((i5 & 512) == 512) {
                                                    this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                                                }
                                                if ((i5 & i7) == i7) {
                                                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                                                }
                                                if ((i5 & Barcode.UPC_E) == 1024) {
                                                    this.contextParameter_ = Collections.unmodifiableList(this.contextParameter_);
                                                }
                                                if ((i5 & 8192) == 8192) {
                                                    this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                                                }
                                                if ((i5 & i3) == i3) {
                                                    this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                                                }
                                                if ((i5 & i2) == i2) {
                                                    this.extensionReceiverAnnotation_ = Collections.unmodifiableList(this.extensionReceiverAnnotation_);
                                                }
                                                try {
                                                    newInstance.flush();
                                                } catch (IOException unused2) {
                                                }
                                                this.unknownFields = newOutput.toByteString();
                                                makeExtensionsImmutable();
                                                throw th;
                                            }
                                        } catch (InvalidProtocolBufferException e) {
                                            e = e;
                                            throw e.setUnfinishedMessage(this);
                                        } catch (IOException e2) {
                                            e = e2;
                                            throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                                        }
                                    }
                                    codedInputStream.popLimit(pushLimit2);
                                    z = z3;
                                    break;
                                case 258:
                                    Contract.Builder builder4 = (this.bitField0_ & Barcode.QR_CODE) == 256 ? this.contract_.toBuilder() : null;
                                    Contract contract = (Contract) codedInputStream.readMessage(Contract.PARSER, extensionRegistryLite);
                                    this.contract_ = contract;
                                    if (builder4 != null) {
                                        builder4.mergeFrom(contract);
                                        this.contract_ = builder4.buildPartial();
                                    }
                                    this.bitField0_ |= Barcode.QR_CODE;
                                    z = z3;
                                case 266:
                                    if ((i5 & 32768) != 32768) {
                                        this.compilerPluginData_ = new ArrayList();
                                        i5 |= 32768;
                                    }
                                    this.compilerPluginData_.add(codedInputStream.readMessage(CompilerPluginData.PARSER, extensionRegistryLite));
                                    z = z3;
                                case 274:
                                    if ((i5 & 131072) != 131072) {
                                        this.extensionReceiverAnnotation_ = new ArrayList();
                                        i5 |= 131072;
                                    }
                                    i2 = 131072;
                                    try {
                                        this.extensionReceiverAnnotation_.add(codedInputStream.readMessage(Annotation.PARSER, extensionRegistryLite));
                                        z = z3;
                                    } catch (InvalidProtocolBufferException e3) {
                                        e = e3;
                                        throw e.setUnfinishedMessage(this);
                                    } catch (IOException e4) {
                                        e = e4;
                                        throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i3 = 32768;
                                        if ((i5 & 32) == 32) {
                                        }
                                        if ((i5 & 2048) == 2048) {
                                        }
                                        if ((i5 & Barcode.QR_CODE) == 256) {
                                        }
                                        if ((i5 & 512) == 512) {
                                        }
                                        if ((i5 & i7) == i7) {
                                        }
                                        if ((i5 & Barcode.UPC_E) == 1024) {
                                        }
                                        if ((i5 & 8192) == 8192) {
                                        }
                                        if ((i5 & i3) == i3) {
                                        }
                                        if ((i5 & i2) == i2) {
                                        }
                                        newInstance.flush();
                                        this.unknownFields = newOutput.toByteString();
                                        makeExtensionsImmutable();
                                        throw th;
                                    }
                                    break;
                                default:
                                    r4 = parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag);
                                    if (r4 == 0) {
                                        z2 = z3;
                                        z = z3;
                                    } else {
                                        z = z3;
                                    }
                            }
                        } catch (InvalidProtocolBufferException e5) {
                            e = e5;
                        } catch (IOException e6) {
                            e = e6;
                        } catch (Throwable th3) {
                            th = th3;
                            i2 = 131072;
                            i7 = r4;
                        }
                    }
                } catch (Throwable th4) {
                    this.unknownFields = newOutput.toByteString();
                    throw th4;
                }
            }
        }

        private Function(GeneratedMessageLite.ExtendableBuilder<Function, ?> extendableBuilder) {
            super(extendableBuilder);
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private Function(boolean z) {
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Function getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.flags_ = 6;
            this.oldFlags_ = 6;
            this.name_ = 0;
            this.returnType_ = Type.getDefaultInstance();
            this.returnTypeId_ = 0;
            List list = Collections.EMPTY_LIST;
            this.typeParameter_ = list;
            this.receiverType_ = Type.getDefaultInstance();
            this.receiverTypeId_ = 0;
            this.contextReceiverType_ = list;
            this.contextReceiverTypeId_ = list;
            this.contextParameter_ = list;
            this.valueParameter_ = list;
            this.typeTable_ = TypeTable.getDefaultInstance();
            this.versionRequirement_ = list;
            this.contract_ = Contract.getDefaultInstance();
            this.compilerPluginData_ = list;
            this.annotation_ = list;
            this.extensionReceiverAnnotation_ = list;
        }

        public static Builder newBuilder() {
            return Builder.access$14400();
        }

        public static Builder newBuilder(Function function) {
            return newBuilder().mergeFrom(function);
        }

        public static Function parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(inputStream, extensionRegistryLite);
        }

        public Annotation getAnnotation(int i2) {
            return this.annotation_.get(i2);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        public CompilerPluginData getCompilerPluginData(int i2) {
            return this.compilerPluginData_.get(i2);
        }

        public int getCompilerPluginDataCount() {
            return this.compilerPluginData_.size();
        }

        public ValueParameter getContextParameter(int i2) {
            return this.contextParameter_.get(i2);
        }

        public int getContextParameterCount() {
            return this.contextParameter_.size();
        }

        public List<ValueParameter> getContextParameterList() {
            return this.contextParameter_;
        }

        public Type getContextReceiverType(int i2) {
            return this.contextReceiverType_.get(i2);
        }

        public int getContextReceiverTypeCount() {
            return this.contextReceiverType_.size();
        }

        public List<Integer> getContextReceiverTypeIdList() {
            return this.contextReceiverTypeId_;
        }

        public List<Type> getContextReceiverTypeList() {
            return this.contextReceiverType_;
        }

        public Contract getContract() {
            return this.contract_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public Function getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Annotation getExtensionReceiverAnnotation(int i2) {
            return this.extensionReceiverAnnotation_.get(i2);
        }

        public int getExtensionReceiverAnnotationCount() {
            return this.extensionReceiverAnnotation_.size();
        }

        public List<Annotation> getExtensionReceiverAnnotationList() {
            return this.extensionReceiverAnnotation_;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getName() {
            return this.name_;
        }

        public int getOldFlags() {
            return this.oldFlags_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Function> getParserForType() {
            return PARSER;
        }

        public Type getReceiverType() {
            return this.receiverType_;
        }

        public int getReceiverTypeId() {
            return this.receiverTypeId_;
        }

        public Type getReturnType() {
            return this.returnType_;
        }

        public int getReturnTypeId() {
            return this.returnTypeId_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 2) == 2 ? CodedOutputStream.computeInt32Size(1, this.oldFlags_) : 0;
            if ((this.bitField0_ & 4) == 4) {
                computeInt32Size += CodedOutputStream.computeInt32Size(2, this.name_);
            }
            if ((this.bitField0_ & 8) == 8) {
                computeInt32Size += CodedOutputStream.computeMessageSize(3, this.returnType_);
            }
            for (int i3 = 0; i3 < this.typeParameter_.size(); i3++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(4, this.typeParameter_.get(i3));
            }
            if ((this.bitField0_ & 32) == 32) {
                computeInt32Size += CodedOutputStream.computeMessageSize(5, this.receiverType_);
            }
            for (int i4 = 0; i4 < this.valueParameter_.size(); i4++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(6, this.valueParameter_.get(i4));
            }
            if ((this.bitField0_ & 16) == 16) {
                computeInt32Size += CodedOutputStream.computeInt32Size(7, this.returnTypeId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                computeInt32Size += CodedOutputStream.computeInt32Size(8, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 1) == 1) {
                computeInt32Size += CodedOutputStream.computeInt32Size(9, this.flags_);
            }
            for (int i5 = 0; i5 < this.contextReceiverType_.size(); i5++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(10, this.contextReceiverType_.get(i5));
            }
            int i6 = 0;
            for (int i7 = 0; i7 < this.contextReceiverTypeId_.size(); i7++) {
                i6 += CodedOutputStream.computeInt32SizeNoTag(this.contextReceiverTypeId_.get(i7).intValue());
            }
            int i8 = computeInt32Size + i6;
            if (!getContextReceiverTypeIdList().isEmpty()) {
                i8 = i8 + 1 + CodedOutputStream.computeInt32SizeNoTag(i6);
            }
            this.contextReceiverTypeIdMemoizedSerializedSize = i6;
            for (int i9 = 0; i9 < this.annotation_.size(); i9++) {
                i8 += CodedOutputStream.computeMessageSize(12, this.annotation_.get(i9));
            }
            for (int i10 = 0; i10 < this.contextParameter_.size(); i10++) {
                i8 += CodedOutputStream.computeMessageSize(13, this.contextParameter_.get(i10));
            }
            if ((this.bitField0_ & 128) == 128) {
                i8 += CodedOutputStream.computeMessageSize(30, this.typeTable_);
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.versionRequirement_.size(); i12++) {
                i11 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(i12).intValue());
            }
            int size = (getVersionRequirementList().size() << 1) + i8 + i11;
            if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                size += CodedOutputStream.computeMessageSize(32, this.contract_);
            }
            for (int i13 = 0; i13 < this.compilerPluginData_.size(); i13++) {
                size += CodedOutputStream.computeMessageSize(33, this.compilerPluginData_.get(i13));
            }
            for (int i14 = 0; i14 < this.extensionReceiverAnnotation_.size(); i14++) {
                size += CodedOutputStream.computeMessageSize(34, this.extensionReceiverAnnotation_.get(i14));
            }
            int extensionsSerializedSize = extensionsSerializedSize() + size + this.unknownFields.size();
            this.memoizedSerializedSize = extensionsSerializedSize;
            return extensionsSerializedSize;
        }

        public TypeParameter getTypeParameter(int i2) {
            return this.typeParameter_.get(i2);
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }

        public TypeTable getTypeTable() {
            return this.typeTable_;
        }

        public ValueParameter getValueParameter(int i2) {
            return this.valueParameter_.get(i2);
        }

        public int getValueParameterCount() {
            return this.valueParameter_.size();
        }

        public List<ValueParameter> getValueParameterList() {
            return this.valueParameter_;
        }

        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }

        public boolean hasContract() {
            return (this.bitField0_ & Barcode.QR_CODE) == 256;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasName() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasOldFlags() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasReceiverType() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasReceiverTypeId() {
            return (this.bitField0_ & 64) == 64;
        }

        public boolean hasReturnType() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasReturnTypeId() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasTypeTable() {
            return (this.bitField0_ & 128) == 128;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                if (hasName() && (!hasReturnType() || getReturnType().isInitialized())) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < getTypeParameterCount()) {
                            if (!getTypeParameter(i2).isInitialized()) {
                                break;
                            }
                            i2++;
                        } else if (!hasReceiverType() || getReceiverType().isInitialized()) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= getContextReceiverTypeCount()) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= getContextParameterCount()) {
                                            int i5 = 0;
                                            while (true) {
                                                if (i5 < getValueParameterCount()) {
                                                    if (!getValueParameter(i5).isInitialized()) {
                                                        break;
                                                    }
                                                    i5++;
                                                } else if ((!hasTypeTable() || getTypeTable().isInitialized()) && (!hasContract() || getContract().isInitialized())) {
                                                    int i6 = 0;
                                                    while (true) {
                                                        if (i6 >= getCompilerPluginDataCount()) {
                                                            int i7 = 0;
                                                            while (true) {
                                                                if (i7 >= getAnnotationCount()) {
                                                                    int i8 = 0;
                                                                    while (true) {
                                                                        if (i8 < getExtensionReceiverAnnotationCount()) {
                                                                            if (!getExtensionReceiverAnnotation(i8).isInitialized()) {
                                                                                break;
                                                                            }
                                                                            i8++;
                                                                        } else if (extensionsAreInitialized()) {
                                                                            this.memoizedIsInitialized = (byte) 1;
                                                                            return true;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (!getAnnotation(i7).isInitialized()) {
                                                                        break;
                                                                    }
                                                                    i7++;
                                                                }
                                                            }
                                                        } else {
                                                            if (!getCompilerPluginData(i6).isInitialized()) {
                                                                break;
                                                            }
                                                            i6++;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            if (!getContextParameter(i4).isInitialized()) {
                                                break;
                                            }
                                            i4++;
                                        }
                                    }
                                } else {
                                    if (!getContextReceiverType(i3).isInitialized()) {
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                }
                this.memoizedIsInitialized = (byte) 0;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeInt32(1, this.oldFlags_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeInt32(2, this.name_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeMessage(3, this.returnType_);
            }
            for (int i2 = 0; i2 < this.typeParameter_.size(); i2++) {
                codedOutputStream.writeMessage(4, this.typeParameter_.get(i2));
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.writeMessage(5, this.receiverType_);
            }
            for (int i3 = 0; i3 < this.valueParameter_.size(); i3++) {
                codedOutputStream.writeMessage(6, this.valueParameter_.get(i3));
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.writeInt32(7, this.returnTypeId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                codedOutputStream.writeInt32(8, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(9, this.flags_);
            }
            for (int i4 = 0; i4 < this.contextReceiverType_.size(); i4++) {
                codedOutputStream.writeMessage(10, this.contextReceiverType_.get(i4));
            }
            if (getContextReceiverTypeIdList().size() > 0) {
                codedOutputStream.writeRawVarint32(90);
                codedOutputStream.writeRawVarint32(this.contextReceiverTypeIdMemoizedSerializedSize);
            }
            for (int i5 = 0; i5 < this.contextReceiverTypeId_.size(); i5++) {
                codedOutputStream.writeInt32NoTag(this.contextReceiverTypeId_.get(i5).intValue());
            }
            for (int i6 = 0; i6 < this.annotation_.size(); i6++) {
                codedOutputStream.writeMessage(12, this.annotation_.get(i6));
            }
            for (int i7 = 0; i7 < this.contextParameter_.size(); i7++) {
                codedOutputStream.writeMessage(13, this.contextParameter_.get(i7));
            }
            if ((this.bitField0_ & 128) == 128) {
                codedOutputStream.writeMessage(30, this.typeTable_);
            }
            for (int i8 = 0; i8 < this.versionRequirement_.size(); i8++) {
                codedOutputStream.writeInt32(31, this.versionRequirement_.get(i8).intValue());
            }
            if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                codedOutputStream.writeMessage(32, this.contract_);
            }
            for (int i9 = 0; i9 < this.compilerPluginData_.size(); i9++) {
                codedOutputStream.writeMessage(33, this.compilerPluginData_.get(i9));
            }
            for (int i10 = 0; i10 < this.extensionReceiverAnnotation_.size(); i10++) {
                codedOutputStream.writeMessage(34, this.extensionReceiverAnnotation_.get(i10));
            }
            newExtensionWriter.writeUntil(19000, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface FunctionOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public enum MemberKind implements Internal.EnumLite {
        DECLARATION(0, 0),
        FAKE_OVERRIDE(1, 1),
        DELEGATION(2, 2),
        SYNTHESIZED(3, 3);

        private static Internal.EnumLiteMap<MemberKind> internalValueMap = new Internal.EnumLiteMap<MemberKind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.MemberKind.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            public MemberKind findValueByNumber(int i2) {
                return MemberKind.valueOf(i2);
            }
        };
        private final int value;

        MemberKind(int i2, int i3) {
            this.value = i3;
        }

        public static MemberKind valueOf(int i2) {
            if (i2 == 0) {
                return DECLARATION;
            }
            if (i2 == 1) {
                return FAKE_OVERRIDE;
            }
            if (i2 == 2) {
                return DELEGATION;
            }
            if (i2 != 3) {
                return null;
            }
            return SYNTHESIZED;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public enum Modality implements Internal.EnumLite {
        FINAL(0, 0),
        OPEN(1, 1),
        ABSTRACT(2, 2),
        SEALED(3, 3);

        private static Internal.EnumLiteMap<Modality> internalValueMap = new Internal.EnumLiteMap<Modality>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Modality.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            public Modality findValueByNumber(int i2) {
                return Modality.valueOf(i2);
            }
        };
        private final int value;

        Modality(int i2, int i3) {
            this.value = i3;
        }

        public static Modality valueOf(int i2) {
            if (i2 == 0) {
                return FINAL;
            }
            if (i2 == 1) {
                return OPEN;
            }
            if (i2 == 2) {
                return ABSTRACT;
            }
            if (i2 != 3) {
                return null;
            }
            return SEALED;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Package extends GeneratedMessageLite.ExtendableMessage<Package> implements PackageOrBuilder {
        public static Parser<Package> PARSER = new AbstractParser<Package>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public Package parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Package(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Package defaultInstance;
        private int bitField0_;
        private List<Function> function_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<Property> property_;
        private List<TypeAlias> typeAlias_;
        private TypeTable typeTable_;
        private final ByteString unknownFields;
        private VersionRequirementTable versionRequirementTable_;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Package, Builder> implements PackageOrBuilder {
            private int bitField0_;
            private List<Function> function_;
            private List<Property> property_;
            private List<TypeAlias> typeAlias_;
            private TypeTable typeTable_;
            private VersionRequirementTable versionRequirementTable_;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.function_ = list;
                this.property_ = list;
                this.typeAlias_ = list;
                this.typeTable_ = TypeTable.getDefaultInstance();
                this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$11700() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureFunctionIsMutable() {
                if ((this.bitField0_ & 1) != 1) {
                    this.function_ = new ArrayList(this.function_);
                    this.bitField0_ |= 1;
                }
            }

            private void ensurePropertyIsMutable() {
                if ((this.bitField0_ & 2) != 2) {
                    this.property_ = new ArrayList(this.property_);
                    this.bitField0_ |= 2;
                }
            }

            private void ensureTypeAliasIsMutable() {
                if ((this.bitField0_ & 4) != 4) {
                    this.typeAlias_ = new ArrayList(this.typeAlias_);
                    this.bitField0_ |= 4;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public Package build() {
                Package buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Package buildPartial() {
                Package r0 = new Package(this);
                int i2 = this.bitField0_;
                if ((i2 & 1) == 1) {
                    this.function_ = Collections.unmodifiableList(this.function_);
                    this.bitField0_ &= -2;
                }
                r0.function_ = this.function_;
                if ((this.bitField0_ & 2) == 2) {
                    this.property_ = Collections.unmodifiableList(this.property_);
                    this.bitField0_ &= -3;
                }
                r0.property_ = this.property_;
                if ((this.bitField0_ & 4) == 4) {
                    this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                    this.bitField0_ &= -5;
                }
                r0.typeAlias_ = this.typeAlias_;
                int i3 = (i2 & 8) != 8 ? 0 : 1;
                r0.typeTable_ = this.typeTable_;
                if ((i2 & 16) == 16) {
                    i3 |= 2;
                }
                r0.versionRequirementTable_ = this.versionRequirementTable_;
                r0.bitField0_ = i3;
                return r0;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Package getDefaultInstanceForType() {
                return Package.getDefaultInstance();
            }

            public Function getFunction(int i2) {
                return this.function_.get(i2);
            }

            public int getFunctionCount() {
                return this.function_.size();
            }

            public Property getProperty(int i2) {
                return this.property_.get(i2);
            }

            public int getPropertyCount() {
                return this.property_.size();
            }

            public TypeAlias getTypeAlias(int i2) {
                return this.typeAlias_.get(i2);
            }

            public int getTypeAliasCount() {
                return this.typeAlias_.size();
            }

            public TypeTable getTypeTable() {
                return this.typeTable_;
            }

            public boolean hasTypeTable() {
                return (this.bitField0_ & 8) == 8;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                for (int i2 = 0; i2 < getFunctionCount(); i2++) {
                    if (!getFunction(i2).isInitialized()) {
                        return false;
                    }
                }
                for (int i3 = 0; i3 < getPropertyCount(); i3++) {
                    if (!getProperty(i3).isInitialized()) {
                        return false;
                    }
                }
                for (int i4 = 0; i4 < getTypeAliasCount(); i4++) {
                    if (!getTypeAlias(i4).isInitialized()) {
                        return false;
                    }
                }
                return (!hasTypeTable() || getTypeTable().isInitialized()) && extensionsAreInitialized();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(Package r3) {
                if (r3 != Package.getDefaultInstance()) {
                    if (!r3.function_.isEmpty()) {
                        if (this.function_.isEmpty()) {
                            this.function_ = r3.function_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureFunctionIsMutable();
                            this.function_.addAll(r3.function_);
                        }
                    }
                    if (!r3.property_.isEmpty()) {
                        if (this.property_.isEmpty()) {
                            this.property_ = r3.property_;
                            this.bitField0_ &= -3;
                        } else {
                            ensurePropertyIsMutable();
                            this.property_.addAll(r3.property_);
                        }
                    }
                    if (!r3.typeAlias_.isEmpty()) {
                        if (this.typeAlias_.isEmpty()) {
                            this.typeAlias_ = r3.typeAlias_;
                            this.bitField0_ &= -5;
                        } else {
                            ensureTypeAliasIsMutable();
                            this.typeAlias_.addAll(r3.typeAlias_);
                        }
                    }
                    if (r3.hasTypeTable()) {
                        mergeTypeTable(r3.getTypeTable());
                    }
                    if (r3.hasVersionRequirementTable()) {
                        mergeVersionRequirementTable(r3.getVersionRequirementTable());
                    }
                    mergeExtensionFields(r3);
                    setUnknownFields(getUnknownFields().concat(r3.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Package r3;
                try {
                    try {
                        Package parsePartialFrom = Package.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        r3 = (Package) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (r3 != null) {
                                mergeFrom(r3);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r3 = null;
                    if (r3 != null) {
                    }
                    throw th;
                }
            }

            public Builder mergeTypeTable(TypeTable typeTable) {
                if ((this.bitField0_ & 8) == 8 && this.typeTable_ != TypeTable.getDefaultInstance()) {
                    typeTable = TypeTable.newBuilder(this.typeTable_).mergeFrom(typeTable).buildPartial();
                }
                this.typeTable_ = typeTable;
                this.bitField0_ |= 8;
                return this;
            }

            public Builder mergeVersionRequirementTable(VersionRequirementTable versionRequirementTable) {
                if ((this.bitField0_ & 16) == 16 && this.versionRequirementTable_ != VersionRequirementTable.getDefaultInstance()) {
                    versionRequirementTable = VersionRequirementTable.newBuilder(this.versionRequirementTable_).mergeFrom(versionRequirementTable).buildPartial();
                }
                this.versionRequirementTable_ = versionRequirementTable;
                this.bitField0_ |= 16;
                return this;
            }
        }

        static {
            Package r0 = new Package(true);
            defaultInstance = r0;
            r0.initFields();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v9 */
        private Package(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            List list;
            Parser parser;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            char c = 0;
            while (!z) {
                try {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag == 26) {
                                    int i2 = (c == true ? 1 : 0) & 1;
                                    char c2 = c;
                                    if (i2 != 1) {
                                        this.function_ = new ArrayList();
                                        c2 = (c == true ? 1 : 0) | 1;
                                    }
                                    list = this.function_;
                                    c = c2;
                                    parser = Function.PARSER;
                                } else if (readTag == 34) {
                                    int i3 = (c == true ? 1 : 0) & 2;
                                    char c3 = c;
                                    if (i3 != 2) {
                                        this.property_ = new ArrayList();
                                        c3 = (c == true ? 1 : 0) | 2;
                                    }
                                    list = this.property_;
                                    c = c3;
                                    parser = Property.PARSER;
                                } else if (readTag != 42) {
                                    if (readTag == 242) {
                                        TypeTable.Builder builder = (this.bitField0_ & 1) == 1 ? this.typeTable_.toBuilder() : null;
                                        TypeTable typeTable = (TypeTable) codedInputStream.readMessage(TypeTable.PARSER, extensionRegistryLite);
                                        this.typeTable_ = typeTable;
                                        if (builder != null) {
                                            builder.mergeFrom(typeTable);
                                            this.typeTable_ = builder.buildPartial();
                                        }
                                        this.bitField0_ |= 1;
                                    } else if (readTag == 258) {
                                        VersionRequirementTable.Builder builder2 = (this.bitField0_ & 2) == 2 ? this.versionRequirementTable_.toBuilder() : null;
                                        VersionRequirementTable versionRequirementTable = (VersionRequirementTable) codedInputStream.readMessage(VersionRequirementTable.PARSER, extensionRegistryLite);
                                        this.versionRequirementTable_ = versionRequirementTable;
                                        if (builder2 != null) {
                                            builder2.mergeFrom(versionRequirementTable);
                                            this.versionRequirementTable_ = builder2.buildPartial();
                                        }
                                        this.bitField0_ |= 2;
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                } else {
                                    int i4 = (c == true ? 1 : 0) & 4;
                                    char c4 = c;
                                    if (i4 != 4) {
                                        this.typeAlias_ = new ArrayList();
                                        c4 = (c == true ? 1 : 0) | 4;
                                    }
                                    list = this.typeAlias_;
                                    c = c4;
                                    parser = TypeAlias.PARSER;
                                }
                                list.add(codedInputStream.readMessage(parser, extensionRegistryLite));
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th) {
                        if (((c == true ? 1 : 0) & 1) == 1) {
                            this.function_ = Collections.unmodifiableList(this.function_);
                        }
                        if (((c == true ? 1 : 0) & 2) == 2) {
                            this.property_ = Collections.unmodifiableList(this.property_);
                        }
                        if (((c == true ? 1 : 0) & 4) == 4) {
                            this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                        }
                        try {
                            newInstance.flush();
                        } catch (IOException unused) {
                        }
                        this.unknownFields = newOutput.toByteString();
                        makeExtensionsImmutable();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (((c == true ? 1 : 0) & 1) == 1) {
                this.function_ = Collections.unmodifiableList(this.function_);
            }
            if (((c == true ? 1 : 0) & 2) == 2) {
                this.property_ = Collections.unmodifiableList(this.property_);
            }
            if (((c == true ? 1 : 0) & 4) == 4) {
                this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private Package(GeneratedMessageLite.ExtendableBuilder<Package, ?> extendableBuilder) {
            super(extendableBuilder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private Package(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Package getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            List list = Collections.EMPTY_LIST;
            this.function_ = list;
            this.property_ = list;
            this.typeAlias_ = list;
            this.typeTable_ = TypeTable.getDefaultInstance();
            this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
        }

        public static Builder newBuilder() {
            return Builder.access$11700();
        }

        public static Builder newBuilder(Package r1) {
            return newBuilder().mergeFrom(r1);
        }

        public static Package parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(inputStream, extensionRegistryLite);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public Package getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Function getFunction(int i2) {
            return this.function_.get(i2);
        }

        public int getFunctionCount() {
            return this.function_.size();
        }

        public List<Function> getFunctionList() {
            return this.function_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Package> getParserForType() {
            return PARSER;
        }

        public Property getProperty(int i2) {
            return this.property_.get(i2);
        }

        public int getPropertyCount() {
            return this.property_.size();
        }

        public List<Property> getPropertyList() {
            return this.property_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.function_.size(); i4++) {
                i3 += CodedOutputStream.computeMessageSize(3, this.function_.get(i4));
            }
            for (int i5 = 0; i5 < this.property_.size(); i5++) {
                i3 += CodedOutputStream.computeMessageSize(4, this.property_.get(i5));
            }
            for (int i6 = 0; i6 < this.typeAlias_.size(); i6++) {
                i3 += CodedOutputStream.computeMessageSize(5, this.typeAlias_.get(i6));
            }
            if ((this.bitField0_ & 1) == 1) {
                i3 += CodedOutputStream.computeMessageSize(30, this.typeTable_);
            }
            if ((this.bitField0_ & 2) == 2) {
                i3 += CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
            }
            int extensionsSerializedSize = extensionsSerializedSize() + i3 + this.unknownFields.size();
            this.memoizedSerializedSize = extensionsSerializedSize;
            return extensionsSerializedSize;
        }

        public TypeAlias getTypeAlias(int i2) {
            return this.typeAlias_.get(i2);
        }

        public int getTypeAliasCount() {
            return this.typeAlias_.size();
        }

        public List<TypeAlias> getTypeAliasList() {
            return this.typeAlias_;
        }

        public TypeTable getTypeTable() {
            return this.typeTable_;
        }

        public VersionRequirementTable getVersionRequirementTable() {
            return this.versionRequirementTable_;
        }

        public boolean hasTypeTable() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasVersionRequirementTable() {
            return (this.bitField0_ & 2) == 2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x005a, code lost:
        
            r4.memoizedIsInitialized = 0;
         */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                int i2 = 0;
                while (true) {
                    if (i2 >= getFunctionCount()) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= getPropertyCount()) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < getTypeAliasCount()) {
                                        if (!getTypeAlias(i4).isInitialized()) {
                                            break;
                                        }
                                        i4++;
                                    } else if ((!hasTypeTable() || getTypeTable().isInitialized()) && extensionsAreInitialized()) {
                                        this.memoizedIsInitialized = (byte) 1;
                                        return true;
                                    }
                                }
                            } else {
                                if (!getProperty(i3).isInitialized()) {
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        if (!getFunction(i2).isInitialized()) {
                            break;
                        }
                        i2++;
                    }
                }
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            for (int i2 = 0; i2 < this.function_.size(); i2++) {
                codedOutputStream.writeMessage(3, this.function_.get(i2));
            }
            for (int i3 = 0; i3 < this.property_.size(); i3++) {
                codedOutputStream.writeMessage(4, this.property_.get(i3));
            }
            for (int i4 = 0; i4 < this.typeAlias_.size(); i4++) {
                codedOutputStream.writeMessage(5, this.typeAlias_.get(i4));
            }
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeMessage(30, this.typeTable_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeMessage(32, this.versionRequirementTable_);
            }
            newExtensionWriter.writeUntil(m31.DEFAULT_DRAG_ANIMATION_DURATION, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class PackageFragment extends GeneratedMessageLite.ExtendableMessage<PackageFragment> implements PackageFragmentOrBuilder {
        public static Parser<PackageFragment> PARSER = new AbstractParser<PackageFragment>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public PackageFragment parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new PackageFragment(codedInputStream, extensionRegistryLite);
            }
        };
        private static final PackageFragment defaultInstance;
        private int bitField0_;
        private List<Class> class__;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private Package package_;
        private QualifiedNameTable qualifiedNames_;
        private StringTable strings_;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<PackageFragment, Builder> implements PackageFragmentOrBuilder {
            private int bitField0_;
            private StringTable strings_ = StringTable.getDefaultInstance();
            private QualifiedNameTable qualifiedNames_ = QualifiedNameTable.getDefaultInstance();
            private Package package_ = Package.getDefaultInstance();
            private List<Class> class__ = Collections.EMPTY_LIST;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$24700() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureClass_IsMutable() {
                if ((this.bitField0_ & 8) != 8) {
                    this.class__ = new ArrayList(this.class__);
                    this.bitField0_ |= 8;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public PackageFragment build() {
                PackageFragment buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public PackageFragment buildPartial() {
                PackageFragment packageFragment = new PackageFragment(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                packageFragment.strings_ = this.strings_;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                packageFragment.qualifiedNames_ = this.qualifiedNames_;
                if ((i2 & 4) == 4) {
                    i3 |= 4;
                }
                packageFragment.package_ = this.package_;
                if ((this.bitField0_ & 8) == 8) {
                    this.class__ = Collections.unmodifiableList(this.class__);
                    this.bitField0_ &= -9;
                }
                packageFragment.class__ = this.class__;
                packageFragment.bitField0_ = i3;
                return packageFragment;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Class getClass_(int i2) {
                return this.class__.get(i2);
            }

            public int getClass_Count() {
                return this.class__.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public PackageFragment getDefaultInstanceForType() {
                return PackageFragment.getDefaultInstance();
            }

            public Package getPackage() {
                return this.package_;
            }

            public QualifiedNameTable getQualifiedNames() {
                return this.qualifiedNames_;
            }

            public boolean hasPackage() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasQualifiedNames() {
                return (this.bitField0_ & 2) == 2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                if (hasQualifiedNames() && !getQualifiedNames().isInitialized()) {
                    return false;
                }
                if (hasPackage() && !getPackage().isInitialized()) {
                    return false;
                }
                for (int i2 = 0; i2 < getClass_Count(); i2++) {
                    if (!getClass_(i2).isInitialized()) {
                        return false;
                    }
                }
                return extensionsAreInitialized();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(PackageFragment packageFragment) {
                if (packageFragment != PackageFragment.getDefaultInstance()) {
                    if (packageFragment.hasStrings()) {
                        mergeStrings(packageFragment.getStrings());
                    }
                    if (packageFragment.hasQualifiedNames()) {
                        mergeQualifiedNames(packageFragment.getQualifiedNames());
                    }
                    if (packageFragment.hasPackage()) {
                        mergePackage(packageFragment.getPackage());
                    }
                    if (!packageFragment.class__.isEmpty()) {
                        if (this.class__.isEmpty()) {
                            this.class__ = packageFragment.class__;
                            this.bitField0_ &= -9;
                        } else {
                            ensureClass_IsMutable();
                            this.class__.addAll(packageFragment.class__);
                        }
                    }
                    mergeExtensionFields(packageFragment);
                    setUnknownFields(getUnknownFields().concat(packageFragment.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                PackageFragment packageFragment;
                try {
                    try {
                        PackageFragment parsePartialFrom = PackageFragment.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        packageFragment = (PackageFragment) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (packageFragment != null) {
                                mergeFrom(packageFragment);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    packageFragment = null;
                    if (packageFragment != null) {
                    }
                    throw th;
                }
            }

            public Builder mergePackage(Package r4) {
                if ((this.bitField0_ & 4) == 4 && this.package_ != Package.getDefaultInstance()) {
                    r4 = Package.newBuilder(this.package_).mergeFrom(r4).buildPartial();
                }
                this.package_ = r4;
                this.bitField0_ |= 4;
                return this;
            }

            public Builder mergeQualifiedNames(QualifiedNameTable qualifiedNameTable) {
                if ((this.bitField0_ & 2) == 2 && this.qualifiedNames_ != QualifiedNameTable.getDefaultInstance()) {
                    qualifiedNameTable = QualifiedNameTable.newBuilder(this.qualifiedNames_).mergeFrom(qualifiedNameTable).buildPartial();
                }
                this.qualifiedNames_ = qualifiedNameTable;
                this.bitField0_ |= 2;
                return this;
            }

            public Builder mergeStrings(StringTable stringTable) {
                if ((this.bitField0_ & 1) == 1 && this.strings_ != StringTable.getDefaultInstance()) {
                    stringTable = StringTable.newBuilder(this.strings_).mergeFrom(stringTable).buildPartial();
                }
                this.strings_ = stringTable;
                this.bitField0_ |= 1;
                return this;
            }
        }

        static {
            PackageFragment packageFragment = new PackageFragment(true);
            defaultInstance = packageFragment;
            packageFragment.initFields();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PackageFragment(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            int i2;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            Object[] objArr = 0;
            while (!z) {
                try {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag != 10) {
                                    if (readTag == 18) {
                                        i2 = 2;
                                        QualifiedNameTable.Builder builder = (this.bitField0_ & 2) == 2 ? this.qualifiedNames_.toBuilder() : null;
                                        QualifiedNameTable qualifiedNameTable = (QualifiedNameTable) codedInputStream.readMessage(QualifiedNameTable.PARSER, extensionRegistryLite);
                                        this.qualifiedNames_ = qualifiedNameTable;
                                        if (builder != null) {
                                            builder.mergeFrom(qualifiedNameTable);
                                            this.qualifiedNames_ = builder.buildPartial();
                                        }
                                    } else if (readTag == 26) {
                                        i2 = 4;
                                        Package.Builder builder2 = (this.bitField0_ & 4) == 4 ? this.package_.toBuilder() : null;
                                        Package r6 = (Package) codedInputStream.readMessage(Package.PARSER, extensionRegistryLite);
                                        this.package_ = r6;
                                        if (builder2 != null) {
                                            builder2.mergeFrom(r6);
                                            this.package_ = builder2.buildPartial();
                                        }
                                    } else if (readTag == 34) {
                                        if (objArr != '\b') {
                                            this.class__ = new ArrayList();
                                            objArr = '\b';
                                        }
                                        this.class__.add(codedInputStream.readMessage(Class.PARSER, extensionRegistryLite));
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                    this.bitField0_ |= i2;
                                } else {
                                    StringTable.Builder builder3 = (this.bitField0_ & 1) == 1 ? this.strings_.toBuilder() : null;
                                    StringTable stringTable = (StringTable) codedInputStream.readMessage(StringTable.PARSER, extensionRegistryLite);
                                    this.strings_ = stringTable;
                                    if (builder3 != null) {
                                        builder3.mergeFrom(stringTable);
                                        this.strings_ = builder3.buildPartial();
                                    }
                                    this.bitField0_ |= 1;
                                }
                            }
                            z = true;
                        } catch (Throwable th) {
                            if (objArr == '\b') {
                                this.class__ = Collections.unmodifiableList(this.class__);
                            }
                            try {
                                newInstance.flush();
                            } catch (IOException unused) {
                            }
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            throw th;
                        }
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (objArr == '\b') {
                this.class__ = Collections.unmodifiableList(this.class__);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private PackageFragment(GeneratedMessageLite.ExtendableBuilder<PackageFragment, ?> extendableBuilder) {
            super(extendableBuilder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private PackageFragment(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static PackageFragment getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.strings_ = StringTable.getDefaultInstance();
            this.qualifiedNames_ = QualifiedNameTable.getDefaultInstance();
            this.package_ = Package.getDefaultInstance();
            this.class__ = Collections.EMPTY_LIST;
        }

        public static Builder newBuilder() {
            return Builder.access$24700();
        }

        public static Builder newBuilder(PackageFragment packageFragment) {
            return newBuilder().mergeFrom(packageFragment);
        }

        public static PackageFragment parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(inputStream, extensionRegistryLite);
        }

        public Class getClass_(int i2) {
            return this.class__.get(i2);
        }

        public int getClass_Count() {
            return this.class__.size();
        }

        public List<Class> getClass_List() {
            return this.class__;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public PackageFragment getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Package getPackage() {
            return this.package_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<PackageFragment> getParserForType() {
            return PARSER;
        }

        public QualifiedNameTable getQualifiedNames() {
            return this.qualifiedNames_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeMessageSize = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeMessageSize(1, this.strings_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                computeMessageSize += CodedOutputStream.computeMessageSize(2, this.qualifiedNames_);
            }
            if ((this.bitField0_ & 4) == 4) {
                computeMessageSize += CodedOutputStream.computeMessageSize(3, this.package_);
            }
            for (int i3 = 0; i3 < this.class__.size(); i3++) {
                computeMessageSize += CodedOutputStream.computeMessageSize(4, this.class__.get(i3));
            }
            int size = this.unknownFields.size() + extensionsSerializedSize() + computeMessageSize;
            this.memoizedSerializedSize = size;
            return size;
        }

        public StringTable getStrings() {
            return this.strings_;
        }

        public boolean hasPackage() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasQualifiedNames() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasStrings() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                if ((!hasQualifiedNames() || getQualifiedNames().isInitialized()) && (!hasPackage() || getPackage().isInitialized())) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < getClass_Count()) {
                            if (!getClass_(i2).isInitialized()) {
                                break;
                            }
                            i2++;
                        } else if (extensionsAreInitialized()) {
                            this.memoizedIsInitialized = (byte) 1;
                            return true;
                        }
                    }
                }
                this.memoizedIsInitialized = (byte) 0;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeMessage(1, this.strings_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeMessage(2, this.qualifiedNames_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeMessage(3, this.package_);
            }
            for (int i2 = 0; i2 < this.class__.size(); i2++) {
                codedOutputStream.writeMessage(4, this.class__.get(i2));
            }
            newExtensionWriter.writeUntil(m31.DEFAULT_DRAG_ANIMATION_DURATION, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface PackageFragmentOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface PackageOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Property extends GeneratedMessageLite.ExtendableMessage<Property> implements PropertyOrBuilder {
        public static Parser<Property> PARSER = new AbstractParser<Property>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public Property parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Property(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Property defaultInstance;
        private List<Annotation> annotation_;
        private List<Annotation> backingFieldAnnotation_;
        private int bitField0_;
        private List<CompilerPluginData> compilerPluginData_;
        private List<ValueParameter> contextParameter_;
        private int contextReceiverTypeIdMemoizedSerializedSize;
        private List<Integer> contextReceiverTypeId_;
        private List<Type> contextReceiverType_;
        private List<Annotation> delegateFieldAnnotation_;
        private List<Annotation> extensionReceiverAnnotation_;
        private int flags_;
        private List<Annotation> getterAnnotation_;
        private Contract getterContract_;
        private int getterFlags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private int oldFlags_;
        private int receiverTypeId_;
        private Type receiverType_;
        private int returnTypeId_;
        private Type returnType_;
        private List<Annotation> setterAnnotation_;
        private Contract setterContract_;
        private int setterFlags_;
        private ValueParameter setterValueParameter_;
        private List<TypeParameter> typeParameter_;
        private final ByteString unknownFields;
        private List<Integer> versionRequirement_;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Property, Builder> implements PropertyOrBuilder {
            private List<Annotation> annotation_;
            private List<Annotation> backingFieldAnnotation_;
            private int bitField0_;
            private List<CompilerPluginData> compilerPluginData_;
            private List<ValueParameter> contextParameter_;
            private List<Integer> contextReceiverTypeId_;
            private List<Type> contextReceiverType_;
            private List<Annotation> delegateFieldAnnotation_;
            private List<Annotation> extensionReceiverAnnotation_;
            private List<Annotation> getterAnnotation_;
            private Contract getterContract_;
            private int getterFlags_;
            private int name_;
            private int receiverTypeId_;
            private Type receiverType_;
            private int returnTypeId_;
            private List<Annotation> setterAnnotation_;
            private Contract setterContract_;
            private int setterFlags_;
            private ValueParameter setterValueParameter_;
            private List<TypeParameter> typeParameter_;
            private List<Integer> versionRequirement_;
            private int flags_ = 518;
            private int oldFlags_ = 2054;
            private Type returnType_ = Type.getDefaultInstance();

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.typeParameter_ = list;
                this.receiverType_ = Type.getDefaultInstance();
                this.contextReceiverType_ = list;
                this.contextReceiverTypeId_ = list;
                this.contextParameter_ = list;
                this.setterValueParameter_ = ValueParameter.getDefaultInstance();
                this.versionRequirement_ = list;
                this.compilerPluginData_ = list;
                this.annotation_ = list;
                this.getterAnnotation_ = list;
                this.setterAnnotation_ = list;
                this.extensionReceiverAnnotation_ = list;
                this.backingFieldAnnotation_ = list;
                this.delegateFieldAnnotation_ = list;
                this.getterContract_ = Contract.getDefaultInstance();
                this.setterContract_ = Contract.getDefaultInstance();
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$16700() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & 65536) != 65536) {
                    this.annotation_ = new ArrayList(this.annotation_);
                    this.bitField0_ |= 65536;
                }
            }

            private void ensureBackingFieldAnnotationIsMutable() {
                if ((this.bitField0_ & 1048576) != 1048576) {
                    this.backingFieldAnnotation_ = new ArrayList(this.backingFieldAnnotation_);
                    this.bitField0_ |= 1048576;
                }
            }

            private void ensureCompilerPluginDataIsMutable() {
                if ((this.bitField0_ & 32768) != 32768) {
                    this.compilerPluginData_ = new ArrayList(this.compilerPluginData_);
                    this.bitField0_ |= 32768;
                }
            }

            private void ensureContextParameterIsMutable() {
                if ((this.bitField0_ & Barcode.UPC_E) != 1024) {
                    this.contextParameter_ = new ArrayList(this.contextParameter_);
                    this.bitField0_ |= Barcode.UPC_E;
                }
            }

            private void ensureContextReceiverTypeIdIsMutable() {
                if ((this.bitField0_ & 512) != 512) {
                    this.contextReceiverTypeId_ = new ArrayList(this.contextReceiverTypeId_);
                    this.bitField0_ |= 512;
                }
            }

            private void ensureContextReceiverTypeIsMutable() {
                if ((this.bitField0_ & Barcode.QR_CODE) != 256) {
                    this.contextReceiverType_ = new ArrayList(this.contextReceiverType_);
                    this.bitField0_ |= Barcode.QR_CODE;
                }
            }

            private void ensureDelegateFieldAnnotationIsMutable() {
                if ((this.bitField0_ & 2097152) != 2097152) {
                    this.delegateFieldAnnotation_ = new ArrayList(this.delegateFieldAnnotation_);
                    this.bitField0_ |= 2097152;
                }
            }

            private void ensureExtensionReceiverAnnotationIsMutable() {
                if ((this.bitField0_ & 524288) != 524288) {
                    this.extensionReceiverAnnotation_ = new ArrayList(this.extensionReceiverAnnotation_);
                    this.bitField0_ |= 524288;
                }
            }

            private void ensureGetterAnnotationIsMutable() {
                if ((this.bitField0_ & 131072) != 131072) {
                    this.getterAnnotation_ = new ArrayList(this.getterAnnotation_);
                    this.bitField0_ |= 131072;
                }
            }

            private void ensureSetterAnnotationIsMutable() {
                if ((this.bitField0_ & 262144) != 262144) {
                    this.setterAnnotation_ = new ArrayList(this.setterAnnotation_);
                    this.bitField0_ |= 262144;
                }
            }

            private void ensureTypeParameterIsMutable() {
                if ((this.bitField0_ & 32) != 32) {
                    this.typeParameter_ = new ArrayList(this.typeParameter_);
                    this.bitField0_ |= 32;
                }
            }

            private void ensureVersionRequirementIsMutable() {
                if ((this.bitField0_ & IOUtil.DEFAULT_COPY_BUFFER_SIZE) != 16384) {
                    this.versionRequirement_ = new ArrayList(this.versionRequirement_);
                    this.bitField0_ |= IOUtil.DEFAULT_COPY_BUFFER_SIZE;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            public Builder addAllAnnotation(Iterable<? extends Annotation> iterable) {
                ensureAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.annotation_);
                return this;
            }

            public Builder addAllBackingFieldAnnotation(Iterable<? extends Annotation> iterable) {
                ensureBackingFieldAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.backingFieldAnnotation_);
                return this;
            }

            public Builder addAllContextParameter(Iterable<? extends ValueParameter> iterable) {
                ensureContextParameterIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.contextParameter_);
                return this;
            }

            public Builder addAllContextReceiverType(Iterable<? extends Type> iterable) {
                ensureContextReceiverTypeIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.contextReceiverType_);
                return this;
            }

            public Builder addAllDelegateFieldAnnotation(Iterable<? extends Annotation> iterable) {
                ensureDelegateFieldAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.delegateFieldAnnotation_);
                return this;
            }

            public Builder addAllExtensionReceiverAnnotation(Iterable<? extends Annotation> iterable) {
                ensureExtensionReceiverAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.extensionReceiverAnnotation_);
                return this;
            }

            public Builder addAllGetterAnnotation(Iterable<? extends Annotation> iterable) {
                ensureGetterAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.getterAnnotation_);
                return this;
            }

            public Builder addAllSetterAnnotation(Iterable<? extends Annotation> iterable) {
                ensureSetterAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.setterAnnotation_);
                return this;
            }

            public Builder addAllVersionRequirement(Iterable<? extends Integer> iterable) {
                ensureVersionRequirementIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.versionRequirement_);
                return this;
            }

            public Builder addTypeParameter(TypeParameter typeParameter) {
                typeParameter.getClass();
                ensureTypeParameterIsMutable();
                this.typeParameter_.add(typeParameter);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public Property build() {
                Property buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Property buildPartial() {
                Property property = new Property(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                property.flags_ = this.flags_;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                property.oldFlags_ = this.oldFlags_;
                if ((i2 & 4) == 4) {
                    i3 |= 4;
                }
                property.name_ = this.name_;
                if ((i2 & 8) == 8) {
                    i3 |= 8;
                }
                property.returnType_ = this.returnType_;
                if ((i2 & 16) == 16) {
                    i3 |= 16;
                }
                property.returnTypeId_ = this.returnTypeId_;
                if ((this.bitField0_ & 32) == 32) {
                    this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                    this.bitField0_ &= -33;
                }
                property.typeParameter_ = this.typeParameter_;
                if ((i2 & 64) == 64) {
                    i3 |= 32;
                }
                property.receiverType_ = this.receiverType_;
                if ((i2 & 128) == 128) {
                    i3 |= 64;
                }
                property.receiverTypeId_ = this.receiverTypeId_;
                if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                    this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                    this.bitField0_ &= -257;
                }
                property.contextReceiverType_ = this.contextReceiverType_;
                if ((this.bitField0_ & 512) == 512) {
                    this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                    this.bitField0_ &= -513;
                }
                property.contextReceiverTypeId_ = this.contextReceiverTypeId_;
                if ((this.bitField0_ & Barcode.UPC_E) == 1024) {
                    this.contextParameter_ = Collections.unmodifiableList(this.contextParameter_);
                    this.bitField0_ &= -1025;
                }
                property.contextParameter_ = this.contextParameter_;
                if ((i2 & 2048) == 2048) {
                    i3 |= 128;
                }
                property.setterValueParameter_ = this.setterValueParameter_;
                if ((i2 & 4096) == 4096) {
                    i3 |= Barcode.QR_CODE;
                }
                property.getterFlags_ = this.getterFlags_;
                if ((i2 & 8192) == 8192) {
                    i3 |= 512;
                }
                property.setterFlags_ = this.setterFlags_;
                if ((this.bitField0_ & IOUtil.DEFAULT_COPY_BUFFER_SIZE) == 16384) {
                    this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                    this.bitField0_ &= -16385;
                }
                property.versionRequirement_ = this.versionRequirement_;
                if ((this.bitField0_ & 32768) == 32768) {
                    this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                    this.bitField0_ &= -32769;
                }
                property.compilerPluginData_ = this.compilerPluginData_;
                if ((this.bitField0_ & 65536) == 65536) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    this.bitField0_ &= -65537;
                }
                property.annotation_ = this.annotation_;
                if ((this.bitField0_ & 131072) == 131072) {
                    this.getterAnnotation_ = Collections.unmodifiableList(this.getterAnnotation_);
                    this.bitField0_ &= -131073;
                }
                property.getterAnnotation_ = this.getterAnnotation_;
                if ((this.bitField0_ & 262144) == 262144) {
                    this.setterAnnotation_ = Collections.unmodifiableList(this.setterAnnotation_);
                    this.bitField0_ &= -262145;
                }
                property.setterAnnotation_ = this.setterAnnotation_;
                if ((this.bitField0_ & 524288) == 524288) {
                    this.extensionReceiverAnnotation_ = Collections.unmodifiableList(this.extensionReceiverAnnotation_);
                    this.bitField0_ &= -524289;
                }
                property.extensionReceiverAnnotation_ = this.extensionReceiverAnnotation_;
                if ((this.bitField0_ & 1048576) == 1048576) {
                    this.backingFieldAnnotation_ = Collections.unmodifiableList(this.backingFieldAnnotation_);
                    this.bitField0_ &= -1048577;
                }
                property.backingFieldAnnotation_ = this.backingFieldAnnotation_;
                if ((this.bitField0_ & 2097152) == 2097152) {
                    this.delegateFieldAnnotation_ = Collections.unmodifiableList(this.delegateFieldAnnotation_);
                    this.bitField0_ &= -2097153;
                }
                property.delegateFieldAnnotation_ = this.delegateFieldAnnotation_;
                if ((i2 & 4194304) == 4194304) {
                    i3 |= Barcode.UPC_E;
                }
                property.getterContract_ = this.getterContract_;
                if ((i2 & 8388608) == 8388608) {
                    i3 |= 2048;
                }
                property.setterContract_ = this.setterContract_;
                property.bitField0_ = i3;
                return property;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Annotation getAnnotation(int i2) {
                return this.annotation_.get(i2);
            }

            public int getAnnotationCount() {
                return this.annotation_.size();
            }

            public Annotation getBackingFieldAnnotation(int i2) {
                return this.backingFieldAnnotation_.get(i2);
            }

            public int getBackingFieldAnnotationCount() {
                return this.backingFieldAnnotation_.size();
            }

            public CompilerPluginData getCompilerPluginData(int i2) {
                return this.compilerPluginData_.get(i2);
            }

            public int getCompilerPluginDataCount() {
                return this.compilerPluginData_.size();
            }

            public ValueParameter getContextParameter(int i2) {
                return this.contextParameter_.get(i2);
            }

            public int getContextParameterCount() {
                return this.contextParameter_.size();
            }

            public Type getContextReceiverType(int i2) {
                return this.contextReceiverType_.get(i2);
            }

            public int getContextReceiverTypeCount() {
                return this.contextReceiverType_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Property getDefaultInstanceForType() {
                return Property.getDefaultInstance();
            }

            public Annotation getDelegateFieldAnnotation(int i2) {
                return this.delegateFieldAnnotation_.get(i2);
            }

            public int getDelegateFieldAnnotationCount() {
                return this.delegateFieldAnnotation_.size();
            }

            public Annotation getExtensionReceiverAnnotation(int i2) {
                return this.extensionReceiverAnnotation_.get(i2);
            }

            public int getExtensionReceiverAnnotationCount() {
                return this.extensionReceiverAnnotation_.size();
            }

            public Annotation getGetterAnnotation(int i2) {
                return this.getterAnnotation_.get(i2);
            }

            public int getGetterAnnotationCount() {
                return this.getterAnnotation_.size();
            }

            public Contract getGetterContract() {
                return this.getterContract_;
            }

            public Type getReceiverType() {
                return this.receiverType_;
            }

            public Type getReturnType() {
                return this.returnType_;
            }

            public Annotation getSetterAnnotation(int i2) {
                return this.setterAnnotation_.get(i2);
            }

            public int getSetterAnnotationCount() {
                return this.setterAnnotation_.size();
            }

            public Contract getSetterContract() {
                return this.setterContract_;
            }

            public ValueParameter getSetterValueParameter() {
                return this.setterValueParameter_;
            }

            public TypeParameter getTypeParameter(int i2) {
                return this.typeParameter_.get(i2);
            }

            public int getTypeParameterCount() {
                return this.typeParameter_.size();
            }

            public boolean hasGetterContract() {
                return (this.bitField0_ & 4194304) == 4194304;
            }

            public boolean hasName() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasReceiverType() {
                return (this.bitField0_ & 64) == 64;
            }

            public boolean hasReturnType() {
                return (this.bitField0_ & 8) == 8;
            }

            public boolean hasSetterContract() {
                return (this.bitField0_ & 8388608) == 8388608;
            }

            public boolean hasSetterValueParameter() {
                return (this.bitField0_ & 2048) == 2048;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                if (!hasName()) {
                    return false;
                }
                if (hasReturnType() && !getReturnType().isInitialized()) {
                    return false;
                }
                for (int i2 = 0; i2 < getTypeParameterCount(); i2++) {
                    if (!getTypeParameter(i2).isInitialized()) {
                        return false;
                    }
                }
                if (hasReceiverType() && !getReceiverType().isInitialized()) {
                    return false;
                }
                for (int i3 = 0; i3 < getContextReceiverTypeCount(); i3++) {
                    if (!getContextReceiverType(i3).isInitialized()) {
                        return false;
                    }
                }
                for (int i4 = 0; i4 < getContextParameterCount(); i4++) {
                    if (!getContextParameter(i4).isInitialized()) {
                        return false;
                    }
                }
                if (hasSetterValueParameter() && !getSetterValueParameter().isInitialized()) {
                    return false;
                }
                for (int i5 = 0; i5 < getCompilerPluginDataCount(); i5++) {
                    if (!getCompilerPluginData(i5).isInitialized()) {
                        return false;
                    }
                }
                for (int i6 = 0; i6 < getAnnotationCount(); i6++) {
                    if (!getAnnotation(i6).isInitialized()) {
                        return false;
                    }
                }
                for (int i7 = 0; i7 < getGetterAnnotationCount(); i7++) {
                    if (!getGetterAnnotation(i7).isInitialized()) {
                        return false;
                    }
                }
                for (int i8 = 0; i8 < getSetterAnnotationCount(); i8++) {
                    if (!getSetterAnnotation(i8).isInitialized()) {
                        return false;
                    }
                }
                for (int i9 = 0; i9 < getExtensionReceiverAnnotationCount(); i9++) {
                    if (!getExtensionReceiverAnnotation(i9).isInitialized()) {
                        return false;
                    }
                }
                for (int i10 = 0; i10 < getBackingFieldAnnotationCount(); i10++) {
                    if (!getBackingFieldAnnotation(i10).isInitialized()) {
                        return false;
                    }
                }
                for (int i11 = 0; i11 < getDelegateFieldAnnotationCount(); i11++) {
                    if (!getDelegateFieldAnnotation(i11).isInitialized()) {
                        return false;
                    }
                }
                if (!hasGetterContract() || getGetterContract().isInitialized()) {
                    return (!hasSetterContract() || getSetterContract().isInitialized()) && extensionsAreInitialized();
                }
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(Property property) {
                if (property != Property.getDefaultInstance()) {
                    if (property.hasFlags()) {
                        setFlags(property.getFlags());
                    }
                    if (property.hasOldFlags()) {
                        setOldFlags(property.getOldFlags());
                    }
                    if (property.hasName()) {
                        setName(property.getName());
                    }
                    if (property.hasReturnType()) {
                        mergeReturnType(property.getReturnType());
                    }
                    if (property.hasReturnTypeId()) {
                        setReturnTypeId(property.getReturnTypeId());
                    }
                    if (!property.typeParameter_.isEmpty()) {
                        if (this.typeParameter_.isEmpty()) {
                            this.typeParameter_ = property.typeParameter_;
                            this.bitField0_ &= -33;
                        } else {
                            ensureTypeParameterIsMutable();
                            this.typeParameter_.addAll(property.typeParameter_);
                        }
                    }
                    if (property.hasReceiverType()) {
                        mergeReceiverType(property.getReceiverType());
                    }
                    if (property.hasReceiverTypeId()) {
                        setReceiverTypeId(property.getReceiverTypeId());
                    }
                    if (!property.contextReceiverType_.isEmpty()) {
                        if (this.contextReceiverType_.isEmpty()) {
                            this.contextReceiverType_ = property.contextReceiverType_;
                            this.bitField0_ &= -257;
                        } else {
                            ensureContextReceiverTypeIsMutable();
                            this.contextReceiverType_.addAll(property.contextReceiverType_);
                        }
                    }
                    if (!property.contextReceiverTypeId_.isEmpty()) {
                        if (this.contextReceiverTypeId_.isEmpty()) {
                            this.contextReceiverTypeId_ = property.contextReceiverTypeId_;
                            this.bitField0_ &= -513;
                        } else {
                            ensureContextReceiverTypeIdIsMutable();
                            this.contextReceiverTypeId_.addAll(property.contextReceiverTypeId_);
                        }
                    }
                    if (!property.contextParameter_.isEmpty()) {
                        if (this.contextParameter_.isEmpty()) {
                            this.contextParameter_ = property.contextParameter_;
                            this.bitField0_ &= -1025;
                        } else {
                            ensureContextParameterIsMutable();
                            this.contextParameter_.addAll(property.contextParameter_);
                        }
                    }
                    if (property.hasSetterValueParameter()) {
                        mergeSetterValueParameter(property.getSetterValueParameter());
                    }
                    if (property.hasGetterFlags()) {
                        setGetterFlags(property.getGetterFlags());
                    }
                    if (property.hasSetterFlags()) {
                        setSetterFlags(property.getSetterFlags());
                    }
                    if (!property.versionRequirement_.isEmpty()) {
                        if (this.versionRequirement_.isEmpty()) {
                            this.versionRequirement_ = property.versionRequirement_;
                            this.bitField0_ &= -16385;
                        } else {
                            ensureVersionRequirementIsMutable();
                            this.versionRequirement_.addAll(property.versionRequirement_);
                        }
                    }
                    if (!property.compilerPluginData_.isEmpty()) {
                        if (this.compilerPluginData_.isEmpty()) {
                            this.compilerPluginData_ = property.compilerPluginData_;
                            this.bitField0_ &= -32769;
                        } else {
                            ensureCompilerPluginDataIsMutable();
                            this.compilerPluginData_.addAll(property.compilerPluginData_);
                        }
                    }
                    if (!property.annotation_.isEmpty()) {
                        if (this.annotation_.isEmpty()) {
                            this.annotation_ = property.annotation_;
                            this.bitField0_ &= -65537;
                        } else {
                            ensureAnnotationIsMutable();
                            this.annotation_.addAll(property.annotation_);
                        }
                    }
                    if (!property.getterAnnotation_.isEmpty()) {
                        if (this.getterAnnotation_.isEmpty()) {
                            this.getterAnnotation_ = property.getterAnnotation_;
                            this.bitField0_ &= -131073;
                        } else {
                            ensureGetterAnnotationIsMutable();
                            this.getterAnnotation_.addAll(property.getterAnnotation_);
                        }
                    }
                    if (!property.setterAnnotation_.isEmpty()) {
                        if (this.setterAnnotation_.isEmpty()) {
                            this.setterAnnotation_ = property.setterAnnotation_;
                            this.bitField0_ &= -262145;
                        } else {
                            ensureSetterAnnotationIsMutable();
                            this.setterAnnotation_.addAll(property.setterAnnotation_);
                        }
                    }
                    if (!property.extensionReceiverAnnotation_.isEmpty()) {
                        if (this.extensionReceiverAnnotation_.isEmpty()) {
                            this.extensionReceiverAnnotation_ = property.extensionReceiverAnnotation_;
                            this.bitField0_ &= -524289;
                        } else {
                            ensureExtensionReceiverAnnotationIsMutable();
                            this.extensionReceiverAnnotation_.addAll(property.extensionReceiverAnnotation_);
                        }
                    }
                    if (!property.backingFieldAnnotation_.isEmpty()) {
                        if (this.backingFieldAnnotation_.isEmpty()) {
                            this.backingFieldAnnotation_ = property.backingFieldAnnotation_;
                            this.bitField0_ &= -1048577;
                        } else {
                            ensureBackingFieldAnnotationIsMutable();
                            this.backingFieldAnnotation_.addAll(property.backingFieldAnnotation_);
                        }
                    }
                    if (!property.delegateFieldAnnotation_.isEmpty()) {
                        if (this.delegateFieldAnnotation_.isEmpty()) {
                            this.delegateFieldAnnotation_ = property.delegateFieldAnnotation_;
                            this.bitField0_ &= -2097153;
                        } else {
                            ensureDelegateFieldAnnotationIsMutable();
                            this.delegateFieldAnnotation_.addAll(property.delegateFieldAnnotation_);
                        }
                    }
                    if (property.hasGetterContract()) {
                        mergeGetterContract(property.getGetterContract());
                    }
                    if (property.hasSetterContract()) {
                        mergeSetterContract(property.getSetterContract());
                    }
                    mergeExtensionFields(property);
                    setUnknownFields(getUnknownFields().concat(property.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Property property;
                try {
                    try {
                        Property parsePartialFrom = Property.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        property = (Property) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (property != null) {
                                mergeFrom(property);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    property = null;
                    if (property != null) {
                    }
                    throw th;
                }
            }

            public Builder mergeGetterContract(Contract contract) {
                if ((this.bitField0_ & 4194304) == 4194304 && this.getterContract_ != Contract.getDefaultInstance()) {
                    contract = Contract.newBuilder(this.getterContract_).mergeFrom(contract).buildPartial();
                }
                this.getterContract_ = contract;
                this.bitField0_ |= 4194304;
                return this;
            }

            public Builder mergeReceiverType(Type type) {
                if ((this.bitField0_ & 64) == 64 && this.receiverType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.receiverType_).mergeFrom(type).buildPartial();
                }
                this.receiverType_ = type;
                this.bitField0_ |= 64;
                return this;
            }

            public Builder mergeReturnType(Type type) {
                if ((this.bitField0_ & 8) == 8 && this.returnType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.returnType_).mergeFrom(type).buildPartial();
                }
                this.returnType_ = type;
                this.bitField0_ |= 8;
                return this;
            }

            public Builder mergeSetterContract(Contract contract) {
                if ((this.bitField0_ & 8388608) == 8388608 && this.setterContract_ != Contract.getDefaultInstance()) {
                    contract = Contract.newBuilder(this.setterContract_).mergeFrom(contract).buildPartial();
                }
                this.setterContract_ = contract;
                this.bitField0_ |= 8388608;
                return this;
            }

            public Builder mergeSetterValueParameter(ValueParameter valueParameter) {
                if ((this.bitField0_ & 2048) == 2048 && this.setterValueParameter_ != ValueParameter.getDefaultInstance()) {
                    valueParameter = ValueParameter.newBuilder(this.setterValueParameter_).mergeFrom(valueParameter).buildPartial();
                }
                this.setterValueParameter_ = valueParameter;
                this.bitField0_ |= 2048;
                return this;
            }

            public Builder setFlags(int i2) {
                this.bitField0_ |= 1;
                this.flags_ = i2;
                return this;
            }

            public Builder setGetterFlags(int i2) {
                this.bitField0_ |= 4096;
                this.getterFlags_ = i2;
                return this;
            }

            public Builder setName(int i2) {
                this.bitField0_ |= 4;
                this.name_ = i2;
                return this;
            }

            public Builder setOldFlags(int i2) {
                this.bitField0_ |= 2;
                this.oldFlags_ = i2;
                return this;
            }

            public Builder setReceiverType(Type type) {
                type.getClass();
                this.receiverType_ = type;
                this.bitField0_ |= 64;
                return this;
            }

            public Builder setReceiverTypeId(int i2) {
                this.bitField0_ |= 128;
                this.receiverTypeId_ = i2;
                return this;
            }

            public Builder setReturnType(Type type) {
                type.getClass();
                this.returnType_ = type;
                this.bitField0_ |= 8;
                return this;
            }

            public Builder setReturnTypeId(int i2) {
                this.bitField0_ |= 16;
                this.returnTypeId_ = i2;
                return this;
            }

            public Builder setSetterFlags(int i2) {
                this.bitField0_ |= 8192;
                this.setterFlags_ = i2;
                return this;
            }

            public Builder setSetterValueParameter(ValueParameter valueParameter) {
                valueParameter.getClass();
                this.setterValueParameter_ = valueParameter;
                this.bitField0_ |= 2048;
                return this;
            }
        }

        static {
            Property property = new Property(true);
            defaultInstance = property;
            property.initFields();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0039. Please report as an issue. */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v5, types: [boolean] */
        /* JADX WARN: Type inference failed for: r7v11 */
        /* JADX WARN: Type inference failed for: r7v13 */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v17 */
        /* JADX WARN: Type inference failed for: r7v19 */
        /* JADX WARN: Type inference failed for: r7v22 */
        /* JADX WARN: Type inference failed for: r7v25 */
        /* JADX WARN: Type inference failed for: r7v27 */
        /* JADX WARN: Type inference failed for: r7v29 */
        /* JADX WARN: Type inference failed for: r7v31 */
        /* JADX WARN: Type inference failed for: r7v36 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX WARN: Type inference failed for: r7v9 */
        /* JADX WARN: Type inference failed for: r9v40, types: [kotlin.reflect.jvm.internal.impl.protobuf.MessageLite] */
        private Property(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            int i2;
            List list;
            int pushLimit;
            char c;
            Integer num;
            Parser parser;
            char c2;
            char c3;
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            boolean z = true;
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z2 = false;
            char c4 = 0;
            while (true) {
                boolean z3 = z;
                ?? r4 = 32768;
                try {
                    if (z2) {
                        if (((c4 == true ? 1 : 0) & 32) == 32) {
                            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                        }
                        if (((c4 == true ? 1 : 0) & Barcode.QR_CODE) == 256) {
                            this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                        }
                        if (((c4 == true ? 1 : 0) & 512) == 512) {
                            this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                        }
                        if (((c4 == true ? 1 : 0) & 65536) == 65536) {
                            this.annotation_ = Collections.unmodifiableList(this.annotation_);
                        }
                        if (((c4 == true ? 1 : 0) & 131072) == 131072) {
                            this.getterAnnotation_ = Collections.unmodifiableList(this.getterAnnotation_);
                        }
                        if (((c4 == true ? 1 : 0) & 262144) == 262144) {
                            this.setterAnnotation_ = Collections.unmodifiableList(this.setterAnnotation_);
                        }
                        if (((c4 == true ? 1 : 0) & Barcode.UPC_E) == 1024) {
                            this.contextParameter_ = Collections.unmodifiableList(this.contextParameter_);
                        }
                        if (((c4 == true ? 1 : 0) & IOUtil.DEFAULT_COPY_BUFFER_SIZE) == 16384) {
                            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                        }
                        if (((c4 == true ? 1 : 0) & 32768) == 32768) {
                            this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                        }
                        if (((c4 == true ? 1 : 0) & 524288) == 524288) {
                            this.extensionReceiverAnnotation_ = Collections.unmodifiableList(this.extensionReceiverAnnotation_);
                        }
                        if (((c4 == true ? 1 : 0) & 1048576) == 1048576) {
                            this.backingFieldAnnotation_ = Collections.unmodifiableList(this.backingFieldAnnotation_);
                        }
                        if (((c4 == true ? 1 : 0) & 2097152) == 2097152) {
                            this.delegateFieldAnnotation_ = Collections.unmodifiableList(this.delegateFieldAnnotation_);
                        }
                        try {
                            newInstance.flush();
                        } catch (IOException unused) {
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            return;
                        }
                    } else {
                        try {
                            try {
                                try {
                                    int readTag = codedInputStream.readTag();
                                    switch (readTag) {
                                        case 0:
                                            z2 = z3;
                                            z = z3;
                                            c4 = c4;
                                        case 8:
                                            this.bitField0_ |= 2;
                                            this.oldFlags_ = codedInputStream.readInt32();
                                            z = z3;
                                            c4 = c4;
                                        case 16:
                                            this.bitField0_ |= 4;
                                            this.name_ = codedInputStream.readInt32();
                                            z = z3;
                                            c4 = c4;
                                        case 26:
                                            i2 = 8;
                                            Type.Builder builder = (this.bitField0_ & 8) == 8 ? this.returnType_.toBuilder() : null;
                                            Type type = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                            this.returnType_ = type;
                                            if (builder != null) {
                                                builder.mergeFrom(type);
                                                this.returnType_ = builder.buildPartial();
                                            }
                                            this.bitField0_ |= i2;
                                            z = z3;
                                            c4 = c4;
                                        case 34:
                                            int i3 = (c4 == true ? 1 : 0) & 32;
                                            char c5 = c4;
                                            if (i3 != 32) {
                                                this.typeParameter_ = new ArrayList();
                                                c5 = (c4 == true ? 1 : 0) | ' ';
                                            }
                                            list = this.typeParameter_;
                                            c2 = c5;
                                            parser = TypeParameter.PARSER;
                                            c4 = c2;
                                            num = codedInputStream.readMessage((Parser<Integer>) parser, extensionRegistryLite);
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case 42:
                                            Type.Builder builder2 = (this.bitField0_ & 32) == 32 ? this.receiverType_.toBuilder() : null;
                                            Type type2 = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                            this.receiverType_ = type2;
                                            if (builder2 != null) {
                                                builder2.mergeFrom(type2);
                                                this.receiverType_ = builder2.buildPartial();
                                            }
                                            this.bitField0_ |= 32;
                                            z = z3;
                                            c4 = c4;
                                        case 50:
                                            i2 = 128;
                                            ValueParameter.Builder builder3 = (this.bitField0_ & 128) == 128 ? this.setterValueParameter_.toBuilder() : null;
                                            ValueParameter valueParameter = (ValueParameter) codedInputStream.readMessage(ValueParameter.PARSER, extensionRegistryLite);
                                            this.setterValueParameter_ = valueParameter;
                                            if (builder3 != null) {
                                                builder3.mergeFrom(valueParameter);
                                                this.setterValueParameter_ = builder3.buildPartial();
                                            }
                                            this.bitField0_ |= i2;
                                            z = z3;
                                            c4 = c4;
                                        case 56:
                                            this.bitField0_ |= Barcode.QR_CODE;
                                            this.getterFlags_ = codedInputStream.readInt32();
                                            z = z3;
                                            c4 = c4;
                                        case 64:
                                            this.bitField0_ |= 512;
                                            this.setterFlags_ = codedInputStream.readInt32();
                                            z = z3;
                                            c4 = c4;
                                        case 72:
                                            this.bitField0_ |= 16;
                                            this.returnTypeId_ = codedInputStream.readInt32();
                                            z = z3;
                                            c4 = c4;
                                        case 80:
                                            this.bitField0_ |= 64;
                                            this.receiverTypeId_ = codedInputStream.readInt32();
                                            z = z3;
                                            c4 = c4;
                                        case 88:
                                            this.bitField0_ |= 1;
                                            this.flags_ = codedInputStream.readInt32();
                                            z = z3;
                                            c4 = c4;
                                        case 98:
                                            int i4 = (c4 == true ? 1 : 0) & Barcode.QR_CODE;
                                            char c6 = c4;
                                            if (i4 != 256) {
                                                this.contextReceiverType_ = new ArrayList();
                                                c6 = (c4 == true ? 1 : 0) | 256;
                                            }
                                            list = this.contextReceiverType_;
                                            c2 = c6;
                                            parser = Type.PARSER;
                                            c4 = c2;
                                            num = codedInputStream.readMessage((Parser<Integer>) parser, extensionRegistryLite);
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case 104:
                                            int i5 = (c4 == true ? 1 : 0) & 512;
                                            char c7 = c4;
                                            if (i5 != 512) {
                                                this.contextReceiverTypeId_ = new ArrayList();
                                                c7 = (c4 == true ? 1 : 0) | 512;
                                            }
                                            list = this.contextReceiverTypeId_;
                                            c = c7;
                                            c4 = c;
                                            num = Integer.valueOf(codedInputStream.readInt32());
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case 106:
                                            pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                            int i6 = (c4 == true ? 1 : 0) & 512;
                                            c4 = c4;
                                            if (i6 != 512) {
                                                c4 = c4;
                                                if (codedInputStream.getBytesUntilLimit() > 0) {
                                                    this.contextReceiverTypeId_ = new ArrayList();
                                                    c4 = (c4 == true ? 1 : 0) | 512;
                                                }
                                            }
                                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                                this.contextReceiverTypeId_.add(Integer.valueOf(codedInputStream.readInt32()));
                                            }
                                            codedInputStream.popLimit(pushLimit);
                                            z = z3;
                                            c4 = c4;
                                        case R.styleable.AppCompatTheme_tooltipForegroundColor /* 114 */:
                                            int i7 = (c4 == true ? 1 : 0) & 65536;
                                            char c8 = c4;
                                            if (i7 != 65536) {
                                                this.annotation_ = new ArrayList();
                                                c8 = (c4 == true ? 1 : 0) | 0;
                                            }
                                            list = this.annotation_;
                                            c3 = c8;
                                            c2 = c3;
                                            parser = Annotation.PARSER;
                                            c4 = c2;
                                            num = codedInputStream.readMessage((Parser<Integer>) parser, extensionRegistryLite);
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                                            int i8 = (c4 == true ? 1 : 0) & 131072;
                                            char c9 = c4;
                                            if (i8 != 131072) {
                                                this.getterAnnotation_ = new ArrayList();
                                                c9 = (c4 == true ? 1 : 0) | 0;
                                            }
                                            list = this.getterAnnotation_;
                                            c3 = c9;
                                            c2 = c3;
                                            parser = Annotation.PARSER;
                                            c4 = c2;
                                            num = codedInputStream.readMessage((Parser<Integer>) parser, extensionRegistryLite);
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case 130:
                                            int i9 = (c4 == true ? 1 : 0) & 262144;
                                            char c10 = c4;
                                            if (i9 != 262144) {
                                                this.setterAnnotation_ = new ArrayList();
                                                c10 = (c4 == true ? 1 : 0) | 0;
                                            }
                                            list = this.setterAnnotation_;
                                            c3 = c10;
                                            c2 = c3;
                                            parser = Annotation.PARSER;
                                            c4 = c2;
                                            num = codedInputStream.readMessage((Parser<Integer>) parser, extensionRegistryLite);
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case 138:
                                            int i10 = (c4 == true ? 1 : 0) & Barcode.UPC_E;
                                            char c11 = c4;
                                            if (i10 != 1024) {
                                                this.contextParameter_ = new ArrayList();
                                                c11 = (c4 == true ? 1 : 0) | 1024;
                                            }
                                            list = this.contextParameter_;
                                            c2 = c11;
                                            parser = ValueParameter.PARSER;
                                            c4 = c2;
                                            num = codedInputStream.readMessage((Parser<Integer>) parser, extensionRegistryLite);
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case 248:
                                            int i11 = (c4 == true ? 1 : 0) & IOUtil.DEFAULT_COPY_BUFFER_SIZE;
                                            char c12 = c4;
                                            if (i11 != 16384) {
                                                this.versionRequirement_ = new ArrayList();
                                                c12 = (c4 == true ? 1 : 0) | 16384;
                                            }
                                            list = this.versionRequirement_;
                                            c = c12;
                                            c4 = c;
                                            num = Integer.valueOf(codedInputStream.readInt32());
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case m31.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                            pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                            int i12 = (c4 == true ? 1 : 0) & IOUtil.DEFAULT_COPY_BUFFER_SIZE;
                                            c4 = c4;
                                            if (i12 != 16384) {
                                                c4 = c4;
                                                if (codedInputStream.getBytesUntilLimit() > 0) {
                                                    this.versionRequirement_ = new ArrayList();
                                                    c4 = (c4 == true ? 1 : 0) | 16384;
                                                }
                                            }
                                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                                this.versionRequirement_.add(Integer.valueOf(codedInputStream.readInt32()));
                                            }
                                            codedInputStream.popLimit(pushLimit);
                                            z = z3;
                                            c4 = c4;
                                        case 258:
                                            int i13 = (c4 == true ? 1 : 0) & 32768;
                                            char c13 = c4;
                                            if (i13 != 32768) {
                                                this.compilerPluginData_ = new ArrayList();
                                                c13 = (c4 == true ? 1 : 0) | 32768;
                                            }
                                            list = this.compilerPluginData_;
                                            c2 = c13;
                                            parser = CompilerPluginData.PARSER;
                                            c4 = c2;
                                            num = codedInputStream.readMessage((Parser<Integer>) parser, extensionRegistryLite);
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case 266:
                                            int i14 = (c4 == true ? 1 : 0) & 524288;
                                            char c14 = c4;
                                            if (i14 != 524288) {
                                                this.extensionReceiverAnnotation_ = new ArrayList();
                                                c14 = (c4 == true ? 1 : 0) | 0;
                                            }
                                            list = this.extensionReceiverAnnotation_;
                                            c3 = c14;
                                            c2 = c3;
                                            parser = Annotation.PARSER;
                                            c4 = c2;
                                            num = codedInputStream.readMessage((Parser<Integer>) parser, extensionRegistryLite);
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case 274:
                                            int i15 = (c4 == true ? 1 : 0) & 1048576;
                                            char c15 = c4;
                                            if (i15 != 1048576) {
                                                this.backingFieldAnnotation_ = new ArrayList();
                                                c15 = (c4 == true ? 1 : 0) | 0;
                                            }
                                            list = this.backingFieldAnnotation_;
                                            c3 = c15;
                                            c2 = c3;
                                            parser = Annotation.PARSER;
                                            c4 = c2;
                                            num = codedInputStream.readMessage((Parser<Integer>) parser, extensionRegistryLite);
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case 282:
                                            int i16 = (c4 == true ? 1 : 0) & 2097152;
                                            char c16 = c4;
                                            if (i16 != 2097152) {
                                                this.delegateFieldAnnotation_ = new ArrayList();
                                                c16 = (c4 == true ? 1 : 0) | 0;
                                            }
                                            list = this.delegateFieldAnnotation_;
                                            c3 = c16;
                                            c2 = c3;
                                            parser = Annotation.PARSER;
                                            c4 = c2;
                                            num = codedInputStream.readMessage((Parser<Integer>) parser, extensionRegistryLite);
                                            list.add(num);
                                            z = z3;
                                            c4 = c4;
                                        case 322:
                                            Contract.Builder builder4 = (this.bitField0_ & Barcode.UPC_E) == 1024 ? this.getterContract_.toBuilder() : null;
                                            Contract contract = (Contract) codedInputStream.readMessage(Contract.PARSER, extensionRegistryLite);
                                            this.getterContract_ = contract;
                                            if (builder4 != null) {
                                                builder4.mergeFrom(contract);
                                                this.getterContract_ = builder4.buildPartial();
                                            }
                                            this.bitField0_ |= Barcode.UPC_E;
                                            z = z3;
                                            c4 = c4;
                                        case 330:
                                            Contract.Builder builder5 = (this.bitField0_ & 2048) == 2048 ? this.setterContract_.toBuilder() : null;
                                            Contract contract2 = (Contract) codedInputStream.readMessage(Contract.PARSER, extensionRegistryLite);
                                            this.setterContract_ = contract2;
                                            if (builder5 != null) {
                                                builder5.mergeFrom(contract2);
                                                this.setterContract_ = builder5.buildPartial();
                                            }
                                            this.bitField0_ |= 2048;
                                            z = z3;
                                            c4 = c4;
                                        default:
                                            r4 = parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag);
                                            if (r4 == 0) {
                                                z2 = z3;
                                                z = z3;
                                                c4 = c4;
                                            } else {
                                                z = z3;
                                                c4 = c4;
                                            }
                                    }
                                } catch (Throwable th) {
                                    if (((c4 == true ? 1 : 0) & 32) == 32) {
                                        this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                                    }
                                    if (((c4 == true ? 1 : 0) & Barcode.QR_CODE) == 256) {
                                        this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
                                    }
                                    if (((c4 == true ? 1 : 0) & 512) == 512) {
                                        this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
                                    }
                                    if (((c4 == true ? 1 : 0) & 65536) == 65536) {
                                        this.annotation_ = Collections.unmodifiableList(this.annotation_);
                                    }
                                    if (((c4 == true ? 1 : 0) & 131072) == 131072) {
                                        this.getterAnnotation_ = Collections.unmodifiableList(this.getterAnnotation_);
                                    }
                                    if (((c4 == true ? 1 : 0) & 262144) == 262144) {
                                        this.setterAnnotation_ = Collections.unmodifiableList(this.setterAnnotation_);
                                    }
                                    if (((c4 == true ? 1 : 0) & Barcode.UPC_E) == 1024) {
                                        this.contextParameter_ = Collections.unmodifiableList(this.contextParameter_);
                                    }
                                    if (((c4 == true ? 1 : 0) & IOUtil.DEFAULT_COPY_BUFFER_SIZE) == 16384) {
                                        this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                                    }
                                    if (((c4 == true ? 1 : 0) & r4) == r4) {
                                        this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                                    }
                                    if (((c4 == true ? 1 : 0) & 524288) == 524288) {
                                        this.extensionReceiverAnnotation_ = Collections.unmodifiableList(this.extensionReceiverAnnotation_);
                                    }
                                    if (((c4 == true ? 1 : 0) & 1048576) == 1048576) {
                                        this.backingFieldAnnotation_ = Collections.unmodifiableList(this.backingFieldAnnotation_);
                                    }
                                    if (((c4 == true ? 1 : 0) & 2097152) == 2097152) {
                                        this.delegateFieldAnnotation_ = Collections.unmodifiableList(this.delegateFieldAnnotation_);
                                    }
                                    try {
                                        newInstance.flush();
                                    } catch (IOException unused2) {
                                    }
                                    this.unknownFields = newOutput.toByteString();
                                    makeExtensionsImmutable();
                                    throw th;
                                }
                            } catch (IOException e) {
                                throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            throw e2.setUnfinishedMessage(this);
                        }
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
        }

        private Property(GeneratedMessageLite.ExtendableBuilder<Property, ?> extendableBuilder) {
            super(extendableBuilder);
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private Property(boolean z) {
            this.contextReceiverTypeIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Property getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.flags_ = 518;
            this.oldFlags_ = 2054;
            this.name_ = 0;
            this.returnType_ = Type.getDefaultInstance();
            this.returnTypeId_ = 0;
            List list = Collections.EMPTY_LIST;
            this.typeParameter_ = list;
            this.receiverType_ = Type.getDefaultInstance();
            this.receiverTypeId_ = 0;
            this.contextReceiverType_ = list;
            this.contextReceiverTypeId_ = list;
            this.contextParameter_ = list;
            this.setterValueParameter_ = ValueParameter.getDefaultInstance();
            this.getterFlags_ = 0;
            this.setterFlags_ = 0;
            this.versionRequirement_ = list;
            this.compilerPluginData_ = list;
            this.annotation_ = list;
            this.getterAnnotation_ = list;
            this.setterAnnotation_ = list;
            this.extensionReceiverAnnotation_ = list;
            this.backingFieldAnnotation_ = list;
            this.delegateFieldAnnotation_ = list;
            this.getterContract_ = Contract.getDefaultInstance();
            this.setterContract_ = Contract.getDefaultInstance();
        }

        public static Builder newBuilder() {
            return Builder.access$16700();
        }

        public static Builder newBuilder(Property property) {
            return newBuilder().mergeFrom(property);
        }

        public Annotation getAnnotation(int i2) {
            return this.annotation_.get(i2);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        public Annotation getBackingFieldAnnotation(int i2) {
            return this.backingFieldAnnotation_.get(i2);
        }

        public int getBackingFieldAnnotationCount() {
            return this.backingFieldAnnotation_.size();
        }

        public List<Annotation> getBackingFieldAnnotationList() {
            return this.backingFieldAnnotation_;
        }

        public CompilerPluginData getCompilerPluginData(int i2) {
            return this.compilerPluginData_.get(i2);
        }

        public int getCompilerPluginDataCount() {
            return this.compilerPluginData_.size();
        }

        public ValueParameter getContextParameter(int i2) {
            return this.contextParameter_.get(i2);
        }

        public int getContextParameterCount() {
            return this.contextParameter_.size();
        }

        public List<ValueParameter> getContextParameterList() {
            return this.contextParameter_;
        }

        public Type getContextReceiverType(int i2) {
            return this.contextReceiverType_.get(i2);
        }

        public int getContextReceiverTypeCount() {
            return this.contextReceiverType_.size();
        }

        public List<Integer> getContextReceiverTypeIdList() {
            return this.contextReceiverTypeId_;
        }

        public List<Type> getContextReceiverTypeList() {
            return this.contextReceiverType_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public Property getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Annotation getDelegateFieldAnnotation(int i2) {
            return this.delegateFieldAnnotation_.get(i2);
        }

        public int getDelegateFieldAnnotationCount() {
            return this.delegateFieldAnnotation_.size();
        }

        public List<Annotation> getDelegateFieldAnnotationList() {
            return this.delegateFieldAnnotation_;
        }

        public Annotation getExtensionReceiverAnnotation(int i2) {
            return this.extensionReceiverAnnotation_.get(i2);
        }

        public int getExtensionReceiverAnnotationCount() {
            return this.extensionReceiverAnnotation_.size();
        }

        public List<Annotation> getExtensionReceiverAnnotationList() {
            return this.extensionReceiverAnnotation_;
        }

        public int getFlags() {
            return this.flags_;
        }

        public Annotation getGetterAnnotation(int i2) {
            return this.getterAnnotation_.get(i2);
        }

        public int getGetterAnnotationCount() {
            return this.getterAnnotation_.size();
        }

        public List<Annotation> getGetterAnnotationList() {
            return this.getterAnnotation_;
        }

        public Contract getGetterContract() {
            return this.getterContract_;
        }

        public int getGetterFlags() {
            return this.getterFlags_;
        }

        public int getName() {
            return this.name_;
        }

        public int getOldFlags() {
            return this.oldFlags_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Property> getParserForType() {
            return PARSER;
        }

        public Type getReceiverType() {
            return this.receiverType_;
        }

        public int getReceiverTypeId() {
            return this.receiverTypeId_;
        }

        public Type getReturnType() {
            return this.returnType_;
        }

        public int getReturnTypeId() {
            return this.returnTypeId_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 2) == 2 ? CodedOutputStream.computeInt32Size(1, this.oldFlags_) : 0;
            if ((this.bitField0_ & 4) == 4) {
                computeInt32Size += CodedOutputStream.computeInt32Size(2, this.name_);
            }
            if ((this.bitField0_ & 8) == 8) {
                computeInt32Size += CodedOutputStream.computeMessageSize(3, this.returnType_);
            }
            for (int i3 = 0; i3 < this.typeParameter_.size(); i3++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(4, this.typeParameter_.get(i3));
            }
            if ((this.bitField0_ & 32) == 32) {
                computeInt32Size += CodedOutputStream.computeMessageSize(5, this.receiverType_);
            }
            if ((this.bitField0_ & 128) == 128) {
                computeInt32Size += CodedOutputStream.computeMessageSize(6, this.setterValueParameter_);
            }
            if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                computeInt32Size += CodedOutputStream.computeInt32Size(7, this.getterFlags_);
            }
            if ((this.bitField0_ & 512) == 512) {
                computeInt32Size += CodedOutputStream.computeInt32Size(8, this.setterFlags_);
            }
            if ((this.bitField0_ & 16) == 16) {
                computeInt32Size += CodedOutputStream.computeInt32Size(9, this.returnTypeId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                computeInt32Size += CodedOutputStream.computeInt32Size(10, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 1) == 1) {
                computeInt32Size += CodedOutputStream.computeInt32Size(11, this.flags_);
            }
            for (int i4 = 0; i4 < this.contextReceiverType_.size(); i4++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(12, this.contextReceiverType_.get(i4));
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.contextReceiverTypeId_.size(); i6++) {
                i5 += CodedOutputStream.computeInt32SizeNoTag(this.contextReceiverTypeId_.get(i6).intValue());
            }
            int i7 = computeInt32Size + i5;
            if (!getContextReceiverTypeIdList().isEmpty()) {
                i7 = i7 + 1 + CodedOutputStream.computeInt32SizeNoTag(i5);
            }
            this.contextReceiverTypeIdMemoizedSerializedSize = i5;
            for (int i8 = 0; i8 < this.annotation_.size(); i8++) {
                i7 += CodedOutputStream.computeMessageSize(14, this.annotation_.get(i8));
            }
            for (int i9 = 0; i9 < this.getterAnnotation_.size(); i9++) {
                i7 += CodedOutputStream.computeMessageSize(15, this.getterAnnotation_.get(i9));
            }
            for (int i10 = 0; i10 < this.setterAnnotation_.size(); i10++) {
                i7 += CodedOutputStream.computeMessageSize(16, this.setterAnnotation_.get(i10));
            }
            for (int i11 = 0; i11 < this.contextParameter_.size(); i11++) {
                i7 += CodedOutputStream.computeMessageSize(17, this.contextParameter_.get(i11));
            }
            int i12 = 0;
            for (int i13 = 0; i13 < this.versionRequirement_.size(); i13++) {
                i12 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(i13).intValue());
            }
            int size = (getVersionRequirementList().size() << 1) + i7 + i12;
            for (int i14 = 0; i14 < this.compilerPluginData_.size(); i14++) {
                size += CodedOutputStream.computeMessageSize(32, this.compilerPluginData_.get(i14));
            }
            for (int i15 = 0; i15 < this.extensionReceiverAnnotation_.size(); i15++) {
                size += CodedOutputStream.computeMessageSize(33, this.extensionReceiverAnnotation_.get(i15));
            }
            for (int i16 = 0; i16 < this.backingFieldAnnotation_.size(); i16++) {
                size += CodedOutputStream.computeMessageSize(34, this.backingFieldAnnotation_.get(i16));
            }
            for (int i17 = 0; i17 < this.delegateFieldAnnotation_.size(); i17++) {
                size += CodedOutputStream.computeMessageSize(35, this.delegateFieldAnnotation_.get(i17));
            }
            if ((this.bitField0_ & Barcode.UPC_E) == 1024) {
                size += CodedOutputStream.computeMessageSize(40, this.getterContract_);
            }
            if ((this.bitField0_ & 2048) == 2048) {
                size += CodedOutputStream.computeMessageSize(41, this.setterContract_);
            }
            int extensionsSerializedSize = extensionsSerializedSize() + size + this.unknownFields.size();
            this.memoizedSerializedSize = extensionsSerializedSize;
            return extensionsSerializedSize;
        }

        public Annotation getSetterAnnotation(int i2) {
            return this.setterAnnotation_.get(i2);
        }

        public int getSetterAnnotationCount() {
            return this.setterAnnotation_.size();
        }

        public List<Annotation> getSetterAnnotationList() {
            return this.setterAnnotation_;
        }

        public Contract getSetterContract() {
            return this.setterContract_;
        }

        public int getSetterFlags() {
            return this.setterFlags_;
        }

        public ValueParameter getSetterValueParameter() {
            return this.setterValueParameter_;
        }

        public TypeParameter getTypeParameter(int i2) {
            return this.typeParameter_.get(i2);
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }

        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasGetterContract() {
            return (this.bitField0_ & Barcode.UPC_E) == 1024;
        }

        public boolean hasGetterFlags() {
            return (this.bitField0_ & Barcode.QR_CODE) == 256;
        }

        public boolean hasName() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasOldFlags() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasReceiverType() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasReceiverTypeId() {
            return (this.bitField0_ & 64) == 64;
        }

        public boolean hasReturnType() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasReturnTypeId() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasSetterContract() {
            return (this.bitField0_ & 2048) == 2048;
        }

        public boolean hasSetterFlags() {
            return (this.bitField0_ & 512) == 512;
        }

        public boolean hasSetterValueParameter() {
            return (this.bitField0_ & 128) == 128;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                if (hasName() && (!hasReturnType() || getReturnType().isInitialized())) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < getTypeParameterCount()) {
                            if (!getTypeParameter(i2).isInitialized()) {
                                break;
                            }
                            i2++;
                        } else if (!hasReceiverType() || getReceiverType().isInitialized()) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= getContextReceiverTypeCount()) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < getContextParameterCount()) {
                                            if (!getContextParameter(i4).isInitialized()) {
                                                break;
                                            }
                                            i4++;
                                        } else if (!hasSetterValueParameter() || getSetterValueParameter().isInitialized()) {
                                            int i5 = 0;
                                            while (true) {
                                                if (i5 >= getCompilerPluginDataCount()) {
                                                    int i6 = 0;
                                                    while (true) {
                                                        if (i6 >= getAnnotationCount()) {
                                                            int i7 = 0;
                                                            while (true) {
                                                                if (i7 >= getGetterAnnotationCount()) {
                                                                    int i8 = 0;
                                                                    while (true) {
                                                                        if (i8 >= getSetterAnnotationCount()) {
                                                                            int i9 = 0;
                                                                            while (true) {
                                                                                if (i9 >= getExtensionReceiverAnnotationCount()) {
                                                                                    int i10 = 0;
                                                                                    while (true) {
                                                                                        if (i10 >= getBackingFieldAnnotationCount()) {
                                                                                            int i11 = 0;
                                                                                            while (true) {
                                                                                                if (i11 < getDelegateFieldAnnotationCount()) {
                                                                                                    if (!getDelegateFieldAnnotation(i11).isInitialized()) {
                                                                                                        break;
                                                                                                    }
                                                                                                    i11++;
                                                                                                } else if ((!hasGetterContract() || getGetterContract().isInitialized()) && ((!hasSetterContract() || getSetterContract().isInitialized()) && extensionsAreInitialized())) {
                                                                                                    this.memoizedIsInitialized = (byte) 1;
                                                                                                    return true;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            if (!getBackingFieldAnnotation(i10).isInitialized()) {
                                                                                                break;
                                                                                            }
                                                                                            i10++;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    if (!getExtensionReceiverAnnotation(i9).isInitialized()) {
                                                                                        break;
                                                                                    }
                                                                                    i9++;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (!getSetterAnnotation(i8).isInitialized()) {
                                                                                break;
                                                                            }
                                                                            i8++;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (!getGetterAnnotation(i7).isInitialized()) {
                                                                        break;
                                                                    }
                                                                    i7++;
                                                                }
                                                            }
                                                        } else {
                                                            if (!getAnnotation(i6).isInitialized()) {
                                                                break;
                                                            }
                                                            i6++;
                                                        }
                                                    }
                                                } else {
                                                    if (!getCompilerPluginData(i5).isInitialized()) {
                                                        break;
                                                    }
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (!getContextReceiverType(i3).isInitialized()) {
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                }
                this.memoizedIsInitialized = (byte) 0;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeInt32(1, this.oldFlags_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeInt32(2, this.name_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeMessage(3, this.returnType_);
            }
            for (int i2 = 0; i2 < this.typeParameter_.size(); i2++) {
                codedOutputStream.writeMessage(4, this.typeParameter_.get(i2));
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.writeMessage(5, this.receiverType_);
            }
            if ((this.bitField0_ & 128) == 128) {
                codedOutputStream.writeMessage(6, this.setterValueParameter_);
            }
            if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                codedOutputStream.writeInt32(7, this.getterFlags_);
            }
            if ((this.bitField0_ & 512) == 512) {
                codedOutputStream.writeInt32(8, this.setterFlags_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.writeInt32(9, this.returnTypeId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                codedOutputStream.writeInt32(10, this.receiverTypeId_);
            }
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(11, this.flags_);
            }
            for (int i3 = 0; i3 < this.contextReceiverType_.size(); i3++) {
                codedOutputStream.writeMessage(12, this.contextReceiverType_.get(i3));
            }
            if (getContextReceiverTypeIdList().size() > 0) {
                codedOutputStream.writeRawVarint32(106);
                codedOutputStream.writeRawVarint32(this.contextReceiverTypeIdMemoizedSerializedSize);
            }
            for (int i4 = 0; i4 < this.contextReceiverTypeId_.size(); i4++) {
                codedOutputStream.writeInt32NoTag(this.contextReceiverTypeId_.get(i4).intValue());
            }
            for (int i5 = 0; i5 < this.annotation_.size(); i5++) {
                codedOutputStream.writeMessage(14, this.annotation_.get(i5));
            }
            for (int i6 = 0; i6 < this.getterAnnotation_.size(); i6++) {
                codedOutputStream.writeMessage(15, this.getterAnnotation_.get(i6));
            }
            for (int i7 = 0; i7 < this.setterAnnotation_.size(); i7++) {
                codedOutputStream.writeMessage(16, this.setterAnnotation_.get(i7));
            }
            for (int i8 = 0; i8 < this.contextParameter_.size(); i8++) {
                codedOutputStream.writeMessage(17, this.contextParameter_.get(i8));
            }
            for (int i9 = 0; i9 < this.versionRequirement_.size(); i9++) {
                codedOutputStream.writeInt32(31, this.versionRequirement_.get(i9).intValue());
            }
            for (int i10 = 0; i10 < this.compilerPluginData_.size(); i10++) {
                codedOutputStream.writeMessage(32, this.compilerPluginData_.get(i10));
            }
            for (int i11 = 0; i11 < this.extensionReceiverAnnotation_.size(); i11++) {
                codedOutputStream.writeMessage(33, this.extensionReceiverAnnotation_.get(i11));
            }
            for (int i12 = 0; i12 < this.backingFieldAnnotation_.size(); i12++) {
                codedOutputStream.writeMessage(34, this.backingFieldAnnotation_.get(i12));
            }
            for (int i13 = 0; i13 < this.delegateFieldAnnotation_.size(); i13++) {
                codedOutputStream.writeMessage(35, this.delegateFieldAnnotation_.get(i13));
            }
            if ((this.bitField0_ & Barcode.UPC_E) == 1024) {
                codedOutputStream.writeMessage(40, this.getterContract_);
            }
            if ((this.bitField0_ & 2048) == 2048) {
                codedOutputStream.writeMessage(41, this.setterContract_);
            }
            newExtensionWriter.writeUntil(19000, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface PropertyOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class QualifiedNameTable extends GeneratedMessageLite implements QualifiedNameTableOrBuilder {
        public static Parser<QualifiedNameTable> PARSER = new AbstractParser<QualifiedNameTable>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public QualifiedNameTable parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new QualifiedNameTable(codedInputStream, extensionRegistryLite);
            }
        };
        private static final QualifiedNameTable defaultInstance;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<QualifiedName> qualifiedName_;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<QualifiedNameTable, Builder> implements QualifiedNameTableOrBuilder {
            private int bitField0_;
            private List<QualifiedName> qualifiedName_ = Collections.EMPTY_LIST;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$1400() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureQualifiedNameIsMutable() {
                if ((this.bitField0_ & 1) != 1) {
                    this.qualifiedName_ = new ArrayList(this.qualifiedName_);
                    this.bitField0_ |= 1;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public QualifiedNameTable build() {
                QualifiedNameTable buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public QualifiedNameTable buildPartial() {
                QualifiedNameTable qualifiedNameTable = new QualifiedNameTable(this);
                if ((this.bitField0_ & 1) == 1) {
                    this.qualifiedName_ = Collections.unmodifiableList(this.qualifiedName_);
                    this.bitField0_ &= -2;
                }
                qualifiedNameTable.qualifiedName_ = this.qualifiedName_;
                return qualifiedNameTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public QualifiedNameTable getDefaultInstanceForType() {
                return QualifiedNameTable.getDefaultInstance();
            }

            public QualifiedName getQualifiedName(int i2) {
                return this.qualifiedName_.get(i2);
            }

            public int getQualifiedNameCount() {
                return this.qualifiedName_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                for (int i2 = 0; i2 < getQualifiedNameCount(); i2++) {
                    if (!getQualifiedName(i2).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(QualifiedNameTable qualifiedNameTable) {
                if (qualifiedNameTable != QualifiedNameTable.getDefaultInstance()) {
                    if (!qualifiedNameTable.qualifiedName_.isEmpty()) {
                        if (this.qualifiedName_.isEmpty()) {
                            this.qualifiedName_ = qualifiedNameTable.qualifiedName_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureQualifiedNameIsMutable();
                            this.qualifiedName_.addAll(qualifiedNameTable.qualifiedName_);
                        }
                    }
                    setUnknownFields(getUnknownFields().concat(qualifiedNameTable.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                QualifiedNameTable qualifiedNameTable;
                try {
                    try {
                        QualifiedNameTable parsePartialFrom = QualifiedNameTable.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        qualifiedNameTable = (QualifiedNameTable) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (qualifiedNameTable != null) {
                                mergeFrom(qualifiedNameTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    qualifiedNameTable = null;
                    if (qualifiedNameTable != null) {
                    }
                    throw th;
                }
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class QualifiedName extends GeneratedMessageLite implements QualifiedNameOrBuilder {
            public static Parser<QualifiedName> PARSER = new AbstractParser<QualifiedName>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                public QualifiedName parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new QualifiedName(codedInputStream, extensionRegistryLite);
                }
            };
            private static final QualifiedName defaultInstance;
            private int bitField0_;
            private Kind kind_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private int parentQualifiedName_;
            private int shortName_;
            private final ByteString unknownFields;

            /* compiled from: RBMods */
            /* loaded from: classes3.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<QualifiedName, Builder> implements QualifiedNameOrBuilder {
                private int bitField0_;
                private int shortName_;
                private int parentQualifiedName_ = -1;
                private Kind kind_ = Kind.PACKAGE;

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public static /* synthetic */ Builder access$700() {
                    return create();
                }

                private static Builder create() {
                    return new Builder();
                }

                private void maybeForceBuilderInitialization() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                public QualifiedName build() {
                    QualifiedName buildPartial = buildPartial();
                    if (buildPartial.isInitialized()) {
                        return buildPartial;
                    }
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                }

                public QualifiedName buildPartial() {
                    QualifiedName qualifiedName = new QualifiedName(this);
                    int i2 = this.bitField0_;
                    int i3 = (i2 & 1) != 1 ? 0 : 1;
                    qualifiedName.parentQualifiedName_ = this.parentQualifiedName_;
                    if ((i2 & 2) == 2) {
                        i3 |= 2;
                    }
                    qualifiedName.shortName_ = this.shortName_;
                    if ((i2 & 4) == 4) {
                        i3 |= 4;
                    }
                    qualifiedName.kind_ = this.kind_;
                    qualifiedName.bitField0_ = i3;
                    return qualifiedName;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                /* renamed from: clone */
                public Builder mo11011clone() {
                    return create().mergeFrom(buildPartial());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public QualifiedName getDefaultInstanceForType() {
                    return QualifiedName.getDefaultInstance();
                }

                public boolean hasShortName() {
                    return (this.bitField0_ & 2) == 2;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    return hasShortName();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                public Builder mergeFrom(QualifiedName qualifiedName) {
                    if (qualifiedName != QualifiedName.getDefaultInstance()) {
                        if (qualifiedName.hasParentQualifiedName()) {
                            setParentQualifiedName(qualifiedName.getParentQualifiedName());
                        }
                        if (qualifiedName.hasShortName()) {
                            setShortName(qualifiedName.getShortName());
                        }
                        if (qualifiedName.hasKind()) {
                            setKind(qualifiedName.getKind());
                        }
                        setUnknownFields(getUnknownFields().concat(qualifiedName.unknownFields));
                    }
                    return this;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    QualifiedName qualifiedName;
                    try {
                        try {
                            QualifiedName parsePartialFrom = QualifiedName.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (parsePartialFrom != null) {
                                mergeFrom(parsePartialFrom);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e) {
                            qualifiedName = (QualifiedName) e.getUnfinishedMessage();
                            try {
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                if (qualifiedName != null) {
                                    mergeFrom(qualifiedName);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        qualifiedName = null;
                        if (qualifiedName != null) {
                        }
                        throw th;
                    }
                }

                public Builder setKind(Kind kind) {
                    kind.getClass();
                    this.bitField0_ |= 4;
                    this.kind_ = kind;
                    return this;
                }

                public Builder setParentQualifiedName(int i2) {
                    this.bitField0_ |= 1;
                    this.parentQualifiedName_ = i2;
                    return this;
                }

                public Builder setShortName(int i2) {
                    this.bitField0_ |= 2;
                    this.shortName_ = i2;
                    return this;
                }
            }

            /* compiled from: RBMods */
            /* loaded from: classes3.dex */
            public enum Kind implements Internal.EnumLite {
                CLASS(0, 0),
                PACKAGE(1, 1),
                LOCAL(2, 2);

                private static Internal.EnumLiteMap<Kind> internalValueMap = new Internal.EnumLiteMap<Kind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.Kind.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    public Kind findValueByNumber(int i2) {
                        return Kind.valueOf(i2);
                    }
                };
                private final int value;

                Kind(int i2, int i3) {
                    this.value = i3;
                }

                public static Kind valueOf(int i2) {
                    if (i2 == 0) {
                        return CLASS;
                    }
                    if (i2 == 1) {
                        return PACKAGE;
                    }
                    if (i2 != 2) {
                        return null;
                    }
                    return LOCAL;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }
            }

            static {
                QualifiedName qualifiedName = new QualifiedName(true);
                defaultInstance = qualifiedName;
                qualifiedName.initFields();
            }

            private QualifiedName(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                initFields();
                ByteString.Output newOutput = ByteString.newOutput();
                CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            try {
                                int readTag = codedInputStream.readTag();
                                if (readTag != 0) {
                                    if (readTag == 8) {
                                        this.bitField0_ |= 1;
                                        this.parentQualifiedName_ = codedInputStream.readInt32();
                                    } else if (readTag == 16) {
                                        this.bitField0_ |= 2;
                                        this.shortName_ = codedInputStream.readInt32();
                                    } else if (readTag == 24) {
                                        int readEnum = codedInputStream.readEnum();
                                        Kind valueOf = Kind.valueOf(readEnum);
                                        if (valueOf == null) {
                                            newInstance.writeRawVarint32(readTag);
                                            newInstance.writeRawVarint32(readEnum);
                                        } else {
                                            this.bitField0_ |= 4;
                                            this.kind_ = valueOf;
                                        }
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                }
                                z = true;
                            } catch (Throwable th) {
                                try {
                                    newInstance.flush();
                                } catch (IOException unused) {
                                }
                                this.unknownFields = newOutput.toByteString();
                                makeExtensionsImmutable();
                                throw th;
                            }
                        } catch (InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th2) {
                        this.unknownFields = newOutput.toByteString();
                        throw th2;
                    }
                }
                try {
                    newInstance.flush();
                } catch (IOException unused2) {
                }
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }

            private QualifiedName(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }

            private QualifiedName(boolean z) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }

            public static QualifiedName getDefaultInstance() {
                return defaultInstance;
            }

            private void initFields() {
                this.parentQualifiedName_ = -1;
                this.shortName_ = 0;
                this.kind_ = Kind.PACKAGE;
            }

            public static Builder newBuilder() {
                return Builder.access$700();
            }

            public static Builder newBuilder(QualifiedName qualifiedName) {
                return newBuilder().mergeFrom(qualifiedName);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public QualifiedName getDefaultInstanceForType() {
                return defaultInstance;
            }

            public Kind getKind() {
                return this.kind_;
            }

            public int getParentQualifiedName() {
                return this.parentQualifiedName_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser<QualifiedName> getParserForType() {
                return PARSER;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSerializedSize;
                if (i2 != -1) {
                    return i2;
                }
                int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.parentQualifiedName_) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    computeInt32Size += CodedOutputStream.computeInt32Size(2, this.shortName_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    computeInt32Size += CodedOutputStream.computeEnumSize(3, this.kind_.getNumber());
                }
                int size = computeInt32Size + this.unknownFields.size();
                this.memoizedSerializedSize = size;
                return size;
            }

            public int getShortName() {
                return this.shortName_;
            }

            public boolean hasKind() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasParentQualifiedName() {
                return (this.bitField0_ & 1) == 1;
            }

            public boolean hasShortName() {
                return (this.bitField0_ & 2) == 2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b = this.memoizedIsInitialized;
                if (b == 1) {
                    return true;
                }
                if (b != 0) {
                    if (hasShortName()) {
                        this.memoizedIsInitialized = (byte) 1;
                        return true;
                    }
                    this.memoizedIsInitialized = (byte) 0;
                }
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Builder toBuilder() {
                return newBuilder(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) {
                getSerializedSize();
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.writeInt32(1, this.parentQualifiedName_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.writeInt32(2, this.shortName_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    codedOutputStream.writeEnum(3, this.kind_.getNumber());
                }
                codedOutputStream.writeRawBytes(this.unknownFields);
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public interface QualifiedNameOrBuilder extends MessageLiteOrBuilder {
        }

        static {
            QualifiedNameTable qualifiedNameTable = new QualifiedNameTable(true);
            defaultInstance = qualifiedNameTable;
            qualifiedNameTable.initFields();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private QualifiedNameTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            boolean z2 = false;
            while (!z) {
                try {
                    try {
                        try {
                            try {
                                int readTag = codedInputStream.readTag();
                                if (readTag != 0) {
                                    if (readTag == 10) {
                                        if (!z2) {
                                            this.qualifiedName_ = new ArrayList();
                                            z2 = true;
                                        }
                                        this.qualifiedName_.add(codedInputStream.readMessage(QualifiedName.PARSER, extensionRegistryLite));
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                }
                                z = true;
                            } catch (Throwable th) {
                                if (z2) {
                                    this.qualifiedName_ = Collections.unmodifiableList(this.qualifiedName_);
                                }
                                try {
                                    newInstance.flush();
                                } catch (IOException unused) {
                                }
                                this.unknownFields = newOutput.toByteString();
                                makeExtensionsImmutable();
                                throw th;
                            }
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (InvalidProtocolBufferException e2) {
                        throw e2.setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (z2) {
                this.qualifiedName_ = Collections.unmodifiableList(this.qualifiedName_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private QualifiedNameTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private QualifiedNameTable(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static QualifiedNameTable getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.qualifiedName_ = Collections.EMPTY_LIST;
        }

        public static Builder newBuilder() {
            return Builder.access$1400();
        }

        public static Builder newBuilder(QualifiedNameTable qualifiedNameTable) {
            return newBuilder().mergeFrom(qualifiedNameTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public QualifiedNameTable getDefaultInstanceForType() {
            return defaultInstance;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<QualifiedNameTable> getParserForType() {
            return PARSER;
        }

        public QualifiedName getQualifiedName(int i2) {
            return this.qualifiedName_.get(i2);
        }

        public int getQualifiedNameCount() {
            return this.qualifiedName_.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.qualifiedName_.size(); i4++) {
                i3 += CodedOutputStream.computeMessageSize(1, this.qualifiedName_.get(i4));
            }
            int size = this.unknownFields.size() + i3;
            this.memoizedSerializedSize = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                for (int i2 = 0; i2 < getQualifiedNameCount(); i2++) {
                    if (!getQualifiedName(i2).isInitialized()) {
                        this.memoizedIsInitialized = (byte) 0;
                    }
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i2 = 0; i2 < this.qualifiedName_.size(); i2++) {
                codedOutputStream.writeMessage(1, this.qualifiedName_.get(i2));
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface QualifiedNameTableOrBuilder extends MessageLiteOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public enum ReturnValueStatus implements Internal.EnumLite {
        UNSPECIFIED(0, 0),
        MUST_USE(1, 1),
        EXPLICITLY_IGNORABLE(2, 2);

        private static Internal.EnumLiteMap<ReturnValueStatus> internalValueMap = new Internal.EnumLiteMap<ReturnValueStatus>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ReturnValueStatus.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            public ReturnValueStatus findValueByNumber(int i2) {
                return ReturnValueStatus.valueOf(i2);
            }
        };
        private final int value;

        ReturnValueStatus(int i2, int i3) {
            this.value = i3;
        }

        public static ReturnValueStatus valueOf(int i2) {
            if (i2 == 0) {
                return UNSPECIFIED;
            }
            if (i2 == 1) {
                return MUST_USE;
            }
            if (i2 != 2) {
                return null;
            }
            return EXPLICITLY_IGNORABLE;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class StringTable extends GeneratedMessageLite implements StringTableOrBuilder {
        public static Parser<StringTable> PARSER = new AbstractParser<StringTable>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public StringTable parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new StringTable(codedInputStream, extensionRegistryLite);
            }
        };
        private static final StringTable defaultInstance;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private LazyStringList string_;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<StringTable, Builder> implements StringTableOrBuilder {
            private int bitField0_;
            private LazyStringList string_ = LazyStringArrayList.EMPTY;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$100() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureStringIsMutable() {
                if ((this.bitField0_ & 1) != 1) {
                    this.string_ = new LazyStringArrayList(this.string_);
                    this.bitField0_ |= 1;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public StringTable build() {
                StringTable buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public StringTable buildPartial() {
                StringTable stringTable = new StringTable(this);
                if ((this.bitField0_ & 1) == 1) {
                    this.string_ = this.string_.getUnmodifiableView();
                    this.bitField0_ &= -2;
                }
                stringTable.string_ = this.string_;
                return stringTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public StringTable getDefaultInstanceForType() {
                return StringTable.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(StringTable stringTable) {
                if (stringTable != StringTable.getDefaultInstance()) {
                    if (!stringTable.string_.isEmpty()) {
                        if (this.string_.isEmpty()) {
                            this.string_ = stringTable.string_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureStringIsMutable();
                            this.string_.addAll(stringTable.string_);
                        }
                    }
                    setUnknownFields(getUnknownFields().concat(stringTable.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                StringTable stringTable;
                try {
                    try {
                        StringTable parsePartialFrom = StringTable.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        stringTable = (StringTable) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (stringTable != null) {
                                mergeFrom(stringTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    stringTable = null;
                    if (stringTable != null) {
                    }
                    throw th;
                }
            }
        }

        static {
            StringTable stringTable = new StringTable(true);
            defaultInstance = stringTable;
            stringTable.initFields();
        }

        private StringTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            boolean z2 = false;
            while (!z) {
                try {
                    try {
                        try {
                            try {
                                int readTag = codedInputStream.readTag();
                                if (readTag != 0) {
                                    if (readTag == 10) {
                                        ByteString readBytes = codedInputStream.readBytes();
                                        if (!z2) {
                                            this.string_ = new LazyStringArrayList();
                                            z2 = true;
                                        }
                                        this.string_.add(readBytes);
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                }
                                z = true;
                            } catch (Throwable th) {
                                if (z2) {
                                    this.string_ = this.string_.getUnmodifiableView();
                                }
                                try {
                                    newInstance.flush();
                                } catch (IOException unused) {
                                }
                                this.unknownFields = newOutput.toByteString();
                                makeExtensionsImmutable();
                                throw th;
                            }
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (InvalidProtocolBufferException e2) {
                        throw e2.setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (z2) {
                this.string_ = this.string_.getUnmodifiableView();
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private StringTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private StringTable(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static StringTable getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.string_ = LazyStringArrayList.EMPTY;
        }

        public static Builder newBuilder() {
            return Builder.access$100();
        }

        public static Builder newBuilder(StringTable stringTable) {
            return newBuilder().mergeFrom(stringTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public StringTable getDefaultInstanceForType() {
            return defaultInstance;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<StringTable> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.string_.size(); i4++) {
                i3 += CodedOutputStream.computeBytesSizeNoTag(this.string_.getByteString(i4));
            }
            int size = getStringList().size() + i3 + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public String getString(int i2) {
            return this.string_.get(i2);
        }

        public ProtocolStringList getStringList() {
            return this.string_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i2 = 0; i2 < this.string_.size(); i2++) {
                codedOutputStream.writeBytes(1, this.string_.getByteString(i2));
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface StringTableOrBuilder extends MessageLiteOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Type extends GeneratedMessageLite.ExtendableMessage<Type> implements TypeOrBuilder {
        public static Parser<Type> PARSER = new AbstractParser<Type>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public Type parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new Type(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Type defaultInstance;
        private int abbreviatedTypeId_;
        private Type abbreviatedType_;
        private List<Annotation> annotation_;
        private List<Argument> argument_;
        private int bitField0_;
        private int className_;
        private int flags_;
        private int flexibleTypeCapabilitiesId_;
        private int flexibleUpperBoundId_;
        private Type flexibleUpperBound_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private boolean nullable_;
        private int outerTypeId_;
        private Type outerType_;
        private int typeAliasName_;
        private int typeParameterName_;
        private int typeParameter_;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {
            public static Parser<Argument> PARSER = new AbstractParser<Argument>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.1
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
                public Argument parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return new Argument(codedInputStream, extensionRegistryLite);
                }
            };
            private static final Argument defaultInstance;
            private int bitField0_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private Projection projection_;
            private int typeId_;
            private Type type_;
            private final ByteString unknownFields;

            /* compiled from: RBMods */
            /* loaded from: classes3.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {
                private int bitField0_;
                private int typeId_;
                private Projection projection_ = Projection.INV;
                private Type type_ = Type.getDefaultInstance();

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public static /* synthetic */ Builder access$5000() {
                    return create();
                }

                private static Builder create() {
                    return new Builder();
                }

                private void maybeForceBuilderInitialization() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                public Argument build() {
                    Argument buildPartial = buildPartial();
                    if (buildPartial.isInitialized()) {
                        return buildPartial;
                    }
                    throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                }

                public Argument buildPartial() {
                    Argument argument = new Argument(this);
                    int i2 = this.bitField0_;
                    int i3 = (i2 & 1) != 1 ? 0 : 1;
                    argument.projection_ = this.projection_;
                    if ((i2 & 2) == 2) {
                        i3 |= 2;
                    }
                    argument.type_ = this.type_;
                    if ((i2 & 4) == 4) {
                        i3 |= 4;
                    }
                    argument.typeId_ = this.typeId_;
                    argument.bitField0_ = i3;
                    return argument;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
                /* renamed from: clone */
                public Builder mo11011clone() {
                    return create().mergeFrom(buildPartial());
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public Argument getDefaultInstanceForType() {
                    return Argument.getDefaultInstance();
                }

                public Type getType() {
                    return this.type_;
                }

                public boolean hasType() {
                    return (this.bitField0_ & 2) == 2;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    return !hasType() || getType().isInitialized();
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
                public Builder mergeFrom(Argument argument) {
                    if (argument != Argument.getDefaultInstance()) {
                        if (argument.hasProjection()) {
                            setProjection(argument.getProjection());
                        }
                        if (argument.hasType()) {
                            mergeType(argument.getType());
                        }
                        if (argument.hasTypeId()) {
                            setTypeId(argument.getTypeId());
                        }
                        setUnknownFields(getUnknownFields().concat(argument.unknownFields));
                    }
                    return this;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    Argument argument;
                    try {
                        try {
                            Argument parsePartialFrom = Argument.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (parsePartialFrom != null) {
                                mergeFrom(parsePartialFrom);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e) {
                            argument = (Argument) e.getUnfinishedMessage();
                            try {
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                if (argument != null) {
                                    mergeFrom(argument);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        argument = null;
                        if (argument != null) {
                        }
                        throw th;
                    }
                }

                public Builder mergeType(Type type) {
                    if ((this.bitField0_ & 2) == 2 && this.type_ != Type.getDefaultInstance()) {
                        type = Type.newBuilder(this.type_).mergeFrom(type).buildPartial();
                    }
                    this.type_ = type;
                    this.bitField0_ |= 2;
                    return this;
                }

                public Builder setProjection(Projection projection) {
                    projection.getClass();
                    this.bitField0_ |= 1;
                    this.projection_ = projection;
                    return this;
                }

                public Builder setType(Type type) {
                    type.getClass();
                    this.type_ = type;
                    this.bitField0_ |= 2;
                    return this;
                }

                public Builder setTypeId(int i2) {
                    this.bitField0_ |= 4;
                    this.typeId_ = i2;
                    return this;
                }
            }

            /* compiled from: RBMods */
            /* loaded from: classes3.dex */
            public enum Projection implements Internal.EnumLite {
                IN(0, 0),
                OUT(1, 1),
                INV(2, 2),
                STAR(3, 3);

                private static Internal.EnumLiteMap<Projection> internalValueMap = new Internal.EnumLiteMap<Projection>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.Projection.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                    public Projection findValueByNumber(int i2) {
                        return Projection.valueOf(i2);
                    }
                };
                private final int value;

                Projection(int i2, int i3) {
                    this.value = i3;
                }

                public static Projection valueOf(int i2) {
                    if (i2 == 0) {
                        return IN;
                    }
                    if (i2 == 1) {
                        return OUT;
                    }
                    if (i2 == 2) {
                        return INV;
                    }
                    if (i2 != 3) {
                        return null;
                    }
                    return STAR;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
                public final int getNumber() {
                    return this.value;
                }
            }

            static {
                Argument argument = new Argument(true);
                defaultInstance = argument;
                argument.initFields();
            }

            private Argument(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                initFields();
                ByteString.Output newOutput = ByteString.newOutput();
                CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            try {
                                try {
                                    int readTag = codedInputStream.readTag();
                                    if (readTag != 0) {
                                        if (readTag == 8) {
                                            int readEnum = codedInputStream.readEnum();
                                            Projection valueOf = Projection.valueOf(readEnum);
                                            if (valueOf == null) {
                                                newInstance.writeRawVarint32(readTag);
                                                newInstance.writeRawVarint32(readEnum);
                                            } else {
                                                this.bitField0_ |= 1;
                                                this.projection_ = valueOf;
                                            }
                                        } else if (readTag == 18) {
                                            Builder builder = (this.bitField0_ & 2) == 2 ? this.type_.toBuilder() : null;
                                            Type type = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                            this.type_ = type;
                                            if (builder != null) {
                                                builder.mergeFrom(type);
                                                this.type_ = builder.buildPartial();
                                            }
                                            this.bitField0_ |= 2;
                                        } else if (readTag == 24) {
                                            this.bitField0_ |= 4;
                                            this.typeId_ = codedInputStream.readInt32();
                                        } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                        }
                                    }
                                    z = true;
                                } catch (Throwable th) {
                                    try {
                                        newInstance.flush();
                                    } catch (IOException unused) {
                                    }
                                    this.unknownFields = newOutput.toByteString();
                                    makeExtensionsImmutable();
                                    throw th;
                                }
                            } catch (IOException e) {
                                throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            throw e2.setUnfinishedMessage(this);
                        }
                    } catch (Throwable th2) {
                        this.unknownFields = newOutput.toByteString();
                        throw th2;
                    }
                }
                try {
                    newInstance.flush();
                } catch (IOException unused2) {
                }
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }

            private Argument(GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }

            private Argument(boolean z) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }

            public static Argument getDefaultInstance() {
                return defaultInstance;
            }

            private void initFields() {
                this.projection_ = Projection.INV;
                this.type_ = Type.getDefaultInstance();
                this.typeId_ = 0;
            }

            public static Builder newBuilder() {
                return Builder.access$5000();
            }

            public static Builder newBuilder(Argument argument) {
                return newBuilder().mergeFrom(argument);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Argument getDefaultInstanceForType() {
                return defaultInstance;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Parser<Argument> getParserForType() {
                return PARSER;
            }

            public Projection getProjection() {
                return this.projection_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSerializedSize;
                if (i2 != -1) {
                    return i2;
                }
                int computeEnumSize = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeEnumSize(1, this.projection_.getNumber()) : 0;
                if ((this.bitField0_ & 2) == 2) {
                    computeEnumSize += CodedOutputStream.computeMessageSize(2, this.type_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    computeEnumSize += CodedOutputStream.computeInt32Size(3, this.typeId_);
                }
                int size = computeEnumSize + this.unknownFields.size();
                this.memoizedSerializedSize = size;
                return size;
            }

            public Type getType() {
                return this.type_;
            }

            public int getTypeId() {
                return this.typeId_;
            }

            public boolean hasProjection() {
                return (this.bitField0_ & 1) == 1;
            }

            public boolean hasType() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasTypeId() {
                return (this.bitField0_ & 4) == 4;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte b = this.memoizedIsInitialized;
                if (b == 1) {
                    return true;
                }
                if (b != 0) {
                    if (!hasType() || getType().isInitialized()) {
                        this.memoizedIsInitialized = (byte) 1;
                        return true;
                    }
                    this.memoizedIsInitialized = (byte) 0;
                }
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public Builder toBuilder() {
                return newBuilder(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) {
                getSerializedSize();
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.writeEnum(1, this.projection_.getNumber());
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.writeMessage(2, this.type_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    codedOutputStream.writeInt32(3, this.typeId_);
                }
                codedOutputStream.writeRawBytes(this.unknownFields);
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Type, Builder> implements TypeOrBuilder {
            private int abbreviatedTypeId_;
            private Type abbreviatedType_;
            private List<Annotation> annotation_;
            private List<Argument> argument_;
            private int bitField0_;
            private int className_;
            private int flags_;
            private int flexibleTypeCapabilitiesId_;
            private int flexibleUpperBoundId_;
            private Type flexibleUpperBound_;
            private boolean nullable_;
            private int outerTypeId_;
            private Type outerType_;
            private int typeAliasName_;
            private int typeParameterName_;
            private int typeParameter_;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.argument_ = list;
                this.flexibleUpperBound_ = Type.getDefaultInstance();
                this.outerType_ = Type.getDefaultInstance();
                this.abbreviatedType_ = Type.getDefaultInstance();
                this.annotation_ = list;
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$5700() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & IOUtil.DEFAULT_COPY_BUFFER_SIZE) != 16384) {
                    this.annotation_ = new ArrayList(this.annotation_);
                    this.bitField0_ |= IOUtil.DEFAULT_COPY_BUFFER_SIZE;
                }
            }

            private void ensureArgumentIsMutable() {
                if ((this.bitField0_ & 1) != 1) {
                    this.argument_ = new ArrayList(this.argument_);
                    this.bitField0_ |= 1;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            public Builder addAnnotation(Annotation annotation) {
                annotation.getClass();
                ensureAnnotationIsMutable();
                this.annotation_.add(annotation);
                return this;
            }

            public Builder addArgument(Argument.Builder builder) {
                ensureArgumentIsMutable();
                this.argument_.add(builder.build());
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public Type build() {
                Type buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Type buildPartial() {
                Type type = new Type(this);
                int i2 = this.bitField0_;
                if ((i2 & 1) == 1) {
                    this.argument_ = Collections.unmodifiableList(this.argument_);
                    this.bitField0_ &= -2;
                }
                type.argument_ = this.argument_;
                int i3 = (i2 & 2) != 2 ? 0 : 1;
                type.nullable_ = this.nullable_;
                if ((i2 & 4) == 4) {
                    i3 |= 2;
                }
                type.flexibleTypeCapabilitiesId_ = this.flexibleTypeCapabilitiesId_;
                if ((i2 & 8) == 8) {
                    i3 |= 4;
                }
                type.flexibleUpperBound_ = this.flexibleUpperBound_;
                if ((i2 & 16) == 16) {
                    i3 |= 8;
                }
                type.flexibleUpperBoundId_ = this.flexibleUpperBoundId_;
                if ((i2 & 32) == 32) {
                    i3 |= 16;
                }
                type.className_ = this.className_;
                if ((i2 & 64) == 64) {
                    i3 |= 32;
                }
                type.typeParameter_ = this.typeParameter_;
                if ((i2 & 128) == 128) {
                    i3 |= 64;
                }
                type.typeParameterName_ = this.typeParameterName_;
                if ((i2 & Barcode.QR_CODE) == 256) {
                    i3 |= 128;
                }
                type.typeAliasName_ = this.typeAliasName_;
                if ((i2 & 512) == 512) {
                    i3 |= Barcode.QR_CODE;
                }
                type.outerType_ = this.outerType_;
                if ((i2 & Barcode.UPC_E) == 1024) {
                    i3 |= 512;
                }
                type.outerTypeId_ = this.outerTypeId_;
                if ((i2 & 2048) == 2048) {
                    i3 |= Barcode.UPC_E;
                }
                type.abbreviatedType_ = this.abbreviatedType_;
                if ((i2 & 4096) == 4096) {
                    i3 |= 2048;
                }
                type.abbreviatedTypeId_ = this.abbreviatedTypeId_;
                if ((i2 & 8192) == 8192) {
                    i3 |= 4096;
                }
                type.flags_ = this.flags_;
                if ((this.bitField0_ & IOUtil.DEFAULT_COPY_BUFFER_SIZE) == 16384) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    this.bitField0_ &= -16385;
                }
                type.annotation_ = this.annotation_;
                type.bitField0_ = i3;
                return type;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Type getAbbreviatedType() {
                return this.abbreviatedType_;
            }

            public Annotation getAnnotation(int i2) {
                return this.annotation_.get(i2);
            }

            public int getAnnotationCount() {
                return this.annotation_.size();
            }

            public Argument getArgument(int i2) {
                return this.argument_.get(i2);
            }

            public int getArgumentCount() {
                return this.argument_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public Type getDefaultInstanceForType() {
                return Type.getDefaultInstance();
            }

            public Type getFlexibleUpperBound() {
                return this.flexibleUpperBound_;
            }

            public Type getOuterType() {
                return this.outerType_;
            }

            public boolean hasAbbreviatedType() {
                return (this.bitField0_ & 2048) == 2048;
            }

            public boolean hasFlexibleUpperBound() {
                return (this.bitField0_ & 8) == 8;
            }

            public boolean hasOuterType() {
                return (this.bitField0_ & 512) == 512;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                for (int i2 = 0; i2 < getArgumentCount(); i2++) {
                    if (!getArgument(i2).isInitialized()) {
                        return false;
                    }
                }
                if (hasFlexibleUpperBound() && !getFlexibleUpperBound().isInitialized()) {
                    return false;
                }
                if (hasOuterType() && !getOuterType().isInitialized()) {
                    return false;
                }
                if (hasAbbreviatedType() && !getAbbreviatedType().isInitialized()) {
                    return false;
                }
                for (int i3 = 0; i3 < getAnnotationCount(); i3++) {
                    if (!getAnnotation(i3).isInitialized()) {
                        return false;
                    }
                }
                return extensionsAreInitialized();
            }

            public Builder mergeAbbreviatedType(Type type) {
                if ((this.bitField0_ & 2048) == 2048 && this.abbreviatedType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.abbreviatedType_).mergeFrom(type).buildPartial();
                }
                this.abbreviatedType_ = type;
                this.bitField0_ |= 2048;
                return this;
            }

            public Builder mergeFlexibleUpperBound(Type type) {
                if ((this.bitField0_ & 8) == 8 && this.flexibleUpperBound_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.flexibleUpperBound_).mergeFrom(type).buildPartial();
                }
                this.flexibleUpperBound_ = type;
                this.bitField0_ |= 8;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(Type type) {
                if (type != Type.getDefaultInstance()) {
                    if (!type.argument_.isEmpty()) {
                        if (this.argument_.isEmpty()) {
                            this.argument_ = type.argument_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureArgumentIsMutable();
                            this.argument_.addAll(type.argument_);
                        }
                    }
                    if (type.hasNullable()) {
                        setNullable(type.getNullable());
                    }
                    if (type.hasFlexibleTypeCapabilitiesId()) {
                        setFlexibleTypeCapabilitiesId(type.getFlexibleTypeCapabilitiesId());
                    }
                    if (type.hasFlexibleUpperBound()) {
                        mergeFlexibleUpperBound(type.getFlexibleUpperBound());
                    }
                    if (type.hasFlexibleUpperBoundId()) {
                        setFlexibleUpperBoundId(type.getFlexibleUpperBoundId());
                    }
                    if (type.hasClassName()) {
                        setClassName(type.getClassName());
                    }
                    if (type.hasTypeParameter()) {
                        setTypeParameter(type.getTypeParameter());
                    }
                    if (type.hasTypeParameterName()) {
                        setTypeParameterName(type.getTypeParameterName());
                    }
                    if (type.hasTypeAliasName()) {
                        setTypeAliasName(type.getTypeAliasName());
                    }
                    if (type.hasOuterType()) {
                        mergeOuterType(type.getOuterType());
                    }
                    if (type.hasOuterTypeId()) {
                        setOuterTypeId(type.getOuterTypeId());
                    }
                    if (type.hasAbbreviatedType()) {
                        mergeAbbreviatedType(type.getAbbreviatedType());
                    }
                    if (type.hasAbbreviatedTypeId()) {
                        setAbbreviatedTypeId(type.getAbbreviatedTypeId());
                    }
                    if (type.hasFlags()) {
                        setFlags(type.getFlags());
                    }
                    if (!type.annotation_.isEmpty()) {
                        if (this.annotation_.isEmpty()) {
                            this.annotation_ = type.annotation_;
                            this.bitField0_ &= -16385;
                        } else {
                            ensureAnnotationIsMutable();
                            this.annotation_.addAll(type.annotation_);
                        }
                    }
                    mergeExtensionFields(type);
                    setUnknownFields(getUnknownFields().concat(type.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                Type type;
                try {
                    try {
                        Type parsePartialFrom = Type.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        type = (Type) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (type != null) {
                                mergeFrom(type);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    type = null;
                    if (type != null) {
                    }
                    throw th;
                }
            }

            public Builder mergeOuterType(Type type) {
                if ((this.bitField0_ & 512) == 512 && this.outerType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.outerType_).mergeFrom(type).buildPartial();
                }
                this.outerType_ = type;
                this.bitField0_ |= 512;
                return this;
            }

            public Builder setAbbreviatedType(Type type) {
                type.getClass();
                this.abbreviatedType_ = type;
                this.bitField0_ |= 2048;
                return this;
            }

            public Builder setAbbreviatedTypeId(int i2) {
                this.bitField0_ |= 4096;
                this.abbreviatedTypeId_ = i2;
                return this;
            }

            public Builder setClassName(int i2) {
                this.bitField0_ |= 32;
                this.className_ = i2;
                return this;
            }

            public Builder setFlags(int i2) {
                this.bitField0_ |= 8192;
                this.flags_ = i2;
                return this;
            }

            public Builder setFlexibleTypeCapabilitiesId(int i2) {
                this.bitField0_ |= 4;
                this.flexibleTypeCapabilitiesId_ = i2;
                return this;
            }

            public Builder setFlexibleUpperBound(Type type) {
                type.getClass();
                this.flexibleUpperBound_ = type;
                this.bitField0_ |= 8;
                return this;
            }

            public Builder setFlexibleUpperBoundId(int i2) {
                this.bitField0_ |= 16;
                this.flexibleUpperBoundId_ = i2;
                return this;
            }

            public Builder setNullable(boolean z) {
                this.bitField0_ |= 2;
                this.nullable_ = z;
                return this;
            }

            public Builder setOuterType(Type type) {
                type.getClass();
                this.outerType_ = type;
                this.bitField0_ |= 512;
                return this;
            }

            public Builder setOuterTypeId(int i2) {
                this.bitField0_ |= Barcode.UPC_E;
                this.outerTypeId_ = i2;
                return this;
            }

            public Builder setTypeAliasName(int i2) {
                this.bitField0_ |= Barcode.QR_CODE;
                this.typeAliasName_ = i2;
                return this;
            }

            public Builder setTypeParameter(int i2) {
                this.bitField0_ |= 64;
                this.typeParameter_ = i2;
                return this;
            }

            public Builder setTypeParameterName(int i2) {
                this.bitField0_ |= 128;
                this.typeParameterName_ = i2;
                return this;
            }
        }

        static {
            Type type = new Type(true);
            defaultInstance = type;
            type.initFields();
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:7:0x001f. Please report as an issue. */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
        private Type(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            List list;
            Object obj;
            int i2;
            Builder builder;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            int i3 = 0;
            while (true) {
                ?? r5 = 16384;
                try {
                    if (z) {
                        if ((i3 & 1) == 1) {
                            this.argument_ = Collections.unmodifiableList(this.argument_);
                        }
                        if ((i3 & IOUtil.DEFAULT_COPY_BUFFER_SIZE) == 16384) {
                            this.annotation_ = Collections.unmodifiableList(this.annotation_);
                        }
                        try {
                            newInstance.flush();
                        } catch (IOException unused) {
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            return;
                        }
                    } else {
                        try {
                            try {
                                try {
                                    int readTag = codedInputStream.readTag();
                                    switch (readTag) {
                                        case 0:
                                            z = true;
                                        case 8:
                                            this.bitField0_ |= 4096;
                                            this.flags_ = codedInputStream.readInt32();
                                        case 18:
                                            if ((i3 & 1) != 1) {
                                                this.argument_ = new ArrayList();
                                                i3 |= 1;
                                            }
                                            list = this.argument_;
                                            obj = Argument.PARSER;
                                            list.add(codedInputStream.readMessage((Parser) obj, extensionRegistryLite));
                                        case 24:
                                            this.bitField0_ |= 1;
                                            this.nullable_ = codedInputStream.readBool();
                                        case 32:
                                            this.bitField0_ |= 2;
                                            this.flexibleTypeCapabilitiesId_ = codedInputStream.readInt32();
                                        case 42:
                                            i2 = 4;
                                            builder = (this.bitField0_ & 4) == 4 ? this.flexibleUpperBound_.toBuilder() : null;
                                            Type type = (Type) codedInputStream.readMessage(PARSER, extensionRegistryLite);
                                            this.flexibleUpperBound_ = type;
                                            if (builder != null) {
                                                builder.mergeFrom(type);
                                                this.flexibleUpperBound_ = builder.buildPartial();
                                            }
                                            this.bitField0_ |= i2;
                                        case 48:
                                            this.bitField0_ |= 16;
                                            this.className_ = codedInputStream.readInt32();
                                        case 56:
                                            this.bitField0_ |= 32;
                                            this.typeParameter_ = codedInputStream.readInt32();
                                        case 64:
                                            this.bitField0_ |= 8;
                                            this.flexibleUpperBoundId_ = codedInputStream.readInt32();
                                        case 72:
                                            this.bitField0_ |= 64;
                                            this.typeParameterName_ = codedInputStream.readInt32();
                                        case 82:
                                            int i4 = this.bitField0_;
                                            i2 = Barcode.QR_CODE;
                                            builder = (i4 & Barcode.QR_CODE) == 256 ? this.outerType_.toBuilder() : null;
                                            Type type2 = (Type) codedInputStream.readMessage(PARSER, extensionRegistryLite);
                                            this.outerType_ = type2;
                                            if (builder != null) {
                                                builder.mergeFrom(type2);
                                                this.outerType_ = builder.buildPartial();
                                            }
                                            this.bitField0_ |= i2;
                                        case 88:
                                            this.bitField0_ |= 512;
                                            this.outerTypeId_ = codedInputStream.readInt32();
                                        case 96:
                                            this.bitField0_ |= 128;
                                            this.typeAliasName_ = codedInputStream.readInt32();
                                        case 106:
                                            int i5 = this.bitField0_;
                                            i2 = Barcode.UPC_E;
                                            builder = (i5 & Barcode.UPC_E) == 1024 ? this.abbreviatedType_.toBuilder() : null;
                                            Type type3 = (Type) codedInputStream.readMessage(PARSER, extensionRegistryLite);
                                            this.abbreviatedType_ = type3;
                                            if (builder != null) {
                                                builder.mergeFrom(type3);
                                                this.abbreviatedType_ = builder.buildPartial();
                                            }
                                            this.bitField0_ |= i2;
                                        case R.styleable.AppCompatTheme_toolbarNavigationButtonStyle /* 112 */:
                                            this.bitField0_ |= 2048;
                                            this.abbreviatedTypeId_ = codedInputStream.readInt32();
                                        case 802:
                                            if ((i3 & IOUtil.DEFAULT_COPY_BUFFER_SIZE) != 16384) {
                                                this.annotation_ = new ArrayList();
                                                i3 |= IOUtil.DEFAULT_COPY_BUFFER_SIZE;
                                            }
                                            list = this.annotation_;
                                            obj = Annotation.PARSER;
                                            list.add(codedInputStream.readMessage((Parser) obj, extensionRegistryLite));
                                        default:
                                            r5 = parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag);
                                            if (r5 == 0) {
                                                z = true;
                                            }
                                    }
                                } catch (InvalidProtocolBufferException e) {
                                    throw e.setUnfinishedMessage(this);
                                }
                            } catch (IOException e2) {
                                throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                            }
                        } catch (Throwable th) {
                            if ((i3 & 1) == 1) {
                                this.argument_ = Collections.unmodifiableList(this.argument_);
                            }
                            if ((i3 & r5) == r5) {
                                this.annotation_ = Collections.unmodifiableList(this.annotation_);
                            }
                            try {
                                newInstance.flush();
                            } catch (IOException unused2) {
                            }
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
        }

        private Type(GeneratedMessageLite.ExtendableBuilder<Type, ?> extendableBuilder) {
            super(extendableBuilder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private Type(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Type getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            List list = Collections.EMPTY_LIST;
            this.argument_ = list;
            this.nullable_ = false;
            this.flexibleTypeCapabilitiesId_ = 0;
            this.flexibleUpperBound_ = getDefaultInstance();
            this.flexibleUpperBoundId_ = 0;
            this.className_ = 0;
            this.typeParameter_ = 0;
            this.typeParameterName_ = 0;
            this.typeAliasName_ = 0;
            this.outerType_ = getDefaultInstance();
            this.outerTypeId_ = 0;
            this.abbreviatedType_ = getDefaultInstance();
            this.abbreviatedTypeId_ = 0;
            this.flags_ = 0;
            this.annotation_ = list;
        }

        public static Builder newBuilder() {
            return Builder.access$5700();
        }

        public static Builder newBuilder(Type type) {
            return newBuilder().mergeFrom(type);
        }

        public Type getAbbreviatedType() {
            return this.abbreviatedType_;
        }

        public int getAbbreviatedTypeId() {
            return this.abbreviatedTypeId_;
        }

        public Annotation getAnnotation(int i2) {
            return this.annotation_.get(i2);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        public Argument getArgument(int i2) {
            return this.argument_.get(i2);
        }

        public int getArgumentCount() {
            return this.argument_.size();
        }

        public List<Argument> getArgumentList() {
            return this.argument_;
        }

        public int getClassName() {
            return this.className_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public Type getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getFlexibleTypeCapabilitiesId() {
            return this.flexibleTypeCapabilitiesId_;
        }

        public Type getFlexibleUpperBound() {
            return this.flexibleUpperBound_;
        }

        public int getFlexibleUpperBoundId() {
            return this.flexibleUpperBoundId_;
        }

        public boolean getNullable() {
            return this.nullable_;
        }

        public Type getOuterType() {
            return this.outerType_;
        }

        public int getOuterTypeId() {
            return this.outerTypeId_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<Type> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 4096) == 4096 ? CodedOutputStream.computeInt32Size(1, this.flags_) : 0;
            for (int i3 = 0; i3 < this.argument_.size(); i3++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(2, this.argument_.get(i3));
            }
            if ((this.bitField0_ & 1) == 1) {
                computeInt32Size += CodedOutputStream.computeBoolSize(3, this.nullable_);
            }
            if ((this.bitField0_ & 2) == 2) {
                computeInt32Size += CodedOutputStream.computeInt32Size(4, this.flexibleTypeCapabilitiesId_);
            }
            if ((this.bitField0_ & 4) == 4) {
                computeInt32Size += CodedOutputStream.computeMessageSize(5, this.flexibleUpperBound_);
            }
            if ((this.bitField0_ & 16) == 16) {
                computeInt32Size += CodedOutputStream.computeInt32Size(6, this.className_);
            }
            if ((this.bitField0_ & 32) == 32) {
                computeInt32Size += CodedOutputStream.computeInt32Size(7, this.typeParameter_);
            }
            if ((this.bitField0_ & 8) == 8) {
                computeInt32Size += CodedOutputStream.computeInt32Size(8, this.flexibleUpperBoundId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                computeInt32Size += CodedOutputStream.computeInt32Size(9, this.typeParameterName_);
            }
            if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                computeInt32Size += CodedOutputStream.computeMessageSize(10, this.outerType_);
            }
            if ((this.bitField0_ & 512) == 512) {
                computeInt32Size += CodedOutputStream.computeInt32Size(11, this.outerTypeId_);
            }
            if ((this.bitField0_ & 128) == 128) {
                computeInt32Size += CodedOutputStream.computeInt32Size(12, this.typeAliasName_);
            }
            if ((this.bitField0_ & Barcode.UPC_E) == 1024) {
                computeInt32Size += CodedOutputStream.computeMessageSize(13, this.abbreviatedType_);
            }
            if ((this.bitField0_ & 2048) == 2048) {
                computeInt32Size += CodedOutputStream.computeInt32Size(14, this.abbreviatedTypeId_);
            }
            for (int i4 = 0; i4 < this.annotation_.size(); i4++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(100, this.annotation_.get(i4));
            }
            int size = this.unknownFields.size() + extensionsSerializedSize() + computeInt32Size;
            this.memoizedSerializedSize = size;
            return size;
        }

        public int getTypeAliasName() {
            return this.typeAliasName_;
        }

        public int getTypeParameter() {
            return this.typeParameter_;
        }

        public int getTypeParameterName() {
            return this.typeParameterName_;
        }

        public boolean hasAbbreviatedType() {
            return (this.bitField0_ & Barcode.UPC_E) == 1024;
        }

        public boolean hasAbbreviatedTypeId() {
            return (this.bitField0_ & 2048) == 2048;
        }

        public boolean hasClassName() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 4096) == 4096;
        }

        public boolean hasFlexibleTypeCapabilitiesId() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasFlexibleUpperBound() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasFlexibleUpperBoundId() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasNullable() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasOuterType() {
            return (this.bitField0_ & Barcode.QR_CODE) == 256;
        }

        public boolean hasOuterTypeId() {
            return (this.bitField0_ & 512) == 512;
        }

        public boolean hasTypeAliasName() {
            return (this.bitField0_ & 128) == 128;
        }

        public boolean hasTypeParameter() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasTypeParameterName() {
            return (this.bitField0_ & 64) == 64;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
        
            r4.memoizedIsInitialized = 0;
         */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                int i2 = 0;
                while (true) {
                    if (i2 < getArgumentCount()) {
                        if (!getArgument(i2).isInitialized()) {
                            break;
                        }
                        i2++;
                    } else if ((!hasFlexibleUpperBound() || getFlexibleUpperBound().isInitialized()) && ((!hasOuterType() || getOuterType().isInitialized()) && (!hasAbbreviatedType() || getAbbreviatedType().isInitialized()))) {
                        int i3 = 0;
                        while (true) {
                            if (i3 < getAnnotationCount()) {
                                if (!getAnnotation(i3).isInitialized()) {
                                    break;
                                }
                                i3++;
                            } else if (extensionsAreInitialized()) {
                                this.memoizedIsInitialized = (byte) 1;
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 4096) == 4096) {
                codedOutputStream.writeInt32(1, this.flags_);
            }
            for (int i2 = 0; i2 < this.argument_.size(); i2++) {
                codedOutputStream.writeMessage(2, this.argument_.get(i2));
            }
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeBool(3, this.nullable_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeInt32(4, this.flexibleTypeCapabilitiesId_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeMessage(5, this.flexibleUpperBound_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.writeInt32(6, this.className_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.writeInt32(7, this.typeParameter_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeInt32(8, this.flexibleUpperBoundId_);
            }
            if ((this.bitField0_ & 64) == 64) {
                codedOutputStream.writeInt32(9, this.typeParameterName_);
            }
            if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                codedOutputStream.writeMessage(10, this.outerType_);
            }
            if ((this.bitField0_ & 512) == 512) {
                codedOutputStream.writeInt32(11, this.outerTypeId_);
            }
            if ((this.bitField0_ & 128) == 128) {
                codedOutputStream.writeInt32(12, this.typeAliasName_);
            }
            if ((this.bitField0_ & Barcode.UPC_E) == 1024) {
                codedOutputStream.writeMessage(13, this.abbreviatedType_);
            }
            if ((this.bitField0_ & 2048) == 2048) {
                codedOutputStream.writeInt32(14, this.abbreviatedTypeId_);
            }
            for (int i3 = 0; i3 < this.annotation_.size(); i3++) {
                codedOutputStream.writeMessage(100, this.annotation_.get(i3));
            }
            newExtensionWriter.writeUntil(m31.DEFAULT_DRAG_ANIMATION_DURATION, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class TypeAlias extends GeneratedMessageLite.ExtendableMessage<TypeAlias> implements TypeAliasOrBuilder {
        public static Parser<TypeAlias> PARSER = new AbstractParser<TypeAlias>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAlias.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public TypeAlias parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TypeAlias(codedInputStream, extensionRegistryLite);
            }
        };
        private static final TypeAlias defaultInstance;
        private List<Annotation> annotation_;
        private int bitField0_;
        private List<CompilerPluginData> compilerPluginData_;
        private int expandedTypeId_;
        private Type expandedType_;
        private int flags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private List<TypeParameter> typeParameter_;
        private int underlyingTypeId_;
        private Type underlyingType_;
        private final ByteString unknownFields;
        private List<Integer> versionRequirement_;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeAlias, Builder> implements TypeAliasOrBuilder {
            private List<Annotation> annotation_;
            private int bitField0_;
            private List<CompilerPluginData> compilerPluginData_;
            private int expandedTypeId_;
            private Type expandedType_;
            private int flags_ = 6;
            private int name_;
            private List<TypeParameter> typeParameter_;
            private int underlyingTypeId_;
            private Type underlyingType_;
            private List<Integer> versionRequirement_;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.typeParameter_ = list;
                this.underlyingType_ = Type.getDefaultInstance();
                this.expandedType_ = Type.getDefaultInstance();
                this.annotation_ = list;
                this.versionRequirement_ = list;
                this.compilerPluginData_ = list;
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$20900() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & 128) != 128) {
                    this.annotation_ = new ArrayList(this.annotation_);
                    this.bitField0_ |= 128;
                }
            }

            private void ensureCompilerPluginDataIsMutable() {
                if ((this.bitField0_ & 512) != 512) {
                    this.compilerPluginData_ = new ArrayList(this.compilerPluginData_);
                    this.bitField0_ |= 512;
                }
            }

            private void ensureTypeParameterIsMutable() {
                if ((this.bitField0_ & 4) != 4) {
                    this.typeParameter_ = new ArrayList(this.typeParameter_);
                    this.bitField0_ |= 4;
                }
            }

            private void ensureVersionRequirementIsMutable() {
                if ((this.bitField0_ & Barcode.QR_CODE) != 256) {
                    this.versionRequirement_ = new ArrayList(this.versionRequirement_);
                    this.bitField0_ |= Barcode.QR_CODE;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public TypeAlias build() {
                TypeAlias buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public TypeAlias buildPartial() {
                TypeAlias typeAlias = new TypeAlias(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                typeAlias.flags_ = this.flags_;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                typeAlias.name_ = this.name_;
                if ((this.bitField0_ & 4) == 4) {
                    this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                    this.bitField0_ &= -5;
                }
                typeAlias.typeParameter_ = this.typeParameter_;
                if ((i2 & 8) == 8) {
                    i3 |= 4;
                }
                typeAlias.underlyingType_ = this.underlyingType_;
                if ((i2 & 16) == 16) {
                    i3 |= 8;
                }
                typeAlias.underlyingTypeId_ = this.underlyingTypeId_;
                if ((i2 & 32) == 32) {
                    i3 |= 16;
                }
                typeAlias.expandedType_ = this.expandedType_;
                if ((i2 & 64) == 64) {
                    i3 |= 32;
                }
                typeAlias.expandedTypeId_ = this.expandedTypeId_;
                if ((this.bitField0_ & 128) == 128) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    this.bitField0_ &= -129;
                }
                typeAlias.annotation_ = this.annotation_;
                if ((this.bitField0_ & Barcode.QR_CODE) == 256) {
                    this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                    this.bitField0_ &= -257;
                }
                typeAlias.versionRequirement_ = this.versionRequirement_;
                if ((this.bitField0_ & 512) == 512) {
                    this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                    this.bitField0_ &= -513;
                }
                typeAlias.compilerPluginData_ = this.compilerPluginData_;
                typeAlias.bitField0_ = i3;
                return typeAlias;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Annotation getAnnotation(int i2) {
                return this.annotation_.get(i2);
            }

            public int getAnnotationCount() {
                return this.annotation_.size();
            }

            public CompilerPluginData getCompilerPluginData(int i2) {
                return this.compilerPluginData_.get(i2);
            }

            public int getCompilerPluginDataCount() {
                return this.compilerPluginData_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public TypeAlias getDefaultInstanceForType() {
                return TypeAlias.getDefaultInstance();
            }

            public Type getExpandedType() {
                return this.expandedType_;
            }

            public TypeParameter getTypeParameter(int i2) {
                return this.typeParameter_.get(i2);
            }

            public int getTypeParameterCount() {
                return this.typeParameter_.size();
            }

            public Type getUnderlyingType() {
                return this.underlyingType_;
            }

            public boolean hasExpandedType() {
                return (this.bitField0_ & 32) == 32;
            }

            public boolean hasName() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasUnderlyingType() {
                return (this.bitField0_ & 8) == 8;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                if (!hasName()) {
                    return false;
                }
                for (int i2 = 0; i2 < getTypeParameterCount(); i2++) {
                    if (!getTypeParameter(i2).isInitialized()) {
                        return false;
                    }
                }
                if (hasUnderlyingType() && !getUnderlyingType().isInitialized()) {
                    return false;
                }
                if (hasExpandedType() && !getExpandedType().isInitialized()) {
                    return false;
                }
                for (int i3 = 0; i3 < getAnnotationCount(); i3++) {
                    if (!getAnnotation(i3).isInitialized()) {
                        return false;
                    }
                }
                for (int i4 = 0; i4 < getCompilerPluginDataCount(); i4++) {
                    if (!getCompilerPluginData(i4).isInitialized()) {
                        return false;
                    }
                }
                return extensionsAreInitialized();
            }

            public Builder mergeExpandedType(Type type) {
                if ((this.bitField0_ & 32) == 32 && this.expandedType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.expandedType_).mergeFrom(type).buildPartial();
                }
                this.expandedType_ = type;
                this.bitField0_ |= 32;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(TypeAlias typeAlias) {
                if (typeAlias != TypeAlias.getDefaultInstance()) {
                    if (typeAlias.hasFlags()) {
                        setFlags(typeAlias.getFlags());
                    }
                    if (typeAlias.hasName()) {
                        setName(typeAlias.getName());
                    }
                    if (!typeAlias.typeParameter_.isEmpty()) {
                        if (this.typeParameter_.isEmpty()) {
                            this.typeParameter_ = typeAlias.typeParameter_;
                            this.bitField0_ &= -5;
                        } else {
                            ensureTypeParameterIsMutable();
                            this.typeParameter_.addAll(typeAlias.typeParameter_);
                        }
                    }
                    if (typeAlias.hasUnderlyingType()) {
                        mergeUnderlyingType(typeAlias.getUnderlyingType());
                    }
                    if (typeAlias.hasUnderlyingTypeId()) {
                        setUnderlyingTypeId(typeAlias.getUnderlyingTypeId());
                    }
                    if (typeAlias.hasExpandedType()) {
                        mergeExpandedType(typeAlias.getExpandedType());
                    }
                    if (typeAlias.hasExpandedTypeId()) {
                        setExpandedTypeId(typeAlias.getExpandedTypeId());
                    }
                    if (!typeAlias.annotation_.isEmpty()) {
                        if (this.annotation_.isEmpty()) {
                            this.annotation_ = typeAlias.annotation_;
                            this.bitField0_ &= -129;
                        } else {
                            ensureAnnotationIsMutable();
                            this.annotation_.addAll(typeAlias.annotation_);
                        }
                    }
                    if (!typeAlias.versionRequirement_.isEmpty()) {
                        if (this.versionRequirement_.isEmpty()) {
                            this.versionRequirement_ = typeAlias.versionRequirement_;
                            this.bitField0_ &= -257;
                        } else {
                            ensureVersionRequirementIsMutable();
                            this.versionRequirement_.addAll(typeAlias.versionRequirement_);
                        }
                    }
                    if (!typeAlias.compilerPluginData_.isEmpty()) {
                        if (this.compilerPluginData_.isEmpty()) {
                            this.compilerPluginData_ = typeAlias.compilerPluginData_;
                            this.bitField0_ &= -513;
                        } else {
                            ensureCompilerPluginDataIsMutable();
                            this.compilerPluginData_.addAll(typeAlias.compilerPluginData_);
                        }
                    }
                    mergeExtensionFields(typeAlias);
                    setUnknownFields(getUnknownFields().concat(typeAlias.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                TypeAlias typeAlias;
                try {
                    try {
                        TypeAlias parsePartialFrom = TypeAlias.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        typeAlias = (TypeAlias) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (typeAlias != null) {
                                mergeFrom(typeAlias);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    typeAlias = null;
                    if (typeAlias != null) {
                    }
                    throw th;
                }
            }

            public Builder mergeUnderlyingType(Type type) {
                if ((this.bitField0_ & 8) == 8 && this.underlyingType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.underlyingType_).mergeFrom(type).buildPartial();
                }
                this.underlyingType_ = type;
                this.bitField0_ |= 8;
                return this;
            }

            public Builder setExpandedTypeId(int i2) {
                this.bitField0_ |= 64;
                this.expandedTypeId_ = i2;
                return this;
            }

            public Builder setFlags(int i2) {
                this.bitField0_ |= 1;
                this.flags_ = i2;
                return this;
            }

            public Builder setName(int i2) {
                this.bitField0_ |= 2;
                this.name_ = i2;
                return this;
            }

            public Builder setUnderlyingTypeId(int i2) {
                this.bitField0_ |= 16;
                this.underlyingTypeId_ = i2;
                return this;
            }
        }

        static {
            TypeAlias typeAlias = new TypeAlias(true);
            defaultInstance = typeAlias;
            typeAlias.initFields();
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0024. Please report as an issue. */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
        private TypeAlias(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            List list;
            Object obj;
            Type.Builder builder;
            Object valueOf;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            int i2 = 0;
            while (true) {
                ?? r5 = 512;
                try {
                    if (z) {
                        if ((i2 & 4) == 4) {
                            this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                        }
                        if ((i2 & 128) == 128) {
                            this.annotation_ = Collections.unmodifiableList(this.annotation_);
                        }
                        if ((i2 & Barcode.QR_CODE) == 256) {
                            this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                        }
                        if ((i2 & 512) == 512) {
                            this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                        }
                        try {
                            newInstance.flush();
                        } catch (IOException unused) {
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            return;
                        }
                    } else {
                        try {
                            try {
                                try {
                                    int readTag = codedInputStream.readTag();
                                    switch (readTag) {
                                        case 0:
                                            z = true;
                                        case 8:
                                            this.bitField0_ |= 1;
                                            this.flags_ = codedInputStream.readInt32();
                                        case 16:
                                            this.bitField0_ |= 2;
                                            this.name_ = codedInputStream.readInt32();
                                        case 26:
                                            if ((i2 & 4) != 4) {
                                                this.typeParameter_ = new ArrayList();
                                                i2 |= 4;
                                            }
                                            list = this.typeParameter_;
                                            obj = TypeParameter.PARSER;
                                            valueOf = codedInputStream.readMessage((Parser<Object>) obj, extensionRegistryLite);
                                            list.add(valueOf);
                                        case 34:
                                            builder = (this.bitField0_ & 4) == 4 ? this.underlyingType_.toBuilder() : null;
                                            Type type = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                            this.underlyingType_ = type;
                                            if (builder != null) {
                                                builder.mergeFrom(type);
                                                this.underlyingType_ = builder.buildPartial();
                                            }
                                            this.bitField0_ |= 4;
                                        case 40:
                                            this.bitField0_ |= 8;
                                            this.underlyingTypeId_ = codedInputStream.readInt32();
                                        case 50:
                                            builder = (this.bitField0_ & 16) == 16 ? this.expandedType_.toBuilder() : null;
                                            Type type2 = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                            this.expandedType_ = type2;
                                            if (builder != null) {
                                                builder.mergeFrom(type2);
                                                this.expandedType_ = builder.buildPartial();
                                            }
                                            this.bitField0_ |= 16;
                                        case 56:
                                            this.bitField0_ |= 32;
                                            this.expandedTypeId_ = codedInputStream.readInt32();
                                        case 66:
                                            if ((i2 & 128) != 128) {
                                                this.annotation_ = new ArrayList();
                                                i2 |= 128;
                                            }
                                            list = this.annotation_;
                                            obj = Annotation.PARSER;
                                            valueOf = codedInputStream.readMessage((Parser<Object>) obj, extensionRegistryLite);
                                            list.add(valueOf);
                                        case 248:
                                            if ((i2 & Barcode.QR_CODE) != 256) {
                                                this.versionRequirement_ = new ArrayList();
                                                i2 |= Barcode.QR_CODE;
                                            }
                                            list = this.versionRequirement_;
                                            valueOf = Integer.valueOf(codedInputStream.readInt32());
                                            list.add(valueOf);
                                        case m31.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                                            int pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                            if ((i2 & Barcode.QR_CODE) != 256 && codedInputStream.getBytesUntilLimit() > 0) {
                                                this.versionRequirement_ = new ArrayList();
                                                i2 |= Barcode.QR_CODE;
                                            }
                                            while (codedInputStream.getBytesUntilLimit() > 0) {
                                                this.versionRequirement_.add(Integer.valueOf(codedInputStream.readInt32()));
                                            }
                                            codedInputStream.popLimit(pushLimit);
                                            break;
                                        case 258:
                                            if ((i2 & 512) != 512) {
                                                this.compilerPluginData_ = new ArrayList();
                                                i2 |= 512;
                                            }
                                            list = this.compilerPluginData_;
                                            obj = CompilerPluginData.PARSER;
                                            valueOf = codedInputStream.readMessage((Parser<Object>) obj, extensionRegistryLite);
                                            list.add(valueOf);
                                        default:
                                            r5 = parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag);
                                            if (r5 == 0) {
                                                z = true;
                                            }
                                    }
                                } catch (InvalidProtocolBufferException e) {
                                    throw e.setUnfinishedMessage(this);
                                }
                            } catch (IOException e2) {
                                throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                            }
                        } catch (Throwable th) {
                            if ((i2 & 4) == 4) {
                                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                            }
                            if ((i2 & 128) == 128) {
                                this.annotation_ = Collections.unmodifiableList(this.annotation_);
                            }
                            if ((i2 & Barcode.QR_CODE) == 256) {
                                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                            }
                            if ((i2 & r5) == r5) {
                                this.compilerPluginData_ = Collections.unmodifiableList(this.compilerPluginData_);
                            }
                            try {
                                newInstance.flush();
                            } catch (IOException unused2) {
                            }
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
        }

        private TypeAlias(GeneratedMessageLite.ExtendableBuilder<TypeAlias, ?> extendableBuilder) {
            super(extendableBuilder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private TypeAlias(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static TypeAlias getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.flags_ = 6;
            this.name_ = 0;
            List list = Collections.EMPTY_LIST;
            this.typeParameter_ = list;
            this.underlyingType_ = Type.getDefaultInstance();
            this.underlyingTypeId_ = 0;
            this.expandedType_ = Type.getDefaultInstance();
            this.expandedTypeId_ = 0;
            this.annotation_ = list;
            this.versionRequirement_ = list;
            this.compilerPluginData_ = list;
        }

        public static Builder newBuilder() {
            return Builder.access$20900();
        }

        public static Builder newBuilder(TypeAlias typeAlias) {
            return newBuilder().mergeFrom(typeAlias);
        }

        public static TypeAlias parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseDelimitedFrom(inputStream, extensionRegistryLite);
        }

        public Annotation getAnnotation(int i2) {
            return this.annotation_.get(i2);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        public CompilerPluginData getCompilerPluginData(int i2) {
            return this.compilerPluginData_.get(i2);
        }

        public int getCompilerPluginDataCount() {
            return this.compilerPluginData_.size();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public TypeAlias getDefaultInstanceForType() {
            return defaultInstance;
        }

        public Type getExpandedType() {
            return this.expandedType_;
        }

        public int getExpandedTypeId() {
            return this.expandedTypeId_;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getName() {
            return this.name_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<TypeAlias> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.flags_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                computeInt32Size += CodedOutputStream.computeInt32Size(2, this.name_);
            }
            for (int i3 = 0; i3 < this.typeParameter_.size(); i3++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(3, this.typeParameter_.get(i3));
            }
            if ((this.bitField0_ & 4) == 4) {
                computeInt32Size += CodedOutputStream.computeMessageSize(4, this.underlyingType_);
            }
            if ((this.bitField0_ & 8) == 8) {
                computeInt32Size += CodedOutputStream.computeInt32Size(5, this.underlyingTypeId_);
            }
            if ((this.bitField0_ & 16) == 16) {
                computeInt32Size += CodedOutputStream.computeMessageSize(6, this.expandedType_);
            }
            if ((this.bitField0_ & 32) == 32) {
                computeInt32Size += CodedOutputStream.computeInt32Size(7, this.expandedTypeId_);
            }
            for (int i4 = 0; i4 < this.annotation_.size(); i4++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(8, this.annotation_.get(i4));
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.versionRequirement_.size(); i6++) {
                i5 += CodedOutputStream.computeInt32SizeNoTag(this.versionRequirement_.get(i6).intValue());
            }
            int size = (getVersionRequirementList().size() << 1) + computeInt32Size + i5;
            for (int i7 = 0; i7 < this.compilerPluginData_.size(); i7++) {
                size += CodedOutputStream.computeMessageSize(32, this.compilerPluginData_.get(i7));
            }
            int extensionsSerializedSize = extensionsSerializedSize() + size + this.unknownFields.size();
            this.memoizedSerializedSize = extensionsSerializedSize;
            return extensionsSerializedSize;
        }

        public TypeParameter getTypeParameter(int i2) {
            return this.typeParameter_.get(i2);
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public List<TypeParameter> getTypeParameterList() {
            return this.typeParameter_;
        }

        public Type getUnderlyingType() {
            return this.underlyingType_;
        }

        public int getUnderlyingTypeId() {
            return this.underlyingTypeId_;
        }

        public List<Integer> getVersionRequirementList() {
            return this.versionRequirement_;
        }

        public boolean hasExpandedType() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasExpandedTypeId() {
            return (this.bitField0_ & 32) == 32;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasName() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasUnderlyingType() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasUnderlyingTypeId() {
            return (this.bitField0_ & 8) == 8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                if (hasName()) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < getTypeParameterCount()) {
                            if (!getTypeParameter(i2).isInitialized()) {
                                break;
                            }
                            i2++;
                        } else if ((!hasUnderlyingType() || getUnderlyingType().isInitialized()) && (!hasExpandedType() || getExpandedType().isInitialized())) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= getAnnotationCount()) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < getCompilerPluginDataCount()) {
                                            if (!getCompilerPluginData(i4).isInitialized()) {
                                                break;
                                            }
                                            i4++;
                                        } else if (extensionsAreInitialized()) {
                                            this.memoizedIsInitialized = (byte) 1;
                                            return true;
                                        }
                                    }
                                } else {
                                    if (!getAnnotation(i3).isInitialized()) {
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        }
                    }
                }
                this.memoizedIsInitialized = (byte) 0;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.flags_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeInt32(2, this.name_);
            }
            for (int i2 = 0; i2 < this.typeParameter_.size(); i2++) {
                codedOutputStream.writeMessage(3, this.typeParameter_.get(i2));
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeMessage(4, this.underlyingType_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeInt32(5, this.underlyingTypeId_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.writeMessage(6, this.expandedType_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.writeInt32(7, this.expandedTypeId_);
            }
            for (int i3 = 0; i3 < this.annotation_.size(); i3++) {
                codedOutputStream.writeMessage(8, this.annotation_.get(i3));
            }
            for (int i4 = 0; i4 < this.versionRequirement_.size(); i4++) {
                codedOutputStream.writeInt32(31, this.versionRequirement_.get(i4).intValue());
            }
            for (int i5 = 0; i5 < this.compilerPluginData_.size(); i5++) {
                codedOutputStream.writeMessage(32, this.compilerPluginData_.get(i5));
            }
            newExtensionWriter.writeUntil(m31.DEFAULT_DRAG_ANIMATION_DURATION, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface TypeAliasOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface TypeOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class TypeParameter extends GeneratedMessageLite.ExtendableMessage<TypeParameter> implements TypeParameterOrBuilder {
        public static Parser<TypeParameter> PARSER = new AbstractParser<TypeParameter>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public TypeParameter parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TypeParameter(codedInputStream, extensionRegistryLite);
            }
        };
        private static final TypeParameter defaultInstance;
        private List<Annotation> annotation_;
        private int bitField0_;
        private int id_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private boolean reified_;
        private final ByteString unknownFields;
        private int upperBoundIdMemoizedSerializedSize;
        private List<Integer> upperBoundId_;
        private List<Type> upperBound_;
        private Variance variance_;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeParameter, Builder> implements TypeParameterOrBuilder {
            private List<Annotation> annotation_;
            private int bitField0_;
            private int id_;
            private int name_;
            private boolean reified_;
            private List<Integer> upperBoundId_;
            private List<Type> upperBound_;
            private Variance variance_ = Variance.INV;

            private Builder() {
                List list = Collections.EMPTY_LIST;
                this.upperBound_ = list;
                this.upperBoundId_ = list;
                this.annotation_ = list;
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$7700() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & 64) != 64) {
                    this.annotation_ = new ArrayList(this.annotation_);
                    this.bitField0_ |= 64;
                }
            }

            private void ensureUpperBoundIdIsMutable() {
                if ((this.bitField0_ & 32) != 32) {
                    this.upperBoundId_ = new ArrayList(this.upperBoundId_);
                    this.bitField0_ |= 32;
                }
            }

            private void ensureUpperBoundIsMutable() {
                if ((this.bitField0_ & 16) != 16) {
                    this.upperBound_ = new ArrayList(this.upperBound_);
                    this.bitField0_ |= 16;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            public Builder addAnnotation(Annotation annotation) {
                annotation.getClass();
                ensureAnnotationIsMutable();
                this.annotation_.add(annotation);
                return this;
            }

            public Builder addUpperBound(Type type) {
                type.getClass();
                ensureUpperBoundIsMutable();
                this.upperBound_.add(type);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public TypeParameter build() {
                TypeParameter buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public TypeParameter buildPartial() {
                TypeParameter typeParameter = new TypeParameter(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                typeParameter.id_ = this.id_;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                typeParameter.name_ = this.name_;
                if ((i2 & 4) == 4) {
                    i3 |= 4;
                }
                typeParameter.reified_ = this.reified_;
                if ((i2 & 8) == 8) {
                    i3 |= 8;
                }
                typeParameter.variance_ = this.variance_;
                if ((this.bitField0_ & 16) == 16) {
                    this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
                    this.bitField0_ &= -17;
                }
                typeParameter.upperBound_ = this.upperBound_;
                if ((this.bitField0_ & 32) == 32) {
                    this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
                    this.bitField0_ &= -33;
                }
                typeParameter.upperBoundId_ = this.upperBoundId_;
                if ((this.bitField0_ & 64) == 64) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    this.bitField0_ &= -65;
                }
                typeParameter.annotation_ = this.annotation_;
                typeParameter.bitField0_ = i3;
                return typeParameter;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Annotation getAnnotation(int i2) {
                return this.annotation_.get(i2);
            }

            public int getAnnotationCount() {
                return this.annotation_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public TypeParameter getDefaultInstanceForType() {
                return TypeParameter.getDefaultInstance();
            }

            public Type getUpperBound(int i2) {
                return this.upperBound_.get(i2);
            }

            public int getUpperBoundCount() {
                return this.upperBound_.size();
            }

            public boolean hasId() {
                return (this.bitField0_ & 1) == 1;
            }

            public boolean hasName() {
                return (this.bitField0_ & 2) == 2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                if (!hasId() || !hasName()) {
                    return false;
                }
                for (int i2 = 0; i2 < getUpperBoundCount(); i2++) {
                    if (!getUpperBound(i2).isInitialized()) {
                        return false;
                    }
                }
                for (int i3 = 0; i3 < getAnnotationCount(); i3++) {
                    if (!getAnnotation(i3).isInitialized()) {
                        return false;
                    }
                }
                return extensionsAreInitialized();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(TypeParameter typeParameter) {
                if (typeParameter != TypeParameter.getDefaultInstance()) {
                    if (typeParameter.hasId()) {
                        setId(typeParameter.getId());
                    }
                    if (typeParameter.hasName()) {
                        setName(typeParameter.getName());
                    }
                    if (typeParameter.hasReified()) {
                        setReified(typeParameter.getReified());
                    }
                    if (typeParameter.hasVariance()) {
                        setVariance(typeParameter.getVariance());
                    }
                    if (!typeParameter.upperBound_.isEmpty()) {
                        if (this.upperBound_.isEmpty()) {
                            this.upperBound_ = typeParameter.upperBound_;
                            this.bitField0_ &= -17;
                        } else {
                            ensureUpperBoundIsMutable();
                            this.upperBound_.addAll(typeParameter.upperBound_);
                        }
                    }
                    if (!typeParameter.upperBoundId_.isEmpty()) {
                        if (this.upperBoundId_.isEmpty()) {
                            this.upperBoundId_ = typeParameter.upperBoundId_;
                            this.bitField0_ &= -33;
                        } else {
                            ensureUpperBoundIdIsMutable();
                            this.upperBoundId_.addAll(typeParameter.upperBoundId_);
                        }
                    }
                    if (!typeParameter.annotation_.isEmpty()) {
                        if (this.annotation_.isEmpty()) {
                            this.annotation_ = typeParameter.annotation_;
                            this.bitField0_ &= -65;
                        } else {
                            ensureAnnotationIsMutable();
                            this.annotation_.addAll(typeParameter.annotation_);
                        }
                    }
                    mergeExtensionFields(typeParameter);
                    setUnknownFields(getUnknownFields().concat(typeParameter.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                TypeParameter typeParameter;
                try {
                    try {
                        TypeParameter parsePartialFrom = TypeParameter.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        typeParameter = (TypeParameter) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (typeParameter != null) {
                                mergeFrom(typeParameter);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    typeParameter = null;
                    if (typeParameter != null) {
                    }
                    throw th;
                }
            }

            public Builder setId(int i2) {
                this.bitField0_ |= 1;
                this.id_ = i2;
                return this;
            }

            public Builder setName(int i2) {
                this.bitField0_ |= 2;
                this.name_ = i2;
                return this;
            }

            public Builder setReified(boolean z) {
                this.bitField0_ |= 4;
                this.reified_ = z;
                return this;
            }

            public Builder setVariance(Variance variance) {
                variance.getClass();
                this.bitField0_ |= 8;
                this.variance_ = variance;
                return this;
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public enum Variance implements Internal.EnumLite {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2);

            private static Internal.EnumLiteMap<Variance> internalValueMap = new Internal.EnumLiteMap<Variance>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameter.Variance.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                public Variance findValueByNumber(int i2) {
                    return Variance.valueOf(i2);
                }
            };
            private final int value;

            Variance(int i2, int i3) {
                this.value = i3;
            }

            public static Variance valueOf(int i2) {
                if (i2 == 0) {
                    return IN;
                }
                if (i2 == 1) {
                    return OUT;
                }
                if (i2 != 2) {
                    return null;
                }
                return INV;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            TypeParameter typeParameter = new TypeParameter(true);
            defaultInstance = typeParameter;
            typeParameter.initFields();
        }

        private TypeParameter(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            List list;
            Object obj;
            Object obj2;
            this.upperBoundIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            int i2 = 0;
            while (!z) {
                try {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag == 8) {
                                    this.bitField0_ |= 1;
                                    this.id_ = codedInputStream.readInt32();
                                } else if (readTag == 16) {
                                    this.bitField0_ |= 2;
                                    this.name_ = codedInputStream.readInt32();
                                } else if (readTag == 24) {
                                    this.bitField0_ |= 4;
                                    this.reified_ = codedInputStream.readBool();
                                } else if (readTag != 32) {
                                    if (readTag == 42) {
                                        if ((i2 & 16) != 16) {
                                            this.upperBound_ = new ArrayList();
                                            i2 |= 16;
                                        }
                                        list = this.upperBound_;
                                        obj = Type.PARSER;
                                    } else if (readTag == 48) {
                                        if ((i2 & 32) != 32) {
                                            this.upperBoundId_ = new ArrayList();
                                            i2 |= 32;
                                        }
                                        list = this.upperBoundId_;
                                        obj2 = Integer.valueOf(codedInputStream.readInt32());
                                        list.add(obj2);
                                    } else if (readTag == 50) {
                                        int pushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                        if ((i2 & 32) != 32 && codedInputStream.getBytesUntilLimit() > 0) {
                                            this.upperBoundId_ = new ArrayList();
                                            i2 |= 32;
                                        }
                                        while (codedInputStream.getBytesUntilLimit() > 0) {
                                            this.upperBoundId_.add(Integer.valueOf(codedInputStream.readInt32()));
                                        }
                                        codedInputStream.popLimit(pushLimit);
                                    } else if (readTag == 802) {
                                        if ((i2 & 64) != 64) {
                                            this.annotation_ = new ArrayList();
                                            i2 |= 64;
                                        }
                                        list = this.annotation_;
                                        obj = Annotation.PARSER;
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                    obj2 = codedInputStream.readMessage((Parser<Object>) obj, extensionRegistryLite);
                                    list.add(obj2);
                                } else {
                                    int readEnum = codedInputStream.readEnum();
                                    Variance valueOf = Variance.valueOf(readEnum);
                                    if (valueOf == null) {
                                        newInstance.writeRawVarint32(readTag);
                                        newInstance.writeRawVarint32(readEnum);
                                    } else {
                                        this.bitField0_ |= 8;
                                        this.variance_ = valueOf;
                                    }
                                }
                            }
                            z = true;
                        } catch (Throwable th) {
                            if ((i2 & 16) == 16) {
                                this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
                            }
                            if ((i2 & 32) == 32) {
                                this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
                            }
                            if ((i2 & 64) == 64) {
                                this.annotation_ = Collections.unmodifiableList(this.annotation_);
                            }
                            try {
                                newInstance.flush();
                            } catch (IOException unused) {
                            }
                            this.unknownFields = newOutput.toByteString();
                            makeExtensionsImmutable();
                            throw th;
                        }
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if ((i2 & 16) == 16) {
                this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
            }
            if ((i2 & 32) == 32) {
                this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
            }
            if ((i2 & 64) == 64) {
                this.annotation_ = Collections.unmodifiableList(this.annotation_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private TypeParameter(GeneratedMessageLite.ExtendableBuilder<TypeParameter, ?> extendableBuilder) {
            super(extendableBuilder);
            this.upperBoundIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private TypeParameter(boolean z) {
            this.upperBoundIdMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static TypeParameter getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.id_ = 0;
            this.name_ = 0;
            this.reified_ = false;
            this.variance_ = Variance.INV;
            List list = Collections.EMPTY_LIST;
            this.upperBound_ = list;
            this.upperBoundId_ = list;
            this.annotation_ = list;
        }

        public static Builder newBuilder() {
            return Builder.access$7700();
        }

        public static Builder newBuilder(TypeParameter typeParameter) {
            return newBuilder().mergeFrom(typeParameter);
        }

        public Annotation getAnnotation(int i2) {
            return this.annotation_.get(i2);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public TypeParameter getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getId() {
            return this.id_;
        }

        public int getName() {
            return this.name_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<TypeParameter> getParserForType() {
            return PARSER;
        }

        public boolean getReified() {
            return this.reified_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.id_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                computeInt32Size += CodedOutputStream.computeInt32Size(2, this.name_);
            }
            if ((this.bitField0_ & 4) == 4) {
                computeInt32Size += CodedOutputStream.computeBoolSize(3, this.reified_);
            }
            if ((this.bitField0_ & 8) == 8) {
                computeInt32Size += CodedOutputStream.computeEnumSize(4, this.variance_.getNumber());
            }
            for (int i3 = 0; i3 < this.upperBound_.size(); i3++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(5, this.upperBound_.get(i3));
            }
            int i4 = 0;
            for (int i5 = 0; i5 < this.upperBoundId_.size(); i5++) {
                i4 += CodedOutputStream.computeInt32SizeNoTag(this.upperBoundId_.get(i5).intValue());
            }
            int i6 = computeInt32Size + i4;
            if (!getUpperBoundIdList().isEmpty()) {
                i6 = i6 + 1 + CodedOutputStream.computeInt32SizeNoTag(i4);
            }
            this.upperBoundIdMemoizedSerializedSize = i4;
            for (int i7 = 0; i7 < this.annotation_.size(); i7++) {
                i6 += CodedOutputStream.computeMessageSize(100, this.annotation_.get(i7));
            }
            int size = this.unknownFields.size() + extensionsSerializedSize() + i6;
            this.memoizedSerializedSize = size;
            return size;
        }

        public Type getUpperBound(int i2) {
            return this.upperBound_.get(i2);
        }

        public int getUpperBoundCount() {
            return this.upperBound_.size();
        }

        public List<Integer> getUpperBoundIdList() {
            return this.upperBoundId_;
        }

        public List<Type> getUpperBoundList() {
            return this.upperBound_;
        }

        public Variance getVariance() {
            return this.variance_;
        }

        public boolean hasId() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasName() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasReified() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasVariance() {
            return (this.bitField0_ & 8) == 8;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                if (hasId() && hasName()) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= getUpperBoundCount()) {
                            int i3 = 0;
                            while (true) {
                                if (i3 < getAnnotationCount()) {
                                    if (!getAnnotation(i3).isInitialized()) {
                                        break;
                                    }
                                    i3++;
                                } else if (extensionsAreInitialized()) {
                                    this.memoizedIsInitialized = (byte) 1;
                                    return true;
                                }
                            }
                        } else {
                            if (!getUpperBound(i2).isInitialized()) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
                this.memoizedIsInitialized = (byte) 0;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.id_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeInt32(2, this.name_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeBool(3, this.reified_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeEnum(4, this.variance_.getNumber());
            }
            for (int i2 = 0; i2 < this.upperBound_.size(); i2++) {
                codedOutputStream.writeMessage(5, this.upperBound_.get(i2));
            }
            if (getUpperBoundIdList().size() > 0) {
                codedOutputStream.writeRawVarint32(50);
                codedOutputStream.writeRawVarint32(this.upperBoundIdMemoizedSerializedSize);
            }
            for (int i3 = 0; i3 < this.upperBoundId_.size(); i3++) {
                codedOutputStream.writeInt32NoTag(this.upperBoundId_.get(i3).intValue());
            }
            for (int i4 = 0; i4 < this.annotation_.size(); i4++) {
                codedOutputStream.writeMessage(100, this.annotation_.get(i4));
            }
            newExtensionWriter.writeUntil(1000, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface TypeParameterOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class TypeTable extends GeneratedMessageLite implements TypeTableOrBuilder {
        public static Parser<TypeTable> PARSER = new AbstractParser<TypeTable>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public TypeTable parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new TypeTable(codedInputStream, extensionRegistryLite);
            }
        };
        private static final TypeTable defaultInstance;
        private int bitField0_;
        private int firstNullable_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<Type> type_;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<TypeTable, Builder> implements TypeTableOrBuilder {
            private int bitField0_;
            private List<Type> type_ = Collections.EMPTY_LIST;
            private int firstNullable_ = -1;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$12700() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureTypeIsMutable() {
                if ((this.bitField0_ & 1) != 1) {
                    this.type_ = new ArrayList(this.type_);
                    this.bitField0_ |= 1;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public TypeTable build() {
                TypeTable buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public TypeTable buildPartial() {
                TypeTable typeTable = new TypeTable(this);
                int i2 = this.bitField0_;
                if ((i2 & 1) == 1) {
                    this.type_ = Collections.unmodifiableList(this.type_);
                    this.bitField0_ &= -2;
                }
                typeTable.type_ = this.type_;
                int i3 = (i2 & 2) != 2 ? 0 : 1;
                typeTable.firstNullable_ = this.firstNullable_;
                typeTable.bitField0_ = i3;
                return typeTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public TypeTable getDefaultInstanceForType() {
                return TypeTable.getDefaultInstance();
            }

            public Type getType(int i2) {
                return this.type_.get(i2);
            }

            public int getTypeCount() {
                return this.type_.size();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                for (int i2 = 0; i2 < getTypeCount(); i2++) {
                    if (!getType(i2).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(TypeTable typeTable) {
                if (typeTable != TypeTable.getDefaultInstance()) {
                    if (!typeTable.type_.isEmpty()) {
                        if (this.type_.isEmpty()) {
                            this.type_ = typeTable.type_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureTypeIsMutable();
                            this.type_.addAll(typeTable.type_);
                        }
                    }
                    if (typeTable.hasFirstNullable()) {
                        setFirstNullable(typeTable.getFirstNullable());
                    }
                    setUnknownFields(getUnknownFields().concat(typeTable.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                TypeTable typeTable;
                try {
                    try {
                        TypeTable parsePartialFrom = TypeTable.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        typeTable = (TypeTable) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (typeTable != null) {
                                mergeFrom(typeTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    typeTable = null;
                    if (typeTable != null) {
                    }
                    throw th;
                }
            }

            public Builder setFirstNullable(int i2) {
                this.bitField0_ |= 2;
                this.firstNullable_ = i2;
                return this;
            }
        }

        static {
            TypeTable typeTable = new TypeTable(true);
            defaultInstance = typeTable;
            typeTable.initFields();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private TypeTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            boolean z2 = false;
            while (!z) {
                try {
                    try {
                        try {
                            try {
                                int readTag = codedInputStream.readTag();
                                if (readTag != 0) {
                                    if (readTag == 10) {
                                        if (!z2) {
                                            this.type_ = new ArrayList();
                                            z2 = true;
                                        }
                                        this.type_.add(codedInputStream.readMessage(Type.PARSER, extensionRegistryLite));
                                    } else if (readTag == 16) {
                                        this.bitField0_ |= 1;
                                        this.firstNullable_ = codedInputStream.readInt32();
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                }
                                z = true;
                            } catch (Throwable th) {
                                if (z2) {
                                    this.type_ = Collections.unmodifiableList(this.type_);
                                }
                                try {
                                    newInstance.flush();
                                } catch (IOException unused) {
                                }
                                this.unknownFields = newOutput.toByteString();
                                makeExtensionsImmutable();
                                throw th;
                            }
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (InvalidProtocolBufferException e2) {
                        throw e2.setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (z2) {
                this.type_ = Collections.unmodifiableList(this.type_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private TypeTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private TypeTable(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static TypeTable getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.type_ = Collections.EMPTY_LIST;
            this.firstNullable_ = -1;
        }

        public static Builder newBuilder() {
            return Builder.access$12700();
        }

        public static Builder newBuilder(TypeTable typeTable) {
            return newBuilder().mergeFrom(typeTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public TypeTable getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFirstNullable() {
            return this.firstNullable_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<TypeTable> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.type_.size(); i4++) {
                i3 += CodedOutputStream.computeMessageSize(1, this.type_.get(i4));
            }
            if ((this.bitField0_ & 1) == 1) {
                i3 += CodedOutputStream.computeInt32Size(2, this.firstNullable_);
            }
            int size = this.unknownFields.size() + i3;
            this.memoizedSerializedSize = size;
            return size;
        }

        public Type getType(int i2) {
            return this.type_.get(i2);
        }

        public int getTypeCount() {
            return this.type_.size();
        }

        public List<Type> getTypeList() {
            return this.type_;
        }

        public boolean hasFirstNullable() {
            return (this.bitField0_ & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                for (int i2 = 0; i2 < getTypeCount(); i2++) {
                    if (!getType(i2).isInitialized()) {
                        this.memoizedIsInitialized = (byte) 0;
                    }
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i2 = 0; i2 < this.type_.size(); i2++) {
                codedOutputStream.writeMessage(1, this.type_.get(i2));
            }
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(2, this.firstNullable_);
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface TypeTableOrBuilder extends MessageLiteOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ValueParameter extends GeneratedMessageLite.ExtendableMessage<ValueParameter> implements ValueParameterOrBuilder {
        public static Parser<ValueParameter> PARSER = new AbstractParser<ValueParameter>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameter.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public ValueParameter parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new ValueParameter(codedInputStream, extensionRegistryLite);
            }
        };
        private static final ValueParameter defaultInstance;
        private Annotation.Argument.Value annotationParameterDefaultValue_;
        private List<Annotation> annotation_;
        private int bitField0_;
        private int flags_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int name_;
        private int typeId_;
        private Type type_;
        private final ByteString unknownFields;
        private int varargElementTypeId_;
        private Type varargElementType_;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<ValueParameter, Builder> implements ValueParameterOrBuilder {
            private int bitField0_;
            private int flags_;
            private int name_;
            private int typeId_;
            private int varargElementTypeId_;
            private Type type_ = Type.getDefaultInstance();
            private Type varargElementType_ = Type.getDefaultInstance();
            private List<Annotation> annotation_ = Collections.EMPTY_LIST;
            private Annotation.Argument.Value annotationParameterDefaultValue_ = Annotation.Argument.Value.getDefaultInstance();

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$19600() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureAnnotationIsMutable() {
                if ((this.bitField0_ & 64) != 64) {
                    this.annotation_ = new ArrayList(this.annotation_);
                    this.bitField0_ |= 64;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            public Builder addAllAnnotation(Iterable<? extends Annotation> iterable) {
                ensureAnnotationIsMutable();
                AbstractMessageLite.Builder.addAll(iterable, this.annotation_);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public ValueParameter build() {
                ValueParameter buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public ValueParameter buildPartial() {
                ValueParameter valueParameter = new ValueParameter(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                valueParameter.flags_ = this.flags_;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                valueParameter.name_ = this.name_;
                if ((i2 & 4) == 4) {
                    i3 |= 4;
                }
                valueParameter.type_ = this.type_;
                if ((i2 & 8) == 8) {
                    i3 |= 8;
                }
                valueParameter.typeId_ = this.typeId_;
                if ((i2 & 16) == 16) {
                    i3 |= 16;
                }
                valueParameter.varargElementType_ = this.varargElementType_;
                if ((i2 & 32) == 32) {
                    i3 |= 32;
                }
                valueParameter.varargElementTypeId_ = this.varargElementTypeId_;
                if ((this.bitField0_ & 64) == 64) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                    this.bitField0_ &= -65;
                }
                valueParameter.annotation_ = this.annotation_;
                if ((i2 & 128) == 128) {
                    i3 |= 64;
                }
                valueParameter.annotationParameterDefaultValue_ = this.annotationParameterDefaultValue_;
                valueParameter.bitField0_ = i3;
                return valueParameter;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder, kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            public Annotation getAnnotation(int i2) {
                return this.annotation_.get(i2);
            }

            public int getAnnotationCount() {
                return this.annotation_.size();
            }

            public Annotation.Argument.Value getAnnotationParameterDefaultValue() {
                return this.annotationParameterDefaultValue_;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public ValueParameter getDefaultInstanceForType() {
                return ValueParameter.getDefaultInstance();
            }

            public Type getType() {
                return this.type_;
            }

            public Type getVarargElementType() {
                return this.varargElementType_;
            }

            public boolean hasAnnotationParameterDefaultValue() {
                return (this.bitField0_ & 128) == 128;
            }

            public boolean hasName() {
                return (this.bitField0_ & 2) == 2;
            }

            public boolean hasType() {
                return (this.bitField0_ & 4) == 4;
            }

            public boolean hasVarargElementType() {
                return (this.bitField0_ & 16) == 16;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                if (!hasName()) {
                    return false;
                }
                if (hasType() && !getType().isInitialized()) {
                    return false;
                }
                if (hasVarargElementType() && !getVarargElementType().isInitialized()) {
                    return false;
                }
                for (int i2 = 0; i2 < getAnnotationCount(); i2++) {
                    if (!getAnnotation(i2).isInitialized()) {
                        return false;
                    }
                }
                return (!hasAnnotationParameterDefaultValue() || getAnnotationParameterDefaultValue().isInitialized()) && extensionsAreInitialized();
            }

            public Builder mergeAnnotationParameterDefaultValue(Annotation.Argument.Value value) {
                if ((this.bitField0_ & 128) == 128 && this.annotationParameterDefaultValue_ != Annotation.Argument.Value.getDefaultInstance()) {
                    value = Annotation.Argument.Value.newBuilder(this.annotationParameterDefaultValue_).mergeFrom(value).buildPartial();
                }
                this.annotationParameterDefaultValue_ = value;
                this.bitField0_ |= 128;
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(ValueParameter valueParameter) {
                if (valueParameter != ValueParameter.getDefaultInstance()) {
                    if (valueParameter.hasFlags()) {
                        setFlags(valueParameter.getFlags());
                    }
                    if (valueParameter.hasName()) {
                        setName(valueParameter.getName());
                    }
                    if (valueParameter.hasType()) {
                        mergeType(valueParameter.getType());
                    }
                    if (valueParameter.hasTypeId()) {
                        setTypeId(valueParameter.getTypeId());
                    }
                    if (valueParameter.hasVarargElementType()) {
                        mergeVarargElementType(valueParameter.getVarargElementType());
                    }
                    if (valueParameter.hasVarargElementTypeId()) {
                        setVarargElementTypeId(valueParameter.getVarargElementTypeId());
                    }
                    if (!valueParameter.annotation_.isEmpty()) {
                        if (this.annotation_.isEmpty()) {
                            this.annotation_ = valueParameter.annotation_;
                            this.bitField0_ &= -65;
                        } else {
                            ensureAnnotationIsMutable();
                            this.annotation_.addAll(valueParameter.annotation_);
                        }
                    }
                    if (valueParameter.hasAnnotationParameterDefaultValue()) {
                        mergeAnnotationParameterDefaultValue(valueParameter.getAnnotationParameterDefaultValue());
                    }
                    mergeExtensionFields(valueParameter);
                    setUnknownFields(getUnknownFields().concat(valueParameter.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                ValueParameter valueParameter;
                try {
                    try {
                        ValueParameter parsePartialFrom = ValueParameter.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        valueParameter = (ValueParameter) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (valueParameter != null) {
                                mergeFrom(valueParameter);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    valueParameter = null;
                    if (valueParameter != null) {
                    }
                    throw th;
                }
            }

            public Builder mergeType(Type type) {
                if ((this.bitField0_ & 4) == 4 && this.type_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.type_).mergeFrom(type).buildPartial();
                }
                this.type_ = type;
                this.bitField0_ |= 4;
                return this;
            }

            public Builder mergeVarargElementType(Type type) {
                if ((this.bitField0_ & 16) == 16 && this.varargElementType_ != Type.getDefaultInstance()) {
                    type = Type.newBuilder(this.varargElementType_).mergeFrom(type).buildPartial();
                }
                this.varargElementType_ = type;
                this.bitField0_ |= 16;
                return this;
            }

            public Builder setAnnotationParameterDefaultValue(Annotation.Argument.Value value) {
                value.getClass();
                this.annotationParameterDefaultValue_ = value;
                this.bitField0_ |= 128;
                return this;
            }

            public Builder setFlags(int i2) {
                this.bitField0_ |= 1;
                this.flags_ = i2;
                return this;
            }

            public Builder setName(int i2) {
                this.bitField0_ |= 2;
                this.name_ = i2;
                return this;
            }

            public Builder setType(Type type) {
                type.getClass();
                this.type_ = type;
                this.bitField0_ |= 4;
                return this;
            }

            public Builder setTypeId(int i2) {
                this.bitField0_ |= 8;
                this.typeId_ = i2;
                return this;
            }

            public Builder setVarargElementType(Type type) {
                type.getClass();
                this.varargElementType_ = type;
                this.bitField0_ |= 16;
                return this;
            }

            public Builder setVarargElementTypeId(int i2) {
                this.bitField0_ |= 32;
                this.varargElementTypeId_ = i2;
                return this;
            }
        }

        static {
            ValueParameter valueParameter = new ValueParameter(true);
            defaultInstance = valueParameter;
            valueParameter.initFields();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private ValueParameter(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            Object[] objArr = 0;
            while (!z) {
                try {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag == 8) {
                                    this.bitField0_ |= 1;
                                    this.flags_ = codedInputStream.readInt32();
                                } else if (readTag != 16) {
                                    if (readTag == 26) {
                                        Type.Builder builder = (this.bitField0_ & 4) == 4 ? this.type_.toBuilder() : null;
                                        Type type = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                        this.type_ = type;
                                        if (builder != null) {
                                            builder.mergeFrom(type);
                                            this.type_ = builder.buildPartial();
                                        }
                                        this.bitField0_ |= 4;
                                    } else if (readTag == 34) {
                                        Type.Builder builder2 = (this.bitField0_ & 16) == 16 ? this.varargElementType_.toBuilder() : null;
                                        Type type2 = (Type) codedInputStream.readMessage(Type.PARSER, extensionRegistryLite);
                                        this.varargElementType_ = type2;
                                        if (builder2 != null) {
                                            builder2.mergeFrom(type2);
                                            this.varargElementType_ = builder2.buildPartial();
                                        }
                                        this.bitField0_ |= 16;
                                    } else if (readTag == 40) {
                                        this.bitField0_ |= 8;
                                        this.typeId_ = codedInputStream.readInt32();
                                    } else if (readTag == 48) {
                                        this.bitField0_ |= 32;
                                        this.varargElementTypeId_ = codedInputStream.readInt32();
                                    } else if (readTag == 58) {
                                        if (objArr != '@') {
                                            this.annotation_ = new ArrayList();
                                            objArr = '@';
                                        }
                                        this.annotation_.add(codedInputStream.readMessage(Annotation.PARSER, extensionRegistryLite));
                                    } else if (readTag == 66) {
                                        Annotation.Argument.Value.Builder builder3 = (this.bitField0_ & 64) == 64 ? this.annotationParameterDefaultValue_.toBuilder() : null;
                                        Annotation.Argument.Value value = (Annotation.Argument.Value) codedInputStream.readMessage(Annotation.Argument.Value.PARSER, extensionRegistryLite);
                                        this.annotationParameterDefaultValue_ = value;
                                        if (builder3 != null) {
                                            builder3.mergeFrom(value);
                                            this.annotationParameterDefaultValue_ = builder3.buildPartial();
                                        }
                                        this.bitField0_ |= 64;
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                } else {
                                    this.bitField0_ |= 2;
                                    this.name_ = codedInputStream.readInt32();
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        } catch (IOException e2) {
                            throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (Throwable th) {
                        if (objArr == '@') {
                            this.annotation_ = Collections.unmodifiableList(this.annotation_);
                        }
                        try {
                            newInstance.flush();
                        } catch (IOException unused) {
                        }
                        this.unknownFields = newOutput.toByteString();
                        makeExtensionsImmutable();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (objArr == '@') {
                this.annotation_ = Collections.unmodifiableList(this.annotation_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private ValueParameter(GeneratedMessageLite.ExtendableBuilder<ValueParameter, ?> extendableBuilder) {
            super(extendableBuilder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = extendableBuilder.getUnknownFields();
        }

        private ValueParameter(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static ValueParameter getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.flags_ = 0;
            this.name_ = 0;
            this.type_ = Type.getDefaultInstance();
            this.typeId_ = 0;
            this.varargElementType_ = Type.getDefaultInstance();
            this.varargElementTypeId_ = 0;
            this.annotation_ = Collections.EMPTY_LIST;
            this.annotationParameterDefaultValue_ = Annotation.Argument.Value.getDefaultInstance();
        }

        public static Builder newBuilder() {
            return Builder.access$19600();
        }

        public static Builder newBuilder(ValueParameter valueParameter) {
            return newBuilder().mergeFrom(valueParameter);
        }

        public Annotation getAnnotation(int i2) {
            return this.annotation_.get(i2);
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public List<Annotation> getAnnotationList() {
            return this.annotation_;
        }

        public Annotation.Argument.Value getAnnotationParameterDefaultValue() {
            return this.annotationParameterDefaultValue_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public ValueParameter getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getFlags() {
            return this.flags_;
        }

        public int getName() {
            return this.name_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<ValueParameter> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.flags_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                computeInt32Size += CodedOutputStream.computeInt32Size(2, this.name_);
            }
            if ((this.bitField0_ & 4) == 4) {
                computeInt32Size += CodedOutputStream.computeMessageSize(3, this.type_);
            }
            if ((this.bitField0_ & 16) == 16) {
                computeInt32Size += CodedOutputStream.computeMessageSize(4, this.varargElementType_);
            }
            if ((this.bitField0_ & 8) == 8) {
                computeInt32Size += CodedOutputStream.computeInt32Size(5, this.typeId_);
            }
            if ((this.bitField0_ & 32) == 32) {
                computeInt32Size += CodedOutputStream.computeInt32Size(6, this.varargElementTypeId_);
            }
            for (int i3 = 0; i3 < this.annotation_.size(); i3++) {
                computeInt32Size += CodedOutputStream.computeMessageSize(7, this.annotation_.get(i3));
            }
            if ((this.bitField0_ & 64) == 64) {
                computeInt32Size += CodedOutputStream.computeMessageSize(8, this.annotationParameterDefaultValue_);
            }
            int size = this.unknownFields.size() + extensionsSerializedSize() + computeInt32Size;
            this.memoizedSerializedSize = size;
            return size;
        }

        public Type getType() {
            return this.type_;
        }

        public int getTypeId() {
            return this.typeId_;
        }

        public Type getVarargElementType() {
            return this.varargElementType_;
        }

        public int getVarargElementTypeId() {
            return this.varargElementTypeId_;
        }

        public boolean hasAnnotationParameterDefaultValue() {
            return (this.bitField0_ & 64) == 64;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasName() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasType() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasTypeId() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasVarargElementType() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasVarargElementTypeId() {
            return (this.bitField0_ & 32) == 32;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b != 0) {
                if (hasName() && ((!hasType() || getType().isInitialized()) && (!hasVarargElementType() || getVarargElementType().isInitialized()))) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < getAnnotationCount()) {
                            if (!getAnnotation(i2).isInitialized()) {
                                break;
                            }
                            i2++;
                        } else if ((!hasAnnotationParameterDefaultValue() || getAnnotationParameterDefaultValue().isInitialized()) && extensionsAreInitialized()) {
                            this.memoizedIsInitialized = (byte) 1;
                            return true;
                        }
                    }
                }
                this.memoizedIsInitialized = (byte) 0;
            }
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            GeneratedMessageLite.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter = newExtensionWriter();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.flags_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeInt32(2, this.name_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeMessage(3, this.type_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.writeMessage(4, this.varargElementType_);
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeInt32(5, this.typeId_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.writeInt32(6, this.varargElementTypeId_);
            }
            for (int i2 = 0; i2 < this.annotation_.size(); i2++) {
                codedOutputStream.writeMessage(7, this.annotation_.get(i2));
            }
            if ((this.bitField0_ & 64) == 64) {
                codedOutputStream.writeMessage(8, this.annotationParameterDefaultValue_);
            }
            newExtensionWriter.writeUntil(m31.DEFAULT_DRAG_ANIMATION_DURATION, codedOutputStream);
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface ValueParameterOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class VersionRequirement extends GeneratedMessageLite implements VersionRequirementOrBuilder {
        public static Parser<VersionRequirement> PARSER = new AbstractParser<VersionRequirement>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public VersionRequirement parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new VersionRequirement(codedInputStream, extensionRegistryLite);
            }
        };
        private static final VersionRequirement defaultInstance;
        private int bitField0_;
        private int errorCode_;
        private Level level_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private int message_;
        private final ByteString unknownFields;
        private int versionFull_;
        private VersionKind versionKind_;
        private int version_;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirement, Builder> implements VersionRequirementOrBuilder {
            private int bitField0_;
            private int errorCode_;
            private int message_;
            private int versionFull_;
            private int version_;
            private Level level_ = Level.ERROR;
            private VersionKind versionKind_ = VersionKind.LANGUAGE_VERSION;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$23100() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public VersionRequirement build() {
                VersionRequirement buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public VersionRequirement buildPartial() {
                VersionRequirement versionRequirement = new VersionRequirement(this);
                int i2 = this.bitField0_;
                int i3 = (i2 & 1) != 1 ? 0 : 1;
                versionRequirement.version_ = this.version_;
                if ((i2 & 2) == 2) {
                    i3 |= 2;
                }
                versionRequirement.versionFull_ = this.versionFull_;
                if ((i2 & 4) == 4) {
                    i3 |= 4;
                }
                versionRequirement.level_ = this.level_;
                if ((i2 & 8) == 8) {
                    i3 |= 8;
                }
                versionRequirement.errorCode_ = this.errorCode_;
                if ((i2 & 16) == 16) {
                    i3 |= 16;
                }
                versionRequirement.message_ = this.message_;
                if ((i2 & 32) == 32) {
                    i3 |= 32;
                }
                versionRequirement.versionKind_ = this.versionKind_;
                versionRequirement.bitField0_ = i3;
                return versionRequirement;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public VersionRequirement getDefaultInstanceForType() {
                return VersionRequirement.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(VersionRequirement versionRequirement) {
                if (versionRequirement != VersionRequirement.getDefaultInstance()) {
                    if (versionRequirement.hasVersion()) {
                        setVersion(versionRequirement.getVersion());
                    }
                    if (versionRequirement.hasVersionFull()) {
                        setVersionFull(versionRequirement.getVersionFull());
                    }
                    if (versionRequirement.hasLevel()) {
                        setLevel(versionRequirement.getLevel());
                    }
                    if (versionRequirement.hasErrorCode()) {
                        setErrorCode(versionRequirement.getErrorCode());
                    }
                    if (versionRequirement.hasMessage()) {
                        setMessage(versionRequirement.getMessage());
                    }
                    if (versionRequirement.hasVersionKind()) {
                        setVersionKind(versionRequirement.getVersionKind());
                    }
                    setUnknownFields(getUnknownFields().concat(versionRequirement.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                VersionRequirement versionRequirement;
                try {
                    try {
                        VersionRequirement parsePartialFrom = VersionRequirement.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        versionRequirement = (VersionRequirement) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (versionRequirement != null) {
                                mergeFrom(versionRequirement);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    versionRequirement = null;
                    if (versionRequirement != null) {
                    }
                    throw th;
                }
            }

            public Builder setErrorCode(int i2) {
                this.bitField0_ |= 8;
                this.errorCode_ = i2;
                return this;
            }

            public Builder setLevel(Level level) {
                level.getClass();
                this.bitField0_ |= 4;
                this.level_ = level;
                return this;
            }

            public Builder setMessage(int i2) {
                this.bitField0_ |= 16;
                this.message_ = i2;
                return this;
            }

            public Builder setVersion(int i2) {
                this.bitField0_ |= 1;
                this.version_ = i2;
                return this;
            }

            public Builder setVersionFull(int i2) {
                this.bitField0_ |= 2;
                this.versionFull_ = i2;
                return this;
            }

            public Builder setVersionKind(VersionKind versionKind) {
                versionKind.getClass();
                this.bitField0_ |= 32;
                this.versionKind_ = versionKind;
                return this;
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public enum Level implements Internal.EnumLite {
            WARNING(0, 0),
            ERROR(1, 1),
            HIDDEN(2, 2);

            private static Internal.EnumLiteMap<Level> internalValueMap = new Internal.EnumLiteMap<Level>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.Level.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                public Level findValueByNumber(int i2) {
                    return Level.valueOf(i2);
                }
            };
            private final int value;

            Level(int i2, int i3) {
                this.value = i3;
            }

            public static Level valueOf(int i2) {
                if (i2 == 0) {
                    return WARNING;
                }
                if (i2 == 1) {
                    return ERROR;
                }
                if (i2 != 2) {
                    return null;
                }
                return HIDDEN;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public enum VersionKind implements Internal.EnumLite {
            LANGUAGE_VERSION(0, 0),
            COMPILER_VERSION(1, 1),
            API_VERSION(2, 2);

            private static Internal.EnumLiteMap<VersionKind> internalValueMap = new Internal.EnumLiteMap<VersionKind>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.VersionKind.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
                public VersionKind findValueByNumber(int i2) {
                    return VersionKind.valueOf(i2);
                }
            };
            private final int value;

            VersionKind(int i2, int i3) {
                this.value = i3;
            }

            public static VersionKind valueOf(int i2) {
                if (i2 == 0) {
                    return LANGUAGE_VERSION;
                }
                if (i2 == 1) {
                    return COMPILER_VERSION;
                }
                if (i2 != 2) {
                    return null;
                }
                return API_VERSION;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            VersionRequirement versionRequirement = new VersionRequirement(true);
            defaultInstance = versionRequirement;
            versionRequirement.initFields();
        }

        private VersionRequirement(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            int readEnum;
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            while (!z) {
                try {
                    try {
                        try {
                            try {
                                int readTag = codedInputStream.readTag();
                                if (readTag != 0) {
                                    if (readTag == 8) {
                                        this.bitField0_ |= 1;
                                        this.version_ = codedInputStream.readInt32();
                                    } else if (readTag == 16) {
                                        this.bitField0_ |= 2;
                                        this.versionFull_ = codedInputStream.readInt32();
                                    } else if (readTag == 24) {
                                        readEnum = codedInputStream.readEnum();
                                        Level valueOf = Level.valueOf(readEnum);
                                        if (valueOf == null) {
                                            newInstance.writeRawVarint32(readTag);
                                            newInstance.writeRawVarint32(readEnum);
                                        } else {
                                            this.bitField0_ |= 4;
                                            this.level_ = valueOf;
                                        }
                                    } else if (readTag == 32) {
                                        this.bitField0_ |= 8;
                                        this.errorCode_ = codedInputStream.readInt32();
                                    } else if (readTag == 40) {
                                        this.bitField0_ |= 16;
                                        this.message_ = codedInputStream.readInt32();
                                    } else if (readTag == 48) {
                                        readEnum = codedInputStream.readEnum();
                                        VersionKind valueOf2 = VersionKind.valueOf(readEnum);
                                        if (valueOf2 != null) {
                                            this.bitField0_ |= 32;
                                            this.versionKind_ = valueOf2;
                                        } else {
                                            newInstance.writeRawVarint32(readTag);
                                            newInstance.writeRawVarint32(readEnum);
                                        }
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                }
                                z = true;
                            } catch (Throwable th) {
                                try {
                                    newInstance.flush();
                                } catch (IOException unused) {
                                }
                                this.unknownFields = newOutput.toByteString();
                                makeExtensionsImmutable();
                                throw th;
                            }
                        } catch (InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        }
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
            }
            this.unknownFields = newOutput.toByteString();
            makeExtensionsImmutable();
        }

        private VersionRequirement(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private VersionRequirement(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static VersionRequirement getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.version_ = 0;
            this.versionFull_ = 0;
            this.level_ = Level.ERROR;
            this.errorCode_ = 0;
            this.message_ = 0;
            this.versionKind_ = VersionKind.LANGUAGE_VERSION;
        }

        public static Builder newBuilder() {
            return Builder.access$23100();
        }

        public static Builder newBuilder(VersionRequirement versionRequirement) {
            return newBuilder().mergeFrom(versionRequirement);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public VersionRequirement getDefaultInstanceForType() {
            return defaultInstance;
        }

        public int getErrorCode() {
            return this.errorCode_;
        }

        public Level getLevel() {
            return this.level_;
        }

        public int getMessage() {
            return this.message_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<VersionRequirement> getParserForType() {
            return PARSER;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.version_) : 0;
            if ((this.bitField0_ & 2) == 2) {
                computeInt32Size += CodedOutputStream.computeInt32Size(2, this.versionFull_);
            }
            if ((this.bitField0_ & 4) == 4) {
                computeInt32Size += CodedOutputStream.computeEnumSize(3, this.level_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                computeInt32Size += CodedOutputStream.computeInt32Size(4, this.errorCode_);
            }
            if ((this.bitField0_ & 16) == 16) {
                computeInt32Size += CodedOutputStream.computeInt32Size(5, this.message_);
            }
            if ((this.bitField0_ & 32) == 32) {
                computeInt32Size += CodedOutputStream.computeEnumSize(6, this.versionKind_.getNumber());
            }
            int size = computeInt32Size + this.unknownFields.size();
            this.memoizedSerializedSize = size;
            return size;
        }

        public int getVersion() {
            return this.version_;
        }

        public int getVersionFull() {
            return this.versionFull_;
        }

        public VersionKind getVersionKind() {
            return this.versionKind_;
        }

        public boolean hasErrorCode() {
            return (this.bitField0_ & 8) == 8;
        }

        public boolean hasLevel() {
            return (this.bitField0_ & 4) == 4;
        }

        public boolean hasMessage() {
            return (this.bitField0_ & 16) == 16;
        }

        public boolean hasVersion() {
            return (this.bitField0_ & 1) == 1;
        }

        public boolean hasVersionFull() {
            return (this.bitField0_ & 2) == 2;
        }

        public boolean hasVersionKind() {
            return (this.bitField0_ & 32) == 32;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.version_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeInt32(2, this.versionFull_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeEnum(3, this.level_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeInt32(4, this.errorCode_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.writeInt32(5, this.message_);
            }
            if ((this.bitField0_ & 32) == 32) {
                codedOutputStream.writeEnum(6, this.versionKind_.getNumber());
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface VersionRequirementOrBuilder extends MessageLiteOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class VersionRequirementTable extends GeneratedMessageLite implements VersionRequirementTableOrBuilder {
        public static Parser<VersionRequirementTable> PARSER = new AbstractParser<VersionRequirementTable>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable.1
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Parser
            public VersionRequirementTable parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return new VersionRequirementTable(codedInputStream, extensionRegistryLite);
            }
        };
        private static final VersionRequirementTable defaultInstance;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<VersionRequirement> requirement_;
        private final ByteString unknownFields;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirementTable, Builder> implements VersionRequirementTableOrBuilder {
            private int bitField0_;
            private List<VersionRequirement> requirement_ = Collections.EMPTY_LIST;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public static /* synthetic */ Builder access$24200() {
                return create();
            }

            private static Builder create() {
                return new Builder();
            }

            private void ensureRequirementIsMutable() {
                if ((this.bitField0_ & 1) != 1) {
                    this.requirement_ = new ArrayList(this.requirement_);
                    this.bitField0_ |= 1;
                }
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            public VersionRequirementTable build() {
                VersionRequirementTable buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public VersionRequirementTable buildPartial() {
                VersionRequirementTable versionRequirementTable = new VersionRequirementTable(this);
                if ((this.bitField0_ & 1) == 1) {
                    this.requirement_ = Collections.unmodifiableList(this.requirement_);
                    this.bitField0_ &= -2;
                }
                versionRequirementTable.requirement_ = this.requirement_;
                return versionRequirementTable;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public Builder mo11011clone() {
                return create().mergeFrom(buildPartial());
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public VersionRequirementTable getDefaultInstanceForType() {
                return VersionRequirementTable.getDefaultInstance();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder
            public Builder mergeFrom(VersionRequirementTable versionRequirementTable) {
                if (versionRequirementTable != VersionRequirementTable.getDefaultInstance()) {
                    if (!versionRequirementTable.requirement_.isEmpty()) {
                        if (this.requirement_.isEmpty()) {
                            this.requirement_ = versionRequirementTable.requirement_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureRequirementIsMutable();
                            this.requirement_.addAll(versionRequirementTable.requirement_);
                        }
                    }
                    setUnknownFields(getUnknownFields().concat(versionRequirementTable.unknownFields));
                }
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                VersionRequirementTable versionRequirementTable;
                try {
                    try {
                        VersionRequirementTable parsePartialFrom = VersionRequirementTable.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (parsePartialFrom != null) {
                            mergeFrom(parsePartialFrom);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e) {
                        versionRequirementTable = (VersionRequirementTable) e.getUnfinishedMessage();
                        try {
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            if (versionRequirementTable != null) {
                                mergeFrom(versionRequirementTable);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    versionRequirementTable = null;
                    if (versionRequirementTable != null) {
                    }
                    throw th;
                }
            }
        }

        static {
            VersionRequirementTable versionRequirementTable = new VersionRequirementTable(true);
            defaultInstance = versionRequirementTable;
            versionRequirementTable.initFields();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private VersionRequirementTable(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            initFields();
            ByteString.Output newOutput = ByteString.newOutput();
            CodedOutputStream newInstance = CodedOutputStream.newInstance(newOutput, 1);
            boolean z = false;
            boolean z2 = false;
            while (!z) {
                try {
                    try {
                        try {
                            try {
                                int readTag = codedInputStream.readTag();
                                if (readTag != 0) {
                                    if (readTag == 10) {
                                        if (!z2) {
                                            this.requirement_ = new ArrayList();
                                            z2 = true;
                                        }
                                        this.requirement_.add(codedInputStream.readMessage(VersionRequirement.PARSER, extensionRegistryLite));
                                    } else if (!parseUnknownField(codedInputStream, newInstance, extensionRegistryLite, readTag)) {
                                    }
                                }
                                z = true;
                            } catch (Throwable th) {
                                if (z2) {
                                    this.requirement_ = Collections.unmodifiableList(this.requirement_);
                                }
                                try {
                                    newInstance.flush();
                                } catch (IOException unused) {
                                }
                                this.unknownFields = newOutput.toByteString();
                                makeExtensionsImmutable();
                                throw th;
                            }
                        } catch (IOException e) {
                            throw new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this);
                        }
                    } catch (InvalidProtocolBufferException e2) {
                        throw e2.setUnfinishedMessage(this);
                    }
                } catch (Throwable th2) {
                    this.unknownFields = newOutput.toByteString();
                    throw th2;
                }
            }
            if (z2) {
                this.requirement_ = Collections.unmodifiableList(this.requirement_);
            }
            try {
                newInstance.flush();
            } catch (IOException unused2) {
                this.unknownFields = newOutput.toByteString();
                makeExtensionsImmutable();
            }
        }

        private VersionRequirementTable(GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private VersionRequirementTable(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static VersionRequirementTable getDefaultInstance() {
            return defaultInstance;
        }

        private void initFields() {
            this.requirement_ = Collections.EMPTY_LIST;
        }

        public static Builder newBuilder() {
            return Builder.access$24200();
        }

        public static Builder newBuilder(VersionRequirementTable versionRequirementTable) {
            return newBuilder().mergeFrom(versionRequirementTable);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public VersionRequirementTable getDefaultInstanceForType() {
            return defaultInstance;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Parser<VersionRequirementTable> getParserForType() {
            return PARSER;
        }

        public int getRequirementCount() {
            return this.requirement_.size();
        }

        public List<VersionRequirement> getRequirementList() {
            return this.requirement_;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSerializedSize;
            if (i2 != -1) {
                return i2;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.requirement_.size(); i4++) {
                i3 += CodedOutputStream.computeMessageSize(1, this.requirement_.get(i4));
            }
            int size = this.unknownFields.size() + i3;
            this.memoizedSerializedSize = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public Builder toBuilder() {
            return newBuilder(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            getSerializedSize();
            for (int i2 = 0; i2 < this.requirement_.size(); i2++) {
                codedOutputStream.writeMessage(1, this.requirement_.get(i2));
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface VersionRequirementTableOrBuilder extends MessageLiteOrBuilder {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public enum Visibility implements Internal.EnumLite {
        INTERNAL(0, 0),
        PRIVATE(1, 1),
        PROTECTED(2, 2),
        PUBLIC(3, 3),
        PRIVATE_TO_THIS(4, 4),
        LOCAL(5, 5);

        private static Internal.EnumLiteMap<Visibility> internalValueMap = new Internal.EnumLiteMap<Visibility>() { // from class: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Visibility.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap
            public Visibility findValueByNumber(int i2) {
                return Visibility.valueOf(i2);
            }
        };
        private final int value;

        Visibility(int i2, int i3) {
            this.value = i3;
        }

        public static Visibility valueOf(int i2) {
            if (i2 == 0) {
                return INTERNAL;
            }
            if (i2 == 1) {
                return PRIVATE;
            }
            if (i2 == 2) {
                return PROTECTED;
            }
            if (i2 == 3) {
                return PUBLIC;
            }
            if (i2 == 4) {
                return PRIVATE_TO_THIS;
            }
            if (i2 != 5) {
                return null;
            }
            return LOCAL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }
    }
}
