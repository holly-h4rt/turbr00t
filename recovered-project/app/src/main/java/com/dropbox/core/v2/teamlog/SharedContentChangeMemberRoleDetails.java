package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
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
public class SharedContentChangeMemberRoleDetails {
    protected final AccessLevel newAccessLevel;
    protected final AccessLevel previousAccessLevel;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentChangeMemberRoleDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentChangeMemberRoleDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedContentChangeMemberRoleDetails sharedContentChangeMemberRoleDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccessLevel accessLevel = null;
                AccessLevel accessLevel2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_access_level".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_access_level".equals(mo4081)) {
                        accessLevel2 = (AccessLevel) StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessLevel != null) {
                    sharedContentChangeMemberRoleDetails = new SharedContentChangeMemberRoleDetails(accessLevel, accessLevel2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedContentChangeMemberRoleDetails, sharedContentChangeMemberRoleDetails.toStringMultiline());
                    return sharedContentChangeMemberRoleDetails;
                }
                m5288 = "Required field \"new_access_level\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedContentChangeMemberRoleDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentChangeMemberRoleDetails sharedContentChangeMemberRoleDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_access_level");
            AccessLevel.Serializer serializer = AccessLevel.Serializer.INSTANCE;
            serializer.serialize(sharedContentChangeMemberRoleDetails.newAccessLevel, w51Var);
            if (sharedContentChangeMemberRoleDetails.previousAccessLevel != null) {
                w51Var.mo5803("previous_access_level");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharedContentChangeMemberRoleDetails.previousAccessLevel, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentChangeMemberRoleDetails(AccessLevel accessLevel) {
        this(accessLevel, null);
    }

    public SharedContentChangeMemberRoleDetails(AccessLevel accessLevel, AccessLevel accessLevel2) {
        this.previousAccessLevel = accessLevel2;
        if (accessLevel != null) {
            this.newAccessLevel = accessLevel;
        } else {
            jk.m6316("Required value for 'newAccessLevel' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SharedContentChangeMemberRoleDetails sharedContentChangeMemberRoleDetails;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((accessLevel = this.newAccessLevel) == (accessLevel2 = (sharedContentChangeMemberRoleDetails = (SharedContentChangeMemberRoleDetails) obj).newAccessLevel) || accessLevel.equals(accessLevel2))) {
            AccessLevel accessLevel3 = this.previousAccessLevel;
            AccessLevel accessLevel4 = sharedContentChangeMemberRoleDetails.previousAccessLevel;
            if (accessLevel3 == accessLevel4) {
                return true;
            }
            if (accessLevel3 != null && accessLevel3.equals(accessLevel4)) {
                return true;
            }
        }
        return false;
    }

    public AccessLevel getNewAccessLevel() {
        return this.newAccessLevel;
    }

    public AccessLevel getPreviousAccessLevel() {
        return this.previousAccessLevel;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousAccessLevel, this.newAccessLevel});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
