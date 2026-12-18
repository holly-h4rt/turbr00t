package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.ConnectedTeamName;
import com.dropbox.core.v2.teamlog.NonTrustedTeamDetails;
import com.dropbox.core.v2.teamlog.OrganizationName;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class FederationStatusChangeAdditionalInfo {
    public static final FederationStatusChangeAdditionalInfo OTHER = new FederationStatusChangeAdditionalInfo().withTag(Tag.OTHER);
    private Tag _tag;
    private ConnectedTeamName connectedTeamNameValue;
    private NonTrustedTeamDetails nonTrustedTeamDetailsValue;
    private OrganizationName organizationNameValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.FederationStatusChangeAdditionalInfo$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$FederationStatusChangeAdditionalInfo$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$FederationStatusChangeAdditionalInfo$Tag = iArr;
            try {
                iArr[Tag.CONNECTED_TEAM_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FederationStatusChangeAdditionalInfo$Tag[Tag.NON_TRUSTED_TEAM_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FederationStatusChangeAdditionalInfo$Tag[Tag.ORGANIZATION_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FederationStatusChangeAdditionalInfo$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<FederationStatusChangeAdditionalInfo> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FederationStatusChangeAdditionalInfo deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                hb1.m5791("Required field missing: .tag", f61Var);
                return null;
            }
            FederationStatusChangeAdditionalInfo connectedTeamName = "connected_team_name".equals(readTag) ? FederationStatusChangeAdditionalInfo.connectedTeamName(ConnectedTeamName.Serializer.INSTANCE.deserialize(f61Var, true)) : "non_trusted_team_details".equals(readTag) ? FederationStatusChangeAdditionalInfo.nonTrustedTeamDetails(NonTrustedTeamDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : "organization_name".equals(readTag) ? FederationStatusChangeAdditionalInfo.organizationName(OrganizationName.Serializer.INSTANCE.deserialize(f61Var, true)) : FederationStatusChangeAdditionalInfo.OTHER;
            if (z) {
                return connectedTeamName;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return connectedTeamName;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FederationStatusChangeAdditionalInfo federationStatusChangeAdditionalInfo, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$FederationStatusChangeAdditionalInfo$Tag[federationStatusChangeAdditionalInfo.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("connected_team_name", w51Var);
                ConnectedTeamName.Serializer.INSTANCE.serialize(federationStatusChangeAdditionalInfo.connectedTeamNameValue, w51Var, true);
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("non_trusted_team_details", w51Var);
                NonTrustedTeamDetails.Serializer.INSTANCE.serialize(federationStatusChangeAdditionalInfo.nonTrustedTeamDetailsValue, w51Var, true);
            } else if (i2 != 3) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("organization_name", w51Var);
                OrganizationName.Serializer.INSTANCE.serialize(federationStatusChangeAdditionalInfo.organizationNameValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        CONNECTED_TEAM_NAME,
        NON_TRUSTED_TEAM_DETAILS,
        ORGANIZATION_NAME,
        OTHER
    }

    private FederationStatusChangeAdditionalInfo() {
    }

    public static FederationStatusChangeAdditionalInfo connectedTeamName(ConnectedTeamName connectedTeamName) {
        if (connectedTeamName != null) {
            return new FederationStatusChangeAdditionalInfo().withTagAndConnectedTeamName(Tag.CONNECTED_TEAM_NAME, connectedTeamName);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static FederationStatusChangeAdditionalInfo nonTrustedTeamDetails(NonTrustedTeamDetails nonTrustedTeamDetails) {
        if (nonTrustedTeamDetails != null) {
            return new FederationStatusChangeAdditionalInfo().withTagAndNonTrustedTeamDetails(Tag.NON_TRUSTED_TEAM_DETAILS, nonTrustedTeamDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static FederationStatusChangeAdditionalInfo organizationName(OrganizationName organizationName) {
        if (organizationName != null) {
            return new FederationStatusChangeAdditionalInfo().withTagAndOrganizationName(Tag.ORGANIZATION_NAME, organizationName);
        }
        jk.m6316("Value is null");
        return null;
    }

    private FederationStatusChangeAdditionalInfo withTag(Tag tag) {
        FederationStatusChangeAdditionalInfo federationStatusChangeAdditionalInfo = new FederationStatusChangeAdditionalInfo();
        federationStatusChangeAdditionalInfo._tag = tag;
        return federationStatusChangeAdditionalInfo;
    }

    private FederationStatusChangeAdditionalInfo withTagAndConnectedTeamName(Tag tag, ConnectedTeamName connectedTeamName) {
        FederationStatusChangeAdditionalInfo federationStatusChangeAdditionalInfo = new FederationStatusChangeAdditionalInfo();
        federationStatusChangeAdditionalInfo._tag = tag;
        federationStatusChangeAdditionalInfo.connectedTeamNameValue = connectedTeamName;
        return federationStatusChangeAdditionalInfo;
    }

    private FederationStatusChangeAdditionalInfo withTagAndNonTrustedTeamDetails(Tag tag, NonTrustedTeamDetails nonTrustedTeamDetails) {
        FederationStatusChangeAdditionalInfo federationStatusChangeAdditionalInfo = new FederationStatusChangeAdditionalInfo();
        federationStatusChangeAdditionalInfo._tag = tag;
        federationStatusChangeAdditionalInfo.nonTrustedTeamDetailsValue = nonTrustedTeamDetails;
        return federationStatusChangeAdditionalInfo;
    }

    private FederationStatusChangeAdditionalInfo withTagAndOrganizationName(Tag tag, OrganizationName organizationName) {
        FederationStatusChangeAdditionalInfo federationStatusChangeAdditionalInfo = new FederationStatusChangeAdditionalInfo();
        federationStatusChangeAdditionalInfo._tag = tag;
        federationStatusChangeAdditionalInfo.organizationNameValue = organizationName;
        return federationStatusChangeAdditionalInfo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof FederationStatusChangeAdditionalInfo)) {
            FederationStatusChangeAdditionalInfo federationStatusChangeAdditionalInfo = (FederationStatusChangeAdditionalInfo) obj;
            Tag tag = this._tag;
            if (tag == federationStatusChangeAdditionalInfo._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$FederationStatusChangeAdditionalInfo$Tag[tag.ordinal()];
                if (i2 == 1) {
                    ConnectedTeamName connectedTeamName = this.connectedTeamNameValue;
                    ConnectedTeamName connectedTeamName2 = federationStatusChangeAdditionalInfo.connectedTeamNameValue;
                    if (connectedTeamName == connectedTeamName2 || connectedTeamName.equals(connectedTeamName2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    NonTrustedTeamDetails nonTrustedTeamDetails = this.nonTrustedTeamDetailsValue;
                    NonTrustedTeamDetails nonTrustedTeamDetails2 = federationStatusChangeAdditionalInfo.nonTrustedTeamDetailsValue;
                    if (nonTrustedTeamDetails == nonTrustedTeamDetails2 || nonTrustedTeamDetails.equals(nonTrustedTeamDetails2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    OrganizationName organizationName = this.organizationNameValue;
                    OrganizationName organizationName2 = federationStatusChangeAdditionalInfo.organizationNameValue;
                    if (organizationName == organizationName2 || organizationName.equals(organizationName2)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public ConnectedTeamName getConnectedTeamNameValue() {
        Tag tag = this._tag;
        if (tag == Tag.CONNECTED_TEAM_NAME) {
            return this.connectedTeamNameValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.CONNECTED_TEAM_NAME, but was Tag.");
        return null;
    }

    public NonTrustedTeamDetails getNonTrustedTeamDetailsValue() {
        Tag tag = this._tag;
        if (tag == Tag.NON_TRUSTED_TEAM_DETAILS) {
            return this.nonTrustedTeamDetailsValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.NON_TRUSTED_TEAM_DETAILS, but was Tag.");
        return null;
    }

    public OrganizationName getOrganizationNameValue() {
        Tag tag = this._tag;
        if (tag == Tag.ORGANIZATION_NAME) {
            return this.organizationNameValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ORGANIZATION_NAME, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.connectedTeamNameValue, this.nonTrustedTeamDetailsValue, this.organizationNameValue});
    }

    public boolean isConnectedTeamName() {
        return this._tag == Tag.CONNECTED_TEAM_NAME;
    }

    public boolean isNonTrustedTeamDetails() {
        return this._tag == Tag.NON_TRUSTED_TEAM_DETAILS;
    }

    public boolean isOrganizationName() {
        return this._tag == Tag.ORGANIZATION_NAME;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
