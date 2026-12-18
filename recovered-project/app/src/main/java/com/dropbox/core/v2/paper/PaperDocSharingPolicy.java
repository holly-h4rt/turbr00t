package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.SharingPolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperDocSharingPolicy extends RefPaperDoc {
    protected final SharingPolicy sharingPolicy;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperDocSharingPolicy> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocSharingPolicy deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperDocSharingPolicy paperDocSharingPolicy = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                SharingPolicy sharingPolicy = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("doc_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("sharing_policy".equals(mo4081)) {
                        sharingPolicy = SharingPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"doc_id\" missing.";
                } else {
                    if (sharingPolicy != null) {
                        paperDocSharingPolicy = new PaperDocSharingPolicy(str2, sharingPolicy);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperDocSharingPolicy, paperDocSharingPolicy.toStringMultiline());
                        return paperDocSharingPolicy;
                    }
                    m5288 = "Required field \"sharing_policy\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperDocSharingPolicy;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocSharingPolicy paperDocSharingPolicy, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("doc_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperDocSharingPolicy.docId, w51Var);
            w51Var.mo5803("sharing_policy");
            SharingPolicy.Serializer.INSTANCE.serialize((SharingPolicy.Serializer) paperDocSharingPolicy.sharingPolicy, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocSharingPolicy(String str, SharingPolicy sharingPolicy) {
        super(str);
        if (sharingPolicy != null) {
            this.sharingPolicy = sharingPolicy;
        } else {
            jk.m6316("Required value for 'sharingPolicy' is null");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public boolean equals(Object obj) {
        PaperDocSharingPolicy paperDocSharingPolicy;
        String str;
        String str2;
        SharingPolicy sharingPolicy;
        SharingPolicy sharingPolicy2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.docId) == (str2 = (paperDocSharingPolicy = (PaperDocSharingPolicy) obj).docId) || str.equals(str2)) && ((sharingPolicy = this.sharingPolicy) == (sharingPolicy2 = paperDocSharingPolicy.sharingPolicy) || sharingPolicy.equals(sharingPolicy2));
        }
        return true;
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String getDocId() {
        return this.docId;
    }

    public SharingPolicy getSharingPolicy() {
        return this.sharingPolicy;
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.sharingPolicy});
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
