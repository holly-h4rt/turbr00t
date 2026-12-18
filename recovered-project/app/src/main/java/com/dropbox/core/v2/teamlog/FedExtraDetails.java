package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.OrganizationDetails;
import com.dropbox.core.v2.teamlog.TeamDetails;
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
public final class FedExtraDetails {
    public static final FedExtraDetails OTHER = new FedExtraDetails().withTag(Tag.OTHER);
    private Tag _tag;
    private OrganizationDetails organizationValue;
    private TeamDetails teamValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.FedExtraDetails$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$FedExtraDetails$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$FedExtraDetails$Tag = iArr;
            try {
                iArr[Tag.ORGANIZATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FedExtraDetails$Tag[Tag.TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FedExtraDetails$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<FedExtraDetails> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FedExtraDetails deserialize(f61 f61Var) {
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
            FedExtraDetails organization = "organization".equals(readTag) ? FedExtraDetails.organization(OrganizationDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : "team".equals(readTag) ? FedExtraDetails.team(TeamDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : FedExtraDetails.OTHER;
            if (z) {
                return organization;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return organization;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FedExtraDetails fedExtraDetails, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$FedExtraDetails$Tag[fedExtraDetails.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("organization", w51Var);
                OrganizationDetails.Serializer.INSTANCE.serialize(fedExtraDetails.organizationValue, w51Var, true);
            } else if (i2 != 2) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("team", w51Var);
                TeamDetails.Serializer.INSTANCE.serialize(fedExtraDetails.teamValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        ORGANIZATION,
        TEAM,
        OTHER
    }

    private FedExtraDetails() {
    }

    public static FedExtraDetails organization(OrganizationDetails organizationDetails) {
        if (organizationDetails != null) {
            return new FedExtraDetails().withTagAndOrganization(Tag.ORGANIZATION, organizationDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static FedExtraDetails team(TeamDetails teamDetails) {
        if (teamDetails != null) {
            return new FedExtraDetails().withTagAndTeam(Tag.TEAM, teamDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    private FedExtraDetails withTag(Tag tag) {
        FedExtraDetails fedExtraDetails = new FedExtraDetails();
        fedExtraDetails._tag = tag;
        return fedExtraDetails;
    }

    private FedExtraDetails withTagAndOrganization(Tag tag, OrganizationDetails organizationDetails) {
        FedExtraDetails fedExtraDetails = new FedExtraDetails();
        fedExtraDetails._tag = tag;
        fedExtraDetails.organizationValue = organizationDetails;
        return fedExtraDetails;
    }

    private FedExtraDetails withTagAndTeam(Tag tag, TeamDetails teamDetails) {
        FedExtraDetails fedExtraDetails = new FedExtraDetails();
        fedExtraDetails._tag = tag;
        fedExtraDetails.teamValue = teamDetails;
        return fedExtraDetails;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof FedExtraDetails)) {
            FedExtraDetails fedExtraDetails = (FedExtraDetails) obj;
            Tag tag = this._tag;
            if (tag == fedExtraDetails._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$FedExtraDetails$Tag[tag.ordinal()];
                if (i2 == 1) {
                    OrganizationDetails organizationDetails = this.organizationValue;
                    OrganizationDetails organizationDetails2 = fedExtraDetails.organizationValue;
                    if (organizationDetails == organizationDetails2 || organizationDetails.equals(organizationDetails2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    TeamDetails teamDetails = this.teamValue;
                    TeamDetails teamDetails2 = fedExtraDetails.teamValue;
                    if (teamDetails == teamDetails2 || teamDetails.equals(teamDetails2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public OrganizationDetails getOrganizationValue() {
        Tag tag = this._tag;
        if (tag == Tag.ORGANIZATION) {
            return this.organizationValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ORGANIZATION, but was Tag.");
        return null;
    }

    public TeamDetails getTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.TEAM) {
            return this.teamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TEAM, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.organizationValue, this.teamValue});
    }

    public boolean isOrganization() {
        return this._tag == Tag.ORGANIZATION;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isTeam() {
        return this._tag == Tag.TEAM;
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
