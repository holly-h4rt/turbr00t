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
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperDocCreateUpdateResult {
    protected final String docId;
    protected final long revision;
    protected final String title;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperDocCreateUpdateResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocCreateUpdateResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperDocCreateUpdateResult paperDocCreateUpdateResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                Long l = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("doc_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("revision".equals(mo4081)) {
                        l = StoneSerializers.int64().deserialize(f61Var);
                    } else if (BookmarksWriter.TITLE.equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"doc_id\" missing.";
                } else if (l == null) {
                    m5288 = "Required field \"revision\" missing.";
                } else {
                    if (str3 != null) {
                        paperDocCreateUpdateResult = new PaperDocCreateUpdateResult(str2, l.longValue(), str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperDocCreateUpdateResult, paperDocCreateUpdateResult.toStringMultiline());
                        return paperDocCreateUpdateResult;
                    }
                    m5288 = "Required field \"title\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperDocCreateUpdateResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocCreateUpdateResult paperDocCreateUpdateResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("doc_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperDocCreateUpdateResult.docId, w51Var);
            w51Var.mo5803("revision");
            StoneSerializers.int64().serialize((StoneSerializer<Long>) Long.valueOf(paperDocCreateUpdateResult.revision), w51Var);
            w51Var.mo5803(BookmarksWriter.TITLE);
            StoneSerializers.string().serialize((StoneSerializer<String>) paperDocCreateUpdateResult.title, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocCreateUpdateResult(String str, long j, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'docId' is null");
            throw null;
        }
        this.docId = str;
        this.revision = j;
        if (str2 != null) {
            this.title = str2;
        } else {
            jk.m6316("Required value for 'title' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PaperDocCreateUpdateResult paperDocCreateUpdateResult;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.docId) == (str2 = (paperDocCreateUpdateResult = (PaperDocCreateUpdateResult) obj).docId) || str.equals(str2)) && this.revision == paperDocCreateUpdateResult.revision && ((str3 = this.title) == (str4 = paperDocCreateUpdateResult.title) || str3.equals(str4));
        }
        return true;
    }

    public String getDocId() {
        return this.docId;
    }

    public long getRevision() {
        return this.revision;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.docId, Long.valueOf(this.revision), this.title});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
