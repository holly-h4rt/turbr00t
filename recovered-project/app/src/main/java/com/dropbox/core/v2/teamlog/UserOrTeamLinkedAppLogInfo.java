package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AppLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class UserOrTeamLinkedAppLogInfo extends AppLogInfo {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder extends AppLogInfo.Builder {
        @Override // com.dropbox.core.v2.teamlog.AppLogInfo.Builder
        public UserOrTeamLinkedAppLogInfo build() {
            return new UserOrTeamLinkedAppLogInfo(this.appId, this.displayName);
        }

        @Override // com.dropbox.core.v2.teamlog.AppLogInfo.Builder
        public Builder withAppId(String str) {
            super.withAppId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.teamlog.AppLogInfo.Builder
        public Builder withDisplayName(String str) {
            super.withDisplayName(str);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<UserOrTeamLinkedAppLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("user_or_team_linked_app".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public UserOrTeamLinkedAppLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String str2 = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            String str3 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("app_id".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("display_name".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            UserOrTeamLinkedAppLogInfo userOrTeamLinkedAppLogInfo = new UserOrTeamLinkedAppLogInfo(str2, str3);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(userOrTeamLinkedAppLogInfo, userOrTeamLinkedAppLogInfo.toStringMultiline());
            return userOrTeamLinkedAppLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserOrTeamLinkedAppLogInfo userOrTeamLinkedAppLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("user_or_team_linked_app", w51Var);
            if (userOrTeamLinkedAppLogInfo.appId != null) {
                zw1.m10447("app_id", w51Var).serialize((StoneSerializer) userOrTeamLinkedAppLogInfo.appId, w51Var);
            }
            if (userOrTeamLinkedAppLogInfo.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) userOrTeamLinkedAppLogInfo.displayName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserOrTeamLinkedAppLogInfo() {
        this(null, null);
    }

    public UserOrTeamLinkedAppLogInfo(String str, String str2) {
        super(str, str2);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // com.dropbox.core.v2.teamlog.AppLogInfo
    public boolean equals(Object obj) {
        UserOrTeamLinkedAppLogInfo userOrTeamLinkedAppLogInfo;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.appId) == (str2 = (userOrTeamLinkedAppLogInfo = (UserOrTeamLinkedAppLogInfo) obj).appId) || (str != null && str.equals(str2)))) {
            String str3 = this.displayName;
            String str4 = userOrTeamLinkedAppLogInfo.displayName;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.teamlog.AppLogInfo
    public String getAppId() {
        return this.appId;
    }

    @Override // com.dropbox.core.v2.teamlog.AppLogInfo
    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.dropbox.core.v2.teamlog.AppLogInfo
    public int hashCode() {
        return getClass().toString().hashCode();
    }

    @Override // com.dropbox.core.v2.teamlog.AppLogInfo
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.teamlog.AppLogInfo
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
