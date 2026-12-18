package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.teamlog.UserLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SharedContentDownloadDetails {
    protected final AccessLevel sharedContentAccessLevel;
    protected final String sharedContentLink;
    protected final UserLogInfo sharedContentOwner;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentDownloadDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentDownloadDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedContentDownloadDetails sharedContentDownloadDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                AccessLevel accessLevel = null;
                UserLogInfo userLogInfo = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_content_link".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("shared_content_access_level".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("shared_content_owner".equals(mo4081)) {
                        userLogInfo = (UserLogInfo) StoneSerializers.nullableStruct(UserLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"shared_content_link\" missing.";
                } else {
                    if (accessLevel != null) {
                        sharedContentDownloadDetails = new SharedContentDownloadDetails(str2, accessLevel, userLogInfo);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(sharedContentDownloadDetails, sharedContentDownloadDetails.toStringMultiline());
                        return sharedContentDownloadDetails;
                    }
                    m5288 = "Required field \"shared_content_access_level\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedContentDownloadDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentDownloadDetails sharedContentDownloadDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_content_link");
            StoneSerializers.string().serialize((StoneSerializer<String>) sharedContentDownloadDetails.sharedContentLink, w51Var);
            w51Var.mo5803("shared_content_access_level");
            AccessLevel.Serializer.INSTANCE.serialize(sharedContentDownloadDetails.sharedContentAccessLevel, w51Var);
            if (sharedContentDownloadDetails.sharedContentOwner != null) {
                w51Var.mo5803("shared_content_owner");
                StoneSerializers.nullableStruct(UserLogInfo.Serializer.INSTANCE).serialize((StructSerializer) sharedContentDownloadDetails.sharedContentOwner, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentDownloadDetails(String str, AccessLevel accessLevel) {
        this(str, accessLevel, null);
    }

    public SharedContentDownloadDetails(String str, AccessLevel accessLevel, UserLogInfo userLogInfo) {
        if (str == null) {
            jk.m6316("Required value for 'sharedContentLink' is null");
            throw null;
        }
        this.sharedContentLink = str;
        this.sharedContentOwner = userLogInfo;
        if (accessLevel != null) {
            this.sharedContentAccessLevel = accessLevel;
        } else {
            jk.m6316("Required value for 'sharedContentAccessLevel' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SharedContentDownloadDetails sharedContentDownloadDetails;
        String str;
        String str2;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.sharedContentLink) == (str2 = (sharedContentDownloadDetails = (SharedContentDownloadDetails) obj).sharedContentLink) || str.equals(str2)) && ((accessLevel = this.sharedContentAccessLevel) == (accessLevel2 = sharedContentDownloadDetails.sharedContentAccessLevel) || accessLevel.equals(accessLevel2)))) {
            UserLogInfo userLogInfo = this.sharedContentOwner;
            UserLogInfo userLogInfo2 = sharedContentDownloadDetails.sharedContentOwner;
            if (userLogInfo == userLogInfo2) {
                return true;
            }
            if (userLogInfo != null && userLogInfo.equals(userLogInfo2)) {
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

    public UserLogInfo getSharedContentOwner() {
        return this.sharedContentOwner;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedContentLink, this.sharedContentOwner, this.sharedContentAccessLevel});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
