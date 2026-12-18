package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FileTransfersPolicy;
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
public class FileTransfersPolicyChangedDetails {
    protected final FileTransfersPolicy newValue;
    protected final FileTransfersPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileTransfersPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileTransfersPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileTransfersPolicyChangedDetails fileTransfersPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FileTransfersPolicy fileTransfersPolicy = null;
                FileTransfersPolicy fileTransfersPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        fileTransfersPolicy = FileTransfersPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        fileTransfersPolicy2 = FileTransfersPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fileTransfersPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (fileTransfersPolicy2 != null) {
                        fileTransfersPolicyChangedDetails = new FileTransfersPolicyChangedDetails(fileTransfersPolicy, fileTransfersPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fileTransfersPolicyChangedDetails, fileTransfersPolicyChangedDetails.toStringMultiline());
                        return fileTransfersPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileTransfersPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileTransfersPolicyChangedDetails fileTransfersPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            FileTransfersPolicy.Serializer serializer = FileTransfersPolicy.Serializer.INSTANCE;
            serializer.serialize(fileTransfersPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(fileTransfersPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileTransfersPolicyChangedDetails(FileTransfersPolicy fileTransfersPolicy, FileTransfersPolicy fileTransfersPolicy2) {
        if (fileTransfersPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = fileTransfersPolicy;
        if (fileTransfersPolicy2 != null) {
            this.previousValue = fileTransfersPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        FileTransfersPolicyChangedDetails fileTransfersPolicyChangedDetails;
        FileTransfersPolicy fileTransfersPolicy;
        FileTransfersPolicy fileTransfersPolicy2;
        FileTransfersPolicy fileTransfersPolicy3;
        FileTransfersPolicy fileTransfersPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((fileTransfersPolicy = this.newValue) == (fileTransfersPolicy2 = (fileTransfersPolicyChangedDetails = (FileTransfersPolicyChangedDetails) obj).newValue) || fileTransfersPolicy.equals(fileTransfersPolicy2)) && ((fileTransfersPolicy3 = this.previousValue) == (fileTransfersPolicy4 = fileTransfersPolicyChangedDetails.previousValue) || fileTransfersPolicy3.equals(fileTransfersPolicy4));
        }
        return true;
    }

    public FileTransfersPolicy getNewValue() {
        return this.newValue;
    }

    public FileTransfersPolicy getPreviousValue() {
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
