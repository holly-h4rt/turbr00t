package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ExternalUserLogInfo;
import com.dropbox.core.v2.teamlog.UserLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SharedLinkShareDetails {
    protected final List<ExternalUserLogInfo> externalUsers;
    protected final UserLogInfo sharedLinkOwner;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected UserLogInfo sharedLinkOwner = null;
        protected List<ExternalUserLogInfo> externalUsers = null;

        public SharedLinkShareDetails build() {
            return new SharedLinkShareDetails(this.sharedLinkOwner, this.externalUsers);
        }

        public Builder withExternalUsers(List<ExternalUserLogInfo> list) {
            if (list != null) {
                Iterator<ExternalUserLogInfo> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'externalUsers' is null");
                        return null;
                    }
                }
            }
            this.externalUsers = list;
            return this;
        }

        public Builder withSharedLinkOwner(UserLogInfo userLogInfo) {
            this.sharedLinkOwner = userLogInfo;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedLinkShareDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedLinkShareDetails deserialize(f61 f61Var, boolean z) {
            String str;
            UserLogInfo userLogInfo = null;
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
            List list = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("shared_link_owner".equals(mo4081)) {
                    userLogInfo = (UserLogInfo) StoneSerializers.nullableStruct(UserLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("external_users".equals(mo4081)) {
                    list = (List) StoneSerializers.nullable(StoneSerializers.list(ExternalUserLogInfo.Serializer.INSTANCE)).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SharedLinkShareDetails sharedLinkShareDetails = new SharedLinkShareDetails(userLogInfo, list);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(sharedLinkShareDetails, sharedLinkShareDetails.toStringMultiline());
            return sharedLinkShareDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedLinkShareDetails sharedLinkShareDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (sharedLinkShareDetails.sharedLinkOwner != null) {
                w51Var.mo5803("shared_link_owner");
                StoneSerializers.nullableStruct(UserLogInfo.Serializer.INSTANCE).serialize((StructSerializer) sharedLinkShareDetails.sharedLinkOwner, w51Var);
            }
            if (sharedLinkShareDetails.externalUsers != null) {
                w51Var.mo5803("external_users");
                StoneSerializers.nullable(StoneSerializers.list(ExternalUserLogInfo.Serializer.INSTANCE)).serialize((StoneSerializer) sharedLinkShareDetails.externalUsers, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedLinkShareDetails() {
        this(null, null);
    }

    public SharedLinkShareDetails(UserLogInfo userLogInfo, List<ExternalUserLogInfo> list) {
        this.sharedLinkOwner = userLogInfo;
        if (list != null) {
            Iterator<ExternalUserLogInfo> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'externalUsers' is null");
                    throw null;
                }
            }
        }
        this.externalUsers = list;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        SharedLinkShareDetails sharedLinkShareDetails;
        UserLogInfo userLogInfo;
        UserLogInfo userLogInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((userLogInfo = this.sharedLinkOwner) == (userLogInfo2 = (sharedLinkShareDetails = (SharedLinkShareDetails) obj).sharedLinkOwner) || (userLogInfo != null && userLogInfo.equals(userLogInfo2)))) {
            List<ExternalUserLogInfo> list = this.externalUsers;
            List<ExternalUserLogInfo> list2 = sharedLinkShareDetails.externalUsers;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public List<ExternalUserLogInfo> getExternalUsers() {
        return this.externalUsers;
    }

    public UserLogInfo getSharedLinkOwner() {
        return this.sharedLinkOwner;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedLinkOwner, this.externalUsers});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
