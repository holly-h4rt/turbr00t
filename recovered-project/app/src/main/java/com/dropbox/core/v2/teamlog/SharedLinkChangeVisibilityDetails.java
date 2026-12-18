package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.SharedLinkVisibility;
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
public class SharedLinkChangeVisibilityDetails {
    protected final SharedLinkVisibility newValue;
    protected final SharedLinkVisibility previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedLinkChangeVisibilityDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedLinkChangeVisibilityDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedLinkChangeVisibilityDetails sharedLinkChangeVisibilityDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SharedLinkVisibility sharedLinkVisibility = null;
                SharedLinkVisibility sharedLinkVisibility2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        sharedLinkVisibility = SharedLinkVisibility.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        sharedLinkVisibility2 = (SharedLinkVisibility) StoneSerializers.nullable(SharedLinkVisibility.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (sharedLinkVisibility != null) {
                    sharedLinkChangeVisibilityDetails = new SharedLinkChangeVisibilityDetails(sharedLinkVisibility, sharedLinkVisibility2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedLinkChangeVisibilityDetails, sharedLinkChangeVisibilityDetails.toStringMultiline());
                    return sharedLinkChangeVisibilityDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedLinkChangeVisibilityDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedLinkChangeVisibilityDetails sharedLinkChangeVisibilityDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            SharedLinkVisibility.Serializer serializer = SharedLinkVisibility.Serializer.INSTANCE;
            serializer.serialize(sharedLinkChangeVisibilityDetails.newValue, w51Var);
            if (sharedLinkChangeVisibilityDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharedLinkChangeVisibilityDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedLinkChangeVisibilityDetails(SharedLinkVisibility sharedLinkVisibility) {
        this(sharedLinkVisibility, null);
    }

    public SharedLinkChangeVisibilityDetails(SharedLinkVisibility sharedLinkVisibility, SharedLinkVisibility sharedLinkVisibility2) {
        if (sharedLinkVisibility == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = sharedLinkVisibility;
        this.previousValue = sharedLinkVisibility2;
    }

    public boolean equals(Object obj) {
        SharedLinkChangeVisibilityDetails sharedLinkChangeVisibilityDetails;
        SharedLinkVisibility sharedLinkVisibility;
        SharedLinkVisibility sharedLinkVisibility2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((sharedLinkVisibility = this.newValue) == (sharedLinkVisibility2 = (sharedLinkChangeVisibilityDetails = (SharedLinkChangeVisibilityDetails) obj).newValue) || sharedLinkVisibility.equals(sharedLinkVisibility2))) {
            SharedLinkVisibility sharedLinkVisibility3 = this.previousValue;
            SharedLinkVisibility sharedLinkVisibility4 = sharedLinkChangeVisibilityDetails.previousValue;
            if (sharedLinkVisibility3 == sharedLinkVisibility4) {
                return true;
            }
            if (sharedLinkVisibility3 != null && sharedLinkVisibility3.equals(sharedLinkVisibility4)) {
                return true;
            }
        }
        return false;
    }

    public SharedLinkVisibility getNewValue() {
        return this.newValue;
    }

    public SharedLinkVisibility getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
