package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RemovedStatus {
    protected final boolean isDisconnected;
    protected final boolean isRecoverable;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RemovedStatus> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RemovedStatus deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RemovedStatus removedStatus = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                Boolean bool2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("is_recoverable".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("is_disconnected".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (bool == null) {
                    m5288 = "Required field \"is_recoverable\" missing.";
                } else {
                    if (bool2 != null) {
                        removedStatus = new RemovedStatus(bool.booleanValue(), bool2.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(removedStatus, removedStatus.toStringMultiline());
                        return removedStatus;
                    }
                    m5288 = "Required field \"is_disconnected\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return removedStatus;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RemovedStatus removedStatus, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("is_recoverable");
            vs1.m9744(removedStatus.isRecoverable, StoneSerializers.boolean_(), w51Var, "is_disconnected").serialize((StoneSerializer) Boolean.valueOf(removedStatus.isDisconnected), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RemovedStatus(boolean z, boolean z2) {
        this.isRecoverable = z;
        this.isDisconnected = z2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            RemovedStatus removedStatus = (RemovedStatus) obj;
            if (this.isRecoverable == removedStatus.isRecoverable && this.isDisconnected == removedStatus.isDisconnected) {
                return true;
            }
        }
        return false;
    }

    public boolean getIsDisconnected() {
        return this.isDisconnected;
    }

    public boolean getIsRecoverable() {
        return this.isRecoverable;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.isRecoverable), Boolean.valueOf(this.isDisconnected)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
