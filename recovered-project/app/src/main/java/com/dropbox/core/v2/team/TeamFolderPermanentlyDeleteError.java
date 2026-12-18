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
public final class TeamFolderPermanentlyDeleteError {
    public static final TeamFolderPermanentlyDeleteError OTHER = new TeamFolderPermanentlyDeleteError().withTag(Tag.OTHER);
    private Tag _tag;
    private TeamFolderAccessError accessErrorValue;
    private TeamFolderInvalidStatusError statusErrorValue;
    private TeamFolderTeamSharedDropboxError teamSharedDropboxErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.TeamFolderPermanentlyDeleteError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$TeamFolderPermanentlyDeleteError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$TeamFolderPermanentlyDeleteError$Tag = iArr;
            try {
                iArr[Tag.ACCESS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderPermanentlyDeleteError$Tag[Tag.STATUS_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderPermanentlyDeleteError$Tag[Tag.TEAM_SHARED_DROPBOX_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderPermanentlyDeleteError$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TeamFolderPermanentlyDeleteError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamFolderPermanentlyDeleteError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            TeamFolderPermanentlyDeleteError teamFolderPermanentlyDeleteError;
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
                    teamFolderPermanentlyDeleteError = TeamFolderPermanentlyDeleteError.accessError(TeamFolderAccessError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("status_error".equals(readTag)) {
                    StoneSerializer.expectField("status_error", f61Var);
                    teamFolderPermanentlyDeleteError = TeamFolderPermanentlyDeleteError.statusError(TeamFolderInvalidStatusError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("team_shared_dropbox_error".equals(readTag)) {
                    StoneSerializer.expectField("team_shared_dropbox_error", f61Var);
                    teamFolderPermanentlyDeleteError = TeamFolderPermanentlyDeleteError.teamSharedDropboxError(TeamFolderTeamSharedDropboxError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("other".equals(readTag)) {
                    teamFolderPermanentlyDeleteError = TeamFolderPermanentlyDeleteError.OTHER;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return teamFolderPermanentlyDeleteError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return teamFolderPermanentlyDeleteError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamFolderPermanentlyDeleteError teamFolderPermanentlyDeleteError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderPermanentlyDeleteError$Tag[teamFolderPermanentlyDeleteError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("access_error", w51Var);
                w51Var.mo5803("access_error");
                TeamFolderAccessError.Serializer.INSTANCE.serialize(teamFolderPermanentlyDeleteError.accessErrorValue, w51Var);
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("status_error", w51Var);
                w51Var.mo5803("status_error");
                TeamFolderInvalidStatusError.Serializer.INSTANCE.serialize(teamFolderPermanentlyDeleteError.statusErrorValue, w51Var);
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        w51Var.mo5811("other");
                        return;
                    } else {
                        ab2.m3406(teamFolderPermanentlyDeleteError.tag(), "Unrecognized tag: ");
                        return;
                    }
                }
                w51Var.mo5816();
                writeTag("team_shared_dropbox_error", w51Var);
                w51Var.mo5803("team_shared_dropbox_error");
                TeamFolderTeamSharedDropboxError.Serializer.INSTANCE.serialize(teamFolderPermanentlyDeleteError.teamSharedDropboxErrorValue, w51Var);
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

    private TeamFolderPermanentlyDeleteError() {
    }

    public static TeamFolderPermanentlyDeleteError accessError(TeamFolderAccessError teamFolderAccessError) {
        if (teamFolderAccessError != null) {
            return new TeamFolderPermanentlyDeleteError().withTagAndAccessError(Tag.ACCESS_ERROR, teamFolderAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamFolderPermanentlyDeleteError statusError(TeamFolderInvalidStatusError teamFolderInvalidStatusError) {
        if (teamFolderInvalidStatusError != null) {
            return new TeamFolderPermanentlyDeleteError().withTagAndStatusError(Tag.STATUS_ERROR, teamFolderInvalidStatusError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamFolderPermanentlyDeleteError teamSharedDropboxError(TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError) {
        if (teamFolderTeamSharedDropboxError != null) {
            return new TeamFolderPermanentlyDeleteError().withTagAndTeamSharedDropboxError(Tag.TEAM_SHARED_DROPBOX_ERROR, teamFolderTeamSharedDropboxError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamFolderPermanentlyDeleteError withTag(Tag tag) {
        TeamFolderPermanentlyDeleteError teamFolderPermanentlyDeleteError = new TeamFolderPermanentlyDeleteError();
        teamFolderPermanentlyDeleteError._tag = tag;
        return teamFolderPermanentlyDeleteError;
    }

    private TeamFolderPermanentlyDeleteError withTagAndAccessError(Tag tag, TeamFolderAccessError teamFolderAccessError) {
        TeamFolderPermanentlyDeleteError teamFolderPermanentlyDeleteError = new TeamFolderPermanentlyDeleteError();
        teamFolderPermanentlyDeleteError._tag = tag;
        teamFolderPermanentlyDeleteError.accessErrorValue = teamFolderAccessError;
        return teamFolderPermanentlyDeleteError;
    }

    private TeamFolderPermanentlyDeleteError withTagAndStatusError(Tag tag, TeamFolderInvalidStatusError teamFolderInvalidStatusError) {
        TeamFolderPermanentlyDeleteError teamFolderPermanentlyDeleteError = new TeamFolderPermanentlyDeleteError();
        teamFolderPermanentlyDeleteError._tag = tag;
        teamFolderPermanentlyDeleteError.statusErrorValue = teamFolderInvalidStatusError;
        return teamFolderPermanentlyDeleteError;
    }

    private TeamFolderPermanentlyDeleteError withTagAndTeamSharedDropboxError(Tag tag, TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError) {
        TeamFolderPermanentlyDeleteError teamFolderPermanentlyDeleteError = new TeamFolderPermanentlyDeleteError();
        teamFolderPermanentlyDeleteError._tag = tag;
        teamFolderPermanentlyDeleteError.teamSharedDropboxErrorValue = teamFolderTeamSharedDropboxError;
        return teamFolderPermanentlyDeleteError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamFolderPermanentlyDeleteError)) {
            TeamFolderPermanentlyDeleteError teamFolderPermanentlyDeleteError = (TeamFolderPermanentlyDeleteError) obj;
            Tag tag = this._tag;
            if (tag == teamFolderPermanentlyDeleteError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderPermanentlyDeleteError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    TeamFolderAccessError teamFolderAccessError = this.accessErrorValue;
                    TeamFolderAccessError teamFolderAccessError2 = teamFolderPermanentlyDeleteError.accessErrorValue;
                    if (teamFolderAccessError == teamFolderAccessError2 || teamFolderAccessError.equals(teamFolderAccessError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    TeamFolderInvalidStatusError teamFolderInvalidStatusError = this.statusErrorValue;
                    TeamFolderInvalidStatusError teamFolderInvalidStatusError2 = teamFolderPermanentlyDeleteError.statusErrorValue;
                    if (teamFolderInvalidStatusError == teamFolderInvalidStatusError2 || teamFolderInvalidStatusError.equals(teamFolderInvalidStatusError2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError = this.teamSharedDropboxErrorValue;
                    TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError2 = teamFolderPermanentlyDeleteError.teamSharedDropboxErrorValue;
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
