package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.PaperMemberPolicy;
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
public class PaperChangeMemberPolicyDetails {
    protected final PaperMemberPolicy newValue;
    protected final PaperMemberPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperChangeMemberPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperChangeMemberPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperChangeMemberPolicyDetails paperChangeMemberPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PaperMemberPolicy paperMemberPolicy = null;
                PaperMemberPolicy paperMemberPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        paperMemberPolicy = PaperMemberPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        paperMemberPolicy2 = (PaperMemberPolicy) StoneSerializers.nullable(PaperMemberPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (paperMemberPolicy != null) {
                    paperChangeMemberPolicyDetails = new PaperChangeMemberPolicyDetails(paperMemberPolicy, paperMemberPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(paperChangeMemberPolicyDetails, paperChangeMemberPolicyDetails.toStringMultiline());
                    return paperChangeMemberPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperChangeMemberPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperChangeMemberPolicyDetails paperChangeMemberPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            PaperMemberPolicy.Serializer serializer = PaperMemberPolicy.Serializer.INSTANCE;
            serializer.serialize(paperChangeMemberPolicyDetails.newValue, w51Var);
            if (paperChangeMemberPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) paperChangeMemberPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperChangeMemberPolicyDetails(PaperMemberPolicy paperMemberPolicy) {
        this(paperMemberPolicy, null);
    }

    public PaperChangeMemberPolicyDetails(PaperMemberPolicy paperMemberPolicy, PaperMemberPolicy paperMemberPolicy2) {
        if (paperMemberPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = paperMemberPolicy;
        this.previousValue = paperMemberPolicy2;
    }

    public boolean equals(Object obj) {
        PaperChangeMemberPolicyDetails paperChangeMemberPolicyDetails;
        PaperMemberPolicy paperMemberPolicy;
        PaperMemberPolicy paperMemberPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((paperMemberPolicy = this.newValue) == (paperMemberPolicy2 = (paperChangeMemberPolicyDetails = (PaperChangeMemberPolicyDetails) obj).newValue) || paperMemberPolicy.equals(paperMemberPolicy2))) {
            PaperMemberPolicy paperMemberPolicy3 = this.previousValue;
            PaperMemberPolicy paperMemberPolicy4 = paperChangeMemberPolicyDetails.previousValue;
            if (paperMemberPolicy3 == paperMemberPolicy4) {
                return true;
            }
            if (paperMemberPolicy3 != null && paperMemberPolicy3.equals(paperMemberPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public PaperMemberPolicy getNewValue() {
        return this.newValue;
    }

    public PaperMemberPolicy getPreviousValue() {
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
