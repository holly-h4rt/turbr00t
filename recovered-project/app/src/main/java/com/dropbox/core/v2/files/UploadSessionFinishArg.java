package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.CommitInfo;
import com.dropbox.core.v2.files.UploadSessionCursor;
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
/* loaded from: classes.dex */
public class UploadSessionFinishArg {
    protected final CommitInfo commit;
    protected final String contentHash;
    protected final UploadSessionCursor cursor;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UploadSessionFinishArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UploadSessionFinishArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UploadSessionFinishArg uploadSessionFinishArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                UploadSessionCursor uploadSessionCursor = null;
                CommitInfo commitInfo = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("cursor".equals(mo4081)) {
                        uploadSessionCursor = UploadSessionCursor.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("commit".equals(mo4081)) {
                        commitInfo = CommitInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("content_hash".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (uploadSessionCursor == null) {
                    m5288 = "Required field \"cursor\" missing.";
                } else {
                    if (commitInfo != null) {
                        uploadSessionFinishArg = new UploadSessionFinishArg(uploadSessionCursor, commitInfo, str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(uploadSessionFinishArg, uploadSessionFinishArg.toStringMultiline());
                        return uploadSessionFinishArg;
                    }
                    m5288 = "Required field \"commit\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return uploadSessionFinishArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UploadSessionFinishArg uploadSessionFinishArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("cursor");
            UploadSessionCursor.Serializer.INSTANCE.serialize((UploadSessionCursor.Serializer) uploadSessionFinishArg.cursor, w51Var);
            w51Var.mo5803("commit");
            CommitInfo.Serializer.INSTANCE.serialize((CommitInfo.Serializer) uploadSessionFinishArg.commit, w51Var);
            if (uploadSessionFinishArg.contentHash != null) {
                zw1.m10447("content_hash", w51Var).serialize((StoneSerializer) uploadSessionFinishArg.contentHash, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UploadSessionFinishArg(UploadSessionCursor uploadSessionCursor, CommitInfo commitInfo) {
        this(uploadSessionCursor, commitInfo, null);
    }

    public UploadSessionFinishArg(UploadSessionCursor uploadSessionCursor, CommitInfo commitInfo, String str) {
        if (uploadSessionCursor == null) {
            jk.m6316("Required value for 'cursor' is null");
            throw null;
        }
        this.cursor = uploadSessionCursor;
        if (commitInfo == null) {
            jk.m6316("Required value for 'commit' is null");
            throw null;
        }
        this.commit = commitInfo;
        if (str != null) {
            if (str.length() < 64) {
                jk.m6316("String 'contentHash' is shorter than 64");
                throw null;
            }
            if (str.length() > 64) {
                jk.m6316("String 'contentHash' is longer than 64");
                throw null;
            }
        }
        this.contentHash = str;
    }

    public boolean equals(Object obj) {
        UploadSessionFinishArg uploadSessionFinishArg;
        UploadSessionCursor uploadSessionCursor;
        UploadSessionCursor uploadSessionCursor2;
        CommitInfo commitInfo;
        CommitInfo commitInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((uploadSessionCursor = this.cursor) == (uploadSessionCursor2 = (uploadSessionFinishArg = (UploadSessionFinishArg) obj).cursor) || uploadSessionCursor.equals(uploadSessionCursor2)) && ((commitInfo = this.commit) == (commitInfo2 = uploadSessionFinishArg.commit) || commitInfo.equals(commitInfo2)))) {
            String str = this.contentHash;
            String str2 = uploadSessionFinishArg.contentHash;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public CommitInfo getCommit() {
        return this.commit;
    }

    public String getContentHash() {
        return this.contentHash;
    }

    public UploadSessionCursor getCursor() {
        return this.cursor;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.cursor, this.commit, this.contentHash});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
