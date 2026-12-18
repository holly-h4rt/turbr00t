package com.dropbox.core.v2.files;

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
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperCreateResult {
    protected final String fileId;
    protected final long paperRevision;
    protected final String resultPath;
    protected final String url;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperCreateResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperCreateResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("url".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("result_path".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("file_id".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("paper_revision".equals(mo4081)) {
                        l = StoneSerializers.int64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"url\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"result_path\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"file_id\" missing.";
                } else {
                    if (l != null) {
                        PaperCreateResult paperCreateResult = new PaperCreateResult(str2, str3, str4, l.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperCreateResult, paperCreateResult.toStringMultiline());
                        return paperCreateResult;
                    }
                    m5288 = "Required field \"paper_revision\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperCreateResult paperCreateResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("url");
            zw1.m10459(zw1.m10459(StoneSerializers.string(), paperCreateResult.url, w51Var, "result_path"), paperCreateResult.resultPath, w51Var, "file_id").serialize((StoneSerializer) paperCreateResult.fileId, w51Var);
            w51Var.mo5803("paper_revision");
            StoneSerializers.int64().serialize((StoneSerializer<Long>) Long.valueOf(paperCreateResult.paperRevision), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperCreateResult(String str, String str2, String str3, long j) {
        if (str == null) {
            jk.m6316("Required value for 'url' is null");
            throw null;
        }
        this.url = str;
        if (str2 == null) {
            jk.m6316("Required value for 'resultPath' is null");
            throw null;
        }
        this.resultPath = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'fileId' is null");
            throw null;
        }
        if (str3.length() < 4) {
            jk.m6316("String 'fileId' is shorter than 4");
            throw null;
        }
        if (!Pattern.matches("id:.+", str3)) {
            jk.m6316("String 'fileId' does not match pattern");
            throw null;
        }
        this.fileId = str3;
        this.paperRevision = j;
    }

    public boolean equals(Object obj) {
        PaperCreateResult paperCreateResult;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.url) == (str2 = (paperCreateResult = (PaperCreateResult) obj).url) || str.equals(str2)) && (((str3 = this.resultPath) == (str4 = paperCreateResult.resultPath) || str3.equals(str4)) && (((str5 = this.fileId) == (str6 = paperCreateResult.fileId) || str5.equals(str6)) && this.paperRevision == paperCreateResult.paperRevision));
        }
        return true;
    }

    public String getFileId() {
        return this.fileId;
    }

    public long getPaperRevision() {
        return this.paperRevision;
    }

    public String getResultPath() {
        return this.resultPath;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.resultPath, this.fileId, Long.valueOf(this.paperRevision)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
