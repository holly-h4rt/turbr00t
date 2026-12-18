package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FileRequestsPolicy;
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
public class FileRequestsChangePolicyDetails {
    protected final FileRequestsPolicy newValue;
    protected final FileRequestsPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileRequestsChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileRequestsChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileRequestsChangePolicyDetails fileRequestsChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FileRequestsPolicy fileRequestsPolicy = null;
                FileRequestsPolicy fileRequestsPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        fileRequestsPolicy = FileRequestsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        fileRequestsPolicy2 = (FileRequestsPolicy) StoneSerializers.nullable(FileRequestsPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fileRequestsPolicy != null) {
                    fileRequestsChangePolicyDetails = new FileRequestsChangePolicyDetails(fileRequestsPolicy, fileRequestsPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(fileRequestsChangePolicyDetails, fileRequestsChangePolicyDetails.toStringMultiline());
                    return fileRequestsChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileRequestsChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileRequestsChangePolicyDetails fileRequestsChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            FileRequestsPolicy.Serializer serializer = FileRequestsPolicy.Serializer.INSTANCE;
            serializer.serialize(fileRequestsChangePolicyDetails.newValue, w51Var);
            if (fileRequestsChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) fileRequestsChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileRequestsChangePolicyDetails(FileRequestsPolicy fileRequestsPolicy) {
        this(fileRequestsPolicy, null);
    }

    public FileRequestsChangePolicyDetails(FileRequestsPolicy fileRequestsPolicy, FileRequestsPolicy fileRequestsPolicy2) {
        if (fileRequestsPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = fileRequestsPolicy;
        this.previousValue = fileRequestsPolicy2;
    }

    public boolean equals(Object obj) {
        FileRequestsChangePolicyDetails fileRequestsChangePolicyDetails;
        FileRequestsPolicy fileRequestsPolicy;
        FileRequestsPolicy fileRequestsPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((fileRequestsPolicy = this.newValue) == (fileRequestsPolicy2 = (fileRequestsChangePolicyDetails = (FileRequestsChangePolicyDetails) obj).newValue) || fileRequestsPolicy.equals(fileRequestsPolicy2))) {
            FileRequestsPolicy fileRequestsPolicy3 = this.previousValue;
            FileRequestsPolicy fileRequestsPolicy4 = fileRequestsChangePolicyDetails.previousValue;
            if (fileRequestsPolicy3 == fileRequestsPolicy4) {
                return true;
            }
            if (fileRequestsPolicy3 != null && fileRequestsPolicy3.equals(fileRequestsPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public FileRequestsPolicy getNewValue() {
        return this.newValue;
    }

    public FileRequestsPolicy getPreviousValue() {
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
