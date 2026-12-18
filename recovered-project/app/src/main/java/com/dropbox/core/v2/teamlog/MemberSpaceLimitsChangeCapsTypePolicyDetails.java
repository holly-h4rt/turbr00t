package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.SpaceCapsType;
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
public class MemberSpaceLimitsChangeCapsTypePolicyDetails {
    protected final SpaceCapsType newValue;
    protected final SpaceCapsType previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberSpaceLimitsChangeCapsTypePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberSpaceLimitsChangeCapsTypePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberSpaceLimitsChangeCapsTypePolicyDetails memberSpaceLimitsChangeCapsTypePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SpaceCapsType spaceCapsType = null;
                SpaceCapsType spaceCapsType2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        spaceCapsType = SpaceCapsType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        spaceCapsType2 = SpaceCapsType.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (spaceCapsType == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (spaceCapsType2 != null) {
                        memberSpaceLimitsChangeCapsTypePolicyDetails = new MemberSpaceLimitsChangeCapsTypePolicyDetails(spaceCapsType, spaceCapsType2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(memberSpaceLimitsChangeCapsTypePolicyDetails, memberSpaceLimitsChangeCapsTypePolicyDetails.toStringMultiline());
                        return memberSpaceLimitsChangeCapsTypePolicyDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberSpaceLimitsChangeCapsTypePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberSpaceLimitsChangeCapsTypePolicyDetails memberSpaceLimitsChangeCapsTypePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            SpaceCapsType.Serializer serializer = SpaceCapsType.Serializer.INSTANCE;
            serializer.serialize(memberSpaceLimitsChangeCapsTypePolicyDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(memberSpaceLimitsChangeCapsTypePolicyDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberSpaceLimitsChangeCapsTypePolicyDetails(SpaceCapsType spaceCapsType, SpaceCapsType spaceCapsType2) {
        if (spaceCapsType == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = spaceCapsType;
        if (spaceCapsType2 != null) {
            this.newValue = spaceCapsType2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        MemberSpaceLimitsChangeCapsTypePolicyDetails memberSpaceLimitsChangeCapsTypePolicyDetails;
        SpaceCapsType spaceCapsType;
        SpaceCapsType spaceCapsType2;
        SpaceCapsType spaceCapsType3;
        SpaceCapsType spaceCapsType4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((spaceCapsType = this.previousValue) == (spaceCapsType2 = (memberSpaceLimitsChangeCapsTypePolicyDetails = (MemberSpaceLimitsChangeCapsTypePolicyDetails) obj).previousValue) || spaceCapsType.equals(spaceCapsType2)) && ((spaceCapsType3 = this.newValue) == (spaceCapsType4 = memberSpaceLimitsChangeCapsTypePolicyDetails.newValue) || spaceCapsType3.equals(spaceCapsType4));
        }
        return true;
    }

    public SpaceCapsType getNewValue() {
        return this.newValue;
    }

    public SpaceCapsType getPreviousValue() {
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
