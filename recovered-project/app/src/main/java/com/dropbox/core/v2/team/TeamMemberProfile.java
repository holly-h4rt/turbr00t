package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.secondaryemails.SecondaryEmail;
import com.dropbox.core.v2.team.MemberProfile;
import com.dropbox.core.v2.team.TeamMemberStatus;
import com.dropbox.core.v2.team.TeamMembershipType;
import com.dropbox.core.v2.users.Name;
import com.google.android.gms.common.Scopes;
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
public class TeamMemberProfile extends MemberProfile {
    protected final List<String> groups;
    protected final String memberFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends MemberProfile.Builder {
        protected final List<String> groups;
        protected final String memberFolderId;

        public Builder(String str, String str2, boolean z, TeamMemberStatus teamMemberStatus, Name name, TeamMembershipType teamMembershipType, List<String> list, String str3) {
            super(str, str2, z, teamMemberStatus, name, teamMembershipType);
            if (list == null) {
                jk.m6316("Required value for 'groups' is null");
                throw null;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'groups' is null");
                    throw null;
                }
            }
            this.groups = list;
            if (str3 == null) {
                jk.m6316("Required value for 'memberFolderId' is null");
                throw null;
            }
            if (Pattern.matches("[-_0-9a-zA-Z:]+", str3)) {
                this.memberFolderId = str3;
            } else {
                jk.m6316("String 'memberFolderId' does not match pattern");
                throw null;
            }
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public TeamMemberProfile build() {
            return new TeamMemberProfile(this.teamMemberId, this.email, this.emailVerified, this.status, this.name, this.membershipType, this.groups, this.memberFolderId, this.externalId, this.accountId, this.secondaryEmails, this.invitedOn, this.joinedOn, this.suspendedOn, this.persistentId, this.isDirectoryRestricted, this.profilePhotoUrl);
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public Builder withAccountId(String str) {
            super.withAccountId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public Builder withExternalId(String str) {
            super.withExternalId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public Builder withInvitedOn(Date date) {
            super.withInvitedOn(date);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public Builder withIsDirectoryRestricted(Boolean bool) {
            super.withIsDirectoryRestricted(bool);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public Builder withJoinedOn(Date date) {
            super.withJoinedOn(date);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public Builder withPersistentId(String str) {
            super.withPersistentId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public Builder withProfilePhotoUrl(String str) {
            super.withProfilePhotoUrl(str);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public /* bridge */ /* synthetic */ MemberProfile.Builder withSecondaryEmails(List list) {
            return withSecondaryEmails((List<SecondaryEmail>) list);
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public Builder withSecondaryEmails(List<SecondaryEmail> list) {
            super.withSecondaryEmails(list);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberProfile.Builder
        public Builder withSuspendedOn(Date date) {
            super.withSuspendedOn(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamMemberProfile> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMemberProfile deserialize(f61 f61Var, boolean z) {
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
                String str2 = null;
                String str3 = null;
                TeamMemberStatus teamMemberStatus = null;
                Name name = null;
                TeamMembershipType teamMembershipType = null;
                List list = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                List list2 = null;
                Date date = null;
                Date date2 = null;
                Date date3 = null;
                String str7 = null;
                Boolean bool2 = null;
                String str8 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_member_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if (Scopes.EMAIL.equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("email_verified".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("status".equals(mo4081)) {
                        teamMemberStatus = TeamMemberStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        name = Name.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("membership_type".equals(mo4081)) {
                        teamMembershipType = TeamMembershipType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("groups".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("member_folder_id".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("external_id".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("account_id".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("secondary_emails".equals(mo4081)) {
                        list2 = (List) StoneSerializers.nullable(StoneSerializers.list(SecondaryEmail.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("invited_on".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("joined_on".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else if ("suspended_on".equals(mo4081)) {
                        date3 = (Date) vs1.m9743(f61Var);
                    } else if ("persistent_id".equals(mo4081)) {
                        str7 = (String) zw1.m10448(f61Var);
                    } else if ("is_directory_restricted".equals(mo4081)) {
                        bool2 = (Boolean) zw1.m10456(f61Var);
                    } else if ("profile_photo_url".equals(mo4081)) {
                        str8 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"team_member_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"email\" missing.";
                } else if (bool == null) {
                    m5288 = "Required field \"email_verified\" missing.";
                } else if (teamMemberStatus == null) {
                    m5288 = "Required field \"status\" missing.";
                } else if (name == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (teamMembershipType == null) {
                    m5288 = "Required field \"membership_type\" missing.";
                } else if (list == null) {
                    m5288 = "Required field \"groups\" missing.";
                } else {
                    if (str4 != null) {
                        TeamMemberProfile teamMemberProfile = new TeamMemberProfile(str2, str3, bool.booleanValue(), teamMemberStatus, name, teamMembershipType, list, str4, str5, str6, list2, date, date2, date3, str7, bool2, str8);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamMemberProfile, teamMemberProfile.toStringMultiline());
                        return teamMemberProfile;
                    }
                    m5288 = "Required field \"member_folder_id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMemberProfile teamMemberProfile, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_member_id");
            zw1.m10443(zw1.m10459(StoneSerializers.string(), teamMemberProfile.teamMemberId, w51Var, Scopes.EMAIL), teamMemberProfile.email, w51Var, "email_verified").serialize((StoneSerializer) Boolean.valueOf(teamMemberProfile.emailVerified), w51Var);
            w51Var.mo5803("status");
            TeamMemberStatus.Serializer.INSTANCE.serialize(teamMemberProfile.status, w51Var);
            w51Var.mo5803("name");
            Name.Serializer.INSTANCE.serialize((Name.Serializer) teamMemberProfile.name, w51Var);
            w51Var.mo5803("membership_type");
            TeamMembershipType.Serializer.INSTANCE.serialize(teamMemberProfile.membershipType, w51Var);
            vs1.m9753("groups", w51Var).serialize((StoneSerializer) teamMemberProfile.groups, w51Var);
            w51Var.mo5803("member_folder_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) teamMemberProfile.memberFolderId, w51Var);
            if (teamMemberProfile.externalId != null) {
                zw1.m10447("external_id", w51Var).serialize((StoneSerializer) teamMemberProfile.externalId, w51Var);
            }
            if (teamMemberProfile.accountId != null) {
                zw1.m10447("account_id", w51Var).serialize((StoneSerializer) teamMemberProfile.accountId, w51Var);
            }
            if (teamMemberProfile.secondaryEmails != null) {
                w51Var.mo5803("secondary_emails");
                StoneSerializers.nullable(StoneSerializers.list(SecondaryEmail.Serializer.INSTANCE)).serialize((StoneSerializer) teamMemberProfile.secondaryEmails, w51Var);
            }
            if (teamMemberProfile.invitedOn != null) {
                vs1.m9740("invited_on", w51Var).serialize((StoneSerializer) teamMemberProfile.invitedOn, w51Var);
            }
            if (teamMemberProfile.joinedOn != null) {
                vs1.m9740("joined_on", w51Var).serialize((StoneSerializer) teamMemberProfile.joinedOn, w51Var);
            }
            if (teamMemberProfile.suspendedOn != null) {
                vs1.m9740("suspended_on", w51Var).serialize((StoneSerializer) teamMemberProfile.suspendedOn, w51Var);
            }
            if (teamMemberProfile.persistentId != null) {
                zw1.m10447("persistent_id", w51Var).serialize((StoneSerializer) teamMemberProfile.persistentId, w51Var);
            }
            if (teamMemberProfile.isDirectoryRestricted != null) {
                zw1.m10453("is_directory_restricted", w51Var).serialize((StoneSerializer) teamMemberProfile.isDirectoryRestricted, w51Var);
            }
            if (teamMemberProfile.profilePhotoUrl != null) {
                zw1.m10447("profile_photo_url", w51Var).serialize((StoneSerializer) teamMemberProfile.profilePhotoUrl, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMemberProfile(String str, String str2, boolean z, TeamMemberStatus teamMemberStatus, Name name, TeamMembershipType teamMembershipType, List<String> list, String str3) {
        this(str, str2, z, teamMemberStatus, name, teamMembershipType, list, str3, null, null, null, null, null, null, null, null, null);
    }

    public TeamMemberProfile(String str, String str2, boolean z, TeamMemberStatus teamMemberStatus, Name name, TeamMembershipType teamMembershipType, List<String> list, String str3, String str4, String str5, List<SecondaryEmail> list2, Date date, Date date2, Date date3, String str6, Boolean bool, String str7) {
        super(str, str2, z, teamMemberStatus, name, teamMembershipType, str4, str5, list2, date, date2, date3, str6, bool, str7);
        if (list == null) {
            jk.m6316("Required value for 'groups' is null");
            throw null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'groups' is null");
                throw null;
            }
        }
        this.groups = list;
        if (str3 == null) {
            jk.m6316("Required value for 'memberFolderId' is null");
            throw null;
        }
        if (Pattern.matches("[-_0-9a-zA-Z:]+", str3)) {
            this.memberFolderId = str3;
        } else {
            jk.m6316("String 'memberFolderId' does not match pattern");
            throw null;
        }
    }

    public static Builder newBuilder(String str, String str2, boolean z, TeamMemberStatus teamMemberStatus, Name name, TeamMembershipType teamMembershipType, List<String> list, String str3) {
        return new Builder(str, str2, z, teamMemberStatus, name, teamMembershipType, list, str3);
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public boolean equals(Object obj) {
        TeamMemberProfile teamMemberProfile;
        String str;
        String str2;
        String str3;
        String str4;
        TeamMemberStatus teamMemberStatus;
        TeamMemberStatus teamMemberStatus2;
        Name name;
        Name name2;
        TeamMembershipType teamMembershipType;
        TeamMembershipType teamMembershipType2;
        List<String> list;
        List<String> list2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        List<SecondaryEmail> list3;
        List<SecondaryEmail> list4;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        Date date5;
        Date date6;
        String str11;
        String str12;
        Boolean bool;
        Boolean bool2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.teamMemberId) == (str2 = (teamMemberProfile = (TeamMemberProfile) obj).teamMemberId) || str.equals(str2)) && (((str3 = this.email) == (str4 = teamMemberProfile.email) || str3.equals(str4)) && this.emailVerified == teamMemberProfile.emailVerified && (((teamMemberStatus = this.status) == (teamMemberStatus2 = teamMemberProfile.status) || teamMemberStatus.equals(teamMemberStatus2)) && (((name = this.name) == (name2 = teamMemberProfile.name) || name.equals(name2)) && (((teamMembershipType = this.membershipType) == (teamMembershipType2 = teamMemberProfile.membershipType) || teamMembershipType.equals(teamMembershipType2)) && (((list = this.groups) == (list2 = teamMemberProfile.groups) || list.equals(list2)) && (((str5 = this.memberFolderId) == (str6 = teamMemberProfile.memberFolderId) || str5.equals(str6)) && (((str7 = this.externalId) == (str8 = teamMemberProfile.externalId) || (str7 != null && str7.equals(str8))) && (((str9 = this.accountId) == (str10 = teamMemberProfile.accountId) || (str9 != null && str9.equals(str10))) && (((list3 = this.secondaryEmails) == (list4 = teamMemberProfile.secondaryEmails) || (list3 != null && list3.equals(list4))) && (((date = this.invitedOn) == (date2 = teamMemberProfile.invitedOn) || (date != null && date.equals(date2))) && (((date3 = this.joinedOn) == (date4 = teamMemberProfile.joinedOn) || (date3 != null && date3.equals(date4))) && (((date5 = this.suspendedOn) == (date6 = teamMemberProfile.suspendedOn) || (date5 != null && date5.equals(date6))) && (((str11 = this.persistentId) == (str12 = teamMemberProfile.persistentId) || (str11 != null && str11.equals(str12))) && ((bool = this.isDirectoryRestricted) == (bool2 = teamMemberProfile.isDirectoryRestricted) || (bool != null && bool.equals(bool2)))))))))))))))))) {
            String str13 = this.profilePhotoUrl;
            String str14 = teamMemberProfile.profilePhotoUrl;
            if (str13 == str14) {
                return true;
            }
            if (str13 != null && str13.equals(str14)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public String getAccountId() {
        return this.accountId;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public String getEmail() {
        return this.email;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public boolean getEmailVerified() {
        return this.emailVerified;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public String getExternalId() {
        return this.externalId;
    }

    public List<String> getGroups() {
        return this.groups;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public Date getInvitedOn() {
        return this.invitedOn;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public Boolean getIsDirectoryRestricted() {
        return this.isDirectoryRestricted;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public Date getJoinedOn() {
        return this.joinedOn;
    }

    public String getMemberFolderId() {
        return this.memberFolderId;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public TeamMembershipType getMembershipType() {
        return this.membershipType;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public Name getName() {
        return this.name;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public String getPersistentId() {
        return this.persistentId;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public List<SecondaryEmail> getSecondaryEmails() {
        return this.secondaryEmails;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public TeamMemberStatus getStatus() {
        return this.status;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public Date getSuspendedOn() {
        return this.suspendedOn;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.groups, this.memberFolderId});
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.MemberProfile
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
