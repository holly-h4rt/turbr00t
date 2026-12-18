package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DesktopDeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.ExternalDriveBackupEligibilityStatus;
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
public class ExternalDriveBackupEligibilityStatusCheckedDetails {
    protected final DesktopDeviceSessionLogInfo desktopDeviceSessionInfo;
    protected final long numberOfExternalDriveBackup;
    protected final ExternalDriveBackupEligibilityStatus status;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ExternalDriveBackupEligibilityStatusCheckedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ExternalDriveBackupEligibilityStatusCheckedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ExternalDriveBackupEligibilityStatusCheckedDetails externalDriveBackupEligibilityStatusCheckedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo = null;
                ExternalDriveBackupEligibilityStatus externalDriveBackupEligibilityStatus = null;
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("desktop_device_session_info".equals(mo4081)) {
                        desktopDeviceSessionLogInfo = DesktopDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("status".equals(mo4081)) {
                        externalDriveBackupEligibilityStatus = ExternalDriveBackupEligibilityStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("number_of_external_drive_backup".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (desktopDeviceSessionLogInfo == null) {
                    m5288 = "Required field \"desktop_device_session_info\" missing.";
                } else if (externalDriveBackupEligibilityStatus == null) {
                    m5288 = "Required field \"status\" missing.";
                } else {
                    if (l != null) {
                        externalDriveBackupEligibilityStatusCheckedDetails = new ExternalDriveBackupEligibilityStatusCheckedDetails(desktopDeviceSessionLogInfo, externalDriveBackupEligibilityStatus, l.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(externalDriveBackupEligibilityStatusCheckedDetails, externalDriveBackupEligibilityStatusCheckedDetails.toStringMultiline());
                        return externalDriveBackupEligibilityStatusCheckedDetails;
                    }
                    m5288 = "Required field \"number_of_external_drive_backup\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return externalDriveBackupEligibilityStatusCheckedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ExternalDriveBackupEligibilityStatusCheckedDetails externalDriveBackupEligibilityStatusCheckedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("desktop_device_session_info");
            DesktopDeviceSessionLogInfo.Serializer.INSTANCE.serialize((DesktopDeviceSessionLogInfo.Serializer) externalDriveBackupEligibilityStatusCheckedDetails.desktopDeviceSessionInfo, w51Var);
            w51Var.mo5803("status");
            ExternalDriveBackupEligibilityStatus.Serializer.INSTANCE.serialize(externalDriveBackupEligibilityStatusCheckedDetails.status, w51Var);
            w51Var.mo5803("number_of_external_drive_backup");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(externalDriveBackupEligibilityStatusCheckedDetails.numberOfExternalDriveBackup), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ExternalDriveBackupEligibilityStatusCheckedDetails(DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo, ExternalDriveBackupEligibilityStatus externalDriveBackupEligibilityStatus, long j) {
        if (desktopDeviceSessionLogInfo == null) {
            jk.m6316("Required value for 'desktopDeviceSessionInfo' is null");
            throw null;
        }
        this.desktopDeviceSessionInfo = desktopDeviceSessionLogInfo;
        if (externalDriveBackupEligibilityStatus == null) {
            jk.m6316("Required value for 'status' is null");
            throw null;
        }
        this.status = externalDriveBackupEligibilityStatus;
        this.numberOfExternalDriveBackup = j;
    }

    public boolean equals(Object obj) {
        ExternalDriveBackupEligibilityStatusCheckedDetails externalDriveBackupEligibilityStatusCheckedDetails;
        DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo;
        DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo2;
        ExternalDriveBackupEligibilityStatus externalDriveBackupEligibilityStatus;
        ExternalDriveBackupEligibilityStatus externalDriveBackupEligibilityStatus2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((desktopDeviceSessionLogInfo = this.desktopDeviceSessionInfo) == (desktopDeviceSessionLogInfo2 = (externalDriveBackupEligibilityStatusCheckedDetails = (ExternalDriveBackupEligibilityStatusCheckedDetails) obj).desktopDeviceSessionInfo) || desktopDeviceSessionLogInfo.equals(desktopDeviceSessionLogInfo2)) && (((externalDriveBackupEligibilityStatus = this.status) == (externalDriveBackupEligibilityStatus2 = externalDriveBackupEligibilityStatusCheckedDetails.status) || externalDriveBackupEligibilityStatus.equals(externalDriveBackupEligibilityStatus2)) && this.numberOfExternalDriveBackup == externalDriveBackupEligibilityStatusCheckedDetails.numberOfExternalDriveBackup);
        }
        return true;
    }

    public DesktopDeviceSessionLogInfo getDesktopDeviceSessionInfo() {
        return this.desktopDeviceSessionInfo;
    }

    public long getNumberOfExternalDriveBackup() {
        return this.numberOfExternalDriveBackup;
    }

    public ExternalDriveBackupEligibilityStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.desktopDeviceSessionInfo, this.status, Long.valueOf(this.numberOfExternalDriveBackup)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
