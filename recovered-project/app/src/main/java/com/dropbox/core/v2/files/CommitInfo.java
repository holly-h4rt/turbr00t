package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.fileproperties.PropertyGroup;
import com.dropbox.core.v2.files.WriteMode;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CommitInfo {
    protected final boolean autorename;
    protected final Date clientModified;
    protected final WriteMode mode;
    protected final boolean mute;
    protected final String path;
    protected final List<PropertyGroup> propertyGroups;
    protected final boolean strictConflict;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected boolean autorename;
        protected Date clientModified;
        protected WriteMode mode;
        protected boolean mute;
        protected final String path;
        protected List<PropertyGroup> propertyGroups;
        protected boolean strictConflict;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'path' is null");
                throw null;
            }
            if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
                jk.m6316("String 'path' does not match pattern");
                throw null;
            }
            this.path = str;
            this.mode = WriteMode.ADD;
            this.autorename = false;
            this.clientModified = null;
            this.mute = false;
            this.propertyGroups = null;
            this.strictConflict = false;
        }

        public CommitInfo build() {
            return new CommitInfo(this.path, this.mode, this.autorename, this.clientModified, this.mute, this.propertyGroups, this.strictConflict);
        }

        public Builder withAutorename(Boolean bool) {
            this.autorename = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withClientModified(Date date) {
            this.clientModified = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withMode(WriteMode writeMode) {
            if (writeMode == null) {
                writeMode = WriteMode.ADD;
            }
            this.mode = writeMode;
            return this;
        }

        public Builder withMute(Boolean bool) {
            this.mute = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withPropertyGroups(List<PropertyGroup> list) {
            if (list != null) {
                Iterator<PropertyGroup> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'propertyGroups' is null");
                        return null;
                    }
                }
            }
            this.propertyGroups = list;
            return this;
        }

        public Builder withStrictConflict(Boolean bool) {
            this.strictConflict = bool != null ? bool.booleanValue() : false;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<CommitInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public CommitInfo deserialize(f61 f61Var, boolean z) {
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
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    CommitInfo commitInfo = new CommitInfo(str2, writeMode2, bool2.booleanValue(), date, bool.booleanValue(), list, bool3.booleanValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(commitInfo, commitInfo.toStringMultiline());
                    return commitInfo;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(CommitInfo commitInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) commitInfo.path, w51Var);
            w51Var.mo5803("mode");
            WriteMode.Serializer.INSTANCE.serialize(commitInfo.mode, w51Var);
            w51Var.mo5803("autorename");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(commitInfo.autorename), w51Var);
            if (commitInfo.clientModified != null) {
                vs1.m9740("client_modified", w51Var).serialize((StoneSerializer) commitInfo.clientModified, w51Var);
            }
            w51Var.mo5803("mute");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(commitInfo.mute), w51Var);
            if (commitInfo.propertyGroups != null) {
                w51Var.mo5803("property_groups");
                StoneSerializers.nullable(StoneSerializers.list(PropertyGroup.Serializer.INSTANCE)).serialize((StoneSerializer) commitInfo.propertyGroups, w51Var);
            }
            w51Var.mo5803("strict_conflict");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(commitInfo.strictConflict), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public CommitInfo(String str) {
        this(str, WriteMode.ADD, false, null, false, null, false);
    }

    public CommitInfo(String str, WriteMode writeMode, boolean z, Date date, boolean z2, List<PropertyGroup> list, boolean z3) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (writeMode == null) {
            jk.m6316("Required value for 'mode' is null");
            throw null;
        }
        this.mode = writeMode;
        this.autorename = z;
        this.clientModified = LangUtil.truncateMillis(date);
        this.mute = z2;
        if (list != null) {
            Iterator<PropertyGroup> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'propertyGroups' is null");
                    throw null;
                }
            }
        }
        this.propertyGroups = list;
        this.strictConflict = z3;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        CommitInfo commitInfo;
        String str;
        String str2;
        WriteMode writeMode;
        WriteMode writeMode2;
        Date date;
        Date date2;
        List<PropertyGroup> list;
        List<PropertyGroup> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (commitInfo = (CommitInfo) obj).path) || str.equals(str2)) && (((writeMode = this.mode) == (writeMode2 = commitInfo.mode) || writeMode.equals(writeMode2)) && this.autorename == commitInfo.autorename && (((date = this.clientModified) == (date2 = commitInfo.clientModified) || (date != null && date.equals(date2))) && this.mute == commitInfo.mute && (((list = this.propertyGroups) == (list2 = commitInfo.propertyGroups) || (list != null && list.equals(list2))) && this.strictConflict == commitInfo.strictConflict)));
        }
        return true;
    }

    public boolean getAutorename() {
        return this.autorename;
    }

    public Date getClientModified() {
        return this.clientModified;
    }

    public WriteMode getMode() {
        return this.mode;
    }

    public boolean getMute() {
        return this.mute;
    }

    public String getPath() {
        return this.path;
    }

    public List<PropertyGroup> getPropertyGroups() {
        return this.propertyGroups;
    }

    public boolean getStrictConflict() {
        return this.strictConflict;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.mode, Boolean.valueOf(this.autorename), this.clientModified, Boolean.valueOf(this.mute), this.propertyGroups, Boolean.valueOf(this.strictConflict)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
