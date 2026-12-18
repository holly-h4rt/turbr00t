package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FedHandshakeAction;
import com.dropbox.core.v2.teamlog.FederationStatusChangeAdditionalInfo;
import com.dropbox.core.v2.teamlog.TrustedTeamsRequestState;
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
public class ChangedEnterpriseConnectedTeamStatusDetails {
    protected final FedHandshakeAction action;
    protected final FederationStatusChangeAdditionalInfo additionalInfo;
    protected final TrustedTeamsRequestState newValue;
    protected final TrustedTeamsRequestState previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ChangedEnterpriseConnectedTeamStatusDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ChangedEnterpriseConnectedTeamStatusDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ChangedEnterpriseConnectedTeamStatusDetails changedEnterpriseConnectedTeamStatusDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FedHandshakeAction fedHandshakeAction = null;
                FederationStatusChangeAdditionalInfo federationStatusChangeAdditionalInfo = null;
                TrustedTeamsRequestState trustedTeamsRequestState = null;
                TrustedTeamsRequestState trustedTeamsRequestState2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("action".equals(mo4081)) {
                        fedHandshakeAction = FedHandshakeAction.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("additional_info".equals(mo4081)) {
                        federationStatusChangeAdditionalInfo = FederationStatusChangeAdditionalInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        trustedTeamsRequestState = TrustedTeamsRequestState.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        trustedTeamsRequestState2 = TrustedTeamsRequestState.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fedHandshakeAction == null) {
                    m5288 = "Required field \"action\" missing.";
                } else if (federationStatusChangeAdditionalInfo == null) {
                    m5288 = "Required field \"additional_info\" missing.";
                } else if (trustedTeamsRequestState == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (trustedTeamsRequestState2 != null) {
                        changedEnterpriseConnectedTeamStatusDetails = new ChangedEnterpriseConnectedTeamStatusDetails(fedHandshakeAction, federationStatusChangeAdditionalInfo, trustedTeamsRequestState, trustedTeamsRequestState2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(changedEnterpriseConnectedTeamStatusDetails, changedEnterpriseConnectedTeamStatusDetails.toStringMultiline());
                        return changedEnterpriseConnectedTeamStatusDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return changedEnterpriseConnectedTeamStatusDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ChangedEnterpriseConnectedTeamStatusDetails changedEnterpriseConnectedTeamStatusDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("action");
            FedHandshakeAction.Serializer.INSTANCE.serialize(changedEnterpriseConnectedTeamStatusDetails.action, w51Var);
            w51Var.mo5803("additional_info");
            FederationStatusChangeAdditionalInfo.Serializer.INSTANCE.serialize(changedEnterpriseConnectedTeamStatusDetails.additionalInfo, w51Var);
            w51Var.mo5803("previous_value");
            TrustedTeamsRequestState.Serializer serializer = TrustedTeamsRequestState.Serializer.INSTANCE;
            serializer.serialize(changedEnterpriseConnectedTeamStatusDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(changedEnterpriseConnectedTeamStatusDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ChangedEnterpriseConnectedTeamStatusDetails(FedHandshakeAction fedHandshakeAction, FederationStatusChangeAdditionalInfo federationStatusChangeAdditionalInfo, TrustedTeamsRequestState trustedTeamsRequestState, TrustedTeamsRequestState trustedTeamsRequestState2) {
        if (fedHandshakeAction == null) {
            jk.m6316("Required value for 'action' is null");
            throw null;
        }
        this.action = fedHandshakeAction;
        if (federationStatusChangeAdditionalInfo == null) {
            jk.m6316("Required value for 'additionalInfo' is null");
            throw null;
        }
        this.additionalInfo = federationStatusChangeAdditionalInfo;
        if (trustedTeamsRequestState == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = trustedTeamsRequestState;
        if (trustedTeamsRequestState2 != null) {
            this.newValue = trustedTeamsRequestState2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ChangedEnterpriseConnectedTeamStatusDetails changedEnterpriseConnectedTeamStatusDetails;
        FedHandshakeAction fedHandshakeAction;
        FedHandshakeAction fedHandshakeAction2;
        FederationStatusChangeAdditionalInfo federationStatusChangeAdditionalInfo;
        FederationStatusChangeAdditionalInfo federationStatusChangeAdditionalInfo2;
        TrustedTeamsRequestState trustedTeamsRequestState;
        TrustedTeamsRequestState trustedTeamsRequestState2;
        TrustedTeamsRequestState trustedTeamsRequestState3;
        TrustedTeamsRequestState trustedTeamsRequestState4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((fedHandshakeAction = this.action) == (fedHandshakeAction2 = (changedEnterpriseConnectedTeamStatusDetails = (ChangedEnterpriseConnectedTeamStatusDetails) obj).action) || fedHandshakeAction.equals(fedHandshakeAction2)) && (((federationStatusChangeAdditionalInfo = this.additionalInfo) == (federationStatusChangeAdditionalInfo2 = changedEnterpriseConnectedTeamStatusDetails.additionalInfo) || federationStatusChangeAdditionalInfo.equals(federationStatusChangeAdditionalInfo2)) && (((trustedTeamsRequestState = this.previousValue) == (trustedTeamsRequestState2 = changedEnterpriseConnectedTeamStatusDetails.previousValue) || trustedTeamsRequestState.equals(trustedTeamsRequestState2)) && ((trustedTeamsRequestState3 = this.newValue) == (trustedTeamsRequestState4 = changedEnterpriseConnectedTeamStatusDetails.newValue) || trustedTeamsRequestState3.equals(trustedTeamsRequestState4))));
        }
        return true;
    }

    public FedHandshakeAction getAction() {
        return this.action;
    }

    public FederationStatusChangeAdditionalInfo getAdditionalInfo() {
        return this.additionalInfo;
    }

    public TrustedTeamsRequestState getNewValue() {
        return this.newValue;
    }

    public TrustedTeamsRequestState getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.action, this.additionalInfo, this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
