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
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SharedContentRestoreInviteesDetails {
    protected final List<String> invitees;
    protected final AccessLevel sharedContentAccessLevel;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentRestoreInviteesDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentRestoreInviteesDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedContentRestoreInviteesDetails sharedContentRestoreInviteesDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccessLevel accessLevel = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_content_access_level".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("invitees".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessLevel == null) {
                    m5288 = "Required field \"shared_content_access_level\" missing.";
                } else {
                    if (list != null) {
                        sharedContentRestoreInviteesDetails = new SharedContentRestoreInviteesDetails(accessLevel, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(sharedContentRestoreInviteesDetails, sharedContentRestoreInviteesDetails.toStringMultiline());
                        return sharedContentRestoreInviteesDetails;
                    }
                    m5288 = "Required field \"invitees\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedContentRestoreInviteesDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentRestoreInviteesDetails sharedContentRestoreInviteesDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_content_access_level");
            AccessLevel.Serializer.INSTANCE.serialize(sharedContentRestoreInviteesDetails.sharedContentAccessLevel, w51Var);
            w51Var.mo5803("invitees");
            StoneSerializers.list(StoneSerializers.string()).serialize((StoneSerializer) sharedContentRestoreInviteesDetails.invitees, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentRestoreInviteesDetails(AccessLevel accessLevel, List<String> list) {
        if (accessLevel == null) {
            jk.m6316("Required value for 'sharedContentAccessLevel' is null");
            throw null;
        }
        this.sharedContentAccessLevel = accessLevel;
        if (list == null) {
            jk.m6316("Required value for 'invitees' is null");
            throw null;
        }
        for (String str : list) {
            if (str == null) {
                jk.m6316("An item in list 'invitees' is null");
                throw null;
            }
            if (str.length() > 255) {
                jk.m6316("Stringan item in list 'invitees' is longer than 255");
                throw null;
            }
        }
        this.invitees = list;
    }

    public boolean equals(Object obj) {
        SharedContentRestoreInviteesDetails sharedContentRestoreInviteesDetails;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((accessLevel = this.sharedContentAccessLevel) == (accessLevel2 = (sharedContentRestoreInviteesDetails = (SharedContentRestoreInviteesDetails) obj).sharedContentAccessLevel) || accessLevel.equals(accessLevel2)) && ((list = this.invitees) == (list2 = sharedContentRestoreInviteesDetails.invitees) || list.equals(list2));
        }
        return true;
    }

    public List<String> getInvitees() {
        return this.invitees;
    }

    public AccessLevel getSharedContentAccessLevel() {
        return this.sharedContentAccessLevel;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedContentAccessLevel, this.invitees});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
