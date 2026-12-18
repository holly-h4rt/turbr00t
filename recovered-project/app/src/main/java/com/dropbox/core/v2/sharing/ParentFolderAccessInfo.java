package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.MemberPermission;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ParentFolderAccessInfo {
    protected final String folderName;
    protected final String path;
    protected final List<MemberPermission> permissions;
    protected final String sharedFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ParentFolderAccessInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ParentFolderAccessInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ParentFolderAccessInfo parentFolderAccessInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                List list = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("folder_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("shared_folder_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("permissions".equals(mo4081)) {
                        list = (List) StoneSerializers.list(MemberPermission.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("path".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"folder_name\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"shared_folder_id\" missing.";
                } else if (list == null) {
                    m5288 = "Required field \"permissions\" missing.";
                } else {
                    if (str4 != null) {
                        parentFolderAccessInfo = new ParentFolderAccessInfo(str2, str3, list, str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(parentFolderAccessInfo, parentFolderAccessInfo.toStringMultiline());
                        return parentFolderAccessInfo;
                    }
                    m5288 = "Required field \"path\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return parentFolderAccessInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ParentFolderAccessInfo parentFolderAccessInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("folder_name");
            zw1.m10459(StoneSerializers.string(), parentFolderAccessInfo.folderName, w51Var, "shared_folder_id").serialize((StoneSerializer) parentFolderAccessInfo.sharedFolderId, w51Var);
            w51Var.mo5803("permissions");
            StoneSerializers.list(MemberPermission.Serializer.INSTANCE).serialize((StoneSerializer) parentFolderAccessInfo.permissions, w51Var);
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) parentFolderAccessInfo.path, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ParentFolderAccessInfo(String str, String str2, List<MemberPermission> list, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'folderName' is null");
            throw null;
        }
        this.folderName = str;
        if (str2 == null) {
            jk.m6316("Required value for 'sharedFolderId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str2)) {
            jk.m6316("String 'sharedFolderId' does not match pattern");
            throw null;
        }
        this.sharedFolderId = str2;
        if (list == null) {
            jk.m6316("Required value for 'permissions' is null");
            throw null;
        }
        Iterator<MemberPermission> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'permissions' is null");
                throw null;
            }
        }
        this.permissions = list;
        if (str3 != null) {
            this.path = str3;
        } else {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ParentFolderAccessInfo parentFolderAccessInfo;
        String str;
        String str2;
        String str3;
        String str4;
        List<MemberPermission> list;
        List<MemberPermission> list2;
        String str5;
        String str6;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.folderName) == (str2 = (parentFolderAccessInfo = (ParentFolderAccessInfo) obj).folderName) || str.equals(str2)) && (((str3 = this.sharedFolderId) == (str4 = parentFolderAccessInfo.sharedFolderId) || str3.equals(str4)) && (((list = this.permissions) == (list2 = parentFolderAccessInfo.permissions) || list.equals(list2)) && ((str5 = this.path) == (str6 = parentFolderAccessInfo.path) || str5.equals(str6))));
        }
        return true;
    }

    public String getFolderName() {
        return this.folderName;
    }

    public String getPath() {
        return this.path;
    }

    public List<MemberPermission> getPermissions() {
        return this.permissions;
    }

    public String getSharedFolderId() {
        return this.sharedFolderId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.folderName, this.sharedFolderId, this.permissions, this.path});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
