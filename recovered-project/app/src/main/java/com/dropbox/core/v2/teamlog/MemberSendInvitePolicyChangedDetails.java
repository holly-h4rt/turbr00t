package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.MemberSendInvitePolicy;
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
public class MemberSendInvitePolicyChangedDetails {
    protected final MemberSendInvitePolicy newValue;
    protected final MemberSendInvitePolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberSendInvitePolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberSendInvitePolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberSendInvitePolicyChangedDetails memberSendInvitePolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                MemberSendInvitePolicy memberSendInvitePolicy = null;
                MemberSendInvitePolicy memberSendInvitePolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        memberSendInvitePolicy = MemberSendInvitePolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        memberSendInvitePolicy2 = MemberSendInvitePolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (memberSendInvitePolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (memberSendInvitePolicy2 != null) {
                        memberSendInvitePolicyChangedDetails = new MemberSendInvitePolicyChangedDetails(memberSendInvitePolicy, memberSendInvitePolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(memberSendInvitePolicyChangedDetails, memberSendInvitePolicyChangedDetails.toStringMultiline());
                        return memberSendInvitePolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberSendInvitePolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberSendInvitePolicyChangedDetails memberSendInvitePolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            MemberSendInvitePolicy.Serializer serializer = MemberSendInvitePolicy.Serializer.INSTANCE;
            serializer.serialize(memberSendInvitePolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(memberSendInvitePolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberSendInvitePolicyChangedDetails(MemberSendInvitePolicy memberSendInvitePolicy, MemberSendInvitePolicy memberSendInvitePolicy2) {
        if (memberSendInvitePolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = memberSendInvitePolicy;
        if (memberSendInvitePolicy2 != null) {
            this.previousValue = memberSendInvitePolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        MemberSendInvitePolicyChangedDetails memberSendInvitePolicyChangedDetails;
        MemberSendInvitePolicy memberSendInvitePolicy;
        MemberSendInvitePolicy memberSendInvitePolicy2;
        MemberSendInvitePolicy memberSendInvitePolicy3;
        MemberSendInvitePolicy memberSendInvitePolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((memberSendInvitePolicy = this.newValue) == (memberSendInvitePolicy2 = (memberSendInvitePolicyChangedDetails = (MemberSendInvitePolicyChangedDetails) obj).newValue) || memberSendInvitePolicy.equals(memberSendInvitePolicy2)) && ((memberSendInvitePolicy3 = this.previousValue) == (memberSendInvitePolicy4 = memberSendInvitePolicyChangedDetails.previousValue) || memberSendInvitePolicy3.equals(memberSendInvitePolicy4));
        }
        return true;
    }

    public MemberSendInvitePolicy getNewValue() {
        return this.newValue;
    }

    public MemberSendInvitePolicy getPreviousValue() {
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
