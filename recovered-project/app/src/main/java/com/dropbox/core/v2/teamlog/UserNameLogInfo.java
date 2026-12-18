package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
/* loaded from: classes2.dex */
public class UserNameLogInfo {
    protected final String givenName;
    protected final String locale;
    protected final String surname;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<UserNameLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserNameLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UserNameLogInfo userNameLogInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("given_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("surname".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("locale".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"given_name\" missing.";
                } else {
                    if (str3 != null) {
                        userNameLogInfo = new UserNameLogInfo(str2, str3, str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(userNameLogInfo, userNameLogInfo.toStringMultiline());
                        return userNameLogInfo;
                    }
                    m5288 = "Required field \"surname\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return userNameLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserNameLogInfo userNameLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("given_name");
            zw1.m10459(StoneSerializers.string(), userNameLogInfo.givenName, w51Var, "surname").serialize((StoneSerializer) userNameLogInfo.surname, w51Var);
            if (userNameLogInfo.locale != null) {
                zw1.m10447("locale", w51Var).serialize((StoneSerializer) userNameLogInfo.locale, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserNameLogInfo(String str, String str2) {
        this(str, str2, null);
    }

    public UserNameLogInfo(String str, String str2, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'givenName' is null");
            throw null;
        }
        this.givenName = str;
        if (str2 == null) {
            jk.m6316("Required value for 'surname' is null");
            throw null;
        }
        this.surname = str2;
        this.locale = str3;
    }

    public boolean equals(Object obj) {
        UserNameLogInfo userNameLogInfo;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.givenName) == (str2 = (userNameLogInfo = (UserNameLogInfo) obj).givenName) || str.equals(str2)) && ((str3 = this.surname) == (str4 = userNameLogInfo.surname) || str3.equals(str4)))) {
            String str5 = this.locale;
            String str6 = userNameLogInfo.locale;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public String getGivenName() {
        return this.givenName;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getSurname() {
        return this.surname;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.givenName, this.surname, this.locale});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
