package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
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
/* loaded from: classes2.dex */
public class SharedContentRestoreMemberDetails {
    protected final AccessLevel sharedContentAccessLevel;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentRestoreMemberDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentRestoreMemberDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedContentRestoreMemberDetails sharedContentRestoreMemberDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccessLevel accessLevel = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("shared_content_access_level", f61Var)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessLevel != null) {
                    sharedContentRestoreMemberDetails = new SharedContentRestoreMemberDetails(accessLevel);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedContentRestoreMemberDetails, sharedContentRestoreMemberDetails.toStringMultiline());
                    return sharedContentRestoreMemberDetails;
                }
                m5288 = "Required field \"shared_content_access_level\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedContentRestoreMemberDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentRestoreMemberDetails sharedContentRestoreMemberDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_content_access_level");
            AccessLevel.Serializer.INSTANCE.serialize(sharedContentRestoreMemberDetails.sharedContentAccessLevel, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentRestoreMemberDetails(AccessLevel accessLevel) {
        if (accessLevel != null) {
            this.sharedContentAccessLevel = accessLevel;
        } else {
            jk.m6316("Required value for 'sharedContentAccessLevel' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((accessLevel = this.sharedContentAccessLevel) == (accessLevel2 = ((SharedContentRestoreMemberDetails) obj).sharedContentAccessLevel) || accessLevel.equals(accessLevel2));
        }
        return true;
    }

    public AccessLevel getSharedContentAccessLevel() {
        return this.sharedContentAccessLevel;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedContentAccessLevel});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
