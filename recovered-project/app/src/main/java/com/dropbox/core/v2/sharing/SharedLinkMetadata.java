package com.dropbox.core.v2.sharing;

import acr.browser.lightning.view.BookmarksWriter;
import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.sharing.FileLinkMetadata;
import com.dropbox.core.v2.sharing.FolderLinkMetadata;
import com.dropbox.core.v2.sharing.LinkPermissions;
import com.dropbox.core.v2.sharing.TeamMemberInfo;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharedLinkMetadata {
    protected final Team contentOwnerTeamInfo;
    protected final Date expires;
    protected final String id;
    protected final LinkPermissions linkPermissions;
    protected final String name;
    protected final String pathLower;
    protected final TeamMemberInfo teamMemberInfo;
    protected final String url;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected Team contentOwnerTeamInfo;
        protected Date expires;
        protected String id;
        protected final LinkPermissions linkPermissions;
        protected final String name;
        protected String pathLower;
        protected TeamMemberInfo teamMemberInfo;
        protected final String url;

        public Builder(String str, String str2, LinkPermissions linkPermissions) {
            if (str == null) {
                jk.m6316("Required value for 'url' is null");
                throw null;
            }
            this.url = str;
            if (str2 == null) {
                jk.m6316("Required value for 'name' is null");
                throw null;
            }
            this.name = str2;
            if (linkPermissions == null) {
                jk.m6316("Required value for 'linkPermissions' is null");
                throw null;
            }
            this.linkPermissions = linkPermissions;
            this.id = null;
            this.expires = null;
            this.pathLower = null;
            this.teamMemberInfo = null;
            this.contentOwnerTeamInfo = null;
        }

        public SharedLinkMetadata build() {
            return new SharedLinkMetadata(this.url, this.name, this.linkPermissions, this.id, this.expires, this.pathLower, this.teamMemberInfo, this.contentOwnerTeamInfo);
        }

        public Builder withContentOwnerTeamInfo(Team team) {
            this.contentOwnerTeamInfo = team;
            return this;
        }

        public Builder withExpires(Date date) {
            this.expires = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withId(String str) {
            if (str == null || str.length() >= 1) {
                this.id = str;
                return this;
            }
            jk.m6316("String 'id' is shorter than 1");
            return null;
        }

        public Builder withPathLower(String str) {
            this.pathLower = str;
            return this;
        }

        public Builder withTeamMemberInfo(TeamMemberInfo teamMemberInfo) {
            this.teamMemberInfo = teamMemberInfo;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SharedLinkMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("".equals(r1) != false) goto L6;
         */
        /* JADX WARN: Removed duplicated region for block: B:66:0x010e  */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public SharedLinkMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedLinkMetadata deserialize;
            SharedLinkMetadata sharedLinkMetadata = null;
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
                } else if (linkPermissions != null) {
                    sharedLinkMetadata = new SharedLinkMetadata(str2, str3, linkPermissions, str4, date, str5, teamMemberInfo, team);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedLinkMetadata, sharedLinkMetadata.toStringMultiline());
                } else {
                    m5288 = "Required field \"link_permissions\" missing.";
                }
                hb1.m5791(m5288, f61Var);
            } else {
                if ("".equals(str)) {
                    deserialize = INSTANCE.deserialize(f61Var, true);
                } else if ("file".equals(str)) {
                    deserialize = FileLinkMetadata.Serializer.INSTANCE.deserialize(f61Var, true);
                } else if (BookmarksWriter.FOLDER.equals(str)) {
                    deserialize = FolderLinkMetadata.Serializer.INSTANCE.deserialize(f61Var, true);
                } else {
                    m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
                    hb1.m5791(m5288, f61Var);
                }
                sharedLinkMetadata = deserialize;
                if (!z) {
                }
                StoneDeserializerLogger.log(sharedLinkMetadata, sharedLinkMetadata.toStringMultiline());
            }
            return sharedLinkMetadata;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedLinkMetadata sharedLinkMetadata, w51 w51Var, boolean z) {
            if (sharedLinkMetadata instanceof FileLinkMetadata) {
                FileLinkMetadata.Serializer.INSTANCE.serialize((FileLinkMetadata) sharedLinkMetadata, w51Var, z);
                return;
            }
            if (sharedLinkMetadata instanceof FolderLinkMetadata) {
                FolderLinkMetadata.Serializer.INSTANCE.serialize((FolderLinkMetadata) sharedLinkMetadata, w51Var, z);
                return;
            }
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("url");
            zw1.m10459(StoneSerializers.string(), sharedLinkMetadata.url, w51Var, "name").serialize((StoneSerializer) sharedLinkMetadata.name, w51Var);
            w51Var.mo5803("link_permissions");
            LinkPermissions.Serializer.INSTANCE.serialize((LinkPermissions.Serializer) sharedLinkMetadata.linkPermissions, w51Var);
            if (sharedLinkMetadata.id != null) {
                zw1.m10447("id", w51Var).serialize((StoneSerializer) sharedLinkMetadata.id, w51Var);
            }
            if (sharedLinkMetadata.expires != null) {
                vs1.m9740("expires", w51Var).serialize((StoneSerializer) sharedLinkMetadata.expires, w51Var);
            }
            if (sharedLinkMetadata.pathLower != null) {
                zw1.m10447("path_lower", w51Var).serialize((StoneSerializer) sharedLinkMetadata.pathLower, w51Var);
            }
            if (sharedLinkMetadata.teamMemberInfo != null) {
                w51Var.mo5803("team_member_info");
                StoneSerializers.nullableStruct(TeamMemberInfo.Serializer.INSTANCE).serialize((StructSerializer) sharedLinkMetadata.teamMemberInfo, w51Var);
            }
            if (sharedLinkMetadata.contentOwnerTeamInfo != null) {
                w51Var.mo5803("content_owner_team_info");
                StoneSerializers.nullableStruct(Team.Serializer.INSTANCE).serialize((StructSerializer) sharedLinkMetadata.contentOwnerTeamInfo, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedLinkMetadata(String str, String str2, LinkPermissions linkPermissions) {
        this(str, str2, linkPermissions, null, null, null, null, null);
    }

    public SharedLinkMetadata(String str, String str2, LinkPermissions linkPermissions, String str3, Date date, String str4, TeamMemberInfo teamMemberInfo, Team team) {
        if (str == null) {
            jk.m6316("Required value for 'url' is null");
            throw null;
        }
        this.url = str;
        if (str3 != null && str3.length() < 1) {
            jk.m6316("String 'id' is shorter than 1");
            throw null;
        }
        this.id = str3;
        if (str2 == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str2;
        this.expires = LangUtil.truncateMillis(date);
        this.pathLower = str4;
        if (linkPermissions == null) {
            jk.m6316("Required value for 'linkPermissions' is null");
            throw null;
        }
        this.linkPermissions = linkPermissions;
        this.teamMemberInfo = teamMemberInfo;
        this.contentOwnerTeamInfo = team;
    }

    public static Builder newBuilder(String str, String str2, LinkPermissions linkPermissions) {
        return new Builder(str, str2, linkPermissions);
    }

    public boolean equals(Object obj) {
        SharedLinkMetadata sharedLinkMetadata;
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
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.url) == (str2 = (sharedLinkMetadata = (SharedLinkMetadata) obj).url) || str.equals(str2)) && (((str3 = this.name) == (str4 = sharedLinkMetadata.name) || str3.equals(str4)) && (((linkPermissions = this.linkPermissions) == (linkPermissions2 = sharedLinkMetadata.linkPermissions) || linkPermissions.equals(linkPermissions2)) && (((str5 = this.id) == (str6 = sharedLinkMetadata.id) || (str5 != null && str5.equals(str6))) && (((date = this.expires) == (date2 = sharedLinkMetadata.expires) || (date != null && date.equals(date2))) && (((str7 = this.pathLower) == (str8 = sharedLinkMetadata.pathLower) || (str7 != null && str7.equals(str8))) && ((teamMemberInfo = this.teamMemberInfo) == (teamMemberInfo2 = sharedLinkMetadata.teamMemberInfo) || (teamMemberInfo != null && teamMemberInfo.equals(teamMemberInfo2)))))))))) {
            Team team = this.contentOwnerTeamInfo;
            Team team2 = sharedLinkMetadata.contentOwnerTeamInfo;
            if (team == team2) {
                return true;
            }
            if (team != null && team.equals(team2)) {
                return true;
            }
        }
        return false;
    }

    public Team getContentOwnerTeamInfo() {
        return this.contentOwnerTeamInfo;
    }

    public Date getExpires() {
        return this.expires;
    }

    public String getId() {
        return this.id;
    }

    public LinkPermissions getLinkPermissions() {
        return this.linkPermissions;
    }

    public String getName() {
        return this.name;
    }

    public String getPathLower() {
        return this.pathLower;
    }

    public TeamMemberInfo getTeamMemberInfo() {
        return this.teamMemberInfo;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.id, this.name, this.expires, this.pathLower, this.linkPermissions, this.teamMemberInfo, this.contentOwnerTeamInfo});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
