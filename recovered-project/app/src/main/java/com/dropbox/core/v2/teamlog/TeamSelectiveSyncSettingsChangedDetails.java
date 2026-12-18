package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.SyncSetting;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class TeamSelectiveSyncSettingsChangedDetails {
    protected final SyncSetting newValue;
    protected final SyncSetting previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamSelectiveSyncSettingsChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamSelectiveSyncSettingsChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamSelectiveSyncSettingsChangedDetails teamSelectiveSyncSettingsChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SyncSetting syncSetting = null;
                SyncSetting syncSetting2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        syncSetting = SyncSetting.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        syncSetting2 = SyncSetting.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (syncSetting == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (syncSetting2 != null) {
                        teamSelectiveSyncSettingsChangedDetails = new TeamSelectiveSyncSettingsChangedDetails(syncSetting, syncSetting2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamSelectiveSyncSettingsChangedDetails, teamSelectiveSyncSettingsChangedDetails.toStringMultiline());
                        return teamSelectiveSyncSettingsChangedDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamSelectiveSyncSettingsChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamSelectiveSyncSettingsChangedDetails teamSelectiveSyncSettingsChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            SyncSetting.Serializer serializer = SyncSetting.Serializer.INSTANCE;
            serializer.serialize(teamSelectiveSyncSettingsChangedDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(teamSelectiveSyncSettingsChangedDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamSelectiveSyncSettingsChangedDetails(SyncSetting syncSetting, SyncSetting syncSetting2) {
        if (syncSetting == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = syncSetting;
        if (syncSetting2 != null) {
            this.newValue = syncSetting2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamSelectiveSyncSettingsChangedDetails teamSelectiveSyncSettingsChangedDetails;
        SyncSetting syncSetting;
        SyncSetting syncSetting2;
        SyncSetting syncSetting3;
        SyncSetting syncSetting4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((syncSetting = this.previousValue) == (syncSetting2 = (teamSelectiveSyncSettingsChangedDetails = (TeamSelectiveSyncSettingsChangedDetails) obj).previousValue) || syncSetting.equals(syncSetting2)) && ((syncSetting3 = this.newValue) == (syncSetting4 = teamSelectiveSyncSettingsChangedDetails.newValue) || syncSetting3.equals(syncSetting4));
        }
        return true;
    }

    public SyncSetting getNewValue() {
        return this.newValue;
    }

    public SyncSetting getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
