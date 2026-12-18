package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.SyncSettingsError;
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
public final class TeamFolderUpdateSyncSettingsError {
    public static final TeamFolderUpdateSyncSettingsError OTHER = new TeamFolderUpdateSyncSettingsError().withTag(Tag.OTHER);
    private Tag _tag;
    private TeamFolderAccessError accessErrorValue;
    private TeamFolderInvalidStatusError statusErrorValue;
    private SyncSettingsError syncSettingsErrorValue;
    private TeamFolderTeamSharedDropboxError teamSharedDropboxErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.TeamFolderUpdateSyncSettingsError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$TeamFolderUpdateSyncSettingsError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$TeamFolderUpdateSyncSettingsError$Tag = iArr;
            try {
                iArr[Tag.ACCESS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderUpdateSyncSettingsError$Tag[Tag.STATUS_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderUpdateSyncSettingsError$Tag[Tag.TEAM_SHARED_DROPBOX_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderUpdateSyncSettingsError$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderUpdateSyncSettingsError$Tag[Tag.SYNC_SETTINGS_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TeamFolderUpdateSyncSettingsError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamFolderUpdateSyncSettingsError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            TeamFolderUpdateSyncSettingsError syncSettingsError;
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
                    syncSettingsError = TeamFolderUpdateSyncSettingsError.accessError(TeamFolderAccessError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("status_error".equals(readTag)) {
                    StoneSerializer.expectField("status_error", f61Var);
                    syncSettingsError = TeamFolderUpdateSyncSettingsError.statusError(TeamFolderInvalidStatusError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("team_shared_dropbox_error".equals(readTag)) {
                    StoneSerializer.expectField("team_shared_dropbox_error", f61Var);
                    syncSettingsError = TeamFolderUpdateSyncSettingsError.teamSharedDropboxError(TeamFolderTeamSharedDropboxError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("other".equals(readTag)) {
                    syncSettingsError = TeamFolderUpdateSyncSettingsError.OTHER;
                } else if ("sync_settings_error".equals(readTag)) {
                    StoneSerializer.expectField("sync_settings_error", f61Var);
                    syncSettingsError = TeamFolderUpdateSyncSettingsError.syncSettingsError(SyncSettingsError.Serializer.INSTANCE.deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return syncSettingsError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return syncSettingsError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamFolderUpdateSyncSettingsError teamFolderUpdateSyncSettingsError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderUpdateSyncSettingsError$Tag[teamFolderUpdateSyncSettingsError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("access_error", w51Var);
                w51Var.mo5803("access_error");
                TeamFolderAccessError.Serializer.INSTANCE.serialize(teamFolderUpdateSyncSettingsError.accessErrorValue, w51Var);
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("status_error", w51Var);
                w51Var.mo5803("status_error");
                TeamFolderInvalidStatusError.Serializer.INSTANCE.serialize(teamFolderUpdateSyncSettingsError.statusErrorValue, w51Var);
            } else if (i2 == 3) {
                w51Var.mo5816();
                writeTag("team_shared_dropbox_error", w51Var);
                w51Var.mo5803("team_shared_dropbox_error");
                TeamFolderTeamSharedDropboxError.Serializer.INSTANCE.serialize(teamFolderUpdateSyncSettingsError.teamSharedDropboxErrorValue, w51Var);
            } else if (i2 == 4) {
                w51Var.mo5811("other");
                return;
            } else {
                if (i2 != 5) {
                    ab2.m3406(teamFolderUpdateSyncSettingsError.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("sync_settings_error", w51Var);
                w51Var.mo5803("sync_settings_error");
                SyncSettingsError.Serializer.INSTANCE.serialize(teamFolderUpdateSyncSettingsError.syncSettingsErrorValue, w51Var);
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
        OTHER,
        SYNC_SETTINGS_ERROR
    }

    private TeamFolderUpdateSyncSettingsError() {
    }

    public static TeamFolderUpdateSyncSettingsError accessError(TeamFolderAccessError teamFolderAccessError) {
        if (teamFolderAccessError != null) {
            return new TeamFolderUpdateSyncSettingsError().withTagAndAccessError(Tag.ACCESS_ERROR, teamFolderAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamFolderUpdateSyncSettingsError statusError(TeamFolderInvalidStatusError teamFolderInvalidStatusError) {
        if (teamFolderInvalidStatusError != null) {
            return new TeamFolderUpdateSyncSettingsError().withTagAndStatusError(Tag.STATUS_ERROR, teamFolderInvalidStatusError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamFolderUpdateSyncSettingsError syncSettingsError(SyncSettingsError syncSettingsError) {
        if (syncSettingsError != null) {
            return new TeamFolderUpdateSyncSettingsError().withTagAndSyncSettingsError(Tag.SYNC_SETTINGS_ERROR, syncSettingsError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static TeamFolderUpdateSyncSettingsError teamSharedDropboxError(TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError) {
        if (teamFolderTeamSharedDropboxError != null) {
            return new TeamFolderUpdateSyncSettingsError().withTagAndTeamSharedDropboxError(Tag.TEAM_SHARED_DROPBOX_ERROR, teamFolderTeamSharedDropboxError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamFolderUpdateSyncSettingsError withTag(Tag tag) {
        TeamFolderUpdateSyncSettingsError teamFolderUpdateSyncSettingsError = new TeamFolderUpdateSyncSettingsError();
        teamFolderUpdateSyncSettingsError._tag = tag;
        return teamFolderUpdateSyncSettingsError;
    }

    private TeamFolderUpdateSyncSettingsError withTagAndAccessError(Tag tag, TeamFolderAccessError teamFolderAccessError) {
        TeamFolderUpdateSyncSettingsError teamFolderUpdateSyncSettingsError = new TeamFolderUpdateSyncSettingsError();
        teamFolderUpdateSyncSettingsError._tag = tag;
        teamFolderUpdateSyncSettingsError.accessErrorValue = teamFolderAccessError;
        return teamFolderUpdateSyncSettingsError;
    }

    private TeamFolderUpdateSyncSettingsError withTagAndStatusError(Tag tag, TeamFolderInvalidStatusError teamFolderInvalidStatusError) {
        TeamFolderUpdateSyncSettingsError teamFolderUpdateSyncSettingsError = new TeamFolderUpdateSyncSettingsError();
        teamFolderUpdateSyncSettingsError._tag = tag;
        teamFolderUpdateSyncSettingsError.statusErrorValue = teamFolderInvalidStatusError;
        return teamFolderUpdateSyncSettingsError;
    }

    private TeamFolderUpdateSyncSettingsError withTagAndSyncSettingsError(Tag tag, SyncSettingsError syncSettingsError) {
        TeamFolderUpdateSyncSettingsError teamFolderUpdateSyncSettingsError = new TeamFolderUpdateSyncSettingsError();
        teamFolderUpdateSyncSettingsError._tag = tag;
        teamFolderUpdateSyncSettingsError.syncSettingsErrorValue = syncSettingsError;
        return teamFolderUpdateSyncSettingsError;
    }

    private TeamFolderUpdateSyncSettingsError withTagAndTeamSharedDropboxError(Tag tag, TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError) {
        TeamFolderUpdateSyncSettingsError teamFolderUpdateSyncSettingsError = new TeamFolderUpdateSyncSettingsError();
        teamFolderUpdateSyncSettingsError._tag = tag;
        teamFolderUpdateSyncSettingsError.teamSharedDropboxErrorValue = teamFolderTeamSharedDropboxError;
        return teamFolderUpdateSyncSettingsError;
    }

    public boolean equals(Object obj) {
        SyncSettingsError syncSettingsError;
        SyncSettingsError syncSettingsError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamFolderUpdateSyncSettingsError)) {
            TeamFolderUpdateSyncSettingsError teamFolderUpdateSyncSettingsError = (TeamFolderUpdateSyncSettingsError) obj;
            Tag tag = this._tag;
            if (tag == teamFolderUpdateSyncSettingsError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderUpdateSyncSettingsError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    TeamFolderAccessError teamFolderAccessError = this.accessErrorValue;
                    TeamFolderAccessError teamFolderAccessError2 = teamFolderUpdateSyncSettingsError.accessErrorValue;
                    if (teamFolderAccessError == teamFolderAccessError2 || teamFolderAccessError.equals(teamFolderAccessError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    TeamFolderInvalidStatusError teamFolderInvalidStatusError = this.statusErrorValue;
                    TeamFolderInvalidStatusError teamFolderInvalidStatusError2 = teamFolderUpdateSyncSettingsError.statusErrorValue;
                    if (teamFolderInvalidStatusError == teamFolderInvalidStatusError2 || teamFolderInvalidStatusError.equals(teamFolderInvalidStatusError2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError = this.teamSharedDropboxErrorValue;
                    TeamFolderTeamSharedDropboxError teamFolderTeamSharedDropboxError2 = teamFolderUpdateSyncSettingsError.teamSharedDropboxErrorValue;
                    if (teamFolderTeamSharedDropboxError == teamFolderTeamSharedDropboxError2 || teamFolderTeamSharedDropboxError.equals(teamFolderTeamSharedDropboxError2)) {
                        return true;
                    }
                } else {
                    if (i2 == 4) {
                        return true;
                    }
                    if (i2 == 5 && ((syncSettingsError = this.syncSettingsErrorValue) == (syncSettingsError2 = teamFolderUpdateSyncSettingsError.syncSettingsErrorValue) || syncSettingsError.equals(syncSettingsError2))) {
                        return true;
                    }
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

    public SyncSettingsError getSyncSettingsErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.SYNC_SETTINGS_ERROR) {
            return this.syncSettingsErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SYNC_SETTINGS_ERROR, but was Tag.");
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.accessErrorValue, this.statusErrorValue, this.teamSharedDropboxErrorValue, this.syncSettingsErrorValue});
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

    public boolean isSyncSettingsError() {
        return this._tag == Tag.SYNC_SETTINGS_ERROR;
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
