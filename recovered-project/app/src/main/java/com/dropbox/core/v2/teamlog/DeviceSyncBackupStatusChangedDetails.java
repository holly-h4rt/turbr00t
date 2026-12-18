package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.BackupStatus;
import com.dropbox.core.v2.teamlog.DesktopDeviceSessionLogInfo;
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
public class DeviceSyncBackupStatusChangedDetails {
    protected final DesktopDeviceSessionLogInfo desktopDeviceSessionInfo;
    protected final BackupStatus newValue;
    protected final BackupStatus previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DeviceSyncBackupStatusChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeviceSyncBackupStatusChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DeviceSyncBackupStatusChangedDetails deviceSyncBackupStatusChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo = null;
                BackupStatus backupStatus = null;
                BackupStatus backupStatus2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("desktop_device_session_info".equals(mo4081)) {
                        desktopDeviceSessionLogInfo = DesktopDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        backupStatus = BackupStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        backupStatus2 = BackupStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (desktopDeviceSessionLogInfo == null) {
                    m5288 = "Required field \"desktop_device_session_info\" missing.";
                } else if (backupStatus == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (backupStatus2 != null) {
                        deviceSyncBackupStatusChangedDetails = new DeviceSyncBackupStatusChangedDetails(desktopDeviceSessionLogInfo, backupStatus, backupStatus2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(deviceSyncBackupStatusChangedDetails, deviceSyncBackupStatusChangedDetails.toStringMultiline());
                        return deviceSyncBackupStatusChangedDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return deviceSyncBackupStatusChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeviceSyncBackupStatusChangedDetails deviceSyncBackupStatusChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("desktop_device_session_info");
            DesktopDeviceSessionLogInfo.Serializer.INSTANCE.serialize((DesktopDeviceSessionLogInfo.Serializer) deviceSyncBackupStatusChangedDetails.desktopDeviceSessionInfo, w51Var);
            w51Var.mo5803("previous_value");
            BackupStatus.Serializer serializer = BackupStatus.Serializer.INSTANCE;
            serializer.serialize(deviceSyncBackupStatusChangedDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(deviceSyncBackupStatusChangedDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeviceSyncBackupStatusChangedDetails(DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo, BackupStatus backupStatus, BackupStatus backupStatus2) {
        if (desktopDeviceSessionLogInfo == null) {
            jk.m6316("Required value for 'desktopDeviceSessionInfo' is null");
            throw null;
        }
        this.desktopDeviceSessionInfo = desktopDeviceSessionLogInfo;
        if (backupStatus == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = backupStatus;
        if (backupStatus2 != null) {
            this.newValue = backupStatus2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        DeviceSyncBackupStatusChangedDetails deviceSyncBackupStatusChangedDetails;
        DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo;
        DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo2;
        BackupStatus backupStatus;
        BackupStatus backupStatus2;
        BackupStatus backupStatus3;
        BackupStatus backupStatus4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((desktopDeviceSessionLogInfo = this.desktopDeviceSessionInfo) == (desktopDeviceSessionLogInfo2 = (deviceSyncBackupStatusChangedDetails = (DeviceSyncBackupStatusChangedDetails) obj).desktopDeviceSessionInfo) || desktopDeviceSessionLogInfo.equals(desktopDeviceSessionLogInfo2)) && (((backupStatus = this.previousValue) == (backupStatus2 = deviceSyncBackupStatusChangedDetails.previousValue) || backupStatus.equals(backupStatus2)) && ((backupStatus3 = this.newValue) == (backupStatus4 = deviceSyncBackupStatusChangedDetails.newValue) || backupStatus3.equals(backupStatus4)));
        }
        return true;
    }

    public DesktopDeviceSessionLogInfo getDesktopDeviceSessionInfo() {
        return this.desktopDeviceSessionInfo;
    }

    public BackupStatus getNewValue() {
        return this.newValue;
    }

    public BackupStatus getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.desktopDeviceSessionInfo, this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
