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
public final class TeamFolderRenameError {
    private Tag _tag;
    private TeamFolderAccessError accessErrorValue;
    private TeamFolderInvalidStatusError statusErrorValue;
    private TeamFolderTeamSharedDropboxError teamSharedDropboxErrorValue;
    public static final TeamFolderRenameError OTHER = new TeamFolderRenameError().withTag(Tag.OTHER);
    public static final TeamFolderRenameError INVALID_FOLDER_NAME = new TeamFolderRenameError().withTag(Tag.INVALID_FOLDER_NAME);
    public static final TeamFolderRenameError FOLDER_NAME_ALREADY_USED = new TeamFolderRenameError().withTag(Tag.FOLDER_NAME_ALREADY_USED);
    public static final TeamFolderRenameError FOLDER_NAME_RESERVED = new TeamFolderRenameError().withTag(Tag.FOLDER_NAME_RESERVED);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.TeamFolderRenameError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$TeamFolderRenameError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$TeamFolderRenameError$Tag = iArr;
            try {
                iArr[Tag.ACCESS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderRenameError$Tag[Tag.STATUS_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderRenameError$Tag[Tag.TEAM_SHARED_DROPBOX_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderRenameError$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderRenameError$Tag[Tag.INVALID_FOLDER_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderRenameError$Tag[Tag.FOLDER_NAME_ALREADY_USED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderRenameError$Tag[Tag.FOLDER_NAME_RESERVED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TeamFolderRenameError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamFolderRenameError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            TeamFolderRenameError teamFolderRenameError;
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
                    teamFolderRenameError = TeamFolderRenameError.accessError(TeamFolderAccessError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("status_error".equals(readTag)) {
                    StoneSerializer.expectField("status_error", f61Var);
                    teamFolderRenameError = TeamFolderRenameError.statusError(TeamFolderInvalidStatusError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("team_shared_dropbox_error".equals(readTag)) {
                    StoneSerializer.expectField("team_shared_dropbox_error", f61Var);
                    teamFolderRenameError = TeamFolderRenameError.teamSharedDropboxError(TeamFolderTeamSharedDropboxError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("other".equals(readTag)) {
                    teamFolderRenameError = TeamFolderRenameError.OTHER;
                } else if ("invalid_folder_name".equals(readTag)) {
                    teamFolderRenameError = TeamFolderRenameError.INVALID_FOLDER_NAME;
                } else if ("folder_name_already_used".equals(readTag)) {
                    teamFolderRenameError = TeamFolderRenameError.FOLDER_NAME_ALREADY_USED;
                } else if ("folder_name_reserved".equals(readTag)) {
                    teamFolderRenameError = TeamFolderRenameError.FOLDER_NAME_RESERVED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return teamFolderRenameError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return teamFolderRenameError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamFolderRenameError teamFolderRenameError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderRenameError$Tag[teamFolderRenameError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("access_error", w51Var);
                    w51Var.mo5803("access_error");
                    TeamFolderAccessError.Serializer.INSTANCE.serialize(teamFolderRenameError.accessErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("status_error", w51Var);
                    w51Var.mo5803("status_error");
                    TeamFolderInvalidStatusError.Serializer.INSTANCE.serialize(teamFolderRenameError.statusErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 3:
                    w51Var.mo5816();
                    writeTag("team_shared_dropbox_error", w51Var);
                    w51Var.mo5803("team_shared_dropbox_error");
                    TeamFolderTeamSharedDropboxError.Serializer.INSTANCE.serialize(teamFolderRenameError.teamSharedDropboxErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 4:
                    str = "other";
                    break;
                case 5:
                    str = "invalid_folder_name";
                    break;
                case 6:
                    str = "folder_name_already_used";
                    break;
                case 7:
                    str = "folder_name_reserved";
                    break;
                default:
                    ab2.m3406(teamFolderRenameError.tag(), "Unrecognized tag: ");
                    return;
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ACCESS_ERROR,
        STATUS_ERROR,
        TEAM_SHARED_DROPBOX_ERROR,
        OTHER,
        INVALID_FOLDER_NAME,
        FOLDER_NAME_ALREADY_USED,
        FOLDER_NAME_RESERVED
    }

    private TeamFolderRenameError() {
    }

    public static TeamFolderRenameError accessError(TeamFolderAccessError teamFolderAccessError) {
        if (teamFolderAccessError != null) {
            return new TeamFolderRenameError().withTagAndAccessError(Tag.ACCESS_ERROR, teamFolderAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamFolderRenameError statusError(TeamFolderInvalidStatusError teamFolderInvalidStatusError) {
        if (teamFolderInvalidStatusError != null) {
            return new TeamFolderRenameError().withTagAndStatusError(Tag.STATUS_ERROR, teamFolderInvalidStatusError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamFolderRenameError teamSharedDropboxError(TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError) {
        if (teamFolderTeamSharedDropboxError != null) {
            return new TeamFolderRenameError().withTagAndTeamSharedDropboxError(Tag.TEAM_SHARED_DROPBOX_ERROR, teamFolderTeamSharedDropboxError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamFolderRenameError withTag(Tag tag) {
        TeamFolderRenameError teamFolderRenameError = new TeamFolderRenameError();
        teamFolderRenameError._tag = tag;
        return teamFolderRenameError;
    }

    private TeamFolderRenameError withTagAndAccessError(Tag tag, TeamFolderAccessError teamFolderAccessError) {
        TeamFolderRenameError teamFolderRenameError = new TeamFolderRenameError();
        teamFolderRenameError._tag = tag;
        teamFolderRenameError.accessErrorValue = teamFolderAccessError;
        return teamFolderRenameError;
    }

    private TeamFolderRenameError withTagAndStatusError(Tag tag, TeamFolderInvalidStatusError teamFolderInvalidStatusError) {
        TeamFolderRenameError teamFolderRenameError = new TeamFolderRenameError();
        teamFolderRenameError._tag = tag;
        teamFolderRenameError.statusErrorValue = teamFolderInvalidStatusError;
        return teamFolderRenameError;
    }

    private TeamFolderRenameError withTagAndTeamSharedDropboxError(Tag tag, TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError) {
        TeamFolderRenameError teamFolderRenameError = new TeamFolderRenameError();
        teamFolderRenameError._tag = tag;
        teamFolderRenameError.teamSharedDropboxErrorValue = teamFolderTeamSharedDropboxError;
        return teamFolderRenameError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamFolderRenameError)) {
            TeamFolderRenameError teamFolderRenameError = (TeamFolderRenameError) obj;
            Tag tag = this._tag;
            if (tag == teamFolderRenameError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderRenameError$Tag[tag.ordinal()]) {
                    case 1:
                        TeamFolderAccessError teamFolderAccessError = this.accessErrorValue;
                        TeamFolderAccessError teamFolderAccessError2 = teamFolderRenameError.accessErrorValue;
                        if (teamFolderAccessError == teamFolderAccessError2 || teamFolderAccessError.equals(teamFolderAccessError2)) {
                            return true;
                        }
                        break;
                    case 2:
                        TeamFolderInvalidStatusError teamFolderInvalidStatusError = this.statusErrorValue;
                        TeamFolderInvalidStatusError teamFolderInvalidStatusError2 = teamFolderRenameError.statusErrorValue;
                        if (teamFolderInvalidStatusError == teamFolderInvalidStatusError2 || teamFolderInvalidStatusError.equals(teamFolderInvalidStatusError2)) {
                            return true;
                        }
                        break;
                    case 3:
                        TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError = this.teamSharedDropboxErrorValue;
                        TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError2 = teamFolderRenameError.teamSharedDropboxErrorValue;
                        if (teamFolderTeamSharedDropboxError == teamFolderTeamSharedDropboxError2 || teamFolderTeamSharedDropboxError.equals(teamFolderTeamSharedDropboxError2)) {
                            return true;
                        }
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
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

    public boolean isFolderNameAlreadyUsed() {
        return this._tag == Tag.FOLDER_NAME_ALREADY_USED;
    }

    public boolean isFolderNameReserved() {
        return this._tag == Tag.FOLDER_NAME_RESERVED;
    }

    public boolean isInvalidFolderName() {
        return this._tag == Tag.INVALID_FOLDER_NAME;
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
