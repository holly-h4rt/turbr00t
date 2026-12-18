package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.PaperAccessType;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class PaperDocChangeMemberRoleDetails {
    protected final PaperAccessType accessType;
    protected final String eventUuid;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperDocChangeMemberRoleDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocChangeMemberRoleDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperDocChangeMemberRoleDetails paperDocChangeMemberRoleDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                PaperAccessType paperAccessType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("event_uuid".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("access_type".equals(mo4081)) {
                        paperAccessType = PaperAccessType.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"event_uuid\" missing.";
                } else {
                    if (paperAccessType != null) {
                        paperDocChangeMemberRoleDetails = new PaperDocChangeMemberRoleDetails(str2, paperAccessType);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperDocChangeMemberRoleDetails, paperDocChangeMemberRoleDetails.toStringMultiline());
                        return paperDocChangeMemberRoleDetails;
                    }
                    m5288 = "Required field \"access_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperDocChangeMemberRoleDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocChangeMemberRoleDetails paperDocChangeMemberRoleDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("event_uuid");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperDocChangeMemberRoleDetails.eventUuid, w51Var);
            w51Var.mo5803("access_type");
            PaperAccessType.Serializer.INSTANCE.serialize(paperDocChangeMemberRoleDetails.accessType, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocChangeMemberRoleDetails(String str, PaperAccessType paperAccessType) {
        if (str == null) {
            jk.m6316("Required value for 'eventUuid' is null");
            throw null;
        }
        this.eventUuid = str;
        if (paperAccessType != null) {
            this.accessType = paperAccessType;
        } else {
            jk.m6316("Required value for 'accessType' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PaperDocChangeMemberRoleDetails paperDocChangeMemberRoleDetails;
        String str;
        String str2;
        PaperAccessType paperAccessType;
        PaperAccessType paperAccessType2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.eventUuid) == (str2 = (paperDocChangeMemberRoleDetails = (PaperDocChangeMemberRoleDetails) obj).eventUuid) || str.equals(str2)) && ((paperAccessType = this.accessType) == (paperAccessType2 = paperDocChangeMemberRoleDetails.accessType) || paperAccessType.equals(paperAccessType2));
        }
        return true;
    }

    public PaperAccessType getAccessType() {
        return this.accessType;
    }

    public String getEventUuid() {
        return this.eventUuid;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.eventUuid, this.accessType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
