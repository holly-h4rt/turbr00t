package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.InviteAcceptanceEmailPolicy;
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
public class InviteAcceptanceEmailPolicyChangedDetails {
    protected final InviteAcceptanceEmailPolicy newValue;
    protected final InviteAcceptanceEmailPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<InviteAcceptanceEmailPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public InviteAcceptanceEmailPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            InviteAcceptanceEmailPolicyChangedDetails inviteAcceptanceEmailPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                InviteAcceptanceEmailPolicy inviteAcceptanceEmailPolicy = null;
                InviteAcceptanceEmailPolicy inviteAcceptanceEmailPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        inviteAcceptanceEmailPolicy = InviteAcceptanceEmailPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        inviteAcceptanceEmailPolicy2 = InviteAcceptanceEmailPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (inviteAcceptanceEmailPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (inviteAcceptanceEmailPolicy2 != null) {
                        inviteAcceptanceEmailPolicyChangedDetails = new InviteAcceptanceEmailPolicyChangedDetails(inviteAcceptanceEmailPolicy, inviteAcceptanceEmailPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(inviteAcceptanceEmailPolicyChangedDetails, inviteAcceptanceEmailPolicyChangedDetails.toStringMultiline());
                        return inviteAcceptanceEmailPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return inviteAcceptanceEmailPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(InviteAcceptanceEmailPolicyChangedDetails inviteAcceptanceEmailPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            InviteAcceptanceEmailPolicy.Serializer serializer = InviteAcceptanceEmailPolicy.Serializer.INSTANCE;
            serializer.serialize(inviteAcceptanceEmailPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(inviteAcceptanceEmailPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public InviteAcceptanceEmailPolicyChangedDetails(InviteAcceptanceEmailPolicy inviteAcceptanceEmailPolicy, InviteAcceptanceEmailPolicy inviteAcceptanceEmailPolicy2) {
        if (inviteAcceptanceEmailPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = inviteAcceptanceEmailPolicy;
        if (inviteAcceptanceEmailPolicy2 != null) {
            this.previousValue = inviteAcceptanceEmailPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        InviteAcceptanceEmailPolicyChangedDetails inviteAcceptanceEmailPolicyChangedDetails;
        InviteAcceptanceEmailPolicy inviteAcceptanceEmailPolicy;
        InviteAcceptanceEmailPolicy inviteAcceptanceEmailPolicy2;
        InviteAcceptanceEmailPolicy inviteAcceptanceEmailPolicy3;
        InviteAcceptanceEmailPolicy inviteAcceptanceEmailPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((inviteAcceptanceEmailPolicy = this.newValue) == (inviteAcceptanceEmailPolicy2 = (inviteAcceptanceEmailPolicyChangedDetails = (InviteAcceptanceEmailPolicyChangedDetails) obj).newValue) || inviteAcceptanceEmailPolicy.equals(inviteAcceptanceEmailPolicy2)) && ((inviteAcceptanceEmailPolicy3 = this.previousValue) == (inviteAcceptanceEmailPolicy4 = inviteAcceptanceEmailPolicyChangedDetails.previousValue) || inviteAcceptanceEmailPolicy3.equals(inviteAcceptanceEmailPolicy4));
        }
        return true;
    }

    public InviteAcceptanceEmailPolicy getNewValue() {
        return this.newValue;
    }

    public InviteAcceptanceEmailPolicy getPreviousValue() {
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
