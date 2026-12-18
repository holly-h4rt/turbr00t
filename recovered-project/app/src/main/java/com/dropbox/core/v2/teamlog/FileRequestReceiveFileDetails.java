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
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FileRequestReceiveFileDetails {
    protected final FileRequestDetails fileRequestDetails;
    protected final String fileRequestId;
    protected final List<String> submittedFileNames;
    protected final String submitterEmail;
    protected final String submitterName;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected FileRequestDetails fileRequestDetails;
        protected String fileRequestId;
        protected final List<String> submittedFileNames;
        protected String submitterEmail;
        protected String submitterName;

        public Builder(List<String> list) {
            if (list == null) {
                jk.m6316("Required value for 'submittedFileNames' is null");
                throw null;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'submittedFileNames' is null");
                    throw null;
                }
            }
            this.submittedFileNames = list;
            this.fileRequestId = null;
            this.fileRequestDetails = null;
            this.submitterName = null;
            this.submitterEmail = null;
        }

        public FileRequestReceiveFileDetails build() {
            return new FileRequestReceiveFileDetails(this.submittedFileNames, this.fileRequestId, this.fileRequestDetails, this.submitterName, this.submitterEmail);
        }

        public Builder withFileRequestDetails(FileRequestDetails fileRequestDetails) {
            this.fileRequestDetails = fileRequestDetails;
            return this;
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

        public Builder withSubmitterEmail(String str) {
            if (str == null || str.length() <= 255) {
                this.submitterEmail = str;
                return this;
            }
            jk.m6316("String 'submitterEmail' is longer than 255");
            return null;
        }

        public Builder withSubmitterName(String str) {
            this.submitterName = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileRequestReceiveFileDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileRequestReceiveFileDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                String str2 = null;
                FileRequestDetails fileRequestDetails = null;
                String str3 = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("submitted_file_names".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("file_request_id".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("file_request_details".equals(mo4081)) {
                        fileRequestDetails = (FileRequestDetails) StoneSerializers.nullableStruct(FileRequestDetails.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("submitter_name".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("submitter_email".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    FileRequestReceiveFileDetails fileRequestReceiveFileDetails = new FileRequestReceiveFileDetails(list, str2, fileRequestDetails, str3, str4);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(fileRequestReceiveFileDetails, fileRequestReceiveFileDetails.toStringMultiline());
                    return fileRequestReceiveFileDetails;
                }
                m5288 = "Required field \"submitted_file_names\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileRequestReceiveFileDetails fileRequestReceiveFileDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("submitted_file_names", w51Var).serialize((StoneSerializer) fileRequestReceiveFileDetails.submittedFileNames, w51Var);
            if (fileRequestReceiveFileDetails.fileRequestId != null) {
                zw1.m10447("file_request_id", w51Var).serialize((StoneSerializer) fileRequestReceiveFileDetails.fileRequestId, w51Var);
            }
            if (fileRequestReceiveFileDetails.fileRequestDetails != null) {
                w51Var.mo5803("file_request_details");
                StoneSerializers.nullableStruct(FileRequestDetails.Serializer.INSTANCE).serialize((StructSerializer) fileRequestReceiveFileDetails.fileRequestDetails, w51Var);
            }
            if (fileRequestReceiveFileDetails.submitterName != null) {
                zw1.m10447("submitter_name", w51Var).serialize((StoneSerializer) fileRequestReceiveFileDetails.submitterName, w51Var);
            }
            if (fileRequestReceiveFileDetails.submitterEmail != null) {
                zw1.m10447("submitter_email", w51Var).serialize((StoneSerializer) fileRequestReceiveFileDetails.submitterEmail, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileRequestReceiveFileDetails(List<String> list) {
        this(list, null, null, null, null);
    }

    public FileRequestReceiveFileDetails(List<String> list, String str, FileRequestDetails fileRequestDetails, String str2, String str3) {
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
        this.fileRequestDetails = fileRequestDetails;
        if (list == null) {
            jk.m6316("Required value for 'submittedFileNames' is null");
            throw null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'submittedFileNames' is null");
                throw null;
            }
        }
        this.submittedFileNames = list;
        this.submitterName = str2;
        if (str3 == null || str3.length() <= 255) {
            this.submitterEmail = str3;
        } else {
            jk.m6316("String 'submitterEmail' is longer than 255");
            throw null;
        }
    }

    public static Builder newBuilder(List<String> list) {
        return new Builder(list);
    }

    public boolean equals(Object obj) {
        FileRequestReceiveFileDetails fileRequestReceiveFileDetails;
        List<String> list;
        List<String> list2;
        String str;
        String str2;
        FileRequestDetails fileRequestDetails;
        FileRequestDetails fileRequestDetails2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((list = this.submittedFileNames) == (list2 = (fileRequestReceiveFileDetails = (FileRequestReceiveFileDetails) obj).submittedFileNames) || list.equals(list2)) && (((str = this.fileRequestId) == (str2 = fileRequestReceiveFileDetails.fileRequestId) || (str != null && str.equals(str2))) && (((fileRequestDetails = this.fileRequestDetails) == (fileRequestDetails2 = fileRequestReceiveFileDetails.fileRequestDetails) || (fileRequestDetails != null && fileRequestDetails.equals(fileRequestDetails2))) && ((str3 = this.submitterName) == (str4 = fileRequestReceiveFileDetails.submitterName) || (str3 != null && str3.equals(str4))))))) {
            String str5 = this.submitterEmail;
            String str6 = fileRequestReceiveFileDetails.submitterEmail;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public FileRequestDetails getFileRequestDetails() {
        return this.fileRequestDetails;
    }

    public String getFileRequestId() {
        return this.fileRequestId;
    }

    public List<String> getSubmittedFileNames() {
        return this.submittedFileNames;
    }

    public String getSubmitterEmail() {
        return this.submitterEmail;
    }

    public String getSubmitterName() {
        return this.submitterName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.fileRequestId, this.fileRequestDetails, this.submittedFileNames, this.submitterName, this.submitterEmail});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
