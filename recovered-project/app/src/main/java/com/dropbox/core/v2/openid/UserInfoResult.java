package com.dropbox.core.v2.openid;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.google.android.gms.common.Scopes;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UserInfoResult {
    protected final String email;
    protected final Boolean emailVerified;
    protected final String familyName;
    protected final String givenName;
    protected final String iss;
    protected final String sub;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String familyName = null;
        protected String givenName = null;
        protected String email = null;
        protected Boolean emailVerified = null;
        protected String iss = "";
        protected String sub = "";

        public UserInfoResult build() {
            return new UserInfoResult(this.familyName, this.givenName, this.email, this.emailVerified, this.iss, this.sub);
        }

        public Builder withEmail(String str) {
            this.email = str;
            return this;
        }

        public Builder withEmailVerified(Boolean bool) {
            this.emailVerified = bool;
            return this;
        }

        public Builder withFamilyName(String str) {
            this.familyName = str;
            return this;
        }

        public Builder withGivenName(String str) {
            this.givenName = str;
            return this;
        }

        public Builder withIss(String str) {
            if (str == null) {
                str = "";
            }
            this.iss = str;
            return this;
        }

        public Builder withSub(String str) {
            if (str == null) {
                str = "";
            }
            this.sub = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UserInfoResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserInfoResult deserialize(f61 f61Var, boolean z) {
            String str;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            String str2 = null;
            String str3 = null;
            String str4 = null;
            Boolean bool = null;
            String str5 = "";
            String str6 = str5;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("family_name".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("given_name".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else if (Scopes.EMAIL.equals(mo4081)) {
                    str4 = (String) zw1.m10448(f61Var);
                } else if ("email_verified".equals(mo4081)) {
                    bool = (Boolean) zw1.m10456(f61Var);
                } else if ("iss".equals(mo4081)) {
                    str5 = StoneSerializers.string().deserialize(f61Var);
                } else if ("sub".equals(mo4081)) {
                    str6 = StoneSerializers.string().deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            UserInfoResult userInfoResult = new UserInfoResult(str2, str3, str4, bool, str5, str6);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(userInfoResult, userInfoResult.toStringMultiline());
            return userInfoResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserInfoResult userInfoResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (userInfoResult.familyName != null) {
                zw1.m10447("family_name", w51Var).serialize((StoneSerializer) userInfoResult.familyName, w51Var);
            }
            if (userInfoResult.givenName != null) {
                zw1.m10447("given_name", w51Var).serialize((StoneSerializer) userInfoResult.givenName, w51Var);
            }
            if (userInfoResult.email != null) {
                zw1.m10447(Scopes.EMAIL, w51Var).serialize((StoneSerializer) userInfoResult.email, w51Var);
            }
            if (userInfoResult.emailVerified != null) {
                zw1.m10453("email_verified", w51Var).serialize((StoneSerializer) userInfoResult.emailVerified, w51Var);
            }
            w51Var.mo5803("iss");
            zw1.m10459(StoneSerializers.string(), userInfoResult.iss, w51Var, "sub").serialize((StoneSerializer) userInfoResult.sub, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserInfoResult() {
        this(null, null, null, null, "", "");
    }

    public UserInfoResult(String str, String str2, String str3, Boolean bool, String str4, String str5) {
        this.familyName = str;
        this.givenName = str2;
        this.email = str3;
        this.emailVerified = bool;
        if (str4 == null) {
            jk.m6316("Required value for 'iss' is null");
            throw null;
        }
        this.iss = str4;
        if (str5 != null) {
            this.sub = str5;
        } else {
            jk.m6316("Required value for 'sub' is null");
            throw null;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        UserInfoResult userInfoResult;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Boolean bool;
        Boolean bool2;
        String str7;
        String str8;
        String str9;
        String str10;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.familyName) == (str2 = (userInfoResult = (UserInfoResult) obj).familyName) || (str != null && str.equals(str2))) && (((str3 = this.givenName) == (str4 = userInfoResult.givenName) || (str3 != null && str3.equals(str4))) && (((str5 = this.email) == (str6 = userInfoResult.email) || (str5 != null && str5.equals(str6))) && (((bool = this.emailVerified) == (bool2 = userInfoResult.emailVerified) || (bool != null && bool.equals(bool2))) && (((str7 = this.iss) == (str8 = userInfoResult.iss) || str7.equals(str8)) && ((str9 = this.sub) == (str10 = userInfoResult.sub) || str9.equals(str10))))));
        }
        return true;
    }

    public String getEmail() {
        return this.email;
    }

    public Boolean getEmailVerified() {
        return this.emailVerified;
    }

    public String getFamilyName() {
        return this.familyName;
    }

    public String getGivenName() {
        return this.givenName;
    }

    public String getIss() {
        return this.iss;
    }

    public String getSub() {
        return this.sub;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.familyName, this.givenName, this.email, this.emailVerified, this.iss, this.sub});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
