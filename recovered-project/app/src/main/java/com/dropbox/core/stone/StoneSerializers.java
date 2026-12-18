package com.dropbox.core.stone;

import i.cu1;
import i.d61;
import i.f30;
import i.f61;
import i.gr0;
import i.ig;
import i.o61;
import i.w51;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class StoneSerializers {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class BooleanSerializer extends StoneSerializer<Boolean> {
        public static final BooleanSerializer INSTANCE = new BooleanSerializer();

        private BooleanSerializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StoneSerializer
        public Boolean deserialize(f61 f61Var) {
            Boolean valueOf = Boolean.valueOf(f61Var.m5312());
            f61Var.mo5318();
            return valueOf;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(Boolean bool, w51 w51Var) {
            w51Var.mo5799(bool.booleanValue());
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ByteArraySerializer extends StoneSerializer<byte[]> {
        public static final ByteArraySerializer INSTANCE = new ByteArraySerializer();

        private ByteArraySerializer() {
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public byte[] deserialize(f61 f61Var) {
            f61Var.getClass();
            byte[] mo5313 = f61Var.mo5313(ig.f7248);
            f61Var.mo5318();
            return mo5313;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(byte[] bArr, w51 w51Var) {
            w51Var.getClass();
            w51Var.mo5801(ig.f7248, bArr, bArr.length);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class DateSerializer extends StoneSerializer<Date> {
        public static final DateSerializer INSTANCE = new DateSerializer();

        private DateSerializer() {
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public Date deserialize(f61 f61Var) {
            String stringValue = StoneSerializer.getStringValue(f61Var);
            f61Var.mo5318();
            try {
                return Util.parseTimestamp(stringValue);
            } catch (ParseException e) {
                throw new d61(f61Var, f30.m5288("Malformed timestamp: '", stringValue, "'"), e);
            }
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(Date date, w51 w51Var) {
            w51Var.mo5811(Util.formatTimestamp(date));
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class DoubleSerializer extends StoneSerializer<Double> {
        public static final DoubleSerializer INSTANCE = new DoubleSerializer();

        private DoubleSerializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StoneSerializer
        public Double deserialize(f61 f61Var) {
            Double valueOf = Double.valueOf(f61Var.mo4080());
            f61Var.mo5318();
            return valueOf;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(Double d, w51 w51Var) {
            w51Var.mo5804(d.doubleValue());
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class FloatSerializer extends StoneSerializer<Float> {
        public static final FloatSerializer INSTANCE = new FloatSerializer();

        private FloatSerializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StoneSerializer
        public Float deserialize(f61 f61Var) {
            Float valueOf = Float.valueOf(f61Var.mo4082());
            f61Var.mo5318();
            return valueOf;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(Float f, w51 w51Var) {
            w51Var.mo5802(f.floatValue());
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class IntSerializer extends StoneSerializer<Integer> {
        public static final IntSerializer INSTANCE = new IntSerializer();

        private IntSerializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StoneSerializer
        public Integer deserialize(f61 f61Var) {
            Integer valueOf = Integer.valueOf(f61Var.mo4084());
            f61Var.mo5318();
            return valueOf;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(Integer num, w51 w51Var) {
            w51Var.mo5807(num.intValue());
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ListSerializer<T> extends StoneSerializer<List<T>> {
        private final StoneSerializer<T> underlying;

        public ListSerializer(StoneSerializer<T> stoneSerializer) {
            this.underlying = stoneSerializer;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public List<T> deserialize(f61 f61Var) {
            StoneSerializer.expectStartArray(f61Var);
            ArrayList arrayList = new ArrayList();
            while (((cu1) f61Var).f3865 != o61.f10574) {
                arrayList.add(this.underlying.deserialize(f61Var));
            }
            StoneSerializer.expectEndArray(f61Var);
            return arrayList;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(List<T> list, w51 w51Var) {
            list.size();
            w51Var.mo5815();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.underlying.serialize((StoneSerializer<T>) it.next(), w51Var);
            }
            w51Var.mo5800();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class LongSerializer extends StoneSerializer<Long> {
        public static final LongSerializer INSTANCE = new LongSerializer();

        private LongSerializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StoneSerializer
        public Long deserialize(f61 f61Var) {
            Long valueOf = Long.valueOf(f61Var.mo4083());
            f61Var.mo5318();
            return valueOf;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(Long l, w51 w51Var) {
            w51Var.mo5806(l.longValue());
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class MapSerializer<T> extends StoneSerializer<Map<String, T>> {
        private final StoneSerializer<T> underlying;

        public MapSerializer(StoneSerializer<T> stoneSerializer) {
            this.underlying = stoneSerializer;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public Map<String, T> deserialize(f61 f61Var) {
            HashMap hashMap = new HashMap();
            StoneSerializer.expectStartObject(f61Var);
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                hashMap.put(mo4081, this.underlying.deserialize(f61Var));
            }
            StoneSerializer.expectEndObject(f61Var);
            return hashMap;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(Map<String, T> map, w51 w51Var) {
            w51Var.mo5816();
            for (Map.Entry<String, T> entry : map.entrySet()) {
                w51Var.mo5803(entry.getKey());
                String serialize = this.underlying.serialize(entry.getValue());
                gr0 gr0Var = (gr0) w51Var;
                gr0Var.mo5692("write raw value");
                gr0Var.mo5814(serialize);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class NullableSerializer<T> extends StoneSerializer<T> {
        private final StoneSerializer<T> underlying;

        public NullableSerializer(StoneSerializer<T> stoneSerializer) {
            this.underlying = stoneSerializer;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public T deserialize(f61 f61Var) {
            if (((cu1) f61Var).f3865 != o61.f10569) {
                return this.underlying.deserialize(f61Var);
            }
            f61Var.mo5318();
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(T t, w51 w51Var) {
            if (t == null) {
                w51Var.mo5805();
            } else {
                this.underlying.serialize((StoneSerializer<T>) t, w51Var);
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class NullableStructSerializer<T> extends StructSerializer<T> {
        private final StructSerializer<T> underlying;

        public NullableStructSerializer(StructSerializer<T> structSerializer) {
            this.underlying = structSerializer;
        }

        @Override // com.dropbox.core.stone.StructSerializer, com.dropbox.core.stone.StoneSerializer
        public T deserialize(f61 f61Var) {
            if (((cu1) f61Var).f3865 != o61.f10569) {
                return this.underlying.deserialize(f61Var);
            }
            f61Var.mo5318();
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public T deserialize(f61 f61Var, boolean z) {
            if (((cu1) f61Var).f3865 != o61.f10569) {
                return this.underlying.deserialize(f61Var, z);
            }
            f61Var.mo5318();
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer, com.dropbox.core.stone.StoneSerializer
        public void serialize(T t, w51 w51Var) {
            if (t == null) {
                w51Var.mo5805();
            } else {
                this.underlying.serialize((StructSerializer<T>) t, w51Var);
            }
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(T t, w51 w51Var, boolean z) {
            if (t == null) {
                w51Var.mo5805();
            } else {
                this.underlying.serialize((StructSerializer<T>) t, w51Var, z);
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class StringSerializer extends StoneSerializer<String> {
        public static final StringSerializer INSTANCE = new StringSerializer();

        private StringSerializer() {
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public String deserialize(f61 f61Var) {
            String stringValue = StoneSerializer.getStringValue(f61Var);
            f61Var.mo5318();
            return stringValue;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(String str, w51 w51Var) {
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class VoidSerializer extends StoneSerializer<Void> {
        public static final VoidSerializer INSTANCE = new VoidSerializer();

        private VoidSerializer() {
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public Void deserialize(f61 f61Var) {
            StoneSerializer.skipValue(f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(Void r1, w51 w51Var) {
            w51Var.mo5805();
        }
    }

    public static StoneSerializer<Boolean> boolean_() {
        return BooleanSerializer.INSTANCE;
    }

    public static StoneSerializer<byte[]> bytes() {
        return ByteArraySerializer.INSTANCE;
    }

    public static StoneSerializer<Float> float32() {
        return FloatSerializer.INSTANCE;
    }

    public static StoneSerializer<Double> float64() {
        return DoubleSerializer.INSTANCE;
    }

    public static StoneSerializer<Integer> int32() {
        return IntSerializer.INSTANCE;
    }

    public static StoneSerializer<Long> int64() {
        return LongSerializer.INSTANCE;
    }

    public static <T> StoneSerializer<List<T>> list(StoneSerializer<T> stoneSerializer) {
        return new ListSerializer(stoneSerializer);
    }

    public static <T> StoneSerializer<Map<String, T>> map(StoneSerializer<T> stoneSerializer) {
        return new MapSerializer(stoneSerializer);
    }

    public static <T> StoneSerializer<T> nullable(StoneSerializer<T> stoneSerializer) {
        return new NullableSerializer(stoneSerializer);
    }

    public static <T> StructSerializer<T> nullableStruct(StructSerializer<T> structSerializer) {
        return new NullableStructSerializer(structSerializer);
    }

    public static StoneSerializer<String> string() {
        return StringSerializer.INSTANCE;
    }

    public static StoneSerializer<Date> timestamp() {
        return DateSerializer.INSTANCE;
    }

    public static StoneSerializer<Long> uInt32() {
        return LongSerializer.INSTANCE;
    }

    public static StoneSerializer<Long> uInt64() {
        return LongSerializer.INSTANCE;
    }

    public static StoneSerializer<Void> void_() {
        return VoidSerializer.INSTANCE;
    }
}
