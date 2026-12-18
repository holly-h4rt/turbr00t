package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.PrimaryTeamRequestExpiredDetails;
import com.dropbox.core.v2.teamlog.SecondaryTeamRequestExpiredDetails;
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
public final class TeamMergeRequestExpiredExtraDetails {
    public static final TeamMergeRequestExpiredExtraDetails OTHER = new TeamMergeRequestExpiredExtraDetails().withTag(Tag.OTHER);
    private Tag _tag;
    private PrimaryTeamRequestExpiredDetails primaryTeamValue;
    private SecondaryTeamRequestExpiredDetails secondaryTeamValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.TeamMergeRequestExpiredExtraDetails$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestExpiredExtraDetails$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestExpiredExtraDetails$Tag = iArr;
            try {
                iArr[Tag.PRIMARY_TEAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestExpiredExtraDetails$Tag[Tag.SECONDARY_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestExpiredExtraDetails$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<TeamMergeRequestExpiredExtraDetails> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamMergeRequestExpiredExtraDetails deserialize(f61 f61Var) {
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
            TeamMergeRequestExpiredExtraDetails primaryTeam = "primary_team".equals(readTag) ? TeamMergeRequestExpiredExtraDetails.primaryTeam(PrimaryTeamRequestExpiredDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : "secondary_team".equals(readTag) ? TeamMergeRequestExpiredExtraDetails.secondaryTeam(SecondaryTeamRequestExpiredDetails.Serializer.INSTANCE.deserialize(f61Var, true)) : TeamMergeRequestExpiredExtraDetails.OTHER;
            if (z) {
                return primaryTeam;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return primaryTeam;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamMergeRequestExpiredExtraDetails teamMergeRequestExpiredExtraDetails, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestExpiredExtraDetails$Tag[teamMergeRequestExpiredExtraDetails.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("primary_team", w51Var);
                PrimaryTeamRequestExpiredDetails.Serializer.INSTANCE.serialize(teamMergeRequestExpiredExtraDetails.primaryTeamValue, w51Var, true);
            } else if (i2 != 2) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("secondary_team", w51Var);
                SecondaryTeamRequestExpiredDetails.Serializer.INSTANCE.serialize(teamMergeRequestExpiredExtraDetails.secondaryTeamValue, w51Var, true);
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

    private TeamMergeRequestExpiredExtraDetails() {
    }

    public static TeamMergeRequestExpiredExtraDetails primaryTeam(PrimaryTeamRequestExpiredDetails primaryTeamRequestExpiredDetails) {
        if (primaryTeamRequestExpiredDetails != null) {
            return new TeamMergeRequestExpiredExtraDetails().withTagAndPrimaryTeam(Tag.PRIMARY_TEAM, primaryTeamRequestExpiredDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamMergeRequestExpiredExtraDetails secondaryTeam(SecondaryTeamRequestExpiredDetails secondaryTeamRequestExpiredDetails) {
        if (secondaryTeamRequestExpiredDetails != null) {
            return new TeamMergeRequestExpiredExtraDetails().withTagAndSecondaryTeam(Tag.SECONDARY_TEAM, secondaryTeamRequestExpiredDetails);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamMergeRequestExpiredExtraDetails withTag(Tag tag) {
        TeamMergeRequestExpiredExtraDetails teamMergeRequestExpiredExtraDetails = new TeamMergeRequestExpiredExtraDetails();
        teamMergeRequestExpiredExtraDetails._tag = tag;
        return teamMergeRequestExpiredExtraDetails;
    }

    private TeamMergeRequestExpiredExtraDetails withTagAndPrimaryTeam(Tag tag, PrimaryTeamRequestExpiredDetails primaryTeamRequestExpiredDetails) {
        TeamMergeRequestExpiredExtraDetails teamMergeRequestExpiredExtraDetails = new TeamMergeRequestExpiredExtraDetails();
        teamMergeRequestExpiredExtraDetails._tag = tag;
        teamMergeRequestExpiredExtraDetails.primaryTeamValue = primaryTeamRequestExpiredDetails;
        return teamMergeRequestExpiredExtraDetails;
    }

    private TeamMergeRequestExpiredExtraDetails withTagAndSecondaryTeam(Tag tag, SecondaryTeamRequestExpiredDetails secondaryTeamRequestExpiredDetails) {
        TeamMergeRequestExpiredExtraDetails teamMergeRequestExpiredExtraDetails = new TeamMergeRequestExpiredExtraDetails();
        teamMergeRequestExpiredExtraDetails._tag = tag;
        teamMergeRequestExpiredExtraDetails.secondaryTeamValue = secondaryTeamRequestExpiredDetails;
        return teamMergeRequestExpiredExtraDetails;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamMergeRequestExpiredExtraDetails)) {
            TeamMergeRequestExpiredExtraDetails teamMergeRequestExpiredExtraDetails = (TeamMergeRequestExpiredExtraDetails) obj;
            Tag tag = this._tag;
            if (tag == teamMergeRequestExpiredExtraDetails._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$TeamMergeRequestExpiredExtraDetails$Tag[tag.ordinal()];
                if (i2 == 1) {
                    PrimaryTeamRequestExpiredDetails primaryTeamRequestExpiredDetails = this.primaryTeamValue;
                    PrimaryTeamRequestExpiredDetails primaryTeamRequestExpiredDetails2 = teamMergeRequestExpiredExtraDetails.primaryTeamValue;
                    if (primaryTeamRequestExpiredDetails == primaryTeamRequestExpiredDetails2 || primaryTeamRequestExpiredDetails.equals(primaryTeamRequestExpiredDetails2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    SecondaryTeamRequestExpiredDetails secondaryTeamRequestExpiredDetails = this.secondaryTeamValue;
                    SecondaryTeamRequestExpiredDetails secondaryTeamRequestExpiredDetails2 = teamMergeRequestExpiredExtraDetails.secondaryTeamValue;
                    if (secondaryTeamRequestExpiredDetails == secondaryTeamRequestExpiredDetails2 || secondaryTeamRequestExpiredDetails.equals(secondaryTeamRequestExpiredDetails2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public PrimaryTeamRequestExpiredDetails getPrimaryTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.PRIMARY_TEAM) {
            return this.primaryTeamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PRIMARY_TEAM, but was Tag.");
        return null;
    }

    public SecondaryTeamRequestExpiredDetails getSecondaryTeamValue() {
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
