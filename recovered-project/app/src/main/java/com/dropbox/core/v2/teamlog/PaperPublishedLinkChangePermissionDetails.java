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
public class PaperPublishedLinkChangePermissionDetails {
    protected final String eventUuid;
    protected final String newPermissionLevel;
    protected final String previousPermissionLevel;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperPublishedLinkChangePermissionDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperPublishedLinkChangePermissionDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperPublishedLinkChangePermissionDetails paperPublishedLinkChangePermissionDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("event_uuid".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("new_permission_level".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("previous_permission_level".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"event_uuid\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"new_permission_level\" missing.";
                } else {
                    if (str4 != null) {
                        paperPublishedLinkChangePermissionDetails = new PaperPublishedLinkChangePermissionDetails(str2, str3, str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperPublishedLinkChangePermissionDetails, paperPublishedLinkChangePermissionDetails.toStringMultiline());
                        return paperPublishedLinkChangePermissionDetails;
                    }
                    m5288 = "Required field \"previous_permission_level\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperPublishedLinkChangePermissionDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperPublishedLinkChangePermissionDetails paperPublishedLinkChangePermissionDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("event_uuid");
            zw1.m10459(zw1.m10459(StoneSerializers.string(), paperPublishedLinkChangePermissionDetails.eventUuid, w51Var, "new_permission_level"), paperPublishedLinkChangePermissionDetails.newPermissionLevel, w51Var, "previous_permission_level").serialize((StoneSerializer) paperPublishedLinkChangePermissionDetails.previousPermissionLevel, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperPublishedLinkChangePermissionDetails(String str, String str2, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'eventUuid' is null");
            throw null;
        }
        this.eventUuid = str;
        if (str2 == null) {
            jk.m6316("Required value for 'newPermissionLevel' is null");
            throw null;
        }
        this.newPermissionLevel = str2;
        if (str3 != null) {
            this.previousPermissionLevel = str3;
        } else {
            jk.m6316("Required value for 'previousPermissionLevel' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PaperPublishedLinkChangePermissionDetails paperPublishedLinkChangePermissionDetails;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.eventUuid) == (str2 = (paperPublishedLinkChangePermissionDetails = (PaperPublishedLinkChangePermissionDetails) obj).eventUuid) || str.equals(str2)) && (((str3 = this.newPermissionLevel) == (str4 = paperPublishedLinkChangePermissionDetails.newPermissionLevel) || str3.equals(str4)) && ((str5 = this.previousPermissionLevel) == (str6 = paperPublishedLinkChangePermissionDetails.previousPermissionLevel) || str5.equals(str6)));
        }
        return true;
    }

    public String getEventUuid() {
        return this.eventUuid;
    }

    public String getNewPermissionLevel() {
        return this.newPermissionLevel;
    }

    public String getPreviousPermissionLevel() {
        return this.previousPermissionLevel;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.eventUuid, this.newPermissionLevel, this.previousPermissionLevel});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
