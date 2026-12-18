package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ChangeLinkExpirationPolicy;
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
public class SharingChangeLinkEnforcePasswordPolicyDetails {
    protected final ChangeLinkExpirationPolicy newValue;
    protected final ChangeLinkExpirationPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharingChangeLinkEnforcePasswordPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharingChangeLinkEnforcePasswordPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharingChangeLinkEnforcePasswordPolicyDetails sharingChangeLinkEnforcePasswordPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ChangeLinkExpirationPolicy changeLinkExpirationPolicy = null;
                ChangeLinkExpirationPolicy changeLinkExpirationPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        changeLinkExpirationPolicy = ChangeLinkExpirationPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        changeLinkExpirationPolicy2 = (ChangeLinkExpirationPolicy) StoneSerializers.nullable(ChangeLinkExpirationPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (changeLinkExpirationPolicy != null) {
                    sharingChangeLinkEnforcePasswordPolicyDetails = new SharingChangeLinkEnforcePasswordPolicyDetails(changeLinkExpirationPolicy, changeLinkExpirationPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharingChangeLinkEnforcePasswordPolicyDetails, sharingChangeLinkEnforcePasswordPolicyDetails.toStringMultiline());
                    return sharingChangeLinkEnforcePasswordPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharingChangeLinkEnforcePasswordPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharingChangeLinkEnforcePasswordPolicyDetails sharingChangeLinkEnforcePasswordPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            ChangeLinkExpirationPolicy.Serializer serializer = ChangeLinkExpirationPolicy.Serializer.INSTANCE;
            serializer.serialize(sharingChangeLinkEnforcePasswordPolicyDetails.newValue, w51Var);
            if (sharingChangeLinkEnforcePasswordPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharingChangeLinkEnforcePasswordPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharingChangeLinkEnforcePasswordPolicyDetails(ChangeLinkExpirationPolicy changeLinkExpirationPolicy) {
        this(changeLinkExpirationPolicy, null);
    }

    public SharingChangeLinkEnforcePasswordPolicyDetails(ChangeLinkExpirationPolicy changeLinkExpirationPolicy, ChangeLinkExpirationPolicy changeLinkExpirationPolicy2) {
        if (changeLinkExpirationPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = changeLinkExpirationPolicy;
        this.previousValue = changeLinkExpirationPolicy2;
    }

    public boolean equals(Object obj) {
        SharingChangeLinkEnforcePasswordPolicyDetails sharingChangeLinkEnforcePasswordPolicyDetails;
        ChangeLinkExpirationPolicy changeLinkExpirationPolicy;
        ChangeLinkExpirationPolicy changeLinkExpirationPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((changeLinkExpirationPolicy = this.newValue) == (changeLinkExpirationPolicy2 = (sharingChangeLinkEnforcePasswordPolicyDetails = (SharingChangeLinkEnforcePasswordPolicyDetails) obj).newValue) || changeLinkExpirationPolicy.equals(changeLinkExpirationPolicy2))) {
            ChangeLinkExpirationPolicy changeLinkExpirationPolicy3 = this.previousValue;
            ChangeLinkExpirationPolicy changeLinkExpirationPolicy4 = sharingChangeLinkEnforcePasswordPolicyDetails.previousValue;
            if (changeLinkExpirationPolicy3 == changeLinkExpirationPolicy4) {
                return true;
            }
            if (changeLinkExpirationPolicy3 != null && changeLinkExpirationPolicy3.equals(changeLinkExpirationPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public ChangeLinkExpirationPolicy getNewValue() {
        return this.newValue;
    }

    public ChangeLinkExpirationPolicy getPreviousValue() {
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
