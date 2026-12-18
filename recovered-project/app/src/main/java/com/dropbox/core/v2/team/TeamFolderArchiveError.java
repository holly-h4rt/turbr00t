package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.TeamFolderAccessError;
import com.dropbox.core.v2.team.TeamFolderInvalidStatusError;
import com.dropbox.core.v2.team.TeamFolderTeamSharedDropboxError;
import i.ab2;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class TeamFolderArchiveError {
    public static final TeamFolderArchiveError OTHER = new TeamFolderArchiveError().withTag(Tag.OTHER);
    private Tag _tag;
    private TeamFolderAccessError accessErrorValue;
    private TeamFolderInvalidStatusError statusErrorValue;
    private TeamFolderTeamSharedDropboxError teamSharedDropboxErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.TeamFolderArchiveError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveError$Tag = iArr;
            try {
                iArr[Tag.ACCESS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveError$Tag[Tag.STATUS_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveError$Tag[Tag.TEAM_SHARED_DROPBOX_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveError$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TeamFolderArchiveError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamFolderArchiveError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            TeamFolderArchiveError teamFolderArchiveError;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag != null) {
                if ("access_error".equals(readTag)) {
                    StoneSerializer.expectField("access_error", f61Var);
                    teamFolderArchiveError = TeamFolderArchiveError.accessError(TeamFolderAccessError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("status_error".equals(readTag)) {
                    StoneSerializer.expectField("status_error", f61Var);
                    teamFolderArchiveError = TeamFolderArchiveError.statusError(TeamFolderInvalidStatusError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("team_shared_dropbox_error".equals(readTag)) {
                    StoneSerializer.expectField("team_shared_dropbox_error", f61Var);
                    teamFolderArchiveError = TeamFolderArchiveError.teamSharedDropboxError(TeamFolderTeamSharedDropboxError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("other".equals(readTag)) {
                    teamFolderArchiveError = TeamFolderArchiveError.OTHER;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return teamFolderArchiveError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return teamFolderArchiveError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamFolderArchiveError teamFolderArchiveError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveError$Tag[teamFolderArchiveError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("access_error", w51Var);
                w51Var.mo5803("access_error");
                TeamFolderAccessError.Serializer.INSTANCE.serialize(teamFolderArchiveError.accessErrorValue, w51Var);
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("status_error", w51Var);
                w51Var.mo5803("status_error");
                TeamFolderInvalidStatusError.Serializer.INSTANCE.serialize(teamFolderArchiveError.statusErrorValue, w51Var);
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        w51Var.mo5811("other");
                        return;
                    } else {
                        ab2.m3406(teamFolderArchiveError.tag(), "Unrecognized tag: ");
                        return;
                    }
                }
                w51Var.mo5816();
                writeTag("team_shared_dropbox_error", w51Var);
                w51Var.mo5803("team_shared_dropbox_error");
                TeamFolderTeamSharedDropboxError.Serializer.INSTANCE.serialize(teamFolderArchiveError.teamSharedDropboxErrorValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ACCESS_ERROR,
        STATUS_ERROR,
        TEAM_SHARED_DROPBOX_ERROR,
        OTHER
    }

    private TeamFolderArchiveError() {
    }

    public static TeamFolderArchiveError accessError(TeamFolderAccessError teamFolderAccessError) {
        if (teamFolderAccessError != null) {
            return new TeamFolderArchiveError().withTagAndAccessError(Tag.ACCESS_ERROR, teamFolderAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamFolderArchiveError statusError(TeamFolderInvalidStatusError teamFolderInvalidStatusError) {
        if (teamFolderInvalidStatusError != null) {
            return new TeamFolderArchiveError().withTagAndStatusError(Tag.STATUS_ERROR, teamFolderInvalidStatusError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamFolderArchiveError teamSharedDropboxError(TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError) {
        if (teamFolderTeamSharedDropboxError != null) {
            return new TeamFolderArchiveError().withTagAndTeamSharedDropboxError(Tag.TEAM_SHARED_DROPBOX_ERROR, teamFolderTeamSharedDropboxError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamFolderArchiveError withTag(Tag tag) {
        TeamFolderArchiveError teamFolderArchiveError = new TeamFolderArchiveError();
        teamFolderArchiveError._tag = tag;
        return teamFolderArchiveError;
    }

    private TeamFolderArchiveError withTagAndAccessError(Tag tag, TeamFolderAccessError teamFolderAccessError) {
        TeamFolderArchiveError teamFolderArchiveError = new TeamFolderArchiveError();
        teamFolderArchiveError._tag = tag;
        teamFolderArchiveError.accessErrorValue = teamFolderAccessError;
        return teamFolderArchiveError;
    }

    private TeamFolderArchiveError withTagAndStatusError(Tag tag, TeamFolderInvalidStatusError teamFolderInvalidStatusError) {
        TeamFolderArchiveError teamFolderArchiveError = new TeamFolderArchiveError();
        teamFolderArchiveError._tag = tag;
        teamFolderArchiveError.statusErrorValue = teamFolderInvalidStatusError;
        return teamFolderArchiveError;
    }

    private TeamFolderArchiveError withTagAndTeamSharedDropboxError(Tag tag, TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError) {
        TeamFolderArchiveError teamFolderArchiveError = new TeamFolderArchiveError();
        teamFolderArchiveError._tag = tag;
        teamFolderArchiveError.teamSharedDropboxErrorValue = teamFolderTeamSharedDropboxError;
        return teamFolderArchiveError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamFolderArchiveError)) {
            TeamFolderArchiveError teamFolderArchiveError = (TeamFolderArchiveError) obj;
            Tag tag = this._tag;
            if (tag == teamFolderArchiveError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderArchiveError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    TeamFolderAccessError teamFolderAccessError = this.accessErrorValue;
                    TeamFolderAccessError teamFolderAccessError2 = teamFolderArchiveError.accessErrorValue;
                    if (teamFolderAccessError == teamFolderAccessError2 || teamFolderAccessError.equals(teamFolderAccessError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    TeamFolderInvalidStatusError teamFolderInvalidStatusError = this.statusErrorValue;
                    TeamFolderInvalidStatusError teamFolderInvalidStatusError2 = teamFolderArchiveError.statusErrorValue;
                    if (teamFolderInvalidStatusError == teamFolderInvalidStatusError2 || teamFolderInvalidStatusError.equals(teamFolderInvalidStatusError2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError = this.teamSharedDropboxErrorValue;
                    TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError2 = teamFolderArchiveError.teamSharedDropboxErrorValue;
                    if (teamFolderTeamSharedDropboxError == teamFolderTeamSharedDropboxError2 || teamFolderTeamSharedDropboxError.equals(teamFolderTeamSharedDropboxError2)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public TeamFolderAccessError getAccessErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.ACCESS_ERROR) {
            return this.accessErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ACCESS_ERROR, but was Tag.");
        return null;
    }

    public TeamFolderInvalidStatusError getStatusErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.STATUS_ERROR) {
            return this.statusErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.STATUS_ERROR, but was Tag.");
        return null;
    }

    public TeamFolderTeamSharedDropboxError getTeamSharedDropboxErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.TEAM_SHARED_DROPBOX_ERROR) {
            return this.teamSharedDropboxErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TEAM_SHARED_DROPBOX_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.accessErrorValue, this.statusErrorValue, this.teamSharedDropboxErrorValue});
    }

    public boolean isAccessError() {
        return this._tag == Tag.ACCESS_ERROR;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isStatusError() {
        return this._tag == Tag.STATUS_ERROR;
    }

    public boolean isTeamSharedDropboxError() {
        return this._tag == Tag.TEAM_SHARED_DROPBOX_ERROR;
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
