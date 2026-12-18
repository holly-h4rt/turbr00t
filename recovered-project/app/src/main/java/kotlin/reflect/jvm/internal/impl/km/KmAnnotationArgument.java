package kotlin.reflect.jvm.internal.impl.km;

import i.g10;
import i.iw2;
import i.jk;
import i.jw2;
import i.kw2;
import i.lw2;
import i.y21;
import i.zw1;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class KmAnnotationArgument {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class AnnotationValue extends KmAnnotationArgument {
        private final KmAnnotation annotation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnnotationValue(KmAnnotation kmAnnotation) {
            super(null);
            kmAnnotation.getClass();
            this.annotation = kmAnnotation;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof AnnotationValue) && y21.m9980(this.annotation, ((AnnotationValue) obj).annotation);
            }
            return true;
        }

        public final KmAnnotation getAnnotation() {
            return this.annotation;
        }

        public int hashCode() {
            return this.annotation.hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument
        public String toString() {
            return "AnnotationValue(" + this.annotation + ')';
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ArrayKClassValue extends KmAnnotationArgument {
        private final int arrayDimensionCount;
        private final String className;
        private final String stringRepresentation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ArrayKClassValue(String str, int i2) {
            super(null);
            str.getClass();
            this.className = str;
            this.arrayDimensionCount = i2;
            if (i2 <= 0) {
                jk.m6316("ArrayKClassValue must have at least one dimension. For regular X::class argument, use KClassValue.");
                throw null;
            }
            StringBuilder sb = new StringBuilder("ArrayKClassValue(");
            for (int i3 = 0; i3 < i2; i3++) {
                sb.append("kotlin/Array<");
            }
            sb.append(this.className);
            int i4 = this.arrayDimensionCount;
            for (int i5 = 0; i5 < i4; i5++) {
                sb.append(">");
            }
            sb.append(")");
            this.stringRepresentation = sb.toString();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ArrayKClassValue) {
                ArrayKClassValue arrayKClassValue = (ArrayKClassValue) obj;
                if (y21.m9980(this.className, arrayKClassValue.className) && this.arrayDimensionCount == arrayKClassValue.arrayDimensionCount) {
                    return true;
                }
            }
            return false;
        }

        public final int getArrayDimensionCount() {
            return this.arrayDimensionCount;
        }

        public final String getClassName() {
            return this.className;
        }

        public int hashCode() {
            return Integer.hashCode(this.arrayDimensionCount) + (this.className.hashCode() * 31);
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument
        public String toString() {
            return this.stringRepresentation;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ArrayValue extends KmAnnotationArgument {
        private final List<KmAnnotationArgument> elements;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ArrayValue(List<? extends KmAnnotationArgument> list) {
            super(null);
            list.getClass();
            this.elements = list;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof ArrayValue) && y21.m9980(this.elements, ((ArrayValue) obj).elements);
            }
            return true;
        }

        public final List<KmAnnotationArgument> getElements() {
            return this.elements;
        }

        public int hashCode() {
            return this.elements.hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument
        public String toString() {
            return "ArrayValue(" + this.elements + ')';
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class BooleanValue extends LiteralValue<Boolean> {
        private final boolean value;

        public BooleanValue(boolean z) {
            super(null);
            this.value = z;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof BooleanValue) && this.value == ((BooleanValue) obj).value;
            }
            return true;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public Boolean getValue() {
            return Boolean.valueOf(this.value);
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ByteValue extends LiteralValue<Byte> {
        private final byte value;

        public ByteValue(byte b) {
            super(null);
            this.value = b;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof ByteValue) && this.value == ((ByteValue) obj).value;
            }
            return true;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public Byte getValue() {
            return Byte.valueOf(this.value);
        }

        public int hashCode() {
            return Byte.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class CharValue extends LiteralValue<Character> {
        private final char value;

        public CharValue(char c) {
            super(null);
            this.value = c;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof CharValue) && this.value == ((CharValue) obj).value;
            }
            return true;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public Character getValue() {
            return Character.valueOf(this.value);
        }

        public int hashCode() {
            return Character.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class DoubleValue extends LiteralValue<Double> {
        private final double value;

        public DoubleValue(double d) {
            super(null);
            this.value = d;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof DoubleValue) && Double.compare(this.value, ((DoubleValue) obj).value) == 0;
            }
            return true;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public Double getValue() {
            return Double.valueOf(this.value);
        }

        public int hashCode() {
            return Double.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class EnumValue extends KmAnnotationArgument {
        private final String enumClassName;
        private final String enumEntryName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EnumValue(String str, String str2) {
            super(null);
            str.getClass();
            str2.getClass();
            this.enumClassName = str;
            this.enumEntryName = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof EnumValue) {
                EnumValue enumValue = (EnumValue) obj;
                if (y21.m9980(this.enumClassName, enumValue.enumClassName) && y21.m9980(this.enumEntryName, enumValue.enumEntryName)) {
                    return true;
                }
            }
            return false;
        }

        public final String getEnumClassName() {
            return this.enumClassName;
        }

        public final String getEnumEntryName() {
            return this.enumEntryName;
        }

        public int hashCode() {
            return this.enumEntryName.hashCode() + (this.enumClassName.hashCode() * 31);
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument
        public String toString() {
            StringBuilder sb = new StringBuilder("EnumValue(");
            sb.append(this.enumClassName);
            sb.append('.');
            return zw1.m10446(sb, this.enumEntryName, ')');
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class FloatValue extends LiteralValue<Float> {
        private final float value;

        public FloatValue(float f) {
            super(null);
            this.value = f;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof FloatValue) && Float.compare(this.value, ((FloatValue) obj).value) == 0;
            }
            return true;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public Float getValue() {
            return Float.valueOf(this.value);
        }

        public int hashCode() {
            return Float.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class IntValue extends LiteralValue<Integer> {
        private final int value;

        public IntValue(int i2) {
            super(null);
            this.value = i2;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof IntValue) && this.value == ((IntValue) obj).value;
            }
            return true;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public Integer getValue() {
            return Integer.valueOf(this.value);
        }

        public int hashCode() {
            return Integer.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class KClassValue extends KmAnnotationArgument {
        private final String className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KClassValue(String str) {
            super(null);
            str.getClass();
            this.className = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof KClassValue) && y21.m9980(this.className, ((KClassValue) obj).className);
            }
            return true;
        }

        public final String getClassName() {
            return this.className;
        }

        public int hashCode() {
            return this.className.hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument
        public String toString() {
            return zw1.m10446(new StringBuilder("KClassValue("), this.className, ')');
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static abstract class LiteralValue<T> extends KmAnnotationArgument {
        private LiteralValue() {
            super(null);
        }

        public /* synthetic */ LiteralValue(g10 g10Var) {
            this();
        }

        public abstract T getValue();

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument
        public final String toString() {
            String obj;
            StringBuilder sb = new StringBuilder();
            sb.append(getClass().getSimpleName());
            sb.append('(');
            if (this instanceof StringValue) {
                obj = "\"" + ((Object) ((StringValue) this).getValue()) + '\"';
            } else {
                obj = getValue().toString();
            }
            return zw1.m10446(sb, obj, ')');
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class LongValue extends LiteralValue<Long> {
        private final long value;

        public LongValue(long j) {
            super(null);
            this.value = j;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof LongValue) && this.value == ((LongValue) obj).value;
            }
            return true;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public Long getValue() {
            return Long.valueOf(this.value);
        }

        public int hashCode() {
            return Long.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ShortValue extends LiteralValue<Short> {
        private final short value;

        public ShortValue(short s) {
            super(null);
            this.value = s;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof ShortValue) && this.value == ((ShortValue) obj).value;
            }
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public Short getValue() {
            return Short.valueOf(this.value);
        }

        public int hashCode() {
            return Short.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class StringValue extends LiteralValue<String> {
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringValue(String str) {
            super(null);
            str.getClass();
            this.value = str;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof StringValue) && y21.m9980(this.value, ((StringValue) obj).value);
            }
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class UByteValue extends LiteralValue<iw2> {
        private final byte value;

        private UByteValue(byte b) {
            super(null);
            this.value = b;
        }

        public /* synthetic */ UByteValue(byte b, g10 g10Var) {
            this(b);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof UByteValue) && this.value == ((UByteValue) obj).value;
            }
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public /* synthetic */ iw2 getValue() {
            return new iw2(m11006getValuew2LRezQ());
        }

        /* renamed from: getValue-w2LRezQ, reason: not valid java name */
        public byte m11006getValuew2LRezQ() {
            return this.value;
        }

        public int hashCode() {
            return Byte.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class UIntValue extends LiteralValue<jw2> {
        private final int value;

        private UIntValue(int i2) {
            super(null);
            this.value = i2;
        }

        public /* synthetic */ UIntValue(int i2, g10 g10Var) {
            this(i2);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof UIntValue) && this.value == ((UIntValue) obj).value;
            }
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public /* synthetic */ jw2 getValue() {
            return new jw2(m11007getValuepVg5ArA());
        }

        /* renamed from: getValue-pVg5ArA, reason: not valid java name */
        public int m11007getValuepVg5ArA() {
            return this.value;
        }

        public int hashCode() {
            return Integer.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class ULongValue extends LiteralValue<kw2> {
        private final long value;

        private ULongValue(long j) {
            super(null);
            this.value = j;
        }

        public /* synthetic */ ULongValue(long j, g10 g10Var) {
            this(j);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof ULongValue) && this.value == ((ULongValue) obj).value;
            }
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public /* synthetic */ kw2 getValue() {
            return new kw2(m11008getValuesVKNKU());
        }

        /* renamed from: getValue-s-VKNKU, reason: not valid java name */
        public long m11008getValuesVKNKU() {
            return this.value;
        }

        public int hashCode() {
            return Long.hashCode(this.value);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class UShortValue extends LiteralValue<lw2> {
        private final short value;

        private UShortValue(short s) {
            super(null);
            this.value = s;
        }

        public /* synthetic */ UShortValue(short s, g10 g10Var) {
            this(s);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof UShortValue) && this.value == ((UShortValue) obj).value;
            }
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.km.KmAnnotationArgument.LiteralValue
        public /* synthetic */ lw2 getValue() {
            return new lw2(m11009getValueMh2AYeg());
        }

        /* renamed from: getValue-Mh2AYeg, reason: not valid java name */
        public short m11009getValueMh2AYeg() {
            return this.value;
        }

        public int hashCode() {
            return Short.hashCode(this.value);
        }
    }

    private KmAnnotationArgument() {
    }

    public /* synthetic */ KmAnnotationArgument(g10 g10Var) {
        this();
    }

    public abstract String toString();
}
