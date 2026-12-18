package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.PropertyGroup;
import com.dropbox.core.v2.files.CommitInfo;
import com.dropbox.core.v2.files.WriteMode;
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
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UploadArg extends CommitInfo {
    protected final String contentHash;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends CommitInfo.Builder {
        protected String contentHash;

        public Builder(String str) {
            super(str);
            this.contentHash = null;
        }

        @Override // com.dropbox.core.v2.files.CommitInfo.Builder
        public UploadArg build() {
            return new UploadArg(this.path, this.mode, this.autorename, this.clientModified, this.mute, this.propertyGroups, this.strictConflict, this.contentHash);
        }

        @Override // com.dropbox.core.v2.files.CommitInfo.Builder
        public Builder withAutorename(Boolean bool) {
            super.withAutorename(bool);
            return this;
        }

        @Override // com.dropbox.core.v2.files.CommitInfo.Builder
        public Builder withClientModified(Date date) {
            super.withClientModified(date);
            return this;
        }

        public Builder withContentHash(String str) {
            String str2;
            if (str != null) {
                if (str.length() >= 64) {
                    str2 = str.length() > 64 ? "String 'contentHash' is longer than 64" : "String 'contentHash' is shorter than 64";
                }
                jk.m6316(str2);
                return null;
            }
            this.contentHash = str;
            return this;
        }

        @Override // com.dropbox.core.v2.files.CommitInfo.Builder
        public Builder withMode(WriteMode writeMode) {
            super.withMode(writeMode);
            return this;
        }

        @Override // com.dropbox.core.v2.files.CommitInfo.Builder
        public Builder withMute(Boolean bool) {
            super.withMute(bool);
            return this;
        }

        @Override // com.dropbox.core.v2.files.CommitInfo.Builder
        public /* bridge */ /* synthetic */ CommitInfo.Builder withPropertyGroups(List list) {
            return withPropertyGroups((List<PropertyGroup>) list);
        }

        @Override // com.dropbox.core.v2.files.CommitInfo.Builder
        public Builder withPropertyGroups(List<PropertyGroup> list) {
            super.withPropertyGroups(list);
            return this;
        }

        @Override // com.dropbox.core.v2.files.CommitInfo.Builder
        public Builder withStrictConflict(Boolean bool) {
            super.withStrictConflict(bool);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UploadArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UploadArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                WriteMode writeMode = WriteMode.ADD;
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                Date date = null;
                List list = null;
                String str3 = null;
                WriteMode writeMode2 = writeMode;
                Boolean bool2 = bool;
                Boolean bool3 = bool2;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("mode".equals(mo4081)) {
                        writeMode2 = WriteMode.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("autorename".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("client_modified".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("mute".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("property_groups".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(PropertyGroup.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("strict_conflict".equals(mo4081)) {
                        bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("content_hash".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    UploadArg uploadArg = new UploadArg(str2, writeMode2, bool2.booleanValue(), date, bool.booleanValue(), list, bool3.booleanValue(), str3);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(uploadArg, uploadArg.toStringMultiline());
                    return uploadArg;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UploadArg uploadArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) uploadArg.path, w51Var);
            w51Var.mo5803("mode");
            WriteMode.Serializer.INSTANCE.serialize(uploadArg.mode, w51Var);
            w51Var.mo5803("autorename");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(uploadArg.autorename), w51Var);
            if (uploadArg.clientModified != null) {
                vs1.m9740("client_modified", w51Var).serialize((StoneSerializer) uploadArg.clientModified, w51Var);
            }
            w51Var.mo5803("mute");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(uploadArg.mute), w51Var);
            if (uploadArg.propertyGroups != null) {
                w51Var.mo5803("property_groups");
                StoneSerializers.nullable(StoneSerializers.list(PropertyGroup.Serializer.INSTANCE)).serialize((StoneSerializer) uploadArg.propertyGroups, w51Var);
            }
            w51Var.mo5803("strict_conflict");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(uploadArg.strictConflict), w51Var);
            if (uploadArg.contentHash != null) {
                zw1.m10447("content_hash", w51Var).serialize((StoneSerializer) uploadArg.contentHash, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UploadArg(String str) {
        this(str, WriteMode.ADD, false, null, false, null, false, null);
    }

    public UploadArg(String str, WriteMode writeMode, boolean z, Date date, boolean z2, List<PropertyGroup> list, boolean z3, String str2) {
        super(str, writeMode, z, date, z2, list, z3);
        if (str2 != null) {
            if (str2.length() < 64) {
                jk.m6316("String 'contentHash' is shorter than 64");
                throw null;
            }
            if (str2.length() > 64) {
                jk.m6316("String 'contentHash' is longer than 64");
                throw null;
            }
        }
        this.contentHash = str2;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public boolean equals(Object obj) {
        UploadArg uploadArg;
        String str;
        String str2;
        WriteMode writeMode;
        WriteMode writeMode2;
        Date date;
        Date date2;
        List<PropertyGroup> list;
        List<PropertyGroup> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.path) == (str2 = (uploadArg = (UploadArg) obj).path) || str.equals(str2)) && (((writeMode = this.mode) == (writeMode2 = uploadArg.mode) || writeMode.equals(writeMode2)) && this.autorename == uploadArg.autorename && (((date = this.clientModified) == (date2 = uploadArg.clientModified) || (date != null && date.equals(date2))) && this.mute == uploadArg.mute && (((list = this.propertyGroups) == (list2 = uploadArg.propertyGroups) || (list != null && list.equals(list2))) && this.strictConflict == uploadArg.strictConflict))))) {
            String str3 = this.contentHash;
            String str4 = uploadArg.contentHash;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public boolean getAutorename() {
        return this.autorename;
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public Date getClientModified() {
        return this.clientModified;
    }

    public String getContentHash() {
        return this.contentHash;
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public WriteMode getMode() {
        return this.mode;
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public boolean getMute() {
        return this.mute;
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public String getPath() {
        return this.path;
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public List<PropertyGroup> getPropertyGroups() {
        return this.propertyGroups;
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public boolean getStrictConflict() {
        return this.strictConflict;
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.contentHash});
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.files.CommitInfo
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
