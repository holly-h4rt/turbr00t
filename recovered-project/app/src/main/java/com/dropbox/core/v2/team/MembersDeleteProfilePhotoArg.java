package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.UserSelectorArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersDeleteProfilePhotoArg {
    protected final UserSelectorArg user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersDeleteProfilePhotoArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersDeleteProfilePhotoArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MembersDeleteProfilePhotoArg membersDeleteProfilePhotoArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                UserSelectorArg userSelectorArg = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("user", f61Var)) {
                        userSelectorArg = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userSelectorArg != null) {
                    membersDeleteProfilePhotoArg = new MembersDeleteProfilePhotoArg(userSelectorArg);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(membersDeleteProfilePhotoArg, membersDeleteProfilePhotoArg.toStringMultiline());
                    return membersDeleteProfilePhotoArg;
                }
                m5288 = "Required field \"user\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return membersDeleteProfilePhotoArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersDeleteProfilePhotoArg membersDeleteProfilePhotoArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user");
            UserSelectorArg.Serializer.INSTANCE.serialize(membersDeleteProfilePhotoArg.user, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersDeleteProfilePhotoArg(UserSelectorArg userSelectorArg) {
        if (userSelectorArg != null) {
            this.user = userSelectorArg;
        } else {
            jk.m6316("Required value for 'user' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((userSelectorArg = this.user) == (userSelectorArg2 = ((MembersDeleteProfilePhotoArg) obj).user) || userSelectorArg.equals(userSelectorArg2));
        }
        return true;
    }

    public UserSelectorArg getUser() {
        return this.user;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.user});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
