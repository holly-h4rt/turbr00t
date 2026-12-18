package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SharedContentRemoveInviteesDetails {
    protected final List<String> invitees;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentRemoveInviteesDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentRemoveInviteesDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedContentRemoveInviteesDetails sharedContentRemoveInviteesDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("invitees", f61Var)) {
                        list = (List) vs1.O(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    sharedContentRemoveInviteesDetails = new SharedContentRemoveInviteesDetails(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedContentRemoveInviteesDetails, sharedContentRemoveInviteesDetails.toStringMultiline());
                    return sharedContentRemoveInviteesDetails;
                }
                m5288 = "Required field \"invitees\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedContentRemoveInviteesDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentRemoveInviteesDetails sharedContentRemoveInviteesDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("invitees", w51Var).serialize((StoneSerializer) sharedContentRemoveInviteesDetails.invitees, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentRemoveInviteesDetails(List<String> list) {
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
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.invitees) == (list2 = ((SharedContentRemoveInviteesDetails) obj).invitees) || list.equals(list2));
        }
        return true;
    }

    public List<String> getInvitees() {
        return this.invitees;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.invitees});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
