package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.sharing.AccessInheritance;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.FolderPermission;
import com.dropbox.core.v2.sharing.FolderPolicy;
import com.dropbox.core.v2.sharing.SharedContentLinkMetadata;
import com.dropbox.core.v2.sharing.SharedFolderMetadataBase;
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
public class SharedFolderMetadata extends SharedFolderMetadataBase {
    protected final AccessInheritance accessInheritance;
    protected final SharedContentLinkMetadata linkMetadata;
    protected final String name;
    protected final List<FolderPermission> permissions;
    protected final FolderPolicy policy;
    protected final String previewUrl;
    protected final String sharedFolderId;
    protected final Date timeInvited;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends SharedFolderMetadataBase.Builder {
        protected AccessInheritance accessInheritance;
        protected SharedContentLinkMetadata linkMetadata;
        protected final String name;
        protected List<FolderPermission> permissions;
        protected final FolderPolicy policy;
        protected final String previewUrl;
        protected final String sharedFolderId;
        protected final Date timeInvited;

        public Builder(AccessLevel accessLevel, boolean z, boolean z2, String str, FolderPolicy folderPolicy, String str2, String str3, Date date) {
            super(accessLevel, z, z2);
            if (str == null) {
                jk.m6316("Required value for 'name' is null");
                throw null;
            }
            this.name = str;
            if (folderPolicy == null) {
                jk.m6316("Required value for 'policy' is null");
                throw null;
            }
            this.policy = folderPolicy;
            if (str2 == null) {
                jk.m6316("Required value for 'previewUrl' is null");
                throw null;
            }
            this.previewUrl = str2;
            if (str3 == null) {
                jk.m6316("Required value for 'sharedFolderId' is null");
                throw null;
            }
            if (!Pattern.matches("[-_0-9a-zA-Z:]+", str3)) {
                jk.m6316("String 'sharedFolderId' does not match pattern");
                throw null;
            }
            this.sharedFolderId = str3;
            if (date == null) {
                jk.m6316("Required value for 'timeInvited' is null");
                throw null;
            }
            this.timeInvited = LangUtil.truncateMillis(date);
            this.linkMetadata = null;
            this.permissions = null;
            this.accessInheritance = AccessInheritance.INHERIT;
        }

        @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase.Builder
        public SharedFolderMetadata build() {
            return new SharedFolderMetadata(this.accessType, this.isInsideTeamFolder, this.isTeamFolder, this.name, this.policy, this.previewUrl, this.sharedFolderId, this.timeInvited, this.ownerDisplayNames, this.ownerTeam, this.parentSharedFolderId, this.pathDisplay, this.pathLower, this.parentFolderName, this.linkMetadata, this.permissions, this.accessInheritance);
        }

        public Builder withAccessInheritance(AccessInheritance accessInheritance) {
            if (accessInheritance == null) {
                accessInheritance = AccessInheritance.INHERIT;
            }
            this.accessInheritance = accessInheritance;
            return this;
        }

        public Builder withLinkMetadata(SharedContentLinkMetadata sharedContentLinkMetadata) {
            this.linkMetadata = sharedContentLinkMetadata;
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase.Builder
        public Builder withOwnerDisplayNames(List<String> list) {
            super.withOwnerDisplayNames(list);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase.Builder
        public /* bridge */ /* synthetic */ SharedFolderMetadataBase.Builder withOwnerDisplayNames(List list) {
            return withOwnerDisplayNames((List<String>) list);
        }

        @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase.Builder
        public Builder withOwnerTeam(Team team) {
            super.withOwnerTeam(team);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase.Builder
        public Builder withParentFolderName(String str) {
            super.withParentFolderName(str);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase.Builder
        public Builder withParentSharedFolderId(String str) {
            super.withParentSharedFolderId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase.Builder
        public Builder withPathDisplay(String str) {
            super.withPathDisplay(str);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase.Builder
        public Builder withPathLower(String str) {
            super.withPathLower(str);
            return this;
        }

        public Builder withPermissions(List<FolderPermission> list) {
            if (list != null) {
                Iterator<FolderPermission> it = list.iterator();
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
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SharedFolderMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedFolderMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccessInheritance accessInheritance = AccessInheritance.INHERIT;
                Boolean bool = null;
                AccessLevel accessLevel = null;
                Boolean bool2 = null;
                String str2 = null;
                FolderPolicy folderPolicy = null;
                String str3 = null;
                String str4 = null;
                Date date = null;
                List list = null;
                Team team = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                SharedContentLinkMetadata sharedContentLinkMetadata = null;
                List list2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("access_type".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("is_inside_team_folder".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("is_team_folder".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("policy".equals(mo4081)) {
                        folderPolicy = FolderPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("preview_url".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("shared_folder_id".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("time_invited".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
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
                    } else if ("parent_folder_name".equals(mo4081)) {
                        str8 = (String) zw1.m10448(f61Var);
                    } else if ("link_metadata".equals(mo4081)) {
                        sharedContentLinkMetadata = (SharedContentLinkMetadata) StoneSerializers.nullableStruct(SharedContentLinkMetadata.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("permissions".equals(mo4081)) {
                        list2 = (List) StoneSerializers.nullable(StoneSerializers.list(FolderPermission.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("access_inheritance".equals(mo4081)) {
                        accessInheritance = AccessInheritance.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessLevel == null) {
                    m5288 = "Required field \"access_type\" missing.";
                } else if (bool == null) {
                    m5288 = "Required field \"is_inside_team_folder\" missing.";
                } else if (bool2 == null) {
                    m5288 = "Required field \"is_team_folder\" missing.";
                } else if (str2 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (folderPolicy == null) {
                    m5288 = "Required field \"policy\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"preview_url\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"shared_folder_id\" missing.";
                } else {
                    if (date != null) {
                        SharedFolderMetadata sharedFolderMetadata = new SharedFolderMetadata(accessLevel, bool.booleanValue(), bool2.booleanValue(), str2, folderPolicy, str3, str4, date, list, team, str5, str6, str7, str8, sharedContentLinkMetadata, list2, accessInheritance);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(sharedFolderMetadata, sharedFolderMetadata.toStringMultiline());
                        return sharedFolderMetadata;
                    }
                    m5288 = "Required field \"time_invited\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedFolderMetadata sharedFolderMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("access_type");
            AccessLevel.Serializer.INSTANCE.serialize(sharedFolderMetadata.accessType, w51Var);
            w51Var.mo5803("is_inside_team_folder");
            vs1.m9744(sharedFolderMetadata.isInsideTeamFolder, StoneSerializers.boolean_(), w51Var, "is_team_folder").serialize((StoneSerializer) Boolean.valueOf(sharedFolderMetadata.isTeamFolder), w51Var);
            w51Var.mo5803("name");
            StoneSerializers.string().serialize((StoneSerializer<String>) sharedFolderMetadata.name, w51Var);
            w51Var.mo5803("policy");
            FolderPolicy.Serializer.INSTANCE.serialize((FolderPolicy.Serializer) sharedFolderMetadata.policy, w51Var);
            w51Var.mo5803("preview_url");
            zw1.m10459(StoneSerializers.string(), sharedFolderMetadata.previewUrl, w51Var, "shared_folder_id").serialize((StoneSerializer) sharedFolderMetadata.sharedFolderId, w51Var);
            w51Var.mo5803("time_invited");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) sharedFolderMetadata.timeInvited, w51Var);
            if (sharedFolderMetadata.ownerDisplayNames != null) {
                zw1.m10454("owner_display_names", w51Var).serialize((StoneSerializer) sharedFolderMetadata.ownerDisplayNames, w51Var);
            }
            if (sharedFolderMetadata.ownerTeam != null) {
                w51Var.mo5803("owner_team");
                StoneSerializers.nullableStruct(Team.Serializer.INSTANCE).serialize((StructSerializer) sharedFolderMetadata.ownerTeam, w51Var);
            }
            if (sharedFolderMetadata.parentSharedFolderId != null) {
                zw1.m10447("parent_shared_folder_id", w51Var).serialize((StoneSerializer) sharedFolderMetadata.parentSharedFolderId, w51Var);
            }
            if (sharedFolderMetadata.pathDisplay != null) {
                zw1.m10447("path_display", w51Var).serialize((StoneSerializer) sharedFolderMetadata.pathDisplay, w51Var);
            }
            if (sharedFolderMetadata.pathLower != null) {
                zw1.m10447("path_lower", w51Var).serialize((StoneSerializer) sharedFolderMetadata.pathLower, w51Var);
            }
            if (sharedFolderMetadata.parentFolderName != null) {
                zw1.m10447("parent_folder_name", w51Var).serialize((StoneSerializer) sharedFolderMetadata.parentFolderName, w51Var);
            }
            if (sharedFolderMetadata.linkMetadata != null) {
                w51Var.mo5803("link_metadata");
                StoneSerializers.nullableStruct(SharedContentLinkMetadata.Serializer.INSTANCE).serialize((StructSerializer) sharedFolderMetadata.linkMetadata, w51Var);
            }
            if (sharedFolderMetadata.permissions != null) {
                w51Var.mo5803("permissions");
                StoneSerializers.nullable(StoneSerializers.list(FolderPermission.Serializer.INSTANCE)).serialize((StoneSerializer) sharedFolderMetadata.permissions, w51Var);
            }
            w51Var.mo5803("access_inheritance");
            AccessInheritance.Serializer.INSTANCE.serialize(sharedFolderMetadata.accessInheritance, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedFolderMetadata(AccessLevel accessLevel, boolean z, boolean z2, String str, FolderPolicy folderPolicy, String str2, String str3, Date date) {
        this(accessLevel, z, z2, str, folderPolicy, str2, str3, date, null, null, null, null, null, null, null, null, AccessInheritance.INHERIT);
    }

    public SharedFolderMetadata(AccessLevel accessLevel, boolean z, boolean z2, String str, FolderPolicy folderPolicy, String str2, String str3, Date date, List<String> list, Team team, String str4, String str5, String str6, String str7, SharedContentLinkMetadata sharedContentLinkMetadata, List<FolderPermission> list2, AccessInheritance accessInheritance) {
        super(accessLevel, z, z2, list, team, str4, str5, str6, str7);
        this.linkMetadata = sharedContentLinkMetadata;
        if (str == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str;
        if (list2 != null) {
            Iterator<FolderPermission> it = list2.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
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
        if (str2 == null) {
            jk.m6316("Required value for 'previewUrl' is null");
            throw null;
        }
        this.previewUrl = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'sharedFolderId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str3)) {
            jk.m6316("String 'sharedFolderId' does not match pattern");
            throw null;
        }
        this.sharedFolderId = str3;
        if (date == null) {
            jk.m6316("Required value for 'timeInvited' is null");
            throw null;
        }
        this.timeInvited = LangUtil.truncateMillis(date);
        if (accessInheritance != null) {
            this.accessInheritance = accessInheritance;
        } else {
            jk.m6316("Required value for 'accessInheritance' is null");
            throw null;
        }
    }

    public static Builder newBuilder(AccessLevel accessLevel, boolean z, boolean z2, String str, FolderPolicy folderPolicy, String str2, String str3, Date date) {
        return new Builder(accessLevel, z, z2, str, folderPolicy, str2, str3, date);
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public boolean equals(Object obj) {
        SharedFolderMetadata sharedFolderMetadata;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        String str;
        String str2;
        FolderPolicy folderPolicy;
        FolderPolicy folderPolicy2;
        String str3;
        String str4;
        String str5;
        String str6;
        Date date;
        Date date2;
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
        String str13;
        String str14;
        SharedContentLinkMetadata sharedContentLinkMetadata;
        SharedContentLinkMetadata sharedContentLinkMetadata2;
        List<FolderPermission> list3;
        List<FolderPermission> list4;
        AccessInheritance accessInheritance;
        AccessInheritance accessInheritance2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((accessLevel = this.accessType) == (accessLevel2 = (sharedFolderMetadata = (SharedFolderMetadata) obj).accessType) || accessLevel.equals(accessLevel2)) && this.isInsideTeamFolder == sharedFolderMetadata.isInsideTeamFolder && this.isTeamFolder == sharedFolderMetadata.isTeamFolder && (((str = this.name) == (str2 = sharedFolderMetadata.name) || str.equals(str2)) && (((folderPolicy = this.policy) == (folderPolicy2 = sharedFolderMetadata.policy) || folderPolicy.equals(folderPolicy2)) && (((str3 = this.previewUrl) == (str4 = sharedFolderMetadata.previewUrl) || str3.equals(str4)) && (((str5 = this.sharedFolderId) == (str6 = sharedFolderMetadata.sharedFolderId) || str5.equals(str6)) && (((date = this.timeInvited) == (date2 = sharedFolderMetadata.timeInvited) || date.equals(date2)) && (((list = this.ownerDisplayNames) == (list2 = sharedFolderMetadata.ownerDisplayNames) || (list != null && list.equals(list2))) && (((team = this.ownerTeam) == (team2 = sharedFolderMetadata.ownerTeam) || (team != null && team.equals(team2))) && (((str7 = this.parentSharedFolderId) == (str8 = sharedFolderMetadata.parentSharedFolderId) || (str7 != null && str7.equals(str8))) && (((str9 = this.pathDisplay) == (str10 = sharedFolderMetadata.pathDisplay) || (str9 != null && str9.equals(str10))) && (((str11 = this.pathLower) == (str12 = sharedFolderMetadata.pathLower) || (str11 != null && str11.equals(str12))) && (((str13 = this.parentFolderName) == (str14 = sharedFolderMetadata.parentFolderName) || (str13 != null && str13.equals(str14))) && (((sharedContentLinkMetadata = this.linkMetadata) == (sharedContentLinkMetadata2 = sharedFolderMetadata.linkMetadata) || (sharedContentLinkMetadata != null && sharedContentLinkMetadata.equals(sharedContentLinkMetadata2))) && (((list3 = this.permissions) == (list4 = sharedFolderMetadata.permissions) || (list3 != null && list3.equals(list4))) && ((accessInheritance = this.accessInheritance) == (accessInheritance2 = sharedFolderMetadata.accessInheritance) || accessInheritance.equals(accessInheritance2)))))))))))))));
        }
        return true;
    }

    public AccessInheritance getAccessInheritance() {
        return this.accessInheritance;
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public AccessLevel getAccessType() {
        return this.accessType;
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public boolean getIsInsideTeamFolder() {
        return this.isInsideTeamFolder;
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public boolean getIsTeamFolder() {
        return this.isTeamFolder;
    }

    public SharedContentLinkMetadata getLinkMetadata() {
        return this.linkMetadata;
    }

    public String getName() {
        return this.name;
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public List<String> getOwnerDisplayNames() {
        return this.ownerDisplayNames;
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public Team getOwnerTeam() {
        return this.ownerTeam;
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public String getParentFolderName() {
        return this.parentFolderName;
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public String getParentSharedFolderId() {
        return this.parentSharedFolderId;
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public String getPathDisplay() {
        return this.pathDisplay;
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public String getPathLower() {
        return this.pathLower;
    }

    public List<FolderPermission> getPermissions() {
        return this.permissions;
    }

    public FolderPolicy getPolicy() {
        return this.policy;
    }

    public String getPreviewUrl() {
        return this.previewUrl;
    }

    public String getSharedFolderId() {
        return this.sharedFolderId;
    }

    public Date getTimeInvited() {
        return this.timeInvited;
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.linkMetadata, this.name, this.permissions, this.policy, this.previewUrl, this.sharedFolderId, this.timeInvited, this.accessInheritance});
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.sharing.SharedFolderMetadataBase
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
