package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class RewindFolderDetails {
    protected final Date rewindFolderTargetTsMs;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<RewindFolderDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RewindFolderDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RewindFolderDetails rewindFolderDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("rewind_folder_target_ts_ms", f61Var)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (date != null) {
                    rewindFolderDetails = new RewindFolderDetails(date);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(rewindFolderDetails, rewindFolderDetails.toStringMultiline());
                    return rewindFolderDetails;
                }
                m5288 = "Required field \"rewind_folder_target_ts_ms\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return rewindFolderDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RewindFolderDetails rewindFolderDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("rewind_folder_target_ts_ms");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) rewindFolderDetails.rewindFolderTargetTsMs, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RewindFolderDetails(Date date) {
        if (date != null) {
            this.rewindFolderTargetTsMs = LangUtil.truncateMillis(date);
        } else {
            jk.m6316("Required value for 'rewindFolderTargetTsMs' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        Date date;
        Date date2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((date = this.rewindFolderTargetTsMs) == (date2 = ((RewindFolderDetails) obj).rewindFolderTargetTsMs) || date.equals(date2));
        }
        return true;
    }

    public Date getRewindFolderTargetTsMs() {
        return this.rewindFolderTargetTsMs;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.rewindFolderTargetTsMs});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
