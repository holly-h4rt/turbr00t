package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.UserNameLogInfo;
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
public class MemberAddNameDetails {
    protected final UserNameLogInfo newValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberAddNameDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberAddNameDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberAddNameDetails memberAddNameDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                UserNameLogInfo userNameLogInfo = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("new_value", f61Var)) {
                        userNameLogInfo = UserNameLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userNameLogInfo != null) {
                    memberAddNameDetails = new MemberAddNameDetails(userNameLogInfo);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberAddNameDetails, memberAddNameDetails.toStringMultiline());
                    return memberAddNameDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberAddNameDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberAddNameDetails memberAddNameDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            UserNameLogInfo.Serializer.INSTANCE.serialize((UserNameLogInfo.Serializer) memberAddNameDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberAddNameDetails(UserNameLogInfo userNameLogInfo) {
        if (userNameLogInfo != null) {
            this.newValue = userNameLogInfo;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        UserNameLogInfo userNameLogInfo;
        UserNameLogInfo userNameLogInfo2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((userNameLogInfo = this.newValue) == (userNameLogInfo2 = ((MemberAddNameDetails) obj).newValue) || userNameLogInfo.equals(userNameLogInfo2));
        }
        return true;
    }

    public UserNameLogInfo getNewValue() {
        return this.newValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
