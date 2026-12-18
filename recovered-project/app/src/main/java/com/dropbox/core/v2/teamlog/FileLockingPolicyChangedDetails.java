package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.FileLockingPolicyState;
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
public class FileLockingPolicyChangedDetails {
    protected final FileLockingPolicyState newValue;
    protected final FileLockingPolicyState previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileLockingPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileLockingPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileLockingPolicyChangedDetails fileLockingPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FileLockingPolicyState fileLockingPolicyState = null;
                FileLockingPolicyState fileLockingPolicyState2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        fileLockingPolicyState = FileLockingPolicyState.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        fileLockingPolicyState2 = FileLockingPolicyState.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fileLockingPolicyState == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (fileLockingPolicyState2 != null) {
                        fileLockingPolicyChangedDetails = new FileLockingPolicyChangedDetails(fileLockingPolicyState, fileLockingPolicyState2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fileLockingPolicyChangedDetails, fileLockingPolicyChangedDetails.toStringMultiline());
                        return fileLockingPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileLockingPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileLockingPolicyChangedDetails fileLockingPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            FileLockingPolicyState.Serializer serializer = FileLockingPolicyState.Serializer.INSTANCE;
            serializer.serialize(fileLockingPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(fileLockingPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileLockingPolicyChangedDetails(FileLockingPolicyState fileLockingPolicyState, FileLockingPolicyState fileLockingPolicyState2) {
        if (fileLockingPolicyState == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = fileLockingPolicyState;
        if (fileLockingPolicyState2 != null) {
            this.previousValue = fileLockingPolicyState2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        FileLockingPolicyChangedDetails fileLockingPolicyChangedDetails;
        FileLockingPolicyState fileLockingPolicyState;
        FileLockingPolicyState fileLockingPolicyState2;
        FileLockingPolicyState fileLockingPolicyState3;
        FileLockingPolicyState fileLockingPolicyState4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((fileLockingPolicyState = this.newValue) == (fileLockingPolicyState2 = (fileLockingPolicyChangedDetails = (FileLockingPolicyChangedDetails) obj).newValue) || fileLockingPolicyState.equals(fileLockingPolicyState2)) && ((fileLockingPolicyState3 = this.previousValue) == (fileLockingPolicyState4 = fileLockingPolicyChangedDetails.previousValue) || fileLockingPolicyState3.equals(fileLockingPolicyState4));
        }
        return true;
    }

    public FileLockingPolicyState getNewValue() {
        return this.newValue;
    }

    public FileLockingPolicyState getPreviousValue() {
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
