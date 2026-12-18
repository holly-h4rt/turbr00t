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
public class PaperDocChangeSharingPolicyDetails {
    protected final String eventUuid;
    protected final String publicSharingPolicy;
    protected final String teamSharingPolicy;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final String eventUuid;
        protected String publicSharingPolicy;
        protected String teamSharingPolicy;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'eventUuid' is null");
                throw null;
            }
            this.eventUuid = str;
            this.publicSharingPolicy = null;
            this.teamSharingPolicy = null;
        }

        public PaperDocChangeSharingPolicyDetails build() {
            return new PaperDocChangeSharingPolicyDetails(this.eventUuid, this.publicSharingPolicy, this.teamSharingPolicy);
        }

        public Builder withPublicSharingPolicy(String str) {
            this.publicSharingPolicy = str;
            return this;
        }

        public Builder withTeamSharingPolicy(String str) {
            this.teamSharingPolicy = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperDocChangeSharingPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocChangeSharingPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperDocChangeSharingPolicyDetails paperDocChangeSharingPolicyDetails = null;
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
                    } else if ("public_sharing_policy".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("team_sharing_policy".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    paperDocChangeSharingPolicyDetails = new PaperDocChangeSharingPolicyDetails(str2, str3, str4);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(paperDocChangeSharingPolicyDetails, paperDocChangeSharingPolicyDetails.toStringMultiline());
                    return paperDocChangeSharingPolicyDetails;
                }
                m5288 = "Required field \"event_uuid\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperDocChangeSharingPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocChangeSharingPolicyDetails paperDocChangeSharingPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("event_uuid");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperDocChangeSharingPolicyDetails.eventUuid, w51Var);
            if (paperDocChangeSharingPolicyDetails.publicSharingPolicy != null) {
                zw1.m10447("public_sharing_policy", w51Var).serialize((StoneSerializer) paperDocChangeSharingPolicyDetails.publicSharingPolicy, w51Var);
            }
            if (paperDocChangeSharingPolicyDetails.teamSharingPolicy != null) {
                zw1.m10447("team_sharing_policy", w51Var).serialize((StoneSerializer) paperDocChangeSharingPolicyDetails.teamSharingPolicy, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocChangeSharingPolicyDetails(String str) {
        this(str, null, null);
    }

    public PaperDocChangeSharingPolicyDetails(String str, String str2, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'eventUuid' is null");
            throw null;
        }
        this.eventUuid = str;
        this.publicSharingPolicy = str2;
        this.teamSharingPolicy = str3;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        PaperDocChangeSharingPolicyDetails paperDocChangeSharingPolicyDetails;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.eventUuid) == (str2 = (paperDocChangeSharingPolicyDetails = (PaperDocChangeSharingPolicyDetails) obj).eventUuid) || str.equals(str2)) && ((str3 = this.publicSharingPolicy) == (str4 = paperDocChangeSharingPolicyDetails.publicSharingPolicy) || (str3 != null && str3.equals(str4))))) {
            String str5 = this.teamSharingPolicy;
            String str6 = paperDocChangeSharingPolicyDetails.teamSharingPolicy;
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

    public String getPublicSharingPolicy() {
        return this.publicSharingPolicy;
    }

    public String getTeamSharingPolicy() {
        return this.teamSharingPolicy;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.eventUuid, this.publicSharingPolicy, this.teamSharingPolicy});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
