package kotlin.reflect.jvm.internal.impl.resolve.constants;

import i.lr;
import i.mq0;
import i.qe3;
import i.xf0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ConstantValueFactory {
    public static final ConstantValueFactory INSTANCE = new ConstantValueFactory();

    private ConstantValueFactory() {
    }

    private final ArrayValue createArrayValue(List<?> list, ModuleDescriptor moduleDescriptor, final PrimitiveType primitiveType) {
        List m6836 = lr.m6836(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = m6836.iterator();
        while (it.hasNext()) {
            ConstantValue createConstantValue$default = createConstantValue$default(this, it.next(), null, 2, null);
            if (createConstantValue$default != null) {
                arrayList.add(createConstantValue$default);
            }
        }
        if (moduleDescriptor == null) {
            return new ArrayValue(arrayList, new mq0(primitiveType) { // from class: kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory$$Lambda$0
                private final PrimitiveType arg$0;

                {
                    this.arg$0 = primitiveType;
                }

                @Override // i.mq0
                public Object invoke(Object obj) {
                    KotlinType createArrayValue$lambda$0;
                    createArrayValue$lambda$0 = ConstantValueFactory.createArrayValue$lambda$0(this.arg$0, (ModuleDescriptor) obj);
                    return createArrayValue$lambda$0;
                }
            });
        }
        SimpleType primitiveArrayKotlinType = moduleDescriptor.getBuiltIns().getPrimitiveArrayKotlinType(primitiveType);
        primitiveArrayKotlinType.getClass();
        return new TypedArrayValue(arrayList, primitiveArrayKotlinType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType createArrayValue$lambda$0(PrimitiveType primitiveType, ModuleDescriptor moduleDescriptor) {
        moduleDescriptor.getClass();
        SimpleType primitiveArrayKotlinType = moduleDescriptor.getBuiltIns().getPrimitiveArrayKotlinType(primitiveType);
        primitiveArrayKotlinType.getClass();
        return primitiveArrayKotlinType;
    }

    public static /* synthetic */ ConstantValue createConstantValue$default(ConstantValueFactory constantValueFactory, Object obj, ModuleDescriptor moduleDescriptor, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            moduleDescriptor = null;
        }
        return constantValueFactory.createConstantValue(obj, moduleDescriptor);
    }

    public final ArrayValue createArrayValue(List<? extends ConstantValue<?>> list, KotlinType kotlinType) {
        list.getClass();
        kotlinType.getClass();
        return new TypedArrayValue(list, kotlinType);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [i.xf0] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    public final ConstantValue<?> createConstantValue(Object obj, ModuleDescriptor moduleDescriptor) {
        PrimitiveType primitiveType;
        List<?> list;
        if (obj instanceof Byte) {
            return new ByteValue(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new ShortValue(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new IntValue(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new LongValue(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new CharValue(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new FloatValue(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new DoubleValue(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new BooleanValue(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new StringValue((String) obj);
        }
        boolean z = obj instanceof byte[];
        ?? r1 = xf0.f16260;
        int i2 = 0;
        if (z) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            if (length != 0) {
                if (length != 1) {
                    r1 = new ArrayList(length);
                    while (i2 < length) {
                        r1.add(Byte.valueOf(bArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = qe3.m8502(Byte.valueOf(bArr[0]));
                }
            }
            primitiveType = PrimitiveType.BYTE;
            list = r1;
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length;
            if (length2 != 0) {
                if (length2 != 1) {
                    r1 = new ArrayList(length2);
                    while (i2 < length2) {
                        r1.add(Short.valueOf(sArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = qe3.m8502(Short.valueOf(sArr[0]));
                }
            }
            primitiveType = PrimitiveType.SHORT;
            list = r1;
        } else if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    r1 = new ArrayList(length3);
                    while (i2 < length3) {
                        r1.add(Integer.valueOf(iArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = qe3.m8502(Integer.valueOf(iArr[0]));
                }
            }
            primitiveType = PrimitiveType.INT;
            list = r1;
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length4 = jArr.length;
            if (length4 != 0) {
                if (length4 != 1) {
                    r1 = new ArrayList(length4);
                    while (i2 < length4) {
                        r1.add(Long.valueOf(jArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = qe3.m8502(Long.valueOf(jArr[0]));
                }
            }
            primitiveType = PrimitiveType.LONG;
            list = r1;
        } else if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            int length5 = cArr.length;
            if (length5 != 0) {
                if (length5 != 1) {
                    r1 = new ArrayList(length5);
                    while (i2 < length5) {
                        r1.add(Character.valueOf(cArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = qe3.m8502(Character.valueOf(cArr[0]));
                }
            }
            primitiveType = PrimitiveType.CHAR;
            list = r1;
        } else if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length6 = fArr.length;
            if (length6 != 0) {
                if (length6 != 1) {
                    r1 = new ArrayList(length6);
                    while (i2 < length6) {
                        r1.add(Float.valueOf(fArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = qe3.m8502(Float.valueOf(fArr[0]));
                }
            }
            primitiveType = PrimitiveType.FLOAT;
            list = r1;
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length7 = dArr.length;
            if (length7 != 0) {
                if (length7 != 1) {
                    r1 = new ArrayList(length7);
                    while (i2 < length7) {
                        r1.add(Double.valueOf(dArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = qe3.m8502(Double.valueOf(dArr[0]));
                }
            }
            primitiveType = PrimitiveType.DOUBLE;
            list = r1;
        } else {
            if (!(obj instanceof boolean[])) {
                if (obj == null) {
                    return new NullValue();
                }
                return null;
            }
            boolean[] zArr = (boolean[]) obj;
            int length8 = zArr.length;
            if (length8 != 0) {
                if (length8 != 1) {
                    r1 = new ArrayList(length8);
                    while (i2 < length8) {
                        r1.add(Boolean.valueOf(zArr[i2]));
                        i2++;
                    }
                } else {
                    r1 = qe3.m8502(Boolean.valueOf(zArr[0]));
                }
            }
            primitiveType = PrimitiveType.BOOLEAN;
            list = r1;
        }
        return createArrayValue(list, moduleDescriptor, primitiveType);
    }
}
