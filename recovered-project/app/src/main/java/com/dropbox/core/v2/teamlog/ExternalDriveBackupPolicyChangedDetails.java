package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ExternalDriveBackupPolicy;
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
public class ExternalDriveBackupPolicyChangedDetails {
    protected final ExternalDriveBackupPolicy newValue;
    protected final ExternalDriveBackupPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ExternalDriveBackupPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ExternalDriveBackupPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ExternalDriveBackupPolicyChangedDetails externalDriveBackupPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ExternalDriveBackupPolicy externalDriveBackupPolicy = null;
                ExternalDriveBackupPolicy externalDriveBackupPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        externalDriveBackupPolicy = ExternalDriveBackupPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        externalDriveBackupPolicy2 = ExternalDriveBackupPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (externalDriveBackupPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (externalDriveBackupPolicy2 != null) {
                        externalDriveBackupPolicyChangedDetails = new ExternalDriveBackupPolicyChangedDetails(externalDriveBackupPolicy, externalDriveBackupPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(externalDriveBackupPolicyChangedDetails, externalDriveBackupPolicyChangedDetails.toStringMultiline());
                        return externalDriveBackupPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return externalDriveBackupPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ExternalDriveBackupPolicyChangedDetails externalDriveBackupPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            ExternalDriveBackupPolicy.Serializer serializer = ExternalDriveBackupPolicy.Serializer.INSTANCE;
            serializer.serialize(externalDriveBackupPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(externalDriveBackupPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ExternalDriveBackupPolicyChangedDetails(ExternalDriveBackupPolicy externalDriveBackupPolicy, ExternalDriveBackupPolicy externalDriveBackupPolicy2) {
        if (externalDriveBackupPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = externalDriveBackupPolicy;
        if (externalDriveBackupPolicy2 != null) {
            this.previousValue = externalDriveBackupPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ExternalDriveBackupPolicyChangedDetails externalDriveBackupPolicyChangedDetails;
        ExternalDriveBackupPolicy externalDriveBackupPolicy;
        ExternalDriveBackupPolicy externalDriveBackupPolicy2;
        ExternalDriveBackupPolicy externalDriveBackupPolicy3;
        ExternalDriveBackupPolicy externalDriveBackupPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((externalDriveBackupPolicy = this.newValue) == (externalDriveBackupPolicy2 = (externalDriveBackupPolicyChangedDetails = (ExternalDriveBackupPolicyChangedDetails) obj).newValue) || externalDriveBackupPolicy.equals(externalDriveBackupPolicy2)) && ((externalDriveBackupPolicy3 = this.previousValue) == (externalDriveBackupPolicy4 = externalDriveBackupPolicyChangedDetails.previousValue) || externalDriveBackupPolicy3.equals(externalDriveBackupPolicy4));
        }
        return true;
    }

    public ExternalDriveBackupPolicy getNewValue() {
        return this.newValue;
    }

    public ExternalDriveBackupPolicy getPreviousValue() {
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
