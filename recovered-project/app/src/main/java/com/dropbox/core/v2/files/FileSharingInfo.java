package com.dropbox.core.v2.files;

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
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FileSharingInfo extends SharingInfo {
    protected final String modifiedBy;
    protected final String parentSharedFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<FileSharingInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileSharingInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileSharingInfo fileSharingInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("read_only".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("parent_shared_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("modified_by".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (bool == null) {
                    m5288 = "Required field \"read_only\" missing.";
                } else {
                    if (str2 != null) {
                        fileSharingInfo = new FileSharingInfo(bool.booleanValue(), str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fileSharingInfo, fileSharingInfo.toStringMultiline());
                        return fileSharingInfo;
                    }
                    m5288 = "Required field \"parent_shared_folder_id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileSharingInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileSharingInfo fileSharingInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("read_only");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(fileSharingInfo.readOnly), w51Var);
            w51Var.mo5803("parent_shared_folder_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) fileSharingInfo.parentSharedFolderId, w51Var);
            if (fileSharingInfo.modifiedBy != null) {
                zw1.m10447("modified_by", w51Var).serialize((StoneSerializer) fileSharingInfo.modifiedBy, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileSharingInfo(boolean z, String str) {
        this(z, str, null);
    }

    public FileSharingInfo(boolean z, String str, String str2) {
        super(z);
        if (str == null) {
            jk.m6316("Required value for 'parentSharedFolderId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            jk.m6316("String 'parentSharedFolderId' does not match pattern");
            throw null;
        }
        this.parentSharedFolderId = str;
        if (str2 != null) {
            if (str2.length() < 40) {
                jk.m6316("String 'modifiedBy' is shorter than 40");
                throw null;
            }
            if (str2.length() > 40) {
                jk.m6316("String 'modifiedBy' is longer than 40");
                throw null;
            }
        }
        this.modifiedBy = str2;
    }

    @Override // com.dropbox.core.v2.files.SharingInfo
    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            FileSharingInfo fileSharingInfo = (FileSharingInfo) obj;
            if (this.readOnly == fileSharingInfo.readOnly && ((str = this.parentSharedFolderId) == (str2 = fileSharingInfo.parentSharedFolderId) || str.equals(str2))) {
                String str3 = this.modifiedBy;
                String str4 = fileSharingInfo.modifiedBy;
                if (str3 == str4) {
                    return true;
                }
                if (str3 != null && str3.equals(str4)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getModifiedBy() {
        return this.modifiedBy;
    }

    public String getParentSharedFolderId() {
        return this.parentSharedFolderId;
    }

    @Override // com.dropbox.core.v2.files.SharingInfo
    public boolean getReadOnly() {
        return this.readOnly;
    }

    @Override // com.dropbox.core.v2.files.SharingInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.parentSharedFolderId, this.modifiedBy});
    }

    @Override // com.dropbox.core.v2.files.SharingInfo
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.files.SharingInfo
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
