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
public class FileRequestChangeDetails {
    protected final String fileRequestId;
    protected final FileRequestDetails newDetails;
    protected final FileRequestDetails previousDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String fileRequestId;
        protected final FileRequestDetails newDetails;
        protected FileRequestDetails previousDetails;

        public Builder(FileRequestDetails fileRequestDetails) {
            if (fileRequestDetails == null) {
                jk.m6316("Required value for 'newDetails' is null");
                throw null;
            }
            this.newDetails = fileRequestDetails;
            this.fileRequestId = null;
            this.previousDetails = null;
        }

        public FileRequestChangeDetails build() {
            return new FileRequestChangeDetails(this.newDetails, this.fileRequestId, this.previousDetails);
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

        public Builder withPreviousDetails(FileRequestDetails fileRequestDetails) {
            this.previousDetails = fileRequestDetails;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileRequestChangeDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileRequestChangeDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileRequestChangeDetails fileRequestChangeDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FileRequestDetails fileRequestDetails = null;
                String str2 = null;
                FileRequestDetails fileRequestDetails2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_details".equals(mo4081)) {
                        fileRequestDetails = FileRequestDetails.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("file_request_id".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("previous_details".equals(mo4081)) {
                        fileRequestDetails2 = (FileRequestDetails) StoneSerializers.nullableStruct(FileRequestDetails.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fileRequestDetails != null) {
                    fileRequestChangeDetails = new FileRequestChangeDetails(fileRequestDetails, str2, fileRequestDetails2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(fileRequestChangeDetails, fileRequestChangeDetails.toStringMultiline());
                    return fileRequestChangeDetails;
                }
                m5288 = "Required field \"new_details\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileRequestChangeDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileRequestChangeDetails fileRequestChangeDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_details");
            FileRequestDetails.Serializer serializer = FileRequestDetails.Serializer.INSTANCE;
            serializer.serialize((FileRequestDetails.Serializer) fileRequestChangeDetails.newDetails, w51Var);
            if (fileRequestChangeDetails.fileRequestId != null) {
                zw1.m10447("file_request_id", w51Var).serialize((StoneSerializer) fileRequestChangeDetails.fileRequestId, w51Var);
            }
            if (fileRequestChangeDetails.previousDetails != null) {
                w51Var.mo5803("previous_details");
                StoneSerializers.nullableStruct(serializer).serialize((StructSerializer) fileRequestChangeDetails.previousDetails, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileRequestChangeDetails(FileRequestDetails fileRequestDetails) {
        this(fileRequestDetails, null, null);
    }

    public FileRequestChangeDetails(FileRequestDetails fileRequestDetails, String str, FileRequestDetails fileRequestDetails2) {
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
        this.previousDetails = fileRequestDetails2;
        if (fileRequestDetails != null) {
            this.newDetails = fileRequestDetails;
        } else {
            jk.m6316("Required value for 'newDetails' is null");
            throw null;
        }
    }

    public static Builder newBuilder(FileRequestDetails fileRequestDetails) {
        return new Builder(fileRequestDetails);
    }

    public boolean equals(Object obj) {
        FileRequestChangeDetails fileRequestChangeDetails;
        FileRequestDetails fileRequestDetails;
        FileRequestDetails fileRequestDetails2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((fileRequestDetails = this.newDetails) == (fileRequestDetails2 = (fileRequestChangeDetails = (FileRequestChangeDetails) obj).newDetails) || fileRequestDetails.equals(fileRequestDetails2)) && ((str = this.fileRequestId) == (str2 = fileRequestChangeDetails.fileRequestId) || (str != null && str.equals(str2))))) {
            FileRequestDetails fileRequestDetails3 = this.previousDetails;
            FileRequestDetails fileRequestDetails4 = fileRequestChangeDetails.previousDetails;
            if (fileRequestDetails3 == fileRequestDetails4) {
                return true;
            }
            if (fileRequestDetails3 != null && fileRequestDetails3.equals(fileRequestDetails4)) {
                return true;
            }
        }
        return false;
    }

    public String getFileRequestId() {
        return this.fileRequestId;
    }

    public FileRequestDetails getNewDetails() {
        return this.newDetails;
    }

    public FileRequestDetails getPreviousDetails() {
        return this.previousDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.fileRequestId, this.previousDetails, this.newDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
