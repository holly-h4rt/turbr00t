package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.PrimaryTeamRequestAcceptedDetails;
import com.dropbox.core.v2.teamlog.SecondaryTeamRequestAcceptedDetails;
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
public final class TeamMergeRequestAcceptedExtraDetails {
    public static final TeamMergeRequestAcceptedExtraDetails OTHER = new TeamMergeRequestAcceptedExtraDetails().withTag(Tag.OTHER);
    private Tag _tag;
    private PrimaryTeamRequestAcceptedDetails primaryTeamValue;
    private SecondaryTeamRequestAcceptedDetails secondaryTeamValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.TeamMergeRequestAcceptedExtraDetails$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestAcceptedExtraDetails$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestAcceptedExtraDetails$Tag = iArr;
            try {
                iArr[Tag.PRIMARY_TEAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestAcceptedExtraDetails$Tag[Tag.SECONDARY_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestAcceptedExtraDetails$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<TeamMergeRequestAcceptedExtraDetails> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamMergeRequestAcceptedExtraDetails deserialize(f61 f61Var) {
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
            TeamMergeRequestAcceptedExtraDetails primaryTeam = "primary_team".equals(readTag) ? TeamMergeRequestAcceptedExtraDetails.primaryTeam(PrimaryTeamRequestAcceptedDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : "secondary_team".equals(readTag) ? TeamMergeRequestAcceptedExtraDetails.secondaryTeam(SecondaryTeamRequestAcceptedDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : TeamMergeRequestAcceptedExtraDetails.OTHER;
            if (z) {
                return primaryTeam;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return primaryTeam;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamMergeRequestAcceptedExtraDetails teamMergeRequestAcceptedExtraDetails, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestAcceptedExtraDetails$Tag[teamMergeRequestAcceptedExtraDetails.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("primary_team", w51Var);
                PrimaryTeamRequestAcceptedDetails.Serializer.INSTANCE.serialize(teamMergeRequestAcceptedExtraDetails.primaryTeamValue, w51Var, true);
            } else if (i2 != 2) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("secondary_team", w51Var);
                SecondaryTeamRequestAcceptedDetails.Serializer.INSTANCE.serialize(teamMergeRequestAcceptedExtraDetails.secondaryTeamValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        PRIMARY_TEAM,
        SECONDARY_TEAM,
        OTHER
    }

    private TeamMergeRequestAcceptedExtraDetails() {
    }

    public static TeamMergeRequestAcceptedExtraDetails primaryTeam(PrimaryTeamRequestAcceptedDetails primaryTeamRequestAcceptedDetails) {
        if (primaryTeamRequestAcceptedDetails != null) {
            return new TeamMergeRequestAcceptedExtraDetails().withTagAndPrimaryTeam(Tag.PRIMARY_TEAM, primaryTeamRequestAcceptedDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamMergeRequestAcceptedExtraDetails secondaryTeam(SecondaryTeamRequestAcceptedDetails secondaryTeamRequestAcceptedDetails) {
        if (secondaryTeamRequestAcceptedDetails != null) {
            return new TeamMergeRequestAcceptedExtraDetails().withTagAndSecondaryTeam(Tag.SECONDARY_TEAM, secondaryTeamRequestAcceptedDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamMergeRequestAcceptedExtraDetails withTag(Tag tag) {
        TeamMergeRequestAcceptedExtraDetails teamMergeRequestAcceptedExtraDetails = new TeamMergeRequestAcceptedExtraDetails();
        teamMergeRequestAcceptedExtraDetails._tag = tag;
        return teamMergeRequestAcceptedExtraDetails;
    }

    private TeamMergeRequestAcceptedExtraDetails withTagAndPrimaryTeam(Tag tag, PrimaryTeamRequestAcceptedDetails primaryTeamRequestAcceptedDetails) {
        TeamMergeRequestAcceptedExtraDetails teamMergeRequestAcceptedExtraDetails = new TeamMergeRequestAcceptedExtraDetails();
        teamMergeRequestAcceptedExtraDetails._tag = tag;
        teamMergeRequestAcceptedExtraDetails.primaryTeamValue = primaryTeamRequestAcceptedDetails;
        return teamMergeRequestAcceptedExtraDetails;
    }

    private TeamMergeRequestAcceptedExtraDetails withTagAndSecondaryTeam(Tag tag, SecondaryTeamRequestAcceptedDetails secondaryTeamRequestAcceptedDetails) {
        TeamMergeRequestAcceptedExtraDetails teamMergeRequestAcceptedExtraDetails = new TeamMergeRequestAcceptedExtraDetails();
        teamMergeRequestAcceptedExtraDetails._tag = tag;
        teamMergeRequestAcceptedExtraDetails.secondaryTeamValue = secondaryTeamRequestAcceptedDetails;
        return teamMergeRequestAcceptedExtraDetails;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamMergeRequestAcceptedExtraDetails)) {
            TeamMergeRequestAcceptedExtraDetails teamMergeRequestAcceptedExtraDetails = (TeamMergeRequestAcceptedExtraDetails) obj;
            Tag tag = this._tag;
            if (tag == teamMergeRequestAcceptedExtraDetails._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestAcceptedExtraDetails$Tag[tag.ordinal()];
                if (i2 == 1) {
                    PrimaryTeamRequestAcceptedDetails primaryTeamRequestAcceptedDetails = this.primaryTeamValue;
                    PrimaryTeamRequestAcceptedDetails primaryTeamRequestAcceptedDetails2 = teamMergeRequestAcceptedExtraDetails.primaryTeamValue;
                    if (primaryTeamRequestAcceptedDetails == primaryTeamRequestAcceptedDetails2 || primaryTeamRequestAcceptedDetails.equals(primaryTeamRequestAcceptedDetails2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    SecondaryTeamRequestAcceptedDetails secondaryTeamRequestAcceptedDetails = this.secondaryTeamValue;
                    SecondaryTeamRequestAcceptedDetails secondaryTeamRequestAcceptedDetails2 = teamMergeRequestAcceptedExtraDetails.secondaryTeamValue;
                    if (secondaryTeamRequestAcceptedDetails == secondaryTeamRequestAcceptedDetails2 || secondaryTeamRequestAcceptedDetails.equals(secondaryTeamRequestAcceptedDetails2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public PrimaryTeamRequestAcceptedDetails getPrimaryTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.PRIMARY_TEAM) {
            return this.primaryTeamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PRIMARY_TEAM, but was Tag.");
        return null;
    }

    public SecondaryTeamRequestAcceptedDetails getSecondaryTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.SECONDARY_TEAM) {
            return this.secondaryTeamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SECONDARY_TEAM, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.primaryTeamValue, this.secondaryTeamValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPrimaryTeam() {
        return this._tag == Tag.PRIMARY_TEAM;
    }

    public boolean isSecondaryTeam() {
        return this._tag == Tag.SECONDARY_TEAM;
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
