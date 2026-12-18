package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.SharingFolderJoinPolicy;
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
public class SharingChangeFolderJoinPolicyDetails {
    protected final SharingFolderJoinPolicy newValue;
    protected final SharingFolderJoinPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharingChangeFolderJoinPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharingChangeFolderJoinPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharingChangeFolderJoinPolicyDetails sharingChangeFolderJoinPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SharingFolderJoinPolicy sharingFolderJoinPolicy = null;
                SharingFolderJoinPolicy sharingFolderJoinPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        sharingFolderJoinPolicy = SharingFolderJoinPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        sharingFolderJoinPolicy2 = (SharingFolderJoinPolicy) StoneSerializers.nullable(SharingFolderJoinPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (sharingFolderJoinPolicy != null) {
                    sharingChangeFolderJoinPolicyDetails = new SharingChangeFolderJoinPolicyDetails(sharingFolderJoinPolicy, sharingFolderJoinPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharingChangeFolderJoinPolicyDetails, sharingChangeFolderJoinPolicyDetails.toStringMultiline());
                    return sharingChangeFolderJoinPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharingChangeFolderJoinPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharingChangeFolderJoinPolicyDetails sharingChangeFolderJoinPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            SharingFolderJoinPolicy.Serializer serializer = SharingFolderJoinPolicy.Serializer.INSTANCE;
            serializer.serialize(sharingChangeFolderJoinPolicyDetails.newValue, w51Var);
            if (sharingChangeFolderJoinPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharingChangeFolderJoinPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharingChangeFolderJoinPolicyDetails(SharingFolderJoinPolicy sharingFolderJoinPolicy) {
        this(sharingFolderJoinPolicy, null);
    }

    public SharingChangeFolderJoinPolicyDetails(SharingFolderJoinPolicy sharingFolderJoinPolicy, SharingFolderJoinPolicy sharingFolderJoinPolicy2) {
        if (sharingFolderJoinPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = sharingFolderJoinPolicy;
        this.previousValue = sharingFolderJoinPolicy2;
    }

    public boolean equals(Object obj) {
        SharingChangeFolderJoinPolicyDetails sharingChangeFolderJoinPolicyDetails;
        SharingFolderJoinPolicy sharingFolderJoinPolicy;
        SharingFolderJoinPolicy sharingFolderJoinPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((sharingFolderJoinPolicy = this.newValue) == (sharingFolderJoinPolicy2 = (sharingChangeFolderJoinPolicyDetails = (SharingChangeFolderJoinPolicyDetails) obj).newValue) || sharingFolderJoinPolicy.equals(sharingFolderJoinPolicy2))) {
            SharingFolderJoinPolicy sharingFolderJoinPolicy3 = this.previousValue;
            SharingFolderJoinPolicy sharingFolderJoinPolicy4 = sharingChangeFolderJoinPolicyDetails.previousValue;
            if (sharingFolderJoinPolicy3 == sharingFolderJoinPolicy4) {
                return true;
            }
            if (sharingFolderJoinPolicy3 != null && sharingFolderJoinPolicy3.equals(sharingFolderJoinPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public SharingFolderJoinPolicy getNewValue() {
        return this.newValue;
    }

    public SharingFolderJoinPolicy getPreviousValue() {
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
