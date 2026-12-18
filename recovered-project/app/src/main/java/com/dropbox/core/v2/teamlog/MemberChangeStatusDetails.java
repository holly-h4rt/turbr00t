package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ActionDetails;
import com.dropbox.core.v2.teamlog.MemberStatus;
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
public class MemberChangeStatusDetails {
    protected final ActionDetails action;
    protected final String newTeam;
    protected final MemberStatus newValue;
    protected final String previousTeam;
    protected final MemberStatus previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected ActionDetails action;
        protected String newTeam;
        protected final MemberStatus newValue;
        protected String previousTeam;
        protected MemberStatus previousValue;

        public Builder(MemberStatus memberStatus) {
            if (memberStatus == null) {
                jk.m6316("Required value for 'newValue' is null");
                throw null;
            }
            this.newValue = memberStatus;
            this.previousValue = null;
            this.action = null;
            this.newTeam = null;
            this.previousTeam = null;
        }

        public MemberChangeStatusDetails build() {
            return new MemberChangeStatusDetails(this.newValue, this.previousValue, this.action, this.newTeam, this.previousTeam);
        }

        public Builder withAction(ActionDetails actionDetails) {
            this.action = actionDetails;
            return this;
        }

        public Builder withNewTeam(String str) {
            this.newTeam = str;
            return this;
        }

        public Builder withPreviousTeam(String str) {
            this.previousTeam = str;
            return this;
        }

        public Builder withPreviousValue(MemberStatus memberStatus) {
            this.previousValue = memberStatus;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberChangeStatusDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberChangeStatusDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                MemberStatus memberStatus = null;
                MemberStatus memberStatus2 = null;
                ActionDetails actionDetails = null;
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        memberStatus = MemberStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        memberStatus2 = (MemberStatus) StoneSerializers.nullable(MemberStatus.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("action".equals(mo4081)) {
                        actionDetails = (ActionDetails) StoneSerializers.nullable(ActionDetails.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("new_team".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("previous_team".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (memberStatus != null) {
                    MemberChangeStatusDetails memberChangeStatusDetails = new MemberChangeStatusDetails(memberStatus, memberStatus2, actionDetails, str2, str3);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberChangeStatusDetails, memberChangeStatusDetails.toStringMultiline());
                    return memberChangeStatusDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberChangeStatusDetails memberChangeStatusDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            MemberStatus.Serializer serializer = MemberStatus.Serializer.INSTANCE;
            serializer.serialize(memberChangeStatusDetails.newValue, w51Var);
            if (memberChangeStatusDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) memberChangeStatusDetails.previousValue, w51Var);
            }
            if (memberChangeStatusDetails.action != null) {
                w51Var.mo5803("action");
                StoneSerializers.nullable(ActionDetails.Serializer.INSTANCE).serialize((StoneSerializer) memberChangeStatusDetails.action, w51Var);
            }
            if (memberChangeStatusDetails.newTeam != null) {
                zw1.m10447("new_team", w51Var).serialize((StoneSerializer) memberChangeStatusDetails.newTeam, w51Var);
            }
            if (memberChangeStatusDetails.previousTeam != null) {
                zw1.m10447("previous_team", w51Var).serialize((StoneSerializer) memberChangeStatusDetails.previousTeam, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberChangeStatusDetails(MemberStatus memberStatus) {
        this(memberStatus, null, null, null, null);
    }

    public MemberChangeStatusDetails(MemberStatus memberStatus, MemberStatus memberStatus2, ActionDetails actionDetails, String str, String str2) {
        this.previousValue = memberStatus2;
        if (memberStatus == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = memberStatus;
        this.action = actionDetails;
        this.newTeam = str;
        this.previousTeam = str2;
    }

    public static Builder newBuilder(MemberStatus memberStatus) {
        return new Builder(memberStatus);
    }

    public boolean equals(Object obj) {
        MemberChangeStatusDetails memberChangeStatusDetails;
        MemberStatus memberStatus;
        MemberStatus memberStatus2;
        MemberStatus memberStatus3;
        MemberStatus memberStatus4;
        ActionDetails actionDetails;
        ActionDetails actionDetails2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((memberStatus = this.newValue) == (memberStatus2 = (memberChangeStatusDetails = (MemberChangeStatusDetails) obj).newValue) || memberStatus.equals(memberStatus2)) && (((memberStatus3 = this.previousValue) == (memberStatus4 = memberChangeStatusDetails.previousValue) || (memberStatus3 != null && memberStatus3.equals(memberStatus4))) && (((actionDetails = this.action) == (actionDetails2 = memberChangeStatusDetails.action) || (actionDetails != null && actionDetails.equals(actionDetails2))) && ((str = this.newTeam) == (str2 = memberChangeStatusDetails.newTeam) || (str != null && str.equals(str2))))))) {
            String str3 = this.previousTeam;
            String str4 = memberChangeStatusDetails.previousTeam;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public ActionDetails getAction() {
        return this.action;
    }

    public String getNewTeam() {
        return this.newTeam;
    }

    public MemberStatus getNewValue() {
        return this.newValue;
    }

    public String getPreviousTeam() {
        return this.previousTeam;
    }

    public MemberStatus getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue, this.newValue, this.action, this.newTeam, this.previousTeam});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
