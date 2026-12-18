package com.dropbox.core.v2.openid;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.f30;
import i.f61;
import i.hb1;
import i.w51;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UserInfoArgs {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UserInfoArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserInfoArgs deserialize(f61 f61Var, boolean z) {
            String str;
            UserInfoArgs userInfoArgs = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                userInfoArgs = new UserInfoArgs();
                if (!z) {
                    StoneSerializer.expectEndObject(f61Var);
                }
                StoneDeserializerLogger.log(userInfoArgs, userInfoArgs.toStringMultiline());
            } else {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
            }
            return userInfoArgs;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserInfoArgs userInfoArgs, w51 w51Var, boolean z) {
            if (z) {
                return;
            }
            w51Var.mo5816();
            w51Var.mo5798();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !obj.getClass().equals(getClass())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return getClass().toString().hashCode();
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
