package com.dropbox.core.v2.filerequests;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.filerequests.GracePeriod;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FileRequestDeadline {
    protected final GracePeriod allowLateUploads;
    protected final Date deadline;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<FileRequestDeadline> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileRequestDeadline deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileRequestDeadline fileRequestDeadline = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Date date = null;
                GracePeriod gracePeriod = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("deadline".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("allow_late_uploads".equals(mo4081)) {
                        gracePeriod = (GracePeriod) StoneSerializers.nullable(GracePeriod.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (date != null) {
                    fileRequestDeadline = new FileRequestDeadline(date, gracePeriod);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(fileRequestDeadline, fileRequestDeadline.toStringMultiline());
                    return fileRequestDeadline;
                }
                m5288 = "Required field \"deadline\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileRequestDeadline;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileRequestDeadline fileRequestDeadline, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("deadline");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) fileRequestDeadline.deadline, w51Var);
            if (fileRequestDeadline.allowLateUploads != null) {
                w51Var.mo5803("allow_late_uploads");
                StoneSerializers.nullable(GracePeriod.Serializer.INSTANCE).serialize((StoneSerializer) fileRequestDeadline.allowLateUploads, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileRequestDeadline(Date date) {
        this(date, null);
    }

    public FileRequestDeadline(Date date, GracePeriod gracePeriod) {
        if (date == null) {
            jk.m6316("Required value for 'deadline' is null");
            throw null;
        }
        this.deadline = LangUtil.truncateMillis(date);
        this.allowLateUploads = gracePeriod;
    }

    public boolean equals(Object obj) {
        FileRequestDeadline fileRequestDeadline;
        Date date;
        Date date2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((date = this.deadline) == (date2 = (fileRequestDeadline = (FileRequestDeadline) obj).deadline) || date.equals(date2))) {
            GracePeriod gracePeriod = this.allowLateUploads;
            GracePeriod gracePeriod2 = fileRequestDeadline.allowLateUploads;
            if (gracePeriod == gracePeriod2) {
                return true;
            }
            if (gracePeriod != null && gracePeriod.equals(gracePeriod2)) {
                return true;
            }
        }
        return false;
    }

    public GracePeriod getAllowLateUploads() {
        return this.allowLateUploads;
    }

    public Date getDeadline() {
        return this.deadline;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.deadline, this.allowLateUploads});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
