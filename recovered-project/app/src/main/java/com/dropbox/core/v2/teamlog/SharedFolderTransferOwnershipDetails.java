package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
public class SharedFolderTransferOwnershipDetails {
    protected final String newOwnerEmail;
    protected final String previousOwnerEmail;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedFolderTransferOwnershipDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedFolderTransferOwnershipDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedFolderTransferOwnershipDetails sharedFolderTransferOwnershipDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_owner_email".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("previous_owner_email".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    sharedFolderTransferOwnershipDetails = new SharedFolderTransferOwnershipDetails(str2, str3);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedFolderTransferOwnershipDetails, sharedFolderTransferOwnershipDetails.toStringMultiline());
                    return sharedFolderTransferOwnershipDetails;
                }
                m5288 = "Required field \"new_owner_email\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedFolderTransferOwnershipDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedFolderTransferOwnershipDetails sharedFolderTransferOwnershipDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_owner_email");
            StoneSerializers.string().serialize((StoneSerializer<String>) sharedFolderTransferOwnershipDetails.newOwnerEmail, w51Var);
            if (sharedFolderTransferOwnershipDetails.previousOwnerEmail != null) {
                zw1.m10447("previous_owner_email", w51Var).serialize((StoneSerializer) sharedFolderTransferOwnershipDetails.previousOwnerEmail, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedFolderTransferOwnershipDetails(String str) {
        this(str, null);
    }

    public SharedFolderTransferOwnershipDetails(String str, String str2) {
        if (str2 != null && str2.length() > 255) {
            jk.m6316("String 'previousOwnerEmail' is longer than 255");
            throw null;
        }
        this.previousOwnerEmail = str2;
        if (str == null) {
            jk.m6316("Required value for 'newOwnerEmail' is null");
            throw null;
        }
        if (str.length() <= 255) {
            this.newOwnerEmail = str;
        } else {
            jk.m6316("String 'newOwnerEmail' is longer than 255");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SharedFolderTransferOwnershipDetails sharedFolderTransferOwnershipDetails;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.newOwnerEmail) == (str2 = (sharedFolderTransferOwnershipDetails = (SharedFolderTransferOwnershipDetails) obj).newOwnerEmail) || str.equals(str2))) {
            String str3 = this.previousOwnerEmail;
            String str4 = sharedFolderTransferOwnershipDetails.previousOwnerEmail;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getNewOwnerEmail() {
        return this.newOwnerEmail;
    }

    public String getPreviousOwnerEmail() {
        return this.previousOwnerEmail;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousOwnerEmail, this.newOwnerEmail});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
