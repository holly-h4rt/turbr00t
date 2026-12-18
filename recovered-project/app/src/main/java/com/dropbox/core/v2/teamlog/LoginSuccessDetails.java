package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.LoginMethod;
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
public class LoginSuccessDetails {
    protected final Boolean isEmmManaged;
    protected final LoginMethod loginMethod;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<LoginSuccessDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LoginSuccessDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LoginSuccessDetails loginSuccessDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                LoginMethod loginMethod = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("login_method".equals(mo4081)) {
                        loginMethod = LoginMethod.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("is_emm_managed".equals(mo4081)) {
                        bool = (Boolean) zw1.m10456(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (loginMethod != null) {
                    loginSuccessDetails = new LoginSuccessDetails(loginMethod, bool);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(loginSuccessDetails, loginSuccessDetails.toStringMultiline());
                    return loginSuccessDetails;
                }
                m5288 = "Required field \"login_method\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return loginSuccessDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LoginSuccessDetails loginSuccessDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("login_method");
            LoginMethod.Serializer.INSTANCE.serialize(loginSuccessDetails.loginMethod, w51Var);
            if (loginSuccessDetails.isEmmManaged != null) {
                zw1.m10453("is_emm_managed", w51Var).serialize((StoneSerializer) loginSuccessDetails.isEmmManaged, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LoginSuccessDetails(LoginMethod loginMethod) {
        this(loginMethod, null);
    }

    public LoginSuccessDetails(LoginMethod loginMethod, Boolean bool) {
        this.isEmmManaged = bool;
        if (loginMethod != null) {
            this.loginMethod = loginMethod;
        } else {
            jk.m6316("Required value for 'loginMethod' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        LoginSuccessDetails loginSuccessDetails;
        LoginMethod loginMethod;
        LoginMethod loginMethod2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((loginMethod = this.loginMethod) == (loginMethod2 = (loginSuccessDetails = (LoginSuccessDetails) obj).loginMethod) || loginMethod.equals(loginMethod2))) {
            Boolean bool = this.isEmmManaged;
            Boolean bool2 = loginSuccessDetails.isEmmManaged;
            if (bool == bool2) {
                return true;
            }
            if (bool != null && bool.equals(bool2)) {
                return true;
            }
        }
        return false;
    }

    public Boolean getIsEmmManaged() {
        return this.isEmmManaged;
    }

    public LoginMethod getLoginMethod() {
        return this.loginMethod;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.isEmmManaged, this.loginMethod});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
