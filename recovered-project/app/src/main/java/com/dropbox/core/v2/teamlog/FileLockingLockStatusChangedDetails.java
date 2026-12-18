package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.LockStatus;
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
public class FileLockingLockStatusChangedDetails {
    protected final LockStatus newValue;
    protected final LockStatus previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileLockingLockStatusChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileLockingLockStatusChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileLockingLockStatusChangedDetails fileLockingLockStatusChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                LockStatus lockStatus = null;
                LockStatus lockStatus2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        lockStatus = LockStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        lockStatus2 = LockStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (lockStatus == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (lockStatus2 != null) {
                        fileLockingLockStatusChangedDetails = new FileLockingLockStatusChangedDetails(lockStatus, lockStatus2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fileLockingLockStatusChangedDetails, fileLockingLockStatusChangedDetails.toStringMultiline());
                        return fileLockingLockStatusChangedDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileLockingLockStatusChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileLockingLockStatusChangedDetails fileLockingLockStatusChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            LockStatus.Serializer serializer = LockStatus.Serializer.INSTANCE;
            serializer.serialize(fileLockingLockStatusChangedDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(fileLockingLockStatusChangedDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileLockingLockStatusChangedDetails(LockStatus lockStatus, LockStatus lockStatus2) {
        if (lockStatus == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = lockStatus;
        if (lockStatus2 != null) {
            this.newValue = lockStatus2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        FileLockingLockStatusChangedDetails fileLockingLockStatusChangedDetails;
        LockStatus lockStatus;
        LockStatus lockStatus2;
        LockStatus lockStatus3;
        LockStatus lockStatus4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((lockStatus = this.previousValue) == (lockStatus2 = (fileLockingLockStatusChangedDetails = (FileLockingLockStatusChangedDetails) obj).previousValue) || lockStatus.equals(lockStatus2)) && ((lockStatus3 = this.newValue) == (lockStatus4 = fileLockingLockStatusChangedDetails.newValue) || lockStatus3.equals(lockStatus4));
        }
        return true;
    }

    public LockStatus getNewValue() {
        return this.newValue;
    }

    public LockStatus getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
