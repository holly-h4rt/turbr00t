package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.account.PhotoSourceArg;
import com.dropbox.core.v2.team.UserSelectorArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersSetProfilePhotoArg {
    protected final PhotoSourceArg photo;
    protected final UserSelectorArg user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersSetProfilePhotoArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersSetProfilePhotoArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MembersSetProfilePhotoArg membersSetProfilePhotoArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                UserSelectorArg userSelectorArg = null;
                PhotoSourceArg photoSourceArg = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("user".equals(mo4081)) {
                        userSelectorArg = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("photo".equals(mo4081)) {
                        photoSourceArg = PhotoSourceArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userSelectorArg == null) {
                    m5288 = "Required field \"user\" missing.";
                } else {
                    if (photoSourceArg != null) {
                        membersSetProfilePhotoArg = new MembersSetProfilePhotoArg(userSelectorArg, photoSourceArg);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(membersSetProfilePhotoArg, membersSetProfilePhotoArg.toStringMultiline());
                        return membersSetProfilePhotoArg;
                    }
                    m5288 = "Required field \"photo\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return membersSetProfilePhotoArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersSetProfilePhotoArg membersSetProfilePhotoArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user");
            UserSelectorArg.Serializer.INSTANCE.serialize(membersSetProfilePhotoArg.user, w51Var);
            w51Var.mo5803("photo");
            PhotoSourceArg.Serializer.INSTANCE.serialize(membersSetProfilePhotoArg.photo, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersSetProfilePhotoArg(UserSelectorArg userSelectorArg, PhotoSourceArg photoSourceArg) {
        if (userSelectorArg == null) {
            jk.m6316("Required value for 'user' is null");
            throw null;
        }
        this.user = userSelectorArg;
        if (photoSourceArg != null) {
            this.photo = photoSourceArg;
        } else {
            jk.m6316("Required value for 'photo' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        MembersSetProfilePhotoArg membersSetProfilePhotoArg;
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        PhotoSourceArg photoSourceArg;
        PhotoSourceArg photoSourceArg2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((userSelectorArg = this.user) == (userSelectorArg2 = (membersSetProfilePhotoArg = (MembersSetProfilePhotoArg) obj).user) || userSelectorArg.equals(userSelectorArg2)) && ((photoSourceArg = this.photo) == (photoSourceArg2 = membersSetProfilePhotoArg.photo) || photoSourceArg.equals(photoSourceArg2));
        }
        return true;
    }

    public PhotoSourceArg getPhoto() {
        return this.photo;
    }

    public UserSelectorArg getUser() {
        return this.user;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.user, this.photo});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
