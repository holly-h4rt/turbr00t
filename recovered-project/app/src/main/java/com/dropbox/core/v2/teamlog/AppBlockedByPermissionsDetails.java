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
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AppBlockedByPermissionsDetails {
    protected final AppLogInfo appInfo;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<AppBlockedByPermissionsDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AppBlockedByPermissionsDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AppBlockedByPermissionsDetails appBlockedByPermissionsDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AppLogInfo appLogInfo = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("app_info", f61Var)) {
                        appLogInfo = AppLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (appLogInfo != null) {
                    appBlockedByPermissionsDetails = new AppBlockedByPermissionsDetails(appLogInfo);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(appBlockedByPermissionsDetails, appBlockedByPermissionsDetails.toStringMultiline());
                    return appBlockedByPermissionsDetails;
                }
                m5288 = "Required field \"app_info\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return appBlockedByPermissionsDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AppBlockedByPermissionsDetails appBlockedByPermissionsDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("app_info");
            AppLogInfo.Serializer.INSTANCE.serialize((AppLogInfo.Serializer) appBlockedByPermissionsDetails.appInfo, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AppBlockedByPermissionsDetails(AppLogInfo appLogInfo) {
        if (appLogInfo != null) {
            this.appInfo = appLogInfo;
        } else {
            jk.m6316("Required value for 'appInfo' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        AppLogInfo appLogInfo;
        AppLogInfo appLogInfo2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((appLogInfo = this.appInfo) == (appLogInfo2 = ((AppBlockedByPermissionsDetails) obj).appInfo) || appLogInfo.equals(appLogInfo2));
        }
        return true;
    }

    public AppLogInfo getAppInfo() {
        return this.appInfo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.appInfo});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
