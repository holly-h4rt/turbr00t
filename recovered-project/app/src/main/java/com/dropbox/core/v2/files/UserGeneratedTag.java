package com.dropbox.core.v2.files;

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
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UserGeneratedTag {
    protected final String tagText;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UserGeneratedTag> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserGeneratedTag deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UserGeneratedTag userGeneratedTag = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("tag_text", f61Var)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    userGeneratedTag = new UserGeneratedTag(str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(userGeneratedTag, userGeneratedTag.toStringMultiline());
                    return userGeneratedTag;
                }
                m5288 = "Required field \"tag_text\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return userGeneratedTag;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserGeneratedTag userGeneratedTag, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("tag_text");
            StoneSerializers.string().serialize((StoneSerializer<String>) userGeneratedTag.tagText, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserGeneratedTag(String str) {
        if (str == null) {
            jk.m6316("Required value for 'tagText' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'tagText' is shorter than 1");
            throw null;
        }
        if (str.length() > 32) {
            jk.m6316("String 'tagText' is longer than 32");
            throw null;
        }
        if (Pattern.matches("[\\w]+", str)) {
            this.tagText = str;
        } else {
            jk.m6316("String 'tagText' does not match pattern");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.tagText) == (str2 = ((UserGeneratedTag) obj).tagText) || str.equals(str2));
        }
        return true;
    }

    public String getTagText() {
        return this.tagText;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.tagText});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
