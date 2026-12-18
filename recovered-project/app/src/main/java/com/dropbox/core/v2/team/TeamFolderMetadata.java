package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.ContentSyncSetting;
import com.dropbox.core.v2.files.SyncSetting;
import com.dropbox.core.v2.team.TeamFolderStatus;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderMetadata {
    protected final List<ContentSyncSetting> contentSyncSettings;
    protected final boolean isTeamSharedDropbox;
    protected final String name;
    protected final TeamFolderStatus status;
    protected final SyncSetting syncSetting;
    protected final String teamFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamFolderMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamFolderMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                String str2 = null;
                String str3 = null;
                TeamFolderStatus teamFolderStatus = null;
                SyncSetting syncSetting = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("status".equals(mo4081)) {
                        teamFolderStatus = TeamFolderStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("is_team_shared_dropbox".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("sync_setting".equals(mo4081)) {
                        syncSetting = SyncSetting.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("content_sync_settings".equals(mo4081)) {
                        list = (List) StoneSerializers.list(ContentSyncSetting.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"team_folder_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (teamFolderStatus == null) {
                    m5288 = "Required field \"status\" missing.";
                } else if (bool == null) {
                    m5288 = "Required field \"is_team_shared_dropbox\" missing.";
                } else if (syncSetting == null) {
                    m5288 = "Required field \"sync_setting\" missing.";
                } else {
                    if (list != null) {
                        TeamFolderMetadata teamFolderMetadata = new TeamFolderMetadata(str2, str3, teamFolderStatus, bool.booleanValue(), syncSetting, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamFolderMetadata, teamFolderMetadata.toStringMultiline());
                        return teamFolderMetadata;
                    }
                    m5288 = "Required field \"content_sync_settings\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamFolderMetadata teamFolderMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_folder_id");
            zw1.m10459(StoneSerializers.string(), teamFolderMetadata.teamFolderId, w51Var, "name").serialize((StoneSerializer) teamFolderMetadata.name, w51Var);
            w51Var.mo5803("status");
            TeamFolderStatus.Serializer.INSTANCE.serialize(teamFolderMetadata.status, w51Var);
            w51Var.mo5803("is_team_shared_dropbox");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(teamFolderMetadata.isTeamSharedDropbox), w51Var);
            w51Var.mo5803("sync_setting");
            SyncSetting.Serializer.INSTANCE.serialize(teamFolderMetadata.syncSetting, w51Var);
            w51Var.mo5803("content_sync_settings");
            StoneSerializers.list(ContentSyncSetting.Serializer.INSTANCE).serialize((StoneSerializer) teamFolderMetadata.contentSyncSettings, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamFolderMetadata(String str, String str2, TeamFolderStatus teamFolderStatus, boolean z, SyncSetting syncSetting, List<ContentSyncSetting> list) {
        if (str == null) {
            jk.m6316("Required value for 'teamFolderId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            jk.m6316("String 'teamFolderId' does not match pattern");
            throw null;
        }
        this.teamFolderId = str;
        if (str2 == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str2;
        if (teamFolderStatus == null) {
            jk.m6316("Required value for 'status' is null");
            throw null;
        }
        this.status = teamFolderStatus;
        this.isTeamSharedDropbox = z;
        if (syncSetting == null) {
            jk.m6316("Required value for 'syncSetting' is null");
            throw null;
        }
        this.syncSetting = syncSetting;
        if (list == null) {
            jk.m6316("Required value for 'contentSyncSettings' is null");
            throw null;
        }
        Iterator<ContentSyncSetting> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'contentSyncSettings' is null");
                throw null;
            }
        }
        this.contentSyncSettings = list;
    }

    public boolean equals(Object obj) {
        TeamFolderMetadata teamFolderMetadata;
        String str;
        String str2;
        String str3;
        String str4;
        TeamFolderStatus teamFolderStatus;
        TeamFolderStatus teamFolderStatus2;
        SyncSetting syncSetting;
        SyncSetting syncSetting2;
        List<ContentSyncSetting> list;
        List<ContentSyncSetting> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.teamFolderId) == (str2 = (teamFolderMetadata = (TeamFolderMetadata) obj).teamFolderId) || str.equals(str2)) && (((str3 = this.name) == (str4 = teamFolderMetadata.name) || str3.equals(str4)) && (((teamFolderStatus = this.status) == (teamFolderStatus2 = teamFolderMetadata.status) || teamFolderStatus.equals(teamFolderStatus2)) && this.isTeamSharedDropbox == teamFolderMetadata.isTeamSharedDropbox && (((syncSetting = this.syncSetting) == (syncSetting2 = teamFolderMetadata.syncSetting) || syncSetting.equals(syncSetting2)) && ((list = this.contentSyncSettings) == (list2 = teamFolderMetadata.contentSyncSettings) || list.equals(list2)))));
        }
        return true;
    }

    public List<ContentSyncSetting> getContentSyncSettings() {
        return this.contentSyncSettings;
    }

    public boolean getIsTeamSharedDropbox() {
        return this.isTeamSharedDropbox;
    }

    public String getName() {
        return this.name;
    }

    public TeamFolderStatus getStatus() {
        return this.status;
    }

    public SyncSetting getSyncSetting() {
        return this.syncSetting;
    }

    public String getTeamFolderId() {
        return this.teamFolderId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamFolderId, this.name, this.status, Boolean.valueOf(this.isTeamSharedDropbox), this.syncSetting, this.contentSyncSettings});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
