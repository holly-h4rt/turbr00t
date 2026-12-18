package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.UserLogInfo;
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
public class ShmodelDisableDownloadsDetails {
    protected final UserLogInfo sharedLinkOwner;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ShmodelDisableDownloadsDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ShmodelDisableDownloadsDetails deserialize(f61 f61Var, boolean z) {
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
            while (((cu1) f61Var).f3865 == o61.f10578) {
                if (zw1.m10458("shared_link_owner", f61Var)) {
                    userLogInfo = (UserLogInfo) StoneSerializers.nullableStruct(UserLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            ShmodelDisableDownloadsDetails shmodelDisableDownloadsDetails = new ShmodelDisableDownloadsDetails(userLogInfo);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(shmodelDisableDownloadsDetails, shmodelDisableDownloadsDetails.toStringMultiline());
            return shmodelDisableDownloadsDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ShmodelDisableDownloadsDetails shmodelDisableDownloadsDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (shmodelDisableDownloadsDetails.sharedLinkOwner != null) {
                w51Var.mo5803("shared_link_owner");
                StoneSerializers.nullableStruct(UserLogInfo.Serializer.INSTANCE).serialize((StructSerializer) shmodelDisableDownloadsDetails.sharedLinkOwner, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ShmodelDisableDownloadsDetails() {
        this(null);
    }

    public ShmodelDisableDownloadsDetails(UserLogInfo userLogInfo) {
        this.sharedLinkOwner = userLogInfo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            UserLogInfo userLogInfo = this.sharedLinkOwner;
            UserLogInfo userLogInfo2 = ((ShmodelDisableDownloadsDetails) obj).sharedLinkOwner;
            if (userLogInfo == userLogInfo2) {
                return true;
            }
            if (userLogInfo != null && userLogInfo.equals(userLogInfo2)) {
                return true;
            }
        }
        return false;
    }

    public UserLogInfo getSharedLinkOwner() {
        return this.sharedLinkOwner;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedLinkOwner});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
