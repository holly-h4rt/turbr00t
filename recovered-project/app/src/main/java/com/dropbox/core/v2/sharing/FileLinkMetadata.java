package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.sharing.LinkPermissions;
import com.dropbox.core.v2.sharing.SharedLinkMetadata;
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
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FileLinkMetadata extends SharedLinkMetadata {
    protected final Date clientModified;
    protected final String rev;
    protected final Date serverModified;
    protected final long size;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends SharedLinkMetadata.Builder {
        protected final Date clientModified;
        protected final String rev;
        protected final Date serverModified;
        protected final long size;

        public Builder(String str, String str2, LinkPermissions linkPermissions, Date date, Date date2, String str3, long j) {
            super(str, str2, linkPermissions);
            if (date == null) {
                jk.m6316("Required value for 'clientModified' is null");
                throw null;
            }
            this.clientModified = LangUtil.truncateMillis(date);
            if (date2 == null) {
                jk.m6316("Required value for 'serverModified' is null");
                throw null;
            }
            this.serverModified = LangUtil.truncateMillis(date2);
            if (str3 == null) {
                jk.m6316("Required value for 'rev' is null");
                throw null;
            }
            if (str3.length() < 9) {
                jk.m6316("String 'rev' is shorter than 9");
                throw null;
            }
            if (!Pattern.matches("[0-9a-f]+", str3)) {
                jk.m6316("String 'rev' does not match pattern");
                throw null;
            }
            this.rev = str3;
            this.size = j;
        }

        @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata.Builder
        public FileLinkMetadata build() {
            return new FileLinkMetadata(this.url, this.name, this.linkPermissions, this.clientModified, this.serverModified, this.rev, this.size, this.id, this.expires, this.pathLower, this.teamMemberInfo, this.contentOwnerTeamInfo);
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
    public static class Serializer extends StructSerializer<FileLinkMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
        
            if ("file".equals(r2) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public FileLinkMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                Long l = null;
                String str2 = null;
                String str3 = null;
                LinkPermissions linkPermissions = null;
                Date date = null;
                Date date2 = null;
                String str4 = null;
                String str5 = null;
                Date date3 = null;
                String str6 = null;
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
                    } else if ("client_modified".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("server_modified".equals(mo4081)) {
                        date2 = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("rev".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("size".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("id".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("expires".equals(mo4081)) {
                        date3 = (Date) vs1.m9743(f61Var);
                    } else if ("path_lower".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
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
                } else if (linkPermissions == null) {
                    m5288 = "Required field \"link_permissions\" missing.";
                } else if (date == null) {
                    m5288 = "Required field \"client_modified\" missing.";
                } else if (date2 == null) {
                    m5288 = "Required field \"server_modified\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"rev\" missing.";
                } else {
                    if (l != null) {
                        FileLinkMetadata fileLinkMetadata = new FileLinkMetadata(str2, str3, linkPermissions, date, date2, str4, l.longValue(), str5, date3, str6, teamMemberInfo, team);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fileLinkMetadata, fileLinkMetadata.toStringMultiline());
                        return fileLinkMetadata;
                    }
                    m5288 = "Required field \"size\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileLinkMetadata fileLinkMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("file", w51Var);
            w51Var.mo5803("url");
            zw1.m10459(StoneSerializers.string(), fileLinkMetadata.url, w51Var, "name").serialize((StoneSerializer) fileLinkMetadata.name, w51Var);
            w51Var.mo5803("link_permissions");
            LinkPermissions.Serializer.INSTANCE.serialize((LinkPermissions.Serializer) fileLinkMetadata.linkPermissions, w51Var);
            w51Var.mo5803("client_modified");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) fileLinkMetadata.clientModified, w51Var);
            w51Var.mo5803("server_modified");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) fileLinkMetadata.serverModified, w51Var);
            w51Var.mo5803("rev");
            StoneSerializers.string().serialize((StoneSerializer<String>) fileLinkMetadata.rev, w51Var);
            w51Var.mo5803("size");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(fileLinkMetadata.size), w51Var);
            if (fileLinkMetadata.id != null) {
                zw1.m10447("id", w51Var).serialize((StoneSerializer) fileLinkMetadata.id, w51Var);
            }
            if (fileLinkMetadata.expires != null) {
                vs1.m9740("expires", w51Var).serialize((StoneSerializer) fileLinkMetadata.expires, w51Var);
            }
            if (fileLinkMetadata.pathLower != null) {
                zw1.m10447("path_lower", w51Var).serialize((StoneSerializer) fileLinkMetadata.pathLower, w51Var);
            }
            if (fileLinkMetadata.teamMemberInfo != null) {
                w51Var.mo5803("team_member_info");
                StoneSerializers.nullableStruct(TeamMemberInfo.Serializer.INSTANCE).serialize((StructSerializer) fileLinkMetadata.teamMemberInfo, w51Var);
            }
            if (fileLinkMetadata.contentOwnerTeamInfo != null) {
                w51Var.mo5803("content_owner_team_info");
                StoneSerializers.nullableStruct(Team.Serializer.INSTANCE).serialize((StructSerializer) fileLinkMetadata.contentOwnerTeamInfo, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileLinkMetadata(String str, String str2, LinkPermissions linkPermissions, Date date, Date date2, String str3, long j) {
        this(str, str2, linkPermissions, date, date2, str3, j, null, null, null, null, null);
    }

    public FileLinkMetadata(String str, String str2, LinkPermissions linkPermissions, Date date, Date date2, String str3, long j, String str4, Date date3, String str5, TeamMemberInfo teamMemberInfo, Team team) {
        super(str, str2, linkPermissions, str4, date3, str5, teamMemberInfo, team);
        if (date == null) {
            jk.m6316("Required value for 'clientModified' is null");
            throw null;
        }
        this.clientModified = LangUtil.truncateMillis(date);
        if (date2 == null) {
            jk.m6316("Required value for 'serverModified' is null");
            throw null;
        }
        this.serverModified = LangUtil.truncateMillis(date2);
        if (str3 == null) {
            jk.m6316("Required value for 'rev' is null");
            throw null;
        }
        if (str3.length() < 9) {
            jk.m6316("String 'rev' is shorter than 9");
            throw null;
        }
        if (!Pattern.matches("[0-9a-f]+", str3)) {
            jk.m6316("String 'rev' does not match pattern");
            throw null;
        }
        this.rev = str3;
        this.size = j;
    }

    public static Builder newBuilder(String str, String str2, LinkPermissions linkPermissions, Date date, Date date2, String str3, long j) {
        return new Builder(str, str2, linkPermissions, date, date2, str3, j);
    }

    @Override // com.dropbox.core.v2.sharing.SharedLinkMetadata
    public boolean equals(Object obj) {
        FileLinkMetadata fileLinkMetadata;
        String str;
        String str2;
        String str3;
        String str4;
        LinkPermissions linkPermissions;
        LinkPermissions linkPermissions2;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        String str5;
        String str6;
        String str7;
        String str8;
        Date date5;
        Date date6;
        String str9;
        String str10;
        TeamMemberInfo teamMemberInfo;
        TeamMemberInfo teamMemberInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.url) == (str2 = (fileLinkMetadata = (FileLinkMetadata) obj).url) || str.equals(str2)) && (((str3 = this.name) == (str4 = fileLinkMetadata.name) || str3.equals(str4)) && (((linkPermissions = this.linkPermissions) == (linkPermissions2 = fileLinkMetadata.linkPermissions) || linkPermissions.equals(linkPermissions2)) && (((date = this.clientModified) == (date2 = fileLinkMetadata.clientModified) || date.equals(date2)) && (((date3 = this.serverModified) == (date4 = fileLinkMetadata.serverModified) || date3.equals(date4)) && (((str5 = this.rev) == (str6 = fileLinkMetadata.rev) || str5.equals(str6)) && this.size == fileLinkMetadata.size && (((str7 = this.id) == (str8 = fileLinkMetadata.id) || (str7 != null && str7.equals(str8))) && (((date5 = this.expires) == (date6 = fileLinkMetadata.expires) || (date5 != null && date5.equals(date6))) && (((str9 = this.pathLower) == (str10 = fileLinkMetadata.pathLower) || (str9 != null && str9.equals(str10))) && ((teamMemberInfo = this.teamMemberInfo) == (teamMemberInfo2 = fileLinkMetadata.teamMemberInfo) || (teamMemberInfo != null && teamMemberInfo.equals(teamMemberInfo2))))))))))))) {
            Team team = this.contentOwnerTeamInfo;
            Team team2 = fileLinkMetadata.contentOwnerTeamInfo;
            if (team == team2) {
                return true;
            }
            if (team != null && team.equals(team2)) {
                return true;
            }
        }
        return false;
    }

    public Date getClientModified() {
        return this.clientModified;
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

    public String getRev() {
        return this.rev;
    }

    public Date getServerModified() {
        return this.serverModified;
    }

    public long getSize() {
        return this.size;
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.clientModified, this.serverModified, this.rev, Long.valueOf(this.size)});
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
