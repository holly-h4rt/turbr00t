package com.dropbox.core.v2.paper;

import acr.browser.lightning.view.BookmarksWriter;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperDocExportResult {
    protected final String mimeType;
    protected final String owner;
    protected final long revision;
    protected final String title;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperDocExportResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocExportResult deserialize(f61 f61Var, boolean z) {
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
                    if ("owner".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if (BookmarksWriter.TITLE.equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("revision".equals(mo4081)) {
                        l = StoneSerializers.int64().deserialize(f61Var);
                    } else if ("mime_type".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"owner\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"title\" missing.";
                } else if (l == null) {
                    m5288 = "Required field \"revision\" missing.";
                } else {
                    if (str4 != null) {
                        PaperDocExportResult paperDocExportResult = new PaperDocExportResult(str2, str3, l.longValue(), str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperDocExportResult, paperDocExportResult.toStringMultiline());
                        return paperDocExportResult;
                    }
                    m5288 = "Required field \"mime_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocExportResult paperDocExportResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("owner");
            zw1.m10459(StoneSerializers.string(), paperDocExportResult.owner, w51Var, BookmarksWriter.TITLE).serialize((StoneSerializer) paperDocExportResult.title, w51Var);
            w51Var.mo5803("revision");
            StoneSerializers.int64().serialize((StoneSerializer<Long>) Long.valueOf(paperDocExportResult.revision), w51Var);
            w51Var.mo5803("mime_type");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperDocExportResult.mimeType, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocExportResult(String str, String str2, long j, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'owner' is null");
            throw null;
        }
        this.owner = str;
        if (str2 == null) {
            jk.m6316("Required value for 'title' is null");
            throw null;
        }
        this.title = str2;
        this.revision = j;
        if (str3 != null) {
            this.mimeType = str3;
        } else {
            jk.m6316("Required value for 'mimeType' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PaperDocExportResult paperDocExportResult;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.owner) == (str2 = (paperDocExportResult = (PaperDocExportResult) obj).owner) || str.equals(str2)) && (((str3 = this.title) == (str4 = paperDocExportResult.title) || str3.equals(str4)) && this.revision == paperDocExportResult.revision && ((str5 = this.mimeType) == (str6 = paperDocExportResult.mimeType) || str5.equals(str6)));
        }
        return true;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getOwner() {
        return this.owner;
    }

    public long getRevision() {
        return this.revision;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.owner, this.title, Long.valueOf(this.revision), this.mimeType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
