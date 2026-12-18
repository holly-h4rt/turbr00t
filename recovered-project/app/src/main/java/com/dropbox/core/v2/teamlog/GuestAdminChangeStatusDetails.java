package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TrustedTeamsRequestAction;
import com.dropbox.core.v2.teamlog.TrustedTeamsRequestState;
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
public class GuestAdminChangeStatusDetails {
    protected final TrustedTeamsRequestAction actionDetails;
    protected final String guestTeamName;
    protected final String hostTeamName;
    protected final boolean isGuest;
    protected final TrustedTeamsRequestState newValue;
    protected final TrustedTeamsRequestState previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final TrustedTeamsRequestAction actionDetails;
        protected String guestTeamName;
        protected String hostTeamName;
        protected final boolean isGuest;
        protected final TrustedTeamsRequestState newValue;
        protected final TrustedTeamsRequestState previousValue;

        public Builder(boolean z, TrustedTeamsRequestState trustedTeamsRequestState, TrustedTeamsRequestState trustedTeamsRequestState2, TrustedTeamsRequestAction trustedTeamsRequestAction) {
            this.isGuest = z;
            if (trustedTeamsRequestState == null) {
                jk.m6316("Required value for 'previousValue' is null");
                throw null;
            }
            this.previousValue = trustedTeamsRequestState;
            if (trustedTeamsRequestState2 == null) {
                jk.m6316("Required value for 'newValue' is null");
                throw null;
            }
            this.newValue = trustedTeamsRequestState2;
            if (trustedTeamsRequestAction == null) {
                jk.m6316("Required value for 'actionDetails' is null");
                throw null;
            }
            this.actionDetails = trustedTeamsRequestAction;
            this.guestTeamName = null;
            this.hostTeamName = null;
        }

        public GuestAdminChangeStatusDetails build() {
            return new GuestAdminChangeStatusDetails(this.isGuest, this.previousValue, this.newValue, this.actionDetails, this.guestTeamName, this.hostTeamName);
        }

        public Builder withGuestTeamName(String str) {
            this.guestTeamName = str;
            return this;
        }

        public Builder withHostTeamName(String str) {
            this.hostTeamName = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GuestAdminChangeStatusDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GuestAdminChangeStatusDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                TrustedTeamsRequestState trustedTeamsRequestState = null;
                TrustedTeamsRequestState trustedTeamsRequestState2 = null;
                TrustedTeamsRequestAction trustedTeamsRequestAction = null;
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("is_guest".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        trustedTeamsRequestState = TrustedTeamsRequestState.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        trustedTeamsRequestState2 = TrustedTeamsRequestState.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("action_details".equals(mo4081)) {
                        trustedTeamsRequestAction = TrustedTeamsRequestAction.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("guest_team_name".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("host_team_name".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (bool == null) {
                    m5288 = "Required field \"is_guest\" missing.";
                } else if (trustedTeamsRequestState == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else if (trustedTeamsRequestState2 == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (trustedTeamsRequestAction != null) {
                        GuestAdminChangeStatusDetails guestAdminChangeStatusDetails = new GuestAdminChangeStatusDetails(bool.booleanValue(), trustedTeamsRequestState, trustedTeamsRequestState2, trustedTeamsRequestAction, str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(guestAdminChangeStatusDetails, guestAdminChangeStatusDetails.toStringMultiline());
                        return guestAdminChangeStatusDetails;
                    }
                    m5288 = "Required field \"action_details\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GuestAdminChangeStatusDetails guestAdminChangeStatusDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("is_guest");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(guestAdminChangeStatusDetails.isGuest), w51Var);
            w51Var.mo5803("previous_value");
            TrustedTeamsRequestState.Serializer serializer = TrustedTeamsRequestState.Serializer.INSTANCE;
            serializer.serialize(guestAdminChangeStatusDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(guestAdminChangeStatusDetails.newValue, w51Var);
            w51Var.mo5803("action_details");
            TrustedTeamsRequestAction.Serializer.INSTANCE.serialize(guestAdminChangeStatusDetails.actionDetails, w51Var);
            if (guestAdminChangeStatusDetails.guestTeamName != null) {
                zw1.m10447("guest_team_name", w51Var).serialize((StoneSerializer) guestAdminChangeStatusDetails.guestTeamName, w51Var);
            }
            if (guestAdminChangeStatusDetails.hostTeamName != null) {
                zw1.m10447("host_team_name", w51Var).serialize((StoneSerializer) guestAdminChangeStatusDetails.hostTeamName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GuestAdminChangeStatusDetails(boolean z, TrustedTeamsRequestState trustedTeamsRequestState, TrustedTeamsRequestState trustedTeamsRequestState2, TrustedTeamsRequestAction trustedTeamsRequestAction) {
        this(z, trustedTeamsRequestState, trustedTeamsRequestState2, trustedTeamsRequestAction, null, null);
    }

    public GuestAdminChangeStatusDetails(boolean z, TrustedTeamsRequestState trustedTeamsRequestState, TrustedTeamsRequestState trustedTeamsRequestState2, TrustedTeamsRequestAction trustedTeamsRequestAction, String str, String str2) {
        this.isGuest = z;
        this.guestTeamName = str;
        this.hostTeamName = str2;
        if (trustedTeamsRequestState == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = trustedTeamsRequestState;
        if (trustedTeamsRequestState2 == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = trustedTeamsRequestState2;
        if (trustedTeamsRequestAction != null) {
            this.actionDetails = trustedTeamsRequestAction;
        } else {
            jk.m6316("Required value for 'actionDetails' is null");
            throw null;
        }
    }

    public static Builder newBuilder(boolean z, TrustedTeamsRequestState trustedTeamsRequestState, TrustedTeamsRequestState trustedTeamsRequestState2, TrustedTeamsRequestAction trustedTeamsRequestAction) {
        return new Builder(z, trustedTeamsRequestState, trustedTeamsRequestState2, trustedTeamsRequestAction);
    }

    public boolean equals(Object obj) {
        TrustedTeamsRequestState trustedTeamsRequestState;
        TrustedTeamsRequestState trustedTeamsRequestState2;
        TrustedTeamsRequestState trustedTeamsRequestState3;
        TrustedTeamsRequestState trustedTeamsRequestState4;
        TrustedTeamsRequestAction trustedTeamsRequestAction;
        TrustedTeamsRequestAction trustedTeamsRequestAction2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            GuestAdminChangeStatusDetails guestAdminChangeStatusDetails = (GuestAdminChangeStatusDetails) obj;
            if (this.isGuest == guestAdminChangeStatusDetails.isGuest && (((trustedTeamsRequestState = this.previousValue) == (trustedTeamsRequestState2 = guestAdminChangeStatusDetails.previousValue) || trustedTeamsRequestState.equals(trustedTeamsRequestState2)) && (((trustedTeamsRequestState3 = this.newValue) == (trustedTeamsRequestState4 = guestAdminChangeStatusDetails.newValue) || trustedTeamsRequestState3.equals(trustedTeamsRequestState4)) && (((trustedTeamsRequestAction = this.actionDetails) == (trustedTeamsRequestAction2 = guestAdminChangeStatusDetails.actionDetails) || trustedTeamsRequestAction.equals(trustedTeamsRequestAction2)) && ((str = this.guestTeamName) == (str2 = guestAdminChangeStatusDetails.guestTeamName) || (str != null && str.equals(str2))))))) {
                String str3 = this.hostTeamName;
                String str4 = guestAdminChangeStatusDetails.hostTeamName;
                if (str3 == str4) {
                    return true;
                }
                if (str3 != null && str3.equals(str4)) {
                    return true;
                }
            }
        }
        return false;
    }

    public TrustedTeamsRequestAction getActionDetails() {
        return this.actionDetails;
    }

    public String getGuestTeamName() {
        return this.guestTeamName;
    }

    public String getHostTeamName() {
        return this.hostTeamName;
    }

    public boolean getIsGuest() {
        return this.isGuest;
    }

    public TrustedTeamsRequestState getNewValue() {
        return this.newValue;
    }

    public TrustedTeamsRequestState getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.isGuest), this.guestTeamName, this.hostTeamName, this.previousValue, this.newValue, this.actionDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
