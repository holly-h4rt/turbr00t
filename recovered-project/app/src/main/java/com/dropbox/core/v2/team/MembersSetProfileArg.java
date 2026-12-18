package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.UserSelectorArg;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersSetProfileArg {
    protected final String newEmail;
    protected final String newExternalId;
    protected final String newGivenName;
    protected final Boolean newIsDirectoryRestricted;
    protected final String newPersistentId;
    protected final String newSurname;
    protected final UserSelectorArg user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String newEmail;
        protected String newExternalId;
        protected String newGivenName;
        protected Boolean newIsDirectoryRestricted;
        protected String newPersistentId;
        protected String newSurname;
        protected final UserSelectorArg user;

        public Builder(UserSelectorArg userSelectorArg) {
            if (userSelectorArg == null) {
                jk.m6316("Required value for 'user' is null");
                throw null;
            }
            this.user = userSelectorArg;
            this.newEmail = null;
            this.newExternalId = null;
            this.newGivenName = null;
            this.newSurname = null;
            this.newPersistentId = null;
            this.newIsDirectoryRestricted = null;
        }

        public MembersSetProfileArg build() {
            return new MembersSetProfileArg(this.user, this.newEmail, this.newExternalId, this.newGivenName, this.newSurname, this.newPersistentId, this.newIsDirectoryRestricted);
        }

        public Builder withNewEmail(String str) {
            String str2;
            if (str != null) {
                if (str.length() <= 255) {
                    str2 = Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str) ? "String 'newEmail' is longer than 255" : "String 'newEmail' does not match pattern";
                }
                jk.m6316(str2);
                return null;
            }
            this.newEmail = str;
            return this;
        }

        public Builder withNewExternalId(String str) {
            if (str == null || str.length() <= 64) {
                this.newExternalId = str;
                return this;
            }
            jk.m6316("String 'newExternalId' is longer than 64");
            return null;
        }

        public Builder withNewGivenName(String str) {
            String str2;
            if (str != null) {
                if (str.length() <= 100) {
                    str2 = Pattern.matches("[^/:?*<>\"|]*", str) ? "String 'newGivenName' is longer than 100" : "String 'newGivenName' does not match pattern";
                }
                jk.m6316(str2);
                return null;
            }
            this.newGivenName = str;
            return this;
        }

        public Builder withNewIsDirectoryRestricted(Boolean bool) {
            this.newIsDirectoryRestricted = bool;
            return this;
        }

        public Builder withNewPersistentId(String str) {
            this.newPersistentId = str;
            return this;
        }

        public Builder withNewSurname(String str) {
            String str2;
            if (str != null) {
                if (str.length() <= 100) {
                    str2 = Pattern.matches("[^/:?*<>\"|]*", str) ? "String 'newSurname' is longer than 100" : "String 'newSurname' does not match pattern";
                }
                jk.m6316(str2);
                return null;
            }
            this.newSurname = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersSetProfileArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersSetProfileArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                UserSelectorArg userSelectorArg = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("user".equals(mo4081)) {
                        userSelectorArg = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_email".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("new_external_id".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("new_given_name".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("new_surname".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("new_persistent_id".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("new_is_directory_restricted".equals(mo4081)) {
                        bool = (Boolean) zw1.m10456(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userSelectorArg != null) {
                    MembersSetProfileArg membersSetProfileArg = new MembersSetProfileArg(userSelectorArg, str2, str3, str4, str5, str6, bool);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(membersSetProfileArg, membersSetProfileArg.toStringMultiline());
                    return membersSetProfileArg;
                }
                m5288 = "Required field \"user\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersSetProfileArg membersSetProfileArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user");
            UserSelectorArg.Serializer.INSTANCE.serialize(membersSetProfileArg.user, w51Var);
            if (membersSetProfileArg.newEmail != null) {
                zw1.m10447("new_email", w51Var).serialize((StoneSerializer) membersSetProfileArg.newEmail, w51Var);
            }
            if (membersSetProfileArg.newExternalId != null) {
                zw1.m10447("new_external_id", w51Var).serialize((StoneSerializer) membersSetProfileArg.newExternalId, w51Var);
            }
            if (membersSetProfileArg.newGivenName != null) {
                zw1.m10447("new_given_name", w51Var).serialize((StoneSerializer) membersSetProfileArg.newGivenName, w51Var);
            }
            if (membersSetProfileArg.newSurname != null) {
                zw1.m10447("new_surname", w51Var).serialize((StoneSerializer) membersSetProfileArg.newSurname, w51Var);
            }
            if (membersSetProfileArg.newPersistentId != null) {
                zw1.m10447("new_persistent_id", w51Var).serialize((StoneSerializer) membersSetProfileArg.newPersistentId, w51Var);
            }
            if (membersSetProfileArg.newIsDirectoryRestricted != null) {
                zw1.m10453("new_is_directory_restricted", w51Var).serialize((StoneSerializer) membersSetProfileArg.newIsDirectoryRestricted, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersSetProfileArg(UserSelectorArg userSelectorArg) {
        this(userSelectorArg, null, null, null, null, null, null);
    }

    public MembersSetProfileArg(UserSelectorArg userSelectorArg, String str, String str2, String str3, String str4, String str5, Boolean bool) {
        if (userSelectorArg == null) {
            jk.m6316("Required value for 'user' is null");
            throw null;
        }
        this.user = userSelectorArg;
        if (str != null) {
            if (str.length() > 255) {
                jk.m6316("String 'newEmail' is longer than 255");
                throw null;
            }
            if (!Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                jk.m6316("String 'newEmail' does not match pattern");
                throw null;
            }
        }
        this.newEmail = str;
        if (str2 != null && str2.length() > 64) {
            jk.m6316("String 'newExternalId' is longer than 64");
            throw null;
        }
        this.newExternalId = str2;
        if (str3 != null) {
            if (str3.length() > 100) {
                jk.m6316("String 'newGivenName' is longer than 100");
                throw null;
            }
            if (!Pattern.matches("[^/:?*<>\"|]*", str3)) {
                jk.m6316("String 'newGivenName' does not match pattern");
                throw null;
            }
        }
        this.newGivenName = str3;
        if (str4 != null) {
            if (str4.length() > 100) {
                jk.m6316("String 'newSurname' is longer than 100");
                throw null;
            }
            if (!Pattern.matches("[^/:?*<>\"|]*", str4)) {
                jk.m6316("String 'newSurname' does not match pattern");
                throw null;
            }
        }
        this.newSurname = str4;
        this.newPersistentId = str5;
        this.newIsDirectoryRestricted = bool;
    }

    public static Builder newBuilder(UserSelectorArg userSelectorArg) {
        return new Builder(userSelectorArg);
    }

    public boolean equals(Object obj) {
        MembersSetProfileArg membersSetProfileArg;
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((userSelectorArg = this.user) == (userSelectorArg2 = (membersSetProfileArg = (MembersSetProfileArg) obj).user) || userSelectorArg.equals(userSelectorArg2)) && (((str = this.newEmail) == (str2 = membersSetProfileArg.newEmail) || (str != null && str.equals(str2))) && (((str3 = this.newExternalId) == (str4 = membersSetProfileArg.newExternalId) || (str3 != null && str3.equals(str4))) && (((str5 = this.newGivenName) == (str6 = membersSetProfileArg.newGivenName) || (str5 != null && str5.equals(str6))) && (((str7 = this.newSurname) == (str8 = membersSetProfileArg.newSurname) || (str7 != null && str7.equals(str8))) && ((str9 = this.newPersistentId) == (str10 = membersSetProfileArg.newPersistentId) || (str9 != null && str9.equals(str10))))))))) {
            Boolean bool = this.newIsDirectoryRestricted;
            Boolean bool2 = membersSetProfileArg.newIsDirectoryRestricted;
            if (bool == bool2) {
                return true;
            }
            if (bool != null && bool.equals(bool2)) {
                return true;
            }
        }
        return false;
    }

    public String getNewEmail() {
        return this.newEmail;
    }

    public String getNewExternalId() {
        return this.newExternalId;
    }

    public String getNewGivenName() {
        return this.newGivenName;
    }

    public Boolean getNewIsDirectoryRestricted() {
        return this.newIsDirectoryRestricted;
    }

    public String getNewPersistentId() {
        return this.newPersistentId;
    }

    public String getNewSurname() {
        return this.newSurname;
    }

    public UserSelectorArg getUser() {
        return this.user;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.user, this.newEmail, this.newExternalId, this.newGivenName, this.newSurname, this.newPersistentId, this.newIsDirectoryRestricted});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
