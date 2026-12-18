package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FileLockMetadata {
    protected final Date created;
    protected final Boolean isLockholder;
    protected final String lockholderAccountId;
    protected final String lockholderName;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected Boolean isLockholder = null;
        protected String lockholderName = null;
        protected String lockholderAccountId = null;
        protected Date created = null;

        public FileLockMetadata build() {
            return new FileLockMetadata(this.isLockholder, this.lockholderName, this.lockholderAccountId, this.created);
        }

        public Builder withCreated(Date date) {
            this.created = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withIsLockholder(Boolean bool) {
            this.isLockholder = bool;
            return this;
        }

        public Builder withLockholderAccountId(String str) {
            String str2;
            if (str != null) {
                if (str.length() >= 40) {
                    str2 = str.length() > 40 ? "String 'lockholderAccountId' is longer than 40" : "String 'lockholderAccountId' is shorter than 40";
                }
                jk.m6316(str2);
                return null;
            }
            this.lockholderAccountId = str;
            return this;
        }

        public Builder withLockholderName(String str) {
            this.lockholderName = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<FileLockMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileLockMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            Boolean bool = null;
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
            String str3 = null;
            Date date = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("is_lockholder".equals(mo4081)) {
                    bool = (Boolean) zw1.m10456(f61Var);
                } else if ("lockholder_name".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("lockholder_account_id".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else if ("created".equals(mo4081)) {
                    date = (Date) vs1.m9743(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            FileLockMetadata fileLockMetadata = new FileLockMetadata(bool, str2, str3, date);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(fileLockMetadata, fileLockMetadata.toStringMultiline());
            return fileLockMetadata;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileLockMetadata fileLockMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (fileLockMetadata.isLockholder != null) {
                zw1.m10453("is_lockholder", w51Var).serialize((StoneSerializer) fileLockMetadata.isLockholder, w51Var);
            }
            if (fileLockMetadata.lockholderName != null) {
                zw1.m10447("lockholder_name", w51Var).serialize((StoneSerializer) fileLockMetadata.lockholderName, w51Var);
            }
            if (fileLockMetadata.lockholderAccountId != null) {
                zw1.m10447("lockholder_account_id", w51Var).serialize((StoneSerializer) fileLockMetadata.lockholderAccountId, w51Var);
            }
            if (fileLockMetadata.created != null) {
                vs1.m9740("created", w51Var).serialize((StoneSerializer) fileLockMetadata.created, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileLockMetadata() {
        this(null, null, null, null);
    }

    public FileLockMetadata(Boolean bool, String str, String str2, Date date) {
        this.isLockholder = bool;
        this.lockholderName = str;
        if (str2 != null) {
            if (str2.length() < 40) {
                jk.m6316("String 'lockholderAccountId' is shorter than 40");
                throw null;
            }
            if (str2.length() > 40) {
                jk.m6316("String 'lockholderAccountId' is longer than 40");
                throw null;
            }
        }
        this.lockholderAccountId = str2;
        this.created = LangUtil.truncateMillis(date);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        FileLockMetadata fileLockMetadata;
        Boolean bool;
        Boolean bool2;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((bool = this.isLockholder) == (bool2 = (fileLockMetadata = (FileLockMetadata) obj).isLockholder) || (bool != null && bool.equals(bool2))) && (((str = this.lockholderName) == (str2 = fileLockMetadata.lockholderName) || (str != null && str.equals(str2))) && ((str3 = this.lockholderAccountId) == (str4 = fileLockMetadata.lockholderAccountId) || (str3 != null && str3.equals(str4)))))) {
            Date date = this.created;
            Date date2 = fileLockMetadata.created;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public Date getCreated() {
        return this.created;
    }

    public Boolean getIsLockholder() {
        return this.isLockholder;
    }

    public String getLockholderAccountId() {
        return this.lockholderAccountId;
    }

    public String getLockholderName() {
        return this.lockholderName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.isLockholder, this.lockholderName, this.lockholderAccountId, this.created});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
