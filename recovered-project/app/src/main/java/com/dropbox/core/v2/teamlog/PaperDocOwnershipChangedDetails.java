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
public class PaperDocOwnershipChangedDetails {
    protected final String eventUuid;
    protected final String newOwnerUserId;
    protected final String oldOwnerUserId;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperDocOwnershipChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocOwnershipChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperDocOwnershipChangedDetails paperDocOwnershipChangedDetails = null;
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
                    } else if ("new_owner_user_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("old_owner_user_id".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"event_uuid\" missing.";
                } else {
                    if (str3 != null) {
                        paperDocOwnershipChangedDetails = new PaperDocOwnershipChangedDetails(str2, str3, str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperDocOwnershipChangedDetails, paperDocOwnershipChangedDetails.toStringMultiline());
                        return paperDocOwnershipChangedDetails;
                    }
                    m5288 = "Required field \"new_owner_user_id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperDocOwnershipChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocOwnershipChangedDetails paperDocOwnershipChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("event_uuid");
            zw1.m10459(StoneSerializers.string(), paperDocOwnershipChangedDetails.eventUuid, w51Var, "new_owner_user_id").serialize((StoneSerializer) paperDocOwnershipChangedDetails.newOwnerUserId, w51Var);
            if (paperDocOwnershipChangedDetails.oldOwnerUserId != null) {
                zw1.m10447("old_owner_user_id", w51Var).serialize((StoneSerializer) paperDocOwnershipChangedDetails.oldOwnerUserId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocOwnershipChangedDetails(String str, String str2) {
        this(str, str2, null);
    }

    public PaperDocOwnershipChangedDetails(String str, String str2, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'eventUuid' is null");
            throw null;
        }
        this.eventUuid = str;
        if (str3 != null) {
            if (str3.length() < 40) {
                jk.m6316("String 'oldOwnerUserId' is shorter than 40");
                throw null;
            }
            if (str3.length() > 40) {
                jk.m6316("String 'oldOwnerUserId' is longer than 40");
                throw null;
            }
        }
        this.oldOwnerUserId = str3;
        if (str2 == null) {
            jk.m6316("Required value for 'newOwnerUserId' is null");
            throw null;
        }
        if (str2.length() < 40) {
            jk.m6316("String 'newOwnerUserId' is shorter than 40");
            throw null;
        }
        if (str2.length() <= 40) {
            this.newOwnerUserId = str2;
        } else {
            jk.m6316("String 'newOwnerUserId' is longer than 40");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PaperDocOwnershipChangedDetails paperDocOwnershipChangedDetails;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.eventUuid) == (str2 = (paperDocOwnershipChangedDetails = (PaperDocOwnershipChangedDetails) obj).eventUuid) || str.equals(str2)) && ((str3 = this.newOwnerUserId) == (str4 = paperDocOwnershipChangedDetails.newOwnerUserId) || str3.equals(str4)))) {
            String str5 = this.oldOwnerUserId;
            String str6 = paperDocOwnershipChangedDetails.oldOwnerUserId;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public String getEventUuid() {
        return this.eventUuid;
    }

    public String getNewOwnerUserId() {
        return this.newOwnerUserId;
    }

    public String getOldOwnerUserId() {
        return this.oldOwnerUserId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.eventUuid, this.oldOwnerUserId, this.newOwnerUserId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
