package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.PrimaryTeamRequestCanceledDetails;
import com.dropbox.core.v2.teamlog.SecondaryTeamRequestCanceledDetails;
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
public final class TeamMergeRequestCanceledExtraDetails {
    public static final TeamMergeRequestCanceledExtraDetails OTHER = new TeamMergeRequestCanceledExtraDetails().withTag(Tag.OTHER);
    private Tag _tag;
    private PrimaryTeamRequestCanceledDetails primaryTeamValue;
    private SecondaryTeamRequestCanceledDetails secondaryTeamValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.TeamMergeRequestCanceledExtraDetails$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestCanceledExtraDetails$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestCanceledExtraDetails$Tag = iArr;
            try {
                iArr[Tag.PRIMARY_TEAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestCanceledExtraDetails$Tag[Tag.SECONDARY_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestCanceledExtraDetails$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<TeamMergeRequestCanceledExtraDetails> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamMergeRequestCanceledExtraDetails deserialize(f61 f61Var) {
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
            TeamMergeRequestCanceledExtraDetails primaryTeam = "primary_team".equals(readTag) ? TeamMergeRequestCanceledExtraDetails.primaryTeam(PrimaryTeamRequestCanceledDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : "secondary_team".equals(readTag) ? TeamMergeRequestCanceledExtraDetails.secondaryTeam(SecondaryTeamRequestCanceledDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : TeamMergeRequestCanceledExtraDetails.OTHER;
            if (z) {
                return primaryTeam;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return primaryTeam;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamMergeRequestCanceledExtraDetails teamMergeRequestCanceledExtraDetails, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestCanceledExtraDetails$Tag[teamMergeRequestCanceledExtraDetails.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("primary_team", w51Var);
                PrimaryTeamRequestCanceledDetails.Serializer.INSTANCE.serialize(teamMergeRequestCanceledExtraDetails.primaryTeamValue, w51Var, true);
            } else if (i2 != 2) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("secondary_team", w51Var);
                SecondaryTeamRequestCanceledDetails.Serializer.INSTANCE.serialize(teamMergeRequestCanceledExtraDetails.secondaryTeamValue, w51Var, true);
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

    private TeamMergeRequestCanceledExtraDetails() {
    }

    public static TeamMergeRequestCanceledExtraDetails primaryTeam(PrimaryTeamRequestCanceledDetails primaryTeamRequestCanceledDetails) {
        if (primaryTeamRequestCanceledDetails != null) {
            return new TeamMergeRequestCanceledExtraDetails().withTagAndPrimaryTeam(Tag.PRIMARY_TEAM, primaryTeamRequestCanceledDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamMergeRequestCanceledExtraDetails secondaryTeam(SecondaryTeamRequestCanceledDetails secondaryTeamRequestCanceledDetails) {
        if (secondaryTeamRequestCanceledDetails != null) {
            return new TeamMergeRequestCanceledExtraDetails().withTagAndSecondaryTeam(Tag.SECONDARY_TEAM, secondaryTeamRequestCanceledDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamMergeRequestCanceledExtraDetails withTag(Tag tag) {
        TeamMergeRequestCanceledExtraDetails teamMergeRequestCanceledExtraDetails = new TeamMergeRequestCanceledExtraDetails();
        teamMergeRequestCanceledExtraDetails._tag = tag;
        return teamMergeRequestCanceledExtraDetails;
    }

    private TeamMergeRequestCanceledExtraDetails withTagAndPrimaryTeam(Tag tag, PrimaryTeamRequestCanceledDetails primaryTeamRequestCanceledDetails) {
        TeamMergeRequestCanceledExtraDetails teamMergeRequestCanceledExtraDetails = new TeamMergeRequestCanceledExtraDetails();
        teamMergeRequestCanceledExtraDetails._tag = tag;
        teamMergeRequestCanceledExtraDetails.primaryTeamValue = primaryTeamRequestCanceledDetails;
        return teamMergeRequestCanceledExtraDetails;
    }

    private TeamMergeRequestCanceledExtraDetails withTagAndSecondaryTeam(Tag tag, SecondaryTeamRequestCanceledDetails secondaryTeamRequestCanceledDetails) {
        TeamMergeRequestCanceledExtraDetails teamMergeRequestCanceledExtraDetails = new TeamMergeRequestCanceledExtraDetails();
        teamMergeRequestCanceledExtraDetails._tag = tag;
        teamMergeRequestCanceledExtraDetails.secondaryTeamValue = secondaryTeamRequestCanceledDetails;
        return teamMergeRequestCanceledExtraDetails;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamMergeRequestCanceledExtraDetails)) {
            TeamMergeRequestCanceledExtraDetails teamMergeRequestCanceledExtraDetails = (TeamMergeRequestCanceledExtraDetails) obj;
            Tag tag = this._tag;
            if (tag == teamMergeRequestCanceledExtraDetails._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestCanceledExtraDetails$Tag[tag.ordinal()];
                if (i2 == 1) {
                    PrimaryTeamRequestCanceledDetails primaryTeamRequestCanceledDetails = this.primaryTeamValue;
                    PrimaryTeamRequestCanceledDetails primaryTeamRequestCanceledDetails2 = teamMergeRequestCanceledExtraDetails.primaryTeamValue;
                    if (primaryTeamRequestCanceledDetails == primaryTeamRequestCanceledDetails2 || primaryTeamRequestCanceledDetails.equals(primaryTeamRequestCanceledDetails2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    SecondaryTeamRequestCanceledDetails secondaryTeamRequestCanceledDetails = this.secondaryTeamValue;
                    SecondaryTeamRequestCanceledDetails secondaryTeamRequestCanceledDetails2 = teamMergeRequestCanceledExtraDetails.secondaryTeamValue;
                    if (secondaryTeamRequestCanceledDetails == secondaryTeamRequestCanceledDetails2 || secondaryTeamRequestCanceledDetails.equals(secondaryTeamRequestCanceledDetails2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public PrimaryTeamRequestCanceledDetails getPrimaryTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.PRIMARY_TEAM) {
            return this.primaryTeamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PRIMARY_TEAM, but was Tag.");
        return null;
    }

    public SecondaryTeamRequestCanceledDetails getSecondaryTeamValue() {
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
