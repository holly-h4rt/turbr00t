package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.FileMetadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetTemporaryLinkResult {
    protected final String link;
    protected final FileMetadata metadata;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetTemporaryLinkResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetTemporaryLinkResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GetTemporaryLinkResult getTemporaryLinkResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FileMetadata fileMetadata = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("metadata".equals(mo4081)) {
                        fileMetadata = FileMetadata.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("link".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fileMetadata == null) {
                    m5288 = "Required field \"metadata\" missing.";
                } else {
                    if (str2 != null) {
                        getTemporaryLinkResult = new GetTemporaryLinkResult(fileMetadata, str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(getTemporaryLinkResult, getTemporaryLinkResult.toStringMultiline());
                        return getTemporaryLinkResult;
                    }
                    m5288 = "Required field \"link\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return getTemporaryLinkResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetTemporaryLinkResult getTemporaryLinkResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("metadata");
            FileMetadata.Serializer.INSTANCE.serialize((FileMetadata.Serializer) getTemporaryLinkResult.metadata, w51Var);
            w51Var.mo5803("link");
            StoneSerializers.string().serialize((StoneSerializer<String>) getTemporaryLinkResult.link, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetTemporaryLinkResult(FileMetadata fileMetadata, String str) {
        if (fileMetadata == null) {
            jk.m6316("Required value for 'metadata' is null");
            throw null;
        }
        this.metadata = fileMetadata;
        if (str != null) {
            this.link = str;
        } else {
            jk.m6316("Required value for 'link' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GetTemporaryLinkResult getTemporaryLinkResult;
        FileMetadata fileMetadata;
        FileMetadata fileMetadata2;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((fileMetadata = this.metadata) == (fileMetadata2 = (getTemporaryLinkResult = (GetTemporaryLinkResult) obj).metadata) || fileMetadata.equals(fileMetadata2)) && ((str = this.link) == (str2 = getTemporaryLinkResult.link) || str.equals(str2));
        }
        return true;
    }

    public String getLink() {
        return this.link;
    }

    public FileMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.metadata, this.link});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
