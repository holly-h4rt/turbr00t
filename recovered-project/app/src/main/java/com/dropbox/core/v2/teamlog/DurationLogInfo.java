package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TimeUnit;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class DurationLogInfo {
    protected final long amount;
    protected final TimeUnit unit;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DurationLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DurationLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DurationLogInfo durationLogInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TimeUnit timeUnit = null;
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("unit".equals(mo4081)) {
                        timeUnit = TimeUnit.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("amount".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (timeUnit == null) {
                    m5288 = "Required field \"unit\" missing.";
                } else {
                    if (l != null) {
                        durationLogInfo = new DurationLogInfo(timeUnit, l.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(durationLogInfo, durationLogInfo.toStringMultiline());
                        return durationLogInfo;
                    }
                    m5288 = "Required field \"amount\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return durationLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DurationLogInfo durationLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("unit");
            TimeUnit.Serializer.INSTANCE.serialize(durationLogInfo.unit, w51Var);
            w51Var.mo5803("amount");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(durationLogInfo.amount), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DurationLogInfo(TimeUnit timeUnit, long j) {
        if (timeUnit == null) {
            jk.m6316("Required value for 'unit' is null");
            throw null;
        }
        this.unit = timeUnit;
        this.amount = j;
    }

    public boolean equals(Object obj) {
        DurationLogInfo durationLogInfo;
        TimeUnit timeUnit;
        TimeUnit timeUnit2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((timeUnit = this.unit) == (timeUnit2 = (durationLogInfo = (DurationLogInfo) obj).unit) || timeUnit.equals(timeUnit2)) && this.amount == durationLogInfo.amount;
        }
        return true;
    }

    public long getAmount() {
        return this.amount;
    }

    public TimeUnit getUnit() {
        return this.unit;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.unit, Long.valueOf(this.amount)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
