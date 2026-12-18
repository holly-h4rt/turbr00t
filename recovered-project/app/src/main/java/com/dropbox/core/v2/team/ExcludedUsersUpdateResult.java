package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.ExcludedUsersUpdateStatus;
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
/* loaded from: classes.dex */
public class ExcludedUsersUpdateResult {
    protected final ExcludedUsersUpdateStatus status;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ExcludedUsersUpdateResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ExcludedUsersUpdateResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ExcludedUsersUpdateResult excludedUsersUpdateResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ExcludedUsersUpdateStatus excludedUsersUpdateStatus = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("status", f61Var)) {
                        excludedUsersUpdateStatus = ExcludedUsersUpdateStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (excludedUsersUpdateStatus != null) {
                    excludedUsersUpdateResult = new ExcludedUsersUpdateResult(excludedUsersUpdateStatus);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(excludedUsersUpdateResult, excludedUsersUpdateResult.toStringMultiline());
                    return excludedUsersUpdateResult;
                }
                m5288 = "Required field \"status\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return excludedUsersUpdateResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ExcludedUsersUpdateResult excludedUsersUpdateResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("status");
            ExcludedUsersUpdateStatus.Serializer.INSTANCE.serialize(excludedUsersUpdateResult.status, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ExcludedUsersUpdateResult(ExcludedUsersUpdateStatus excludedUsersUpdateStatus) {
        if (excludedUsersUpdateStatus != null) {
            this.status = excludedUsersUpdateStatus;
        } else {
            jk.m6316("Required value for 'status' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ExcludedUsersUpdateStatus excludedUsersUpdateStatus;
        ExcludedUsersUpdateStatus excludedUsersUpdateStatus2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((excludedUsersUpdateStatus = this.status) == (excludedUsersUpdateStatus2 = ((ExcludedUsersUpdateResult) obj).status) || excludedUsersUpdateStatus.equals(excludedUsersUpdateStatus2));
        }
        return true;
    }

    public ExcludedUsersUpdateStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.status});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
