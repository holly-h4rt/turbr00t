package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DropboxPasswordsPolicy;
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
public class DropboxPasswordsPolicyChangedDetails {
    protected final DropboxPasswordsPolicy newValue;
    protected final DropboxPasswordsPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DropboxPasswordsPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DropboxPasswordsPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DropboxPasswordsPolicyChangedDetails dropboxPasswordsPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                DropboxPasswordsPolicy dropboxPasswordsPolicy = null;
                DropboxPasswordsPolicy dropboxPasswordsPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        dropboxPasswordsPolicy = DropboxPasswordsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        dropboxPasswordsPolicy2 = DropboxPasswordsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (dropboxPasswordsPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (dropboxPasswordsPolicy2 != null) {
                        dropboxPasswordsPolicyChangedDetails = new DropboxPasswordsPolicyChangedDetails(dropboxPasswordsPolicy, dropboxPasswordsPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(dropboxPasswordsPolicyChangedDetails, dropboxPasswordsPolicyChangedDetails.toStringMultiline());
                        return dropboxPasswordsPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return dropboxPasswordsPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DropboxPasswordsPolicyChangedDetails dropboxPasswordsPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            DropboxPasswordsPolicy.Serializer serializer = DropboxPasswordsPolicy.Serializer.INSTANCE;
            serializer.serialize(dropboxPasswordsPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(dropboxPasswordsPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DropboxPasswordsPolicyChangedDetails(DropboxPasswordsPolicy dropboxPasswordsPolicy, DropboxPasswordsPolicy dropboxPasswordsPolicy2) {
        if (dropboxPasswordsPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = dropboxPasswordsPolicy;
        if (dropboxPasswordsPolicy2 != null) {
            this.previousValue = dropboxPasswordsPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        DropboxPasswordsPolicyChangedDetails dropboxPasswordsPolicyChangedDetails;
        DropboxPasswordsPolicy dropboxPasswordsPolicy;
        DropboxPasswordsPolicy dropboxPasswordsPolicy2;
        DropboxPasswordsPolicy dropboxPasswordsPolicy3;
        DropboxPasswordsPolicy dropboxPasswordsPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((dropboxPasswordsPolicy = this.newValue) == (dropboxPasswordsPolicy2 = (dropboxPasswordsPolicyChangedDetails = (DropboxPasswordsPolicyChangedDetails) obj).newValue) || dropboxPasswordsPolicy.equals(dropboxPasswordsPolicy2)) && ((dropboxPasswordsPolicy3 = this.previousValue) == (dropboxPasswordsPolicy4 = dropboxPasswordsPolicyChangedDetails.previousValue) || dropboxPasswordsPolicy3.equals(dropboxPasswordsPolicy4));
        }
        return true;
    }

    public DropboxPasswordsPolicy getNewValue() {
        return this.newValue;
    }

    public DropboxPasswordsPolicy getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
