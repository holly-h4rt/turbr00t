package com.dropbox.core.v2.sharing;

import acr.browser.lightning.view.BookmarksWriter;
import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.LinkPermissions;
import com.dropbox.core.v2.sharing.SharedLinkMetadata;
import com.dropbox.core.v2.sharing.TeamMemberInfo;
import com.dropbox.core.v2.users.Team;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FolderLinkMetadata extends SharedLinkMetadata {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends SharedLinkMetadata.Builder {
        public Builder(String str, String str2, LinkPermissions linkPermissions) {
            super(str, str2, linkPermissions);
        }

        @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata.Builder
        public FolderLinkMetadata build() {
            return new FolderLinkMetadata(this.url, this.name, this.linkPermissions, this.id, this.expires, this.pathLower, this.teamMemberInfo, this.contentOwnerTeamInfo);
        }

        @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata.Builder
        public Builder withContentOwnerTeamInfo(Team team) {
            super.withContentOwnerTeamInfo(team);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata.Builder
        public Builder withExpires(Date date) {
            super.withExpires(date);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata.Builder
        public Builder withId(String str) {
            super.withId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata.Builder
        public Builder withPathLower(String str) {
            super.withPathLower(str);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata.Builder
        public Builder withTeamMemberInfo(TeamMemberInfo teamMemberInfo) {
            super.withTeamMemberInfo(teamMemberInfo);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<FolderLinkMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if (acr.browser.lightning.view.BookmarksWriter.FOLDER.equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public FolderLinkMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                String str2 = null;
                String str3 = null;
                LinkPermissions linkPermissions = null;
                String str4 = null;
                Date date = null;
                String str5 = null;
                TeamMemberInfo teamMemberInfo = null;
                Team team = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("url".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("link_permissions".equals(mo4081)) {
                        linkPermissions = LinkPermissions.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("id".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("expires".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("path_lower".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("team_member_info".equals(mo4081)) {
                        teamMemberInfo = (TeamMemberInfo) StoneSerializers.nullableStruct(TeamMemberInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("content_owner_team_info".equals(mo4081)) {
                        team = (Team) StoneSerializers.nullableStruct(Team.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"url\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (linkPermissions != null) {
                        FolderLinkMetadata folderLinkMetadata = new FolderLinkMetadata(str2, str3, linkPermissions, str4, date, str5, teamMemberInfo, team);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(folderLinkMetadata, folderLinkMetadata.toStringMultiline());
                        return folderLinkMetadata;
                    }
                    m5288 = "Required field \"link_permissions\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FolderLinkMetadata folderLinkMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag(BookmarksWriter.FOLDER, w51Var);
            w51Var.mo5803("url");
            zw1.m10459(StoneSerializers.string(), folderLinkMetadata.url, w51Var, "name").serialize((StoneSerializer) folderLinkMetadata.name, w51Var);
            w51Var.mo5803("link_permissions");
            LinkPermissions.Serializer.INSTANCE.serialize((LinkPermissions.Serializer) folderLinkMetadata.linkPermissions, w51Var);
            if (folderLinkMetadata.id != null) {
                zw1.m10447("id", w51Var).serialize((StoneSerializer) folderLinkMetadata.id, w51Var);
            }
            if (folderLinkMetadata.expires != null) {
                vs1.m9740("expires", w51Var).serialize((StoneSerializer) folderLinkMetadata.expires, w51Var);
            }
            if (folderLinkMetadata.pathLower != null) {
                zw1.m10447("path_lower", w51Var).serialize((StoneSerializer) folderLinkMetadata.pathLower, w51Var);
            }
            if (folderLinkMetadata.teamMemberInfo != null) {
                w51Var.mo5803("team_member_info");
                StoneSerializers.nullableStruct(TeamMemberInfo.Serializer.INSTANCE).serialize((StructSerializer) folderLinkMetadata.teamMemberInfo, w51Var);
            }
            if (folderLinkMetadata.contentOwnerTeamInfo != null) {
                w51Var.mo5803("content_owner_team_info");
                StoneSerializers.nullableStruct(Team.Serializer.INSTANCE).serialize((StructSerializer) folderLinkMetadata.contentOwnerTeamInfo, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FolderLinkMetadata(String str, String str2, LinkPermissions linkPermissions) {
        this(str, str2, linkPermissions, null, null, null, null, null);
    }

    public FolderLinkMetadata(String str, String str2, LinkPermissions linkPermissions, String str3, Date date, String str4, TeamMemberInfo teamMemberInfo, Team team) {
        super(str, str2, linkPermissions, str3, date, str4, teamMemberInfo, team);
    }

    public static Builder newBuilder(String str, String str2, LinkPermissions linkPermissions) {
        return new Builder(str, str2, linkPermissions);
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public boolean equals(Object obj) {
        FolderLinkMetadata folderLinkMetadata;
        String str;
        String str2;
        String str3;
        String str4;
        LinkPermissions linkPermissions;
        LinkPermissions linkPermissions2;
        String str5;
        String str6;
        Date date;
        Date date2;
        String str7;
        String str8;
        TeamMemberInfo teamMemberInfo;
        TeamMemberInfo teamMemberInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.url) == (str2 = (folderLinkMetadata = (FolderLinkMetadata) obj).url) || str.equals(str2)) && (((str3 = this.name) == (str4 = folderLinkMetadata.name) || str3.equals(str4)) && (((linkPermissions = this.linkPermissions) == (linkPermissions2 = folderLinkMetadata.linkPermissions) || linkPermissions.equals(linkPermissions2)) && (((str5 = this.id) == (str6 = folderLinkMetadata.id) || (str5 != null && str5.equals(str6))) && (((date = this.expires) == (date2 = folderLinkMetadata.expires) || (date != null && date.equals(date2))) && (((str7 = this.pathLower) == (str8 = folderLinkMetadata.pathLower) || (str7 != null && str7.equals(str8))) && ((teamMemberInfo = this.teamMemberInfo) == (teamMemberInfo2 = folderLinkMetadata.teamMemberInfo) || (teamMemberInfo != null && teamMemberInfo.equals(teamMemberInfo2)))))))))) {
            Team team = this.contentOwnerTeamInfo;
            Team team2 = folderLinkMetadata.contentOwnerTeamInfo;
            if (team == team2) {
                return true;
            }
            if (team != null && team.equals(team2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public Team getContentOwnerTeamInfo() {
        return this.contentOwnerTeamInfo;
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public Date getExpires() {
        return this.expires;
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public String getId() {
        return this.id;
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public LinkPermissions getLinkPermissions() {
        return this.linkPermissions;
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public String getName() {
        return this.name;
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public String getPathLower() {
        return this.pathLower;
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public TeamMemberInfo getTeamMemberInfo() {
        return this.teamMemberInfo;
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public String getUrl() {
        return this.url;
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public int hashCode() {
        return getClass().toString().hashCode();
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
