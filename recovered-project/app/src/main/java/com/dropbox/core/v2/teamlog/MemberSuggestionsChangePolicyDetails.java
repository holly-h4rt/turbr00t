package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.MemberSuggestionsPolicy;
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
public class MemberSuggestionsChangePolicyDetails {
    protected final MemberSuggestionsPolicy newValue;
    protected final MemberSuggestionsPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberSuggestionsChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberSuggestionsChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberSuggestionsChangePolicyDetails memberSuggestionsChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                MemberSuggestionsPolicy memberSuggestionsPolicy = null;
                MemberSuggestionsPolicy memberSuggestionsPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        memberSuggestionsPolicy = MemberSuggestionsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        memberSuggestionsPolicy2 = (MemberSuggestionsPolicy) StoneSerializers.nullable(MemberSuggestionsPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (memberSuggestionsPolicy != null) {
                    memberSuggestionsChangePolicyDetails = new MemberSuggestionsChangePolicyDetails(memberSuggestionsPolicy, memberSuggestionsPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberSuggestionsChangePolicyDetails, memberSuggestionsChangePolicyDetails.toStringMultiline());
                    return memberSuggestionsChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberSuggestionsChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberSuggestionsChangePolicyDetails memberSuggestionsChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            MemberSuggestionsPolicy.Serializer serializer = MemberSuggestionsPolicy.Serializer.INSTANCE;
            serializer.serialize(memberSuggestionsChangePolicyDetails.newValue, w51Var);
            if (memberSuggestionsChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) memberSuggestionsChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberSuggestionsChangePolicyDetails(MemberSuggestionsPolicy memberSuggestionsPolicy) {
        this(memberSuggestionsPolicy, null);
    }

    public MemberSuggestionsChangePolicyDetails(MemberSuggestionsPolicy memberSuggestionsPolicy, MemberSuggestionsPolicy memberSuggestionsPolicy2) {
        if (memberSuggestionsPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = memberSuggestionsPolicy;
        this.previousValue = memberSuggestionsPolicy2;
    }

    public boolean equals(Object obj) {
        MemberSuggestionsChangePolicyDetails memberSuggestionsChangePolicyDetails;
        MemberSuggestionsPolicy memberSuggestionsPolicy;
        MemberSuggestionsPolicy memberSuggestionsPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((memberSuggestionsPolicy = this.newValue) == (memberSuggestionsPolicy2 = (memberSuggestionsChangePolicyDetails = (MemberSuggestionsChangePolicyDetails) obj).newValue) || memberSuggestionsPolicy.equals(memberSuggestionsPolicy2))) {
            MemberSuggestionsPolicy memberSuggestionsPolicy3 = this.previousValue;
            MemberSuggestionsPolicy memberSuggestionsPolicy4 = memberSuggestionsChangePolicyDetails.previousValue;
            if (memberSuggestionsPolicy3 == memberSuggestionsPolicy4) {
                return true;
            }
            if (memberSuggestionsPolicy3 != null && memberSuggestionsPolicy3.equals(memberSuggestionsPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public MemberSuggestionsPolicy getNewValue() {
        return this.newValue;
    }

    public MemberSuggestionsPolicy getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
