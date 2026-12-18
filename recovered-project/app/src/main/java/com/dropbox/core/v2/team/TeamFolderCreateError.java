package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.SyncSettingsError;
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
public final class TeamFolderCreateError {
    private Tag _tag;
    private SyncSettingsError syncSettingsErrorValue;
    public static final TeamFolderCreateError INVALID_FOLDER_NAME = new TeamFolderCreateError().withTag(Tag.INVALID_FOLDER_NAME);
    public static final TeamFolderCreateError FOLDER_NAME_ALREADY_USED = new TeamFolderCreateError().withTag(Tag.FOLDER_NAME_ALREADY_USED);
    public static final TeamFolderCreateError FOLDER_NAME_RESERVED = new TeamFolderCreateError().withTag(Tag.FOLDER_NAME_RESERVED);
    public static final TeamFolderCreateError OTHER = new TeamFolderCreateError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.TeamFolderCreateError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$TeamFolderCreateError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$TeamFolderCreateError$Tag = iArr;
            try {
                iArr[Tag.INVALID_FOLDER_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderCreateError$Tag[Tag.FOLDER_NAME_ALREADY_USED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderCreateError$Tag[Tag.FOLDER_NAME_RESERVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderCreateError$Tag[Tag.SYNC_SETTINGS_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamFolderCreateError$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TeamFolderCreateError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamFolderCreateError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            TeamFolderCreateError teamFolderCreateError;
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
            if ("invalid_folder_name".equals(readTag)) {
                teamFolderCreateError = TeamFolderCreateError.INVALID_FOLDER_NAME;
            } else if ("folder_name_already_used".equals(readTag)) {
                teamFolderCreateError = TeamFolderCreateError.FOLDER_NAME_ALREADY_USED;
            } else if ("folder_name_reserved".equals(readTag)) {
                teamFolderCreateError = TeamFolderCreateError.FOLDER_NAME_RESERVED;
            } else if ("sync_settings_error".equals(readTag)) {
                StoneSerializer.expectField("sync_settings_error", f61Var);
                teamFolderCreateError = TeamFolderCreateError.syncSettingsError(SyncSettingsError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                teamFolderCreateError = TeamFolderCreateError.OTHER;
            }
            if (z) {
                return teamFolderCreateError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return teamFolderCreateError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamFolderCreateError teamFolderCreateError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderCreateError$Tag[teamFolderCreateError.tag().ordinal()];
            if (i2 == 1) {
                str = "invalid_folder_name";
            } else if (i2 == 2) {
                str = "folder_name_already_used";
            } else if (i2 == 3) {
                str = "folder_name_reserved";
            } else {
                if (i2 == 4) {
                    w51Var.mo5816();
                    writeTag("sync_settings_error", w51Var);
                    w51Var.mo5803("sync_settings_error");
                    SyncSettingsError.Serializer.INSTANCE.serialize(teamFolderCreateError.syncSettingsErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                }
                str = "other";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        INVALID_FOLDER_NAME,
        FOLDER_NAME_ALREADY_USED,
        FOLDER_NAME_RESERVED,
        SYNC_SETTINGS_ERROR,
        OTHER
    }

    private TeamFolderCreateError() {
    }

    public static TeamFolderCreateError syncSettingsError(SyncSettingsError syncSettingsError) {
        if (syncSettingsError != null) {
            return new TeamFolderCreateError().withTagAndSyncSettingsError(Tag.SYNC_SETTINGS_ERROR, syncSettingsError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private TeamFolderCreateError withTag(Tag tag) {
        TeamFolderCreateError teamFolderCreateError = new TeamFolderCreateError();
        teamFolderCreateError._tag = tag;
        return teamFolderCreateError;
    }

    private TeamFolderCreateError withTagAndSyncSettingsError(Tag tag, SyncSettingsError syncSettingsError) {
        TeamFolderCreateError teamFolderCreateError = new TeamFolderCreateError();
        teamFolderCreateError._tag = tag;
        teamFolderCreateError.syncSettingsErrorValue = syncSettingsError;
        return teamFolderCreateError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TeamFolderCreateError)) {
            TeamFolderCreateError teamFolderCreateError = (TeamFolderCreateError) obj;
            Tag tag = this._tag;
            if (tag == teamFolderCreateError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamFolderCreateError$Tag[tag.ordinal()];
                if (i2 == 1 || i2 == 2 || i2 == 3) {
                    return true;
                }
                if (i2 == 4) {
                    SyncSettingsError syncSettingsError = this.syncSettingsErrorValue;
                    SyncSettingsError syncSettingsError2 = teamFolderCreateError.syncSettingsErrorValue;
                    if (syncSettingsError == syncSettingsError2 || syncSettingsError.equals(syncSettingsError2)) {
                        return true;
                    }
                } else if (i2 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public SyncSettingsError getSyncSettingsErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.SYNC_SETTINGS_ERROR) {
            return this.syncSettingsErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SYNC_SETTINGS_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.syncSettingsErrorValue});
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

    public boolean isSyncSettingsError() {
        return this._tag == Tag.SYNC_SETTINGS_ERROR;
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
