package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
public class RansomwareRestoreProcessCompletedDetails {
    protected final long restoredFilesCount;
    protected final long restoredFilesFailedCount;
    protected final String status;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<RansomwareRestoreProcessCompletedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RansomwareRestoreProcessCompletedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                String str2 = null;
                Long l2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("status".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("restored_files_count".equals(mo4081)) {
                        l = StoneSerializers.int64().deserialize(f61Var);
                    } else if ("restored_files_failed_count".equals(mo4081)) {
                        l2 = StoneSerializers.int64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"status\" missing.";
                } else if (l == null) {
                    m5288 = "Required field \"restored_files_count\" missing.";
                } else {
                    if (l2 != null) {
                        RansomwareRestoreProcessCompletedDetails ransomwareRestoreProcessCompletedDetails = new RansomwareRestoreProcessCompletedDetails(str2, l.longValue(), l2.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(ransomwareRestoreProcessCompletedDetails, ransomwareRestoreProcessCompletedDetails.toStringMultiline());
                        return ransomwareRestoreProcessCompletedDetails;
                    }
                    m5288 = "Required field \"restored_files_failed_count\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RansomwareRestoreProcessCompletedDetails ransomwareRestoreProcessCompletedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("status");
            StoneSerializers.string().serialize((StoneSerializer<String>) ransomwareRestoreProcessCompletedDetails.status, w51Var);
            w51Var.mo5803("restored_files_count");
            StoneSerializers.int64().serialize((StoneSerializer<Long>) Long.valueOf(ransomwareRestoreProcessCompletedDetails.restoredFilesCount), w51Var);
            w51Var.mo5803("restored_files_failed_count");
            StoneSerializers.int64().serialize((StoneSerializer<Long>) Long.valueOf(ransomwareRestoreProcessCompletedDetails.restoredFilesFailedCount), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RansomwareRestoreProcessCompletedDetails(String str, long j, long j2) {
        if (str == null) {
            jk.m6316("Required value for 'status' is null");
            throw null;
        }
        this.status = str;
        this.restoredFilesCount = j;
        this.restoredFilesFailedCount = j2;
    }

    public boolean equals(Object obj) {
        RansomwareRestoreProcessCompletedDetails ransomwareRestoreProcessCompletedDetails;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.status) == (str2 = (ransomwareRestoreProcessCompletedDetails = (RansomwareRestoreProcessCompletedDetails) obj).status) || str.equals(str2)) && this.restoredFilesCount == ransomwareRestoreProcessCompletedDetails.restoredFilesCount && this.restoredFilesFailedCount == ransomwareRestoreProcessCompletedDetails.restoredFilesFailedCount;
        }
        return true;
    }

    public long getRestoredFilesCount() {
        return this.restoredFilesCount;
    }

    public long getRestoredFilesFailedCount() {
        return this.restoredFilesFailedCount;
    }

    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.status, Long.valueOf(this.restoredFilesCount), Long.valueOf(this.restoredFilesFailedCount)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
