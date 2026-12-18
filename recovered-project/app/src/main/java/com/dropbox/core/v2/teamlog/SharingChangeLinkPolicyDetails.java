package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.SharingLinkPolicy;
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
public class SharingChangeLinkPolicyDetails {
    protected final SharingLinkPolicy newValue;
    protected final SharingLinkPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharingChangeLinkPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharingChangeLinkPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharingChangeLinkPolicyDetails sharingChangeLinkPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SharingLinkPolicy sharingLinkPolicy = null;
                SharingLinkPolicy sharingLinkPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        sharingLinkPolicy = SharingLinkPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        sharingLinkPolicy2 = (SharingLinkPolicy) StoneSerializers.nullable(SharingLinkPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (sharingLinkPolicy != null) {
                    sharingChangeLinkPolicyDetails = new SharingChangeLinkPolicyDetails(sharingLinkPolicy, sharingLinkPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharingChangeLinkPolicyDetails, sharingChangeLinkPolicyDetails.toStringMultiline());
                    return sharingChangeLinkPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharingChangeLinkPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharingChangeLinkPolicyDetails sharingChangeLinkPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            SharingLinkPolicy.Serializer serializer = SharingLinkPolicy.Serializer.INSTANCE;
            serializer.serialize(sharingChangeLinkPolicyDetails.newValue, w51Var);
            if (sharingChangeLinkPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharingChangeLinkPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharingChangeLinkPolicyDetails(SharingLinkPolicy sharingLinkPolicy) {
        this(sharingLinkPolicy, null);
    }

    public SharingChangeLinkPolicyDetails(SharingLinkPolicy sharingLinkPolicy, SharingLinkPolicy sharingLinkPolicy2) {
        if (sharingLinkPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = sharingLinkPolicy;
        this.previousValue = sharingLinkPolicy2;
    }

    public boolean equals(Object obj) {
        SharingChangeLinkPolicyDetails sharingChangeLinkPolicyDetails;
        SharingLinkPolicy sharingLinkPolicy;
        SharingLinkPolicy sharingLinkPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((sharingLinkPolicy = this.newValue) == (sharingLinkPolicy2 = (sharingChangeLinkPolicyDetails = (SharingChangeLinkPolicyDetails) obj).newValue) || sharingLinkPolicy.equals(sharingLinkPolicy2))) {
            SharingLinkPolicy sharingLinkPolicy3 = this.previousValue;
            SharingLinkPolicy sharingLinkPolicy4 = sharingChangeLinkPolicyDetails.previousValue;
            if (sharingLinkPolicy3 == sharingLinkPolicy4) {
                return true;
            }
            if (sharingLinkPolicy3 != null && sharingLinkPolicy3.equals(sharingLinkPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public SharingLinkPolicy getNewValue() {
        return this.newValue;
    }

    public SharingLinkPolicy getPreviousValue() {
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
