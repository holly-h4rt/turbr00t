package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.ExpectedSharedContentLinkMetadata;
import com.dropbox.core.v2.sharing.FilePermission;
import com.dropbox.core.v2.sharing.FolderPolicy;
import com.dropbox.core.v2.sharing.SharedContentLinkMetadata;
import com.dropbox.core.v2.users.Team;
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
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharedFileMetadata {
    protected final AccessLevel accessType;
    protected final ExpectedSharedContentLinkMetadata expectedLinkMetadata;
    protected final String id;
    protected final SharedContentLinkMetadata linkMetadata;
    protected final String name;
    protected final List<String> ownerDisplayNames;
    protected final Team ownerTeam;
    protected final String parentSharedFolderId;
    protected final String pathDisplay;
    protected final String pathLower;
    protected final List<FilePermission> permissions;
    protected final FolderPolicy policy;
    protected final String previewUrl;
    protected final Date timeInvited;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected AccessLevel accessType;
        protected ExpectedSharedContentLinkMetadata expectedLinkMetadata;
        protected final String id;
        protected SharedContentLinkMetadata linkMetadata;
        protected final String name;
        protected List<String> ownerDisplayNames;
        protected Team ownerTeam;
        protected String parentSharedFolderId;
        protected String pathDisplay;
        protected String pathLower;
        protected List<FilePermission> permissions;
        protected final FolderPolicy policy;
        protected final String previewUrl;
        protected Date timeInvited;

        public Builder(String str, String str2, FolderPolicy folderPolicy, String str3) {
            if (str == null) {
                jk.m6316("Required value for 'id' is null");
                throw null;
            }
            if (str.length() < 4) {
                jk.m6316("String 'id' is shorter than 4");
                throw null;
            }
            if (!Pattern.matches("id:.+", str)) {
                jk.m6316("String 'id' does not match pattern");
                throw null;
            }
            this.id = str;
            if (str2 == null) {
                jk.m6316("Required value for 'name' is null");
                throw null;
            }
            this.name = str2;
            if (folderPolicy == null) {
                jk.m6316("Required value for 'policy' is null");
                throw null;
            }
            this.policy = folderPolicy;
            if (str3 == null) {
                jk.m6316("Required value for 'previewUrl' is null");
                throw null;
            }
            this.previewUrl = str3;
            this.accessType = null;
            this.expectedLinkMetadata = null;
            this.linkMetadata = null;
            this.ownerDisplayNames = null;
            this.ownerTeam = null;
            this.parentSharedFolderId = null;
            this.pathDisplay = null;
            this.pathLower = null;
            this.permissions = null;
            this.timeInvited = null;
        }

        public SharedFileMetadata build() {
            return new SharedFileMetadata(this.id, this.name, this.policy, this.previewUrl, this.accessType, this.expectedLinkMetadata, this.linkMetadata, this.ownerDisplayNames, this.ownerTeam, this.parentSharedFolderId, this.pathDisplay, this.pathLower, this.permissions, this.timeInvited);
        }

        public Builder withAccessType(AccessLevel accessLevel) {
            this.accessType = accessLevel;
            return this;
        }

        public Builder withExpectedLinkMetadata(ExpectedSharedContentLinkMetadata expectedSharedContentLinkMetadata) {
            this.expectedLinkMetadata = expectedSharedContentLinkMetadata;
            return this;
        }

        public Builder withLinkMetadata(SharedContentLinkMetadata sharedContentLinkMetadata) {
            this.linkMetadata = sharedContentLinkMetadata;
            return this;
        }

        public Builder withOwnerDisplayNames(List<String> list) {
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'ownerDisplayNames' is null");
                        return null;
                    }
                }
            }
            this.ownerDisplayNames = list;
            return this;
        }

        public Builder withOwnerTeam(Team team) {
            this.ownerTeam = team;
            return this;
        }

        public Builder withParentSharedFolderId(String str) {
            if (str == null || Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                this.parentSharedFolderId = str;
                return this;
            }
            jk.m6316("String 'parentSharedFolderId' does not match pattern");
            return null;
        }

        public Builder withPathDisplay(String str) {
            this.pathDisplay = str;
            return this;
        }

        public Builder withPathLower(String str) {
            this.pathLower = str;
            return this;
        }

        public Builder withPermissions(List<FilePermission> list) {
            if (list != null) {
                Iterator<FilePermission> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'permissions' is null");
                        return null;
                    }
                }
            }
            this.permissions = list;
            return this;
        }

        public Builder withTimeInvited(Date date) {
            this.timeInvited = LangUtil.truncateMillis(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SharedFileMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedFileMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                FolderPolicy folderPolicy = null;
                String str4 = null;
                AccessLevel accessLevel = null;
                ExpectedSharedContentLinkMetadata expectedSharedContentLinkMetadata = null;
                SharedContentLinkMetadata sharedContentLinkMetadata = null;
                List list = null;
                Team team = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                List list2 = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("policy".equals(mo4081)) {
                        folderPolicy = FolderPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("preview_url".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("access_type".equals(mo4081)) {
                        accessLevel = (AccessLevel) StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("expected_link_metadata".equals(mo4081)) {
                        expectedSharedContentLinkMetadata = (ExpectedSharedContentLinkMetadata) StoneSerializers.nullableStruct(ExpectedSharedContentLinkMetadata.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("link_metadata".equals(mo4081)) {
                        sharedContentLinkMetadata = (SharedContentLinkMetadata) StoneSerializers.nullableStruct(SharedContentLinkMetadata.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("owner_display_names".equals(mo4081)) {
                        list = (List) zw1.m10452(f61Var);
                    } else if ("owner_team".equals(mo4081)) {
                        team = (Team) StoneSerializers.nullableStruct(Team.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("parent_shared_folder_id".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("path_display".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("path_lower".equals(mo4081)) {
                        str7 = (String) zw1.m10448(f61Var);
                    } else if ("permissions".equals(mo4081)) {
                        list2 = (List) StoneSerializers.nullable(StoneSerializers.list(FilePermission.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("time_invited".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (folderPolicy == null) {
                    m5288 = "Required field \"policy\" missing.";
                } else {
                    if (str4 != null) {
                        SharedFileMetadata sharedFileMetadata = new SharedFileMetadata(str2, str3, folderPolicy, str4, accessLevel, expectedSharedContentLinkMetadata, sharedContentLinkMetadata, list, team, str5, str6, str7, list2, date);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(sharedFileMetadata, sharedFileMetadata.toStringMultiline());
                        return sharedFileMetadata;
                    }
                    m5288 = "Required field \"preview_url\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedFileMetadata sharedFileMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            zw1.m10459(StoneSerializers.string(), sharedFileMetadata.id, w51Var, "name").serialize((StoneSerializer) sharedFileMetadata.name, w51Var);
            w51Var.mo5803("policy");
            FolderPolicy.Serializer.INSTANCE.serialize((FolderPolicy.Serializer) sharedFileMetadata.policy, w51Var);
            w51Var.mo5803("preview_url");
            StoneSerializers.string().serialize((StoneSerializer<String>) sharedFileMetadata.previewUrl, w51Var);
            if (sharedFileMetadata.accessType != null) {
                w51Var.mo5803("access_type");
                StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).serialize((StoneSerializer) sharedFileMetadata.accessType, w51Var);
            }
            if (sharedFileMetadata.expectedLinkMetadata != null) {
                w51Var.mo5803("expected_link_metadata");
                StoneSerializers.nullableStruct(ExpectedSharedContentLinkMetadata.Serializer.INSTANCE).serialize((StructSerializer) sharedFileMetadata.expectedLinkMetadata, w51Var);
            }
            if (sharedFileMetadata.linkMetadata != null) {
                w51Var.mo5803("link_metadata");
                StoneSerializers.nullableStruct(SharedContentLinkMetadata.Serializer.INSTANCE).serialize((StructSerializer) sharedFileMetadata.linkMetadata, w51Var);
            }
            if (sharedFileMetadata.ownerDisplayNames != null) {
                zw1.m10454("owner_display_names", w51Var).serialize((StoneSerializer) sharedFileMetadata.ownerDisplayNames, w51Var);
            }
            if (sharedFileMetadata.ownerTeam != null) {
                w51Var.mo5803("owner_team");
                StoneSerializers.nullableStruct(Team.Serializer.INSTANCE).serialize((StructSerializer) sharedFileMetadata.ownerTeam, w51Var);
            }
            if (sharedFileMetadata.parentSharedFolderId != null) {
                zw1.m10447("parent_shared_folder_id", w51Var).serialize((StoneSerializer) sharedFileMetadata.parentSharedFolderId, w51Var);
            }
            if (sharedFileMetadata.pathDisplay != null) {
                zw1.m10447("path_display", w51Var).serialize((StoneSerializer) sharedFileMetadata.pathDisplay, w51Var);
            }
            if (sharedFileMetadata.pathLower != null) {
                zw1.m10447("path_lower", w51Var).serialize((StoneSerializer) sharedFileMetadata.pathLower, w51Var);
            }
            if (sharedFileMetadata.permissions != null) {
                w51Var.mo5803("permissions");
                StoneSerializers.nullable(StoneSerializers.list(FilePermission.Serializer.INSTANCE)).serialize((StoneSerializer) sharedFileMetadata.permissions, w51Var);
            }
            if (sharedFileMetadata.timeInvited != null) {
                vs1.m9740("time_invited", w51Var).serialize((StoneSerializer) sharedFileMetadata.timeInvited, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedFileMetadata(String str, String str2, FolderPolicy folderPolicy, String str3) {
        this(str, str2, folderPolicy, str3, null, null, null, null, null, null, null, null, null, null);
    }

    public SharedFileMetadata(String str, String str2, FolderPolicy folderPolicy, String str3, AccessLevel accessLevel, ExpectedSharedContentLinkMetadata expectedSharedContentLinkMetadata, SharedContentLinkMetadata sharedContentLinkMetadata, List<String> list, Team team, String str4, String str5, String str6, List<FilePermission> list2, Date date) {
        this.accessType = accessLevel;
        if (str == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (str.length() < 4) {
            jk.m6316("String 'id' is shorter than 4");
            throw null;
        }
        if (!Pattern.matches("id:.+", str)) {
            jk.m6316("String 'id' does not match pattern");
            throw null;
        }
        this.id = str;
        this.expectedLinkMetadata = expectedSharedContentLinkMetadata;
        this.linkMetadata = sharedContentLinkMetadata;
        if (str2 == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str2;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'ownerDisplayNames' is null");
                    throw null;
                }
            }
        }
        this.ownerDisplayNames = list;
        this.ownerTeam = team;
        if (str4 != null && !Pattern.matches("[-_0-9a-zA-Z:]+", str4)) {
            jk.m6316("String 'parentSharedFolderId' does not match pattern");
            throw null;
        }
        this.parentSharedFolderId = str4;
        this.pathDisplay = str5;
        this.pathLower = str6;
        if (list2 != null) {
            Iterator<FilePermission> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    jk.m6316("An item in list 'permissions' is null");
                    throw null;
                }
            }
        }
        this.permissions = list2;
        if (folderPolicy == null) {
            jk.m6316("Required value for 'policy' is null");
            throw null;
        }
        this.policy = folderPolicy;
        if (str3 == null) {
            jk.m6316("Required value for 'previewUrl' is null");
            throw null;
        }
        this.previewUrl = str3;
        this.timeInvited = LangUtil.truncateMillis(date);
    }

    public static Builder newBuilder(String str, String str2, FolderPolicy folderPolicy, String str3) {
        return new Builder(str, str2, folderPolicy, str3);
    }

    public boolean equals(Object obj) {
        SharedFileMetadata sharedFileMetadata;
        String str;
        String str2;
        String str3;
        String str4;
        FolderPolicy folderPolicy;
        FolderPolicy folderPolicy2;
        String str5;
        String str6;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        ExpectedSharedContentLinkMetadata expectedSharedContentLinkMetadata;
        ExpectedSharedContentLinkMetadata expectedSharedContentLinkMetadata2;
        SharedContentLinkMetadata sharedContentLinkMetadata;
        SharedContentLinkMetadata sharedContentLinkMetadata2;
        List<String> list;
        List<String> list2;
        Team team;
        Team team2;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        List<FilePermission> list3;
        List<FilePermission> list4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.id) == (str2 = (sharedFileMetadata = (SharedFileMetadata) obj).id) || str.equals(str2)) && (((str3 = this.name) == (str4 = sharedFileMetadata.name) || str3.equals(str4)) && (((folderPolicy = this.policy) == (folderPolicy2 = sharedFileMetadata.policy) || folderPolicy.equals(folderPolicy2)) && (((str5 = this.previewUrl) == (str6 = sharedFileMetadata.previewUrl) || str5.equals(str6)) && (((accessLevel = this.accessType) == (accessLevel2 = sharedFileMetadata.accessType) || (accessLevel != null && accessLevel.equals(accessLevel2))) && (((expectedSharedContentLinkMetadata = this.expectedLinkMetadata) == (expectedSharedContentLinkMetadata2 = sharedFileMetadata.expectedLinkMetadata) || (expectedSharedContentLinkMetadata != null && expectedSharedContentLinkMetadata.equals(expectedSharedContentLinkMetadata2))) && (((sharedContentLinkMetadata = this.linkMetadata) == (sharedContentLinkMetadata2 = sharedFileMetadata.linkMetadata) || (sharedContentLinkMetadata != null && sharedContentLinkMetadata.equals(sharedContentLinkMetadata2))) && (((list = this.ownerDisplayNames) == (list2 = sharedFileMetadata.ownerDisplayNames) || (list != null && list.equals(list2))) && (((team = this.ownerTeam) == (team2 = sharedFileMetadata.ownerTeam) || (team != null && team.equals(team2))) && (((str7 = this.parentSharedFolderId) == (str8 = sharedFileMetadata.parentSharedFolderId) || (str7 != null && str7.equals(str8))) && (((str9 = this.pathDisplay) == (str10 = sharedFileMetadata.pathDisplay) || (str9 != null && str9.equals(str10))) && (((str11 = this.pathLower) == (str12 = sharedFileMetadata.pathLower) || (str11 != null && str11.equals(str12))) && ((list3 = this.permissions) == (list4 = sharedFileMetadata.permissions) || (list3 != null && list3.equals(list4)))))))))))))))) {
            Date date = this.timeInvited;
            Date date2 = sharedFileMetadata.timeInvited;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public AccessLevel getAccessType() {
        return this.accessType;
    }

    public ExpectedSharedContentLinkMetadata getExpectedLinkMetadata() {
        return this.expectedLinkMetadata;
    }

    public String getId() {
        return this.id;
    }

    public SharedContentLinkMetadata getLinkMetadata() {
        return this.linkMetadata;
    }

    public String getName() {
        return this.name;
    }

    public List<String> getOwnerDisplayNames() {
        return this.ownerDisplayNames;
    }

    public Team getOwnerTeam() {
        return this.ownerTeam;
    }

    public String getParentSharedFolderId() {
        return this.parentSharedFolderId;
    }

    public String getPathDisplay() {
        return this.pathDisplay;
    }

    public String getPathLower() {
        return this.pathLower;
    }

    public List<FilePermission> getPermissions() {
        return this.permissions;
    }

    public FolderPolicy getPolicy() {
        return this.policy;
    }

    public String getPreviewUrl() {
        return this.previewUrl;
    }

    public Date getTimeInvited() {
        return this.timeInvited;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.accessType, this.id, this.expectedLinkMetadata, this.linkMetadata, this.name, this.ownerDisplayNames, this.ownerTeam, this.parentSharedFolderId, this.pathDisplay, this.pathLower, this.permissions, this.policy, this.previewUrl, this.timeInvited});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
