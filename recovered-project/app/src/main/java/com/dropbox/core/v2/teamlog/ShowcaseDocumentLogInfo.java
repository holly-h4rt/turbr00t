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
public class ShowcaseDocumentLogInfo {
    protected final String showcaseId;
    protected final String showcaseTitle;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ShowcaseDocumentLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ShowcaseDocumentLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ShowcaseDocumentLogInfo showcaseDocumentLogInfo = null;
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
                    if ("showcase_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("showcase_title".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"showcase_id\" missing.";
                } else {
                    if (str3 != null) {
                        showcaseDocumentLogInfo = new ShowcaseDocumentLogInfo(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(showcaseDocumentLogInfo, showcaseDocumentLogInfo.toStringMultiline());
                        return showcaseDocumentLogInfo;
                    }
                    m5288 = "Required field \"showcase_title\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return showcaseDocumentLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ShowcaseDocumentLogInfo showcaseDocumentLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("showcase_id");
            zw1.m10459(StoneSerializers.string(), showcaseDocumentLogInfo.showcaseId, w51Var, "showcase_title").serialize((StoneSerializer) showcaseDocumentLogInfo.showcaseTitle, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ShowcaseDocumentLogInfo(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'showcaseId' is null");
            throw null;
        }
        this.showcaseId = str;
        if (str2 != null) {
            this.showcaseTitle = str2;
        } else {
            jk.m6316("Required value for 'showcaseTitle' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ShowcaseDocumentLogInfo showcaseDocumentLogInfo;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.showcaseId) == (str2 = (showcaseDocumentLogInfo = (ShowcaseDocumentLogInfo) obj).showcaseId) || str.equals(str2)) && ((str3 = this.showcaseTitle) == (str4 = showcaseDocumentLogInfo.showcaseTitle) || str3.equals(str4));
        }
        return true;
    }

    public String getShowcaseId() {
        return this.showcaseId;
    }

    public String getShowcaseTitle() {
        return this.showcaseTitle;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.showcaseId, this.showcaseTitle});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
