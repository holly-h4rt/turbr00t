package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.PaperDefaultFolderPolicy;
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
public class PaperDefaultFolderPolicyChangedDetails {
    protected final PaperDefaultFolderPolicy newValue;
    protected final PaperDefaultFolderPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperDefaultFolderPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDefaultFolderPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperDefaultFolderPolicyChangedDetails paperDefaultFolderPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PaperDefaultFolderPolicy paperDefaultFolderPolicy = null;
                PaperDefaultFolderPolicy paperDefaultFolderPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        paperDefaultFolderPolicy = PaperDefaultFolderPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        paperDefaultFolderPolicy2 = PaperDefaultFolderPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (paperDefaultFolderPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (paperDefaultFolderPolicy2 != null) {
                        paperDefaultFolderPolicyChangedDetails = new PaperDefaultFolderPolicyChangedDetails(paperDefaultFolderPolicy, paperDefaultFolderPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperDefaultFolderPolicyChangedDetails, paperDefaultFolderPolicyChangedDetails.toStringMultiline());
                        return paperDefaultFolderPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperDefaultFolderPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDefaultFolderPolicyChangedDetails paperDefaultFolderPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            PaperDefaultFolderPolicy.Serializer serializer = PaperDefaultFolderPolicy.Serializer.INSTANCE;
            serializer.serialize(paperDefaultFolderPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(paperDefaultFolderPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDefaultFolderPolicyChangedDetails(PaperDefaultFolderPolicy paperDefaultFolderPolicy, PaperDefaultFolderPolicy paperDefaultFolderPolicy2) {
        if (paperDefaultFolderPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = paperDefaultFolderPolicy;
        if (paperDefaultFolderPolicy2 != null) {
            this.previousValue = paperDefaultFolderPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PaperDefaultFolderPolicyChangedDetails paperDefaultFolderPolicyChangedDetails;
        PaperDefaultFolderPolicy paperDefaultFolderPolicy;
        PaperDefaultFolderPolicy paperDefaultFolderPolicy2;
        PaperDefaultFolderPolicy paperDefaultFolderPolicy3;
        PaperDefaultFolderPolicy paperDefaultFolderPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((paperDefaultFolderPolicy = this.newValue) == (paperDefaultFolderPolicy2 = (paperDefaultFolderPolicyChangedDetails = (PaperDefaultFolderPolicyChangedDetails) obj).newValue) || paperDefaultFolderPolicy.equals(paperDefaultFolderPolicy2)) && ((paperDefaultFolderPolicy3 = this.previousValue) == (paperDefaultFolderPolicy4 = paperDefaultFolderPolicyChangedDetails.previousValue) || paperDefaultFolderPolicy3.equals(paperDefaultFolderPolicy4));
        }
        return true;
    }

    public PaperDefaultFolderPolicy getNewValue() {
        return this.newValue;
    }

    public PaperDefaultFolderPolicy getPreviousValue() {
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
