package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class Dimensions {
    protected final long height;
    protected final long width;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<Dimensions> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public Dimensions deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            Dimensions dimensions = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                Long l2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("height".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("width".equals(mo4081)) {
                        l2 = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l == null) {
                    m5288 = "Required field \"height\" missing.";
                } else {
                    if (l2 != null) {
                        dimensions = new Dimensions(l.longValue(), l2.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(dimensions, dimensions.toStringMultiline());
                        return dimensions;
                    }
                    m5288 = "Required field \"width\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return dimensions;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(Dimensions dimensions, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("height");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(dimensions.height), w51Var);
            w51Var.mo5803("width");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(dimensions.width), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public Dimensions(long j, long j2) {
        this.height = j;
        this.width = j2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            Dimensions dimensions = (Dimensions) obj;
            if (this.height == dimensions.height && this.width == dimensions.width) {
                return true;
            }
        }
        return false;
    }

    public long getHeight() {
        return this.height;
    }

    public long getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.height), Long.valueOf(this.width)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
