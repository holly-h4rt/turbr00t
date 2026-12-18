package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TeamLinkedAppLogInfo;
import com.dropbox.core.v2.teamlog.UserLinkedAppLogInfo;
import com.dropbox.core.v2.teamlog.UserOrTeamLinkedAppLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AppLogInfo {
    protected final String appId;
    protected final String displayName;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String appId = null;
        protected String displayName = null;

        public AppLogInfo build() {
            return new AppLogInfo(this.appId, this.displayName);
        }

        public Builder withAppId(String str) {
            this.appId = str;
            return this;
        }

        public Builder withDisplayName(String str) {
            this.displayName = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<AppLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("".equals(r1) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AppLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            AppLogInfo deserialize;
            AppLogInfo appLogInfo = null;
            String str2 = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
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
                appLogInfo = new AppLogInfo(str2, str3);
            } else {
                if ("".equals(str)) {
                    deserialize = INSTANCE.deserialize(f61Var, true);
                } else if ("user_or_team_linked_app".equals(str)) {
                    deserialize = UserOrTeamLinkedAppLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                } else if ("user_linked_app".equals(str)) {
                    deserialize = UserLinkedAppLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                } else {
                    if (!"team_linked_app".equals(str)) {
                        hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                        return appLogInfo;
                    }
                    deserialize = TeamLinkedAppLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                }
                appLogInfo = deserialize;
            }
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(appLogInfo, appLogInfo.toStringMultiline());
            return appLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AppLogInfo appLogInfo, w51 w51Var, boolean z) {
            if (appLogInfo instanceof UserOrTeamLinkedAppLogInfo) {
                UserOrTeamLinkedAppLogInfo.Serializer.INSTANCE.serialize((UserOrTeamLinkedAppLogInfo) appLogInfo, w51Var, z);
                return;
            }
            if (appLogInfo instanceof UserLinkedAppLogInfo) {
                UserLinkedAppLogInfo.Serializer.INSTANCE.serialize((UserLinkedAppLogInfo) appLogInfo, w51Var, z);
                return;
            }
            if (appLogInfo instanceof TeamLinkedAppLogInfo) {
                TeamLinkedAppLogInfo.Serializer.INSTANCE.serialize((TeamLinkedAppLogInfo) appLogInfo, w51Var, z);
                return;
            }
            if (!z) {
                w51Var.mo5816();
            }
            if (appLogInfo.appId != null) {
                zw1.m10447("app_id", w51Var).serialize((StoneSerializer) appLogInfo.appId, w51Var);
            }
            if (appLogInfo.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) appLogInfo.displayName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AppLogInfo() {
        this(null, null);
    }

    public AppLogInfo(String str, String str2) {
        this.appId = str;
        this.displayName = str2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        AppLogInfo appLogInfo;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.appId) == (str2 = (appLogInfo = (AppLogInfo) obj).appId) || (str != null && str.equals(str2)))) {
            String str3 = this.displayName;
            String str4 = appLogInfo.displayName;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.appId, this.displayName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
