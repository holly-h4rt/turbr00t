package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DesktopDeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.ExternalDriveBackupStatus;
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
public class ExternalDriveBackupStatusChangedDetails {
    protected final DesktopDeviceSessionLogInfo desktopDeviceSessionInfo;
    protected final ExternalDriveBackupStatus newValue;
    protected final ExternalDriveBackupStatus previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ExternalDriveBackupStatusChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ExternalDriveBackupStatusChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ExternalDriveBackupStatusChangedDetails externalDriveBackupStatusChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo = null;
                ExternalDriveBackupStatus externalDriveBackupStatus = null;
                ExternalDriveBackupStatus externalDriveBackupStatus2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("desktop_device_session_info".equals(mo4081)) {
                        desktopDeviceSessionLogInfo = DesktopDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        externalDriveBackupStatus = ExternalDriveBackupStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        externalDriveBackupStatus2 = ExternalDriveBackupStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (desktopDeviceSessionLogInfo == null) {
                    m5288 = "Required field \"desktop_device_session_info\" missing.";
                } else if (externalDriveBackupStatus == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (externalDriveBackupStatus2 != null) {
                        externalDriveBackupStatusChangedDetails = new ExternalDriveBackupStatusChangedDetails(desktopDeviceSessionLogInfo, externalDriveBackupStatus, externalDriveBackupStatus2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(externalDriveBackupStatusChangedDetails, externalDriveBackupStatusChangedDetails.toStringMultiline());
                        return externalDriveBackupStatusChangedDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return externalDriveBackupStatusChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ExternalDriveBackupStatusChangedDetails externalDriveBackupStatusChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("desktop_device_session_info");
            DesktopDeviceSessionLogInfo.Serializer.INSTANCE.serialize((DesktopDeviceSessionLogInfo.Serializer) externalDriveBackupStatusChangedDetails.desktopDeviceSessionInfo, w51Var);
            w51Var.mo5803("previous_value");
            ExternalDriveBackupStatus.Serializer serializer = ExternalDriveBackupStatus.Serializer.INSTANCE;
            serializer.serialize(externalDriveBackupStatusChangedDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(externalDriveBackupStatusChangedDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ExternalDriveBackupStatusChangedDetails(DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo, ExternalDriveBackupStatus externalDriveBackupStatus, ExternalDriveBackupStatus externalDriveBackupStatus2) {
        if (desktopDeviceSessionLogInfo == null) {
            jk.m6316("Required value for 'desktopDeviceSessionInfo' is null");
            throw null;
        }
        this.desktopDeviceSessionInfo = desktopDeviceSessionLogInfo;
        if (externalDriveBackupStatus == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = externalDriveBackupStatus;
        if (externalDriveBackupStatus2 != null) {
            this.newValue = externalDriveBackupStatus2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ExternalDriveBackupStatusChangedDetails externalDriveBackupStatusChangedDetails;
        DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo;
        DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo2;
        ExternalDriveBackupStatus externalDriveBackupStatus;
        ExternalDriveBackupStatus externalDriveBackupStatus2;
        ExternalDriveBackupStatus externalDriveBackupStatus3;
        ExternalDriveBackupStatus externalDriveBackupStatus4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((desktopDeviceSessionLogInfo = this.desktopDeviceSessionInfo) == (desktopDeviceSessionLogInfo2 = (externalDriveBackupStatusChangedDetails = (ExternalDriveBackupStatusChangedDetails) obj).desktopDeviceSessionInfo) || desktopDeviceSessionLogInfo.equals(desktopDeviceSessionLogInfo2)) && (((externalDriveBackupStatus = this.previousValue) == (externalDriveBackupStatus2 = externalDriveBackupStatusChangedDetails.previousValue) || externalDriveBackupStatus.equals(externalDriveBackupStatus2)) && ((externalDriveBackupStatus3 = this.newValue) == (externalDriveBackupStatus4 = externalDriveBackupStatusChangedDetails.newValue) || externalDriveBackupStatus3.equals(externalDriveBackupStatus4)));
        }
        return true;
    }

    public DesktopDeviceSessionLogInfo getDesktopDeviceSessionInfo() {
        return this.desktopDeviceSessionInfo;
    }

    public ExternalDriveBackupStatus getNewValue() {
        return this.newValue;
    }

    public ExternalDriveBackupStatus getPreviousValue() {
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
