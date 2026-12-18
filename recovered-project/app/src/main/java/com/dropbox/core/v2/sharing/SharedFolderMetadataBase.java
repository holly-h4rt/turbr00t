package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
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
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharedFolderMetadataBase {
    protected final AccessLevel accessType;
    protected final boolean isInsideTeamFolder;
    protected final boolean isTeamFolder;
    protected final List<String> ownerDisplayNames;
    protected final Team ownerTeam;
    protected final String parentFolderName;
    protected final String parentSharedFolderId;
    protected final String pathDisplay;
    protected final String pathLower;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected final AccessLevel accessType;
        protected final boolean isInsideTeamFolder;
        protected final boolean isTeamFolder;
        protected List<String> ownerDisplayNames;
        protected Team ownerTeam;
        protected String parentFolderName;
        protected String parentSharedFolderId;
        protected String pathDisplay;
        protected String pathLower;

        public Builder(AccessLevel accessLevel, boolean z, boolean z2) {
            if (accessLevel == null) {
                jk.m6316("Required value for 'accessType' is null");
                throw null;
            }
            this.accessType = accessLevel;
            this.isInsideTeamFolder = z;
            this.isTeamFolder = z2;
            this.ownerDisplayNames = null;
            this.ownerTeam = null;
            this.parentSharedFolderId = null;
            this.pathDisplay = null;
            this.pathLower = null;
            this.parentFolderName = null;
        }

        public SharedFolderMetadataBase build() {
            return new SharedFolderMetadataBase(this.accessType, this.isInsideTeamFolder, this.isTeamFolder, this.ownerDisplayNames, this.ownerTeam, this.parentSharedFolderId, this.pathDisplay, this.pathLower, this.parentFolderName);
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

        public Builder withParentFolderName(String str) {
            this.parentFolderName = str;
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
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SharedFolderMetadataBase> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedFolderMetadataBase deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                AccessLevel accessLevel = null;
                Boolean bool2 = null;
                List list = null;
                Team team = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("access_type".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("is_inside_team_folder".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("is_team_folder".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("owner_display_names".equals(mo4081)) {
                        list = (List) zw1.m10452(f61Var);
                    } else if ("owner_team".equals(mo4081)) {
                        team = (Team) StoneSerializers.nullableStruct(Team.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("parent_shared_folder_id".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("path_display".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("path_lower".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("parent_folder_name".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessLevel == null) {
                    m5288 = "Required field \"access_type\" missing.";
                } else if (bool == null) {
                    m5288 = "Required field \"is_inside_team_folder\" missing.";
                } else {
                    if (bool2 != null) {
                        SharedFolderMetadataBase sharedFolderMetadataBase = new SharedFolderMetadataBase(accessLevel, bool.booleanValue(), bool2.booleanValue(), list, team, str2, str3, str4, str5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(sharedFolderMetadataBase, sharedFolderMetadataBase.toStringMultiline());
                        return sharedFolderMetadataBase;
                    }
                    m5288 = "Required field \"is_team_folder\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedFolderMetadataBase sharedFolderMetadataBase, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("access_type");
            AccessLevel.Serializer.INSTANCE.serialize(sharedFolderMetadataBase.accessType, w51Var);
            w51Var.mo5803("is_inside_team_folder");
            vs1.m9744(sharedFolderMetadataBase.isInsideTeamFolder, StoneSerializers.boolean_(), w51Var, "is_team_folder").serialize((StoneSerializer) Boolean.valueOf(sharedFolderMetadataBase.isTeamFolder), w51Var);
            if (sharedFolderMetadataBase.ownerDisplayNames != null) {
                zw1.m10454("owner_display_names", w51Var).serialize((StoneSerializer) sharedFolderMetadataBase.ownerDisplayNames, w51Var);
            }
            if (sharedFolderMetadataBase.ownerTeam != null) {
                w51Var.mo5803("owner_team");
                StoneSerializers.nullableStruct(Team.Serializer.INSTANCE).serialize((StructSerializer) sharedFolderMetadataBase.ownerTeam, w51Var);
            }
            if (sharedFolderMetadataBase.parentSharedFolderId != null) {
                zw1.m10447("parent_shared_folder_id", w51Var).serialize((StoneSerializer) sharedFolderMetadataBase.parentSharedFolderId, w51Var);
            }
            if (sharedFolderMetadataBase.pathDisplay != null) {
                zw1.m10447("path_display", w51Var).serialize((StoneSerializer) sharedFolderMetadataBase.pathDisplay, w51Var);
            }
            if (sharedFolderMetadataBase.pathLower != null) {
                zw1.m10447("path_lower", w51Var).serialize((StoneSerializer) sharedFolderMetadataBase.pathLower, w51Var);
            }
            if (sharedFolderMetadataBase.parentFolderName != null) {
                zw1.m10447("parent_folder_name", w51Var).serialize((StoneSerializer) sharedFolderMetadataBase.parentFolderName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedFolderMetadataBase(AccessLevel accessLevel, boolean z, boolean z2) {
        this(accessLevel, z, z2, null, null, null, null, null, null);
    }

    public SharedFolderMetadataBase(AccessLevel accessLevel, boolean z, boolean z2, List<String> list, Team team, String str, String str2, String str3, String str4) {
        if (accessLevel == null) {
            jk.m6316("Required value for 'accessType' is null");
            throw null;
        }
        this.accessType = accessLevel;
        this.isInsideTeamFolder = z;
        this.isTeamFolder = z2;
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
        if (str != null && !Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            jk.m6316("String 'parentSharedFolderId' does not match pattern");
            throw null;
        }
        this.parentSharedFolderId = str;
        this.pathDisplay = str2;
        this.pathLower = str3;
        this.parentFolderName = str4;
    }

    public static Builder newBuilder(AccessLevel accessLevel, boolean z, boolean z2) {
        return new Builder(accessLevel, z, z2);
    }

    public boolean equals(Object obj) {
        SharedFolderMetadataBase sharedFolderMetadataBase;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        List<String> list;
        List<String> list2;
        Team team;
        Team team2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((accessLevel = this.accessType) == (accessLevel2 = (sharedFolderMetadataBase = (SharedFolderMetadataBase) obj).accessType) || accessLevel.equals(accessLevel2)) && this.isInsideTeamFolder == sharedFolderMetadataBase.isInsideTeamFolder && this.isTeamFolder == sharedFolderMetadataBase.isTeamFolder && (((list = this.ownerDisplayNames) == (list2 = sharedFolderMetadataBase.ownerDisplayNames) || (list != null && list.equals(list2))) && (((team = this.ownerTeam) == (team2 = sharedFolderMetadataBase.ownerTeam) || (team != null && team.equals(team2))) && (((str = this.parentSharedFolderId) == (str2 = sharedFolderMetadataBase.parentSharedFolderId) || (str != null && str.equals(str2))) && (((str3 = this.pathDisplay) == (str4 = sharedFolderMetadataBase.pathDisplay) || (str3 != null && str3.equals(str4))) && ((str5 = this.pathLower) == (str6 = sharedFolderMetadataBase.pathLower) || (str5 != null && str5.equals(str6))))))))) {
            String str7 = this.parentFolderName;
            String str8 = sharedFolderMetadataBase.parentFolderName;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public AccessLevel getAccessType() {
        return this.accessType;
    }

    public boolean getIsInsideTeamFolder() {
        return this.isInsideTeamFolder;
    }

    public boolean getIsTeamFolder() {
        return this.isTeamFolder;
    }

    public List<String> getOwnerDisplayNames() {
        return this.ownerDisplayNames;
    }

    public Team getOwnerTeam() {
        return this.ownerTeam;
    }

    public String getParentFolderName() {
        return this.parentFolderName;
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

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.accessType, Boolean.valueOf(this.isInsideTeamFolder), Boolean.valueOf(this.isTeamFolder), this.ownerDisplayNames, this.ownerTeam, this.parentSharedFolderId, this.pathDisplay, this.pathLower, this.parentFolderName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
