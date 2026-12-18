package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SharedContentClaimInvitationDetails {
    protected final String sharedContentLink;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentClaimInvitationDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentClaimInvitationDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String str2 = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            while (((cu1) f61Var).f3865 == o61.f10578) {
                if (zw1.m10458("shared_content_link", f61Var)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SharedContentClaimInvitationDetails sharedContentClaimInvitationDetails = new SharedContentClaimInvitationDetails(str2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(sharedContentClaimInvitationDetails, sharedContentClaimInvitationDetails.toStringMultiline());
            return sharedContentClaimInvitationDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentClaimInvitationDetails sharedContentClaimInvitationDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (sharedContentClaimInvitationDetails.sharedContentLink != null) {
                zw1.m10447("shared_content_link", w51Var).serialize((StoneSerializer) sharedContentClaimInvitationDetails.sharedContentLink, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentClaimInvitationDetails() {
        this(null);
    }

    public SharedContentClaimInvitationDetails(String str) {
        this.sharedContentLink = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            String str = this.sharedContentLink;
            String str2 = ((SharedContentClaimInvitationDetails) obj).sharedContentLink;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String getSharedContentLink() {
        return this.sharedContentLink;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedContentLink});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
