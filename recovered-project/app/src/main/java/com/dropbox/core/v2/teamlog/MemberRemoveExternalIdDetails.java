package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
public class MemberRemoveExternalIdDetails {
    protected final String previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberRemoveExternalIdDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberRemoveExternalIdDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberRemoveExternalIdDetails memberRemoveExternalIdDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("previous_value", f61Var)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    memberRemoveExternalIdDetails = new MemberRemoveExternalIdDetails(str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberRemoveExternalIdDetails, memberRemoveExternalIdDetails.toStringMultiline());
                    return memberRemoveExternalIdDetails;
                }
                m5288 = "Required field \"previous_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberRemoveExternalIdDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberRemoveExternalIdDetails memberRemoveExternalIdDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            StoneSerializers.string().serialize((StoneSerializer<String>) memberRemoveExternalIdDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberRemoveExternalIdDetails(String str) {
        if (str == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        if (str.length() <= 64) {
            this.previousValue = str;
        } else {
            jk.m6316("String 'previousValue' is longer than 64");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.previousValue) == (str2 = ((MemberRemoveExternalIdDetails) obj).previousValue) || str.equals(str2));
        }
        return true;
    }

    public String getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
