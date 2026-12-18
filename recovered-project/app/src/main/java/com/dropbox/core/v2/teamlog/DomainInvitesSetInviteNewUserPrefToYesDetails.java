package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.f30;
import i.f61;
import i.hb1;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class DomainInvitesSetInviteNewUserPrefToYesDetails {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DomainInvitesSetInviteNewUserPrefToYesDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DomainInvitesSetInviteNewUserPrefToYesDetails deserialize(f61 f61Var, boolean z) {
            String str;
            DomainInvitesSetInviteNewUserPrefToYesDetails domainInvitesSetInviteNewUserPrefToYesDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                domainInvitesSetInviteNewUserPrefToYesDetails = new DomainInvitesSetInviteNewUserPrefToYesDetails();
                if (!z) {
                    StoneSerializer.expectEndObject(f61Var);
                }
                StoneDeserializerLogger.log(domainInvitesSetInviteNewUserPrefToYesDetails, domainInvitesSetInviteNewUserPrefToYesDetails.toStringMultiline());
            } else {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
            }
            return domainInvitesSetInviteNewUserPrefToYesDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DomainInvitesSetInviteNewUserPrefToYesDetails domainInvitesSetInviteNewUserPrefToYesDetails, w51 w51Var, boolean z) {
            if (z) {
                return;
            }
            w51Var.mo5816();
            w51Var.mo5798();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return getClass().toString().hashCode();
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
