package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.PaperDocPermissionLevel;
import com.dropbox.core.v2.sharing.UserInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UserInfoWithPermissionLevel {
    protected final PaperDocPermissionLevel permissionLevel;
    protected final UserInfo user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UserInfoWithPermissionLevel> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserInfoWithPermissionLevel deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UserInfoWithPermissionLevel userInfoWithPermissionLevel = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                UserInfo userInfo = null;
                PaperDocPermissionLevel paperDocPermissionLevel = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("user".equals(mo4081)) {
                        userInfo = UserInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("permission_level".equals(mo4081)) {
                        paperDocPermissionLevel = PaperDocPermissionLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userInfo == null) {
                    m5288 = "Required field \"user\" missing.";
                } else {
                    if (paperDocPermissionLevel != null) {
                        userInfoWithPermissionLevel = new UserInfoWithPermissionLevel(userInfo, paperDocPermissionLevel);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(userInfoWithPermissionLevel, userInfoWithPermissionLevel.toStringMultiline());
                        return userInfoWithPermissionLevel;
                    }
                    m5288 = "Required field \"permission_level\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return userInfoWithPermissionLevel;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserInfoWithPermissionLevel userInfoWithPermissionLevel, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user");
            UserInfo.Serializer.INSTANCE.serialize((UserInfo.Serializer) userInfoWithPermissionLevel.user, w51Var);
            w51Var.mo5803("permission_level");
            PaperDocPermissionLevel.Serializer.INSTANCE.serialize(userInfoWithPermissionLevel.permissionLevel, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserInfoWithPermissionLevel(UserInfo userInfo, PaperDocPermissionLevel paperDocPermissionLevel) {
        if (userInfo == null) {
            jk.m6316("Required value for 'user' is null");
            throw null;
        }
        this.user = userInfo;
        if (paperDocPermissionLevel != null) {
            this.permissionLevel = paperDocPermissionLevel;
        } else {
            jk.m6316("Required value for 'permissionLevel' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        UserInfoWithPermissionLevel userInfoWithPermissionLevel;
        UserInfo userInfo;
        UserInfo userInfo2;
        PaperDocPermissionLevel paperDocPermissionLevel;
        PaperDocPermissionLevel paperDocPermissionLevel2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((userInfo = this.user) == (userInfo2 = (userInfoWithPermissionLevel = (UserInfoWithPermissionLevel) obj).user) || userInfo.equals(userInfo2)) && ((paperDocPermissionLevel = this.permissionLevel) == (paperDocPermissionLevel2 = userInfoWithPermissionLevel.permissionLevel) || paperDocPermissionLevel.equals(paperDocPermissionLevel2));
        }
        return true;
    }

    public PaperDocPermissionLevel getPermissionLevel() {
        return this.permissionLevel;
    }

    public UserInfo getUser() {
        return this.user;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.user, this.permissionLevel});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
