package com.dropbox.core.v2.teamlog;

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
/* loaded from: classes2.dex */
public class MemberSpaceLimitsChangeCustomQuotaDetails {
    protected final long newValue;
    protected final long previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberSpaceLimitsChangeCustomQuotaDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberSpaceLimitsChangeCustomQuotaDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberSpaceLimitsChangeCustomQuotaDetails memberSpaceLimitsChangeCustomQuotaDetails = null;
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
                    if ("previous_value".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        l2 = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (l2 != null) {
                        memberSpaceLimitsChangeCustomQuotaDetails = new MemberSpaceLimitsChangeCustomQuotaDetails(l.longValue(), l2.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(memberSpaceLimitsChangeCustomQuotaDetails, memberSpaceLimitsChangeCustomQuotaDetails.toStringMultiline());
                        return memberSpaceLimitsChangeCustomQuotaDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberSpaceLimitsChangeCustomQuotaDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberSpaceLimitsChangeCustomQuotaDetails memberSpaceLimitsChangeCustomQuotaDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(memberSpaceLimitsChangeCustomQuotaDetails.previousValue), w51Var);
            w51Var.mo5803("new_value");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(memberSpaceLimitsChangeCustomQuotaDetails.newValue), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberSpaceLimitsChangeCustomQuotaDetails(long j, long j2) {
        this.previousValue = j;
        this.newValue = j2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            MemberSpaceLimitsChangeCustomQuotaDetails memberSpaceLimitsChangeCustomQuotaDetails = (MemberSpaceLimitsChangeCustomQuotaDetails) obj;
            if (this.previousValue == memberSpaceLimitsChangeCustomQuotaDetails.previousValue && this.newValue == memberSpaceLimitsChangeCustomQuotaDetails.newValue) {
                return true;
            }
        }
        return false;
    }

    public long getNewValue() {
        return this.newValue;
    }

    public long getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.previousValue), Long.valueOf(this.newValue)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
