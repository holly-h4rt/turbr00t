package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FileRequestDeadline {
    protected final String allowLateUploads;
    protected final Date deadline;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected Date deadline = null;
        protected String allowLateUploads = null;

        public FileRequestDeadline build() {
            return new FileRequestDeadline(this.deadline, this.allowLateUploads);
        }

        public Builder withAllowLateUploads(String str) {
            this.allowLateUploads = str;
            return this;
        }

        public Builder withDeadline(Date date) {
            this.deadline = LangUtil.truncateMillis(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileRequestDeadline> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileRequestDeadline deserialize(f61 f61Var, boolean z) {
            String str;
            Date date = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            String str2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("deadline".equals(mo4081)) {
                    date = (Date) vs1.m9743(f61Var);
                } else if ("allow_late_uploads".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            FileRequestDeadline fileRequestDeadline = new FileRequestDeadline(date, str2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(fileRequestDeadline, fileRequestDeadline.toStringMultiline());
            return fileRequestDeadline;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileRequestDeadline fileRequestDeadline, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (fileRequestDeadline.deadline != null) {
                vs1.m9740("deadline", w51Var).serialize((StoneSerializer) fileRequestDeadline.deadline, w51Var);
            }
            if (fileRequestDeadline.allowLateUploads != null) {
                zw1.m10447("allow_late_uploads", w51Var).serialize((StoneSerializer) fileRequestDeadline.allowLateUploads, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileRequestDeadline() {
        this(null, null);
    }

    public FileRequestDeadline(Date date, String str) {
        this.deadline = LangUtil.truncateMillis(date);
        this.allowLateUploads = str;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        FileRequestDeadline fileRequestDeadline;
        Date date;
        Date date2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((date = this.deadline) == (date2 = (fileRequestDeadline = (FileRequestDeadline) obj).deadline) || (date != null && date.equals(date2)))) {
            String str = this.allowLateUploads;
            String str2 = fileRequestDeadline.allowLateUploads;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String getAllowLateUploads() {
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
