package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FolderLinkRestrictionPolicy;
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
public class FolderLinkRestrictionPolicyChangedDetails {
    protected final FolderLinkRestrictionPolicy newValue;
    protected final FolderLinkRestrictionPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FolderLinkRestrictionPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FolderLinkRestrictionPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FolderLinkRestrictionPolicyChangedDetails folderLinkRestrictionPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FolderLinkRestrictionPolicy folderLinkRestrictionPolicy = null;
                FolderLinkRestrictionPolicy folderLinkRestrictionPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        folderLinkRestrictionPolicy = FolderLinkRestrictionPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        folderLinkRestrictionPolicy2 = FolderLinkRestrictionPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (folderLinkRestrictionPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (folderLinkRestrictionPolicy2 != null) {
                        folderLinkRestrictionPolicyChangedDetails = new FolderLinkRestrictionPolicyChangedDetails(folderLinkRestrictionPolicy, folderLinkRestrictionPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(folderLinkRestrictionPolicyChangedDetails, folderLinkRestrictionPolicyChangedDetails.toStringMultiline());
                        return folderLinkRestrictionPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return folderLinkRestrictionPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FolderLinkRestrictionPolicyChangedDetails folderLinkRestrictionPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            FolderLinkRestrictionPolicy.Serializer serializer = FolderLinkRestrictionPolicy.Serializer.INSTANCE;
            serializer.serialize(folderLinkRestrictionPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(folderLinkRestrictionPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FolderLinkRestrictionPolicyChangedDetails(FolderLinkRestrictionPolicy folderLinkRestrictionPolicy, FolderLinkRestrictionPolicy folderLinkRestrictionPolicy2) {
        if (folderLinkRestrictionPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = folderLinkRestrictionPolicy;
        if (folderLinkRestrictionPolicy2 != null) {
            this.previousValue = folderLinkRestrictionPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        FolderLinkRestrictionPolicyChangedDetails folderLinkRestrictionPolicyChangedDetails;
        FolderLinkRestrictionPolicy folderLinkRestrictionPolicy;
        FolderLinkRestrictionPolicy folderLinkRestrictionPolicy2;
        FolderLinkRestrictionPolicy folderLinkRestrictionPolicy3;
        FolderLinkRestrictionPolicy folderLinkRestrictionPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((folderLinkRestrictionPolicy = this.newValue) == (folderLinkRestrictionPolicy2 = (folderLinkRestrictionPolicyChangedDetails = (FolderLinkRestrictionPolicyChangedDetails) obj).newValue) || folderLinkRestrictionPolicy.equals(folderLinkRestrictionPolicy2)) && ((folderLinkRestrictionPolicy3 = this.previousValue) == (folderLinkRestrictionPolicy4 = folderLinkRestrictionPolicyChangedDetails.previousValue) || folderLinkRestrictionPolicy3.equals(folderLinkRestrictionPolicy4));
        }
        return true;
    }

    public FolderLinkRestrictionPolicy getNewValue() {
        return this.newValue;
    }

    public FolderLinkRestrictionPolicy getPreviousValue() {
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
