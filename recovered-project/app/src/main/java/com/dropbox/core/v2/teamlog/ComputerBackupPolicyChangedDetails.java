package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ComputerBackupPolicy;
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
public class ComputerBackupPolicyChangedDetails {
    protected final ComputerBackupPolicy newValue;
    protected final ComputerBackupPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ComputerBackupPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ComputerBackupPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ComputerBackupPolicyChangedDetails computerBackupPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ComputerBackupPolicy computerBackupPolicy = null;
                ComputerBackupPolicy computerBackupPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        computerBackupPolicy = ComputerBackupPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        computerBackupPolicy2 = ComputerBackupPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (computerBackupPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (computerBackupPolicy2 != null) {
                        computerBackupPolicyChangedDetails = new ComputerBackupPolicyChangedDetails(computerBackupPolicy, computerBackupPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(computerBackupPolicyChangedDetails, computerBackupPolicyChangedDetails.toStringMultiline());
                        return computerBackupPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return computerBackupPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ComputerBackupPolicyChangedDetails computerBackupPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            ComputerBackupPolicy.Serializer serializer = ComputerBackupPolicy.Serializer.INSTANCE;
            serializer.serialize(computerBackupPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(computerBackupPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ComputerBackupPolicyChangedDetails(ComputerBackupPolicy computerBackupPolicy, ComputerBackupPolicy computerBackupPolicy2) {
        if (computerBackupPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = computerBackupPolicy;
        if (computerBackupPolicy2 != null) {
            this.previousValue = computerBackupPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ComputerBackupPolicyChangedDetails computerBackupPolicyChangedDetails;
        ComputerBackupPolicy computerBackupPolicy;
        ComputerBackupPolicy computerBackupPolicy2;
        ComputerBackupPolicy computerBackupPolicy3;
        ComputerBackupPolicy computerBackupPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((computerBackupPolicy = this.newValue) == (computerBackupPolicy2 = (computerBackupPolicyChangedDetails = (ComputerBackupPolicyChangedDetails) obj).newValue) || computerBackupPolicy.equals(computerBackupPolicy2)) && ((computerBackupPolicy3 = this.previousValue) == (computerBackupPolicy4 = computerBackupPolicyChangedDetails.previousValue) || computerBackupPolicy3.equals(computerBackupPolicy4));
        }
        return true;
    }

    public ComputerBackupPolicy getNewValue() {
        return this.newValue;
    }

    public ComputerBackupPolicy getPreviousValue() {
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
