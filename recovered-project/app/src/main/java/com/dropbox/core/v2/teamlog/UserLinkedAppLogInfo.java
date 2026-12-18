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
public class UserLinkedAppLogInfo extends AppLogInfo {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder extends AppLogInfo.Builder {
        @Override // com.dropbox.core.v2.teamlog.AppLogInfo.Builder
        public UserLinkedAppLogInfo build() {
            return new UserLinkedAppLogInfo(this.appId, this.displayName);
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
    public static class Serializer extends StructSerializer<UserLinkedAppLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("user_linked_app".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public UserLinkedAppLogInfo deserialize(f61 f61Var, boolean z) {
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
            UserLinkedAppLogInfo userLinkedAppLogInfo = new UserLinkedAppLogInfo(str2, str3);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(userLinkedAppLogInfo, userLinkedAppLogInfo.toStringMultiline());
            return userLinkedAppLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserLinkedAppLogInfo userLinkedAppLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("user_linked_app", w51Var);
            if (userLinkedAppLogInfo.appId != null) {
                zw1.m10447("app_id", w51Var).serialize((StoneSerializer) userLinkedAppLogInfo.appId, w51Var);
            }
            if (userLinkedAppLogInfo.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) userLinkedAppLogInfo.displayName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserLinkedAppLogInfo() {
        this(null, null);
    }

    public UserLinkedAppLogInfo(String str, String str2) {
        super(str, str2);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // com.dropbox.core.v2.teamlog.AppLogInfo
    public boolean equals(Object obj) {
        UserLinkedAppLogInfo userLinkedAppLogInfo;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.appId) == (str2 = (userLinkedAppLogInfo = (UserLinkedAppLogInfo) obj).appId) || (str != null && str.equals(str2)))) {
            String str3 = this.displayName;
            String str4 = userLinkedAppLogInfo.displayName;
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
