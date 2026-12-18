package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.UserNameLogInfo;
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
public class MemberChangeNameDetails {
    protected final UserNameLogInfo newValue;
    protected final UserNameLogInfo previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberChangeNameDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberChangeNameDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberChangeNameDetails memberChangeNameDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                UserNameLogInfo userNameLogInfo = null;
                UserNameLogInfo userNameLogInfo2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        userNameLogInfo = UserNameLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        userNameLogInfo2 = (UserNameLogInfo) StoneSerializers.nullableStruct(UserNameLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userNameLogInfo != null) {
                    memberChangeNameDetails = new MemberChangeNameDetails(userNameLogInfo, userNameLogInfo2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberChangeNameDetails, memberChangeNameDetails.toStringMultiline());
                    return memberChangeNameDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberChangeNameDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberChangeNameDetails memberChangeNameDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            UserNameLogInfo.Serializer serializer = UserNameLogInfo.Serializer.INSTANCE;
            serializer.serialize((UserNameLogInfo.Serializer) memberChangeNameDetails.newValue, w51Var);
            if (memberChangeNameDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullableStruct(serializer).serialize((StructSerializer) memberChangeNameDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberChangeNameDetails(UserNameLogInfo userNameLogInfo) {
        this(userNameLogInfo, null);
    }

    public MemberChangeNameDetails(UserNameLogInfo userNameLogInfo, UserNameLogInfo userNameLogInfo2) {
        if (userNameLogInfo == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = userNameLogInfo;
        this.previousValue = userNameLogInfo2;
    }

    public boolean equals(Object obj) {
        MemberChangeNameDetails memberChangeNameDetails;
        UserNameLogInfo userNameLogInfo;
        UserNameLogInfo userNameLogInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((userNameLogInfo = this.newValue) == (userNameLogInfo2 = (memberChangeNameDetails = (MemberChangeNameDetails) obj).newValue) || userNameLogInfo.equals(userNameLogInfo2))) {
            UserNameLogInfo userNameLogInfo3 = this.previousValue;
            UserNameLogInfo userNameLogInfo4 = memberChangeNameDetails.previousValue;
            if (userNameLogInfo3 == userNameLogInfo4) {
                return true;
            }
            if (userNameLogInfo3 != null && userNameLogInfo3.equals(userNameLogInfo4)) {
                return true;
            }
        }
        return false;
    }

    public UserNameLogInfo getNewValue() {
        return this.newValue;
    }

    public UserNameLogInfo getPreviousValue() {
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
