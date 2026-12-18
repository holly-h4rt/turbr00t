package com.dropbox.core.v2.teamlog;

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
/* loaded from: classes2.dex */
public class PaperDocUnresolveCommentDetails {
    protected final String commentText;
    protected final String eventUuid;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperDocUnresolveCommentDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocUnresolveCommentDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperDocUnresolveCommentDetails paperDocUnresolveCommentDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("event_uuid".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("comment_text".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    paperDocUnresolveCommentDetails = new PaperDocUnresolveCommentDetails(str2, str3);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(paperDocUnresolveCommentDetails, paperDocUnresolveCommentDetails.toStringMultiline());
                    return paperDocUnresolveCommentDetails;
                }
                m5288 = "Required field \"event_uuid\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperDocUnresolveCommentDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocUnresolveCommentDetails paperDocUnresolveCommentDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("event_uuid");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperDocUnresolveCommentDetails.eventUuid, w51Var);
            if (paperDocUnresolveCommentDetails.commentText != null) {
                zw1.m10447("comment_text", w51Var).serialize((StoneSerializer) paperDocUnresolveCommentDetails.commentText, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocUnresolveCommentDetails(String str) {
        this(str, null);
    }

    public PaperDocUnresolveCommentDetails(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'eventUuid' is null");
            throw null;
        }
        this.eventUuid = str;
        this.commentText = str2;
    }

    public boolean equals(Object obj) {
        PaperDocUnresolveCommentDetails paperDocUnresolveCommentDetails;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.eventUuid) == (str2 = (paperDocUnresolveCommentDetails = (PaperDocUnresolveCommentDetails) obj).eventUuid) || str.equals(str2))) {
            String str3 = this.commentText;
            String str4 = paperDocUnresolveCommentDetails.commentText;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getCommentText() {
        return this.commentText;
    }

    public String getEventUuid() {
        return this.eventUuid;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.eventUuid, this.commentText});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
