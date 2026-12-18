package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.PaperMemberPolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class PaperChangeMemberLinkPolicyDetails {
    protected final PaperMemberPolicy newValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperChangeMemberLinkPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperChangeMemberLinkPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperChangeMemberLinkPolicyDetails paperChangeMemberLinkPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PaperMemberPolicy paperMemberPolicy = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("new_value", f61Var)) {
                        paperMemberPolicy = PaperMemberPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (paperMemberPolicy != null) {
                    paperChangeMemberLinkPolicyDetails = new PaperChangeMemberLinkPolicyDetails(paperMemberPolicy);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(paperChangeMemberLinkPolicyDetails, paperChangeMemberLinkPolicyDetails.toStringMultiline());
                    return paperChangeMemberLinkPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperChangeMemberLinkPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperChangeMemberLinkPolicyDetails paperChangeMemberLinkPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            PaperMemberPolicy.Serializer.INSTANCE.serialize(paperChangeMemberLinkPolicyDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperChangeMemberLinkPolicyDetails(PaperMemberPolicy paperMemberPolicy) {
        if (paperMemberPolicy != null) {
            this.newValue = paperMemberPolicy;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PaperMemberPolicy paperMemberPolicy;
        PaperMemberPolicy paperMemberPolicy2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((paperMemberPolicy = this.newValue) == (paperMemberPolicy2 = ((PaperChangeMemberLinkPolicyDetails) obj).newValue) || paperMemberPolicy.equals(paperMemberPolicy2));
        }
        return true;
    }

    public PaperMemberPolicy getNewValue() {
        return this.newValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
