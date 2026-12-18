package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.SpaceLimitsStatus;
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
public class MemberSpaceLimitsChangeStatusDetails {
    protected final SpaceLimitsStatus newValue;
    protected final SpaceLimitsStatus previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberSpaceLimitsChangeStatusDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberSpaceLimitsChangeStatusDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberSpaceLimitsChangeStatusDetails memberSpaceLimitsChangeStatusDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SpaceLimitsStatus spaceLimitsStatus = null;
                SpaceLimitsStatus spaceLimitsStatus2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        spaceLimitsStatus = SpaceLimitsStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        spaceLimitsStatus2 = SpaceLimitsStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (spaceLimitsStatus == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (spaceLimitsStatus2 != null) {
                        memberSpaceLimitsChangeStatusDetails = new MemberSpaceLimitsChangeStatusDetails(spaceLimitsStatus, spaceLimitsStatus2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(memberSpaceLimitsChangeStatusDetails, memberSpaceLimitsChangeStatusDetails.toStringMultiline());
                        return memberSpaceLimitsChangeStatusDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberSpaceLimitsChangeStatusDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberSpaceLimitsChangeStatusDetails memberSpaceLimitsChangeStatusDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            SpaceLimitsStatus.Serializer serializer = SpaceLimitsStatus.Serializer.INSTANCE;
            serializer.serialize(memberSpaceLimitsChangeStatusDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(memberSpaceLimitsChangeStatusDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberSpaceLimitsChangeStatusDetails(SpaceLimitsStatus spaceLimitsStatus, SpaceLimitsStatus spaceLimitsStatus2) {
        if (spaceLimitsStatus == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = spaceLimitsStatus;
        if (spaceLimitsStatus2 != null) {
            this.newValue = spaceLimitsStatus2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        MemberSpaceLimitsChangeStatusDetails memberSpaceLimitsChangeStatusDetails;
        SpaceLimitsStatus spaceLimitsStatus;
        SpaceLimitsStatus spaceLimitsStatus2;
        SpaceLimitsStatus spaceLimitsStatus3;
        SpaceLimitsStatus spaceLimitsStatus4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((spaceLimitsStatus = this.previousValue) == (spaceLimitsStatus2 = (memberSpaceLimitsChangeStatusDetails = (MemberSpaceLimitsChangeStatusDetails) obj).previousValue) || spaceLimitsStatus.equals(spaceLimitsStatus2)) && ((spaceLimitsStatus3 = this.newValue) == (spaceLimitsStatus4 = memberSpaceLimitsChangeStatusDetails.newValue) || spaceLimitsStatus3.equals(spaceLimitsStatus4));
        }
        return true;
    }

    public SpaceLimitsStatus getNewValue() {
        return this.newValue;
    }

    public SpaceLimitsStatus getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
