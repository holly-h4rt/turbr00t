package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FailureDetailsLogInfo;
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
public class LoginFailDetails {
    protected final FailureDetailsLogInfo errorDetails;
    protected final Boolean isEmmManaged;
    protected final LoginMethod loginMethod;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<LoginFailDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LoginFailDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LoginFailDetails loginFailDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                LoginMethod loginMethod = null;
                FailureDetailsLogInfo failureDetailsLogInfo = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("login_method".equals(mo4081)) {
                        loginMethod = LoginMethod.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("error_details".equals(mo4081)) {
                        failureDetailsLogInfo = FailureDetailsLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("is_emm_managed".equals(mo4081)) {
                        bool = (Boolean) zw1.m10456(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (loginMethod == null) {
                    m5288 = "Required field \"login_method\" missing.";
                } else {
                    if (failureDetailsLogInfo != null) {
                        loginFailDetails = new LoginFailDetails(loginMethod, failureDetailsLogInfo, bool);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(loginFailDetails, loginFailDetails.toStringMultiline());
                        return loginFailDetails;
                    }
                    m5288 = "Required field \"error_details\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return loginFailDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LoginFailDetails loginFailDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("login_method");
            LoginMethod.Serializer.INSTANCE.serialize(loginFailDetails.loginMethod, w51Var);
            w51Var.mo5803("error_details");
            FailureDetailsLogInfo.Serializer.INSTANCE.serialize((FailureDetailsLogInfo.Serializer) loginFailDetails.errorDetails, w51Var);
            if (loginFailDetails.isEmmManaged != null) {
                zw1.m10453("is_emm_managed", w51Var).serialize((StoneSerializer) loginFailDetails.isEmmManaged, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LoginFailDetails(LoginMethod loginMethod, FailureDetailsLogInfo failureDetailsLogInfo) {
        this(loginMethod, failureDetailsLogInfo, null);
    }

    public LoginFailDetails(LoginMethod loginMethod, FailureDetailsLogInfo failureDetailsLogInfo, Boolean bool) {
        this.isEmmManaged = bool;
        if (loginMethod == null) {
            jk.m6316("Required value for 'loginMethod' is null");
            throw null;
        }
        this.loginMethod = loginMethod;
        if (failureDetailsLogInfo != null) {
            this.errorDetails = failureDetailsLogInfo;
        } else {
            jk.m6316("Required value for 'errorDetails' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        LoginFailDetails loginFailDetails;
        LoginMethod loginMethod;
        LoginMethod loginMethod2;
        FailureDetailsLogInfo failureDetailsLogInfo;
        FailureDetailsLogInfo failureDetailsLogInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((loginMethod = this.loginMethod) == (loginMethod2 = (loginFailDetails = (LoginFailDetails) obj).loginMethod) || loginMethod.equals(loginMethod2)) && ((failureDetailsLogInfo = this.errorDetails) == (failureDetailsLogInfo2 = loginFailDetails.errorDetails) || failureDetailsLogInfo.equals(failureDetailsLogInfo2)))) {
            Boolean bool = this.isEmmManaged;
            Boolean bool2 = loginFailDetails.isEmmManaged;
            if (bool == bool2) {
                return true;
            }
            if (bool != null && bool.equals(bool2)) {
                return true;
            }
        }
        return false;
    }

    public FailureDetailsLogInfo getErrorDetails() {
        return this.errorDetails;
    }

    public Boolean getIsEmmManaged() {
        return this.isEmmManaged;
    }

    public LoginMethod getLoginMethod() {
        return this.loginMethod;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.isEmmManaged, this.loginMethod, this.errorDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
