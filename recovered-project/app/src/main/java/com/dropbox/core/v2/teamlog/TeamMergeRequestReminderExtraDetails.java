package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.PrimaryTeamRequestReminderDetails;
import com.dropbox.core.v2.teamlog.SecondaryTeamRequestReminderDetails;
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
public final class TeamMergeRequestReminderExtraDetails {
    public static final TeamMergeRequestReminderExtraDetails OTHER = new TeamMergeRequestReminderExtraDetails().withTag(Tag.OTHER);
    private Tag _tag;
    private PrimaryTeamRequestReminderDetails primaryTeamValue;
    private SecondaryTeamRequestReminderDetails secondaryTeamValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.TeamMergeRequestReminderExtraDetails$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestReminderExtraDetails$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestReminderExtraDetails$Tag = iArr;
            try {
                iArr[Tag.PRIMARY_TEAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestReminderExtraDetails$Tag[Tag.SECONDARY_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestReminderExtraDetails$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<TeamMergeRequestReminderExtraDetails> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamMergeRequestReminderExtraDetails deserialize(f61 f61Var) {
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
            TeamMergeRequestReminderExtraDetails primaryTeam = "primary_team".equals(readTag) ? TeamMergeRequestReminderExtraDetails.primaryTeam(PrimaryTeamRequestReminderDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : "secondary_team".equals(readTag) ? TeamMergeRequestReminderExtraDetails.secondaryTeam(SecondaryTeamRequestReminderDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : TeamMergeRequestReminderExtraDetails.OTHER;
            if (z) {
                return primaryTeam;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return primaryTeam;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamMergeRequestReminderExtraDetails teamMergeRequestReminderExtraDetails, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestReminderExtraDetails$Tag[teamMergeRequestReminderExtraDetails.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("primary_team", w51Var);
                PrimaryTeamRequestReminderDetails.Serializer.INSTANCE.serialize(teamMergeRequestReminderExtraDetails.primaryTeamValue, w51Var, true);
            } else if (i2 != 2) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("secondary_team", w51Var);
                SecondaryTeamRequestReminderDetails.Serializer.INSTANCE.serialize(teamMergeRequestReminderExtraDetails.secondaryTeamValue, w51Var, true);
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

    private TeamMergeRequestReminderExtraDetails() {
    }

    public static TeamMergeRequestReminderExtraDetails primaryTeam(PrimaryTeamRequestReminderDetails primaryTeamRequestReminderDetails) {
        if (primaryTeamRequestReminderDetails != null) {
            return new TeamMergeRequestReminderExtraDetails().withTagAndPrimaryTeam(Tag.PRIMARY_TEAM, primaryTeamRequestReminderDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamMergeRequestReminderExtraDetails secondaryTeam(SecondaryTeamRequestReminderDetails secondaryTeamRequestReminderDetails) {
        if (secondaryTeamRequestReminderDetails != null) {
            return new TeamMergeRequestReminderExtraDetails().withTagAndSecondaryTeam(Tag.SECONDARY_TEAM, secondaryTeamRequestReminderDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamMergeRequestReminderExtraDetails withTag(Tag tag) {
        TeamMergeRequestReminderExtraDetails teamMergeRequestReminderExtraDetails = new TeamMergeRequestReminderExtraDetails();
        teamMergeRequestReminderExtraDetails._tag = tag;
        return teamMergeRequestReminderExtraDetails;
    }

    private TeamMergeRequestReminderExtraDetails withTagAndPrimaryTeam(Tag tag, PrimaryTeamRequestReminderDetails primaryTeamRequestReminderDetails) {
        TeamMergeRequestReminderExtraDetails teamMergeRequestReminderExtraDetails = new TeamMergeRequestReminderExtraDetails();
        teamMergeRequestReminderExtraDetails._tag = tag;
        teamMergeRequestReminderExtraDetails.primaryTeamValue = primaryTeamRequestReminderDetails;
        return teamMergeRequestReminderExtraDetails;
    }

    private TeamMergeRequestReminderExtraDetails withTagAndSecondaryTeam(Tag tag, SecondaryTeamRequestReminderDetails secondaryTeamRequestReminderDetails) {
        TeamMergeRequestReminderExtraDetails teamMergeRequestReminderExtraDetails = new TeamMergeRequestReminderExtraDetails();
        teamMergeRequestReminderExtraDetails._tag = tag;
        teamMergeRequestReminderExtraDetails.secondaryTeamValue = secondaryTeamRequestReminderDetails;
        return teamMergeRequestReminderExtraDetails;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamMergeRequestReminderExtraDetails)) {
            TeamMergeRequestReminderExtraDetails teamMergeRequestReminderExtraDetails = (TeamMergeRequestReminderExtraDetails) obj;
            Tag tag = this._tag;
            if (tag == teamMergeRequestReminderExtraDetails._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestReminderExtraDetails$Tag[tag.ordinal()];
                if (i2 == 1) {
                    PrimaryTeamRequestReminderDetails primaryTeamRequestReminderDetails = this.primaryTeamValue;
                    PrimaryTeamRequestReminderDetails primaryTeamRequestReminderDetails2 = teamMergeRequestReminderExtraDetails.primaryTeamValue;
                    if (primaryTeamRequestReminderDetails == primaryTeamRequestReminderDetails2 || primaryTeamRequestReminderDetails.equals(primaryTeamRequestReminderDetails2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    SecondaryTeamRequestReminderDetails secondaryTeamRequestReminderDetails = this.secondaryTeamValue;
                    SecondaryTeamRequestReminderDetails secondaryTeamRequestReminderDetails2 = teamMergeRequestReminderExtraDetails.secondaryTeamValue;
                    if (secondaryTeamRequestReminderDetails == secondaryTeamRequestReminderDetails2 || secondaryTeamRequestReminderDetails.equals(secondaryTeamRequestReminderDetails2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public PrimaryTeamRequestReminderDetails getPrimaryTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.PRIMARY_TEAM) {
            return this.primaryTeamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PRIMARY_TEAM, but was Tag.");
        return null;
    }

    public SecondaryTeamRequestReminderDetails getSecondaryTeamValue() {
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
