package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.ContentSyncSettingArg;
import com.dropbox.core.v2.files.SyncSettingArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderUpdateSyncSettingsArg extends TeamFolderIdArg {
    protected final List<ContentSyncSettingArg> contentSyncSettings;
    protected final SyncSettingArg syncSetting;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected List<ContentSyncSettingArg> contentSyncSettings;
        protected SyncSettingArg syncSetting;
        protected final String teamFolderId;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'teamFolderId' is null");
                throw null;
            }
            if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                jk.m6316("String 'teamFolderId' does not match pattern");
                throw null;
            }
            this.teamFolderId = str;
            this.syncSetting = null;
            this.contentSyncSettings = null;
        }

        public TeamFolderUpdateSyncSettingsArg build() {
            return new TeamFolderUpdateSyncSettingsArg(this.teamFolderId, this.syncSetting, this.contentSyncSettings);
        }

        public Builder withContentSyncSettings(List<ContentSyncSettingArg> list) {
            if (list != null) {
                Iterator<ContentSyncSettingArg> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'contentSyncSettings' is null");
                        return null;
                    }
                }
            }
            this.contentSyncSettings = list;
            return this;
        }

        public Builder withSyncSetting(SyncSettingArg syncSettingArg) {
            this.syncSetting = syncSettingArg;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamFolderUpdateSyncSettingsArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamFolderUpdateSyncSettingsArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamFolderUpdateSyncSettingsArg teamFolderUpdateSyncSettingsArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                SyncSettingArg syncSettingArg = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("sync_setting".equals(mo4081)) {
                        syncSettingArg = (SyncSettingArg) StoneSerializers.nullable(SyncSettingArg.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("content_sync_settings".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(ContentSyncSettingArg.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    teamFolderUpdateSyncSettingsArg = new TeamFolderUpdateSyncSettingsArg(str2, syncSettingArg, list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamFolderUpdateSyncSettingsArg, teamFolderUpdateSyncSettingsArg.toStringMultiline());
                    return teamFolderUpdateSyncSettingsArg;
                }
                m5288 = "Required field \"team_folder_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamFolderUpdateSyncSettingsArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamFolderUpdateSyncSettingsArg teamFolderUpdateSyncSettingsArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_folder_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) teamFolderUpdateSyncSettingsArg.teamFolderId, w51Var);
            if (teamFolderUpdateSyncSettingsArg.syncSetting != null) {
                w51Var.mo5803("sync_setting");
                StoneSerializers.nullable(SyncSettingArg.Serializer.INSTANCE).serialize((StoneSerializer) teamFolderUpdateSyncSettingsArg.syncSetting, w51Var);
            }
            if (teamFolderUpdateSyncSettingsArg.contentSyncSettings != null) {
                w51Var.mo5803("content_sync_settings");
                StoneSerializers.nullable(StoneSerializers.list(ContentSyncSettingArg.Serializer.INSTANCE)).serialize((StoneSerializer) teamFolderUpdateSyncSettingsArg.contentSyncSettings, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamFolderUpdateSyncSettingsArg(String str) {
        this(str, null, null);
    }

    public TeamFolderUpdateSyncSettingsArg(String str, SyncSettingArg syncSettingArg, List<ContentSyncSettingArg> list) {
        super(str);
        this.syncSetting = syncSettingArg;
        if (list != null) {
            Iterator<ContentSyncSettingArg> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'contentSyncSettings' is null");
                    throw null;
                }
            }
        }
        this.contentSyncSettings = list;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public boolean equals(Object obj) {
        TeamFolderUpdateSyncSettingsArg teamFolderUpdateSyncSettingsArg;
        String str;
        String str2;
        SyncSettingArg syncSettingArg;
        SyncSettingArg syncSettingArg2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.teamFolderId) == (str2 = (teamFolderUpdateSyncSettingsArg = (TeamFolderUpdateSyncSettingsArg) obj).teamFolderId) || str.equals(str2)) && ((syncSettingArg = this.syncSetting) == (syncSettingArg2 = teamFolderUpdateSyncSettingsArg.syncSetting) || (syncSettingArg != null && syncSettingArg.equals(syncSettingArg2))))) {
            List<ContentSyncSettingArg> list = this.contentSyncSettings;
            List<ContentSyncSettingArg> list2 = teamFolderUpdateSyncSettingsArg.contentSyncSettings;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public List<ContentSyncSettingArg> getContentSyncSettings() {
        return this.contentSyncSettings;
    }

    public SyncSettingArg getSyncSetting() {
        return this.syncSetting;
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public String getTeamFolderId() {
        return this.teamFolderId;
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.syncSetting, this.contentSyncSettings});
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
