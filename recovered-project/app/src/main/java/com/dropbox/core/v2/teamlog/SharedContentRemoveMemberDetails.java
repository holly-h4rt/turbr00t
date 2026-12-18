package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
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
public class SharedContentRemoveMemberDetails {
    protected final AccessLevel sharedContentAccessLevel;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedContentRemoveMemberDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedContentRemoveMemberDetails deserialize(f61 f61Var, boolean z) {
            String str;
            AccessLevel accessLevel = null;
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
                if (zw1.m10458("shared_content_access_level", f61Var)) {
                    accessLevel = (AccessLevel) StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SharedContentRemoveMemberDetails sharedContentRemoveMemberDetails = new SharedContentRemoveMemberDetails(accessLevel);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(sharedContentRemoveMemberDetails, sharedContentRemoveMemberDetails.toStringMultiline());
            return sharedContentRemoveMemberDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedContentRemoveMemberDetails sharedContentRemoveMemberDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (sharedContentRemoveMemberDetails.sharedContentAccessLevel != null) {
                w51Var.mo5803("shared_content_access_level");
                StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).serialize((StoneSerializer) sharedContentRemoveMemberDetails.sharedContentAccessLevel, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedContentRemoveMemberDetails() {
        this(null);
    }

    public SharedContentRemoveMemberDetails(AccessLevel accessLevel) {
        this.sharedContentAccessLevel = accessLevel;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            AccessLevel accessLevel = this.sharedContentAccessLevel;
            AccessLevel accessLevel2 = ((SharedContentRemoveMemberDetails) obj).sharedContentAccessLevel;
            if (accessLevel == accessLevel2) {
                return true;
            }
            if (accessLevel != null && accessLevel.equals(accessLevel2)) {
                return true;
            }
        }
        return false;
    }

    public AccessLevel getSharedContentAccessLevel() {
        return this.sharedContentAccessLevel;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedContentAccessLevel});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
