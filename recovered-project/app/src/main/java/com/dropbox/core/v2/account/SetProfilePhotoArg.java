package com.dropbox.core.v2.account;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.account.PhotoSourceArg;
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
public class SetProfilePhotoArg {
    protected final PhotoSourceArg photo;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SetProfilePhotoArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SetProfilePhotoArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SetProfilePhotoArg setProfilePhotoArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PhotoSourceArg photoSourceArg = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("photo", f61Var)) {
                        photoSourceArg = PhotoSourceArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (photoSourceArg != null) {
                    setProfilePhotoArg = new SetProfilePhotoArg(photoSourceArg);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(setProfilePhotoArg, setProfilePhotoArg.toStringMultiline());
                    return setProfilePhotoArg;
                }
                m5288 = "Required field \"photo\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return setProfilePhotoArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SetProfilePhotoArg setProfilePhotoArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("photo");
            PhotoSourceArg.Serializer.INSTANCE.serialize(setProfilePhotoArg.photo, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SetProfilePhotoArg(PhotoSourceArg photoSourceArg) {
        if (photoSourceArg != null) {
            this.photo = photoSourceArg;
        } else {
            jk.m6316("Required value for 'photo' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PhotoSourceArg photoSourceArg;
        PhotoSourceArg photoSourceArg2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((photoSourceArg = this.photo) == (photoSourceArg2 = ((SetProfilePhotoArg) obj).photo) || photoSourceArg.equals(photoSourceArg2));
        }
        return true;
    }

    public PhotoSourceArg getPhoto() {
        return this.photo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.photo});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
