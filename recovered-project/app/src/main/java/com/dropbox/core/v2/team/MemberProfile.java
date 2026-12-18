package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.secondaryemails.SecondaryEmail;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MemberProfile {
    protected final String accountId;
    protected final String email;
    protected final boolean emailVerified;
    protected final String externalId;
    protected final Date invitedOn;
    protected final Boolean isDirectoryRestricted;
    protected final Date joinedOn;
    protected final TeamMembershipType membershipType;
    protected final Name name;
    protected final String persistentId;
    protected final String profilePhotoUrl;
    protected final List<SecondaryEmail> secondaryEmails;
    protected final TeamMemberStatus status;
    protected final Date suspendedOn;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String accountId;
        protected final String email;
        protected final boolean emailVerified;
        protected String externalId;
        protected Date invitedOn;
        protected Boolean isDirectoryRestricted;
        protected Date joinedOn;
        protected final TeamMembershipType membershipType;
        protected final Name name;
        protected String persistentId;
        protected String profilePhotoUrl;
        protected List<SecondaryEmail> secondaryEmails;
        protected final TeamMemberStatus status;
        protected Date suspendedOn;
        protected final String teamMemberId;

        public Builder(String str, String str2, boolean z, TeamMemberStatus teamMemberStatus, Name name, TeamMembershipType teamMembershipType) {
            if (str == null) {
                jk.m6316("Required value for 'teamMemberId' is null");
                throw null;
            }
            this.teamMemberId = str;
            if (str2 == null) {
                jk.m6316("Required value for 'email' is null");
                throw null;
            }
            this.email = str2;
            this.emailVerified = z;
            if (teamMemberStatus == null) {
                jk.m6316("Required value for 'status' is null");
                throw null;
            }
            this.status = teamMemberStatus;
            if (name == null) {
                jk.m6316("Required value for 'name' is null");
                throw null;
            }
            this.name = name;
            if (teamMembershipType == null) {
                jk.m6316("Required value for 'membershipType' is null");
                throw null;
            }
            this.membershipType = teamMembershipType;
            this.externalId = null;
            this.accountId = null;
            this.secondaryEmails = null;
            this.invitedOn = null;
            this.joinedOn = null;
            this.suspendedOn = null;
            this.persistentId = null;
            this.isDirectoryRestricted = null;
            this.profilePhotoUrl = null;
        }

        public MemberProfile build() {
            return new MemberProfile(this.teamMemberId, this.email, this.emailVerified, this.status, this.name, this.membershipType, this.externalId, this.accountId, this.secondaryEmails, this.invitedOn, this.joinedOn, this.suspendedOn, this.persistentId, this.isDirectoryRestricted, this.profilePhotoUrl);
        }

        public Builder withAccountId(String str) {
            String str2;
            if (str != null) {
                if (str.length() >= 40) {
                    str2 = str.length() > 40 ? "String 'accountId' is longer than 40" : "String 'accountId' is shorter than 40";
                }
                jk.m6316(str2);
                return null;
            }
            this.accountId = str;
            return this;
        }

        public Builder withExternalId(String str) {
            this.externalId = str;
            return this;
        }

        public Builder withInvitedOn(Date date) {
            this.invitedOn = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withIsDirectoryRestricted(Boolean bool) {
            this.isDirectoryRestricted = bool;
            return this;
        }

        public Builder withJoinedOn(Date date) {
            this.joinedOn = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withPersistentId(String str) {
            this.persistentId = str;
            return this;
        }

        public Builder withProfilePhotoUrl(String str) {
            this.profilePhotoUrl = str;
            return this;
        }

        public Builder withSecondaryEmails(List<SecondaryEmail> list) {
            if (list != null) {
                Iterator<SecondaryEmail> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'secondaryEmails' is null");
                        return null;
                    }
                }
            }
            this.secondaryEmails = list;
            return this;
        }

        public Builder withSuspendedOn(Date date) {
            this.suspendedOn = LangUtil.truncateMillis(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MemberProfile> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberProfile deserialize(f61 f61Var, boolean z) {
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
                String str4 = null;
                String str5 = null;
                List list = null;
                Date date = null;
                Date date2 = null;
                Date date3 = null;
                String str6 = null;
                Boolean bool2 = null;
                String str7 = null;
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
                    } else if ("external_id".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("account_id".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("secondary_emails".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(SecondaryEmail.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("invited_on".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("joined_on".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else if ("suspended_on".equals(mo4081)) {
                        date3 = (Date) vs1.m9743(f61Var);
                    } else if ("persistent_id".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("is_directory_restricted".equals(mo4081)) {
                        bool2 = (Boolean) zw1.m10456(f61Var);
                    } else if ("profile_photo_url".equals(mo4081)) {
                        str7 = (String) zw1.m10448(f61Var);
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
                } else {
                    if (teamMembershipType != null) {
                        MemberProfile memberProfile = new MemberProfile(str2, str3, bool.booleanValue(), teamMemberStatus, name, teamMembershipType, str4, str5, list, date, date2, date3, str6, bool2, str7);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(memberProfile, memberProfile.toStringMultiline());
                        return memberProfile;
                    }
                    m5288 = "Required field \"membership_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberProfile memberProfile, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_member_id");
            zw1.m10443(zw1.m10459(StoneSerializers.string(), memberProfile.teamMemberId, w51Var, Scopes.EMAIL), memberProfile.email, w51Var, "email_verified").serialize((StoneSerializer) Boolean.valueOf(memberProfile.emailVerified), w51Var);
            w51Var.mo5803("status");
            TeamMemberStatus.Serializer.INSTANCE.serialize(memberProfile.status, w51Var);
            w51Var.mo5803("name");
            Name.Serializer.INSTANCE.serialize((Name.Serializer) memberProfile.name, w51Var);
            w51Var.mo5803("membership_type");
            TeamMembershipType.Serializer.INSTANCE.serialize(memberProfile.membershipType, w51Var);
            if (memberProfile.externalId != null) {
                zw1.m10447("external_id", w51Var).serialize((StoneSerializer) memberProfile.externalId, w51Var);
            }
            if (memberProfile.accountId != null) {
                zw1.m10447("account_id", w51Var).serialize((StoneSerializer) memberProfile.accountId, w51Var);
            }
            if (memberProfile.secondaryEmails != null) {
                w51Var.mo5803("secondary_emails");
                StoneSerializers.nullable(StoneSerializers.list(SecondaryEmail.Serializer.INSTANCE)).serialize((StoneSerializer) memberProfile.secondaryEmails, w51Var);
            }
            if (memberProfile.invitedOn != null) {
                vs1.m9740("invited_on", w51Var).serialize((StoneSerializer) memberProfile.invitedOn, w51Var);
            }
            if (memberProfile.joinedOn != null) {
                vs1.m9740("joined_on", w51Var).serialize((StoneSerializer) memberProfile.joinedOn, w51Var);
            }
            if (memberProfile.suspendedOn != null) {
                vs1.m9740("suspended_on", w51Var).serialize((StoneSerializer) memberProfile.suspendedOn, w51Var);
            }
            if (memberProfile.persistentId != null) {
                zw1.m10447("persistent_id", w51Var).serialize((StoneSerializer) memberProfile.persistentId, w51Var);
            }
            if (memberProfile.isDirectoryRestricted != null) {
                zw1.m10453("is_directory_restricted", w51Var).serialize((StoneSerializer) memberProfile.isDirectoryRestricted, w51Var);
            }
            if (memberProfile.profilePhotoUrl != null) {
                zw1.m10447("profile_photo_url", w51Var).serialize((StoneSerializer) memberProfile.profilePhotoUrl, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberProfile(String str, String str2, boolean z, TeamMemberStatus teamMemberStatus, Name name, TeamMembershipType teamMembershipType) {
        this(str, str2, z, teamMemberStatus, name, teamMembershipType, null, null, null, null, null, null, null, null, null);
    }

    public MemberProfile(String str, String str2, boolean z, TeamMemberStatus teamMemberStatus, Name name, TeamMembershipType teamMembershipType, String str3, String str4, List<SecondaryEmail> list, Date date, Date date2, Date date3, String str5, Boolean bool, String str6) {
        if (str == null) {
            jk.m6316("Required value for 'teamMemberId' is null");
            throw null;
        }
        this.teamMemberId = str;
        this.externalId = str3;
        if (str4 != null) {
            if (str4.length() < 40) {
                jk.m6316("String 'accountId' is shorter than 40");
                throw null;
            }
            if (str4.length() > 40) {
                jk.m6316("String 'accountId' is longer than 40");
                throw null;
            }
        }
        this.accountId = str4;
        if (str2 == null) {
            jk.m6316("Required value for 'email' is null");
            throw null;
        }
        this.email = str2;
        this.emailVerified = z;
        if (list != null) {
            Iterator<SecondaryEmail> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'secondaryEmails' is null");
                    throw null;
                }
            }
        }
        this.secondaryEmails = list;
        if (teamMemberStatus == null) {
            jk.m6316("Required value for 'status' is null");
            throw null;
        }
        this.status = teamMemberStatus;
        if (name == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = name;
        if (teamMembershipType == null) {
            jk.m6316("Required value for 'membershipType' is null");
            throw null;
        }
        this.membershipType = teamMembershipType;
        this.invitedOn = LangUtil.truncateMillis(date);
        this.joinedOn = LangUtil.truncateMillis(date2);
        this.suspendedOn = LangUtil.truncateMillis(date3);
        this.persistentId = str5;
        this.isDirectoryRestricted = bool;
        this.profilePhotoUrl = str6;
    }

    public static Builder newBuilder(String str, String str2, boolean z, TeamMemberStatus teamMemberStatus, Name name, TeamMembershipType teamMembershipType) {
        return new Builder(str, str2, z, teamMemberStatus, name, teamMembershipType);
    }

    public boolean equals(Object obj) {
        MemberProfile memberProfile;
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
        String str5;
        String str6;
        String str7;
        String str8;
        List<SecondaryEmail> list;
        List<SecondaryEmail> list2;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        Date date5;
        Date date6;
        String str9;
        String str10;
        Boolean bool;
        Boolean bool2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.teamMemberId) == (str2 = (memberProfile = (MemberProfile) obj).teamMemberId) || str.equals(str2)) && (((str3 = this.email) == (str4 = memberProfile.email) || str3.equals(str4)) && this.emailVerified == memberProfile.emailVerified && (((teamMemberStatus = this.status) == (teamMemberStatus2 = memberProfile.status) || teamMemberStatus.equals(teamMemberStatus2)) && (((name = this.name) == (name2 = memberProfile.name) || name.equals(name2)) && (((teamMembershipType = this.membershipType) == (teamMembershipType2 = memberProfile.membershipType) || teamMembershipType.equals(teamMembershipType2)) && (((str5 = this.externalId) == (str6 = memberProfile.externalId) || (str5 != null && str5.equals(str6))) && (((str7 = this.accountId) == (str8 = memberProfile.accountId) || (str7 != null && str7.equals(str8))) && (((list = this.secondaryEmails) == (list2 = memberProfile.secondaryEmails) || (list != null && list.equals(list2))) && (((date = this.invitedOn) == (date2 = memberProfile.invitedOn) || (date != null && date.equals(date2))) && (((date3 = this.joinedOn) == (date4 = memberProfile.joinedOn) || (date3 != null && date3.equals(date4))) && (((date5 = this.suspendedOn) == (date6 = memberProfile.suspendedOn) || (date5 != null && date5.equals(date6))) && (((str9 = this.persistentId) == (str10 = memberProfile.persistentId) || (str9 != null && str9.equals(str10))) && ((bool = this.isDirectoryRestricted) == (bool2 = memberProfile.isDirectoryRestricted) || (bool != null && bool.equals(bool2)))))))))))))))) {
            String str11 = this.profilePhotoUrl;
            String str12 = memberProfile.profilePhotoUrl;
            if (str11 == str12) {
                return true;
            }
            if (str11 != null && str11.equals(str12)) {
                return true;
            }
        }
        return false;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getEmail() {
        return this.email;
    }

    public boolean getEmailVerified() {
        return this.emailVerified;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public Date getInvitedOn() {
        return this.invitedOn;
    }

    public Boolean getIsDirectoryRestricted() {
        return this.isDirectoryRestricted;
    }

    public Date getJoinedOn() {
        return this.joinedOn;
    }

    public TeamMembershipType getMembershipType() {
        return this.membershipType;
    }

    public Name getName() {
        return this.name;
    }

    public String getPersistentId() {
        return this.persistentId;
    }

    public String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    public List<SecondaryEmail> getSecondaryEmails() {
        return this.secondaryEmails;
    }

    public TeamMemberStatus getStatus() {
        return this.status;
    }

    public Date getSuspendedOn() {
        return this.suspendedOn;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamMemberId, this.externalId, this.accountId, this.email, Boolean.valueOf(this.emailVerified), this.secondaryEmails, this.status, this.name, this.membershipType, this.invitedOn, this.joinedOn, this.suspendedOn, this.persistentId, this.isDirectoryRestricted, this.profilePhotoUrl});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
