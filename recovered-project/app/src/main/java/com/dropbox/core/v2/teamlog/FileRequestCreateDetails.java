package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FileRequestDetails;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FileRequestCreateDetails {
    protected final String fileRequestId;
    protected final FileRequestDetails requestDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String fileRequestId = null;
        protected FileRequestDetails requestDetails = null;

        public FileRequestCreateDetails build() {
            return new FileRequestCreateDetails(this.fileRequestId, this.requestDetails);
        }

        public Builder withFileRequestId(String str) {
            String str2;
            if (str != null) {
                if (str.length() >= 1) {
                    str2 = Pattern.matches("[-_0-9a-zA-Z]+", str) ? "String 'fileRequestId' is shorter than 1" : "String 'fileRequestId' does not match pattern";
                }
                jk.m6316(str2);
                return null;
            }
            this.fileRequestId = str;
            return this;
        }

        public Builder withRequestDetails(FileRequestDetails fileRequestDetails) {
            this.requestDetails = fileRequestDetails;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileRequestCreateDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileRequestCreateDetails deserialize(f61 f61Var, boolean z) {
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
            FileRequestDetails fileRequestDetails = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("file_request_id".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("request_details".equals(mo4081)) {
                    fileRequestDetails = (FileRequestDetails) StoneSerializers.nullableStruct(FileRequestDetails.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            FileRequestCreateDetails fileRequestCreateDetails = new FileRequestCreateDetails(str2, fileRequestDetails);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(fileRequestCreateDetails, fileRequestCreateDetails.toStringMultiline());
            return fileRequestCreateDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileRequestCreateDetails fileRequestCreateDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (fileRequestCreateDetails.fileRequestId != null) {
                zw1.m10447("file_request_id", w51Var).serialize((StoneSerializer) fileRequestCreateDetails.fileRequestId, w51Var);
            }
            if (fileRequestCreateDetails.requestDetails != null) {
                w51Var.mo5803("request_details");
                StoneSerializers.nullableStruct(FileRequestDetails.Serializer.INSTANCE).serialize((StructSerializer) fileRequestCreateDetails.requestDetails, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileRequestCreateDetails() {
        this(null, null);
    }

    public FileRequestCreateDetails(String str, FileRequestDetails fileRequestDetails) {
        if (str != null) {
            if (str.length() < 1) {
                jk.m6316("String 'fileRequestId' is shorter than 1");
                throw null;
            }
            if (!Pattern.matches("[-_0-9a-zA-Z]+", str)) {
                jk.m6316("String 'fileRequestId' does not match pattern");
                throw null;
            }
        }
        this.fileRequestId = str;
        this.requestDetails = fileRequestDetails;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        FileRequestCreateDetails fileRequestCreateDetails;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.fileRequestId) == (str2 = (fileRequestCreateDetails = (FileRequestCreateDetails) obj).fileRequestId) || (str != null && str.equals(str2)))) {
            FileRequestDetails fileRequestDetails = this.requestDetails;
            FileRequestDetails fileRequestDetails2 = fileRequestCreateDetails.requestDetails;
            if (fileRequestDetails == fileRequestDetails2) {
                return true;
            }
            if (fileRequestDetails != null && fileRequestDetails.equals(fileRequestDetails2)) {
                return true;
            }
        }
        return false;
    }

    public String getFileRequestId() {
        return this.fileRequestId;
    }

    public FileRequestDetails getRequestDetails() {
        return this.requestDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.fileRequestId, this.requestDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
