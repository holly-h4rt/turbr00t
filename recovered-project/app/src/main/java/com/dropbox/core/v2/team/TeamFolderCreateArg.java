package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.SyncSettingArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderCreateArg {
    protected final String name;
    protected final SyncSettingArg syncSetting;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamFolderCreateArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamFolderCreateArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamFolderCreateArg teamFolderCreateArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                SyncSettingArg syncSettingArg = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("sync_setting".equals(mo4081)) {
                        syncSettingArg = (SyncSettingArg) StoneSerializers.nullable(SyncSettingArg.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    teamFolderCreateArg = new TeamFolderCreateArg(str2, syncSettingArg);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamFolderCreateArg, teamFolderCreateArg.toStringMultiline());
                    return teamFolderCreateArg;
                }
                m5288 = "Required field \"name\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamFolderCreateArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamFolderCreateArg teamFolderCreateArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("name");
            StoneSerializers.string().serialize((StoneSerializer<String>) teamFolderCreateArg.name, w51Var);
            if (teamFolderCreateArg.syncSetting != null) {
                w51Var.mo5803("sync_setting");
                StoneSerializers.nullable(SyncSettingArg.Serializer.INSTANCE).serialize((StoneSerializer) teamFolderCreateArg.syncSetting, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamFolderCreateArg(String str) {
        this(str, null);
    }

    public TeamFolderCreateArg(String str, SyncSettingArg syncSettingArg) {
        if (str == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str;
        this.syncSetting = syncSettingArg;
    }

    public boolean equals(Object obj) {
        TeamFolderCreateArg teamFolderCreateArg;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.name) == (str2 = (teamFolderCreateArg = (TeamFolderCreateArg) obj).name) || str.equals(str2))) {
            SyncSettingArg syncSettingArg = this.syncSetting;
            SyncSettingArg syncSettingArg2 = teamFolderCreateArg.syncSetting;
            if (syncSettingArg == syncSettingArg2) {
                return true;
            }
            if (syncSettingArg != null && syncSettingArg.equals(syncSettingArg2)) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    public SyncSettingArg getSyncSetting() {
        return this.syncSetting;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.syncSetting});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
