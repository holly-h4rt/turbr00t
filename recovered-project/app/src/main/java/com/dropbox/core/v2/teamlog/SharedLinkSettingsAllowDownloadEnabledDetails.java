package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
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
public class SharedLinkSettingsAllowDownloadEnabledDetails {
    protected final AccessLevel sharedContentAccessLevel;
    protected final String sharedContentLink;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedLinkSettingsAllowDownloadEnabledDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedLinkSettingsAllowDownloadEnabledDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedLinkSettingsAllowDownloadEnabledDetails sharedLinkSettingsAllowDownloadEnabledDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccessLevel accessLevel = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_content_access_level".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("shared_content_link".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessLevel != null) {
                    sharedLinkSettingsAllowDownloadEnabledDetails = new SharedLinkSettingsAllowDownloadEnabledDetails(accessLevel, str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedLinkSettingsAllowDownloadEnabledDetails, sharedLinkSettingsAllowDownloadEnabledDetails.toStringMultiline());
                    return sharedLinkSettingsAllowDownloadEnabledDetails;
                }
                m5288 = "Required field \"shared_content_access_level\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedLinkSettingsAllowDownloadEnabledDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedLinkSettingsAllowDownloadEnabledDetails sharedLinkSettingsAllowDownloadEnabledDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_content_access_level");
            AccessLevel.Serializer.INSTANCE.serialize(sharedLinkSettingsAllowDownloadEnabledDetails.sharedContentAccessLevel, w51Var);
            if (sharedLinkSettingsAllowDownloadEnabledDetails.sharedContentLink != null) {
                zw1.m10447("shared_content_link", w51Var).serialize((StoneSerializer) sharedLinkSettingsAllowDownloadEnabledDetails.sharedContentLink, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedLinkSettingsAllowDownloadEnabledDetails(AccessLevel accessLevel) {
        this(accessLevel, null);
    }

    public SharedLinkSettingsAllowDownloadEnabledDetails(AccessLevel accessLevel, String str) {
        if (accessLevel == null) {
            jk.m6316("Required value for 'sharedContentAccessLevel' is null");
            throw null;
        }
        this.sharedContentAccessLevel = accessLevel;
        this.sharedContentLink = str;
    }

    public boolean equals(Object obj) {
        SharedLinkSettingsAllowDownloadEnabledDetails sharedLinkSettingsAllowDownloadEnabledDetails;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((accessLevel = this.sharedContentAccessLevel) == (accessLevel2 = (sharedLinkSettingsAllowDownloadEnabledDetails = (SharedLinkSettingsAllowDownloadEnabledDetails) obj).sharedContentAccessLevel) || accessLevel.equals(accessLevel2))) {
            String str = this.sharedContentLink;
            String str2 = sharedLinkSettingsAllowDownloadEnabledDetails.sharedContentLink;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public AccessLevel getSharedContentAccessLevel() {
        return this.sharedContentAccessLevel;
    }

    public String getSharedContentLink() {
        return this.sharedContentLink;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedContentAccessLevel, this.sharedContentLink});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
